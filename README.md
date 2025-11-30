# Employee Onboarding Application

A Spring Boot application for tracking employee onboarding video progress across 4 weeks.

## Features

- **Welcome Dashboard**: Clean interface displaying "Welcome to your Onboarding Process"
- **4 Week Columns**: Each week is displayed as a highlighted column
- **15 Videos Per Week**: Total of 60 training videos
- **Progress Tracking**: Mark videos as complete with checkboxes
- **Visual Progress Bars**: See completion percentage for each week
- **Google Drive Integration**: Links to Google Drive videos
- **Responsive Design**: Works on desktop and mobile devices

## Tech Stack

- **Backend**: Spring Boot 3.2.0, Java 17
- **Database**: H2 (in-memory)
- **Frontend**: Thymeleaf, HTML, CSS, JavaScript
- **Build Tool**: Maven

## Project Structure

```
onboarding-app/
├── src/
│   ├── main/
│   │   ├── java/com/example/onboarding/
│   │   │   ├── OnboardingApplication.java
│   │   │   ├── config/
│   │   │   │   └── DataInitializer.java
│   │   │   ├── controller/
│   │   │   │   ├── HomeController.java
│   │   │   │   └── VideoController.java
│   │   │   ├── dto/
│   │   │   │   ├── VideoDTO.java
│   │   │   │   └── WeekProgress.java
│   │   │   ├── model/
│   │   │   │   └── Video.java
│   │   │   ├── repository/
│   │   │   │   └── VideoRepository.java
│   │   │   └── service/
│   │   │       └── VideoService.java
│   │   └── resources/
│   │       ├── application.properties
│   │       ├── static/
│   │       │   ├── css/style.css
│   │       │   └── js/script.js
│   │       └── templates/
│   │           └── index.html
└── pom.xml
```

## How to Run

### Prerequisites
- Java 17 or higher
- Maven 3.6+

### Steps

1. **Navigate to the project directory**:
   ```powershell
   cd C:\onboarding-app
   ```

2. **Build the project**:
   ```powershell
   mvn clean install
   ```

3. **Run the application**:
   ```powershell
   mvn spring-boot:run
   ```

4. **Access the application**:
   - Open your browser and go to: `http://localhost:8080`

5. **Access H2 Database Console** (optional):
   - URL: `http://localhost:8080/h2-console`
   - JDBC URL: `jdbc:h2:mem:onboardingdb`
   - Username: `sa`
   - Password: (leave blank)

## How to Use

1. **View Videos**: Each week column shows 15 training videos
2. **Watch Videos**: Click "Watch Video" link to open Google Drive video
3. **Mark as Complete**: Check the checkbox next to a video to mark it as watched
4. **Track Progress**: Progress bar updates automatically showing completion percentage
5. **Navigation**: Scroll within each week column to see all videos

## Customization

### Change Google Drive URLs

Edit `DataInitializer.java` to update video URLs with your actual Google Drive links:

```java
createVideo(1, 1, "Your Video Title", "https://drive.google.com/file/d/YOUR_FILE_ID");
```

### Modify Number of Weeks or Videos

Update the `DataInitializer.java` file and adjust the loop in `VideoService.java` if needed.

### Styling

Modify `src/main/resources/static/css/style.css` to change colors, fonts, or layout.

## API Endpoints

- `GET /` - Home page with all weeks and videos
- `POST /api/videos/{id}/toggle` - Toggle video completion status

## Database Schema

### Video Table
- `id` (Long) - Primary key
- `week_number` (Integer) - Week 1-4
- `video_number` (Integer) - Video order within week (1-15)
- `title` (String) - Video title
- `google_drive_url` (String) - Link to video
- `completed` (Boolean) - Completion status

## Docker Setup

### Build Docker Image

This application uses a simple single-stage Dockerfile based on Alpine Linux for minimal image size.

1. **Build the JAR file first**:
   ```powershell
   mvn clean package -DskipTests
   ```

2. **Build Docker image**:
   ```powershell
   docker build -t onboarding-app:latest .
   ```

3. **Run the container locally**:
   ```powershell
   docker run -p 8080:8080 onboarding-app
   ```

### Push to AWS ECR

1. **Get your AWS Account ID**:
   ```powershell
   aws sts get-caller-identity --query Account --output text
   ```

2. **Create ECR repository**:
   ```powershell
   aws ecr create-repository --repository-name onboarding-app --region us-east-2
   ```

3. **Authenticate Docker to ECR**:
   ```powershell
   aws ecr get-login-password --region us-east-2 | docker login --username AWS --password-stdin <AWS_ACCOUNT_ID>.dkr.ecr.us-east-2.amazonaws.com
   ```

4. **Tag the image**:
   ```powershell
   docker tag onboarding-app:latest <AWS_ACCOUNT_ID>.dkr.ecr.us-east-2.amazonaws.com/onboarding-app:latest
   ```

5. **Push to ECR**:
   ```powershell
   docker push <AWS_ACCOUNT_ID>.dkr.ecr.us-east-2.amazonaws.com/onboarding-app:latest
   ```

**Current ECR Image URL**:
```
068606397233.dkr.ecr.us-east-2.amazonaws.com/onboarding-app:latest
```

## AWS EKS Deployment

### Create EKS Cluster with Fargate

1. **Create EKS cluster**:
   ```powershell
   eksctl create cluster --name onboarding-cluster-2 --region us-east-2 --fargate
   ```

2. **Update kubeconfig**:
   ```powershell
   aws eks update-kubeconfig --name onboarding-cluster-2 --region us-east-2
   ```

3. **Verify cluster nodes**:
   ```powershell
   kubectl get nodes
   ```

### PRe requisites for creating ALB controller, need OIDC connection IAM role and IAM policy for ALB service to access all AWS resources

4. **Associate IAM OIDC provider** (required for AWS Load Balancer Controller):
   ```powershell
   eksctl utils associate-iam-oidc-provider --cluster onboarding-cluster-2 --approve
   ```

5. **Create IAM policy for AWS Load Balancer Controller**
### ALB is a service and it need to have a role and have attach with a policy
   ```powershell
   aws iam create-policy --policy-name AWSLoadBalancerControllerIAMPolicy --policy-document file://eks/alb-controller-iam-policy.json
   ```

6. **Create IAM service account and role**:
   ```powershell
   eksctl create iamserviceaccount --cluster=onboarding-cluster-2 --namespace=kube-system --name=aws-load-balancer-controller --role-name AmazonEKSLoadBalancerControllerRole --attach-policy-arn=arn:aws:iam::068606397233:policy/AWSLoadBalancerControllerIAMPolicy --approve
   ```

### Create Fargate Profile : Fargate is Serverless compute resource

```powershell
eksctl create fargateprofile --cluster onboarding-cluster-2 --region us-east-2 --name onboarding-app --namespace padmaja-eks-namespace
```

### Create Namespace

```powershell
kubectl create namespace padmaja-eks-namespace
```

### Deploy Application to EKS

**Kubernetes manifest files are located in the `eks/` folder:**

1. **`deployment.yaml`** - Deploys 5 replicas of the application
   - Image: `068606397233.dkr.ecr.us-east-2.amazonaws.com/onboarding-app:latest`
   - Resource limits: 512Mi-1Gi memory, 250m-500m CPU per pod
   - Health checks: Liveness and readiness probes

2. **`service.yaml`** - NodePort service exposing the application
   - Type: NodePort
   - Internal port: 8080, External port: 80
   - Provides stable endpoint and load balancing across pods

3. **`ingress.yaml`** - ALB Ingress for external access
   - Creates AWS Application Load Balancer
   - Internet-facing with IP target type (required for Fargate)
   - Routes all traffic (/) to the service

**Apply all manifests:**

```powershell
# Apply deployment
kubectl apply -f eks/deployment.yaml

# Apply service
kubectl apply -f eks/service.yaml

# Apply ingress
kubectl apply -f eks/ingress.yaml
```

**Verify deployment:**

```powershell
# Check pods status
kubectl get pods -n padmaja-eks-namespace

# Check service
kubectl get svc -n padmaja-eks-namespace

# Check ingress and ALB
kubectl get ingress -n padmaja-eks-namespace

# Get all resources in namespace
kubectl get all -n padmaja-eks-namespace
```

**Access the application:**

Once the ALB is provisioned (takes 2-3 minutes), get the URL:
```powershell
kubectl get ingress onboarding-app-ingress -n padmaja-eks-namespace
```

Access your app at the ALB DNS name shown in the ADDRESS column.

**Why IAM OIDC Provider is needed:**

The `eksctl utils associate-iam-oidc-provider` command enables your EKS cluster to use **IAM roles for Service Accounts (IRSA)**. This is required because:

1. **AWS Load Balancer Controller** needs AWS API permissions to create/manage ALBs
2. **Service Accounts** in Kubernetes need to assume AWS IAM roles  
3. **OIDC (OpenID Connect)** acts as a trust bridge between Kubernetes and AWS IAM
4. Without OIDC, the ALB Controller cannot authenticate with AWS APIs to provision load balancers

The OIDC provider allows Kubernetes service accounts to securely assume IAM roles without storing AWS credentials in the cluster. This is essential for the Ingress to create the Application Load Balancer.

**Associate IAM OIDC provider** (required for AWS Load Balancer Controller): 
### OIDC acts as authentication bridge between Kubernetes and AWS IAM
### Result: Allows Ingress to create Application Load Balancer without storing AWS credentials in cluster. This step is critical for the ALB Ingress Controller to function properly and provision the load balancer for external access.

   ```powershell
   eksctl utils associate-iam-oidc-provider --cluster onboarding-cluster-2 --approve
   ```

## Infrastructure Details

- **Region**: us-east-2 (Ohio)
- **EKS Cluster**: onboarding-cluster-2
- **Namespace**: padmaja-eks-namespace
- **Compute**: AWS Fargate (serverless)
- **Container Registry**: Amazon ECR
- **Base Image**: eclipse-temurin:17-jdk-alpine
- **Replicas**: 5 pods
- **Load Balancer**: AWS Application Load Balancer (via Ingress)

## Troubleshooting Kubernetes Pod Status

### Common Pod Statuses
- **Pending**: Pod is waiting to be scheduled or started. Causes include:
  - Not enough resources (CPU/memory)
  - No matching Fargate profile for the namespace/labels
  - Image pull issues
  - Network or IAM misconfiguration
- **CrashLoopBackOff**: Pod starts, crashes, and Kubernetes keeps trying to restart it. Causes include:
  - Application error (bad config, missing env vars, code bug)
  - Container exits with non-zero status
  - Liveness/readiness probe failures
  - Missing dependencies

### How to Troubleshoot
- Check pod events:
  ```powershell
  kubectl describe pod <pod-name> -n <namespace>
  ```
- Check logs:
  ```powershell
  kubectl logs <pod-name> -n <namespace>
  ```
- For CrashLoopBackOff, look for repeated error messages in logs.

## AWS Load Balancer Controller Status and Logs

- Check controller pods:
  ```powershell
  kubectl get pods -n kube-system -l app.kubernetes.io/name=aws-load-balancer-controller
  ```
- Check controller deployment:
  ```powershell
  kubectl get deployment aws-load-balancer-controller -n kube-system
  ```
- Check controller logs:
  ```powershell
  kubectl logs -n kube-system deployment/aws-load-balancer-controller
  ```
- Check controller service account:
  ```powershell
  kubectl get serviceaccount aws-load-balancer-controller -n kube-system
  ```
- Check Helm installation status:
  ```powershell
  helm list -n kube-system
  ```
- Detailed controller status:
  ```powershell
  kubectl describe deployment aws-load-balancer-controller -n kube-system
  ```

**Note:** The ALB controller usually runs as a single pod in the `kube-system` namespace. You can scale it if needed, but one pod is sufficient for most clusters.

### Check AWS Load Balancer Controller Replicas

To check how many replicas (pods) are running for the AWS Load Balancer Controller:

- Get deployment summary:
  ```powershell
  kubectl get deployment aws-load-balancer-controller -n kube-system
  ```
  Look for the `REPLICAS` column in the output.

- Get detailed deployment info:
  ```powershell
  kubectl describe deployment aws-load-balancer-controller -n kube-system
  ```
  This shows:
  - `Replicas:` (desired)
  - `Available Replicas:`
  - `Updated Replicas:`

By default, the controller runs as a single replica. You can scale it if needed, but one pod is sufficient for most clusters.
function toggleVideo(checkbox) {
    const videoId = checkbox.dataset.videoId;
    
    fetch(`/api/videos/${videoId}/toggle`, {
        method: 'POST',
        headers: {
            'Content-Type': 'application/json'
        }
    })
    .then(response => response.json())
    .then(data => {
        console.log('Video updated:', data);
        // Reload the page to update progress
        location.reload();
    })
    .catch(error => {
        console.error('Error:', error);
        // Revert checkbox if error occurs
        checkbox.checked = !checkbox.checked;
        alert('Failed to update video status. Please try again.');
    });
}

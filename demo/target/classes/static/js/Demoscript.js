alert("JavaScript loaded!");
document.addEventListener('DOMContentLoaded', function() {
    const toggleBtn = document.getElementById('toggleContactBtn');
    const contactInfo = document.getElementById('contactInfo');
    
    if (toggleBtn && contactInfo) {
        toggleBtn.addEventListener('click', function() {
            if (contactInfo.classList.contains('hidden')) {
                contactInfo.classList.remove('hidden');
                toggleBtn.textContent = '📧 Hide Contact Info';
            } else {
                contactInfo.classList.add('hidden');
                toggleBtn.textContent = '📧 Show Contact Info';
            }
        });
    } else {
        console.error("Button or contact info element not found!");
    }
});
function showMissingImage(image) {
    image.hidden = true;
    const message = image.nextElementSibling;
    if (message) message.hidden = false;
}

document.querySelectorAll('.restaurant-image').forEach((image) => {
    image.addEventListener('error', () => showMissingImage(image));
});

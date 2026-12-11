document.querySelectorAll('[data-quantity-change]').forEach((button) => {
    button.addEventListener('click', () => {
        const input = button.parentElement.querySelector('.menu-quantity-value');
        const next = Number(input.value) + Number(button.dataset.quantityChange);
        if (next >= Number(input.min) && next <= Number(input.max)) input.value = next;
    });
});

document.querySelectorAll('.menu-image').forEach((image) => {
    image.addEventListener('error', () => {
        image.hidden = true;
        const fallback = image.nextElementSibling;
        if (fallback) fallback.hidden = false;
    });
});

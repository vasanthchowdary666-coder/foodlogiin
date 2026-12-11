-- Run once against food_delivery_application before deploying the new checkout.
ALTER TABLE orderitem
    ADD COLUMN quantity INT NOT NULL DEFAULT 1;

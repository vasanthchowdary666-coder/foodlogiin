CREATE DATABASE IF NOT EXISTS food_delivery_application;
USE food_delivery_application;

CREATE TABLE IF NOT EXISTS `user` (
    userId INT NOT NULL AUTO_INCREMENT,
    username VARCHAR(100) NOT NULL,
    password VARCHAR(255) NOT NULL,
    email VARCHAR(150) NOT NULL,
    phone VARCHAR(30) DEFAULT '',
    address VARCHAR(500) DEFAULT '',
    role VARCHAR(50) NOT NULL DEFAULT 'customer',
    PRIMARY KEY (userId),
    UNIQUE KEY uq_user_email (email)
);

CREATE TABLE IF NOT EXISTS restaurant (
    restaurantId INT NOT NULL AUTO_INCREMENT,
    name VARCHAR(150) NOT NULL,
    cuisineType VARCHAR(100) DEFAULT '',
    deliveryTime VARCHAR(50) DEFAULT '',
    address VARCHAR(255) DEFAULT '',
    adminUserId INT DEFAULT NULL,
    rating DOUBLE NOT NULL DEFAULT 0.0,
    isActive BOOLEAN NOT NULL DEFAULT TRUE,
    imagePath VARCHAR(500) DEFAULT '',
    PRIMARY KEY (restaurantId)
);

CREATE TABLE IF NOT EXISTS menu (
    menuId INT NOT NULL AUTO_INCREMENT,
    restaurantId INT NOT NULL,
    itemName VARCHAR(150) NOT NULL,
    description VARCHAR(500) DEFAULT '',
    price DOUBLE NOT NULL,
    isAvailable BOOLEAN NOT NULL DEFAULT TRUE,
    imagePath VARCHAR(500) DEFAULT '',
    PRIMARY KEY (menuId),
    CONSTRAINT fk_menu_restaurant FOREIGN KEY (restaurantId)
        REFERENCES restaurant(restaurantId) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS orders (
    orderId INT NOT NULL AUTO_INCREMENT,
    userId INT NOT NULL,
    restaurantId INT NOT NULL,
    orderDate TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    totalAmount DOUBLE NOT NULL,
    status VARCHAR(50) NOT NULL DEFAULT 'Placed',
    paymentMode VARCHAR(50) NOT NULL,
    PRIMARY KEY (orderId),
    CONSTRAINT fk_orders_user FOREIGN KEY (userId) REFERENCES `user`(userId),
    CONSTRAINT fk_orders_restaurant FOREIGN KEY (restaurantId) REFERENCES restaurant(restaurantId)
);

CREATE TABLE IF NOT EXISTS orderitem (
    orderItemId INT NOT NULL AUTO_INCREMENT,
    orderId INT NOT NULL,
    menuId INT NOT NULL,
    quantity INT NOT NULL DEFAULT 1,
    totalAmount DOUBLE NOT NULL,
    PRIMARY KEY (orderItemId),
    CONSTRAINT fk_orderitem_order FOREIGN KEY (orderId)
        REFERENCES orders(orderId) ON DELETE CASCADE,
    CONSTRAINT fk_orderitem_menu FOREIGN KEY (menuId)
        REFERENCES menu(menuId)
);

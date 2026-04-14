# Frontend

This folder now contains a lightweight static frontend for the existing Spring Boot backend.

## What it supports

- register through `POST /api/auth/register`
- log in through `POST /api/auth/login`
- load products from `GET /api/user/products`
- add items to cart with `POST /api/user/cart/add?userId=...`
- place orders with `POST /api/user/orders/place?userId=...`

## How to run

Open `index.html` in a browser after starting the backend on `http://localhost:8080`.

## Important note

The current backend login response returns only a JWT token, not the logged-in user id. Because of that, the UI asks for `userId` separately for cart and order actions.


This is a test edit from `practice-conflict`. Setteled 


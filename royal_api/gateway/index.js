/* * Copyright © 2025 Devin B. Royal. * All Rights Reserved. */
const express = require('express');
const app = express();
app.use((req, res, next) => {
    const key = req.headers['x-api-key'];
    if (!key || !key.startsWith('sk_royal_')) return res.status(401).send('Invalid Royal Key');
    next();
});
app.all('*', (req, res) => res.json({ status: "Gateway Forwarding Active", path: req.path }));
app.listen(3000, () => console.log('Gateway Online'));

const express = require('express');
const bodyParser = require('body-parser');
const handler = require('./handler');

const app = express();
app.use(bodyParser.json());

app.post('/echo', async (req, res) => {
  const response = await handler.echo({ body: JSON.stringify(req.body) });
  res.status(response.statusCode).send(JSON.parse(response.body));
});

app.post('/lambda', async (req, res) => {
  const response = await handler.lambda({ body: JSON.stringify(req.body) });
  res.status(response.statusCode).send(JSON.parse(response.body));
});

app.listen(3000, () => console.log('Lambda mock running on port 3000'));
# OrbitEval Frontend

Vue 3 + TypeScript frontend for OrbitEval, with problem browsing, submission views, question management, and an embedded code editor.

## Setup

```bash
npm install
```

## Development

```bash
npm run serve
```

## Build

```bash
npm run build
```

## Generate API Client

```bash
openapi --input http://localhost:8121/api/v2/api-docs --output ./generated --client axios
```

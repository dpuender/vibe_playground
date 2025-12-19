import { OpenAPI } from './generated';

OpenAPI.BASE = 'http://localhost:8080/v1'; // Assuming backend is at 8080
OpenAPI.WITH_CREDENTIALS = true;

export * from './generated';

#!/bin/bash

echo "=== Testing User API ==="

# Test 0: Health Check
echo "0. Checking application health..."
curl -s -X GET http://localhost:8080/health

# Test 1: Create a user
echo -e "\n\n1. Creating a user..."
USER_RESPONSE=$(curl -s -X POST http://localhost:8080/api/users \
  -H "Content-Type: application/json" \
  -d '{"name": "Juan Pérez", "email": "juan.perez@example.com"}')

echo "Response: $USER_RESPONSE"

# Extract user ID
USER_ID=$(echo $USER_RESPONSE | grep -o '"id":[0-9]*' | cut -d':' -f2)
echo "Created user with ID: $USER_ID"

# Test 2: Get user by ID
echo -e "\n2. Getting user by ID..."
curl -s -X GET http://localhost:8080/api/users/$USER_ID

# Test 3: Get user by email
echo -e "\n\n3. Getting user by email..."
curl -s -X GET http://localhost:8080/api/users/email/juan.perez@example.com

# Test 4: Try to create user with same email (should fail)
echo -e "\n\n4. Trying to create user with duplicate email..."
curl -s -X POST http://localhost:8080/api/users \
  -H "Content-Type: application/json" \
  -d '{"name": "Juan Pérez 2", "email": "juan.perez@example.com"}'

# Test 5: Invalid user data
echo -e "\n\n5. Creating user with invalid data..."
curl -s -X POST http://localhost:8080/api/users \
  -H "Content-Type: application/json" \
  -d '{"name": "", "email": "invalid-email"}'

# Test 6: Health check again
echo -e "\n\n6. Final health check..."
curl -s -X GET http://localhost:8080/health

echo -e "\n\n=== API Testing Complete ==="
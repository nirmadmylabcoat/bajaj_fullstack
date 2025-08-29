#!/bin/bash

echo "Testing BFHL API..."
echo

# Test Example A
echo "Testing Example A:"
echo "Request: {\"data\": [\"a\",\"1\",\"334\",\"4\",\"R\", \"$\"]}"
curl -s -X POST http://localhost:8080/bfhl \
  -H "Content-Type: application/json" \
  -d '{"data": ["a","1","334","4","R", "$"]}' | jq '.'
echo

# Test Example B
echo "Testing Example B variant:"
echo "Request: {\"data\": [\"2\",\"a\", \"y\", \"4\", \"&\", \"-\", \"*\", \"5\",\"92\",\"b\"]}"
curl -s -X POST http://localhost:8080/bfhl \
  -H "Content-Type: application/json" \
  -d '{"data": ["2","a", "y", "4", "&", "-", "*", "5","92","b"]}' | jq '.'
echo

# Test Example C
echo "Testing Example C:"
echo "Request: {\"data\": [\"A\",\"ABcD\",\"DOE\"]}"
curl -s -X POST http://localhost:8080/bfhl \
  -H "Content-Type: application/json" \
  -d '{"data": ["A","ABcD","DOE"]}' | jq '.'
echo

# Test error handling
echo "Testing error handling with invalid data:"
echo "Request: {\"data\": null}"
curl -s -X POST http://localhost:8080/bfhl \
  -H "Content-Type: application/json" \
  -d '{"data": null}' | jq '.'
echo

echo "All tests completed!"

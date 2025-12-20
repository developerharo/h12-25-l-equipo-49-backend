#!/bin/bash

# ============================================
# Script de Testing para ChurnInsight API
# ============================================

echo "🚀 Iniciando pruebas de la API ChurnInsight..."
echo ""

# Colores para output
GREEN='\033[0;32m'
RED='\033[0;31m'
YELLOW='\033[1;33m'
BLUE='\033[0;34m'
NC='\033[0m' # No Color

BASE_URL="http://localhost:8080/api/v1"

# ============================================
# Test 1: Health Check
# ============================================
echo -e "${BLUE}📋 Test 1: Health Check${NC}"
echo "GET $BASE_URL/health"
echo ""

RESPONSE=$(curl -s -w "\n%{http_code}" "$BASE_URL/health")
HTTP_CODE=$(echo "$RESPONSE" | tail -n1)
BODY=$(echo "$RESPONSE" | sed '$d')

if [ "$HTTP_CODE" == "200" ]; then
    echo -e "${GREEN}✅ PASS - Status: $HTTP_CODE${NC}"
    echo "$BODY" | jq '.'
else
    echo -e "${RED}❌ FAIL - Status: $HTTP_CODE${NC}"
fi

echo ""
echo "============================================"
echo ""

# ============================================
# Test 2: Cliente de Alto Riesgo
# ============================================
echo -e "${BLUE}📋 Test 2: Predicción - Cliente de Alto Riesgo 🔴${NC}"
echo "POST $BASE_URL/predict"
echo ""

RESPONSE=$(curl -s -w "\n%{http_code}" -X POST "$BASE_URL/predict" \
  -H "Content-Type: application/json" \
  -d @test-data/high-risk-customer.json)

HTTP_CODE=$(echo "$RESPONSE" | tail -n1)
BODY=$(echo "$RESPONSE" | sed '$d')

if [ "$HTTP_CODE" == "200" ]; then
    echo -e "${GREEN}✅ PASS - Status: $HTTP_CODE${NC}"
    echo "$BODY" | jq '.'
    
    # Verificar probability >= 0.70
    PROBABILITY=$(echo "$BODY" | jq -r '.probability')
    if (( $(echo "$PROBABILITY >= 0.70" | bc -l) )); then
        echo -e "${GREEN}✅ Probability correcta: $PROBABILITY >= 0.70${NC}"
    else
        echo -e "${YELLOW}⚠️  Probability: $PROBABILITY (esperado >= 0.70)${NC}"
    fi
else
    echo -e "${RED}❌ FAIL - Status: $HTTP_CODE${NC}"
fi

echo ""
echo "============================================"
echo ""

# ============================================
# Test 3: Cliente de Bajo Riesgo
# ============================================
echo -e "${BLUE}📋 Test 3: Predicción - Cliente de Bajo Riesgo 🟢${NC}"
echo "POST $BASE_URL/predict"
echo ""

RESPONSE=$(curl -s -w "\n%{http_code}" -X POST "$BASE_URL/predict" \
  -H "Content-Type: application/json" \
  -d @test-data/low-risk-customer.json)

HTTP_CODE=$(echo "$RESPONSE" | tail -n1)
BODY=$(echo "$RESPONSE" | sed '$d')

if [ "$HTTP_CODE" == "200" ]; then
    echo -e "${GREEN}✅ PASS - Status: $HTTP_CODE${NC}"
    echo "$BODY" | jq '.'
    
    # Verificar probability <= 0.30
    PROBABILITY=$(echo "$BODY" | jq -r '.probability')
    if (( $(echo "$PROBABILITY <= 0.30" | bc -l) )); then
        echo -e "${GREEN}✅ Probability correcta: $PROBABILITY <= 0.30${NC}"
    else
        echo -e "${YELLOW}⚠️  Probability: $PROBABILITY (esperado <= 0.30)${NC}"
    fi
else
    echo -e "${RED}❌ FAIL - Status: $HTTP_CODE${NC}"
fi

echo ""
echo "============================================"
echo ""

# ============================================
# Test 4: Cliente de Riesgo Medio
# ============================================
echo -e "${BLUE}📋 Test 4: Predicción - Cliente de Riesgo Medio 🟡${NC}"
echo "POST $BASE_URL/predict"
echo ""

RESPONSE=$(curl -s -w "\n%{http_code}" -X POST "$BASE_URL/predict" \
  -H "Content-Type: application/json" \
  -d @test-data/medium-risk-customer.json)

HTTP_CODE=$(echo "$RESPONSE" | tail -n1)
BODY=$(echo "$RESPONSE" | sed '$d')

if [ "$HTTP_CODE" == "200" ]; then
    echo -e "${GREEN}✅ PASS - Status: $HTTP_CODE${NC}"
    echo "$BODY" | jq '.'
    
    # Verificar 0.30 < probability < 0.60
    PROBABILITY=$(echo "$BODY" | jq -r '.probability')
    if (( $(echo "$PROBABILITY > 0.30 && $PROBABILITY < 0.60" | bc -l) )); then
        echo -e "${GREEN}✅ Probability correcta: 0.30 < $PROBABILITY < 0.60${NC}"
    else
        echo -e "${YELLOW}⚠️  Probability: $PROBABILITY (esperado entre 0.30 y 0.60)${NC}"
    fi
else
    echo -e "${RED}❌ FAIL - Status: $HTTP_CODE${NC}"
fi

echo ""
echo "============================================"
echo ""
echo -e "${GREEN}✅ Tests completados!${NC}"
echo ""

#!/bin/bash

URL="http://localhost:8083/rewards/points/1"
REQUESTS=50
OUTPUT_FILE="latency_results.txt"

echo "Running $REQUESTS requests to $URL"
echo "----------------------------------"

> "$OUTPUT_FILE"

for i in $(seq 1 $REQUESTS); do
    t=$(curl -s -o /dev/null -w "%{time_total}" "$URL")
    echo "$t" >> "$OUTPUT_FILE"
    echo "Request $i: $t seconds"
done

echo "----------------------------------"

awk '
BEGIN {
    sum = 0;
    min = 999999;
    max = 0;
}
{
    sum += $1;
    if ($1 < min) min = $1;
    if ($1 > max) max = $1;
}
END {
    avg = sum / NR;
    printf "Results:\n";
    printf "Total Requests: %d\n", NR;
    printf "Average Time: %.6f seconds\n", avg;
    printf "Min Time: %.6f seconds\n", min;
    printf "Max Time: %.6f seconds\n", max;
}
' "$OUTPUT_FILE"
import csv
import os

# Helper function to simulate HMSUtil.round (round to 2 decimals)
def round2(value):
    return round(value + 1e-8, 2)

# Ensure resources folder exists
os.makedirs("src/test/resources", exist_ok=True)

# =========================
# refund_valid.csv
# =========================
refund_valid = [
    (100, 50),
    (200, 199.99),
    (50, 25),
    (500, 500),
    (100, 0.01)
]

with open("src/test/resources/refund_valid.csv", "w", newline="") as f:
    writer = csv.writer(f)
    writer.writerow(["initial", "refund", "expectedRemaining"])
    for initial, refund in refund_valid:
        remaining = round2(initial - refund)
        writer.writerow([initial, refund, remaining])

# =========================
# refund_invalid.csv
# =========================
refund_invalid = [
    (100, 200),
    (50, 60),
    (10, 11),
    (200, 201),
    (30, 31)
]

with open("src/test/resources/refund_invalid.csv", "w", newline="") as f:
    writer = csv.writer(f)
    writer.writerow(["initial", "refund"])
    for initial, refund in refund_invalid:
        writer.writerow([initial, refund])

print("✅ refund CSV files generated successfully.")

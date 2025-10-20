import csv
import os

# Helper function to simulate HMSUtil.round (round to 2 decimals)
def round2(value):
    return round(value + 1e-8, 2)

# Ensure resources folder exists
os.makedirs("src/test/resources", exist_ok=True)

# =========================
# acceptPayment_valid.csv
# =========================
accept_payment_valid = [100, 50.5, 200, 0.01, 75]

with open("src/test/resources/acceptPayment_valid.csv", "w", newline="") as f:
    writer = csv.writer(f)
    writer.writerow(["amount", "expected"])
    for amt in accept_payment_valid:
        writer.writerow([amt, round2(amt)])

# =========================
# acceptPayment_invalid.csv
# =========================
accept_payment_invalid = [-10, 0, -50.5, -100, -1]

with open("src/test/resources/acceptPayment_invalid.csv", "w", newline="") as f:
    writer = csv.writer(f)
    writer.writerow(["amount"])
    for amt in accept_payment_invalid:
        writer.writerow([amt])

print("✅ acceptPayment CSV files generated successfully.")

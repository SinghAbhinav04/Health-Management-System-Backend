import json
import random
import urllib.request
import urllib.error

API_URL = "http://localhost:8081/auth/register"

specializations = [
    "Cardiology", "Dermatology", "Endocrinology", "Gastroenterology",
    "Neurology", "Oncology", "Ophthalmology", "Orthopedics",
    "Pediatrics", "Psychiatry", "Pulmonology", "Urology"
]

indian_names = [
    ("Aarav", "Sharma"), ("Vivaan", "Gupta"), ("Aditya", "Verma"),
    ("Vihaan", "Singh"), ("Arjun", "Patel"), ("Sai", "Reddy"),
    ("Reyansh", "Kumar"), ("Ayaan", "Yadav"), ("Krishna", "Mishra"),
    ("Ishaan", "Joshi"), ("Shaurya", "Das"), ("Atharv", "Srivastava")
]

cities = ["Mumbai", "Delhi", "Bangalore", "Hyderabad", "Chennai", "Kolkata", "Pune", "Ahmedabad"]

credentials = []

print(f"Starting registration of {len(specializations)} doctors...")

for i, spec in enumerate(specializations):
    fname, lname = indian_names[i % len(indian_names)]
    # Use a loop index in the email to ensure uniqueness if run multiple times or names repeat
    email = f"{fname.lower()}.{lname.lower()}{i+1}@health.com"
    password = "Password@123"
    
    phone = f"98{random.randint(10000000, 99999999)}"
    
    payload = {
        "firstName": fname,
        "lastName": lname,
        "email": email,
        "password": password,
        "role": "DOCTOR",
        "phoneNumber": phone,
        "gender": random.choice(["MALE", "FEMALE"]),
        "city": random.choice(cities),
        "specialization": spec,
        "qualification": "MBBS, MD",
        "yearsOfExperience": random.randint(5, 25),
        "consultationFee": float(random.randint(500, 2000)),
        "bio": f"Experienced {spec} specialist with a focus on patient care."
    }
    
    headers = {'Content-Type': 'application/json'}
    req = urllib.request.Request(API_URL, data=json.dumps(payload).encode('utf-8'), headers=headers)
    
    try:
        with urllib.request.urlopen(req) as response:
            if response.status == 200:
                print(f"✅ Registered {fname} {lname} ({spec})")
                credentials.append(f"| {spec} | {fname} {lname} | {email} | {password} |")
            else:
                 print(f"⚠️  Registered {fname} {lname} but got status {response.status}")
    except urllib.error.HTTPError as e:
        print(f"❌ Failed to register {fname} {lname} ({spec}): {e.code} - {e.read().decode()}")
    except Exception as e:
        print(f"❌ Error registering {fname} {lname} ({spec}): {e}")

# Write credentials to file
with open("DOCTOR_CREDENTIALS.md", "w") as f:
    f.write("# Doctor Credentials\n\n")
    f.write("Generated auto-login credentials for testing.\n\n")
    f.write("| Specialization | Name | Email | Password |\n")
    f.write("|---|---|---|---|\n")
    for cred in credentials:
        f.write(cred + "\n")

print(f"\n🎉 Successfully created {len(credentials)} doctors.")
print("Credentials saved to DOCTOR_CREDENTIALS.md")

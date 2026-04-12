import requests
import time

BASE = 'http://localhost:4567'

def seed():
    sample = [
        {'name': 'Aspirin', 'quantity': 100},
        {'name': 'Paracetamol', 'quantity': 200},
        {'name': 'Cough Syrup', 'quantity': 50},
    ]
    for s in sample:
        try:
            r = requests.post(f"{BASE}/api/medicine", json=s, timeout=5)
            print(r.status_code, r.text)
        except Exception as e:
            print('Error seeding:', e)
        time.sleep(0.2)

if __name__ == '__main__':
    seed()
    #seed

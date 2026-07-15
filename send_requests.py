import json
import urllib.request
import urllib.error

base = 'http://localhost:8080/api/employees'
payload_create = {
    'firstName': 'Alice',
    'lastName': 'Johnson',
    'email': 'alice.johnson@example.com',
    'department': 'Engineering',
    'salary': 120000.0,
}
payload_update = {
    'firstName': 'Alice',
    'lastName': 'Smith',
    'email': 'alice.smith@example.com',
    'department': 'Platform',
    'salary': 130000.0,
}

for method, path, body in [
    ('POST', base, payload_create),
    ('GET', base + '/1', None),
    ('PUT', base + '/1', payload_update),
    ('DELETE', base + '/1', None),
]:
    req = urllib.request.Request(path, method=method)
    if body is not None:
        data = json.dumps(body).encode('utf-8')
        req.add_header('Content-Type', 'application/json')
        req.data = data
    try:
        with urllib.request.urlopen(req) as response:
            print(method, path, response.status)
    except urllib.error.HTTPError as e:
        print(method, path, e.code, e.read().decode('utf-8'))

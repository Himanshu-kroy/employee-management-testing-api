from pathlib import Path
content = """Sample application logs for CRUD operations:

POST /api/employees -> Employee created
GET /api/employees/1 -> Employee retrieved
PUT /api/employees/1 -> Employee updated
DELETE /api/employees/1 -> Employee deleted
GET /api/employees/999 -> Employee not found

Service log entries:
INFO  Employee created: 1
INFO  Employee retrieved: 1
INFO  Employee updated: 1
INFO  Employee deleted: 1
WARN  Employee not found with id: 999
"""
Path("sample-logs.txt").write_text(content, encoding="utf-8")

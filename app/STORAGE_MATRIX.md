# Storage Options Matrix

This table compares different storage options for our Task Management app.

| Storage Option | Data Type | Storage Capacity | ACID Support | Backup Difficulty | Example in this App |
|----------------|-----------|----------------|--------------|-----------------|-------------------|
| Files | Unstructured (images, PDFs) | Limited by device storage | No | Medium | Store image attachments for tasks |
| DataStore | Structured (key-value pairs) | Small (preferences, settings) | Yes | Easy | Store user preferences like dark mode |
| Room | Structured (tables/relations) | Depends on device, supports larger datasets | Yes | Medium | Store Projects, Tasks, Users, Attachments |

## Explanation

- **Files** are best for unstructured data such as images or PDFs. They do not provide ACID guarantees, so transactions are not safe.
- **DataStore** is designed for small, structured key-value data, like user preferences or app settings. It supports ACID operations and is easy to back up.
- **Room** is a structured relational database built on SQLite. It is ideal for storing Projects, Tasks, Users, and Attachments. It supports ACID operations and allows complex queries, relationships, and type converters.

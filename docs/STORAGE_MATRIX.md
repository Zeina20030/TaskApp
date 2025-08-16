# Storage Options Matrix
]#| Storage Option | Data Type Stored                  | Storage Capacity Limits                          | ACID Support         | Backup Difficulty | Example in This App                                   |
|----------------|-----------------------------------|--------------------------------------------------|----------------------|-------------------|-------------------------------------------------------|
| **Files**      | Unstructured (images, PDFs, etc.) | Limited by device storage                        | No                   | Medium            | Store image or PDF attachments for tasks              |
| **DataStore**  | Structured (key-value or proto)   | Small to medium (~1MB for Preferences DataStore) | Yes (atomic updates) | Easy              | Store user preferences like dark mode, sorting option |
| **Room**       | Structured (tables/objects)       | Large, limited by device storage                 | Yes                  | Medium            | Store Projects, Tasks, Users, Attachments             |

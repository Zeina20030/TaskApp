# MyTask App

This project uses Room, Flow, and LiveData to practice database operations.

In the `ProjectDao`, I wrote two versions of the same query:
- `suspend fun getAllProjectsOnce()` → returns a one-time snapshot of the projects.
- `fun getAllProjectsFlow()` → keeps observing the database and emits updates whenever data changes.

I also tested performance (`@Query` vs `@RawQuery`) and found that raw SQL was slightly faster, but Room queries are safer and easier to maintain.  
See `PerformanceReport.md` for details.

# Engineering Rules

- Do not generate God Classes.
- Maximum 250 LOC per class.
- Prefer composition over inheritance.
- Follow SOLID principles.
- Use immutable objects whenever possible.
- Every public method must have JavaDoc.
- Every service must have unit tests.
- Do not use static state.
- Avoid duplicated logic.
- Keep methods under 30 lines whenever possible.
- Use meaningful commit-sized implementations.
- **Exception Handling:** Use Custom Runtime Exceptions (e.g., `InsufficientBalanceException`) instead of throwing or catching generic `Exception`.
- **Logging:** Use standard `java.util.logging.Logger` or `slf4j` for application flow instead of `System.out.println()`. Restrict `System.out.print` strictly for CLI/UI interaction.
- **Design Pattern Justification:** Any implementation of a Design Pattern must include a JavaDoc class-level comment explaining *WHY* the pattern was chosen for that specific problem.
# Reproducer for PageSerializationMode.VIA_DTO

When having `@EnableSpringDataWebSupport(pageSerializationMode = VIA_DTO)` enabled the
`Page<T>` response should be serialized to `PagedModel`.
But it's returning the `Page<T>` directly.

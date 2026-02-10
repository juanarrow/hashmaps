public interface CRUD<T> {
    public boolean create(T object);
    public T[] requestAll();
    public T[] requestById(String id);
    public T update(String id, T object);
    public T delete(String id);
}

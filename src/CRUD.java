public interface CRUD<T> {
    public boolean create(T object);
    public T[] requestAll();
    public T requestById(int id);
    public T update(int id, T object);
    public T delete(int id);
}

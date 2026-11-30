package quickkart.service;

public interface Searchable<T> {

    T searchById(int id);

}
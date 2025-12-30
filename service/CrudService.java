package service;

import model.Rental;

public interface CrudService {
    void create(Rental r);
    void read();
    void update(String kode, int jam);
    void delete(String kode);
}

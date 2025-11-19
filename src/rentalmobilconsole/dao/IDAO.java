/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package rentalmobilconsole.dao;

import java.util.List;

/**
 *
 * @author Adedwi
 */
public interface IDAO<T> {
    List<T> getAll();
    T findById(int id);
    void insert(T obj);
    void update(T obj);
    void delete(int id);
}

package repository;

import model.*;
import java.util.*;
import java.time.*;
public class UserRepository {
    private static final Map<Long, User> data = new HashMap<>();
    private static long nextId = 1;
    public User create(String name) { User u = new User(nextId++, name); data.put(u.getUserId(), u); return u; }
    public Optional<User> findById(long id) { return Optional.ofNullable(data.get(id)); }
    public List<User> findAll() { return new ArrayList<>(data.values()); }
}

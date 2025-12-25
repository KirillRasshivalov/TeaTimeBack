package algo.teatimeback.repositories;


import algo.teatimeback.dto.RegisterRequest;

public interface Datasource {

    void addUser(RegisterRequest user);

}

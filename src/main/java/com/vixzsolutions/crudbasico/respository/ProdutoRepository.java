package com.vixzsolutions.crudbasico.respository;
import com.vixzsolutions.crudbasico.model.*;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface ProdutoRepository extends JpaRepository<Produto, Long> {
    
}

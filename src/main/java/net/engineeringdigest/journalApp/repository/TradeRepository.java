package net.engineeringdigest.journalApp.repository;

import net.engineeringdigest.journalApp.entity.Order;
import net.engineeringdigest.journalApp.entity.Trade;
import org.bson.types.ObjectId;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Component;

@Component
public interface TradeRepository extends MongoRepository<Trade, ObjectId> {

    Page<Trade> findAll(Pageable pageable);

}

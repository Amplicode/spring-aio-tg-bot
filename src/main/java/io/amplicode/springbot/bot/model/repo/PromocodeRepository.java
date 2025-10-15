package io.amplicode.springbot.bot.model.repo;

import io.amplicode.springbot.bot.model.Promocode;
import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.ListCrudRepository;

import java.util.Optional;

public interface PromocodeRepository extends ListCrudRepository<Promocode, Long> {
	@Query("SELECT * FROM promocode WHERE is_activated = false ORDER BY RANDOM() LIMIT 1 FOR UPDATE")
	Optional<Promocode> findRandomUnsedPromo();
}
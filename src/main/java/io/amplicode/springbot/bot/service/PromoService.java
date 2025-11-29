package io.amplicode.springbot.bot.service;

import io.amplicode.springbot.bot.model.Promocode;
import io.amplicode.springbot.bot.model.repo.PromocodeRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class PromoService {

	private final PromocodeRepository promocodeRepository;

	public PromoService(PromocodeRepository promocodeRepository) {
		this.promocodeRepository = promocodeRepository;
	}

	@Transactional
	public String getAndActivatePromocode() {
		Optional<Promocode> promo = promocodeRepository.findRandomUnusedPromo();
		
		if (promo.isPresent()) {
			Promocode promocode = promo.get();
			promocode.setIsActivated(true);
			promocodeRepository.save(promocode);
			
			return promocode.getCode();
		}
		
		return null;
	}
}

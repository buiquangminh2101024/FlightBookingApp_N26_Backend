package iuh.fit.se.services.impl;

import iuh.fit.se.dto.request.SearchRequest;
import iuh.fit.se.dto.respone.SearchRespone;
import iuh.fit.se.repositories.FlightInstanceRepository;
import iuh.fit.se.services.SearchService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

@Service
@FieldDefaults(makeFinal = true)
@RequiredArgsConstructor
public class SearchServiceImpl implements SearchService {
    private FlightInstanceRepository repository;

    public SearchRespone findCustom(SearchRequest request) {
        return null;
    }
}

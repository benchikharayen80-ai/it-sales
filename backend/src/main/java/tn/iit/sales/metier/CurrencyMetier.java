package tn.iit.sales.metier;

import tn.iit.sales.dto.CurrencyDto;

import java.util.List;

public interface CurrencyMetier {
    List<CurrencyDto> findAll();
    CurrencyDto create(CurrencyDto dto);
    CurrencyDto update(Long id, CurrencyDto dto);
    void delete(Long id);
}
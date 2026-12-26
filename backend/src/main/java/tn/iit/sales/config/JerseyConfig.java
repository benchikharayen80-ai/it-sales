package tn.iit.sales.config;

import jakarta.ws.rs.ApplicationPath;
import org.glassfish.jersey.server.ResourceConfig;
import org.springframework.stereotype.Component;
import tn.iit.sales.exception.ConflictMapper;
import tn.iit.sales.exception.NotFoundMapper;
import tn.iit.sales.services.*;

@Component
@ApplicationPath("/api")
public class JerseyConfig extends ResourceConfig {
    public JerseyConfig() {
        register(ClientServiceImpl.class);
        register(NotFoundMapper.class);
        register(ConflictMapper.class);
        register(CategoryServiceImpl.class);
        register(ProductServiceImpl.class);
        register(CurrencyServiceImpl.class);
        register(PaymentServiceImpl.class);
        register(InvoiceServiceImpl.class);
        register(StatisticsServiceImpl.class);
    }
}
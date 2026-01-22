package fr.rourou.tierlistcleanarchi.infrastructure.bootstrap.seeding;

import org.apache.commons.lang3.NotImplementedException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public abstract class Seeder {
    private static final Logger logger = LoggerFactory.getLogger(Seeder.class);

    public void seed() {
        throw new NotImplementedException();
    }

    Logger getLogger() {
        return logger;
    }
}

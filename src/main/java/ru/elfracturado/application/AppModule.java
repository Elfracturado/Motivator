package ru.elfracturado.application;

import com.google.inject.AbstractModule;
import com.google.inject.Scopes;
import org.jooq.DSLContext;
import ru.elfracturado.repository.AffirmationsRepository;
import ru.elfracturado.repository.BadHabitsRepository;
import ru.elfracturado.repository.DbConnection;
import ru.elfracturado.repository.GoalRepository;
import ru.elfracturado.repository.inmemory.InMemoryAffirmationsRepository;
import ru.elfracturado.repository.inmemory.InMemoryBadHabitsRepository;
import ru.elfracturado.repository.sqlite.SQLiteGoalRepository;

public class AppModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(GoalRepository.class).to(SQLiteGoalRepository.class).in(Scopes.SINGLETON);
        bind(BadHabitsRepository.class).to(InMemoryBadHabitsRepository.class).in(Scopes.SINGLETON);
        bind(AffirmationsRepository.class).to(InMemoryAffirmationsRepository.class).in(Scopes.SINGLETON);
        DSLContext dsl = DbConnection.createContext();
        bind(DSLContext.class).toInstance(dsl);

    }
}

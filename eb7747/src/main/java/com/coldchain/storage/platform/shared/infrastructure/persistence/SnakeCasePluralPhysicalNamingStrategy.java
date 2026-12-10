package com.coldchain.storage.platform.shared.infrastructure.persistence;

import org.hibernate.boot.model.naming.CamelCaseToUnderscoresNamingStrategy;
import org.hibernate.boot.model.naming.Identifier;
import org.hibernate.engine.jdbc.env.spi.JdbcEnvironment;
import java.util.Locale;

public class SnakeCasePluralPhysicalNamingStrategy extends CamelCaseToUnderscoresNamingStrategy {
    @Override public Identifier toPhysicalTableName(Identifier name, JdbcEnvironment environment) {
        if (name == null) return null;
        Identifier converted = super.toPhysicalTableName(name, environment);
        String value = converted.getText().toLowerCase(Locale.ROOT);
        if (!value.endsWith("s")) value = value.endsWith("y") ? value.substring(0, value.length()-1)+"ies" : value+"s";
        return Identifier.toIdentifier(value, converted.isQuoted());
    }
}

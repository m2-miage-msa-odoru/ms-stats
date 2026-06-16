package fello.miage.messaging.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.rabbit.config.SimpleRabbitListenerContainerFactory;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.support.converter.DefaultJackson2JavaTypeMapper;
import org.springframework.amqp.support.converter.Jackson2JavaTypeMapper;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Déclare les exchanges/queues/bindings consommés par ms-stats et configure
 * le convertisseur JSON (avec support des dates Java 8 et déduction du type
 * à partir de la signature du listener — découplage cross-service).
 */
@Configuration
public class RabbitMQConfig {

    // ── Exchanges (mêmes noms que ceux déclarés par les services émetteurs) ──
    // ms-user publie sur "user.events.exchange" (valeur fournie par le config-server)
    public static final String USER_EXCHANGE = "user.events.exchange";
    public static final String COURS_EXCHANGE = "cours.events";
    public static final String COMPETITION_EXCHANGE = "competition.events";
    public static final String BADGE_EXCHANGE = "badge.events";

    // ── Routing keys ──
    public static final String RK_USER_REGISTERED = "user.registered";
    public static final String RK_USER_EXPERTISE = "user.expertise.updated";
    public static final String RK_COURS_CREATED = "cours.created";
    public static final String RK_COMPETITION_CREATED = "competition.created";
    public static final String RK_RESULTAT_CREATED = "competition.resultat.created";
    public static final String RK_BADGEAGE_CREATED = "badge.badgeage.created";

    // ── Queues propres à ms-stats ──
    public static final String Q_USER_REGISTERED = "stats.user.registered.queue";
    public static final String Q_USER_EXPERTISE = "stats.user.expertise.queue";
    public static final String Q_COURS = "stats.cours.queue";
    public static final String Q_COMPETITION = "stats.competition.queue";
    public static final String Q_RESULTAT = "stats.resultat.queue";
    public static final String Q_BADGEAGE = "stats.badgeage.queue";

    @Bean public TopicExchange userEventsExchange() { return new TopicExchange(USER_EXCHANGE); }
    @Bean public TopicExchange coursEventsExchange() { return new TopicExchange(COURS_EXCHANGE); }
    @Bean public TopicExchange competitionEventsExchange() { return new TopicExchange(COMPETITION_EXCHANGE); }
    @Bean public TopicExchange badgeEventsExchange() { return new TopicExchange(BADGE_EXCHANGE); }

    @Bean public Queue userRegisteredQueue() { return new Queue(Q_USER_REGISTERED, true); }
    @Bean public Queue userExpertiseQueue() { return new Queue(Q_USER_EXPERTISE, true); }
    @Bean public Queue coursQueue() { return new Queue(Q_COURS, true); }
    @Bean public Queue competitionQueue() { return new Queue(Q_COMPETITION, true); }
    @Bean public Queue resultatQueue() { return new Queue(Q_RESULTAT, true); }
    @Bean public Queue badgeageQueue() { return new Queue(Q_BADGEAGE, true); }

    @Bean public Binding bindUserRegistered() {
        return BindingBuilder.bind(userRegisteredQueue()).to(userEventsExchange()).with(RK_USER_REGISTERED);
    }
    @Bean public Binding bindUserExpertise() {
        return BindingBuilder.bind(userExpertiseQueue()).to(userEventsExchange()).with(RK_USER_EXPERTISE);
    }
    @Bean public Binding bindCours() {
        return BindingBuilder.bind(coursQueue()).to(coursEventsExchange()).with(RK_COURS_CREATED);
    }
    @Bean public Binding bindCompetition() {
        return BindingBuilder.bind(competitionQueue()).to(competitionEventsExchange()).with(RK_COMPETITION_CREATED);
    }
    @Bean public Binding bindResultat() {
        return BindingBuilder.bind(resultatQueue()).to(competitionEventsExchange()).with(RK_RESULTAT_CREATED);
    }
    @Bean public Binding bindBadgeage() {
        return BindingBuilder.bind(badgeageQueue()).to(badgeEventsExchange()).with(RK_BADGEAGE_CREATED);
    }

    // ── Converter JSON (dates Java 8 + déduction de type via la signature du listener) ──
    @Bean
    public Jackson2JsonMessageConverter jsonMessageConverter() {
        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.registerModule(new JavaTimeModule());
        objectMapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);

        Jackson2JsonMessageConverter converter = new Jackson2JsonMessageConverter(objectMapper);
        DefaultJackson2JavaTypeMapper typeMapper = new DefaultJackson2JavaTypeMapper();
        // Ignore l'en-tête __TypeId__ envoyé par les producteurs : on déduit le type
        // depuis le paramètre de la méthode @RabbitListener (classes locales à ms-stats).
        typeMapper.setTypePrecedence(Jackson2JavaTypeMapper.TypePrecedence.INFERRED);
        typeMapper.setTrustedPackages("*");
        converter.setJavaTypeMapper(typeMapper);
        return converter;
    }

    @Bean
    public SimpleRabbitListenerContainerFactory rabbitListenerContainerFactory(
            ConnectionFactory connectionFactory, Jackson2JsonMessageConverter jsonMessageConverter) {
        SimpleRabbitListenerContainerFactory factory = new SimpleRabbitListenerContainerFactory();
        factory.setConnectionFactory(connectionFactory);
        factory.setMessageConverter(jsonMessageConverter);
        return factory;
    }
}

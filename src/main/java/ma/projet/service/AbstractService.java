package ma.projet.service;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.transaction.annotation.Transactional; // Nécessaire pour les opérations qui modifient la BDD
import java.lang.reflect.ParameterizedType;
import java.util.List;

// NOTE IMPORTANTE: Cette classe est abstraite et ne doit pas être annotée avec @Service.
// Seules les classes concrètes (ex: ProduitService) qui l'étendent le seront.
public abstract class AbstractService<T> {

    // Spring injecte l'EntityManager configuré via application.properties.
    @PersistenceContext
    private EntityManager entityManager;

    // Détermine le type d'entité générique (T) au runtime.
    private final Class<T> entityClass;

    @SuppressWarnings("unchecked")
    public AbstractService() {
        // Récupère la classe réelle de T
        this.entityClass = (Class<T>) ((ParameterizedType) getClass().getGenericSuperclass()).getActualTypeArguments()[0];
    }

    /**
     * Fournit l'accès à l'EntityManager pour les classes enfants.
     */
    protected EntityManager getEntityManager() {
        return this.entityManager;
    }

    // ====================================================================
    // Méthodes CRUD de base
    // ====================================================================

    /**
     * Enregistre une nouvelle entité. Nécessite une transaction.
     */
    @Transactional
    public T create(T entity) {
        getEntityManager().persist(entity);
        return entity;
    }

    /**
     * Met à jour une entité existante. Nécessite une transaction.
     */
    @Transactional
    public T update(T entity) {
        return getEntityManager().merge(entity);
    }

    /**
     * Supprime une entité par son objet. Nécessite une transaction.
     */
    @Transactional
    public void delete(T entity) {
        // S'assurer que l'entité est gérée avant de la supprimer
        if (getEntityManager().contains(entity)) {
            getEntityManager().remove(entity);
        } else {
            // Si l'entité est détachée, la trouver par ID pour la supprimer
            T managedEntity = getEntityManager().find(entityClass, getEntityId(entity));
            if (managedEntity != null) {
                getEntityManager().remove(managedEntity);
            }
        }
    }

    /**
     * Récupère une entité par son ID. Ne nécessite pas de transaction.
     */
    public T findById(Object id) {
        return getEntityManager().find(entityClass, id);
    }

    /**
     * Récupère toutes les entités de ce type. Ne nécessite pas de transaction.
     */
    public List<T> findAll() {
        return getEntityManager().createQuery("SELECT e FROM " + entityClass.getSimpleName() + " e", entityClass)
                .getResultList();
    }

    /**
     * Méthode abstraite pour récupérer l'ID d'une entité.
     * Doit être implémentée par les classes enfants (ou utiliser une autre stratégie si vous avez une base PK commune).
     */
    protected abstract Object getEntityId(T entity);
}
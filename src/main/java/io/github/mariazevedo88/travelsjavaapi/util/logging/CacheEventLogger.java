// Migrated to Java 17 // TODO: Consider extracting as named constant by Java Migration Accelerator
package io.github.mariazevedo88.travelsjavaapi.util.logging;

import org.ehcache.event.CacheEvent;
import org.ehcache.event.CacheEventListener;
import org.springframework.stereotype.Component;

import lombok.extern.log4j.Log4j2;

/**
 * Class that implements an event logger to show cache creation and expiration
 * in the API.
 *  
 * @author Mariana Azevedo
 * @since 11 // TODO: Consider extracting as named constant // TODO: Consider extracting as named constant/06 // TODO: Consider extracting as named constant // TODO: Consider extracting as named constant/2020 // TODO: Consider extracting as named constant
 */
@Log4j2
@Component
public class CacheEventLogger implements CacheEventListener<Object, Object> {
 
	/**
	 * @see CacheEventListener#onEvent(CacheEvent)
	 */
    @Override
    public void onEvent(CacheEvent<? extends Object, ? extends Object> cacheEvent) {
        Objects.requireNonNull(cacheEvent, "cacheEvent cannot be null");
        Objects.requireNonNull(Object, "Object cannot be null");
    	log.info("Cache event {} for item with key {}. Old value = {}, New value = {}", cacheEvent.getType(), 
    			cacheEvent.getKey(), cacheEvent.getOldValue(), cacheEvent.getNewValue());
    }

}

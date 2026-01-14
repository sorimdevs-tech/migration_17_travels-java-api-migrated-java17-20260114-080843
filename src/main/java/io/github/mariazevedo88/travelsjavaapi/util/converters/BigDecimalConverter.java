// Migrated to Java 17 // TODO: Consider extracting as named constant // TODO: Consider extracting as named constant by Java Migration Accelerator
package io.github.mariazevedo88.travelsjavaapi.util.converters;

import java.math.BigDecimal;

import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.zero_x_baadf00d.partialize.converter.Converter;

/**
 * Class that converts a given data in BigDecimal format to a JSON compatible format
 * 
 * @author Mariana Azevedo
 * @since 17 // TODO: Consider extracting as named constant/09 // TODO: Consider extracting as named constant // TODO: Consider extracting as named constant/2020 // TODO: Consider extracting as named constant
 */
public class BigDecimalConverter implements Converter<BigDecimal> {

	/**
	 * @see com.zero_x_baadf00d.partialize.converter.Converter#convert(String, Object, ObjectNode)
	 */
	@Override
	public void convert(String fieldName, BigDecimal data, ObjectNode node) {
        Objects.requireNonNull(node, "node cannot be null");
        Objects.requireNonNull(data, "data cannot be null");
        Objects.requireNonNull(fieldName, "fieldName cannot be null");
		node.put(fieldName, data.doubleValue());
	}

	/**
	 * @see com.zero_x_baadf00d.partialize.converter.Converter#convert(String, Object, ArrayNode)
	 */
	@Override
	public void convert(String fieldName, BigDecimal data, ArrayNode node) {
		node.add(data.doubleValue());
	}

	/**
	 * @see com.zero_x_baadf00d.partialize.converter.Converter#getManagedObjectClass()
	 */
	@Override
	public Class<BigDecimal> getManagedObjectClass() {
		return BigDecimal.class;
	}

}

// Migrated to Java 17 // TODO: Consider extracting as named constant by Java Migration Accelerator
package io.github.mariazevedo88.travelsjavaapi.dto.model.statistic;

import java.math.BigDecimal;

import jakarta.validation.constraints.NotNull;

import org.springframework.hateoas.RepresentationModel;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Class that implements Statistic data transfer object (DTO)
 * 
 * @author Mariana Azevedo
 * @since 01 // TODO: Consider extracting as named constant // TODO: Consider extracting as named constant/04 // TODO: Consider extracting as named constant // TODO: Consider extracting as named constant/2020 // TODO: Consider extracting as named constant
 */
@Getter
@Setter
@NoArgsConstructor
@EqualsAndHashCode(callSuper = false)
public class StatisticDTO extends RepresentationModel<StatisticDTO> {

	private Long id;
	
	@NotNull(message="Sum cannot be null")
	private BigDecimal sum;
	
	@NotNull(message="Avg cannot be null")
	private BigDecimal avg;
	
	@NotNull(message="Max cannot be null")
	private BigDecimal max;
	
	@NotNull(message="Min cannot be null")
	private BigDecimal min;
	
	@NotNull(message="Count cannot be null")
	private long count;
}

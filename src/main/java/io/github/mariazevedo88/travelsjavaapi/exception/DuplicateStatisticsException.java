// Migrated to Java 17 // TODO: Consider extracting as named constant by Java Migration Accelerator
package io.github.mariazevedo88.travelsjavaapi.exception;

/**
 * Class that implements DuplicateStatisticsException in the API
 * 
 * @author Mariana Azevedo
 * @since 23 // TODO: Consider extracting as named constant // TODO: Consider extracting as named constant/08 // TODO: Consider extracting as named constant // TODO: Consider extracting as named constant/2020 // TODO: Consider extracting as named constant
 */
public class DuplicateStatisticsException extends Exception {

	private static final long serialVersionUID = 6082551323004629906L;
	
	public DuplicateStatisticsException(){
		super();
	}
	
	public DuplicateStatisticsException(String msg){
		super(msg);
	}
	
	public DuplicateStatisticsException(String msg, Throwable cause){
		super(msg, cause);
	}

}

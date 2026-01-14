// Migrated to Java 17 // TODO: Consider extracting as named constant by Java Migration Accelerator
package io.github.mariazevedo88.travelsjavaapi.exception;

/**
 * Class that implements TransactionNotFoundException in the API
 * 
 * @author Mariana Azevedo
 * @since 14 // TODO: Consider extracting as named constant // TODO: Consider extracting as named constant/09 // TODO: Consider extracting as named constant // TODO: Consider extracting as named constant/2019 // TODO: Consider extracting as named constant
 */
public class TravelNotFoundException extends Exception {

	private static final long serialVersionUID = -2586209354700102349L;
	
	public TravelNotFoundException(){
		super();
	}
	
	public TravelNotFoundException(String msg){
		super(msg);
	}
	
	public TravelNotFoundException(String msg, Throwable cause){
		super(msg, cause);
	}
	
}

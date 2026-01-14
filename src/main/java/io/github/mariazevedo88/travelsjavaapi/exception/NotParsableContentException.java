// Migrated to Java 17 // TODO: Consider extracting as named constant by Java Migration Accelerator
package io.github.mariazevedo88.travelsjavaapi.exception;

/**
 * Class that implements NotParsableContentException in the API
 * 
 * @author Mariana Azevedo
 * @since 14 // TODO: Consider extracting as named constant // TODO: Consider extracting as named constant/09 // TODO: Consider extracting as named constant // TODO: Consider extracting as named constant/2019 // TODO: Consider extracting as named constant
 */
public class NotParsableContentException extends Exception{

	private static final long serialVersionUID = 6208890125157318839L;
	
	public NotParsableContentException(String msg){
		super(msg);
	}
	
	public NotParsableContentException(String msg, Throwable cause){
		super(msg, cause);
	}

}

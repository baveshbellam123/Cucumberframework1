package TestRunner;

public @interface CucumberOptions {

	String features();

	String[] glue();

	String[] plugin();

	boolean monochrome();

	boolean publish();

}

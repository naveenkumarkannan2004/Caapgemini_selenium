package Demo;

import org.testng.Assert;
import org.testng.annotations.Test;

import orange_pom_base.base_class;

public class testcase6 extends base_class{
	@Test
	public void termination_test() throws InterruptedException {
		dbg.clickPimlink();
		pc.clickConfiguration();
		pc.clickTermination();
		pc.clickAdd();
		pc.sendReason("valikuthu");
		pc.clickSave();
		boolean c=pc.verifyTerminationReason("valikuthu");
		Assert.assertTrue(c,"not added");
		System.out.println("added");
	}
}

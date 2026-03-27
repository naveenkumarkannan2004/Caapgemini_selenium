package Demo;

import org.testng.Assert;
import org.testng.annotations.Test;

import orange_pom_base.base_class;

public class testcase2 extends base_class {
	@Test
	public void testMethod() {
		dbg.clickRecruitmentlink();
		ac.clickAddButton();
		ac.addCandidate("bhai", "hari", "ashwin", "ramana@gmail.com", "12345");
		ac.verifyCandidate();
		boolean b=ac.ValidateCandidateList();
		Assert.assertTrue(b,"not verified");
		System.out.println("Verified");
		

	}
	

}

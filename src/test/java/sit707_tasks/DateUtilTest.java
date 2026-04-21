package sit707_tasks;

import java.util.Random;

import org.junit.Assert;
import org.junit.Test;


/**
 * @author Ahsan Habib
 */
public class DateUtilTest {
	
	@Test
	public void testStudentIdentity() {
		String studentId = "222156077";
		Assert.assertNotNull("Student ID is null", studentId);
	}

	@Test
	public void testStudentName() {
		String studentName = "Amelia";
		Assert.assertNotNull("Student name is null", studentName);
	}

	@Test
	public void testMaxJanuary31ShouldIncrementToFebruary1() {
		// January max boundary area: max+1
		DateUtil date = new DateUtil(31, 1, 2024);
        System.out.println("january31ShouldIncrementToFebruary1 > " + date);
        date.increment();
        System.out.println(date);
        Assert.assertEquals(2, date.getMonth());
        Assert.assertEquals(1, date.getDay());
	}
	
	@Test
	public void testMaxJanuary31ShouldDecrementToJanuary30() {
		// January max boundary area: max-1
		DateUtil date = new DateUtil(31, 1, 2024);
        System.out.println("january31ShouldDecrementToJanuary30 > " + date);
        date.decrement();
        System.out.println(date);
        Assert.assertEquals(30, date.getDay());
        Assert.assertEquals(1, date.getMonth());
	}
	
	@Test
	public void testNominalJanuary() {
		int rand_day_1_to_31 = 1 + new Random().nextInt(31);
        DateUtil date = new DateUtil(rand_day_1_to_31, 1, 2024);
        System.out.println("testJanuaryNominal > " + date);
        date.increment();
        System.out.println(date);
	}
	
	/*
	 * Complete below test cases.
	 */
	
	@Test
	public void testMinJanuary1ShouldIncrementToJanuary2() {
		// Code here
		// January min boundary area: min+1
		DateUtil date = new DateUtil(1, 1, 2024);
        System.out.println("january1ShouldIncrementToJanuary2 > " + date);
        date.increment();
        System.out.println(date);
        Assert.assertEquals(1, date.getMonth());
        Assert.assertEquals(2, date.getDay());
	}
	
	@Test
	public void testMinJanuary1ShouldDecrementToDecember31() {
		// Code here
		// January min boundary area: min-1
		DateUtil date = new DateUtil(1, 1, 2024);
        System.out.println("january1ShouldDecrementToDecember31 > " + date);
        date.decrement();
        System.out.println(date);
        Assert.assertEquals(31, date.getDay());
        Assert.assertEquals(12, date.getMonth());
	}
	
	/*
	 * Write tests for rest months of year 2024.
	 */
	
	//========================================================
	// TEST CASES FOR GREEN TABLE - DECREMENT 
	//========================================================
	@Test
	public void testMinJune1ShouldDecrementToMay31() {
		// June min day boundary area: min
		DateUtil date = new DateUtil(1, 6, 1994);
        System.out.println("June1ShouldDecrementToMay31 > " + date);
        date.decrement();
        System.out.println(date);
        Assert.assertEquals(31, date.getDay());
        Assert.assertEquals(5, date.getMonth());
	}
	
	@Test
	public void testMinJune2ShouldDecrementToJune1() {
		// June min day boundary area: min+1
		DateUtil date = new DateUtil(2, 6, 1994);
        System.out.println("June2ShouldDecrementToJune1 > " + date);
        date.decrement();
        System.out.println(date);
        Assert.assertEquals(1, date.getDay());
        Assert.assertEquals(6, date.getMonth());
	}
	
	@Test
	public void testNominalJune15ShouldDecrementToJune14() {
		// June nominal value = midway point
		DateUtil date = new DateUtil(15, 6, 1994);
        System.out.println("June15ShouldDecrementToJune14 > " + date);
        date.decrement();
        System.out.println(date);
        Assert.assertEquals(14, date.getDay());
        Assert.assertEquals(6, date.getMonth());
	}
	
	@Test
	public void testMaxJune30ShouldDecrementToJune29() {
		// June max day boundary area: max
		DateUtil date = new DateUtil(30, 6, 1994);
        System.out.println("June30ShouldDecrementToJune29 > " + date);
        date.decrement();
        System.out.println(date);
        Assert.assertEquals(29, date.getDay());
        Assert.assertEquals(6, date.getMonth());
	}
	
	@Test
	public void testMaxDecrementJune31ShouldBeInvalid() {
		// June max day boundary area: max+1
		try{
			DateUtil date = new DateUtil(31, 6, 1994);
			}
		catch(RuntimeException exception) {
			Assert.assertTrue(exception.getMessage().contains("Invalid"));
		}        
	}
	
	@Test
	public void testMinJan15ShouldDecrementToJan14() {
		// Jan min month boundary area: = min
		DateUtil date = new DateUtil(15, 1, 1994);
        System.out.println("Jan15ShouldDecrementToJan14 > " + date);
        date.decrement();
        System.out.println(date);
        Assert.assertEquals(14, date.getDay());
        Assert.assertEquals(1, date.getMonth());
	}
	
	@Test
	public void testMinFeb15ShouldDecrementToFeb14() {
		// Feb min month boundary area: min+1
		DateUtil date = new DateUtil(15, 2, 1994);
        System.out.println("Feb15ShouldDecrementToFeb14 > " + date);
        date.decrement();
        System.out.println(date);
        Assert.assertEquals(14, date.getDay());
        Assert.assertEquals(2, date.getMonth());
	}
	
	@Test
	public void testMaxNov15ShouldDecrementToNov14() {
		// November max month boundary area: max-1
		DateUtil date = new DateUtil(15, 11, 1994);
        System.out.println("Nov15ShouldDecrementToNov14 > " + date);
        date.decrement();
        System.out.println(date);
        Assert.assertEquals(14, date.getDay());
        Assert.assertEquals(11, date.getMonth());
	}
	
	@Test
	public void testMaxDec15ShouldDecrementToDec14() {
		// December max boundary area: max
		DateUtil date = new DateUtil(15, 12, 1994);
        System.out.println("Dec15ShouldDecrementToDec14 > " + date);
        date.decrement();
        System.out.println(date);
        Assert.assertEquals(14, date.getDay());
        Assert.assertEquals(12, date.getMonth());
	}
	
	@Test
	public void testMinJun15AShouldDecrementToJun14() {
		// 1700 min year boundary area: min
		DateUtil date = new DateUtil(15, 6, 1700);
        System.out.println("Jun15AShouldDecrementToJun14 > " + date);
        date.decrement();
        System.out.println(date);
        Assert.assertEquals(14, date.getDay());
        Assert.assertEquals(6, date.getMonth());
	}
	
	@Test
	public void testMinJun15BShouldDecrementToJun14() {
		// 1701 min year boundary area: min+1
		DateUtil date = new DateUtil(15, 6, 1701);
        System.out.println("Jun15BShouldDecrementToJun14 > " + date);
        date.decrement();
        System.out.println(date);
        Assert.assertEquals(14, date.getDay());
        Assert.assertEquals(6, date.getMonth());
	}
	
	@Test
	public void testMaxJun15AShouldDecrementToJun14() {
		// 2023 max boundary area: max-1
		DateUtil date = new DateUtil(15, 6, 2023);
        System.out.println("Jun15AShouldDecrementToJun14 > " + date);
        date.decrement();
        System.out.println(date);
        Assert.assertEquals(14, date.getDay());
        Assert.assertEquals(6, date.getMonth());
	}
	
	@Test
	public void testMaxJun15BShouldDecrementToJun14() {
		// 2024 max boundary area: max
		DateUtil date = new DateUtil(15, 6, 2024);
        System.out.println("Jun15BShouldDecrementToJun14 > " + date);
        date.decrement();
        System.out.println(date);
        Assert.assertEquals(14, date.getDay());
        Assert.assertEquals(6, date.getMonth());
	}
	
	// ========================================================
	// 		TEST CASES FOR ORANGE TABLE - INCREMENT
	// ========================================================
	
	@Test
	public void testMinJun1ShouldIncrementToJun2() {
		// June min day boundary area: min
		DateUtil date = new DateUtil(1, 6, 1994);
        System.out.println("Jun1ShouldIncrementToJun2 > " + date);
        date.increment();
        System.out.println(date);
        Assert.assertEquals(6, date.getMonth());
        Assert.assertEquals(2, date.getDay());
	}

	@Test
	public void testMinJun2ShouldIncrementToJun3() {
		// February min day boundary area: min+1
		DateUtil date = new DateUtil(2, 6, 1994);
        System.out.println("Jun2ShouldIncrementToJun3 > " + date);
        date.increment();
        System.out.println(date);
        Assert.assertEquals(6, date.getMonth());
        Assert.assertEquals(3, date.getDay());
	}
	
	@Test
	public void testNominalJun15ShouldIncrementToJun16() {
		// June nominal value = midway point
		DateUtil date = new DateUtil(15, 6, 1994);
        System.out.println("Jun15ShouldIncrementToJun16 > " + date);
        date.increment();
        System.out.println(date);
        Assert.assertEquals(6, date.getMonth());
        Assert.assertEquals(16, date.getDay());
	}
	
	@Test
	public void testMaxJun30ShouldIncrementToJul1() {
		// June max day boundary area: min
		DateUtil date = new DateUtil(30, 6, 1994);
        System.out.println("Jun30ShouldIncrementToJul1 > " + date);
        date.increment();
        System.out.println(date);
        Assert.assertEquals(7, date.getMonth());
        Assert.assertEquals(1, date.getDay());
	}
	
	@Test
	public void testMaxIncrementJun31ShouldBeInvalid() {
		// June max day boundary area: max+1
		try{
			DateUtil date = new DateUtil(31, 6, 1994);
			}
		catch(RuntimeException exception) {
			Assert.assertTrue(exception.getMessage().contains("Invalid"));
		}
	}
	
	@Test
	public void testMinJan15ShouldIncrementToJan16() {
		// January min month boundary area: min
		DateUtil date = new DateUtil(15, 1, 1994);
        System.out.println("Jan15ShouldIncrementToJan16 > " + date);
        date.increment();
        System.out.println(date);
        Assert.assertEquals(16, date.getDay());
        Assert.assertEquals(1, date.getMonth());
	}
	
	@Test
	public void testMinFeb15ShouldIncrementToFeb16() {
		// February min month boundary area: min+1
		DateUtil date = new DateUtil(15, 2, 1994);
        System.out.println("Feb15ShouldIncrementToFeb16 > " + date);
        date.increment();
        System.out.println(date);
        Assert.assertEquals(16, date.getDay());
        Assert.assertEquals(2, date.getMonth());
	}
	
	@Test
	public void testMaxNov15ShouldIncrementToNov16() {
		// November max month boundary area: max-1
		DateUtil date = new DateUtil(15, 11, 1994);
        System.out.println("Nov15ShouldIncrementToNov16 > " + date);
        date.increment();
        System.out.println(date);
        Assert.assertEquals(16, date.getDay());
        Assert.assertEquals(11, date.getMonth());
	}
	
	@Test
	public void testMaxDec15ShouldIncrementToDec16() {
		// December max month boundary area: max
		DateUtil date = new DateUtil(15, 12, 1994);
        System.out.println("Dec15ShouldIncrementToDec16 > " + date);
        date.increment();
        System.out.println(date);
        Assert.assertEquals(16, date.getDay());
        Assert.assertEquals(12, date.getMonth());
	}
	
	@Test
	public void testMinJun15AShouldIncrementToJun16() {
		// 1700 min year boundary area: min
		DateUtil date = new DateUtil(15, 6, 1700);
        System.out.println("Jun15AShouldIncrementToJun16 > " + date);
        date.increment();
        System.out.println(date);
        Assert.assertEquals(16, date.getDay());
        Assert.assertEquals(6, date.getMonth());
	}
	
	@Test
	public void testMinJun15BShouldIncrementToJun16() {
		// 1701 min year boundary area: min+1
		DateUtil date = new DateUtil(15, 6, 1701);
        System.out.println("Jun15BShouldIncrementToJun16 > " + date);
        date.increment();
        System.out.println(date);
        Assert.assertEquals(16, date.getDay());
        Assert.assertEquals(6, date.getMonth());
	}
	
	@Test
	public void testMaxJun15AShouldIncrementToJun16() {
		// 2023 max year boundary area: max-1
		DateUtil date = new DateUtil(15, 6, 2023);
        System.out.println("Jun15AShouldIncrementToJun16 > " + date);
        date.increment();
        System.out.println(date);
        Assert.assertEquals(16, date.getDay());
        Assert.assertEquals(6, date.getMonth());
	}
	
	@Test
	public void testMaxJun15BShouldIncrementToJun16() {
		// 2024 max year boundary area: max
		DateUtil date = new DateUtil(15, 6, 2024);
        System.out.println("Jun15BShouldIncrementToJun16 > " + date);
        date.increment();
        System.out.println(date);
        Assert.assertEquals(16, date.getDay());
        Assert.assertEquals(6, date.getMonth());
	}
	
}
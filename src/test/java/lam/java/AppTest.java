package lam.java;


import org.junit.jupiter.api.Test;


class RemoveElementTest{

    @Test
    void RemoveElementTest1() {
        RemoveElement removeElementApp = new RemoveElement();
        int[] nums = {3, 2, 2, 3};
        int val = 3;
        int expectedLength = 2;
        int newLength = removeElementApp.removeElement(nums, val);
        assert newLength == expectedLength : "Test failed: Expected length " + expectedLength +
                ", but got " + newLength;
    }
    @Test
    void RemoveElementTest2() {
        RemoveElement removeElementApp = new RemoveElement();
        int[] nums = {0, 1, 2, 2, 3, 0, 4, 2};
        int val = 2;
        int expectedLength = 5;
        int newLength = removeElementApp.removeElement(nums, val);
        assert newLength == expectedLength : "Test failed: Expected length " + expectedLength +
                ", but got " + newLength;
    }
}
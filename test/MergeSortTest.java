import org.junit.Test;
import static org.junit.Assert.*;

public class MergeSortTest {

    // basic case: two sorted arrays of same size
    @Test
    public void testMergeBasic() {
        int[] a = {1, 3, 5};
        int[] b = {2, 4, 6};
        int[] expected = {1, 2, 3, 4, 5, 6};

        assertArrayEquals(expected, MergeSort.merge(a, b));
    }

    // edge case: one array is empty
    @Test
    public void testMergeWithEmptyArray() {
        int[] a = {};
        int[] b = {1, 2, 3};
        int[] expected = {1, 2, 3};

        assertArrayEquals(expected, MergeSort.merge(a, b));
    }

    // test arrays that contain duplicate values
    @Test
    public void testMergeWithDuplicates() {
        int[] a = {1, 2, 2};
        int[] b = {2, 3};
        int[] expected = {1, 2, 2, 2, 3};

        assertArrayEquals(expected, MergeSort.merge(a, b));
    }

    // test when arrays are different lengths
    @Test
    public void testDifferentSizes() {
        int[] a = {1};
        int[] b = {2, 3, 4, 5};
        int[] expected = {1, 2, 3, 4, 5};

        assertArrayEquals(expected, MergeSort.merge(a, b));
    }
}

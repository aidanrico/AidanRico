package practice1;

public class NumberMatrix {

	private int[][] matrix;
	
	public NumberMatrix(int [][] matrix) {
		this.matrix = matrix;
	}

	public int[][] getMatrix() {
		return matrix;
	}

	public void setMatrix(int[][] matrix) {
		this.matrix = matrix;
	}
	
	//a
	public void printMatrix() {
		for(int row = 0; row < matrix.length; row++) {
			for (int col = 0; col < matrix[0].length; col++) {
				System.out.print(matrix[row][col] + " ");
			}
			System.out.println();
		}
	}
	
	//b
	public void shiftMatrix(int num) {
		for (int row = matrix.length - 1; row > 0; row--) {
			int lastValue = matrix[row - 1][matrix[row].length - 1];
			ArrayUtil.shiftArray(matrix[row], lastValue);
		}
		ArrayUtil.shiftArray(matrix[0], num);
	}
	
	//c 
	public void rotateMatrix() {
		int lastRow = matrix.length - 1;
		int lastCol = matrix[0].length - 1;
		this.shiftMatrix(matrix[lastRow][lastCol]);
	}
	
}

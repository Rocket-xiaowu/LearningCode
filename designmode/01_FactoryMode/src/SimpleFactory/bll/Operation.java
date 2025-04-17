package SimpleFactory.bll;
//对AddOperation和SubOperation的抽象
public abstract class Operation {
	protected double numberA,numberB;
	public void setValues(double numberA,double numberB) {
		this.numberA = numberA;
		this.numberB = numberB;
	}
	public abstract double getresult();
}

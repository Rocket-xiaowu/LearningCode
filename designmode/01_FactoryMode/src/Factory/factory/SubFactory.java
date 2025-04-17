package Factory.factory;

import Factory.bll.Operation;
import Factory.bll.SubOperation;

public class SubFactory implements OperationFactory{
	public Operation CreateOperation() {
		return new SubOperation();
	}
}

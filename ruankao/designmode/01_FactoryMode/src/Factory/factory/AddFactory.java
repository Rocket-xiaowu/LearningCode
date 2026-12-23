package Factory.factory;

import Factory.bll.AddOperation;
import Factory.bll.Operation;

public class AddFactory implements OperationFactory{
	public Operation CreateOperation() {
		return new AddOperation();
	}
}

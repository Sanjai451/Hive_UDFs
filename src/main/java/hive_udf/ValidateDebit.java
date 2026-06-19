package hive_udf;

import org.apache.hadoop.hive.ql.exec.UDFArgumentException;
import org.apache.hadoop.hive.ql.metadata.HiveException;
import org.apache.hadoop.hive.ql.udf.generic.GenericUDF;
import org.apache.hadoop.hive.serde2.objectinspector.ObjectInspector;
import org.apache.hadoop.hive.serde2.objectinspector.primitive.PrimitiveObjectInspectorFactory;

public class ValidateDebit extends GenericUDF {

	@Override
	public ObjectInspector initialize(ObjectInspector[] arguments) throws UDFArgumentException {

		if (arguments.length != 1) {
			throw new UDFArgumentException("Accepts exactly one argument");
		}

		return PrimitiveObjectInspectorFactory.javaStringObjectInspector;
	}

	@Override
	public Object evaluate(DeferredObject[] arguments) throws HiveException {

		if (arguments == null || arguments[0] == null || arguments[0].get() == null) {

			return null;
		}

		String card = arguments[0].get().toString().trim();

		if (!card.matches("\\d{16}")) {
			return "INVALID_CARD_NUMBER";
		}

		if (!isValidCard(card))
			return "INVALID_CARD_NUMBER";

		return "XXXXXXXXXXXX" + card.substring(12);

	}

//			Luhn Algorithm to check for 
//			Credit Cards
//			Debit Cards
//			ATM Cards
//			IMEI numbers (mobile devices)
//			Some national ID systems
	public static boolean isValidCard(String cardNumber) {

		int sum = 0;
		boolean shouldDouble = false;

		for (int i = cardNumber.length() - 1; i >= 0; i--) {

			int digit = cardNumber.charAt(i) - '0';

			if (shouldDouble) {

				digit *= 2;

				if (digit > 9) {
					digit -= 9;
				}
			}

			sum += digit;

			shouldDouble = !shouldDouble;
		}

		return sum % 10 == 0;
	}

	@Override
	public String getDisplayString(String[] children) {
		return "validate_card(string)";
	}

}

package hive_udf;


import org.apache.hadoop.hive.ql.exec.UDFArgumentException;
import org.apache.hadoop.hive.ql.metadata.HiveException;
import org.apache.hadoop.hive.ql.udf.generic.GenericUDF;
import org.apache.hadoop.hive.serde2.objectinspector.ObjectInspector;
import org.apache.hadoop.hive.serde2.objectinspector.primitive.PrimitiveObjectInspectorFactory;

public class AadhaarMask extends GenericUDF{

	@Override
    public ObjectInspector initialize(ObjectInspector[] arguments)
            throws UDFArgumentException {

        if (arguments.length != 1) {
            throw new UDFArgumentException(
                    "AadhaarMask accepts exactly one argument");
        }

        return PrimitiveObjectInspectorFactory.javaStringObjectInspector;
    }

    @Override
    public Object evaluate(DeferredObject[] arguments)
            throws HiveException {

        if (arguments == null ||
            arguments[0] == null ||
            arguments[0].get() == null) {

            return null;
        }

        String aadhaar = arguments[0].get().toString().trim();

        // Aadhaar should be 12 digits
        if (!aadhaar.matches("\\d{12}")) {
            return "INVALID_AADHAAR";
        }

        return "XXXXXXXX" + aadhaar.substring(8);
    }

    @Override
    public String getDisplayString(String[] children) {
        return "aadhaar_mask(string)";
    }
}
package vw3;

import android.util.Log;
import com.expedia.flights.shared.FlightsConstants;
import java.io.File;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: ResUtils.java */
/* renamed from: vw3.b */
/* loaded from: classes11.dex */
public class C78492b {

    /* renamed from: a */
    public static Map<Class<?>, Map<String, Integer>> f321572a = new ConcurrentHashMap();

    /* renamed from: a */
    public static String m246417a(String str) {
        File file = new File(str);
        ArrayList arrayList = new ArrayList();
        do {
            arrayList.add(file.getName());
            file = file.getParentFile();
        } while (file != null);
        StringBuffer stringBuffer = new StringBuffer();
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (stringBuffer.length() > 0) {
                stringBuffer.append("_");
            }
            stringBuffer.append((String) arrayList.get(size));
        }
        return stringBuffer.toString().replace('-', '_').replace(FlightsConstants.PLUS_OPERATOR, "plus").toLowerCase(Locale.US);
    }

    /* renamed from: b */
    public static int m246418b(Class<?> cls, String str) throws IllegalAccessException, IllegalArgumentException {
        Map<String, Integer> concurrentHashMap;
        if (f321572a.containsKey(cls)) {
            concurrentHashMap = f321572a.get(cls);
        } else {
            concurrentHashMap = new ConcurrentHashMap<>();
            f321572a.put(cls, concurrentHashMap);
        }
        if (concurrentHashMap.containsKey(str)) {
            return concurrentHashMap.get(str).intValue();
        }
        try {
            int i14 = cls.getField(str).getInt(null);
            if (i14 == 0) {
                return i14;
            }
            concurrentHashMap.put(str, Integer.valueOf(i14));
            return i14;
        } catch (Exception e14) {
            Log.e("JodaTimeAndroid", "Failed to retrieve identifier: type=" + cls + " name=" + str, e14);
            return 0;
        }
    }

    /* renamed from: c */
    public static String m246419c(String str) {
        return "joda_" + m246417a(str);
    }
}

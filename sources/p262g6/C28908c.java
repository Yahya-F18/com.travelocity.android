package p262g6;

import androidx.media3.common.util.C4212y;
import androidx.media3.extractor.flv.TagPayloadReader;
import com.expedia.hotels.utils.HotelDetailConstants;
import com.expedia.p125lx.common.MapConstants;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p037b6.C6089p;

/* compiled from: ScriptTagPayloadReader.java */
/* renamed from: g6.c */
/* loaded from: classes12.dex */
public final class C28908c extends TagPayloadReader {

    /* renamed from: b */
    public long f107262b;

    /* renamed from: c */
    public long[] f107263c;

    /* renamed from: d */
    public long[] f107264d;

    public C28908c() {
        super(new C6089p());
        this.f107262b = -9223372036854775807L;
        this.f107263c = new long[0];
        this.f107264d = new long[0];
    }

    /* renamed from: g */
    public static Boolean m86071g(C4212y c4212y) {
        return Boolean.valueOf(c4212y.m19388H() == 1);
    }

    /* renamed from: h */
    public static Object m86072h(C4212y c4212y, int i14) {
        if (i14 == 0) {
            return m86074j(c4212y);
        }
        if (i14 == 1) {
            return m86071g(c4212y);
        }
        if (i14 == 2) {
            return m86078n(c4212y);
        }
        if (i14 == 3) {
            return m86076l(c4212y);
        }
        if (i14 == 8) {
            return m86075k(c4212y);
        }
        if (i14 == 10) {
            return m86077m(c4212y);
        }
        if (i14 != 11) {
            return null;
        }
        return m86073i(c4212y);
    }

    /* renamed from: i */
    public static Date m86073i(C4212y c4212y) {
        Date date = new Date((long) m86074j(c4212y).doubleValue());
        c4212y.m19402V(2);
        return date;
    }

    /* renamed from: j */
    public static Double m86074j(C4212y c4212y) {
        return Double.valueOf(Double.longBitsToDouble(c4212y.m19381A()));
    }

    /* renamed from: k */
    public static HashMap<String, Object> m86075k(C4212y c4212y) {
        int iM19392L = c4212y.m19392L();
        HashMap<String, Object> map = new HashMap<>(iM19392L);
        for (int i14 = 0; i14 < iM19392L; i14++) {
            String strM86078n = m86078n(c4212y);
            Object objM86072h = m86072h(c4212y, m86079o(c4212y));
            if (objM86072h != null) {
                map.put(strM86078n, objM86072h);
            }
        }
        return map;
    }

    /* renamed from: l */
    public static HashMap<String, Object> m86076l(C4212y c4212y) {
        HashMap<String, Object> map = new HashMap<>();
        while (true) {
            String strM86078n = m86078n(c4212y);
            int iM86079o = m86079o(c4212y);
            if (iM86079o == 9) {
                return map;
            }
            Object objM86072h = m86072h(c4212y, iM86079o);
            if (objM86072h != null) {
                map.put(strM86078n, objM86072h);
            }
        }
    }

    /* renamed from: m */
    public static ArrayList<Object> m86077m(C4212y c4212y) {
        int iM19392L = c4212y.m19392L();
        ArrayList<Object> arrayList = new ArrayList<>(iM19392L);
        for (int i14 = 0; i14 < iM19392L; i14++) {
            Object objM86072h = m86072h(c4212y, m86079o(c4212y));
            if (objM86072h != null) {
                arrayList.add(objM86072h);
            }
        }
        return arrayList;
    }

    /* renamed from: n */
    public static String m86078n(C4212y c4212y) {
        int iM19394N = c4212y.m19394N();
        int iM19409f = c4212y.m19409f();
        c4212y.m19402V(iM19394N);
        return new String(c4212y.m19408e(), iM19409f, iM19394N);
    }

    /* renamed from: o */
    public static int m86079o(C4212y c4212y) {
        return c4212y.m19388H();
    }

    @Override // androidx.media3.extractor.flv.TagPayloadReader
    /* renamed from: b */
    public boolean mo21591b(C4212y c4212y) {
        return true;
    }

    @Override // androidx.media3.extractor.flv.TagPayloadReader
    /* renamed from: c */
    public boolean mo21592c(C4212y c4212y, long j14) {
        if (m86079o(c4212y) != 2 || !"onMetaData".equals(m86078n(c4212y)) || c4212y.m19404a() == 0 || m86079o(c4212y) != 8) {
            return false;
        }
        HashMap<String, Object> mapM86075k = m86075k(c4212y);
        Object obj = mapM86075k.get(HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY);
        if (obj instanceof Double) {
            double dDoubleValue = ((Double) obj).doubleValue();
            if (dDoubleValue > MapConstants.DEFAULT_COORDINATE) {
                this.f107262b = (long) (dDoubleValue * 1000000.0d);
            }
        }
        Object obj2 = mapM86075k.get("keyframes");
        if (obj2 instanceof Map) {
            Map map = (Map) obj2;
            Object obj3 = map.get("filepositions");
            Object obj4 = map.get("times");
            if ((obj3 instanceof List) && (obj4 instanceof List)) {
                List list = (List) obj3;
                List list2 = (List) obj4;
                int size = list2.size();
                this.f107263c = new long[size];
                this.f107264d = new long[size];
                for (int i14 = 0; i14 < size; i14++) {
                    Object obj5 = list.get(i14);
                    Object obj6 = list2.get(i14);
                    if (!(obj6 instanceof Double) || !(obj5 instanceof Double)) {
                        this.f107263c = new long[0];
                        this.f107264d = new long[0];
                        break;
                    }
                    this.f107263c[i14] = (long) (((Double) obj6).doubleValue() * 1000000.0d);
                    this.f107264d[i14] = ((Double) obj5).longValue();
                }
            }
        }
        return false;
    }

    /* renamed from: d */
    public long m86080d() {
        return this.f107262b;
    }

    /* renamed from: e */
    public long[] m86081e() {
        return this.f107264d;
    }

    /* renamed from: f */
    public long[] m86082f() {
        return this.f107263c;
    }
}

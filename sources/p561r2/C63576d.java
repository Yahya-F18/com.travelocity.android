package p561r2;

import java.util.Arrays;
import java.util.HashMap;

/* compiled from: KeyCache.java */
/* renamed from: r2.d */
/* loaded from: classes.dex */
public class C63576d {

    /* renamed from: a */
    public HashMap<Object, HashMap<String, float[]>> f253633a = new HashMap<>();

    /* renamed from: a */
    public float m197972a(Object obj, String str, int i14) {
        HashMap<String, float[]> map;
        float[] fArr;
        if (this.f253633a.containsKey(obj) && (map = this.f253633a.get(obj)) != null && map.containsKey(str) && (fArr = map.get(str)) != null && fArr.length > i14) {
            return fArr[i14];
        }
        return Float.NaN;
    }

    /* renamed from: b */
    public void m197973b(Object obj, String str, int i14, float f14) {
        if (!this.f253633a.containsKey(obj)) {
            HashMap<String, float[]> map = new HashMap<>();
            float[] fArr = new float[i14 + 1];
            fArr[i14] = f14;
            map.put(str, fArr);
            this.f253633a.put(obj, map);
            return;
        }
        HashMap<String, float[]> map2 = this.f253633a.get(obj);
        if (map2 == null) {
            map2 = new HashMap<>();
        }
        if (!map2.containsKey(str)) {
            float[] fArr2 = new float[i14 + 1];
            fArr2[i14] = f14;
            map2.put(str, fArr2);
            this.f253633a.put(obj, map2);
            return;
        }
        float[] fArrCopyOf = map2.get(str);
        if (fArrCopyOf == null) {
            fArrCopyOf = new float[0];
        }
        if (fArrCopyOf.length <= i14) {
            fArrCopyOf = Arrays.copyOf(fArrCopyOf, i14 + 1);
        }
        fArrCopyOf[i14] = f14;
        map2.put(str, fArrCopyOf);
    }
}

package mm3;

import java.util.Arrays;

/* compiled from: Objects.java */
/* renamed from: mm3.m */
/* loaded from: classes10.dex */
public final class C52605m extends AbstractC52599g {
    /* renamed from: a */
    public static boolean m165271a(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    /* renamed from: b */
    public static int m165272b(Object... objArr) {
        return Arrays.hashCode(objArr);
    }
}

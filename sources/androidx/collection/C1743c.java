package androidx.collection;

import java.lang.reflect.Array;

/* compiled from: ArraySetJvmUtil.java */
/* renamed from: androidx.collection.c */
/* loaded from: classes.dex */
public class C1743c {
    /* renamed from: a */
    public static <T> T[] m6004a(T[] tArr, int i14) {
        if (tArr.length < i14) {
            return (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), i14));
        }
        if (tArr.length > i14) {
            tArr[i14] = null;
        }
        return tArr;
    }
}

package om3;

import java.lang.reflect.Array;
import java.util.Collections;
import java.util.Map;
import mm3.C52609q;

/* compiled from: ArrayBasedEscaperMap.java */
/* renamed from: om3.b */
/* loaded from: classes10.dex */
public final class C57958b {

    /* renamed from: b */
    public static final char[][] f230481b = (char[][]) Array.newInstance((Class<?>) Character.TYPE, 0, 0);

    /* renamed from: a */
    public final char[][] f230482a;

    public C57958b(char[][] cArr) {
        this.f230482a = cArr;
    }

    /* renamed from: a */
    public static C57958b m181256a(Map<Character, String> map) {
        return new C57958b(m181257b(map));
    }

    /* renamed from: b */
    public static char[][] m181257b(Map<Character, String> map) {
        C52609q.m165296q(map);
        if (map.isEmpty()) {
            return f230481b;
        }
        char[][] cArr = new char[((Character) Collections.max(map.keySet())).charValue() + 1][];
        for (Character ch4 : map.keySet()) {
            cArr[ch4.charValue()] = map.get(ch4).toCharArray();
        }
        return cArr;
    }

    /* renamed from: c */
    public char[][] m181258c() {
        return this.f230482a;
    }
}

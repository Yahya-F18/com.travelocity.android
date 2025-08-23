package ej0;

import java.util.Collections;
import java.util.Map;
import java.util.Set;
import kj0.C40553b;
import kj0.InterfaceC40552a;

/* compiled from: MethodFilterConfigParser.java */
/* renamed from: ej0.q */
/* loaded from: classes17.dex */
public final class C24946q {

    /* renamed from: a */
    public static final InterfaceC40552a f89713a = C40553b.m121811a(C24946q.class);

    /* renamed from: a */
    public static boolean m74072a(String str) {
        for (int i14 = 0; i14 < str.length(); i14++) {
            char cCharAt = str.charAt(i14);
            if (cCharAt == '*' || cCharAt == '[' || cCharAt == ']' || cCharAt == ',') {
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    public static boolean m74073b(String str) {
        return m74072a(str);
    }

    /* renamed from: c */
    public static boolean m74074c(String str) {
        return !str.equals("*") && m74072a(str);
    }

    /* renamed from: d */
    public static Map<String, Set<String>> m74075d(String str, int i14, int i15, String str2) {
        f89713a.mo121806b("Invalid trace method config {} in part '{}'. Must match 'package.Class$Name[method1,method2];?' or 'package.Class$Name[*];?'. Config string: '{}'", str, str2.substring(i14, i15).trim(), str2);
        return Collections.EMPTY_MAP;
    }

    /* JADX WARN: Code restructure failed: missing block: B:67:0x0111, code lost:
    
        r0 = m74075d("with illegal class name", r2, r6, r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0119, code lost:
    
        r0 = m74075d("does not contain a ']'", r2, r6, r15);
     */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0120 A[PHI: r0 r4
  0x0120: PHI (r0v4 java.util.Map<java.lang.String, java.util.Set<java.lang.String>>) = 
  (r0v3 java.util.Map<java.lang.String, java.util.Set<java.lang.String>>)
  (r0v14 java.util.Map<java.lang.String, java.util.Set<java.lang.String>>)
 binds: [B:12:0x0027, B:65:0x0107] A[DONT_GENERATE, DONT_INLINE]
  0x0120: PHI (r4v2 int) = (r4v1 int), (r4v3 int) binds: [B:12:0x0027, B:65:0x0107] A[DONT_GENERATE, DONT_INLINE]] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.Map<java.lang.String, java.util.Set<java.lang.String>> m74076e(java.lang.String r15) {
        /*
            Method dump skipped, instructions count: 300
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ej0.C24946q.m74076e(java.lang.String):java.util.Map");
    }
}

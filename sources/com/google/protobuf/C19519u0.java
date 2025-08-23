package com.google.protobuf;

import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: MessageLiteToString.java */
/* renamed from: com.google.protobuf.u0 */
/* loaded from: classes11.dex */
public final class C19519u0 {

    /* renamed from: a */
    public static final char[] f64663a;

    static {
        char[] cArr = new char[80];
        f64663a = cArr;
        Arrays.fill(cArr, ' ');
    }

    /* renamed from: a */
    public static void m54880a(int i14, StringBuilder sb4) {
        while (i14 > 0) {
            char[] cArr = f64663a;
            int length = i14 > cArr.length ? cArr.length : i14;
            sb4.append(cArr, 0, length);
            i14 -= length;
        }
    }

    /* renamed from: b */
    public static boolean m54881b(Object obj) {
        return obj instanceof Boolean ? !((Boolean) obj).booleanValue() : obj instanceof Integer ? ((Integer) obj).intValue() == 0 : obj instanceof Float ? Float.floatToRawIntBits(((Float) obj).floatValue()) == 0 : obj instanceof Double ? Double.doubleToRawLongBits(((Double) obj).doubleValue()) == 0 : obj instanceof String ? obj.equals("") : obj instanceof AbstractC19479h ? obj.equals(AbstractC19479h.f64410e) : obj instanceof InterfaceC19513s0 ? obj == ((InterfaceC19513s0) obj).getDefaultInstanceForType() : (obj instanceof Enum) && ((Enum) obj).ordinal() == 0;
    }

    /* renamed from: c */
    public static String m54882c(String str) {
        if (str.isEmpty()) {
            return str;
        }
        StringBuilder sb4 = new StringBuilder();
        sb4.append(Character.toLowerCase(str.charAt(0)));
        for (int i14 = 1; i14 < str.length(); i14++) {
            char cCharAt = str.charAt(i14);
            if (Character.isUpperCase(cCharAt)) {
                sb4.append("_");
            }
            sb4.append(Character.toLowerCase(cCharAt));
        }
        return sb4.toString();
    }

    /* renamed from: d */
    public static void m54883d(StringBuilder sb4, int i14, String str, Object obj) {
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                m54883d(sb4, i14, str, it.next());
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it4 = ((Map) obj).entrySet().iterator();
            while (it4.hasNext()) {
                m54883d(sb4, i14, str, (Map.Entry) it4.next());
            }
            return;
        }
        sb4.append('\n');
        m54880a(i14, sb4);
        sb4.append(m54882c(str));
        if (obj instanceof String) {
            sb4.append(": \"");
            sb4.append(C19502o1.m54690c((String) obj));
            sb4.append('\"');
            return;
        }
        if (obj instanceof AbstractC19479h) {
            sb4.append(": \"");
            sb4.append(C19502o1.m54688a((AbstractC19479h) obj));
            sb4.append('\"');
            return;
        }
        if (obj instanceof AbstractC19527x) {
            sb4.append(" {");
            m54884e((AbstractC19527x) obj, sb4, i14 + 2);
            sb4.append("\n");
            m54880a(i14, sb4);
            sb4.append("}");
            return;
        }
        if (!(obj instanceof Map.Entry)) {
            sb4.append(": ");
            sb4.append(obj);
            return;
        }
        sb4.append(" {");
        Map.Entry entry = (Map.Entry) obj;
        int i15 = i14 + 2;
        m54883d(sb4, i15, Element.JSON_PROPERTY_KEY, entry.getKey());
        m54883d(sb4, i15, "value", entry.getValue());
        sb4.append("\n");
        m54880a(i14, sb4);
        sb4.append("}");
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0174  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void m54884e(com.google.protobuf.InterfaceC19513s0 r17, java.lang.StringBuilder r18, int r19) throws java.lang.SecurityException {
        /*
            Method dump skipped, instructions count: 513
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C19519u0.m54884e(com.google.protobuf.s0, java.lang.StringBuilder, int):void");
    }

    /* renamed from: f */
    public static String m54885f(InterfaceC19513s0 interfaceC19513s0, String str) throws SecurityException {
        StringBuilder sb4 = new StringBuilder();
        sb4.append("# ");
        sb4.append(str);
        m54884e(interfaceC19513s0, sb4, 0);
        return sb4.toString();
    }
}

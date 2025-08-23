package com.google.crypto.tink.shaded.protobuf;

import com.expedia.p125lx.common.MapConstants;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.google.crypto.tink.shaded.protobuf.AbstractC19284y;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;

/* compiled from: MessageLiteToString.java */
/* renamed from: com.google.crypto.tink.shaded.protobuf.s0 */
/* loaded from: classes10.dex */
public final class C19272s0 {
    /* renamed from: a */
    public static final String m53066a(String str) {
        StringBuilder sb4 = new StringBuilder();
        for (int i14 = 0; i14 < str.length(); i14++) {
            char cCharAt = str.charAt(i14);
            if (Character.isUpperCase(cCharAt)) {
                sb4.append("_");
            }
            sb4.append(Character.toLowerCase(cCharAt));
        }
        return sb4.toString();
    }

    /* renamed from: b */
    public static boolean m53067b(Object obj) {
        return obj instanceof Boolean ? !((Boolean) obj).booleanValue() : obj instanceof Integer ? ((Integer) obj).intValue() == 0 : obj instanceof Float ? ((Float) obj).floatValue() == 0.0f : obj instanceof Double ? ((Double) obj).doubleValue() == MapConstants.DEFAULT_COORDINATE : obj instanceof String ? obj.equals("") : obj instanceof AbstractC19241i ? obj.equals(AbstractC19241i.f63507e) : obj instanceof InterfaceC19266q0 ? obj == ((InterfaceC19266q0) obj).getDefaultInstanceForType() : (obj instanceof Enum) && ((Enum) obj).ordinal() == 0;
    }

    /* renamed from: c */
    public static final void m53068c(StringBuilder sb4, int i14, String str, Object obj) {
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                m53068c(sb4, i14, str, it.next());
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it4 = ((Map) obj).entrySet().iterator();
            while (it4.hasNext()) {
                m53068c(sb4, i14, str, (Map.Entry) it4.next());
            }
            return;
        }
        sb4.append('\n');
        int i15 = 0;
        for (int i16 = 0; i16 < i14; i16++) {
            sb4.append(' ');
        }
        sb4.append(str);
        if (obj instanceof String) {
            sb4.append(": \"");
            sb4.append(C19249k1.m52809c((String) obj));
            sb4.append('\"');
            return;
        }
        if (obj instanceof AbstractC19241i) {
            sb4.append(": \"");
            sb4.append(C19249k1.m52807a((AbstractC19241i) obj));
            sb4.append('\"');
            return;
        }
        if (obj instanceof AbstractC19284y) {
            sb4.append(" {");
            m53069d((AbstractC19284y) obj, sb4, i14 + 2);
            sb4.append("\n");
            while (i15 < i14) {
                sb4.append(' ');
                i15++;
            }
            sb4.append("}");
            return;
        }
        if (!(obj instanceof Map.Entry)) {
            sb4.append(": ");
            sb4.append(obj.toString());
            return;
        }
        sb4.append(" {");
        Map.Entry entry = (Map.Entry) obj;
        int i17 = i14 + 2;
        m53068c(sb4, i17, Element.JSON_PROPERTY_KEY, entry.getKey());
        m53068c(sb4, i17, "value", entry.getValue());
        sb4.append("\n");
        while (i15 < i14) {
            sb4.append(' ');
            i15++;
        }
        sb4.append("}");
    }

    /* renamed from: d */
    public static void m53069d(InterfaceC19266q0 interfaceC19266q0, StringBuilder sb4, int i14) throws SecurityException {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        TreeSet<String> treeSet = new TreeSet();
        for (Method method : interfaceC19266q0.getClass().getDeclaredMethods()) {
            map2.put(method.getName(), method);
            if (method.getParameterTypes().length == 0) {
                map.put(method.getName(), method);
                if (method.getName().startsWith("get")) {
                    treeSet.add(method.getName());
                }
            }
        }
        for (String str : treeSet) {
            String strSubstring = str.startsWith("get") ? str.substring(3) : str;
            boolean zBooleanValue = true;
            if (strSubstring.endsWith("List") && !strSubstring.endsWith("OrBuilderList") && !strSubstring.equals("List")) {
                String str2 = strSubstring.substring(0, 1).toLowerCase() + strSubstring.substring(1, strSubstring.length() - 4);
                Method method2 = (Method) map.get(str);
                if (method2 != null && method2.getReturnType().equals(List.class)) {
                    m53068c(sb4, i14, m53066a(str2), AbstractC19284y.m53193p(method2, interfaceC19266q0, new Object[0]));
                }
            }
            if (strSubstring.endsWith("Map") && !strSubstring.equals("Map")) {
                String str3 = strSubstring.substring(0, 1).toLowerCase() + strSubstring.substring(1, strSubstring.length() - 3);
                Method method3 = (Method) map.get(str);
                if (method3 != null && method3.getReturnType().equals(Map.class) && !method3.isAnnotationPresent(Deprecated.class) && Modifier.isPublic(method3.getModifiers())) {
                    m53068c(sb4, i14, m53066a(str3), AbstractC19284y.m53193p(method3, interfaceC19266q0, new Object[0]));
                }
            }
            if (((Method) map2.get("set" + strSubstring)) != null) {
                if (strSubstring.endsWith("Bytes")) {
                    if (map.containsKey("get" + strSubstring.substring(0, strSubstring.length() - 5))) {
                    }
                }
                String str4 = strSubstring.substring(0, 1).toLowerCase() + strSubstring.substring(1);
                Method method4 = (Method) map.get("get" + strSubstring);
                Method method5 = (Method) map.get("has" + strSubstring);
                if (method4 != null) {
                    Object objM53193p = AbstractC19284y.m53193p(method4, interfaceC19266q0, new Object[0]);
                    if (method5 != null) {
                        zBooleanValue = ((Boolean) AbstractC19284y.m53193p(method5, interfaceC19266q0, new Object[0])).booleanValue();
                    } else if (m53067b(objM53193p)) {
                        zBooleanValue = false;
                    }
                    if (zBooleanValue) {
                        m53068c(sb4, i14, m53066a(str4), objM53193p);
                    }
                }
            }
        }
        if (interfaceC19266q0 instanceof AbstractC19284y.c) {
            Iterator<Map.Entry<T, Object>> itM53155r = ((AbstractC19284y.c) interfaceC19266q0).extensions.m53155r();
            while (itM53155r.hasNext()) {
                Map.Entry entry = (Map.Entry) itM53155r.next();
                m53068c(sb4, i14, "[" + ((AbstractC19284y.d) entry.getKey()).getNumber() + "]", entry.getValue());
            }
        }
        C19255m1 c19255m1 = ((AbstractC19284y) interfaceC19266q0).unknownFields;
        if (c19255m1 != null) {
            c19255m1.m52910m(sb4, i14);
        }
    }

    /* renamed from: e */
    public static String m53070e(InterfaceC19266q0 interfaceC19266q0, String str) throws SecurityException {
        StringBuilder sb4 = new StringBuilder();
        sb4.append("# ");
        sb4.append(str);
        m53069d(interfaceC19266q0, sb4, 0);
        return sb4.toString();
    }
}

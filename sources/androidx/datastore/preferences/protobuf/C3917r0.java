package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.AbstractC3929x;
import com.expedia.p125lx.common.MapConstants;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;

/* compiled from: MessageLiteToString.java */
/* renamed from: androidx.datastore.preferences.protobuf.r0 */
/* loaded from: classes.dex */
public final class C3917r0 {
    /* renamed from: a */
    public static final String m17712a(String str) {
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
    public static boolean m17713b(Object obj) {
        return obj instanceof Boolean ? !((Boolean) obj).booleanValue() : obj instanceof Integer ? ((Integer) obj).intValue() == 0 : obj instanceof Float ? ((Float) obj).floatValue() == 0.0f : obj instanceof Double ? ((Double) obj).doubleValue() == MapConstants.DEFAULT_COORDINATE : obj instanceof String ? obj.equals("") : obj instanceof AbstractC3886h ? obj.equals(AbstractC3886h.f21531e) : obj instanceof InterfaceC3911p0 ? obj == ((InterfaceC3911p0) obj).getDefaultInstanceForType() : (obj instanceof Enum) && ((Enum) obj).ordinal() == 0;
    }

    /* renamed from: c */
    public static final void m17714c(StringBuilder sb4, int i14, String str, Object obj) {
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                m17714c(sb4, i14, str, it.next());
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it4 = ((Map) obj).entrySet().iterator();
            while (it4.hasNext()) {
                m17714c(sb4, i14, str, (Map.Entry) it4.next());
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
            sb4.append(C3894j1.m17449c((String) obj));
            sb4.append('\"');
            return;
        }
        if (obj instanceof AbstractC3886h) {
            sb4.append(": \"");
            sb4.append(C3894j1.m17447a((AbstractC3886h) obj));
            sb4.append('\"');
            return;
        }
        if (obj instanceof AbstractC3929x) {
            sb4.append(" {");
            m17715d((AbstractC3929x) obj, sb4, i14 + 2);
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
        m17714c(sb4, i17, Element.JSON_PROPERTY_KEY, entry.getKey());
        m17714c(sb4, i17, "value", entry.getValue());
        sb4.append("\n");
        while (i15 < i14) {
            sb4.append(' ');
            i15++;
        }
        sb4.append("}");
    }

    /* renamed from: d */
    public static void m17715d(InterfaceC3911p0 interfaceC3911p0, StringBuilder sb4, int i14) throws SecurityException {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        TreeSet<String> treeSet = new TreeSet();
        for (Method method : interfaceC3911p0.getClass().getDeclaredMethods()) {
            map2.put(method.getName(), method);
            if (method.getParameterTypes().length == 0) {
                map.put(method.getName(), method);
                if (method.getName().startsWith("get")) {
                    treeSet.add(method.getName());
                }
            }
        }
        for (String str : treeSet) {
            String strReplaceFirst = str.replaceFirst("get", "");
            boolean zBooleanValue = true;
            if (strReplaceFirst.endsWith("List") && !strReplaceFirst.endsWith("OrBuilderList") && !strReplaceFirst.equals("List")) {
                String str2 = strReplaceFirst.substring(0, 1).toLowerCase() + strReplaceFirst.substring(1, strReplaceFirst.length() - 4);
                Method method2 = (Method) map.get(str);
                if (method2 != null && method2.getReturnType().equals(List.class)) {
                    m17714c(sb4, i14, m17712a(str2), AbstractC3929x.m17834s(method2, interfaceC3911p0, new Object[0]));
                }
            }
            if (strReplaceFirst.endsWith("Map") && !strReplaceFirst.equals("Map")) {
                String str3 = strReplaceFirst.substring(0, 1).toLowerCase() + strReplaceFirst.substring(1, strReplaceFirst.length() - 3);
                Method method3 = (Method) map.get(str);
                if (method3 != null && method3.getReturnType().equals(Map.class) && !method3.isAnnotationPresent(Deprecated.class) && Modifier.isPublic(method3.getModifiers())) {
                    m17714c(sb4, i14, m17712a(str3), AbstractC3929x.m17834s(method3, interfaceC3911p0, new Object[0]));
                }
            }
            if (((Method) map2.get("set" + strReplaceFirst)) != null) {
                if (strReplaceFirst.endsWith("Bytes")) {
                    if (map.containsKey("get" + strReplaceFirst.substring(0, strReplaceFirst.length() - 5))) {
                    }
                }
                String str4 = strReplaceFirst.substring(0, 1).toLowerCase() + strReplaceFirst.substring(1);
                Method method4 = (Method) map.get("get" + strReplaceFirst);
                Method method5 = (Method) map.get("has" + strReplaceFirst);
                if (method4 != null) {
                    Object objM17834s = AbstractC3929x.m17834s(method4, interfaceC3911p0, new Object[0]);
                    if (method5 != null) {
                        zBooleanValue = ((Boolean) AbstractC3929x.m17834s(method5, interfaceC3911p0, new Object[0])).booleanValue();
                    } else if (m17713b(objM17834s)) {
                        zBooleanValue = false;
                    }
                    if (zBooleanValue) {
                        m17714c(sb4, i14, m17712a(str4), objM17834s);
                    }
                }
            }
        }
        if (interfaceC3911p0 instanceof AbstractC3929x.c) {
            Iterator<Map.Entry<T, Object>> itM17796s = ((AbstractC3929x.c) interfaceC3911p0).extensions.m17796s();
            while (itM17796s.hasNext()) {
                Map.Entry entry = (Map.Entry) itM17796s.next();
                m17714c(sb4, i14, "[" + ((AbstractC3929x.d) entry.getKey()).getNumber() + "]", entry.getValue());
            }
        }
        C3900l1 c3900l1 = ((AbstractC3929x) interfaceC3911p0).unknownFields;
        if (c3900l1 != null) {
            c3900l1.m17554m(sb4, i14);
        }
    }

    /* renamed from: e */
    public static String m17716e(InterfaceC3911p0 interfaceC3911p0, String str) throws SecurityException {
        StringBuilder sb4 = new StringBuilder();
        sb4.append("# ");
        sb4.append(str);
        m17715d(interfaceC3911p0, sb4, 0);
        return sb4.toString();
    }
}

package kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.internal.ProgressionUtilKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.C41405k;
import org.jetbrains.annotations.NotNull;

/* compiled from: ClassMapperLite.kt */
/* loaded from: classes11.dex */
public final class ClassMapperLite {

    /* renamed from: a */
    @NotNull
    public static final ClassMapperLite f162817a = new ClassMapperLite();

    /* renamed from: b */
    @NotNull
    public static final String f162818b = CollectionsKt.m123302E0(C41063f.m123530q('k', 'o', 't', 'l', 'i', 'n'), "", null, null, 0, null, null, 62, null);

    /* renamed from: c */
    @NotNull
    public static final Map<String, String> f162819c;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List listM123530q = C41063f.m123530q("Boolean", "Z", "Char", "C", "Byte", "B", "Short", "S", "Int", "I", "Float", "F", "Long", "J", "Double", "D");
        int iM123689c = ProgressionUtilKt.m123689c(0, listM123530q.size() - 1, 2);
        if (iM123689c >= 0) {
            int i14 = 0;
            while (true) {
                StringBuilder sb4 = new StringBuilder();
                String str = f162818b;
                sb4.append(str);
                sb4.append('/');
                sb4.append((String) listM123530q.get(i14));
                int i15 = i14 + 1;
                linkedHashMap.put(sb4.toString(), listM123530q.get(i15));
                linkedHashMap.put(str + '/' + ((String) listM123530q.get(i14)) + "Array", '[' + ((String) listM123530q.get(i15)));
                if (i14 == iM123689c) {
                    break;
                } else {
                    i14 += 2;
                }
            }
        }
        linkedHashMap.put(f162818b + "/Unit", "V");
        m127804a(linkedHashMap, "Any", "java/lang/Object");
        m127804a(linkedHashMap, "Nothing", "java/lang/Void");
        m127804a(linkedHashMap, "Annotation", "java/lang/annotation/Annotation");
        for (String str2 : C41063f.m123530q("String", "CharSequence", "Throwable", "Cloneable", "Number", "Comparable", "Enum")) {
            m127804a(linkedHashMap, str2, "java/lang/" + str2);
        }
        for (String str3 : C41063f.m123530q("Iterator", "Collection", "List", "Set", "Map", "ListIterator")) {
            m127804a(linkedHashMap, "collections/" + str3, "java/util/" + str3);
            m127804a(linkedHashMap, "collections/Mutable" + str3, "java/util/" + str3);
        }
        m127804a(linkedHashMap, "collections/Iterable", "java/lang/Iterable");
        m127804a(linkedHashMap, "collections/MutableIterable", "java/lang/Iterable");
        m127804a(linkedHashMap, "collections/Map.Entry", "java/util/Map$Entry");
        m127804a(linkedHashMap, "collections/MutableMap.MutableEntry", "java/util/Map$Entry");
        for (int i16 = 0; i16 < 23; i16++) {
            StringBuilder sb5 = new StringBuilder();
            String str4 = f162818b;
            sb5.append(str4);
            sb5.append("/jvm/functions/Function");
            sb5.append(i16);
            m127804a(linkedHashMap, "Function" + i16, sb5.toString());
            m127804a(linkedHashMap, "reflect/KFunction" + i16, str4 + "/reflect/KFunction");
        }
        for (String str5 : C41063f.m123530q("Char", "Byte", "Short", "Int", "Float", "Long", "Double", "String", "Enum")) {
            m127804a(linkedHashMap, str5 + ".Companion", f162818b + "/jvm/internal/" + str5 + "CompanionObject");
        }
        f162819c = linkedHashMap;
    }

    private ClassMapperLite() {
    }

    /* renamed from: a */
    public static final void m127804a(Map<String, String> map, String str, String str2) {
        map.put(f162818b + '/' + str, 'L' + str2 + ';');
    }

    @JvmStatic
    @NotNull
    /* renamed from: b */
    public static final String m127805b(@NotNull String classId) {
        Intrinsics.checkNotNullParameter(classId, "classId");
        String str = f162819c.get(classId);
        if (str != null) {
            return str;
        }
        return 'L' + C41405k.m130406I(classId, '.', '$', false, 4, null) + ';';
    }
}

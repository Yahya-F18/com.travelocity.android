package kotlin.jvm.internal;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Function;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function10;
import kotlin.jvm.functions.Function11;
import kotlin.jvm.functions.Function12;
import kotlin.jvm.functions.Function13;
import kotlin.jvm.functions.Function14;
import kotlin.jvm.functions.Function15;
import kotlin.jvm.functions.Function16;
import kotlin.jvm.functions.Function17;
import kotlin.jvm.functions.Function18;
import kotlin.jvm.functions.Function19;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function20;
import kotlin.jvm.functions.Function21;
import kotlin.jvm.functions.Function22;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.functions.Function7;
import kotlin.jvm.functions.Function8;
import kotlin.jvm.functions.Function9;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.jvm.internal.markers.KMutableCollection;
import kotlin.jvm.internal.markers.KMutableIterable;
import kotlin.jvm.internal.markers.KMutableList;
import kotlin.jvm.internal.markers.KMutableMap;
import kotlin.jvm.internal.markers.KMutableSet;

/* loaded from: classes11.dex */
public class TypeIntrinsics {
    /* renamed from: a */
    public static Collection m123872a(Object obj) {
        if ((obj instanceof KMappedMarker) && !(obj instanceof KMutableCollection)) {
            m123891t(obj, "kotlin.collections.MutableCollection");
        }
        return m123878g(obj);
    }

    /* renamed from: b */
    public static Iterable m123873b(Object obj) {
        if ((obj instanceof KMappedMarker) && !(obj instanceof KMutableIterable)) {
            m123891t(obj, "kotlin.collections.MutableIterable");
        }
        return m123879h(obj);
    }

    /* renamed from: c */
    public static List m123874c(Object obj) {
        if ((obj instanceof KMappedMarker) && !(obj instanceof KMutableList)) {
            m123891t(obj, "kotlin.collections.MutableList");
        }
        return m123880i(obj);
    }

    /* renamed from: d */
    public static Map m123875d(Object obj) {
        if ((obj instanceof KMappedMarker) && !(obj instanceof KMutableMap)) {
            m123891t(obj, "kotlin.collections.MutableMap");
        }
        return m123881j(obj);
    }

    /* renamed from: e */
    public static Set m123876e(Object obj) {
        if ((obj instanceof KMappedMarker) && !(obj instanceof KMutableSet)) {
            m123891t(obj, "kotlin.collections.MutableSet");
        }
        return m123882k(obj);
    }

    /* renamed from: f */
    public static Object m123877f(Object obj, int i14) {
        if (obj != null && !m123884m(obj, i14)) {
            m123891t(obj, "kotlin.jvm.functions.Function" + i14);
        }
        return obj;
    }

    /* renamed from: g */
    public static Collection m123878g(Object obj) {
        try {
            return (Collection) obj;
        } catch (ClassCastException e14) {
            throw m123890s(e14);
        }
    }

    /* renamed from: h */
    public static Iterable m123879h(Object obj) {
        try {
            return (Iterable) obj;
        } catch (ClassCastException e14) {
            throw m123890s(e14);
        }
    }

    /* renamed from: i */
    public static List m123880i(Object obj) {
        try {
            return (List) obj;
        } catch (ClassCastException e14) {
            throw m123890s(e14);
        }
    }

    /* renamed from: j */
    public static Map m123881j(Object obj) {
        try {
            return (Map) obj;
        } catch (ClassCastException e14) {
            throw m123890s(e14);
        }
    }

    /* renamed from: k */
    public static Set m123882k(Object obj) {
        try {
            return (Set) obj;
        } catch (ClassCastException e14) {
            throw m123890s(e14);
        }
    }

    /* renamed from: l */
    public static int m123883l(Object obj) {
        if (obj instanceof FunctionBase) {
            return ((FunctionBase) obj).getArity();
        }
        if (obj instanceof Function0) {
            return 0;
        }
        if (obj instanceof Function1) {
            return 1;
        }
        if (obj instanceof Function2) {
            return 2;
        }
        if (obj instanceof Function3) {
            return 3;
        }
        if (obj instanceof Function4) {
            return 4;
        }
        if (obj instanceof Function5) {
            return 5;
        }
        if (obj instanceof Function6) {
            return 6;
        }
        if (obj instanceof Function7) {
            return 7;
        }
        if (obj instanceof Function8) {
            return 8;
        }
        if (obj instanceof Function9) {
            return 9;
        }
        if (obj instanceof Function10) {
            return 10;
        }
        if (obj instanceof Function11) {
            return 11;
        }
        if (obj instanceof Function12) {
            return 12;
        }
        if (obj instanceof Function13) {
            return 13;
        }
        if (obj instanceof Function14) {
            return 14;
        }
        if (obj instanceof Function15) {
            return 15;
        }
        if (obj instanceof Function16) {
            return 16;
        }
        if (obj instanceof Function17) {
            return 17;
        }
        if (obj instanceof Function18) {
            return 18;
        }
        if (obj instanceof Function19) {
            return 19;
        }
        if (obj instanceof Function20) {
            return 20;
        }
        if (obj instanceof Function21) {
            return 21;
        }
        return obj instanceof Function22 ? 22 : -1;
    }

    /* renamed from: m */
    public static boolean m123884m(Object obj, int i14) {
        return (obj instanceof Function) && m123883l(obj) == i14;
    }

    /* renamed from: n */
    public static boolean m123885n(Object obj) {
        if (obj instanceof List) {
            return !(obj instanceof KMappedMarker) || (obj instanceof KMutableList);
        }
        return false;
    }

    /* renamed from: o */
    public static boolean m123886o(Object obj) {
        if (obj instanceof Map) {
            return !(obj instanceof KMappedMarker) || (obj instanceof KMutableMap);
        }
        return false;
    }

    /* renamed from: p */
    public static boolean m123887p(Object obj) {
        if (obj instanceof Map.Entry) {
            return !(obj instanceof KMappedMarker) || (obj instanceof KMutableMap.Entry);
        }
        return false;
    }

    /* renamed from: q */
    public static boolean m123888q(Object obj) {
        if (obj instanceof Set) {
            return !(obj instanceof KMappedMarker) || (obj instanceof KMutableSet);
        }
        return false;
    }

    /* renamed from: r */
    public static <T extends Throwable> T m123889r(T t14) {
        return (T) Intrinsics.m123820o(t14, TypeIntrinsics.class.getName());
    }

    /* renamed from: s */
    public static ClassCastException m123890s(ClassCastException classCastException) {
        throw ((ClassCastException) m123889r(classCastException));
    }

    /* renamed from: t */
    public static void m123891t(Object obj, String str) {
        m123892u((obj == null ? "null" : obj.getClass().getName()) + " cannot be cast to " + str);
    }

    /* renamed from: u */
    public static void m123892u(String str) {
        throw m123890s(new ClassCastException(str));
    }
}

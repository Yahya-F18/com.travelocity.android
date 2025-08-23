package androidx.view;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.C41405k;
import org.jetbrains.annotations.NotNull;

/* compiled from: Lifecycling.jvm.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u000f\u001a\u00020\r2\u000e\u0010\u000e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\r0\f2\u0006\u0010\u0004\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u0013\u001a\f\u0012\u0006\b\u0001\u0012\u00020\r\u0018\u00010\f2\n\u0010\u0012\u001a\u0006\u0012\u0002\b\u00030\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001b\u0010\u0016\u001a\u00020\u00152\n\u0010\u0012\u001a\u0006\u0012\u0002\b\u00030\u0011H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001b\u0010\u0018\u001a\u00020\u00152\n\u0010\u0012\u001a\u0006\u0012\u0002\b\u00030\u0011H\u0002¢\u0006\u0004\b\u0018\u0010\u0017J\u001d\u0010\u001a\u001a\u00020\u00192\f\u0010\u0012\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u001a\u0010\u001bR$\u0010\u001e\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0011\u0012\u0004\u0012\u00020\u00150\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001dR2\u0010 \u001a \u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0011\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\r0\f0\u001f0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u001d¨\u0006!"}, m122960d2 = {"Landroidx/lifecycle/d0;", "", "<init>", "()V", "object", "Landroidx/lifecycle/u;", PhoneLaunchActivity.TAG, "(Ljava/lang/Object;)Landroidx/lifecycle/u;", "", "className", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;)Ljava/lang/String;", "Ljava/lang/reflect/Constructor;", "Landroidx/lifecycle/n;", "constructor", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/reflect/Constructor;Ljava/lang/Object;)Landroidx/lifecycle/n;", "Ljava/lang/Class;", "klass", "b", "(Ljava/lang/Class;)Ljava/lang/reflect/Constructor;", "", "d", "(Ljava/lang/Class;)I", "g", "", "e", "(Ljava/lang/Class;)Z", "", "Ljava/util/Map;", "callbackCache", "", "classToAdapters", "lifecycle-common"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.lifecycle.d0 */
/* loaded from: classes.dex */
public final class C4085d0 {

    /* renamed from: a */
    @NotNull
    public static final C4085d0 f22469a = new C4085d0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Map<Class<?>, Integer> callbackCache = new HashMap();

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Map<Class<?>, List<Constructor<? extends InterfaceC4119n>>> classToAdapters = new HashMap();

    @JvmStatic
    @NotNull
    /* renamed from: c */
    public static final String m18654c(@NotNull String className) {
        Intrinsics.checkNotNullParameter(className, "className");
        return C41405k.m130407J(className, TypeaheadConstants.DOT_VALUE, "_", false, 4, null) + "_LifecycleAdapter";
    }

    @JvmStatic
    @NotNull
    /* renamed from: f */
    public static final InterfaceC4139u m18655f(@NotNull Object object) {
        Intrinsics.checkNotNullParameter(object, "object");
        boolean z14 = object instanceof InterfaceC4139u;
        boolean z15 = object instanceof InterfaceC4096h;
        if (z14 && z15) {
            return new C4099i((InterfaceC4096h) object, (InterfaceC4139u) object);
        }
        if (z15) {
            return new C4099i((InterfaceC4096h) object, null);
        }
        if (z14) {
            return (InterfaceC4139u) object;
        }
        Class<?> cls = object.getClass();
        C4085d0 c4085d0 = f22469a;
        if (c4085d0.m18658d(cls) != 2) {
            return new C4122o0(object);
        }
        List<Constructor<? extends InterfaceC4119n>> list = classToAdapters.get(cls);
        Intrinsics.m123812g(list);
        List<Constructor<? extends InterfaceC4119n>> list2 = list;
        if (list2.size() == 1) {
            return new C4080b1(c4085d0.m18656a(list2.get(0), object));
        }
        int size = list2.size();
        InterfaceC4119n[] interfaceC4119nArr = new InterfaceC4119n[size];
        for (int i14 = 0; i14 < size; i14++) {
            interfaceC4119nArr[i14] = f22469a.m18656a(list2.get(i14), object);
        }
        return new C4087e(interfaceC4119nArr);
    }

    /* renamed from: a */
    public final InterfaceC4119n m18656a(Constructor<? extends InterfaceC4119n> constructor, Object object) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        try {
            InterfaceC4119n interfaceC4119nNewInstance = constructor.newInstance(object);
            Intrinsics.checkNotNullExpressionValue(interfaceC4119nNewInstance, "{\n            constructo…tance(`object`)\n        }");
            return interfaceC4119nNewInstance;
        } catch (IllegalAccessException e14) {
            throw new RuntimeException(e14);
        } catch (InstantiationException e15) {
            throw new RuntimeException(e15);
        } catch (InvocationTargetException e16) {
            throw new RuntimeException(e16);
        }
    }

    /* renamed from: b */
    public final Constructor<? extends InterfaceC4119n> m18657b(Class<?> klass) throws NoSuchMethodException, ClassNotFoundException, SecurityException {
        try {
            Package r34 = klass.getPackage();
            String name = klass.getCanonicalName();
            String fullPackage = r34 != null ? r34.getName() : "";
            Intrinsics.checkNotNullExpressionValue(fullPackage, "fullPackage");
            if (fullPackage.length() != 0) {
                Intrinsics.checkNotNullExpressionValue(name, "name");
                name = name.substring(fullPackage.length() + 1);
                Intrinsics.checkNotNullExpressionValue(name, "this as java.lang.String).substring(startIndex)");
            }
            Intrinsics.checkNotNullExpressionValue(name, "if (fullPackage.isEmpty(…g(fullPackage.length + 1)");
            String strM18654c = m18654c(name);
            if (fullPackage.length() != 0) {
                strM18654c = fullPackage + '.' + strM18654c;
            }
            Class<?> cls = Class.forName(strM18654c);
            Intrinsics.m123813h(cls, "null cannot be cast to non-null type java.lang.Class<out androidx.lifecycle.GeneratedAdapter>");
            Constructor declaredConstructor = cls.getDeclaredConstructor(klass);
            if (!declaredConstructor.isAccessible()) {
                declaredConstructor.setAccessible(true);
            }
            return declaredConstructor;
        } catch (ClassNotFoundException unused) {
            return null;
        } catch (NoSuchMethodException e14) {
            throw new RuntimeException(e14);
        }
    }

    /* renamed from: d */
    public final int m18658d(Class<?> klass) throws NoSuchMethodException, ClassNotFoundException, SecurityException {
        Map<Class<?>, Integer> map = callbackCache;
        Integer num = map.get(klass);
        if (num != null) {
            return num.intValue();
        }
        int iM18660g = m18660g(klass);
        map.put(klass, Integer.valueOf(iM18660g));
        return iM18660g;
    }

    /* renamed from: e */
    public final boolean m18659e(Class<?> klass) {
        return klass != null && InterfaceC4147w.class.isAssignableFrom(klass);
    }

    /* renamed from: g */
    public final int m18660g(Class<?> klass) throws NoSuchMethodException, ClassNotFoundException, SecurityException {
        ArrayList arrayList;
        if (klass.getCanonicalName() == null) {
            return 1;
        }
        Constructor<? extends InterfaceC4119n> constructorM18657b = m18657b(klass);
        if (constructorM18657b != null) {
            classToAdapters.put(klass, C41062e.m123518e(constructorM18657b));
            return 2;
        }
        if (C4084d.f22462c.m18649d(klass)) {
            return 1;
        }
        Class<? super Object> superclass = klass.getSuperclass();
        if (m18659e(superclass)) {
            Intrinsics.checkNotNullExpressionValue(superclass, "superclass");
            if (m18658d(superclass) == 1) {
                return 1;
            }
            List<Constructor<? extends InterfaceC4119n>> list = classToAdapters.get(superclass);
            Intrinsics.m123812g(list);
            arrayList = new ArrayList(list);
        } else {
            arrayList = null;
        }
        Class<?>[] interfaces = klass.getInterfaces();
        Intrinsics.checkNotNullExpressionValue(interfaces, "klass.interfaces");
        for (Class<?> intrface : interfaces) {
            if (m18659e(intrface)) {
                Intrinsics.checkNotNullExpressionValue(intrface, "intrface");
                if (m18658d(intrface) == 1) {
                    return 1;
                }
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                List<Constructor<? extends InterfaceC4119n>> list2 = classToAdapters.get(intrface);
                Intrinsics.m123812g(list2);
                arrayList.addAll(list2);
            }
        }
        if (arrayList == null) {
            return 1;
        }
        classToAdapters.put(klass, arrayList);
        return 2;
    }
}

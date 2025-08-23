package kotlin.jvm.internal;

import java.util.Arrays;
import java.util.Collections;
import kotlin.SinceKotlin;
import kotlin.reflect.KClass;
import kotlin.reflect.KDeclarationContainer;
import kotlin.reflect.KFunction;
import kotlin.reflect.KMutableProperty0;
import kotlin.reflect.KMutableProperty1;
import kotlin.reflect.KMutableProperty2;
import kotlin.reflect.KProperty0;
import kotlin.reflect.KProperty1;
import kotlin.reflect.KProperty2;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeProjection;
import kotlin.reflect.jvm.internal.ReflectionFactoryImpl;

/* loaded from: classes11.dex */
public class Reflection {

    /* renamed from: a */
    public static final ReflectionFactory f160330a;

    /* renamed from: b */
    public static final KClass[] f160331b;

    static {
        ReflectionFactory reflectionFactory = null;
        try {
            reflectionFactory = (ReflectionFactory) ReflectionFactoryImpl.class.newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (reflectionFactory == null) {
            reflectionFactory = new ReflectionFactory();
        }
        f160330a = reflectionFactory;
        f160331b = new KClass[0];
    }

    /* renamed from: a */
    public static KClass m123837a(Class cls) {
        return f160330a.mo123854a(cls);
    }

    /* renamed from: b */
    public static KFunction m123838b(FunctionReference functionReference) {
        return f160330a.mo123855b(functionReference);
    }

    /* renamed from: c */
    public static KClass m123839c(Class cls) {
        return f160330a.mo123856c(cls);
    }

    @SinceKotlin
    /* renamed from: d */
    public static KDeclarationContainer m123840d(Class cls) {
        return f160330a.mo123857d(cls, "");
    }

    /* renamed from: e */
    public static KDeclarationContainer m123841e(Class cls, String str) {
        return f160330a.mo123857d(cls, str);
    }

    @SinceKotlin
    /* renamed from: f */
    public static KType m123842f(KType kType) {
        return f160330a.mo123858e(kType);
    }

    /* renamed from: g */
    public static KMutableProperty0 m123843g(MutablePropertyReference0 mutablePropertyReference0) {
        return f160330a.mo123859f(mutablePropertyReference0);
    }

    /* renamed from: h */
    public static KMutableProperty1 m123844h(MutablePropertyReference1 mutablePropertyReference1) {
        return f160330a.mo123860g(mutablePropertyReference1);
    }

    /* renamed from: i */
    public static KMutableProperty2 m123845i(MutablePropertyReference2 mutablePropertyReference2) {
        return f160330a.mo123861h(mutablePropertyReference2);
    }

    @SinceKotlin
    /* renamed from: j */
    public static KType m123846j(Class cls) {
        return f160330a.mo123867n(m123839c(cls), Collections.EMPTY_LIST, true);
    }

    /* renamed from: k */
    public static KProperty0 m123847k(PropertyReference0 propertyReference0) {
        return f160330a.mo123862i(propertyReference0);
    }

    /* renamed from: l */
    public static KProperty1 m123848l(PropertyReference1 propertyReference1) {
        return f160330a.mo123863j(propertyReference1);
    }

    /* renamed from: m */
    public static KProperty2 m123849m(PropertyReference2 propertyReference2) {
        return f160330a.mo123864k(propertyReference2);
    }

    @SinceKotlin
    /* renamed from: n */
    public static String m123850n(FunctionBase functionBase) {
        return f160330a.mo123865l(functionBase);
    }

    @SinceKotlin
    /* renamed from: o */
    public static String m123851o(Lambda lambda) {
        return f160330a.mo123866m(lambda);
    }

    @SinceKotlin
    /* renamed from: p */
    public static KType m123852p(Class cls) {
        return f160330a.mo123867n(m123839c(cls), Collections.EMPTY_LIST, false);
    }

    @SinceKotlin
    /* renamed from: q */
    public static KType m123853q(Class cls, KTypeProjection kTypeProjection, KTypeProjection kTypeProjection2) {
        return f160330a.mo123867n(m123839c(cls), Arrays.asList(kTypeProjection, kTypeProjection2), false);
    }
}

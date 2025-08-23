package kotlin.jvm.internal;

import java.util.List;
import kotlin.SinceKotlin;
import kotlin.reflect.KClass;
import kotlin.reflect.KClassifier;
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

/* loaded from: classes11.dex */
public class ReflectionFactory {
    /* renamed from: a */
    public KClass mo123854a(Class cls) {
        return new ClassReference(cls);
    }

    /* renamed from: c */
    public KClass mo123856c(Class cls) {
        return new ClassReference(cls);
    }

    /* renamed from: d */
    public KDeclarationContainer mo123857d(Class cls, String str) {
        return new PackageReference(cls, str);
    }

    @SinceKotlin
    /* renamed from: e */
    public KType mo123858e(KType kType) {
        TypeReference typeReference = (TypeReference) kType;
        return new TypeReference(kType.getClassifier(), kType.getArguments(), typeReference.getPlatformTypeUpperBound(), typeReference.getFlags() | 2);
    }

    @SinceKotlin
    /* renamed from: l */
    public String mo123865l(FunctionBase functionBase) {
        String string = functionBase.getClass().getGenericInterfaces()[0].toString();
        return string.startsWith("kotlin.jvm.functions.") ? string.substring(21) : string;
    }

    @SinceKotlin
    /* renamed from: m */
    public String mo123866m(Lambda lambda) {
        return mo123865l(lambda);
    }

    @SinceKotlin
    /* renamed from: n */
    public KType mo123867n(KClassifier kClassifier, List<KTypeProjection> list, boolean z14) {
        return new TypeReference(kClassifier, list, z14);
    }

    /* renamed from: b */
    public KFunction mo123855b(FunctionReference functionReference) {
        return functionReference;
    }

    /* renamed from: f */
    public KMutableProperty0 mo123859f(MutablePropertyReference0 mutablePropertyReference0) {
        return mutablePropertyReference0;
    }

    /* renamed from: g */
    public KMutableProperty1 mo123860g(MutablePropertyReference1 mutablePropertyReference1) {
        return mutablePropertyReference1;
    }

    /* renamed from: h */
    public KMutableProperty2 mo123861h(MutablePropertyReference2 mutablePropertyReference2) {
        return mutablePropertyReference2;
    }

    /* renamed from: i */
    public KProperty0 mo123862i(PropertyReference0 propertyReference0) {
        return propertyReference0;
    }

    /* renamed from: j */
    public KProperty1 mo123863j(PropertyReference1 propertyReference1) {
        return propertyReference1;
    }

    /* renamed from: k */
    public KProperty2 mo123864k(PropertyReference2 propertyReference2) {
        return propertyReference2;
    }
}

package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.Collection;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaType;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotation;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaArrayType;
import org.jetbrains.annotations.NotNull;

/* compiled from: ReflectJavaArrayType.kt */
/* loaded from: classes11.dex */
public final class ReflectJavaArrayType extends ReflectJavaType implements JavaArrayType {

    /* renamed from: b */
    @NotNull
    public final Type f161430b;

    /* renamed from: c */
    @NotNull
    public final ReflectJavaType f161431c;

    /* renamed from: d */
    @NotNull
    public final Collection<JavaAnnotation> f161432d;

    /* renamed from: e */
    public final boolean f161433e;

    public ReflectJavaArrayType(@NotNull Type reflectType) {
        ReflectJavaType reflectJavaTypeM125453a;
        Intrinsics.checkNotNullParameter(reflectType, "reflectType");
        this.f161430b = reflectType;
        Type typeMo125386O = mo125386O();
        if (!(typeMo125386O instanceof GenericArrayType)) {
            if (typeMo125386O instanceof Class) {
                Class cls = (Class) typeMo125386O;
                if (cls.isArray()) {
                    ReflectJavaType.Factory factory = ReflectJavaType.f161453a;
                    Class<?> componentType = cls.getComponentType();
                    Intrinsics.checkNotNullExpressionValue(componentType, "getComponentType(...)");
                    reflectJavaTypeM125453a = factory.m125453a(componentType);
                }
            }
            throw new IllegalArgumentException("Not an array type (" + mo125386O().getClass() + "): " + mo125386O());
        }
        ReflectJavaType.Factory factory2 = ReflectJavaType.f161453a;
        Type genericComponentType = ((GenericArrayType) typeMo125386O).getGenericComponentType();
        Intrinsics.checkNotNullExpressionValue(genericComponentType, "getGenericComponentType(...)");
        reflectJavaTypeM125453a = factory2.m125453a(genericComponentType);
        this.f161431c = reflectJavaTypeM125453a;
        this.f161432d = C41063f.m123527n();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaType
    @NotNull
    /* renamed from: O */
    public Type mo125386O() {
        return this.f161430b;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaArrayType
    @NotNull
    /* renamed from: P, reason: merged with bridge method [inline-methods] */
    public ReflectJavaType mo125388l() {
        return this.f161431c;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationOwner
    @NotNull
    public Collection<JavaAnnotation> getAnnotations() {
        return this.f161432d;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationOwner
    /* renamed from: v */
    public boolean mo125389v() {
        return this.f161433e;
    }
}

package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Collection;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaType;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotation;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaWildcardType;
import org.jetbrains.annotations.NotNull;

/* compiled from: ReflectJavaWildcardType.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class ReflectJavaWildcardType extends ReflectJavaType implements JavaWildcardType {

    /* renamed from: b */
    @NotNull
    public final WildcardType f161459b;

    /* renamed from: c */
    @NotNull
    public final Collection<JavaAnnotation> f161460c;

    /* renamed from: d */
    public final boolean f161461d;

    public ReflectJavaWildcardType(@NotNull WildcardType reflectType) {
        Intrinsics.checkNotNullParameter(reflectType, "reflectType");
        this.f161459b = reflectType;
        this.f161460c = C41063f.m123527n();
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaWildcardType
    /* renamed from: M */
    public boolean mo125457M() {
        Intrinsics.checkNotNullExpressionValue(mo125386O().getUpperBounds(), "getUpperBounds(...)");
        return !Intrinsics.m123810e(ArraysKt___ArraysKt.m123239X(r1), Object.class);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaWildcardType
    /* renamed from: P, reason: merged with bridge method [inline-methods] */
    public ReflectJavaType mo125460q() {
        Type[] upperBounds = mo125386O().getUpperBounds();
        Type[] lowerBounds = mo125386O().getLowerBounds();
        if (upperBounds.length > 1 || lowerBounds.length > 1) {
            throw new UnsupportedOperationException("Wildcard types with many bounds are not yet supported: " + mo125386O());
        }
        if (lowerBounds.length == 1) {
            ReflectJavaType.Factory factory = ReflectJavaType.f161453a;
            Intrinsics.m123812g(lowerBounds);
            Object objM123218M0 = ArraysKt___ArraysKt.m123218M0(lowerBounds);
            Intrinsics.checkNotNullExpressionValue(objM123218M0, "single(...)");
            return factory.m125453a((Type) objM123218M0);
        }
        if (upperBounds.length == 1) {
            Intrinsics.m123812g(upperBounds);
            Type type = (Type) ArraysKt___ArraysKt.m123218M0(upperBounds);
            if (!Intrinsics.m123810e(type, Object.class)) {
                ReflectJavaType.Factory factory2 = ReflectJavaType.f161453a;
                Intrinsics.m123812g(type);
                return factory2.m125453a(type);
            }
        }
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaType
    @NotNull
    /* renamed from: Q, reason: merged with bridge method [inline-methods] */
    public WildcardType mo125386O() {
        return this.f161459b;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationOwner
    @NotNull
    public Collection<JavaAnnotation> getAnnotations() {
        return this.f161460c;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationOwner
    /* renamed from: v */
    public boolean mo125389v() {
        return this.f161461d;
    }
}

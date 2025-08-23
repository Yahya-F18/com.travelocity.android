package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import org.jetbrains.annotations.NotNull;

/* compiled from: AnnotationsTypeAttribute.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class AnnotationsTypeAttributeKt {

    /* renamed from: a */
    public static final /* synthetic */ KProperty<Object>[] f163744a = {Reflection.m123848l(new PropertyReference1Impl(Reflection.m123841e(AnnotationsTypeAttributeKt.class, "descriptors"), "annotationsAttribute", "getAnnotationsAttribute(Lorg/jetbrains/kotlin/types/TypeAttributes;)Lorg/jetbrains/kotlin/types/AnnotationsTypeAttribute;"))};

    /* renamed from: b */
    @NotNull
    public static final ReadOnlyProperty f163745b;

    static {
        ReadOnlyProperty readOnlyPropertyM130011c = TypeAttributes.f163804e.m130011c(Reflection.m123839c(AnnotationsTypeAttribute.class));
        Intrinsics.m123813h(readOnlyPropertyM130011c, "null cannot be cast to non-null type kotlin.properties.ReadOnlyProperty<org.jetbrains.kotlin.types.TypeAttributes, T of org.jetbrains.kotlin.types.TypeAttributes.Companion.attributeAccessor?>");
        f163745b = readOnlyPropertyM130011c;
    }

    @NotNull
    /* renamed from: a */
    public static final Annotations m129478a(@NotNull TypeAttributes typeAttributes) {
        Annotations annotationsM129476e;
        Intrinsics.checkNotNullParameter(typeAttributes, "<this>");
        AnnotationsTypeAttribute annotationsTypeAttributeM129479b = m129479b(typeAttributes);
        return (annotationsTypeAttributeM129479b == null || (annotationsM129476e = annotationsTypeAttributeM129479b.m129476e()) == null) ? Annotations.f161070o0.m125012b() : annotationsM129476e;
    }

    /* renamed from: b */
    public static final AnnotationsTypeAttribute m129479b(@NotNull TypeAttributes typeAttributes) {
        Intrinsics.checkNotNullParameter(typeAttributes, "<this>");
        return (AnnotationsTypeAttribute) f163745b.getValue(typeAttributes, f163744a[0]);
    }
}

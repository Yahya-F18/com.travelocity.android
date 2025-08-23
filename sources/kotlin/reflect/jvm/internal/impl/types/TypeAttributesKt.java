package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributeTranslator;
import org.jetbrains.annotations.NotNull;

/* compiled from: TypeAttributes.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class TypeAttributesKt {
    @NotNull
    /* renamed from: a */
    public static final TypeAttributes m129619a(@NotNull TypeAttributes typeAttributes, @NotNull Annotations newAnnotations) {
        TypeAttributes typeAttributesM129614u;
        Intrinsics.checkNotNullParameter(typeAttributes, "<this>");
        Intrinsics.checkNotNullParameter(newAnnotations, "newAnnotations");
        if (AnnotationsTypeAttributeKt.m129478a(typeAttributes) == newAnnotations) {
            return typeAttributes;
        }
        AnnotationsTypeAttribute annotationsTypeAttributeM129479b = AnnotationsTypeAttributeKt.m129479b(typeAttributes);
        if (annotationsTypeAttributeM129479b != null && (typeAttributesM129614u = typeAttributes.m129614u(annotationsTypeAttributeM129479b)) != null) {
            typeAttributes = typeAttributesM129614u;
        }
        return (newAnnotations.iterator().hasNext() || !newAnnotations.isEmpty()) ? typeAttributes.m129613t(new AnnotationsTypeAttribute(newAnnotations)) : typeAttributes;
    }

    @NotNull
    /* renamed from: b */
    public static final TypeAttributes m129620b(@NotNull Annotations annotations) {
        Intrinsics.checkNotNullParameter(annotations, "<this>");
        return TypeAttributeTranslator.DefaultImpls.m129607a(DefaultTypeAttributeTranslator.f163750a, annotations, null, null, 6, null);
    }
}

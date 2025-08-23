package kotlin.reflect.jvm.internal.impl.types;

import kotlin.collections.C41062e;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import org.jetbrains.annotations.NotNull;

/* compiled from: TypeAttributeTranslator.kt */
/* loaded from: classes11.dex */
public final class DefaultTypeAttributeTranslator implements TypeAttributeTranslator {

    /* renamed from: a */
    @NotNull
    public static final DefaultTypeAttributeTranslator f163750a = new DefaultTypeAttributeTranslator();

    private DefaultTypeAttributeTranslator() {
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeAttributeTranslator
    @NotNull
    /* renamed from: a */
    public TypeAttributes mo129483a(@NotNull Annotations annotations, TypeConstructor typeConstructor, DeclarationDescriptor declarationDescriptor) {
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        return annotations.isEmpty() ? TypeAttributes.f163804e.m129618j() : TypeAttributes.f163804e.m129617i(C41062e.m123518e(new AnnotationsTypeAttribute(annotations)));
    }
}

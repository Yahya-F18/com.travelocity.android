package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotated;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes11.dex */
public interface DeclarationDescriptor extends Named, Annotated {
    /* renamed from: Y */
    <R, D> R mo124833Y(DeclarationDescriptorVisitor<R, D> declarationDescriptorVisitor, D d14);

    @NotNull
    /* renamed from: a */
    DeclarationDescriptor mo124810a();

    /* renamed from: b */
    DeclarationDescriptor mo124658b();
}

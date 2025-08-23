package kotlin.reflect.jvm.internal.impl.descriptors;

import org.jetbrains.annotations.NotNull;

/* loaded from: classes11.dex */
public interface MemberDescriptor extends DeclarationDescriptorNonRoot, DeclarationDescriptorWithVisibility {
    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithVisibility
    @NotNull
    DescriptorVisibility getVisibility();

    boolean isExternal();

    /* renamed from: k0 */
    boolean mo124662k0();

    @NotNull
    /* renamed from: l */
    Modality mo124663l();

    /* renamed from: t0 */
    boolean mo124669t0();
}

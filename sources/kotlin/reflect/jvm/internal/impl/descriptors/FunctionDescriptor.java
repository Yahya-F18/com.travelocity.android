package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.Collection;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitution;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes11.dex */
public interface FunctionDescriptor extends CallableMemberDescriptor {

    public interface CopyBuilder<D extends FunctionDescriptor> {
        @NotNull
        /* renamed from: a */
        CopyBuilder<D> mo124885a(ReceiverParameterDescriptor receiverParameterDescriptor);

        @NotNull
        /* renamed from: b */
        CopyBuilder<D> mo124886b(ReceiverParameterDescriptor receiverParameterDescriptor);

        D build();

        @NotNull
        /* renamed from: c */
        CopyBuilder<D> mo124887c(@NotNull TypeSubstitution typeSubstitution);

        @NotNull
        /* renamed from: d */
        <V> CopyBuilder<D> mo124888d(@NotNull CallableDescriptor.UserDataKey<V> userDataKey, V v14);

        @NotNull
        /* renamed from: e */
        CopyBuilder<D> mo124889e();

        @NotNull
        /* renamed from: f */
        CopyBuilder<D> mo124890f(@NotNull Name name);

        @NotNull
        /* renamed from: g */
        CopyBuilder<D> mo124891g();

        @NotNull
        /* renamed from: h */
        CopyBuilder<D> mo124892h(@NotNull KotlinType kotlinType);

        @NotNull
        /* renamed from: i */
        CopyBuilder<D> mo124893i(CallableMemberDescriptor callableMemberDescriptor);

        @NotNull
        /* renamed from: j */
        CopyBuilder<D> mo124894j(boolean z14);

        @NotNull
        /* renamed from: k */
        CopyBuilder<D> mo124895k(@NotNull List<TypeParameterDescriptor> list);

        @NotNull
        /* renamed from: l */
        CopyBuilder<D> mo124896l(@NotNull Annotations annotations);

        @NotNull
        /* renamed from: m */
        CopyBuilder<D> mo124897m();

        @NotNull
        /* renamed from: n */
        CopyBuilder<D> mo124898n(@NotNull List<ValueParameterDescriptor> list);

        @NotNull
        /* renamed from: o */
        CopyBuilder<D> mo124899o();

        @NotNull
        /* renamed from: p */
        CopyBuilder<D> mo124900p(@NotNull DescriptorVisibility descriptorVisibility);

        @NotNull
        /* renamed from: q */
        CopyBuilder<D> mo124901q(@NotNull Modality modality);

        @NotNull
        /* renamed from: r */
        CopyBuilder<D> mo124902r(@NotNull DeclarationDescriptor declarationDescriptor);

        @NotNull
        /* renamed from: s */
        CopyBuilder<D> mo124903s(@NotNull CallableMemberDescriptor.Kind kind);

        @NotNull
        /* renamed from: t */
        CopyBuilder<D> mo124904t();
    }

    /* renamed from: A0 */
    FunctionDescriptor mo124881A0();

    /* renamed from: G0 */
    boolean mo124882G0();

    /* renamed from: U */
    boolean mo124883U();

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    @NotNull
    /* renamed from: a */
    FunctionDescriptor mo124810a();

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorNonRoot, kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    @NotNull
    /* renamed from: b */
    DeclarationDescriptor mo124658b();

    /* renamed from: c */
    FunctionDescriptor mo124820c(@NotNull TypeSubstitutor typeSubstitutor);

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor
    @NotNull
    /* renamed from: g */
    Collection<? extends FunctionDescriptor> mo124812g();

    boolean isInfix();

    boolean isInline();

    boolean isOperator();

    boolean isSuspend();

    @NotNull
    /* renamed from: n */
    CopyBuilder<? extends FunctionDescriptor> mo124884n();

    /* renamed from: z */
    boolean mo124686z();
}

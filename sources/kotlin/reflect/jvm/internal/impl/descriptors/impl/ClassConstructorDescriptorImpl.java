package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.name.SpecialNames;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes11.dex */
public class ClassConstructorDescriptorImpl extends FunctionDescriptorImpl implements ClassConstructorDescriptor {

    /* renamed from: H */
    public final boolean f161185H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClassConstructorDescriptorImpl(@NotNull ClassDescriptor classDescriptor, ConstructorDescriptor constructorDescriptor, @NotNull Annotations annotations, boolean z14, @NotNull CallableMemberDescriptor.Kind kind, @NotNull SourceElement sourceElement) {
        super(classDescriptor, constructorDescriptor, annotations, SpecialNames.f162881j, kind, sourceElement);
        if (classDescriptor == null) {
            m125068r0(0);
        }
        if (annotations == null) {
            m125068r0(1);
        }
        if (kind == null) {
            m125068r0(2);
        }
        if (sourceElement == null) {
            m125068r0(3);
        }
        this.f161185H = z14;
    }

    @NotNull
    /* renamed from: n1 */
    public static ClassConstructorDescriptorImpl m125067n1(@NotNull ClassDescriptor classDescriptor, @NotNull Annotations annotations, boolean z14, @NotNull SourceElement sourceElement) {
        if (classDescriptor == null) {
            m125068r0(4);
        }
        if (annotations == null) {
            m125068r0(5);
        }
        if (sourceElement == null) {
            m125068r0(6);
        }
        return new ClassConstructorDescriptorImpl(classDescriptor, null, annotations, z14, CallableMemberDescriptor.Kind.DECLARATION, sourceElement);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x001a  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x000e  */
    /* renamed from: r0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static /* synthetic */ void m125068r0(int r8) {
        /*
            Method dump skipped, instructions count: 354
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.descriptors.impl.ClassConstructorDescriptorImpl.m125068r0(int):void");
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor
    @NotNull
    /* renamed from: L */
    public ClassDescriptor mo124831L() {
        ClassDescriptor classDescriptorMo124658b = mo124658b();
        if (classDescriptorMo124658b == null) {
            m125068r0(18);
        }
        return classDescriptorMo124658b;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.FunctionDescriptorImpl, kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor
    /* renamed from: T */
    public void mo124816T(@NotNull Collection<? extends CallableMemberDescriptor> collection) {
        if (collection == null) {
            m125068r0(22);
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.FunctionDescriptorImpl, kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    /* renamed from: Y */
    public <R, D> R mo124833Y(DeclarationDescriptorVisitor<R, D> declarationDescriptorVisitor, D d14) {
        return declarationDescriptorVisitor.mo124229f(this, d14);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.FunctionDescriptorImpl, kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor
    @NotNull
    /* renamed from: g */
    public Collection<? extends FunctionDescriptor> mo124812g() {
        Set set = Collections.EMPTY_SET;
        if (set == null) {
            m125068r0(21);
        }
        return set;
    }

    @NotNull
    /* renamed from: k1 */
    public final List<ReceiverParameterDescriptor> m125070k1() {
        ClassDescriptor classDescriptorMo124658b = mo124658b();
        if (classDescriptorMo124658b.mo124824l0().isEmpty()) {
            List<ReceiverParameterDescriptor> list = Collections.EMPTY_LIST;
            if (list == null) {
                m125068r0(16);
            }
            return list;
        }
        List<ReceiverParameterDescriptor> listMo124824l0 = classDescriptorMo124658b.mo124824l0();
        if (listMo124824l0 == null) {
            m125068r0(15);
        }
        return listMo124824l0;
    }

    /* renamed from: l1 */
    public ReceiverParameterDescriptor m125071l1() {
        ClassDescriptor classDescriptorMo124658b = mo124658b();
        if (!classDescriptorMo124658b.mo124674y()) {
            return null;
        }
        DeclarationDescriptor declarationDescriptorMo124658b = classDescriptorMo124658b.mo124658b();
        if (declarationDescriptorMo124658b instanceof ClassDescriptor) {
            return ((ClassDescriptor) declarationDescriptorMo124658b).mo124823W();
        }
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.FunctionDescriptorImpl, kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor
    @NotNull
    /* renamed from: m1, reason: merged with bridge method [inline-methods] */
    public ClassConstructorDescriptor mo124817g0(DeclarationDescriptor declarationDescriptor, Modality modality, DescriptorVisibility descriptorVisibility, CallableMemberDescriptor.Kind kind, boolean z14) {
        ClassConstructorDescriptor classConstructorDescriptor = (ClassConstructorDescriptor) super.mo124817g0(declarationDescriptor, modality, descriptorVisibility, kind, z14);
        if (classConstructorDescriptor == null) {
            m125068r0(27);
        }
        return classConstructorDescriptor;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor
    /* renamed from: o0 */
    public boolean mo124832o0() {
        return this.f161185H;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.FunctionDescriptorImpl
    @NotNull
    /* renamed from: o1, reason: merged with bridge method [inline-methods] */
    public ClassConstructorDescriptorImpl mo124683L0(@NotNull DeclarationDescriptor declarationDescriptor, FunctionDescriptor functionDescriptor, @NotNull CallableMemberDescriptor.Kind kind, Name name, @NotNull Annotations annotations, @NotNull SourceElement sourceElement) {
        if (declarationDescriptor == null) {
            m125068r0(23);
        }
        if (kind == null) {
            m125068r0(24);
        }
        if (annotations == null) {
            m125068r0(25);
        }
        if (sourceElement == null) {
            m125068r0(26);
        }
        CallableMemberDescriptor.Kind kind2 = CallableMemberDescriptor.Kind.DECLARATION;
        if (kind == kind2 || kind == CallableMemberDescriptor.Kind.SYNTHESIZED) {
            return new ClassConstructorDescriptorImpl((ClassDescriptor) declarationDescriptor, this, annotations, this.f161185H, kind2, sourceElement);
        }
        throw new IllegalStateException("Attempt at creating a constructor that is not a declaration: \ncopy from: " + this + "\nnewOwner: " + declarationDescriptor + "\nkind: " + kind);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.DeclarationDescriptorNonRootImpl, kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    @NotNull
    /* renamed from: p1, reason: merged with bridge method [inline-methods] */
    public ClassDescriptor mo124658b() {
        ClassDescriptor classDescriptor = (ClassDescriptor) super.mo124658b();
        if (classDescriptor == null) {
            m125068r0(17);
        }
        return classDescriptor;
    }

    /* renamed from: q1 */
    public ClassConstructorDescriptorImpl m125075q1(@NotNull List<ValueParameterDescriptor> list, @NotNull DescriptorVisibility descriptorVisibility) {
        if (list == null) {
            m125068r0(13);
        }
        if (descriptorVisibility == null) {
            m125068r0(14);
        }
        m125076r1(list, descriptorVisibility, mo124658b().mo124670u());
        return this;
    }

    /* renamed from: r1 */
    public ClassConstructorDescriptorImpl m125076r1(@NotNull List<ValueParameterDescriptor> list, @NotNull DescriptorVisibility descriptorVisibility, @NotNull List<TypeParameterDescriptor> list2) {
        if (list == null) {
            m125068r0(10);
        }
        if (descriptorVisibility == null) {
            m125068r0(11);
        }
        if (list2 == null) {
            m125068r0(12);
        }
        super.mo125117R0(null, m125071l1(), m125070k1(), list2, list, null, Modality.f161004e, descriptorVisibility);
        return this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.FunctionDescriptorImpl, kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.Substitutable
    /* renamed from: c */
    public ClassConstructorDescriptor mo124820c(@NotNull TypeSubstitutor typeSubstitutor) {
        if (typeSubstitutor == null) {
            m125068r0(20);
        }
        return (ClassConstructorDescriptor) super.mo124820c(typeSubstitutor);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.FunctionDescriptorImpl, kotlin.reflect.jvm.internal.impl.descriptors.impl.DeclarationDescriptorNonRootImpl, kotlin.reflect.jvm.internal.impl.descriptors.impl.DeclarationDescriptorImpl, kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ClassConstructorDescriptor mo125214K0() {
        ClassConstructorDescriptor classConstructorDescriptor = (ClassConstructorDescriptor) super.mo125214K0();
        if (classConstructorDescriptor == null) {
            m125068r0(19);
        }
        return classConstructorDescriptor;
    }
}

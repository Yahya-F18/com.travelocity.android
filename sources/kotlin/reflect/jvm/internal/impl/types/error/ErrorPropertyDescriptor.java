package kotlin.reflect.jvm.internal.impl.types.error;

import java.util.Collection;
import java.util.List;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.FieldDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyAccessorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyGetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertySetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import org.jetbrains.annotations.NotNull;

/* compiled from: ErrorPropertyDescriptor.kt */
/* loaded from: classes11.dex */
public final class ErrorPropertyDescriptor implements PropertyDescriptor {

    /* renamed from: d */
    public final /* synthetic */ PropertyDescriptorImpl f163926d;

    public ErrorPropertyDescriptor() {
        ErrorUtils errorUtils = ErrorUtils.f164040a;
        PropertyDescriptorImpl propertyDescriptorImplM125220P0 = PropertyDescriptorImpl.m125220P0(errorUtils.m129906h(), Annotations.f161070o0.m125012b(), Modality.f161006g, DescriptorVisibilities.f160985e, true, Name.m127887r(ErrorEntity.f163913i.m129878b()), CallableMemberDescriptor.Kind.DECLARATION, SourceElement.f161032a, false, false, false, false, false, false);
        propertyDescriptorImplM125220P0.m125238c1(errorUtils.m129909k(), C41063f.m123527n(), null, null, C41063f.m123527n());
        this.f163926d = propertyDescriptorImplM125220P0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.VariableDescriptor
    /* renamed from: D */
    public boolean mo124991D() {
        return this.f163926d.mo124991D();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor
    @NotNull
    /* renamed from: D0 */
    public List<ReceiverParameterDescriptor> mo124808D0() {
        List<ReceiverParameterDescriptor> listMo124808D0 = this.f163926d.mo124808D0();
        Intrinsics.checkNotNullExpressionValue(listMo124808D0, "getContextReceiverParameters(...)");
        return listMo124808D0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor
    /* renamed from: E */
    public FieldDescriptor mo124953E() {
        return this.f163926d.mo124953E();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.VariableDescriptor
    /* renamed from: E0 */
    public boolean mo124992E0() {
        return this.f163926d.mo124992E0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.VariableDescriptor
    /* renamed from: K */
    public boolean mo124993K() {
        return this.f163926d.mo124993K();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor
    /* renamed from: P */
    public <V> V mo124809P(CallableDescriptor.UserDataKey<V> userDataKey) {
        return (V) this.f163926d.mo124809P(userDataKey);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor
    /* renamed from: Q */
    public FieldDescriptor mo124954Q() {
        return this.f163926d.mo124954Q();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor
    /* renamed from: T */
    public void mo124816T(@NotNull Collection<? extends CallableMemberDescriptor> overriddenDescriptors) {
        Intrinsics.checkNotNullParameter(overriddenDescriptors, "overriddenDescriptors");
        this.f163926d.mo124816T(overriddenDescriptors);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    /* renamed from: Y */
    public <R, D> R mo124833Y(DeclarationDescriptorVisitor<R, D> declarationDescriptorVisitor, D d14) {
        return (R) this.f163926d.mo124833Y(declarationDescriptorVisitor, d14);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.VariableDescriptorWithAccessors
    /* renamed from: Z */
    public boolean mo124995Z() {
        return this.f163926d.mo124995Z();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    @NotNull
    /* renamed from: a */
    public PropertyDescriptor mo125214K0() {
        PropertyDescriptor propertyDescriptorMo125214K0 = this.f163926d.mo125214K0();
        Intrinsics.checkNotNullExpressionValue(propertyDescriptorMo125214K0, "getOriginal(...)");
        return propertyDescriptorMo125214K0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorNonRoot, kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    @NotNull
    /* renamed from: b */
    public DeclarationDescriptor mo124658b() {
        DeclarationDescriptor declarationDescriptorMo124658b = this.f163926d.mo124658b();
        Intrinsics.checkNotNullExpressionValue(declarationDescriptorMo124658b, "getContainingDeclaration(...)");
        return declarationDescriptorMo124658b;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.Substitutable
    /* renamed from: c */
    public PropertyDescriptor mo124820c(@NotNull TypeSubstitutor substitutor) {
        Intrinsics.checkNotNullParameter(substitutor, "substitutor");
        return this.f163926d.mo124820c(substitutor);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor
    /* renamed from: d */
    public PropertySetterDescriptor mo124955d() {
        return this.f163926d.mo124955d();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor
    /* renamed from: e0 */
    public ReceiverParameterDescriptor mo124811e0() {
        return this.f163926d.mo124811e0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor
    /* renamed from: f */
    public PropertyGetterDescriptor mo124956f() {
        return this.f163926d.mo124956f();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor
    @NotNull
    /* renamed from: g */
    public Collection<? extends PropertyDescriptor> mo124812g() {
        Collection<? extends PropertyDescriptor> collectionMo124812g = this.f163926d.mo124812g();
        Intrinsics.checkNotNullExpressionValue(collectionMo124812g, "getOverriddenDescriptors(...)");
        return collectionMo124812g;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor
    @NotNull
    /* renamed from: g0 */
    public CallableMemberDescriptor mo124817g0(DeclarationDescriptor declarationDescriptor, Modality modality, DescriptorVisibility descriptorVisibility, CallableMemberDescriptor.Kind kind, boolean z14) {
        PropertyDescriptor propertyDescriptorMo124817g0 = this.f163926d.mo124817g0(declarationDescriptor, modality, descriptorVisibility, kind, z14);
        Intrinsics.checkNotNullExpressionValue(propertyDescriptorMo124817g0, "copy(...)");
        return propertyDescriptorMo124817g0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotated
    @NotNull
    public Annotations getAnnotations() {
        Annotations annotations = this.f163926d.getAnnotations();
        Intrinsics.checkNotNullExpressionValue(annotations, "<get-annotations>(...)");
        return annotations;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.Named
    @NotNull
    public Name getName() {
        Name name = this.f163926d.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return name;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor
    public KotlinType getReturnType() {
        return this.f163926d.getReturnType();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ValueDescriptor
    @NotNull
    public KotlinType getType() {
        KotlinType type = this.f163926d.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        return type;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor
    @NotNull
    public List<TypeParameterDescriptor> getTypeParameters() {
        List<TypeParameterDescriptor> typeParameters = this.f163926d.getTypeParameters();
        Intrinsics.checkNotNullExpressionValue(typeParameters, "getTypeParameters(...)");
        return typeParameters;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithVisibility
    @NotNull
    public DescriptorVisibility getVisibility() {
        DescriptorVisibility visibility = this.f163926d.getVisibility();
        Intrinsics.checkNotNullExpressionValue(visibility, "getVisibility(...)");
        return visibility;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor
    @NotNull
    /* renamed from: h */
    public CallableMemberDescriptor.Kind mo124818h() {
        CallableMemberDescriptor.Kind kindMo124818h = this.f163926d.mo124818h();
        Intrinsics.checkNotNullExpressionValue(kindMo124818h, "getKind(...)");
        return kindMo124818h;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor
    /* renamed from: h0 */
    public ReceiverParameterDescriptor mo124813h0() {
        return this.f163926d.mo124813h0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithSource
    @NotNull
    /* renamed from: i */
    public SourceElement mo124660i() {
        SourceElement sourceElementMo124660i = this.f163926d.mo124660i();
        Intrinsics.checkNotNullExpressionValue(sourceElementMo124660i, "getSource(...)");
        return sourceElementMo124660i;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor
    public boolean isExternal() {
        return this.f163926d.isExternal();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor
    @NotNull
    /* renamed from: j */
    public List<ValueParameterDescriptor> mo124814j() {
        List<ValueParameterDescriptor> listMo124814j = this.f163926d.mo124814j();
        Intrinsics.checkNotNullExpressionValue(listMo124814j, "getValueParameters(...)");
        return listMo124814j;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor
    /* renamed from: k0 */
    public boolean mo124662k0() {
        return this.f163926d.mo124662k0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor
    @NotNull
    /* renamed from: l */
    public Modality mo124663l() {
        Modality modalityMo124663l = this.f163926d.mo124663l();
        Intrinsics.checkNotNullExpressionValue(modalityMo124663l, "getModality(...)");
        return modalityMo124663l;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor
    /* renamed from: q0 */
    public boolean mo124815q0() {
        return this.f163926d.mo124815q0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor
    /* renamed from: t0 */
    public boolean mo124669t0() {
        return this.f163926d.mo124669t0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor
    @NotNull
    /* renamed from: w */
    public List<PropertyAccessorDescriptor> mo124957w() {
        List<PropertyAccessorDescriptor> listMo124957w = this.f163926d.mo124957w();
        Intrinsics.checkNotNullExpressionValue(listMo124957w, "getAccessors(...)");
        return listMo124957w;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.VariableDescriptor
    /* renamed from: w0 */
    public ConstantValue<?> mo124994w0() {
        return this.f163926d.mo124994w0();
    }
}

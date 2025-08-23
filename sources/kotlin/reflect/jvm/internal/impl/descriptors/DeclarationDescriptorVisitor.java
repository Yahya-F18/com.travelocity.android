package kotlin.reflect.jvm.internal.impl.descriptors;

/* loaded from: classes11.dex */
public interface DeclarationDescriptorVisitor<R, D> {
    /* renamed from: a */
    R mo124834a(ClassDescriptor classDescriptor, D d14);

    /* renamed from: b */
    R mo124835b(PackageViewDescriptor packageViewDescriptor, D d14);

    /* renamed from: c */
    R mo124051c(PropertyDescriptor propertyDescriptor, D d14);

    /* renamed from: d */
    R mo124836d(PropertySetterDescriptor propertySetterDescriptor, D d14);

    /* renamed from: e */
    R mo124837e(ValueParameterDescriptor valueParameterDescriptor, D d14);

    /* renamed from: f */
    R mo124229f(ConstructorDescriptor constructorDescriptor, D d14);

    /* renamed from: g */
    R mo124838g(ReceiverParameterDescriptor receiverParameterDescriptor, D d14);

    /* renamed from: h */
    R mo124839h(TypeParameterDescriptor typeParameterDescriptor, D d14);

    /* renamed from: i */
    R mo124840i(TypeAliasDescriptor typeAliasDescriptor, D d14);

    /* renamed from: j */
    R mo124841j(PropertyGetterDescriptor propertyGetterDescriptor, D d14);

    /* renamed from: k */
    R mo124842k(PackageFragmentDescriptor packageFragmentDescriptor, D d14);

    /* renamed from: l */
    R mo124052l(FunctionDescriptor functionDescriptor, D d14);

    /* renamed from: m */
    R mo124843m(ModuleDescriptor moduleDescriptor, D d14);
}

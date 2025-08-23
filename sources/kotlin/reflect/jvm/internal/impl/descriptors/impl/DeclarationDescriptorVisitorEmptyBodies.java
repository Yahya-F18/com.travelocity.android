package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageViewDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyGetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertySetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.VariableDescriptor;

/* loaded from: classes11.dex */
public class DeclarationDescriptorVisitorEmptyBodies<R, D> implements DeclarationDescriptorVisitor<R, D> {
    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor
    /* renamed from: a */
    public R mo124834a(ClassDescriptor classDescriptor, D d14) {
        return m125083n(classDescriptor, d14);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor
    /* renamed from: b */
    public R mo124835b(PackageViewDescriptor packageViewDescriptor, D d14) {
        return m125083n(packageViewDescriptor, d14);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor
    /* renamed from: c */
    public R mo124051c(PropertyDescriptor propertyDescriptor, D d14) {
        return m125084o(propertyDescriptor, d14);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor
    /* renamed from: d */
    public R mo124836d(PropertySetterDescriptor propertySetterDescriptor, D d14) {
        return mo124052l(propertySetterDescriptor, d14);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor
    /* renamed from: e */
    public R mo124837e(ValueParameterDescriptor valueParameterDescriptor, D d14) {
        return m125084o(valueParameterDescriptor, d14);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor
    /* renamed from: f */
    public R mo124229f(ConstructorDescriptor constructorDescriptor, D d14) {
        return mo124052l(constructorDescriptor, d14);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor
    /* renamed from: g */
    public R mo124838g(ReceiverParameterDescriptor receiverParameterDescriptor, D d14) {
        return m125083n(receiverParameterDescriptor, d14);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor
    /* renamed from: h */
    public R mo124839h(TypeParameterDescriptor typeParameterDescriptor, D d14) {
        return m125083n(typeParameterDescriptor, d14);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor
    /* renamed from: i */
    public R mo124840i(TypeAliasDescriptor typeAliasDescriptor, D d14) {
        return m125083n(typeAliasDescriptor, d14);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor
    /* renamed from: j */
    public R mo124841j(PropertyGetterDescriptor propertyGetterDescriptor, D d14) {
        return mo124052l(propertyGetterDescriptor, d14);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor
    /* renamed from: k */
    public R mo124842k(PackageFragmentDescriptor packageFragmentDescriptor, D d14) {
        return m125083n(packageFragmentDescriptor, d14);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor
    /* renamed from: l */
    public R mo124052l(FunctionDescriptor functionDescriptor, D d14) {
        return m125083n(functionDescriptor, d14);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor
    /* renamed from: m */
    public R mo124843m(ModuleDescriptor moduleDescriptor, D d14) {
        return m125083n(moduleDescriptor, d14);
    }

    /* renamed from: n */
    public R m125083n(DeclarationDescriptor declarationDescriptor, D d14) {
        return null;
    }

    /* renamed from: o */
    public R m125084o(VariableDescriptor variableDescriptor, D d14) {
        return m125083n(variableDescriptor, d14);
    }
}

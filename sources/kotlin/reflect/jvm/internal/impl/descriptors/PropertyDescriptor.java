package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.Collection;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes11.dex */
public interface PropertyDescriptor extends CallableMemberDescriptor, VariableDescriptorWithAccessors {
    /* renamed from: E */
    FieldDescriptor mo124953E();

    /* renamed from: Q */
    FieldDescriptor mo124954Q();

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    @NotNull
    /* renamed from: a */
    PropertyDescriptor mo124810a();

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.Substitutable
    /* renamed from: c */
    PropertyDescriptor mo124820c(@NotNull TypeSubstitutor typeSubstitutor);

    /* renamed from: d */
    PropertySetterDescriptor mo124955d();

    /* renamed from: f */
    PropertyGetterDescriptor mo124956f();

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor
    @NotNull
    /* renamed from: g */
    Collection<? extends PropertyDescriptor> mo124812g();

    @NotNull
    /* renamed from: w */
    List<PropertyAccessorDescriptor> mo124957w();
}

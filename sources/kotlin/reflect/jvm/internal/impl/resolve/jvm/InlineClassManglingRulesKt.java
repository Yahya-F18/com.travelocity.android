package kotlin.reflect.jvm.internal.impl.resolve.jvm;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.resolve.InlineClassesUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: inlineClassManglingRules.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class InlineClassManglingRulesKt {
    /* renamed from: a */
    public static final boolean m128910a(ClassDescriptor classDescriptor) {
        return Intrinsics.m123810e(DescriptorUtilsKt.m128885o(classDescriptor), StandardNames.f160731w);
    }

    /* renamed from: b */
    public static final boolean m128911b(KotlinType kotlinType, boolean z14) {
        ClassifierDescriptor classifierDescriptorMo124677c = kotlinType.mo128792M0().mo124677c();
        TypeParameterDescriptor typeParameterDescriptor = classifierDescriptorMo124677c instanceof TypeParameterDescriptor ? (TypeParameterDescriptor) classifierDescriptorMo124677c : null;
        if (typeParameterDescriptor == null) {
            return false;
        }
        return (z14 || !InlineClassesUtilsKt.m128626d(typeParameterDescriptor)) && m128914e(TypeUtilsKt.m129942o(typeParameterDescriptor));
    }

    /* renamed from: c */
    public static final boolean m128912c(@NotNull DeclarationDescriptor declarationDescriptor) {
        Intrinsics.checkNotNullParameter(declarationDescriptor, "<this>");
        return InlineClassesUtilsKt.m128629g(declarationDescriptor) && !m128910a((ClassDescriptor) declarationDescriptor);
    }

    /* renamed from: d */
    public static final boolean m128913d(@NotNull KotlinType kotlinType) {
        Intrinsics.checkNotNullParameter(kotlinType, "<this>");
        ClassifierDescriptor classifierDescriptorMo124677c = kotlinType.mo128792M0().mo124677c();
        return classifierDescriptorMo124677c != null && ((InlineClassesUtilsKt.m128624b(classifierDescriptorMo124677c) && m128912c(classifierDescriptorMo124677c)) || InlineClassesUtilsKt.m128631i(kotlinType));
    }

    /* renamed from: e */
    public static final boolean m128914e(KotlinType kotlinType) {
        return m128913d(kotlinType) || m128911b(kotlinType, true);
    }

    /* renamed from: f */
    public static final boolean m128915f(@NotNull CallableMemberDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        ClassConstructorDescriptor classConstructorDescriptor = descriptor instanceof ClassConstructorDescriptor ? (ClassConstructorDescriptor) descriptor : null;
        if (classConstructorDescriptor == null || DescriptorVisibilities.m124857g(classConstructorDescriptor.getVisibility())) {
            return false;
        }
        ClassDescriptor classDescriptorMo124831L = classConstructorDescriptor.mo124831L();
        Intrinsics.checkNotNullExpressionValue(classDescriptorMo124831L, "getConstructedClass(...)");
        if (InlineClassesUtilsKt.m128629g(classDescriptorMo124831L) || DescriptorUtils.m128590G(classConstructorDescriptor.mo124831L())) {
            return false;
        }
        List<ValueParameterDescriptor> listMo124814j = classConstructorDescriptor.mo124814j();
        Intrinsics.checkNotNullExpressionValue(listMo124814j, "getValueParameters(...)");
        List<ValueParameterDescriptor> list = listMo124814j;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            KotlinType type = ((ValueParameterDescriptor) it.next()).getType();
            Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
            if (m128914e(type)) {
                return true;
            }
        }
        return false;
    }
}

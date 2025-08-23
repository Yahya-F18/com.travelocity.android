package kotlin.reflect.jvm.internal.impl.resolve;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.InlineClassRepresentation;
import kotlin.reflect.jvm.internal.impl.descriptors.MultiFieldValueClassRepresentation;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyGetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueClassRepresentation;
import kotlin.reflect.jvm.internal.impl.descriptors.VariableDescriptor;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.checker.SimpleClassicTypeSystemContext;
import org.jetbrains.annotations.NotNull;

/* compiled from: inlineClassesUtils.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class InlineClassesUtilsKt {

    /* renamed from: a */
    @NotNull
    public static final FqName f163278a;

    /* renamed from: b */
    @NotNull
    public static final ClassId f163279b;

    static {
        FqName fqName = new FqName("kotlin.jvm.JvmInline");
        f163278a = fqName;
        f163279b = ClassId.f162852d.m127850c(fqName);
    }

    /* renamed from: a */
    public static final boolean m128623a(@NotNull CallableDescriptor callableDescriptor) {
        Intrinsics.checkNotNullParameter(callableDescriptor, "<this>");
        if (!(callableDescriptor instanceof PropertyGetterDescriptor)) {
            return false;
        }
        PropertyDescriptor propertyDescriptorMo124952j0 = ((PropertyGetterDescriptor) callableDescriptor).mo124952j0();
        Intrinsics.checkNotNullExpressionValue(propertyDescriptorMo124952j0, "getCorrespondingProperty(...)");
        return m128628f(propertyDescriptorMo124952j0);
    }

    /* renamed from: b */
    public static final boolean m128624b(@NotNull DeclarationDescriptor declarationDescriptor) {
        Intrinsics.checkNotNullParameter(declarationDescriptor, "<this>");
        return (declarationDescriptor instanceof ClassDescriptor) && (((ClassDescriptor) declarationDescriptor).mo124661i0() instanceof InlineClassRepresentation);
    }

    /* renamed from: c */
    public static final boolean m128625c(@NotNull KotlinType kotlinType) {
        Intrinsics.checkNotNullParameter(kotlinType, "<this>");
        ClassifierDescriptor classifierDescriptorMo124677c = kotlinType.mo128792M0().mo124677c();
        if (classifierDescriptorMo124677c != null) {
            return m128624b(classifierDescriptorMo124677c);
        }
        return false;
    }

    /* renamed from: d */
    public static final boolean m128626d(@NotNull DeclarationDescriptor declarationDescriptor) {
        Intrinsics.checkNotNullParameter(declarationDescriptor, "<this>");
        return (declarationDescriptor instanceof ClassDescriptor) && (((ClassDescriptor) declarationDescriptor).mo124661i0() instanceof MultiFieldValueClassRepresentation);
    }

    /* renamed from: e */
    public static final boolean m128627e(@NotNull VariableDescriptor variableDescriptor) {
        InlineClassRepresentation<SimpleType> inlineClassRepresentationM128887q;
        Intrinsics.checkNotNullParameter(variableDescriptor, "<this>");
        if (variableDescriptor.mo124813h0() != null) {
            return false;
        }
        DeclarationDescriptor declarationDescriptorMo124658b = variableDescriptor.mo124658b();
        Name nameM124906c = null;
        ClassDescriptor classDescriptor = declarationDescriptorMo124658b instanceof ClassDescriptor ? (ClassDescriptor) declarationDescriptorMo124658b : null;
        if (classDescriptor != null && (inlineClassRepresentationM128887q = DescriptorUtilsKt.m128887q(classDescriptor)) != null) {
            nameM124906c = inlineClassRepresentationM128887q.m124906c();
        }
        return Intrinsics.m123810e(nameM124906c, variableDescriptor.getName());
    }

    /* renamed from: f */
    public static final boolean m128628f(@NotNull VariableDescriptor variableDescriptor) {
        ValueClassRepresentation<SimpleType> valueClassRepresentationMo124661i0;
        Intrinsics.checkNotNullParameter(variableDescriptor, "<this>");
        if (variableDescriptor.mo124813h0() != null) {
            return false;
        }
        DeclarationDescriptor declarationDescriptorMo124658b = variableDescriptor.mo124658b();
        ClassDescriptor classDescriptor = declarationDescriptorMo124658b instanceof ClassDescriptor ? (ClassDescriptor) declarationDescriptorMo124658b : null;
        if (classDescriptor == null || (valueClassRepresentationMo124661i0 = classDescriptor.mo124661i0()) == null) {
            return false;
        }
        Name name = variableDescriptor.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return valueClassRepresentationMo124661i0.mo124905a(name);
    }

    /* renamed from: g */
    public static final boolean m128629g(@NotNull DeclarationDescriptor declarationDescriptor) {
        Intrinsics.checkNotNullParameter(declarationDescriptor, "<this>");
        return m128624b(declarationDescriptor) || m128626d(declarationDescriptor);
    }

    /* renamed from: h */
    public static final boolean m128630h(@NotNull KotlinType kotlinType) {
        Intrinsics.checkNotNullParameter(kotlinType, "<this>");
        ClassifierDescriptor classifierDescriptorMo124677c = kotlinType.mo128792M0().mo124677c();
        if (classifierDescriptorMo124677c != null) {
            return m128629g(classifierDescriptorMo124677c);
        }
        return false;
    }

    /* renamed from: i */
    public static final boolean m128631i(@NotNull KotlinType kotlinType) {
        Intrinsics.checkNotNullParameter(kotlinType, "<this>");
        ClassifierDescriptor classifierDescriptorMo124677c = kotlinType.mo128792M0().mo124677c();
        return (classifierDescriptorMo124677c == null || !m128626d(classifierDescriptorMo124677c) || SimpleClassicTypeSystemContext.f163898a.mo128751k0(kotlinType)) ? false : true;
    }

    /* renamed from: j */
    public static final KotlinType m128632j(@NotNull KotlinType kotlinType) {
        Intrinsics.checkNotNullParameter(kotlinType, "<this>");
        KotlinType kotlinTypeM128633k = m128633k(kotlinType);
        if (kotlinTypeM128633k != null) {
            return TypeSubstitutor.m129680f(kotlinType).m129690p(kotlinTypeM128633k, Variance.f163859h);
        }
        return null;
    }

    /* renamed from: k */
    public static final KotlinType m128633k(@NotNull KotlinType kotlinType) {
        InlineClassRepresentation<SimpleType> inlineClassRepresentationM128887q;
        Intrinsics.checkNotNullParameter(kotlinType, "<this>");
        ClassifierDescriptor classifierDescriptorMo124677c = kotlinType.mo128792M0().mo124677c();
        ClassDescriptor classDescriptor = classifierDescriptorMo124677c instanceof ClassDescriptor ? (ClassDescriptor) classifierDescriptorMo124677c : null;
        if (classDescriptor == null || (inlineClassRepresentationM128887q = DescriptorUtilsKt.m128887q(classDescriptor)) == null) {
            return null;
        }
        return (SimpleType) inlineClassRepresentationM128887q.m124907d();
    }
}

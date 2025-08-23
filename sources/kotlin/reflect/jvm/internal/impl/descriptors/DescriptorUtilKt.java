package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.InlineClassesUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import kotlin.reflect.jvm.internal.impl.util.OperatorNameConventions;
import org.jetbrains.annotations.NotNull;

/* compiled from: descriptorUtil.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class DescriptorUtilKt {
    /* renamed from: a */
    public static final ClassifierDescriptor m124847a(@NotNull DeclarationDescriptor declarationDescriptor) {
        Intrinsics.checkNotNullParameter(declarationDescriptor, "<this>");
        DeclarationDescriptor declarationDescriptorMo124658b = declarationDescriptor.mo124658b();
        if (declarationDescriptorMo124658b != null && !(declarationDescriptor instanceof PackageFragmentDescriptor)) {
            if (!m124848b(declarationDescriptorMo124658b)) {
                return m124847a(declarationDescriptorMo124658b);
            }
            if (declarationDescriptorMo124658b instanceof ClassifierDescriptor) {
                return (ClassifierDescriptor) declarationDescriptorMo124658b;
            }
        }
        return null;
    }

    /* renamed from: b */
    public static final boolean m124848b(@NotNull DeclarationDescriptor declarationDescriptor) {
        Intrinsics.checkNotNullParameter(declarationDescriptor, "<this>");
        return declarationDescriptor.mo124658b() instanceof PackageFragmentDescriptor;
    }

    /* renamed from: c */
    public static final boolean m124849c(@NotNull FunctionDescriptor functionDescriptor) {
        SimpleType simpleTypeMo124825t;
        KotlinType kotlinTypeM129925D;
        KotlinType returnType;
        Intrinsics.checkNotNullParameter(functionDescriptor, "<this>");
        DeclarationDescriptor declarationDescriptorMo124658b = functionDescriptor.mo124658b();
        ClassDescriptor classDescriptor = declarationDescriptorMo124658b instanceof ClassDescriptor ? (ClassDescriptor) declarationDescriptorMo124658b : null;
        if (classDescriptor != null) {
            ClassDescriptor classDescriptor2 = InlineClassesUtilsKt.m128629g(classDescriptor) ? classDescriptor : null;
            if (classDescriptor2 != null && (simpleTypeMo124825t = classDescriptor2.mo124825t()) != null && (kotlinTypeM129925D = TypeUtilsKt.m129925D(simpleTypeMo124825t)) != null && (returnType = functionDescriptor.getReturnType()) != null && Intrinsics.m123810e(functionDescriptor.getName(), OperatorNameConventions.f164127e) && ((TypeUtilsKt.m129946s(returnType) || TypeUtilsKt.m129947t(returnType)) && functionDescriptor.mo124814j().size() == 1)) {
                KotlinType type = functionDescriptor.mo124814j().get(0).getType();
                Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
                if (Intrinsics.m123810e(TypeUtilsKt.m129925D(type), kotlinTypeM129925D) && functionDescriptor.mo124808D0().isEmpty() && functionDescriptor.mo124813h0() == null) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: d */
    public static final ClassDescriptor m124850d(@NotNull ModuleDescriptor moduleDescriptor, @NotNull FqName fqName, @NotNull LookupLocation lookupLocation) {
        ClassifierDescriptor classifierDescriptorMo125812f;
        MemberScope memberScopeMo124821H;
        Intrinsics.checkNotNullParameter(moduleDescriptor, "<this>");
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Intrinsics.checkNotNullParameter(lookupLocation, "lookupLocation");
        if (fqName.m127855d()) {
            return null;
        }
        FqName fqNameM127856e = fqName.m127856e();
        Intrinsics.checkNotNullExpressionValue(fqNameM127856e, "parent(...)");
        MemberScope memberScopeMo124947s = moduleDescriptor.mo124914O(fqNameM127856e).mo124947s();
        Name nameM127858g = fqName.m127858g();
        Intrinsics.checkNotNullExpressionValue(nameM127858g, "shortName(...)");
        ClassifierDescriptor classifierDescriptorMo125812f2 = memberScopeMo124947s.mo125812f(nameM127858g, lookupLocation);
        ClassDescriptor classDescriptor = classifierDescriptorMo125812f2 instanceof ClassDescriptor ? (ClassDescriptor) classifierDescriptorMo125812f2 : null;
        if (classDescriptor != null) {
            return classDescriptor;
        }
        FqName fqNameM127856e2 = fqName.m127856e();
        Intrinsics.checkNotNullExpressionValue(fqNameM127856e2, "parent(...)");
        ClassDescriptor classDescriptorM124850d = m124850d(moduleDescriptor, fqNameM127856e2, lookupLocation);
        if (classDescriptorM124850d == null || (memberScopeMo124821H = classDescriptorM124850d.mo124821H()) == null) {
            classifierDescriptorMo125812f = null;
        } else {
            Name nameM127858g2 = fqName.m127858g();
            Intrinsics.checkNotNullExpressionValue(nameM127858g2, "shortName(...)");
            classifierDescriptorMo125812f = memberScopeMo124821H.mo125812f(nameM127858g2, lookupLocation);
        }
        if (classifierDescriptorMo125812f instanceof ClassDescriptor) {
            return (ClassDescriptor) classifierDescriptorMo125812f;
        }
        return null;
    }
}

package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.SpecialGenericSignatures;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaClassDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaMethodDescriptor;
import kotlin.reflect.jvm.internal.impl.load.kotlin.JvmType;
import kotlin.reflect.jvm.internal.impl.load.kotlin.MethodSignatureMappingKt;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: JavaIncompatibilityRulesOverridabilityCondition.kt */
/* loaded from: classes11.dex */
public final class JavaIncompatibilityRulesOverridabilityCondition implements ExternalOverridabilityCondition {

    /* renamed from: a */
    @NotNull
    public static final Companion f161539a = new Companion(null);

    /* compiled from: JavaIncompatibilityRulesOverridabilityCondition.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final boolean m125562a(@NotNull CallableDescriptor superDescriptor, @NotNull CallableDescriptor subDescriptor) {
            Intrinsics.checkNotNullParameter(superDescriptor, "superDescriptor");
            Intrinsics.checkNotNullParameter(subDescriptor, "subDescriptor");
            if ((subDescriptor instanceof JavaMethodDescriptor) && (superDescriptor instanceof FunctionDescriptor)) {
                JavaMethodDescriptor javaMethodDescriptor = (JavaMethodDescriptor) subDescriptor;
                javaMethodDescriptor.mo124814j().size();
                FunctionDescriptor functionDescriptor = (FunctionDescriptor) superDescriptor;
                functionDescriptor.mo124814j().size();
                List<ValueParameterDescriptor> listMo124814j = javaMethodDescriptor.mo124810a().mo124814j();
                Intrinsics.checkNotNullExpressionValue(listMo124814j, "getValueParameters(...)");
                List<ValueParameterDescriptor> listMo124814j2 = functionDescriptor.mo125214K0().mo124814j();
                Intrinsics.checkNotNullExpressionValue(listMo124814j2, "getValueParameters(...)");
                for (Pair pair : CollectionsKt.m123299B1(listMo124814j, listMo124814j2)) {
                    ValueParameterDescriptor valueParameterDescriptor = (ValueParameterDescriptor) pair.m122967a();
                    ValueParameterDescriptor valueParameterDescriptor2 = (ValueParameterDescriptor) pair.m122968b();
                    Intrinsics.m123812g(valueParameterDescriptor);
                    boolean z14 = m125564c((FunctionDescriptor) subDescriptor, valueParameterDescriptor) instanceof JvmType.Primitive;
                    Intrinsics.m123812g(valueParameterDescriptor2);
                    if (z14 != (m125564c(functionDescriptor, valueParameterDescriptor2) instanceof JvmType.Primitive)) {
                        return true;
                    }
                }
            }
            return false;
        }

        /* renamed from: b */
        public final boolean m125563b(FunctionDescriptor functionDescriptor) {
            if (functionDescriptor.mo124814j().size() != 1) {
                return false;
            }
            DeclarationDescriptor declarationDescriptorMo124658b = functionDescriptor.mo124658b();
            ClassDescriptor classDescriptor = declarationDescriptorMo124658b instanceof ClassDescriptor ? (ClassDescriptor) declarationDescriptorMo124658b : null;
            if (classDescriptor == null) {
                return false;
            }
            List<ValueParameterDescriptor> listMo124814j = functionDescriptor.mo124814j();
            Intrinsics.checkNotNullExpressionValue(listMo124814j, "getValueParameters(...)");
            ClassifierDescriptor classifierDescriptorMo124677c = ((ValueParameterDescriptor) CollectionsKt.m123324a1(listMo124814j)).getType().mo128792M0().mo124677c();
            ClassDescriptor classDescriptor2 = classifierDescriptorMo124677c instanceof ClassDescriptor ? (ClassDescriptor) classifierDescriptorMo124677c : null;
            return classDescriptor2 != null && KotlinBuiltIns.m124539r0(classDescriptor) && Intrinsics.m123810e(DescriptorUtilsKt.m128885o(classDescriptor), DescriptorUtilsKt.m128885o(classDescriptor2));
        }

        /* renamed from: c */
        public final JvmType m125564c(FunctionDescriptor functionDescriptor, ValueParameterDescriptor valueParameterDescriptor) {
            if (MethodSignatureMappingKt.m126420e(functionDescriptor) || m125563b(functionDescriptor)) {
                KotlinType type = valueParameterDescriptor.getType();
                Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
                return MethodSignatureMappingKt.m126422g(TypeUtilsKt.m129923B(type));
            }
            KotlinType type2 = valueParameterDescriptor.getType();
            Intrinsics.checkNotNullExpressionValue(type2, "getType(...)");
            return MethodSignatureMappingKt.m126422g(type2);
        }

        private Companion() {
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition
    @NotNull
    /* renamed from: a */
    public ExternalOverridabilityCondition.Contract mo125536a() {
        return ExternalOverridabilityCondition.Contract.CONFLICTS_ONLY;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition
    @NotNull
    /* renamed from: b */
    public ExternalOverridabilityCondition.Result mo125537b(@NotNull CallableDescriptor superDescriptor, @NotNull CallableDescriptor subDescriptor, ClassDescriptor classDescriptor) {
        Intrinsics.checkNotNullParameter(superDescriptor, "superDescriptor");
        Intrinsics.checkNotNullParameter(subDescriptor, "subDescriptor");
        return m125561c(superDescriptor, subDescriptor, classDescriptor) ? ExternalOverridabilityCondition.Result.INCOMPATIBLE : f161539a.m125562a(superDescriptor, subDescriptor) ? ExternalOverridabilityCondition.Result.INCOMPATIBLE : ExternalOverridabilityCondition.Result.UNKNOWN;
    }

    /* renamed from: c */
    public final boolean m125561c(CallableDescriptor callableDescriptor, CallableDescriptor callableDescriptor2, ClassDescriptor classDescriptor) {
        if ((callableDescriptor instanceof CallableMemberDescriptor) && (callableDescriptor2 instanceof FunctionDescriptor) && !KotlinBuiltIns.m124528g0(callableDescriptor2)) {
            BuiltinMethodsWithSpecialGenericSignature builtinMethodsWithSpecialGenericSignature = BuiltinMethodsWithSpecialGenericSignature.f161510o;
            FunctionDescriptor functionDescriptor = (FunctionDescriptor) callableDescriptor2;
            Name name = functionDescriptor.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            if (!builtinMethodsWithSpecialGenericSignature.m125514n(name)) {
                SpecialGenericSignatures.Companion companion = SpecialGenericSignatures.f161631a;
                Name name2 = functionDescriptor.getName();
                Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                if (!companion.m125661k(name2)) {
                    return false;
                }
            }
            CallableMemberDescriptor callableMemberDescriptorM125638j = SpecialBuiltinMembers.m125638j((CallableMemberDescriptor) callableDescriptor);
            boolean z14 = callableDescriptor instanceof FunctionDescriptor;
            FunctionDescriptor functionDescriptor2 = z14 ? (FunctionDescriptor) callableDescriptor : null;
            if (!(functionDescriptor2 != null && functionDescriptor.mo124882G0() == functionDescriptor2.mo124882G0()) && (callableMemberDescriptorM125638j == null || !functionDescriptor.mo124882G0())) {
                return true;
            }
            if ((classDescriptor instanceof JavaClassDescriptor) && functionDescriptor.mo124881A0() == null && callableMemberDescriptorM125638j != null && !SpecialBuiltinMembers.m125640l(classDescriptor, callableMemberDescriptorM125638j)) {
                if ((callableMemberDescriptorM125638j instanceof FunctionDescriptor) && z14 && BuiltinMethodsWithSpecialGenericSignature.m125509l((FunctionDescriptor) callableMemberDescriptorM125638j) != null) {
                    String strM126418c = MethodSignatureMappingKt.m126418c(functionDescriptor, false, false, 2, null);
                    FunctionDescriptor functionDescriptorMo125214K0 = ((FunctionDescriptor) callableDescriptor).mo125214K0();
                    Intrinsics.checkNotNullExpressionValue(functionDescriptorMo125214K0, "getOriginal(...)");
                    if (Intrinsics.m123810e(strM126418c, MethodSignatureMappingKt.m126418c(functionDescriptorMo125214K0, false, false, 2, null))) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }
}

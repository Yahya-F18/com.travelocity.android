package kotlin.reflect.jvm.internal.impl.load.kotlin;

import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JavaToKotlinClassMap;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.BuiltinMethodsWithSpecialGenericSignature;
import kotlin.reflect.jvm.internal.impl.load.java.SpecialBuiltinMembers;
import kotlin.reflect.jvm.internal.impl.load.kotlin.JvmType;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmClassName;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import org.jetbrains.annotations.NotNull;

/* compiled from: methodSignatureMapping.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class MethodSignatureMappingKt {
    /* renamed from: a */
    public static final void m126416a(StringBuilder sb4, KotlinType kotlinType) {
        sb4.append(m126422g(kotlinType));
    }

    @NotNull
    /* renamed from: b */
    public static final String m126417b(@NotNull FunctionDescriptor functionDescriptor, boolean z14, boolean z15) {
        String strM127888b;
        Intrinsics.checkNotNullParameter(functionDescriptor, "<this>");
        StringBuilder sb4 = new StringBuilder();
        if (z15) {
            if (functionDescriptor instanceof ConstructorDescriptor) {
                strM127888b = "<init>";
            } else {
                strM127888b = functionDescriptor.getName().m127888b();
                Intrinsics.checkNotNullExpressionValue(strM127888b, "asString(...)");
            }
            sb4.append(strM127888b);
        }
        sb4.append("(");
        ReceiverParameterDescriptor receiverParameterDescriptorMo124813h0 = functionDescriptor.mo124813h0();
        if (receiverParameterDescriptorMo124813h0 != null) {
            KotlinType type = receiverParameterDescriptorMo124813h0.getType();
            Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
            m126416a(sb4, type);
        }
        Iterator<ValueParameterDescriptor> it = functionDescriptor.mo124814j().iterator();
        while (it.hasNext()) {
            KotlinType type2 = it.next().getType();
            Intrinsics.checkNotNullExpressionValue(type2, "getType(...)");
            m126416a(sb4, type2);
        }
        sb4.append(")");
        if (z14) {
            if (DescriptorBasedTypeSignatureMappingKt.m126332c(functionDescriptor)) {
                sb4.append("V");
            } else {
                KotlinType returnType = functionDescriptor.getReturnType();
                Intrinsics.m123812g(returnType);
                m126416a(sb4, returnType);
            }
        }
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* renamed from: c */
    public static /* synthetic */ String m126418c(FunctionDescriptor functionDescriptor, boolean z14, boolean z15, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = true;
        }
        if ((i14 & 2) != 0) {
            z15 = true;
        }
        return m126417b(functionDescriptor, z14, z15);
    }

    /* renamed from: d */
    public static final String m126419d(@NotNull CallableDescriptor callableDescriptor) {
        Intrinsics.checkNotNullParameter(callableDescriptor, "<this>");
        SignatureBuildingComponents signatureBuildingComponents = SignatureBuildingComponents.f162030a;
        if (DescriptorUtils.m128588E(callableDescriptor)) {
            return null;
        }
        DeclarationDescriptor declarationDescriptorMo124658b = callableDescriptor.mo124658b();
        ClassDescriptor classDescriptor = declarationDescriptorMo124658b instanceof ClassDescriptor ? (ClassDescriptor) declarationDescriptorMo124658b : null;
        if (classDescriptor == null || classDescriptor.getName().m127891p()) {
            return null;
        }
        CallableDescriptor callableDescriptorMo124810a = callableDescriptor.mo124810a();
        SimpleFunctionDescriptor simpleFunctionDescriptor = callableDescriptorMo124810a instanceof SimpleFunctionDescriptor ? (SimpleFunctionDescriptor) callableDescriptorMo124810a : null;
        if (simpleFunctionDescriptor == null) {
            return null;
        }
        return MethodSignatureBuildingUtilsKt.m126415a(signatureBuildingComponents, classDescriptor, m126418c(simpleFunctionDescriptor, false, false, 3, null));
    }

    /* renamed from: e */
    public static final boolean m126420e(@NotNull CallableDescriptor f14) {
        FunctionDescriptor functionDescriptorM125509l;
        Intrinsics.checkNotNullParameter(f14, "f");
        if (!(f14 instanceof FunctionDescriptor)) {
            return false;
        }
        FunctionDescriptor functionDescriptor = (FunctionDescriptor) f14;
        if (Intrinsics.m123810e(functionDescriptor.getName().m127888b(), "remove") && functionDescriptor.mo124814j().size() == 1 && !SpecialBuiltinMembers.m125642n((CallableMemberDescriptor) f14)) {
            List<ValueParameterDescriptor> listMo124814j = functionDescriptor.mo124810a().mo124814j();
            Intrinsics.checkNotNullExpressionValue(listMo124814j, "getValueParameters(...)");
            KotlinType type = ((ValueParameterDescriptor) CollectionsKt.m123324a1(listMo124814j)).getType();
            Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
            JvmType jvmTypeM126422g = m126422g(type);
            JvmType.Primitive primitive = jvmTypeM126422g instanceof JvmType.Primitive ? (JvmType.Primitive) jvmTypeM126422g : null;
            if ((primitive != null ? primitive.m126390i() : null) != JvmPrimitiveType.INT || (functionDescriptorM125509l = BuiltinMethodsWithSpecialGenericSignature.m125509l(functionDescriptor)) == null) {
                return false;
            }
            List<ValueParameterDescriptor> listMo124814j2 = functionDescriptorM125509l.mo124810a().mo124814j();
            Intrinsics.checkNotNullExpressionValue(listMo124814j2, "getValueParameters(...)");
            KotlinType type2 = ((ValueParameterDescriptor) CollectionsKt.m123324a1(listMo124814j2)).getType();
            Intrinsics.checkNotNullExpressionValue(type2, "getType(...)");
            JvmType jvmTypeM126422g2 = m126422g(type2);
            DeclarationDescriptor declarationDescriptorMo124658b = functionDescriptorM125509l.mo124658b();
            Intrinsics.checkNotNullExpressionValue(declarationDescriptorMo124658b, "getContainingDeclaration(...)");
            if (Intrinsics.m123810e(DescriptorUtilsKt.m128886p(declarationDescriptorMo124658b), StandardNames.FqNames.f160787f0.m127861j()) && (jvmTypeM126422g2 instanceof JvmType.Object) && Intrinsics.m123810e(((JvmType.Object) jvmTypeM126422g2).m126389i(), "java/lang/Object")) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    /* renamed from: f */
    public static final String m126421f(@NotNull ClassDescriptor classDescriptor) {
        Intrinsics.checkNotNullParameter(classDescriptor, "<this>");
        JavaToKotlinClassMap javaToKotlinClassMap = JavaToKotlinClassMap.f160894a;
        FqNameUnsafe fqNameUnsafeM127861j = DescriptorUtilsKt.m128885o(classDescriptor).m127861j();
        Intrinsics.checkNotNullExpressionValue(fqNameUnsafeM127861j, "toUnsafe(...)");
        ClassId classIdM124718n = javaToKotlinClassMap.m124718n(fqNameUnsafeM127861j);
        if (classIdM124718n == null) {
            return DescriptorBasedTypeSignatureMappingKt.m126331b(classDescriptor, null, 2, null);
        }
        String strM128922h = JvmClassName.m128922h(classIdM124718n);
        Intrinsics.checkNotNullExpressionValue(strM128922h, "internalNameByClassId(...)");
        return strM128922h;
    }

    @NotNull
    /* renamed from: g */
    public static final JvmType m126422g(@NotNull KotlinType kotlinType) {
        Intrinsics.checkNotNullParameter(kotlinType, "<this>");
        return (JvmType) DescriptorBasedTypeSignatureMappingKt.m126334e(kotlinType, JvmTypeFactoryImpl.f162017a, TypeMappingMode.f162036o, TypeMappingConfigurationImpl.f162031a, null, null, 32, null);
    }
}

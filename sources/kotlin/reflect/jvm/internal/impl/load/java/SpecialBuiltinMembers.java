package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyAccessorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaClassDescriptor;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.checker.TypeCheckingProcedure;
import org.jetbrains.annotations.NotNull;
import wu3.C80958i;
import wu3.C80959j;
import wu3.C80960k;

/* compiled from: specialBuiltinMembers.kt */
@JvmName
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class SpecialBuiltinMembers {
    /* renamed from: d */
    public static final boolean m125632d(@NotNull CallableMemberDescriptor callableMemberDescriptor) {
        Intrinsics.checkNotNullParameter(callableMemberDescriptor, "<this>");
        return m125635g(callableMemberDescriptor) != null;
    }

    /* renamed from: e */
    public static final String m125633e(@NotNull CallableMemberDescriptor callableMemberDescriptor) {
        CallableMemberDescriptor callableMemberDescriptorM128893w;
        Name nameM125504j;
        Intrinsics.checkNotNullParameter(callableMemberDescriptor, "callableMemberDescriptor");
        CallableMemberDescriptor callableMemberDescriptorM125634f = m125634f(callableMemberDescriptor);
        if (callableMemberDescriptorM125634f != null && (callableMemberDescriptorM128893w = DescriptorUtilsKt.m128893w(callableMemberDescriptorM125634f)) != null) {
            if (callableMemberDescriptorM128893w instanceof PropertyDescriptor) {
                return ClassicBuiltinSpecialProperties.f161517a.m125525b(callableMemberDescriptorM128893w);
            }
            if ((callableMemberDescriptorM128893w instanceof SimpleFunctionDescriptor) && (nameM125504j = BuiltinMethodsWithDifferentJvmName.f161509o.m125504j((SimpleFunctionDescriptor) callableMemberDescriptorM128893w)) != null) {
                return nameM125504j.m127888b();
            }
        }
        return null;
    }

    /* renamed from: f */
    public static final CallableMemberDescriptor m125634f(CallableMemberDescriptor callableMemberDescriptor) {
        if (KotlinBuiltIns.m124528g0(callableMemberDescriptor)) {
            return m125635g(callableMemberDescriptor);
        }
        return null;
    }

    /* renamed from: g */
    public static final <T extends CallableMemberDescriptor> T m125635g(@NotNull T t14) {
        Intrinsics.checkNotNullParameter(t14, "<this>");
        if (!SpecialGenericSignatures.f161631a.m125657g().contains(t14.getName()) && !BuiltinSpecialProperties.f161511a.m125518d().contains(DescriptorUtilsKt.m128893w(t14).getName())) {
            return null;
        }
        if ((t14 instanceof PropertyDescriptor) || (t14 instanceof PropertyAccessorDescriptor)) {
            return (T) DescriptorUtilsKt.m128879i(t14, false, C80958i.f334419d, 1, null);
        }
        if (t14 instanceof SimpleFunctionDescriptor) {
            return (T) DescriptorUtilsKt.m128879i(t14, false, C80959j.f334420d, 1, null);
        }
        return null;
    }

    /* renamed from: h */
    public static final boolean m125636h(CallableMemberDescriptor it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return ClassicBuiltinSpecialProperties.f161517a.m125526d(DescriptorUtilsKt.m128893w(it));
    }

    /* renamed from: i */
    public static final boolean m125637i(CallableMemberDescriptor it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return BuiltinMethodsWithDifferentJvmName.f161509o.m125505k((SimpleFunctionDescriptor) it);
    }

    /* renamed from: j */
    public static final <T extends CallableMemberDescriptor> T m125638j(@NotNull T t14) {
        Intrinsics.checkNotNullParameter(t14, "<this>");
        T t15 = (T) m125635g(t14);
        if (t15 != null) {
            return t15;
        }
        BuiltinMethodsWithSpecialGenericSignature builtinMethodsWithSpecialGenericSignature = BuiltinMethodsWithSpecialGenericSignature.f161510o;
        Name name = t14.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        if (builtinMethodsWithSpecialGenericSignature.m125514n(name)) {
            return (T) DescriptorUtilsKt.m128879i(t14, false, C80960k.f334421d, 1, null);
        }
        return null;
    }

    /* renamed from: k */
    public static final boolean m125639k(CallableMemberDescriptor it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return KotlinBuiltIns.m124528g0(it) && BuiltinMethodsWithSpecialGenericSignature.m125511o(it) != null;
    }

    /* renamed from: l */
    public static final boolean m125640l(@NotNull ClassDescriptor classDescriptor, @NotNull CallableDescriptor specialCallableDescriptor) {
        Intrinsics.checkNotNullParameter(classDescriptor, "<this>");
        Intrinsics.checkNotNullParameter(specialCallableDescriptor, "specialCallableDescriptor");
        DeclarationDescriptor declarationDescriptorMo124658b = specialCallableDescriptor.mo124658b();
        Intrinsics.m123813h(declarationDescriptorMo124658b, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        SimpleType simpleTypeMo124825t = ((ClassDescriptor) declarationDescriptorMo124658b).mo124825t();
        Intrinsics.checkNotNullExpressionValue(simpleTypeMo124825t, "getDefaultType(...)");
        for (ClassDescriptor classDescriptorM128615s = DescriptorUtils.m128615s(classDescriptor); classDescriptorM128615s != null; classDescriptorM128615s = DescriptorUtils.m128615s(classDescriptorM128615s)) {
            if (!(classDescriptorM128615s instanceof JavaClassDescriptor) && TypeCheckingProcedure.m129855b(classDescriptorM128615s.mo124825t(), simpleTypeMo124825t) != null) {
                return !KotlinBuiltIns.m124528g0(classDescriptorM128615s);
            }
        }
        return false;
    }

    /* renamed from: m */
    public static final boolean m125641m(@NotNull CallableMemberDescriptor callableMemberDescriptor) {
        Intrinsics.checkNotNullParameter(callableMemberDescriptor, "<this>");
        return DescriptorUtilsKt.m128893w(callableMemberDescriptor).mo124658b() instanceof JavaClassDescriptor;
    }

    /* renamed from: n */
    public static final boolean m125642n(@NotNull CallableMemberDescriptor callableMemberDescriptor) {
        Intrinsics.checkNotNullParameter(callableMemberDescriptor, "<this>");
        return m125641m(callableMemberDescriptor) || KotlinBuiltIns.m124528g0(callableMemberDescriptor);
    }
}

package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.SpecialGenericSignatures;
import kotlin.reflect.jvm.internal.impl.load.kotlin.MethodSignatureMappingKt;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import org.jetbrains.annotations.NotNull;
import wu3.C80952c;
import wu3.C80953d;

/* compiled from: specialBuiltinMembers.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class BuiltinMethodsWithSpecialGenericSignature extends SpecialGenericSignatures {

    /* renamed from: o */
    @NotNull
    public static final BuiltinMethodsWithSpecialGenericSignature f161510o = new BuiltinMethodsWithSpecialGenericSignature();

    private BuiltinMethodsWithSpecialGenericSignature() {
    }

    @JvmStatic
    /* renamed from: l */
    public static final FunctionDescriptor m125509l(@NotNull FunctionDescriptor functionDescriptor) {
        Intrinsics.checkNotNullParameter(functionDescriptor, "functionDescriptor");
        BuiltinMethodsWithSpecialGenericSignature builtinMethodsWithSpecialGenericSignature = f161510o;
        Name name = functionDescriptor.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        if (builtinMethodsWithSpecialGenericSignature.m125514n(name)) {
            return (FunctionDescriptor) DescriptorUtilsKt.m128879i(functionDescriptor, false, C80952c.f334413d, 1, null);
        }
        return null;
    }

    /* renamed from: m */
    public static final boolean m125510m(CallableMemberDescriptor it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return f161510o.m125513k(it);
    }

    @JvmStatic
    /* renamed from: o */
    public static final SpecialGenericSignatures.SpecialSignatureInfo m125511o(@NotNull CallableMemberDescriptor callableMemberDescriptor) {
        CallableMemberDescriptor callableMemberDescriptorM128879i;
        String strM126419d;
        Intrinsics.checkNotNullParameter(callableMemberDescriptor, "<this>");
        SpecialGenericSignatures.Companion companion = SpecialGenericSignatures.f161631a;
        if (!companion.m125654d().contains(callableMemberDescriptor.getName()) || (callableMemberDescriptorM128879i = DescriptorUtilsKt.m128879i(callableMemberDescriptor, false, C80953d.f334414d, 1, null)) == null || (strM126419d = MethodSignatureMappingKt.m126419d(callableMemberDescriptorM128879i)) == null) {
            return null;
        }
        return companion.m125662l(strM126419d);
    }

    /* renamed from: p */
    public static final boolean m125512p(CallableMemberDescriptor it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return (it instanceof FunctionDescriptor) && f161510o.m125513k(it);
    }

    /* renamed from: k */
    public final boolean m125513k(CallableMemberDescriptor callableMemberDescriptor) {
        return CollectionsKt.m123339k0(SpecialGenericSignatures.f161631a.m125655e(), MethodSignatureMappingKt.m126419d(callableMemberDescriptor));
    }

    /* renamed from: n */
    public final boolean m125514n(@NotNull Name name) {
        Intrinsics.checkNotNullParameter(name, "<this>");
        return SpecialGenericSignatures.f161631a.m125654d().contains(name);
    }
}

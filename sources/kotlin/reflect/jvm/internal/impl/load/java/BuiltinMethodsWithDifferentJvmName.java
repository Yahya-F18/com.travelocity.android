package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.load.kotlin.MethodSignatureMappingKt;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import org.jetbrains.annotations.NotNull;
import wu3.C80951b;

/* compiled from: specialBuiltinMembers.kt */
/* loaded from: classes11.dex */
public final class BuiltinMethodsWithDifferentJvmName extends SpecialGenericSignatures {

    /* renamed from: o */
    @NotNull
    public static final BuiltinMethodsWithDifferentJvmName f161509o = new BuiltinMethodsWithDifferentJvmName();

    private BuiltinMethodsWithDifferentJvmName() {
    }

    /* renamed from: l */
    public static final boolean m125503l(SimpleFunctionDescriptor simpleFunctionDescriptor, CallableMemberDescriptor it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return SpecialGenericSignatures.f161631a.m125660j().containsKey(MethodSignatureMappingKt.m126419d(simpleFunctionDescriptor));
    }

    /* renamed from: j */
    public final Name m125504j(@NotNull SimpleFunctionDescriptor functionDescriptor) {
        Intrinsics.checkNotNullParameter(functionDescriptor, "functionDescriptor");
        Map<String, Name> mapM125660j = SpecialGenericSignatures.f161631a.m125660j();
        String strM126419d = MethodSignatureMappingKt.m126419d(functionDescriptor);
        if (strM126419d == null) {
            return null;
        }
        return mapM125660j.get(strM126419d);
    }

    /* renamed from: k */
    public final boolean m125505k(@NotNull SimpleFunctionDescriptor functionDescriptor) {
        Intrinsics.checkNotNullParameter(functionDescriptor, "functionDescriptor");
        return KotlinBuiltIns.m124528g0(functionDescriptor) && DescriptorUtilsKt.m128879i(functionDescriptor, false, new C80951b(functionDescriptor), 1, null) != null;
    }

    /* renamed from: m */
    public final boolean m125506m(@NotNull SimpleFunctionDescriptor simpleFunctionDescriptor) {
        Intrinsics.checkNotNullParameter(simpleFunctionDescriptor, "<this>");
        return Intrinsics.m123810e(simpleFunctionDescriptor.getName().m127888b(), "removeAt") && Intrinsics.m123810e(MethodSignatureMappingKt.m126419d(simpleFunctionDescriptor), SpecialGenericSignatures.f161631a.m125658h().m125667d());
    }
}

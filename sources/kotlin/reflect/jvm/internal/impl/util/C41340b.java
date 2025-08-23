package kotlin.reflect.jvm.internal.impl.util;

import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.util.Check;
import org.jetbrains.annotations.NotNull;

/* compiled from: modifierChecks.kt */
@SourceDebugExtension
/* renamed from: kotlin.reflect.jvm.internal.impl.util.b */
/* loaded from: classes11.dex */
public final class C41340b implements Check {

    /* renamed from: a */
    @NotNull
    public static final C41340b f164170a = new C41340b();

    /* renamed from: b */
    @NotNull
    public static final String f164171b = "should not have varargs or parameters with default values";

    @Override // kotlin.reflect.jvm.internal.impl.util.Check
    /* renamed from: a */
    public String mo129979a(@NotNull FunctionDescriptor functionDescriptor) {
        return Check.DefaultImpls.m129981a(this, functionDescriptor);
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.Check
    /* renamed from: b */
    public boolean mo129980b(@NotNull FunctionDescriptor functionDescriptor) {
        Intrinsics.checkNotNullParameter(functionDescriptor, "functionDescriptor");
        List<ValueParameterDescriptor> listMo124814j = functionDescriptor.mo124814j();
        Intrinsics.checkNotNullExpressionValue(listMo124814j, "getValueParameters(...)");
        List<ValueParameterDescriptor> list = listMo124814j;
        if ((list instanceof Collection) && list.isEmpty()) {
            return true;
        }
        for (ValueParameterDescriptor valueParameterDescriptor : list) {
            Intrinsics.m123812g(valueParameterDescriptor);
            if (DescriptorUtilsKt.m128876f(valueParameterDescriptor) || valueParameterDescriptor.mo124986C0() != null) {
                return false;
            }
        }
        return true;
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.Check
    @NotNull
    public String getDescription() {
        return f164171b;
    }
}

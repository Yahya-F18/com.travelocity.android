package kotlin.reflect.jvm.internal.impl.util;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.util.CheckResult;
import org.jetbrains.annotations.NotNull;

/* compiled from: modifierChecks.kt */
/* loaded from: classes11.dex */
public abstract class AbstractModifierChecks {
    @NotNull
    /* renamed from: a */
    public final CheckResult m129973a(@NotNull FunctionDescriptor functionDescriptor) {
        Intrinsics.checkNotNullParameter(functionDescriptor, "functionDescriptor");
        for (Checks checks : mo129974b()) {
            if (checks.m129984b(functionDescriptor)) {
                return checks.m129983a(functionDescriptor);
            }
        }
        return CheckResult.IllegalFunctionName.f164071b;
    }

    @NotNull
    /* renamed from: b */
    public abstract List<Checks> mo129974b();
}

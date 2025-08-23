package kotlin.reflect.jvm.internal.impl.util;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import org.jetbrains.annotations.NotNull;

/* compiled from: modifierChecks.kt */
/* loaded from: classes11.dex */
public interface Check {

    /* compiled from: modifierChecks.kt */
    public static final class DefaultImpls {
        /* renamed from: a */
        public static String m129981a(@NotNull Check check, @NotNull FunctionDescriptor functionDescriptor) {
            Intrinsics.checkNotNullParameter(functionDescriptor, "functionDescriptor");
            if (check.mo129980b(functionDescriptor)) {
                return null;
            }
            return check.getDescription();
        }
    }

    /* renamed from: a */
    String mo129979a(@NotNull FunctionDescriptor functionDescriptor);

    /* renamed from: b */
    boolean mo129980b(@NotNull FunctionDescriptor functionDescriptor);

    @NotNull
    String getDescription();
}

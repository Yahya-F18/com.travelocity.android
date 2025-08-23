package kotlin.reflect.jvm.internal.impl.resolve;

import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import org.jetbrains.annotations.NotNull;

/* compiled from: VisibilityUtil.kt */
/* loaded from: classes11.dex */
public final class VisibilityUtilKt {
    @NotNull
    /* renamed from: a */
    public static final CallableMemberDescriptor m128789a(@NotNull Collection<? extends CallableMemberDescriptor> descriptors) {
        Integer numM124854d;
        Intrinsics.checkNotNullParameter(descriptors, "descriptors");
        descriptors.isEmpty();
        CallableMemberDescriptor callableMemberDescriptor = null;
        for (CallableMemberDescriptor callableMemberDescriptor2 : descriptors) {
            if (callableMemberDescriptor == null || ((numM124854d = DescriptorVisibilities.m124854d(callableMemberDescriptor.getVisibility(), callableMemberDescriptor2.getVisibility())) != null && numM124854d.intValue() < 0)) {
                callableMemberDescriptor = callableMemberDescriptor2;
            }
        }
        Intrinsics.m123812g(callableMemberDescriptor);
        return callableMemberDescriptor;
    }
}

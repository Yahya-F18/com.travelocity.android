package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ModalityUtils.kt */
/* loaded from: classes11.dex */
public final class ModalityUtilsKt {
    /* renamed from: a */
    public static final boolean m124912a(@NotNull ClassDescriptor classDescriptor) {
        Intrinsics.checkNotNullParameter(classDescriptor, "<this>");
        return classDescriptor.mo124663l() == Modality.f161004e && classDescriptor.mo124659h() != ClassKind.f160972g;
    }
}

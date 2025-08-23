package cw3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import xv3.AbstractC84087k0;

/* compiled from: LimitedDispatcher.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001d\u0010\u0007\u001a\u00020\u0004*\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0000¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)V", "Lxv3/k0;", "", "name", "b", "(Lxv3/k0;Ljava/lang/String;)Lxv3/k0;", "kotlinx-coroutines-core"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: cw3.k */
/* loaded from: classes11.dex */
public final class C20890k {
    /* renamed from: a */
    public static final void m61100a(int i14) {
        if (i14 >= 1) {
            return;
        }
        throw new IllegalArgumentException(("Expected positive parallelism level, but got " + i14).toString());
    }

    @NotNull
    /* renamed from: b */
    public static final AbstractC84087k0 m61101b(@NotNull AbstractC84087k0 abstractC84087k0, String str) {
        return str != null ? new C20904u(abstractC84087k0, str) : abstractC84087k0;
    }
}

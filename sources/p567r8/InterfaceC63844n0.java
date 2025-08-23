package p567r8;

import androidx.work.WorkerParameters;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: WorkLauncher.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0007H&¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\u0006J\u001f\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0010\u0010\u000fø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0011À\u0006\u0001"}, m122960d2 = {"Lr8/n0;", "", "Lr8/a0;", "workSpecId", "", "e", "(Lr8/a0;)V", "Landroidx/work/WorkerParameters$a;", "runtimeExtras", "d", "(Lr8/a0;Landroidx/work/WorkerParameters$a;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "", "reason", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lr8/a0;I)V", "b", "work-runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: r8.n0 */
/* loaded from: classes12.dex */
public interface InterfaceC63844n0 {
    /* renamed from: a */
    void mo198593a(@NotNull C63818a0 workSpecId, int reason);

    /* renamed from: b */
    default void m198594b(@NotNull C63818a0 workSpecId, int reason) {
        Intrinsics.checkNotNullParameter(workSpecId, "workSpecId");
        mo198593a(workSpecId, reason);
    }

    /* renamed from: c */
    default void m198595c(@NotNull C63818a0 workSpecId) {
        Intrinsics.checkNotNullParameter(workSpecId, "workSpecId");
        mo198593a(workSpecId, -512);
    }

    /* renamed from: d */
    void mo198596d(@NotNull C63818a0 workSpecId, WorkerParameters.C4889a runtimeExtras);

    /* renamed from: e */
    default void m198597e(@NotNull C63818a0 workSpecId) {
        Intrinsics.checkNotNullParameter(workSpecId, "workSpecId");
        mo198596d(workSpecId, null);
    }
}

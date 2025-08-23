package gb2;

import androidx.view.AbstractC4086d1;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import kb2.AbstractC39090m;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsBottomSheetViewModel.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lgb2/s0;", "Landroidx/lifecycle/d1;", "<init>", "()V", "Lkb2/m;", "p3", "()Lkb2/m;", "newStatus", "", "o3", "(Lkb2/m;)V", "Law3/e0;", "d", "Law3/e0;", "_drawerStatus", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gb2.s0 */
/* loaded from: classes19.dex */
public final class C29264s0 extends AbstractC4086d1 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<AbstractC39090m> _drawerStatus = C5629u0.m25784a(AbstractC39090m.b.f151575a);

    /* renamed from: o3 */
    public final void m87084o3(@NotNull AbstractC39090m newStatus) {
        Intrinsics.checkNotNullParameter(newStatus, "newStatus");
        this._drawerStatus.mo25601h(newStatus);
    }

    @NotNull
    /* renamed from: p3 */
    public final AbstractC39090m m87085p3() {
        return this._drawerStatus.getValue();
    }
}

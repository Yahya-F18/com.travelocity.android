package yn2;

import androidx.view.AbstractC4086d1;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ShoppingProductContentSectionGroupViewModel.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR&\u0010\u000f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\f0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR#\u0010\u0013\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\f0\u00108F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, m122960d2 = {"Lyn2/j;", "Landroidx/lifecycle/d1;", "<init>", "()V", "", "shouldShow", "", "ugcId", "", "p3", "(ZLjava/lang/String;)V", "Law3/e0;", "Lkotlin/Pair;", "d", "Law3/e0;", "_ugcState", "Law3/s0;", "o3", "()Law3/s0;", "ugcState", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: yn2.j */
/* loaded from: classes2.dex */
public final class C85786j extends AbstractC4086d1 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<Pair<Boolean, String>> _ugcState = C5629u0.m25784a(TuplesKt.m122991a(Boolean.FALSE, ""));

    @NotNull
    /* renamed from: o3 */
    public final InterfaceC5625s0<Pair<Boolean, String>> m269366o3() {
        return this._ugcState;
    }

    /* renamed from: p3 */
    public final void m269367p3(boolean shouldShow, @NotNull String ugcId) {
        Intrinsics.checkNotNullParameter(ugcId, "ugcId");
        this._ugcState.setValue(TuplesKt.m122991a(Boolean.valueOf(shouldShow), ugcId));
    }
}

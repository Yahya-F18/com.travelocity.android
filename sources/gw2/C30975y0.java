package gw2;

import androidx.view.AbstractC4086d1;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LearnMoreSheetViewModel.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\f\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\t¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lgw2/y0;", "Landroidx/lifecycle/d1;", "<init>", "()V", "", "isLearnMorePage", "", "q3", "(Z)V", "Lkotlin/Function0;", "onDismissMainPage", "onDismissLearnMore", "o3", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "Law3/e0;", "d", "Law3/e0;", "_isLearnMorePage", "Law3/s0;", "e", "Law3/s0;", "p3", "()Law3/s0;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gw2.y0 */
/* loaded from: classes2.dex */
public final class C30975y0 extends AbstractC4086d1 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<Boolean> _isLearnMorePage;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<Boolean> isLearnMorePage;

    public C30975y0() {
        InterfaceC5597e0<Boolean> interfaceC5597e0M25784a = C5629u0.m25784a(Boolean.FALSE);
        this._isLearnMorePage = interfaceC5597e0M25784a;
        this.isLearnMorePage = C5608k.m25678b(interfaceC5597e0M25784a);
    }

    /* renamed from: o3 */
    public final void m92331o3(@NotNull Function0<Unit> onDismissMainPage, @NotNull Function0<Unit> onDismissLearnMore) {
        Intrinsics.checkNotNullParameter(onDismissMainPage, "onDismissMainPage");
        Intrinsics.checkNotNullParameter(onDismissLearnMore, "onDismissLearnMore");
        if (this._isLearnMorePage.getValue().booleanValue()) {
            onDismissLearnMore.invoke();
        } else {
            onDismissMainPage.invoke();
        }
    }

    @NotNull
    /* renamed from: p3 */
    public final InterfaceC5625s0<Boolean> m92332p3() {
        return this.isLearnMorePage;
    }

    /* renamed from: q3 */
    public final void m92333q3(boolean isLearnMorePage) {
        this._isLearnMorePage.setValue(Boolean.valueOf(isLearnMorePage));
    }
}

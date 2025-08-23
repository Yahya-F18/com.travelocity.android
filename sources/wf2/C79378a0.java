package wf2;

import androidx.view.AbstractC4086d1;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.p063eg.shareduicomponents.pricesummary.PriceSummaryActionPatternObject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sy.RatePlan;

/* compiled from: EtpViewModel.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0005¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R)\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R$\u0010\u001c\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, m122960d2 = {"Lwf2/a0;", "Landroidx/lifecycle/d1;", "Lsy/qt;", "ratePlan", "Lkotlin/Function2;", "", "", "callback", "<init>", "(Lsy/qt;Lkotlin/jvm/functions/Function2;)V", "etpSelected", "q3", "(Z)V", "d", "Lsy/qt;", "p3", "()Lsy/qt;", "e", "Lkotlin/jvm/functions/Function2;", "getCallback", "()Lkotlin/jvm/functions/Function2;", "Lcom/eg/shareduicomponents/pricesummary/b;", PhoneLaunchActivity.TAG, "Lcom/eg/shareduicomponents/pricesummary/b;", "o3", "()Lcom/eg/shareduicomponents/pricesummary/b;", "r3", "(Lcom/eg/shareduicomponents/pricesummary/b;)V", "priceSummaryActionPattern", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wf2.a0 */
/* loaded from: classes19.dex */
public final class C79378a0 extends AbstractC4086d1 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final RatePlan ratePlan;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Function2<Boolean, RatePlan, Unit> callback;

    /* renamed from: f, reason: from kotlin metadata */
    public PriceSummaryActionPatternObject priceSummaryActionPattern;

    /* JADX WARN: Multi-variable type inference failed */
    public C79378a0(@NotNull RatePlan ratePlan, @NotNull Function2<? super Boolean, ? super RatePlan, Unit> callback) {
        Intrinsics.checkNotNullParameter(ratePlan, "ratePlan");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.ratePlan = ratePlan;
        this.callback = callback;
    }

    /* renamed from: o3, reason: from getter */
    public final PriceSummaryActionPatternObject getPriceSummaryActionPattern() {
        return this.priceSummaryActionPattern;
    }

    @NotNull
    /* renamed from: p3, reason: from getter */
    public final RatePlan getRatePlan() {
        return this.ratePlan;
    }

    /* renamed from: q3 */
    public final void m250228q3(boolean etpSelected) {
        this.callback.invoke(Boolean.valueOf(etpSelected), this.ratePlan);
    }

    /* renamed from: r3 */
    public final void m250229r3(PriceSummaryActionPatternObject priceSummaryActionPatternObject) {
        this.priceSummaryActionPattern = priceSummaryActionPatternObject;
    }
}

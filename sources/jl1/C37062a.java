package jl1;

import androidx.view.AbstractC4086d1;
import aw3.C5608k;
import aw3.C5609k0;
import aw3.C5629u0;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import hm1.AbstractC32390b;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import md0.BookingServicingChangeCriteriaInput;
import md0.BookingServicingChangeSelectionInput;
import md0.FlightSearchCriteriaInput;
import ml1.C52494l;
import org.jetbrains.annotations.NotNull;
import p061cj.BookingServiceChangeRedirectQuery;
import uz2.AbstractC76863d;

/* compiled from: BookingChangeLoadedVm.kt */
@Metadata(m122959d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000e\u001a\u00020\b2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0013\u001a\u00020\b2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\b¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001c\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u001f\u0010)\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150$8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R \u0010,\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0\u00100 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010\"R#\u0010/\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0\u00100$8\u0006¢\u0006\f\n\u0004\b-\u0010&\u001a\u0004\b.\u0010(R\u001a\u00103\u001a\b\u0012\u0004\u0012\u00020\u0019008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u001d\u00109\u001a\b\u0012\u0004\u0012\u00020\u0019048\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u001a\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00060 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010\"R\u001d\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00060$8\u0006¢\u0006\f\n\u0004\b<\u0010&\u001a\u0004\b=\u0010(R\"\u0010@\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010\"R%\u0010C\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b0$8\u0006¢\u0006\f\n\u0004\bA\u0010&\u001a\u0004\bB\u0010(¨\u0006D"}, m122960d2 = {"Ljl1/a;", "Landroidx/lifecycle/d1;", "Lhm1/b;", "bookingServicingInputsHandler", "<init>", "(Lhm1/b;)V", "", "isEnabled", "", "x3", "(Z)V", "Luz2/d;", "Lcj/b$c;", "data", "w3", "(Luz2/d;)V", "", "Lml1/l;", "checkboxes", "t3", "(Ljava/util/List;)V", "Lmd0/uy0;", "input", "u3", "(Lmd0/uy0;)V", "Lmd0/dp;", "o3", "()Lmd0/dp;", "v3", "()V", "d", "Lhm1/b;", "Law3/e0;", "e", "Law3/e0;", "_flightSearchCriteriaInput", "Law3/s0;", PhoneLaunchActivity.TAG, "Law3/s0;", "p3", "()Law3/s0;", "flightSearchCriteriaInput", "Lmd0/np;", "g", "_changeSelectionInputs", "h", "getChangeSelectionInputs", "changeSelectionInputs", "Law3/d0;", "i", "Law3/d0;", "_onSubmit", "Law3/i0;", "j", "Law3/i0;", "q3", "()Law3/i0;", "onSubmit", "k", "_showHeadsUp", "l", "r3", "showHeadsUp", "m", "_submitResponseListener", "n", "s3", "submitResponseListener", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jl1.a */
/* loaded from: classes18.dex */
public final class C37062a extends AbstractC4086d1 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final AbstractC32390b bookingServicingInputsHandler;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<FlightSearchCriteriaInput> _flightSearchCriteriaInput;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<FlightSearchCriteriaInput> flightSearchCriteriaInput;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<List<BookingServicingChangeSelectionInput>> _changeSelectionInputs;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<List<BookingServicingChangeSelectionInput>> changeSelectionInputs;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5595d0<BookingServicingChangeCriteriaInput> _onSubmit;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5605i0<BookingServicingChangeCriteriaInput> onSubmit;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<Boolean> _showHeadsUp;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<Boolean> showHeadsUp;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<AbstractC76863d<BookingServiceChangeRedirectQuery.Data>> _submitResponseListener;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<AbstractC76863d<BookingServiceChangeRedirectQuery.Data>> submitResponseListener;

    public C37062a(@NotNull AbstractC32390b bookingServicingInputsHandler) {
        Intrinsics.checkNotNullParameter(bookingServicingInputsHandler, "bookingServicingInputsHandler");
        this.bookingServicingInputsHandler = bookingServicingInputsHandler;
        InterfaceC5597e0<FlightSearchCriteriaInput> interfaceC5597e0M25784a = C5629u0.m25784a(bookingServicingInputsHandler.mo95919c(C41063f.m123527n()));
        this._flightSearchCriteriaInput = interfaceC5597e0M25784a;
        this.flightSearchCriteriaInput = C5608k.m25678b(interfaceC5597e0M25784a);
        InterfaceC5597e0<List<BookingServicingChangeSelectionInput>> interfaceC5597e0M25784a2 = C5629u0.m25784a(C41063f.m123527n());
        this._changeSelectionInputs = interfaceC5597e0M25784a2;
        this.changeSelectionInputs = C5608k.m25678b(interfaceC5597e0M25784a2);
        InterfaceC5595d0<BookingServicingChangeCriteriaInput> interfaceC5595d0M25715b = C5609k0.m25715b(0, 1, null, 4, null);
        this._onSubmit = interfaceC5595d0M25715b;
        this.onSubmit = C5608k.m25676a(interfaceC5595d0M25715b);
        InterfaceC5597e0<Boolean> interfaceC5597e0M25784a3 = C5629u0.m25784a(Boolean.TRUE);
        this._showHeadsUp = interfaceC5597e0M25784a3;
        this.showHeadsUp = C5608k.m25678b(interfaceC5597e0M25784a3);
        InterfaceC5597e0<AbstractC76863d<BookingServiceChangeRedirectQuery.Data>> interfaceC5597e0M25784a4 = C5629u0.m25784a(null);
        this._submitResponseListener = interfaceC5597e0M25784a4;
        this.submitResponseListener = C5608k.m25678b(interfaceC5597e0M25784a4);
    }

    @NotNull
    /* renamed from: o3 */
    public final BookingServicingChangeCriteriaInput m110851o3() {
        return this.bookingServicingInputsHandler.mo95920d(null, this.changeSelectionInputs.getValue());
    }

    @NotNull
    /* renamed from: p3 */
    public final InterfaceC5625s0<FlightSearchCriteriaInput> m110852p3() {
        return this.flightSearchCriteriaInput;
    }

    @NotNull
    /* renamed from: q3 */
    public final InterfaceC5605i0<BookingServicingChangeCriteriaInput> m110853q3() {
        return this.onSubmit;
    }

    @NotNull
    /* renamed from: r3 */
    public final InterfaceC5625s0<Boolean> m110854r3() {
        return this.showHeadsUp;
    }

    @NotNull
    /* renamed from: s3 */
    public final InterfaceC5625s0<AbstractC76863d<BookingServiceChangeRedirectQuery.Data>> m110855s3() {
        return this.submitResponseListener;
    }

    /* renamed from: t3 */
    public final void m110856t3(@NotNull List<C52494l> checkboxes) {
        Intrinsics.checkNotNullParameter(checkboxes, "checkboxes");
        this._changeSelectionInputs.setValue(this.bookingServicingInputsHandler.mo95918b(checkboxes));
        this._flightSearchCriteriaInput.setValue(this.bookingServicingInputsHandler.mo95919c(checkboxes));
    }

    /* renamed from: u3 */
    public final void m110857u3(FlightSearchCriteriaInput input) {
        this._onSubmit.mo25601h(this.bookingServicingInputsHandler.mo95920d(input, this.changeSelectionInputs.getValue()));
    }

    /* renamed from: v3 */
    public final void m110858v3() {
        this._changeSelectionInputs.setValue(C41063f.m123527n());
        this._flightSearchCriteriaInput.setValue(this.bookingServicingInputsHandler.mo95919c(C41063f.m123527n()));
    }

    /* renamed from: w3 */
    public final void m110859w3(AbstractC76863d<BookingServiceChangeRedirectQuery.Data> data) {
        this._submitResponseListener.setValue(data);
    }

    /* renamed from: x3 */
    public final void m110860x3(boolean isEnabled) {
        this._showHeadsUp.setValue(Boolean.valueOf(isEnabled));
    }
}

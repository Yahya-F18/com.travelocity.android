package l42;

import androidx.view.AbstractC4086d1;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import l42.AbstractC42981r;
import l42.AbstractC42982s;
import l42.AbstractC42984u;
import l42.AbstractC42985v;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightInfoSiteDetailsViewModel.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\n\u001a\u00020\t8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001d\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00120\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0014R\u001d\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00168\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0018\u001a\u0004\b \u0010\u001aR\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\"0\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0014R\u001d\u0010'\u001a\b\u0012\u0004\u0012\u00020\"0\u00168\u0006¢\u0006\f\n\u0004\b%\u0010\u0018\u001a\u0004\b&\u0010\u001aR\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020(0\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010\u0014R\u001d\u0010-\u001a\b\u0012\u0004\u0012\u00020(0\u00168\u0006¢\u0006\f\n\u0004\b+\u0010\u0018\u001a\u0004\b,\u0010\u001a¨\u0006."}, m122960d2 = {"Ll42/q;", "Landroidx/lifecycle/d1;", "<init>", "()V", "Lup/b$m;", "flightsInformationResponse", "", "t3", "(Lup/b$m;)V", "", "tripType", "s3", "(Ljava/lang/String;)V", "getTripType", "()Ljava/lang/String;", "d", "Ljava/lang/String;", "Law3/e0;", "Ll42/v;", "e", "Law3/e0;", "_flightsInfoSiteMessagingCardUiState", "Law3/s0;", PhoneLaunchActivity.TAG, "Law3/s0;", "r3", "()Law3/s0;", "flightsInfoSiteMessagingCardUiState", "Ll42/r;", "g", "_flightsInfoSiteBannersUiState", "h", "o3", "flightsInfoSiteBannersUiState", "Ll42/u;", "i", "_flightsInfoSiteFreeCancellationUiState", "j", "q3", "flightsInfoSiteFreeCancellationUiState", "Ll42/s;", "k", "_flightsInfoSiteBrandPoliciesUiState", "l", "p3", "flightsInfoSiteBrandPoliciesUiState", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: l42.q */
/* loaded from: classes19.dex */
public final class C42980q extends AbstractC4086d1 {

    /* renamed from: d, reason: from kotlin metadata */
    public String tripType;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<AbstractC42985v> _flightsInfoSiteMessagingCardUiState;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<AbstractC42985v> flightsInfoSiteMessagingCardUiState;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<AbstractC42981r> _flightsInfoSiteBannersUiState;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<AbstractC42981r> flightsInfoSiteBannersUiState;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<AbstractC42984u> _flightsInfoSiteFreeCancellationUiState;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<AbstractC42984u> flightsInfoSiteFreeCancellationUiState;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<AbstractC42982s> _flightsInfoSiteBrandPoliciesUiState;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<AbstractC42982s> flightsInfoSiteBrandPoliciesUiState;

    public C42980q() {
        InterfaceC5597e0<AbstractC42985v> interfaceC5597e0M25784a = C5629u0.m25784a(AbstractC42985v.b.f171353a);
        this._flightsInfoSiteMessagingCardUiState = interfaceC5597e0M25784a;
        this.flightsInfoSiteMessagingCardUiState = C5608k.m25678b(interfaceC5597e0M25784a);
        InterfaceC5597e0<AbstractC42981r> interfaceC5597e0M25784a2 = C5629u0.m25784a(AbstractC42981r.b.f171341a);
        this._flightsInfoSiteBannersUiState = interfaceC5597e0M25784a2;
        this.flightsInfoSiteBannersUiState = C5608k.m25678b(interfaceC5597e0M25784a2);
        InterfaceC5597e0<AbstractC42984u> interfaceC5597e0M25784a3 = C5629u0.m25784a(AbstractC42984u.b.f171350a);
        this._flightsInfoSiteFreeCancellationUiState = interfaceC5597e0M25784a3;
        this.flightsInfoSiteFreeCancellationUiState = C5608k.m25678b(interfaceC5597e0M25784a3);
        InterfaceC5597e0<AbstractC42982s> interfaceC5597e0M25784a4 = C5629u0.m25784a(AbstractC42982s.b.f171344a);
        this._flightsInfoSiteBrandPoliciesUiState = interfaceC5597e0M25784a4;
        this.flightsInfoSiteBrandPoliciesUiState = C5608k.m25678b(interfaceC5597e0M25784a4);
    }

    @NotNull
    public final String getTripType() {
        String str = this.tripType;
        if (str != null) {
            return str;
        }
        Intrinsics.m123828w("tripType");
        return null;
    }

    @NotNull
    /* renamed from: o3 */
    public final InterfaceC5625s0<AbstractC42981r> m135566o3() {
        return this.flightsInfoSiteBannersUiState;
    }

    @NotNull
    /* renamed from: p3 */
    public final InterfaceC5625s0<AbstractC42982s> m135567p3() {
        return this.flightsInfoSiteBrandPoliciesUiState;
    }

    @NotNull
    /* renamed from: q3 */
    public final InterfaceC5625s0<AbstractC42984u> m135568q3() {
        return this.flightsInfoSiteFreeCancellationUiState;
    }

    @NotNull
    /* renamed from: r3 */
    public final InterfaceC5625s0<AbstractC42985v> m135569r3() {
        return this.flightsInfoSiteMessagingCardUiState;
    }

    /* renamed from: s3 */
    public final void m135570s3(@NotNull String tripType) {
        Intrinsics.checkNotNullParameter(tripType, "tripType");
        this.tripType = tripType;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x008a  */
    /* renamed from: t3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m135571t3(@org.jetbrains.annotations.NotNull p649up.FlightsInfoSiteMessagingCardQuery.OnFlightsInformationResponse r6) {
        /*
            r5 = this;
            java.lang.String r0 = "flightsInformationResponse"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            aw3.e0<l42.v> r0 = r5._flightsInfoSiteMessagingCardUiState
            java.util.List r1 = r6.m238377f()
            r2 = 0
            if (r1 == 0) goto L46
            r3 = r1
            java.util.Collection r3 = (java.util.Collection) r3
            boolean r3 = r3.isEmpty()
            if (r3 != 0) goto L18
            goto L19
        L18:
            r1 = r2
        L19:
            if (r1 == 0) goto L46
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r1 = r1.iterator()
        L26:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L40
            java.lang.Object r4 = r1.next()
            up.b$l r4 = (p649up.FlightsInfoSiteMessagingCardQuery.MessagingCard) r4
            wp.e r4 = r4.getFlightsMessagingCardsFragment()
            j42.b r4 = j42.C36127d.m108161e(r4)
            if (r4 == 0) goto L26
            r3.add(r4)
            goto L26
        L40:
            l42.v$c r1 = new l42.v$c
            r1.<init>(r3)
            goto L48
        L46:
            l42.v$a r1 = l42.AbstractC42985v.a.f171352a
        L48:
            r0.setValue(r1)
            aw3.e0<l42.r> r0 = r5._flightsInfoSiteBannersUiState
            java.util.List r1 = r6.m238372a()
            if (r1 == 0) goto L8a
            r3 = r1
            java.util.Collection r3 = (java.util.Collection) r3
            boolean r3 = r3.isEmpty()
            if (r3 != 0) goto L5d
            r2 = r1
        L5d:
            if (r2 == 0) goto L8a
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r2 = r2.iterator()
        L6a:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L84
            java.lang.Object r3 = r2.next()
            up.b$c r3 = (p649up.FlightsInfoSiteMessagingCardQuery.Banner) r3
            wp.e r3 = r3.getFlightsMessagingCardsFragment()
            j42.b r3 = j42.C36127d.m108161e(r3)
            if (r3 == 0) goto L6a
            r1.add(r3)
            goto L6a
        L84:
            l42.r$c r2 = new l42.r$c
            r2.<init>(r1)
            goto L8c
        L8a:
            l42.r$a r2 = l42.AbstractC42981r.a.f171340a
        L8c:
            r0.setValue(r2)
            aw3.e0<l42.u> r0 = r5._flightsInfoSiteFreeCancellationUiState
            up.b$j r1 = r6.getFreeCancellation()
            if (r1 == 0) goto La9
            wp.e r1 = r1.getFlightsMessagingCardsFragment()
            if (r1 == 0) goto La9
            j42.b r1 = j42.C36127d.m108161e(r1)
            if (r1 == 0) goto La9
            l42.u$c r2 = new l42.u$c
            r2.<init>(r1)
            goto Lab
        La9:
            l42.u$a r2 = l42.AbstractC42984u.a.f171349a
        Lab:
            r0.setValue(r2)
            aw3.e0<l42.s> r5 = r5._flightsInfoSiteBrandPoliciesUiState
            up.b$d r6 = r6.getBrandPolicies()
            if (r6 == 0) goto Lc2
            j42.a r6 = j42.C36127d.m108160d(r6)
            if (r6 == 0) goto Lc2
            l42.s$c r0 = new l42.s$c
            r0.<init>(r6)
            goto Lc4
        Lc2:
            l42.s$a r0 = l42.AbstractC42982s.a.f171343a
        Lc4:
            r5.setValue(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: l42.C42980q.m135571t3(up.b$m):void");
    }
}

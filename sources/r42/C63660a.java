package r42;

import b52.DisclaimersCollection;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import g42.InterfaceC28873a;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p045bq.FlightsDetailPriceSummaryQuery;
import p185dq.FlightDetailPriceSummary;
import p415lq.FlightsAnalytics;
import p587rx.PricePresentation;
import s42.PricePresentationDialogModel;
import s42.PriceSummaryModel;
import uz2.AbstractC76863d;

/* compiled from: PriceSummaryMapper.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u0004\u0018\u00010\u0003*\u00020\u0002H\u0002¢\u0006\u0004\b\t\u0010\bJ\u0015\u0010\f\u001a\u0004\u0018\u00010\u000b*\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lr42/a;", "Lg42/a;", "Lbq/a$b;", "Ls42/b;", "<init>", "()V", "remote", "d", "(Lbq/a$b;)Ls42/b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ldq/i;", "Ls42/a;", "b", "(Ldq/i;)Ls42/a;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: r42.a */
/* loaded from: classes19.dex */
public final class C63660a implements InterfaceC28873a<FlightsDetailPriceSummaryQuery.Data, PriceSummaryModel> {
    /* renamed from: b */
    public final PricePresentationDialogModel m198205b(FlightDetailPriceSummary flightDetailPriceSummary) {
        PricePresentation pricePresentation;
        FlightDetailPriceSummary.DisplayAnalytic displayAnalytic;
        FlightDetailPriceSummary.PricePresentation pricePresentation2 = flightDetailPriceSummary.getPricePresentation();
        if (pricePresentation2 == null || (pricePresentation = pricePresentation2.getPricePresentation()) == null) {
            return null;
        }
        String title = flightDetailPriceSummary.getTitle();
        FlightDetailPriceSummary.SignInMessagingCard signInMessagingCard = flightDetailPriceSummary.getSignInMessagingCard();
        DisclaimersCollection disclaimersCollection = new DisclaimersCollection(flightDetailPriceSummary.m67146d());
        FlightsAnalytics flightsAnalytics = flightDetailPriceSummary.getDismiss().getAnalytics().getFlightsAnalytics();
        List<FlightDetailPriceSummary.DisplayAnalytic> listM67148f = flightDetailPriceSummary.m67148f();
        return new PricePresentationDialogModel(title, pricePresentation, signInMessagingCard, disclaimersCollection, (listM67148f == null || (displayAnalytic = (FlightDetailPriceSummary.DisplayAnalytic) CollectionsKt.firstOrNull(listM67148f)) == null) ? null : new ClientSideAnalytics(displayAnalytic.getClientSideAnalytics().getLinkName(), displayAnalytic.getClientSideAnalytics().getReferrerId(), displayAnalytic.getClientSideAnalytics().getEventType()), flightsAnalytics);
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00ef  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final s42.PriceSummaryModel m198206c(p045bq.FlightsDetailPriceSummaryQuery.Data r15) {
        /*
            Method dump skipped, instructions count: 434
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: r42.C63660a.m198206c(bq.a$b):s42.b");
    }

    @Override // g42.InterfaceC28873a
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public PriceSummaryModel mo62401a(FlightsDetailPriceSummaryQuery.Data remote) {
        if (remote != null) {
            return m198206c(remote);
        }
        return null;
    }

    @NotNull
    /* renamed from: e */
    public AbstractC76863d<PriceSummaryModel> m198208e(@NotNull AbstractC76863d<FlightsDetailPriceSummaryQuery.Data> abstractC76863d) {
        return InterfaceC28873a.a.m85999a(this, abstractC76863d);
    }
}

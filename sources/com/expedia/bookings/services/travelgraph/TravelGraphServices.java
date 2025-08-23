package com.expedia.bookings.services.travelgraph;

import bt3.C7014a;
import com.expedia.bookings.data.travelgraph.TravelGraphUserHistoryResponse;
import com.expedia.bookings.extensions.ObservableExtensionsKt;
import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import com.expedia.bookings.platformfeatures.user.UserState;
import com.expedia.bookings.scheduler.RxScheduler;
import com.expedia.bookings.scheduler.RxSchedulers;
import com.expedia.flights.shared.FlightsConstants;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import ws3.AbstractC80849q;
import ws3.AbstractC80857y;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;

/* compiled from: TravelGraphServices.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B5\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\t\u001a\u00020\b\u0012\b\b\u0001\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ9\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\r2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0010\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010 R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010!R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\"R\u0014\u0010\n\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\"¨\u0006#"}, m122960d2 = {"Lcom/expedia/bookings/services/travelgraph/TravelGraphServices;", "", "Lcom/expedia/bookings/services/travelgraph/TravelGraphApi;", "travelGraphApi", "Lcom/expedia/bookings/platformfeatures/user/UserState;", "userState", "Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;", "duaidProvider", "Lws3/y;", "observeOn", "subscribeOn", "<init>", "(Lcom/expedia/bookings/services/travelgraph/TravelGraphApi;Lcom/expedia/bookings/platformfeatures/user/UserState;Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;Lws3/y;Lws3/y;)V", "", "generateTransactionGuid", "()Ljava/lang/String;", "siteId", C20314k.a.f69542n, "", "Lcom/expedia/bookings/services/travelgraph/TravelGraphLOBFilters;", "lobFilters", "Lws3/x;", "Lcom/expedia/bookings/data/travelgraph/TravelGraphUserHistoryResponse;", "observer", "Lxs3/c;", "fetchUserHistory", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lws3/x;)Lxs3/c;", "", "", "hideUserHistory", "(I)V", "Lcom/expedia/bookings/services/travelgraph/TravelGraphApi;", "Lcom/expedia/bookings/platformfeatures/user/UserState;", "Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;", "Lws3/y;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class TravelGraphServices {

    @NotNull
    private final DeviceUserAgentIdProvider duaidProvider;

    @NotNull
    private final AbstractC80857y observeOn;

    @NotNull
    private final AbstractC80857y subscribeOn;

    @NotNull
    private final TravelGraphApi travelGraphApi;

    @NotNull
    private final UserState userState;

    public TravelGraphServices(@NotNull TravelGraphApi travelGraphApi, @NotNull UserState userState, @NotNull DeviceUserAgentIdProvider duaidProvider, @RxScheduler(RxSchedulers.MAIN) @NotNull AbstractC80857y observeOn, @RxScheduler(RxSchedulers.f48984IO) @NotNull AbstractC80857y subscribeOn) {
        Intrinsics.checkNotNullParameter(travelGraphApi, "travelGraphApi");
        Intrinsics.checkNotNullParameter(userState, "userState");
        Intrinsics.checkNotNullParameter(duaidProvider, "duaidProvider");
        Intrinsics.checkNotNullParameter(observeOn, "observeOn");
        Intrinsics.checkNotNullParameter(subscribeOn, "subscribeOn");
        this.travelGraphApi = travelGraphApi;
        this.userState = userState;
        this.duaidProvider = duaidProvider;
        this.observeOn = observeOn;
        this.subscribeOn = subscribeOn;
    }

    private final String generateTransactionGuid() {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return new Regex(FlightsConstants.MINUS_OPERATOR).replace(string, "");
    }

    @NotNull
    public final InterfaceC83962c fetchUserHistory(@NotNull String siteId, @NotNull String locale, @NotNull List<? extends TravelGraphLOBFilters> lobFilters, @NotNull InterfaceC80856x<TravelGraphUserHistoryResponse> observer) {
        Intrinsics.checkNotNullParameter(siteId, "siteId");
        Intrinsics.checkNotNullParameter(locale, "locale");
        Intrinsics.checkNotNullParameter(lobFilters, "lobFilters");
        Intrinsics.checkNotNullParameter(observer, "observer");
        String strGenerateTransactionGuid = generateTransactionGuid();
        List<? extends TravelGraphLOBFilters> list = lobFilters;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((TravelGraphLOBFilters) it.next()).getStringValue());
        }
        String expediaUserId = this.userState.getExpediaUserId();
        if (expediaUserId == null) {
            expediaUserId = "-1";
        }
        AbstractC80849q<TravelGraphUserHistoryResponse> abstractC80849qObserveOn = this.travelGraphApi.fetchUserHistory(siteId, locale, expediaUserId, strGenerateTransactionGuid, arrayList, this.duaidProvider.getDuaid()).subscribeOn(this.subscribeOn).observeOn(this.observeOn);
        Intrinsics.checkNotNullExpressionValue(abstractC80849qObserveOn, "observeOn(...)");
        return ObservableExtensionsKt.subscribeObserver(abstractC80849qObserveOn, observer);
    }

    public final void hideUserHistory(int siteId) {
        String string = Integer.toString(siteId);
        String expediaUserId = this.userState.getExpediaUserId();
        if (expediaUserId == null) {
            expediaUserId = "-1";
        }
        String strGenerateTransactionGuid = generateTransactionGuid();
        TravelGraphApi travelGraphApi = this.travelGraphApi;
        Intrinsics.m123812g(string);
        travelGraphApi.hideUserHistory(string, strGenerateTransactionGuid, expediaUserId, this.duaidProvider.getDuaid()).subscribeOn(this.subscribeOn).subscribe(C7014a.m29902g(), C7014a.m29902g());
    }
}

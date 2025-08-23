package com.expedia.packages.network.save;

import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.services.Rx3ApolloSource;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.packages.network.extensions.PackagesUdpExtensions;
import com.expedia.packages.shared.data.TripSaveItemPrimer;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.jvm.internal.Intrinsics;
import la.C43323a;
import la.C43325c;
import ma.C46469e;
import na.HttpHeader;
import org.jetbrains.annotations.NotNull;
import sa.C68114o;
import sa.EnumC68109j;
import ws3.AbstractC80849q;
import ws3.AbstractC80857y;
import x40.TripSaveItemQuery;
import zs3.InterfaceC88525o;

/* compiled from: TripSaveItemNetworkDataSource.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\u000f\u001a\u00020\u000e*\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J3\u0010\u0018\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u00170\u00160\u00152\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001bR\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001bR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001cR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lcom/expedia/packages/network/save/TripSaveItemNetworkDataSource;", "", "Lla/c;", "apolloClient", "Lws3/y;", "observeOn", "subscribeOn", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "contextInputProvider", "Lcom/expedia/bookings/services/Rx3ApolloSource;", "rx3ApolloSource", "<init>", "(Lla/c;Lws3/y;Lws3/y;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;Lcom/expedia/bookings/services/Rx3ApolloSource;)V", "Lx40/a$b;", "", "isSuccessful", "(Lx40/a$b;)Z", "Lcom/expedia/packages/shared/data/TripSaveItemPrimer;", "tripSaveItemPrimer", "", "encodedString", "Lws3/q;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lma/e;", "tripSaveItem", "(Lcom/expedia/packages/shared/data/TripSaveItemPrimer;Ljava/lang/String;)Lws3/q;", "Lla/c;", "Lws3/y;", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "Lcom/expedia/bookings/services/Rx3ApolloSource;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class TripSaveItemNetworkDataSource {
    public static final int $stable = 8;

    @NotNull
    private final C43325c apolloClient;

    @NotNull
    private final BexApiContextInputProvider contextInputProvider;

    @NotNull
    private final AbstractC80857y observeOn;

    @NotNull
    private final Rx3ApolloSource rx3ApolloSource;

    @NotNull
    private final AbstractC80857y subscribeOn;

    public TripSaveItemNetworkDataSource(@NotNull C43325c apolloClient, @NotNull AbstractC80857y observeOn, @NotNull AbstractC80857y subscribeOn, @NotNull BexApiContextInputProvider contextInputProvider, @NotNull Rx3ApolloSource rx3ApolloSource) {
        Intrinsics.checkNotNullParameter(apolloClient, "apolloClient");
        Intrinsics.checkNotNullParameter(observeOn, "observeOn");
        Intrinsics.checkNotNullParameter(subscribeOn, "subscribeOn");
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        Intrinsics.checkNotNullParameter(rx3ApolloSource, "rx3ApolloSource");
        this.apolloClient = apolloClient;
        this.observeOn = observeOn;
        this.subscribeOn = subscribeOn;
        this.contextInputProvider = contextInputProvider;
        this.rx3ApolloSource = rx3ApolloSource;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isSuccessful(TripSaveItemQuery.Data bVar) {
        return bVar.getTripSaveItem().getTripSaveItemResponse().getSaveItem().getTripsSaveItem() != null;
    }

    @NotNull
    public final AbstractC80849q<EGResult<C46469e<TripSaveItemQuery.Data>>> tripSaveItem(TripSaveItemPrimer tripSaveItemPrimer, String encodedString) {
        TripSaveItemQuery tripSaveItemQuery;
        if (tripSaveItemPrimer == null || (tripSaveItemQuery = PackagesUdpExtensions.INSTANCE.toTripSaveItemQuery(tripSaveItemPrimer, this.contextInputProvider.getContextInput(), encodedString)) == null) {
            AbstractC80849q<EGResult<C46469e<TripSaveItemQuery.Data>>> abstractC80849qJust = AbstractC80849q.just(new EGResult.Error(null, new Throwable("Incorrect Params")));
            Intrinsics.checkNotNullExpressionValue(abstractC80849qJust, "just(...)");
            return abstractC80849qJust;
        }
        AbstractC80849q<EGResult<C46469e<TripSaveItemQuery.Data>>> abstractC80849qOnErrorReturn = this.rx3ApolloSource.from((C43323a) C68114o.m213793f(this.apolloClient.m136657x(tripSaveItemQuery).m136640i(C41062e.m123518e(new HttpHeader("x-page-id", "App.Packages.FH.RateDetails,P,30"))), EnumC68109j.f272421g)).observeOn(this.observeOn).subscribeOn(this.subscribeOn).map(new InterfaceC88525o() { // from class: com.expedia.packages.network.save.TripSaveItemNetworkDataSource.tripSaveItem.1
            @Override // zs3.InterfaceC88525o
            public final EGResult<C46469e<TripSaveItemQuery.Data>> apply(C46469e<TripSaveItemQuery.Data> response) {
                Intrinsics.checkNotNullParameter(response, "response");
                TripSaveItemQuery.Data bVar = (TripSaveItemQuery.Data) response.data;
                return (bVar == null || !TripSaveItemNetworkDataSource.this.isSuccessful(bVar)) ? new EGResult.Error(null, new Throwable("No data received")) : new EGResult.Success(response);
            }
        }).onErrorReturn(new InterfaceC88525o() { // from class: com.expedia.packages.network.save.TripSaveItemNetworkDataSource.tripSaveItem.2
            @Override // zs3.InterfaceC88525o
            public final EGResult<C46469e<TripSaveItemQuery.Data>> apply(Throwable error) {
                Intrinsics.checkNotNullParameter(error, "error");
                return new EGResult.Error(null, error);
            }
        });
        Intrinsics.checkNotNullExpressionValue(abstractC80849qOnErrorReturn, "onErrorReturn(...)");
        return abstractC80849qOnErrorReturn;
    }
}

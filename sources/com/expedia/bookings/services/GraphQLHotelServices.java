package com.expedia.bookings.services;

import aw3.InterfaceC5604i;
import com.expedia.bookings.data.hotels.GraphQLHotelCreateTripParams;
import com.expedia.bookings.data.hotels.HotelSearchParams;
import com.expedia.bookings.data.hotels.IHotelCreateTripParams;
import com.expedia.bookings.data.hotels.IHotelCreateTripResponse;
import com.expedia.bookings.extensions.HotelGraphQLCreateTripExtensionsKt;
import com.expedia.bookings.extensions.HotelGraphQLSearchExtensionsKt;
import com.expedia.bookings.extensions.HotelSearchParamsGraphQLExtensionsKt;
import com.expedia.bookings.extensions.LocalDateGraphQLExtensionKt;
import com.expedia.bookings.extensions.ObservableExtensionsKt;
import com.expedia.cars.utils.Navigation;
import com.salesforce.marketingcloud.config.C20116a;
import fw3.C28469j;
import fw3.C28472m;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import la.C43325c;
import ma.AbstractC46506w0;
import ma.C46469e;
import md0.ContextInput;
import md0.DestinationInput;
import md0.PrimaryPropertyCriteriaInput;
import md0.PropertyDateRangeInput;
import md0.PropertySearchCriteriaInput;
import md0.RoomInput;
import md0.SelectedValueInput;
import md0.ShoppingSearchCriteriaInput;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;
import p206eb.C24402d;
import p348jg.AndroidPropertyCheckoutPrepareCheckoutMutation;
import ut3.C76443a;
import ws3.AbstractC80849q;
import ws3.AbstractC80857y;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88525o;

/* compiled from: GraphQLHotelServices.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u001dR\u0014\u0010\u000b\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001dR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001eR\u001b\u0010$\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006%"}, m122960d2 = {"Lcom/expedia/bookings/services/GraphQLHotelServices;", "Lcom/expedia/bookings/services/IHotelServices;", "", C20116a.f68531i, "Lokhttp3/OkHttpClient;", "client", "Lokhttp3/Interceptor;", "interceptor", "uisPrimeTraceIdInterceptor", "Lws3/y;", "observeOn", "subscribeOn", "Lmd0/u40;", "contextInput", "<init>", "(Ljava/lang/String;Lokhttp3/OkHttpClient;Lokhttp3/Interceptor;Lokhttp3/Interceptor;Lws3/y;Lws3/y;Lmd0/u40;)V", "Lcom/expedia/bookings/data/hotels/IHotelCreateTripParams;", "createTripParams", "Lws3/x;", "Lcom/expedia/bookings/data/hotels/IHotelCreateTripResponse;", "observer", "Lxs3/c;", "createTrip", "(Lcom/expedia/bookings/data/hotels/IHotelCreateTripParams;Lws3/x;)Lxs3/c;", "Lcom/expedia/bookings/data/hotels/HotelSearchParams;", Navigation.CAR_SEARCH_PARAMS, "Lmd0/w23;", "createPropertySearchCriteriaInput", "(Lcom/expedia/bookings/data/hotels/HotelSearchParams;)Lmd0/w23;", "Lws3/y;", "Lmd0/u40;", "Lla/c;", "apolloClient$delegate", "Lkotlin/Lazy;", "getApolloClient", "()Lla/c;", "apolloClient", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class GraphQLHotelServices implements IHotelServices {

    /* renamed from: apolloClient$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy apolloClient;

    @NotNull
    private final ContextInput contextInput;

    @NotNull
    private final AbstractC80857y observeOn;

    @NotNull
    private final AbstractC80857y subscribeOn;

    public GraphQLHotelServices(@NotNull final String endpoint, @NotNull final OkHttpClient client, @NotNull final Interceptor interceptor, @NotNull final Interceptor uisPrimeTraceIdInterceptor, @NotNull AbstractC80857y observeOn, @NotNull AbstractC80857y subscribeOn, @NotNull ContextInput contextInput) {
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        Intrinsics.checkNotNullParameter(uisPrimeTraceIdInterceptor, "uisPrimeTraceIdInterceptor");
        Intrinsics.checkNotNullParameter(observeOn, "observeOn");
        Intrinsics.checkNotNullParameter(subscribeOn, "subscribeOn");
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        this.observeOn = observeOn;
        this.subscribeOn = subscribeOn;
        this.contextInput = contextInput;
        this.apolloClient = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.services.g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return GraphQLHotelServices.apolloClient_delegate$lambda$0(endpoint, client, interceptor, uisPrimeTraceIdInterceptor);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C43325c apolloClient_delegate$lambda$0(String str, OkHttpClient okHttpClient, Interceptor interceptor, Interceptor interceptor2) {
        return C24402d.m72140d(new C43325c.a().m136696f0(str), okHttpClient.newBuilder().addInterceptor(interceptor).addInterceptor(interceptor2).build()).m136701j();
    }

    private final C43325c getApolloClient() {
        return (C43325c) this.apolloClient.getValue();
    }

    @Override // com.expedia.bookings.services.IHotelServices
    @NotNull
    public PropertySearchCriteriaInput createPropertySearchCriteriaInput(@NotNull HotelSearchParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        LocalDate checkIn = params.getCheckIn();
        LocalDate checkOut = params.getCheckOut();
        PropertyDateRangeInput propertyDateRangeInput = (checkIn == null || checkOut == null) ? null : new PropertyDateRangeInput(LocalDateGraphQLExtensionKt.toDateInput(checkIn), LocalDateGraphQLExtensionKt.toDateInput(checkOut));
        DestinationInput destinationInput$default = HotelGraphQLSearchExtensionsKt.toDestinationInput$default(params.getSuggestion(), false, 1, null);
        List<RoomInput> roomInput = HotelSearchParamsGraphQLExtensionsKt.toRoomInput(params);
        AbstractC46506w0<List<SelectedValueInput>> abstractC46506w0UpdateSelections = HotelSearchParamsGraphQLExtensionsKt.updateSelections(params);
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return new PropertySearchCriteriaInput(new PrimaryPropertyCriteriaInput(companion.m146519c(propertyDateRangeInput), destinationInput$default, null, roomInput, 4, null), companion.m146519c(new ShoppingSearchCriteriaInput(null, null, null, null, abstractC46506w0UpdateSelections, 15, null)));
    }

    @Override // com.expedia.bookings.services.IHotelServices
    @NotNull
    public InterfaceC83962c createTrip(@NotNull final IHotelCreateTripParams createTripParams, @NotNull InterfaceC80856x<IHotelCreateTripResponse> observer) {
        Intrinsics.checkNotNullParameter(createTripParams, "createTripParams");
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (!(createTripParams instanceof GraphQLHotelCreateTripParams)) {
            observer.onError(new Throwable("Bad data createTripParams isn't GraphQLHotelCreateTripParams"));
            return new EmptyDisposable();
        }
        InterfaceC5604i interfaceC5604iM136642k = getApolloClient().m136656v(((GraphQLHotelCreateTripParams) createTripParams).toCreateTripMutation(this.contextInput)).m136642k();
        AbstractC80857y abstractC80857yM239500d = C76443a.m239500d();
        Intrinsics.checkNotNullExpressionValue(abstractC80857yM239500d, "io(...)");
        AbstractC80849q abstractC80849qObserveOn = C28469j.m84801c(interfaceC5604iM136642k, C28472m.m84811e(abstractC80857yM239500d)).m255797g(new InterfaceC88525o() { // from class: com.expedia.bookings.services.GraphQLHotelServices.createTrip.1
            @Override // zs3.InterfaceC88525o
            public final IHotelCreateTripResponse apply(C46469e<AndroidPropertyCheckoutPrepareCheckoutMutation.Data> createTripResponse) {
                Intrinsics.checkNotNullParameter(createTripResponse, "createTripResponse");
                return HotelGraphQLCreateTripExtensionsKt.toHotelCreateTripResponse(createTripResponse, ((GraphQLHotelCreateTripParams) createTripParams).getHotelName());
            }
        }).m255809t().subscribeOn(this.subscribeOn).observeOn(this.observeOn);
        Intrinsics.checkNotNullExpressionValue(abstractC80849qObserveOn, "observeOn(...)");
        return ObservableExtensionsKt.subscribeObserver(abstractC80849qObserveOn, observer);
    }
}

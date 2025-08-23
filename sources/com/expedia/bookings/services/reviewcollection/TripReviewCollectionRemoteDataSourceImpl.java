package com.expedia.bookings.services.reviewcollection;

import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.services.graphql.GraphQLCoroutinesClient;
import com.expedia.cars.utils.Navigation;
import d00.TripsReviewCollectionQuery;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46469e;
import md0.IdentityInput;
import na.HttpHeader;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: TripReviewCollectionRemoteDataSource.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/services/reviewcollection/TripReviewCollectionRemoteDataSourceImpl;", "Lcom/expedia/bookings/services/reviewcollection/TripReviewCollectionRemoteDataSource;", "Lcom/expedia/bookings/services/graphql/GraphQLCoroutinesClient;", "client", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "contextInputProvider", "<init>", "(Lcom/expedia/bookings/services/graphql/GraphQLCoroutinesClient;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;)V", "Lcom/expedia/bookings/services/reviewcollection/TripReviewCollectionParams;", Navigation.CAR_SEARCH_PARAMS, "Lma/e;", "Ld00/e$c;", "fetch", "(Lcom/expedia/bookings/services/reviewcollection/TripReviewCollectionParams;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/expedia/bookings/services/graphql/GraphQLCoroutinesClient;", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "Companion", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class TripReviewCollectionRemoteDataSourceImpl implements TripReviewCollectionRemoteDataSource {

    @NotNull
    public static final String NETWORK_CALL_LOG_EXTRAS = "X-EXTRAS";

    @NotNull
    private final GraphQLCoroutinesClient client;

    @NotNull
    private final BexApiContextInputProvider contextInputProvider;

    public TripReviewCollectionRemoteDataSourceImpl(@NotNull GraphQLCoroutinesClient client, @NotNull BexApiContextInputProvider contextInputProvider) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        this.client = client;
        this.contextInputProvider = contextInputProvider;
    }

    @Override // com.expedia.bookings.services.repo.EGNetworkDataSource
    public /* bridge */ /* synthetic */ Object fetch(Object obj, Continuation continuation) {
        return fetch((TripReviewCollectionParams) obj, (Continuation<? super C46469e<TripsReviewCollectionQuery.Data>>) continuation);
    }

    public Object fetch(@NotNull TripReviewCollectionParams tripReviewCollectionParams, @NotNull Continuation<? super C46469e<TripsReviewCollectionQuery.Data>> continuation) throws JSONException {
        AbstractC46506w0<String> abstractC46506w0M148365d;
        TripsReviewCollectionQuery tripsReviewCollectionQuery = new TripsReviewCollectionQuery(this.contextInputProvider.getContextInput(), tripReviewCollectionParams.getCtaLocation(), tripReviewCollectionParams.getIncludeCarousel(), tripReviewCollectionParams.getIncludeSheet());
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("requestQueryName", tripsReviewCollectionQuery.name());
        IdentityInput identityInputM146515a = this.contextInputProvider.getContextInput().m158964h().m146515a();
        jSONObject.put("tuid", (identityInputM146515a == null || (abstractC46506w0M148365d = identityInputM146515a.m148365d()) == null) ? null : abstractC46506w0M148365d.m146515a());
        Unit unit = Unit.f159932a;
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return GraphQLCoroutinesClient.DefaultImpls.query$default(this.client, tripsReviewCollectionQuery, C41063f.m123533t(new HttpHeader("X-EXTRAS", string)), null, continuation, 4, null);
    }
}

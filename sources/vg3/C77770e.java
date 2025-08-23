package vg3;

import a40.TravelContentTextQuery;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.services.graphql.GraphQLCoroutinesClient;
import com.expedia.cars.utils.Navigation;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import ma.C46469e;
import md0.ContextInput;
import md0.UriContextInput;
import md0.zl2;
import org.jetbrains.annotations.NotNull;

/* compiled from: TrvavelContentTextRemoteDataSource.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lvg3/e;", "Lvg3/d;", "Lcom/expedia/bookings/services/graphql/GraphQLCoroutinesClient;", "client", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "contextInputProvider", "<init>", "(Lcom/expedia/bookings/services/graphql/GraphQLCoroutinesClient;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;)V", "Lvg3/c;", Navigation.CAR_SEARCH_PARAMS, "Lma/e;", "La40/a$e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lvg3/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/expedia/bookings/services/graphql/GraphQLCoroutinesClient;", "b", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "merchandising_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: vg3.e */
/* loaded from: classes6.dex */
public final class C77770e implements InterfaceC77769d {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final GraphQLCoroutinesClient client;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final BexApiContextInputProvider contextInputProvider;

    public C77770e(@NotNull GraphQLCoroutinesClient client, @NotNull BexApiContextInputProvider contextInputProvider) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        this.client = client;
        this.contextInputProvider = contextInputProvider;
    }

    @Override // com.expedia.bookings.services.repo.EGNetworkDataSource
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Object fetch(@NotNull TravelContentTextQueryParams travelContentTextQueryParams, @NotNull Continuation<? super C46469e<TravelContentTextQuery.Data>> continuation) {
        AbstractC46506w0 abstractC46506w0M146517a;
        ContextInput contextInput = this.contextInputProvider.getContextInput();
        String contentTopic = travelContentTextQueryParams.getContentTopic();
        String experienceType = travelContentTextQueryParams.getExperienceType();
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        AbstractC46506w0.Present presentM146518b = companion.m146518b(zl2.f207716l);
        String campaignName = travelContentTextQueryParams.getCampaignName();
        if (campaignName == null || (abstractC46506w0M146517a = companion.m146518b(campaignName)) == null) {
            abstractC46506w0M146517a = companion.m146517a();
        }
        return GraphQLCoroutinesClient.DefaultImpls.query$default(this.client, new TravelContentTextQuery(contextInput, contentTopic, companion.m146518b(new UriContextInput(null, abstractC46506w0M146517a, null, null, presentM146518b, null, null, 109, null)), experienceType, null, null, null, 112, null), null, null, continuation, 6, null);
    }
}

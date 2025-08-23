package com.expedia.bookings.merchandising;

import aw3.InterfaceC5604i;
import com.expedia.bookings.apollographql.MerchandisingCampaignOffersQuery;
import com.expedia.bookings.services.graphql.IContextInputProvider;
import com.salesforce.marketingcloud.config.C20116a;
import fw3.C28469j;
import fw3.C28472m;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import la.C43323a;
import la.C43325c;
import ma.AbstractC46506w0;
import ma.C46469e;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;
import p206eb.C24402d;
import sa.C68114o;
import sa.EnumC68109j;
import ut3.C76443a;
import ws3.AbstractC80857y;
import ws3.InterfaceC80856x;
import zs3.InterfaceC88525o;

/* compiled from: GraphQLMerchandisingCampaignService.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ1\u0010\u0015\u001a\u00020\u00142\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00020\u00062\u0012\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00060\u0011H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0017R\u0014\u0010\u000b\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0017R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0018R\u001b\u0010\u001e\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, m122960d2 = {"Lcom/expedia/bookings/merchandising/GraphQLMerchandisingCampaignService;", "Lcom/expedia/bookings/merchandising/MerchandisingCampaignServices;", "", C20116a.f68531i, "Lokhttp3/OkHttpClient;", "client", "", "Lokhttp3/Interceptor;", "interceptors", "Lws3/y;", "observeOn", "subscribeOn", "Lcom/expedia/bookings/services/graphql/IContextInputProvider;", "contextInputProvider", "<init>", "(Ljava/lang/String;Lokhttp3/OkHttpClient;Ljava/util/List;Lws3/y;Lws3/y;Lcom/expedia/bookings/services/graphql/IContextInputProvider;)V", "campaignIds", "Lws3/x;", "Lcom/expedia/bookings/apollographql/MerchandisingCampaignOffersQuery$Campaign;", "campaignsObserver", "", "fetchCampaignsWithOffers", "(Ljava/util/List;Lws3/x;)V", "Lws3/y;", "Lcom/expedia/bookings/services/graphql/IContextInputProvider;", "Lla/c;", "apolloClient$delegate", "Lkotlin/Lazy;", "getApolloClient", "()Lla/c;", "apolloClient", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class GraphQLMerchandisingCampaignService implements MerchandisingCampaignServices {

    /* renamed from: apolloClient$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy apolloClient;

    @NotNull
    private final IContextInputProvider contextInputProvider;

    @NotNull
    private final AbstractC80857y observeOn;

    @NotNull
    private final AbstractC80857y subscribeOn;

    public GraphQLMerchandisingCampaignService(@NotNull final String endpoint, @NotNull final OkHttpClient client, @NotNull final List<? extends Interceptor> interceptors, @NotNull AbstractC80857y observeOn, @NotNull AbstractC80857y subscribeOn, @NotNull IContextInputProvider contextInputProvider) {
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(interceptors, "interceptors");
        Intrinsics.checkNotNullParameter(observeOn, "observeOn");
        Intrinsics.checkNotNullParameter(subscribeOn, "subscribeOn");
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        this.observeOn = observeOn;
        this.subscribeOn = subscribeOn;
        this.contextInputProvider = contextInputProvider;
        this.apolloClient = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.merchandising.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return GraphQLMerchandisingCampaignService.apolloClient_delegate$lambda$1(client, interceptors, endpoint);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C43325c apolloClient_delegate$lambda$1(OkHttpClient okHttpClient, List list, String str) {
        OkHttpClient.Builder builderNewBuilder = okHttpClient.newBuilder();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            builderNewBuilder.addInterceptor((Interceptor) it.next());
        }
        return C24402d.m72140d(new C43325c.a().m136696f0(str), builderNewBuilder.build()).m136701j();
    }

    private final C43325c getApolloClient() {
        return (C43325c) this.apolloClient.getValue();
    }

    @Override // com.expedia.bookings.merchandising.MerchandisingCampaignServices
    public void fetchCampaignsWithOffers(@NotNull List<String> campaignIds, @NotNull InterfaceC80856x<List<MerchandisingCampaignOffersQuery.Campaign>> campaignsObserver) {
        Intrinsics.checkNotNullParameter(campaignIds, "campaignIds");
        Intrinsics.checkNotNullParameter(campaignsObserver, "campaignsObserver");
        InterfaceC5604i interfaceC5604iM136642k = ((C43323a) C68114o.m213793f(getApolloClient().m136657x(new MerchandisingCampaignOffersQuery(this.contextInputProvider.getContextInput(), new AbstractC46506w0.Present(campaignIds), new AbstractC46506w0.Present(Boolean.TRUE))), EnumC68109j.f272421g)).m136642k();
        AbstractC80857y abstractC80857yM239500d = C76443a.m239500d();
        Intrinsics.checkNotNullExpressionValue(abstractC80857yM239500d, "io(...)");
        C28469j.m84801c(interfaceC5604iM136642k, C28472m.m84811e(abstractC80857yM239500d)).m255798h(this.observeOn).m255807r(this.subscribeOn).m255797g(new InterfaceC88525o() { // from class: com.expedia.bookings.merchandising.GraphQLMerchandisingCampaignService.fetchCampaignsWithOffers.1
            @Override // zs3.InterfaceC88525o
            public final List<MerchandisingCampaignOffersQuery.Campaign> apply(C46469e<MerchandisingCampaignOffersQuery.Data> responseData) {
                Intrinsics.checkNotNullParameter(responseData, "responseData");
                return CampaignGraphQLExtensionsKt.toCampaigns(responseData);
            }
        }).m255809t().subscribe(campaignsObserver);
    }
}

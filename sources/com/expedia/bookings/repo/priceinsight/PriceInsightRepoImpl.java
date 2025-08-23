package com.expedia.bookings.repo.priceinsight;

import com.expedia.bookings.androidcommon.uilistitem.PriceInsightItem;
import com.expedia.bookings.androidcommon.uilistitem.PriceInsightLivePriceItem;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.platformfeatures.user.UserState;
import com.expedia.bookings.services.PriceInsightSpinnerService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import ma.C46469e;
import org.jetbrains.annotations.NotNull;
import p457nx.PriceInsightLivePriceQuery;
import p457nx.UpdateLastSeenPriceMutation;
import ws3.AbstractC80849q;
import zs3.InterfaceC88525o;

/* compiled from: PriceInsightRepo.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000e\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\f0\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ/\u0010\u0013\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00100\f0\u000b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\b0\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J+\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00170\u000b2\u0006\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001f¨\u0006 "}, m122960d2 = {"Lcom/expedia/bookings/repo/priceinsight/PriceInsightRepoImpl;", "Lcom/expedia/bookings/repo/priceinsight/PriceInsightRepo;", "Lcom/expedia/bookings/services/PriceInsightSpinnerService;", "priceInsightSpinnerService", "Lcom/expedia/bookings/platformfeatures/user/UserState;", "userState", "<init>", "(Lcom/expedia/bookings/services/PriceInsightSpinnerService;Lcom/expedia/bookings/platformfeatures/user/UserState;)V", "", "userId", "()Ljava/lang/String;", "Lws3/q;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lcom/expedia/bookings/androidcommon/uilistitem/PriceInsightItem;", "loadPriceInsightSubscriptions", "()Lws3/q;", "", "subscriptionIds", "Lcom/expedia/bookings/androidcommon/uilistitem/PriceInsightLivePriceItem;", "loadPriceInsightSubscriptionLivePrice", "(Ljava/util/List;)Lws3/q;", "subscriptionId", "lastSeenPrice", "Lma/e;", "Lnx/d$b;", "updateLastSeenPrice", "(Ljava/lang/String;Ljava/lang/String;)Lws3/q;", "", "clearCache", "()V", "Lcom/expedia/bookings/services/PriceInsightSpinnerService;", "Lcom/expedia/bookings/platformfeatures/user/UserState;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class PriceInsightRepoImpl implements PriceInsightRepo {
    public static final int $stable = 8;

    @NotNull
    private final PriceInsightSpinnerService priceInsightSpinnerService;

    @NotNull
    private final UserState userState;

    public PriceInsightRepoImpl(@NotNull PriceInsightSpinnerService priceInsightSpinnerService, @NotNull UserState userState) {
        Intrinsics.checkNotNullParameter(priceInsightSpinnerService, "priceInsightSpinnerService");
        Intrinsics.checkNotNullParameter(userState, "userState");
        this.priceInsightSpinnerService = priceInsightSpinnerService;
        this.userState = userState;
    }

    private final String userId() {
        String expediaUserId = this.userState.getExpediaUserId();
        return expediaUserId == null ? "" : expediaUserId;
    }

    @Override // com.expedia.bookings.repo.priceinsight.PriceInsightRepo
    public void clearCache() {
        this.priceInsightSpinnerService.clearCache();
    }

    @Override // com.expedia.bookings.repo.priceinsight.PriceInsightRepo
    @NotNull
    public AbstractC80849q<EGResult<List<PriceInsightLivePriceItem>>> loadPriceInsightSubscriptionLivePrice(@NotNull List<String> subscriptionIds) {
        Intrinsics.checkNotNullParameter(subscriptionIds, "subscriptionIds");
        if (userId().length() == 0 || subscriptionIds.isEmpty()) {
            AbstractC80849q<EGResult<List<PriceInsightLivePriceItem>>> abstractC80849qEmpty = AbstractC80849q.empty();
            Intrinsics.checkNotNullExpressionValue(abstractC80849qEmpty, "empty(...)");
            return abstractC80849qEmpty;
        }
        AbstractC80849q map = this.priceInsightSpinnerService.getSubscriptionLivePrice(subscriptionIds).map(new InterfaceC88525o() { // from class: com.expedia.bookings.repo.priceinsight.PriceInsightRepoImpl.loadPriceInsightSubscriptionLivePrice.1
            @Override // zs3.InterfaceC88525o
            public final EGResult<List<PriceInsightLivePriceItem>> apply(C46469e<PriceInsightLivePriceQuery.Data> response) throws Exception {
                PriceInsightLivePriceQuery.PriceInsights priceInsights;
                List<PriceInsightLivePriceQuery.PriceInsightsTrackingLivePrice> listM175608a;
                Intrinsics.checkNotNullParameter(response, "response");
                PriceInsightLivePriceQuery.Data data = (PriceInsightLivePriceQuery.Data) response.data;
                if (data == null || (priceInsights = data.getPriceInsights()) == null || (listM175608a = priceInsights.m175608a()) == null) {
                    throw new Exception("Null response found");
                }
                List<PriceInsightLivePriceQuery.PriceInsightsTrackingLivePrice> list = listM175608a;
                ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(PriceInsightRepoExtensionsKt.toLivePriceDetails(((PriceInsightLivePriceQuery.PriceInsightsTrackingLivePrice) it.next()).getAPIPriceInsightLivePriceDetail()));
                }
                return new EGResult.Success(arrayList);
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    @Override // com.expedia.bookings.repo.priceinsight.PriceInsightRepo
    @NotNull
    public AbstractC80849q<EGResult<PriceInsightItem>> loadPriceInsightSubscriptions() {
        if (userId().length() == 0) {
            AbstractC80849q<EGResult<PriceInsightItem>> abstractC80849qEmpty = AbstractC80849q.empty();
            Intrinsics.checkNotNullExpressionValue(abstractC80849qEmpty, "empty(...)");
            return abstractC80849qEmpty;
        }
        AbstractC80849q map = this.priceInsightSpinnerService.getSubscriptions().map(new InterfaceC88525o() { // from class: com.expedia.bookings.repo.priceinsight.PriceInsightRepoImpl.loadPriceInsightSubscriptions.1
            /* JADX WARN: Removed duplicated region for block: B:16:0x0046  */
            @Override // zs3.InterfaceC88525o
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final com.expedia.bookings.platformfeatures.result.EGResult<com.expedia.bookings.androidcommon.uilistitem.PriceInsightItem> apply(ma.C46469e<p457nx.PriceInsightSubscriptionsQuery.Data> r10) {
                /*
                    r9 = this;
                    java.lang.String r9 = "it"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r9)
                    D extends ma.u0$a r9 = r10.data
                    nx.c$b r9 = (p457nx.PriceInsightSubscriptionsQuery.Data) r9
                    java.lang.String r10 = "Null response found"
                    r0 = 0
                    if (r9 == 0) goto L7e
                    nx.c$e r9 = r9.getPriceInsights()
                    if (r9 == 0) goto L73
                    nx.c$f r9 = r9.getPriceInsightsTrackingCarousel()
                    if (r9 == 0) goto L73
                    java.util.List r10 = r9.m175623c()
                    java.lang.Iterable r10 = (java.lang.Iterable) r10
                    java.util.ArrayList r3 = new java.util.ArrayList
                    r3.<init>()
                    java.util.Iterator r10 = r10.iterator()
                L29:
                    boolean r1 = r10.hasNext()
                    if (r1 == 0) goto L5e
                    java.lang.Object r1 = r10.next()
                    nx.c$d r1 = (p457nx.PriceInsightSubscriptionsQuery.Item) r1
                    xx.a r2 = r1.getAPIDealsTrackingCard()
                    if (r2 == 0) goto L48
                    xx.a r1 = r1.getAPIDealsTrackingCard()
                    if (r1 == 0) goto L46
                    com.expedia.bookings.androidcommon.uilistitem.InsightCardContentItem r1 = com.expedia.bookings.repo.priceinsight.PriceInsightRepoExtensionsKt.toSubscriptionDetails(r1)
                    goto L58
                L46:
                    r1 = r0
                    goto L58
                L48:
                    rx.s4 r2 = r1.getAPIPriceInsightsSubscriptionDetail()
                    if (r2 == 0) goto L46
                    rx.s4 r1 = r1.getAPIPriceInsightsSubscriptionDetail()
                    if (r1 == 0) goto L46
                    com.expedia.bookings.androidcommon.uilistitem.InsightCardContentItem r1 = com.expedia.bookings.repo.priceinsight.PriceInsightRepoExtensionsKt.toSubscriptionDetails(r1)
                L58:
                    if (r1 == 0) goto L29
                    r3.add(r1)
                    goto L29
                L5e:
                    com.expedia.bookings.platformfeatures.result.EGResult$Success r10 = new com.expedia.bookings.platformfeatures.result.EGResult$Success
                    com.expedia.bookings.androidcommon.uilistitem.PriceInsightItem r1 = new com.expedia.bookings.androidcommon.uilistitem.PriceInsightItem
                    java.lang.String r2 = r9.getHeading()
                    r7 = 28
                    r8 = 0
                    r4 = 0
                    r5 = 0
                    r6 = 0
                    r1.<init>(r2, r3, r4, r5, r6, r7, r8)
                    r10.<init>(r1)
                    return r10
                L73:
                    com.expedia.bookings.platformfeatures.result.EGResult$Error r9 = new com.expedia.bookings.platformfeatures.result.EGResult$Error
                    java.lang.Exception r1 = new java.lang.Exception
                    r1.<init>(r10)
                    r9.<init>(r0, r1)
                    return r9
                L7e:
                    com.expedia.bookings.platformfeatures.result.EGResult$Error r9 = new com.expedia.bookings.platformfeatures.result.EGResult$Error
                    java.lang.Exception r1 = new java.lang.Exception
                    r1.<init>(r10)
                    r9.<init>(r0, r1)
                    return r9
                */
                throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.repo.priceinsight.PriceInsightRepoImpl.C121651.apply(ma.e):com.expedia.bookings.platformfeatures.result.EGResult");
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    @Override // com.expedia.bookings.repo.priceinsight.PriceInsightRepo
    @NotNull
    public AbstractC80849q<C46469e<UpdateLastSeenPriceMutation.Data>> updateLastSeenPrice(@NotNull String subscriptionId, @NotNull String lastSeenPrice) {
        Intrinsics.checkNotNullParameter(subscriptionId, "subscriptionId");
        Intrinsics.checkNotNullParameter(lastSeenPrice, "lastSeenPrice");
        return this.priceInsightSpinnerService.updateLastSeenPrice(subscriptionId, lastSeenPrice);
    }
}

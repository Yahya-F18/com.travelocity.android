package com.expedia.bookings.services;

import java.util.List;
import kotlin.Metadata;
import ma.C46469e;
import org.jetbrains.annotations.NotNull;
import p457nx.PriceInsightLivePriceQuery;
import p457nx.PriceInsightSubscriptionsQuery;
import p457nx.UpdateLastSeenPriceMutation;
import ws3.AbstractC80849q;

/* compiled from: PriceInsightSpinnerService.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001b\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J)\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00030\u00022\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H&¢\u0006\u0004\b\u000b\u0010\fJ+\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u00030\u00022\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\bH&¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H&¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/services/PriceInsightSpinnerService;", "", "Lws3/q;", "Lma/e;", "Lnx/c$b;", "getSubscriptions", "()Lws3/q;", "", "", "subscriptionIds", "Lnx/b$b;", "getSubscriptionLivePrice", "(Ljava/util/List;)Lws3/q;", "subscriptionId", "lastSeenPrice", "Lnx/d$b;", "updateLastSeenPrice", "(Ljava/lang/String;Ljava/lang/String;)Lws3/q;", "", "clearCache", "()V", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface PriceInsightSpinnerService {
    void clearCache();

    @NotNull
    AbstractC80849q<C46469e<PriceInsightLivePriceQuery.Data>> getSubscriptionLivePrice(@NotNull List<String> subscriptionIds);

    @NotNull
    AbstractC80849q<C46469e<PriceInsightSubscriptionsQuery.Data>> getSubscriptions();

    @NotNull
    AbstractC80849q<C46469e<UpdateLastSeenPriceMutation.Data>> updateLastSeenPrice(@NotNull String subscriptionId, @NotNull String lastSeenPrice);
}

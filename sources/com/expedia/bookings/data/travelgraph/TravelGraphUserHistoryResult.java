package com.expedia.bookings.data.travelgraph;

import com.expedia.bookings.data.travelgraph.TravelGraphUserHistoryResponse;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TravelGraphUserHistoryResult.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0011R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR \u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082D¢\u0006\u0002\n\u0000¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/bookings/data/travelgraph/TravelGraphUserHistoryResult;", "", "<init>", "()V", "product", "Lcom/expedia/bookings/data/travelgraph/TravelGraphUserHistoryResponse$TravelGraphItemLOB;", "getProduct", "()Lcom/expedia/bookings/data/travelgraph/TravelGraphUserHistoryResponse$TravelGraphItemLOB;", "setProduct", "(Lcom/expedia/bookings/data/travelgraph/TravelGraphUserHistoryResponse$TravelGraphItemLOB;)V", "action", "Lcom/expedia/bookings/data/travelgraph/TravelGraphUserHistoryResponse$TravelGraphItemType;", "getAction", "()Lcom/expedia/bookings/data/travelgraph/TravelGraphUserHistoryResponse$TravelGraphItemType;", "setAction", "(Lcom/expedia/bookings/data/travelgraph/TravelGraphUserHistoryResponse$TravelGraphItemType;)V", "items", "", "Lcom/expedia/bookings/data/travelgraph/TravelGraphItem;", "getItems", "()Ljava/util/List;", "setItems", "(Ljava/util/List;)V", "maxSuggestion", "", "getRecentSearchInfos", "Lcom/expedia/bookings/data/travelgraph/SearchInfo;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class TravelGraphUserHistoryResult {
    private TravelGraphUserHistoryResponse.TravelGraphItemType action;

    @NotNull
    private List<TravelGraphItem> items = C41063f.m123527n();
    private final int maxSuggestion = 3;
    private TravelGraphUserHistoryResponse.TravelGraphItemLOB product;

    public final TravelGraphUserHistoryResponse.TravelGraphItemType getAction() {
        return this.action;
    }

    @NotNull
    public final List<TravelGraphItem> getItems() {
        return this.items;
    }

    public final TravelGraphUserHistoryResponse.TravelGraphItemLOB getProduct() {
        return this.product;
    }

    @NotNull
    public final List<SearchInfo> getRecentSearchInfos() {
        ArrayList arrayList = new ArrayList();
        for (TravelGraphItem travelGraphItem : this.items) {
            if (arrayList.size() >= this.maxSuggestion) {
                break;
            }
            SearchInfo recentSearchInfo$default = TravelGraphItem.toRecentSearchInfo$default(travelGraphItem, null, 1, null);
            if (recentSearchInfo$default != null && recentSearchInfo$default.isValid()) {
                arrayList.add(recentSearchInfo$default);
            }
        }
        return arrayList;
    }

    public final void setAction(TravelGraphUserHistoryResponse.TravelGraphItemType travelGraphItemType) {
        this.action = travelGraphItemType;
    }

    public final void setItems(@NotNull List<TravelGraphItem> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.items = list;
    }

    public final void setProduct(TravelGraphUserHistoryResponse.TravelGraphItemLOB travelGraphItemLOB) {
        this.product = travelGraphItemLOB;
    }
}

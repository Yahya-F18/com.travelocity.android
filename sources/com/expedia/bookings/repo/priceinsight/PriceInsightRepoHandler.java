package com.expedia.bookings.repo.priceinsight;

import aw3.InterfaceC5625s0;
import com.expedia.bookings.androidcommon.uilistitem.DisplayAnalytics;
import com.expedia.bookings.androidcommon.uilistitem.PriceInsightItem;
import com.expedia.bookings.androidcommon.uilistitem.PriceInsightLivePriceItem;
import java.util.List;
import jl2.PriceInsightLivePriceContent;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import xv3.InterfaceC84103o0;

/* compiled from: PriceInsightRepoHandler.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0010\u001a\u00020\u00062\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH&¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012H&¢\u0006\u0004\b\u0014\u0010\u0015R\u001c\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u00168&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\"\u0010\u001d\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\r0\u00168&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0019¨\u0006\u001e"}, m122960d2 = {"Lcom/expedia/bookings/repo/priceinsight/PriceInsightRepoHandler;", "", "<init>", "()V", "Lxv3/o0;", "viewModelScope", "", "providePISubscriptions", "(Lxv3/o0;)V", "", "forceRefresh", "providePILivePrices", "(Lxv3/o0;Z)V", "", "Lcom/expedia/bookings/androidcommon/uilistitem/DisplayAnalytics;", "displayAnalytics", "trackDisplayAnalytics", "(Ljava/util/List;)V", "Ljl2/q;", "priceInsightLivePriceItem", "updateLastSeenPrice", "(Lxv3/o0;Ljl2/q;)V", "Law3/s0;", "Lcom/expedia/bookings/androidcommon/uilistitem/PriceInsightItem;", "getPriceInsight", "()Law3/s0;", "priceInsight", "Lcom/expedia/bookings/androidcommon/uilistitem/PriceInsightLivePriceItem;", "getPriceInsightLivePrices", "priceInsightLivePrices", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public abstract class PriceInsightRepoHandler {
    public static final int $stable = 0;

    @NotNull
    public abstract InterfaceC5625s0<PriceInsightItem> getPriceInsight();

    @NotNull
    public abstract InterfaceC5625s0<List<PriceInsightLivePriceItem>> getPriceInsightLivePrices();

    public abstract void providePILivePrices(@NotNull InterfaceC84103o0 viewModelScope, boolean forceRefresh);

    public abstract void providePISubscriptions(@NotNull InterfaceC84103o0 viewModelScope);

    public abstract void trackDisplayAnalytics(@NotNull List<DisplayAnalytics> displayAnalytics);

    public abstract void updateLastSeenPrice(@NotNull InterfaceC84103o0 viewModelScope, @NotNull PriceInsightLivePriceContent priceInsightLivePriceItem);
}

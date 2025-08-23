package com.expedia.bookings.launch;

import com.expedia.bookings.androidcommon.uilistitem.RecentSearchCarouselItem;
import com.expedia.bookings.androidcommon.uilistitem.RecentlyViewedPropertiesV2Item;
import com.expedia.bookings.services.lastActivitySignal.LastActivitySignalData;
import com.expedia.bookings.services.lastActivitySignal.LastActivitySignalDataKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ss.AbandonedCheckoutQuery;

/* compiled from: MergedStateFlowHolder.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J<\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\"\u001a\u0004\b#\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010$\u001a\u0004\b%\u0010\u0011R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010&\u001a\u0004\b'\u0010\u0013¨\u0006("}, m122960d2 = {"Lcom/expedia/bookings/launch/HomeContinueUserStateModules;", "", "Lcom/expedia/bookings/androidcommon/uilistitem/RecentSearchCarouselItem;", "recentSearchesCarousel", "Lss/b$d;", "abandonedCheckout", "Lcom/expedia/bookings/androidcommon/uilistitem/RecentlyViewedPropertiesV2Item;", "recentlyViewedV2", "Lcom/expedia/bookings/services/lastActivitySignal/LastActivitySignalData;", LastActivitySignalDataKt.LAST_ACTIVITY_SIGNAL_KEY, "<init>", "(Lcom/expedia/bookings/androidcommon/uilistitem/RecentSearchCarouselItem;Lss/b$d;Lcom/expedia/bookings/androidcommon/uilistitem/RecentlyViewedPropertiesV2Item;Lcom/expedia/bookings/services/lastActivitySignal/LastActivitySignalData;)V", "component1", "()Lcom/expedia/bookings/androidcommon/uilistitem/RecentSearchCarouselItem;", "component2", "()Lss/b$d;", "component3", "()Lcom/expedia/bookings/androidcommon/uilistitem/RecentlyViewedPropertiesV2Item;", "component4", "()Lcom/expedia/bookings/services/lastActivitySignal/LastActivitySignalData;", "copy", "(Lcom/expedia/bookings/androidcommon/uilistitem/RecentSearchCarouselItem;Lss/b$d;Lcom/expedia/bookings/androidcommon/uilistitem/RecentlyViewedPropertiesV2Item;Lcom/expedia/bookings/services/lastActivitySignal/LastActivitySignalData;)Lcom/expedia/bookings/launch/HomeContinueUserStateModules;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/androidcommon/uilistitem/RecentSearchCarouselItem;", "getRecentSearchesCarousel", "Lss/b$d;", "getAbandonedCheckout", "Lcom/expedia/bookings/androidcommon/uilistitem/RecentlyViewedPropertiesV2Item;", "getRecentlyViewedV2", "Lcom/expedia/bookings/services/lastActivitySignal/LastActivitySignalData;", "getLastActivitySignal", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class HomeContinueUserStateModules {
    public static final int $stable = 8;
    private final AbandonedCheckoutQuery.Data abandonedCheckout;
    private final LastActivitySignalData lastActivitySignal;

    @NotNull
    private final RecentSearchCarouselItem recentSearchesCarousel;

    @NotNull
    private final RecentlyViewedPropertiesV2Item recentlyViewedV2;

    public HomeContinueUserStateModules(@NotNull RecentSearchCarouselItem recentSearchesCarousel, AbandonedCheckoutQuery.Data data, @NotNull RecentlyViewedPropertiesV2Item recentlyViewedV2, LastActivitySignalData lastActivitySignalData) {
        Intrinsics.checkNotNullParameter(recentSearchesCarousel, "recentSearchesCarousel");
        Intrinsics.checkNotNullParameter(recentlyViewedV2, "recentlyViewedV2");
        this.recentSearchesCarousel = recentSearchesCarousel;
        this.abandonedCheckout = data;
        this.recentlyViewedV2 = recentlyViewedV2;
        this.lastActivitySignal = lastActivitySignalData;
    }

    public static /* synthetic */ HomeContinueUserStateModules copy$default(HomeContinueUserStateModules homeContinueUserStateModules, RecentSearchCarouselItem recentSearchCarouselItem, AbandonedCheckoutQuery.Data data, RecentlyViewedPropertiesV2Item recentlyViewedPropertiesV2Item, LastActivitySignalData lastActivitySignalData, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            recentSearchCarouselItem = homeContinueUserStateModules.recentSearchesCarousel;
        }
        if ((i14 & 2) != 0) {
            data = homeContinueUserStateModules.abandonedCheckout;
        }
        if ((i14 & 4) != 0) {
            recentlyViewedPropertiesV2Item = homeContinueUserStateModules.recentlyViewedV2;
        }
        if ((i14 & 8) != 0) {
            lastActivitySignalData = homeContinueUserStateModules.lastActivitySignal;
        }
        return homeContinueUserStateModules.copy(recentSearchCarouselItem, data, recentlyViewedPropertiesV2Item, lastActivitySignalData);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final RecentSearchCarouselItem getRecentSearchesCarousel() {
        return this.recentSearchesCarousel;
    }

    /* renamed from: component2, reason: from getter */
    public final AbandonedCheckoutQuery.Data getAbandonedCheckout() {
        return this.abandonedCheckout;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final RecentlyViewedPropertiesV2Item getRecentlyViewedV2() {
        return this.recentlyViewedV2;
    }

    /* renamed from: component4, reason: from getter */
    public final LastActivitySignalData getLastActivitySignal() {
        return this.lastActivitySignal;
    }

    @NotNull
    public final HomeContinueUserStateModules copy(@NotNull RecentSearchCarouselItem recentSearchesCarousel, AbandonedCheckoutQuery.Data abandonedCheckout, @NotNull RecentlyViewedPropertiesV2Item recentlyViewedV2, LastActivitySignalData lastActivitySignal) {
        Intrinsics.checkNotNullParameter(recentSearchesCarousel, "recentSearchesCarousel");
        Intrinsics.checkNotNullParameter(recentlyViewedV2, "recentlyViewedV2");
        return new HomeContinueUserStateModules(recentSearchesCarousel, abandonedCheckout, recentlyViewedV2, lastActivitySignal);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HomeContinueUserStateModules)) {
            return false;
        }
        HomeContinueUserStateModules homeContinueUserStateModules = (HomeContinueUserStateModules) other;
        return Intrinsics.m123810e(this.recentSearchesCarousel, homeContinueUserStateModules.recentSearchesCarousel) && Intrinsics.m123810e(this.abandonedCheckout, homeContinueUserStateModules.abandonedCheckout) && Intrinsics.m123810e(this.recentlyViewedV2, homeContinueUserStateModules.recentlyViewedV2) && Intrinsics.m123810e(this.lastActivitySignal, homeContinueUserStateModules.lastActivitySignal);
    }

    public final AbandonedCheckoutQuery.Data getAbandonedCheckout() {
        return this.abandonedCheckout;
    }

    public final LastActivitySignalData getLastActivitySignal() {
        return this.lastActivitySignal;
    }

    @NotNull
    public final RecentSearchCarouselItem getRecentSearchesCarousel() {
        return this.recentSearchesCarousel;
    }

    @NotNull
    public final RecentlyViewedPropertiesV2Item getRecentlyViewedV2() {
        return this.recentlyViewedV2;
    }

    public int hashCode() {
        int iHashCode = this.recentSearchesCarousel.hashCode() * 31;
        AbandonedCheckoutQuery.Data data = this.abandonedCheckout;
        int iHashCode2 = (((iHashCode + (data == null ? 0 : data.hashCode())) * 31) + this.recentlyViewedV2.hashCode()) * 31;
        LastActivitySignalData lastActivitySignalData = this.lastActivitySignal;
        return iHashCode2 + (lastActivitySignalData != null ? lastActivitySignalData.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "HomeContinueUserStateModules(recentSearchesCarousel=" + this.recentSearchesCarousel + ", abandonedCheckout=" + this.abandonedCheckout + ", recentlyViewedV2=" + this.recentlyViewedV2 + ", lastActivitySignal=" + this.lastActivitySignal + ")";
    }
}

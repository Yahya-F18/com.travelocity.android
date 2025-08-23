package com.expedia.bookings.androidcommon.commerce.action.analytics;

import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import com.p063eg.clickstream.serde.Key;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Analytics.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0007\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/commerce/action/analytics/Analytics;", "", "<init>", "()V", "Click", "Impression", "PageLoad", "Lcom/expedia/bookings/androidcommon/commerce/action/analytics/Analytics$Click;", "Lcom/expedia/bookings/androidcommon/commerce/action/analytics/Analytics$Impression;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public abstract class Analytics {
    public static final int $stable = 0;

    /* compiled from: Analytics.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0018\b\u0002\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u0019\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003JC\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0018\b\u0002\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR!\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\f¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/commerce/action/analytics/Analytics$Click;", "Lcom/expedia/bookings/androidcommon/commerce/action/analytics/Analytics;", UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, "", UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, GraphQLAction.JSON_PROPERTY_EXTENSIONS, "", "", Key.EVENTS, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;)V", "getLinkName", "()Ljava/lang/String;", "getReferrerId", "getExtensions", "()Ljava/util/Map;", "getEvents", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Click extends Analytics {
        public static final int $stable = 8;
        private final String events;
        private final Map<String, Object> extensions;

        @NotNull
        private final String linkName;

        @NotNull
        private final String referrerId;

        public /* synthetic */ Click(String str, String str2, Map map, String str3, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i14 & 4) != 0 ? null : map, (i14 & 8) != 0 ? null : str3);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Click copy$default(Click click, String str, String str2, Map map, String str3, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = click.linkName;
            }
            if ((i14 & 2) != 0) {
                str2 = click.referrerId;
            }
            if ((i14 & 4) != 0) {
                map = click.extensions;
            }
            if ((i14 & 8) != 0) {
                str3 = click.events;
            }
            return click.copy(str, str2, map, str3);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getLinkName() {
            return this.linkName;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final String getReferrerId() {
            return this.referrerId;
        }

        public final Map<String, Object> component3() {
            return this.extensions;
        }

        /* renamed from: component4, reason: from getter */
        public final String getEvents() {
            return this.events;
        }

        @NotNull
        public final Click copy(@NotNull String linkName, @NotNull String referrerId, Map<String, ? extends Object> extensions, String events) {
            Intrinsics.checkNotNullParameter(linkName, "linkName");
            Intrinsics.checkNotNullParameter(referrerId, "referrerId");
            return new Click(linkName, referrerId, extensions, events);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Click)) {
                return false;
            }
            Click click = (Click) other;
            return Intrinsics.m123810e(this.linkName, click.linkName) && Intrinsics.m123810e(this.referrerId, click.referrerId) && Intrinsics.m123810e(this.extensions, click.extensions) && Intrinsics.m123810e(this.events, click.events);
        }

        public final String getEvents() {
            return this.events;
        }

        public final Map<String, Object> getExtensions() {
            return this.extensions;
        }

        @NotNull
        public final String getLinkName() {
            return this.linkName;
        }

        @NotNull
        public final String getReferrerId() {
            return this.referrerId;
        }

        public int hashCode() {
            int iHashCode = ((this.linkName.hashCode() * 31) + this.referrerId.hashCode()) * 31;
            Map<String, Object> map = this.extensions;
            int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
            String str = this.events;
            return iHashCode2 + (str != null ? str.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Click(linkName=" + this.linkName + ", referrerId=" + this.referrerId + ", extensions=" + this.extensions + ", events=" + this.events + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Click(@NotNull String linkName, @NotNull String referrerId, Map<String, ? extends Object> map, String str) {
            super(null);
            Intrinsics.checkNotNullParameter(linkName, "linkName");
            Intrinsics.checkNotNullParameter(referrerId, "referrerId");
            this.linkName = linkName;
            this.referrerId = referrerId;
            this.extensions = map;
            this.events = str;
        }
    }

    /* compiled from: Analytics.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0018\b\u0002\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u0019\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003JC\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0018\b\u0002\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR!\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\f¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/commerce/action/analytics/Analytics$Impression;", "Lcom/expedia/bookings/androidcommon/commerce/action/analytics/Analytics;", UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, "", UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, GraphQLAction.JSON_PROPERTY_EXTENSIONS, "", "", "adImpressionUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;)V", "getLinkName", "()Ljava/lang/String;", "getReferrerId", "getExtensions", "()Ljava/util/Map;", "getAdImpressionUrl", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Impression extends Analytics {
        public static final int $stable = 8;
        private final String adImpressionUrl;
        private final Map<String, Object> extensions;

        @NotNull
        private final String linkName;

        @NotNull
        private final String referrerId;

        public /* synthetic */ Impression(String str, String str2, Map map, String str3, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i14 & 4) != 0 ? null : map, (i14 & 8) != 0 ? null : str3);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Impression copy$default(Impression impression, String str, String str2, Map map, String str3, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = impression.linkName;
            }
            if ((i14 & 2) != 0) {
                str2 = impression.referrerId;
            }
            if ((i14 & 4) != 0) {
                map = impression.extensions;
            }
            if ((i14 & 8) != 0) {
                str3 = impression.adImpressionUrl;
            }
            return impression.copy(str, str2, map, str3);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getLinkName() {
            return this.linkName;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final String getReferrerId() {
            return this.referrerId;
        }

        public final Map<String, Object> component3() {
            return this.extensions;
        }

        /* renamed from: component4, reason: from getter */
        public final String getAdImpressionUrl() {
            return this.adImpressionUrl;
        }

        @NotNull
        public final Impression copy(@NotNull String linkName, @NotNull String referrerId, Map<String, ? extends Object> extensions, String adImpressionUrl) {
            Intrinsics.checkNotNullParameter(linkName, "linkName");
            Intrinsics.checkNotNullParameter(referrerId, "referrerId");
            return new Impression(linkName, referrerId, extensions, adImpressionUrl);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Impression)) {
                return false;
            }
            Impression impression = (Impression) other;
            return Intrinsics.m123810e(this.linkName, impression.linkName) && Intrinsics.m123810e(this.referrerId, impression.referrerId) && Intrinsics.m123810e(this.extensions, impression.extensions) && Intrinsics.m123810e(this.adImpressionUrl, impression.adImpressionUrl);
        }

        public final String getAdImpressionUrl() {
            return this.adImpressionUrl;
        }

        public final Map<String, Object> getExtensions() {
            return this.extensions;
        }

        @NotNull
        public final String getLinkName() {
            return this.linkName;
        }

        @NotNull
        public final String getReferrerId() {
            return this.referrerId;
        }

        public int hashCode() {
            int iHashCode = ((this.linkName.hashCode() * 31) + this.referrerId.hashCode()) * 31;
            Map<String, Object> map = this.extensions;
            int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
            String str = this.adImpressionUrl;
            return iHashCode2 + (str != null ? str.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Impression(linkName=" + this.linkName + ", referrerId=" + this.referrerId + ", extensions=" + this.extensions + ", adImpressionUrl=" + this.adImpressionUrl + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Impression(@NotNull String linkName, @NotNull String referrerId, Map<String, ? extends Object> map, String str) {
            super(null);
            Intrinsics.checkNotNullParameter(linkName, "linkName");
            Intrinsics.checkNotNullParameter(referrerId, "referrerId");
            this.linkName = linkName;
            this.referrerId = referrerId;
            this.extensions = map;
            this.adImpressionUrl = str;
        }
    }

    public /* synthetic */ Analytics(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private Analytics() {
    }

    /* compiled from: Analytics.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0018\b\u0002\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\u0019\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\bHÆ\u0003J@\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0018\b\u0002\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0006HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR!\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/commerce/action/analytics/Analytics$PageLoad;", "", "loadTimeInMillis", "", GraphQLAction.JSON_PROPERTY_EXTENSIONS, "", "", "searchTrackingData", "Lcom/expedia/bookings/androidcommon/commerce/action/analytics/SearchTrackingData;", "<init>", "(Ljava/lang/Long;Ljava/util/Map;Lcom/expedia/bookings/androidcommon/commerce/action/analytics/SearchTrackingData;)V", "getLoadTimeInMillis", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getExtensions", "()Ljava/util/Map;", "getSearchTrackingData", "()Lcom/expedia/bookings/androidcommon/commerce/action/analytics/SearchTrackingData;", "component1", "component2", "component3", "copy", "(Ljava/lang/Long;Ljava/util/Map;Lcom/expedia/bookings/androidcommon/commerce/action/analytics/SearchTrackingData;)Lcom/expedia/bookings/androidcommon/commerce/action/analytics/Analytics$PageLoad;", "equals", "", "other", "hashCode", "", "toString", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class PageLoad {
        public static final int $stable = 8;
        private final Map<String, Object> extensions;
        private final Long loadTimeInMillis;
        private final SearchTrackingData searchTrackingData;

        public PageLoad(Long l14, Map<String, ? extends Object> map, SearchTrackingData searchTrackingData) {
            this.loadTimeInMillis = l14;
            this.extensions = map;
            this.searchTrackingData = searchTrackingData;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ PageLoad copy$default(PageLoad pageLoad, Long l14, Map map, SearchTrackingData searchTrackingData, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                l14 = pageLoad.loadTimeInMillis;
            }
            if ((i14 & 2) != 0) {
                map = pageLoad.extensions;
            }
            if ((i14 & 4) != 0) {
                searchTrackingData = pageLoad.searchTrackingData;
            }
            return pageLoad.copy(l14, map, searchTrackingData);
        }

        /* renamed from: component1, reason: from getter */
        public final Long getLoadTimeInMillis() {
            return this.loadTimeInMillis;
        }

        public final Map<String, Object> component2() {
            return this.extensions;
        }

        /* renamed from: component3, reason: from getter */
        public final SearchTrackingData getSearchTrackingData() {
            return this.searchTrackingData;
        }

        @NotNull
        public final PageLoad copy(Long loadTimeInMillis, Map<String, ? extends Object> extensions, SearchTrackingData searchTrackingData) {
            return new PageLoad(loadTimeInMillis, extensions, searchTrackingData);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PageLoad)) {
                return false;
            }
            PageLoad pageLoad = (PageLoad) other;
            return Intrinsics.m123810e(this.loadTimeInMillis, pageLoad.loadTimeInMillis) && Intrinsics.m123810e(this.extensions, pageLoad.extensions) && Intrinsics.m123810e(this.searchTrackingData, pageLoad.searchTrackingData);
        }

        public final Map<String, Object> getExtensions() {
            return this.extensions;
        }

        public final Long getLoadTimeInMillis() {
            return this.loadTimeInMillis;
        }

        public final SearchTrackingData getSearchTrackingData() {
            return this.searchTrackingData;
        }

        public int hashCode() {
            Long l14 = this.loadTimeInMillis;
            int iHashCode = (l14 == null ? 0 : l14.hashCode()) * 31;
            Map<String, Object> map = this.extensions;
            int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
            SearchTrackingData searchTrackingData = this.searchTrackingData;
            return iHashCode2 + (searchTrackingData != null ? searchTrackingData.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "PageLoad(loadTimeInMillis=" + this.loadTimeInMillis + ", extensions=" + this.extensions + ", searchTrackingData=" + this.searchTrackingData + ")";
        }

        public /* synthetic */ PageLoad(Long l14, Map map, SearchTrackingData searchTrackingData, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(l14, (i14 & 2) != 0 ? null : map, (i14 & 4) != 0 ? null : searchTrackingData);
        }
    }
}

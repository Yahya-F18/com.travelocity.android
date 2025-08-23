package p479oj;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ClickstreamPayload;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
import java.util.List;
import ke.ClickstreamAnalyticsData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.pt0;
import md0.sn3;
import org.jetbrains.annotations.NotNull;
import re.IconFragment;

/* compiled from: LoyaltyRewardsActivityItems.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\"\b\u0087\b\u0018\u00002\u00020\u0001:\u0015+,-.)$\u001b '/01234\u001d567\"\u0019B=\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b\u0019\u0010&R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*¨\u00068"}, m122960d2 = {"Loj/v0;", "Lma/m0;", "", "Loj/v0$q;", "records", "Loj/v0$u;", "showMorePeek", "", "initialVisibleItems", "Loj/v0$t;", "showMoreAnalytics", "Loj/v0$s;", "showLessAnalytics", "<init>", "(Ljava/util/List;Loj/v0$u;Ljava/lang/Integer;Loj/v0$t;Loj/v0$s;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/util/List;", "b", "()Ljava/util/List;", "e", "Loj/v0$u;", "()Loj/v0$u;", PhoneLaunchActivity.TAG, "Ljava/lang/Integer;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/Integer;", "g", "Loj/v0$t;", "()Loj/v0$t;", "h", "Loj/v0$s;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Loj/v0$s;", "q", "u", "t", "s", "i", "p", "r", "k", "m", "o", "j", "l", "n", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: oj.v0, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class LoyaltyRewardsActivityItems implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Record> records;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final ShowMorePeek showMorePeek;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final Integer initialVisibleItems;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final ShowMoreAnalytics showMoreAnalytics;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final ShowLessAnalytics showLessAnalytics;

    /* compiled from: LoyaltyRewardsActivityItems.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Loj/v0$a;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "Lmd0/sn3;", "theme", "<init>", "(Ljava/lang/String;Lmd0/sn3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lmd0/sn3;", "()Lmd0/sn3;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oj.v0$a, reason: from toString */
    public static final /* data */ class AmountChanged {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final sn3 theme;

        public AmountChanged(@NotNull String text, sn3 sn3Var) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.text = text;
            this.theme = sn3Var;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* renamed from: b, reason: from getter */
        public final sn3 getTheme() {
            return this.theme;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AmountChanged)) {
                return false;
            }
            AmountChanged amountChanged = (AmountChanged) other;
            return Intrinsics.m123810e(this.text, amountChanged.text) && this.theme == amountChanged.theme;
        }

        public int hashCode() {
            int iHashCode = this.text.hashCode() * 31;
            sn3 sn3Var = this.theme;
            return iHashCode + (sn3Var == null ? 0 : sn3Var.hashCode());
        }

        @NotNull
        public String toString() {
            return "AmountChanged(text=" + this.text + ", theme=" + this.theme + ")";
        }
    }

    /* compiled from: LoyaltyRewardsActivityItems.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Loj/v0$b;", "", "", "__typename", "Lke/d;", "clickstreamAnalyticsData", "<init>", "(Ljava/lang/String;Lke/d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/d;", "()Lke/d;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oj.v0$b, reason: from toString */
    public static final /* data */ class CollapseAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClickstreamAnalyticsData clickstreamAnalyticsData;

        public CollapseAnalytics(@NotNull String __typename, @NotNull ClickstreamAnalyticsData clickstreamAnalyticsData) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clickstreamAnalyticsData, "clickstreamAnalyticsData");
            this.__typename = __typename;
            this.clickstreamAnalyticsData = clickstreamAnalyticsData;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClickstreamAnalyticsData getClickstreamAnalyticsData() {
            return this.clickstreamAnalyticsData;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CollapseAnalytics)) {
                return false;
            }
            CollapseAnalytics collapseAnalytics = (CollapseAnalytics) other;
            return Intrinsics.m123810e(this.__typename, collapseAnalytics.__typename) && Intrinsics.m123810e(this.clickstreamAnalyticsData, collapseAnalytics.clickstreamAnalyticsData);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clickstreamAnalyticsData.hashCode();
        }

        @NotNull
        public String toString() {
            return "CollapseAnalytics(__typename=" + this.__typename + ", clickstreamAnalyticsData=" + this.clickstreamAnalyticsData + ")";
        }
    }

    /* compiled from: LoyaltyRewardsActivityItems.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Loj/v0$c;", "", "", "__typename", "Loj/l;", "loyaltyBookingExpandoContent", "<init>", "(Ljava/lang/String;Loj/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Loj/l;", "()Loj/l;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oj.v0$c, reason: from toString */
    public static final /* data */ class Content {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final LoyaltyBookingExpandoContent loyaltyBookingExpandoContent;

        public Content(@NotNull String __typename, LoyaltyBookingExpandoContent loyaltyBookingExpandoContent) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.loyaltyBookingExpandoContent = loyaltyBookingExpandoContent;
        }

        /* renamed from: a, reason: from getter */
        public final LoyaltyBookingExpandoContent getLoyaltyBookingExpandoContent() {
            return this.loyaltyBookingExpandoContent;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Content)) {
                return false;
            }
            Content content = (Content) other;
            return Intrinsics.m123810e(this.__typename, content.__typename) && Intrinsics.m123810e(this.loyaltyBookingExpandoContent, content.loyaltyBookingExpandoContent);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            LoyaltyBookingExpandoContent loyaltyBookingExpandoContent = this.loyaltyBookingExpandoContent;
            return iHashCode + (loyaltyBookingExpandoContent == null ? 0 : loyaltyBookingExpandoContent.hashCode());
        }

        @NotNull
        public String toString() {
            return "Content(__typename=" + this.__typename + ", loyaltyBookingExpandoContent=" + this.loyaltyBookingExpandoContent + ")";
        }
    }

    /* compiled from: LoyaltyRewardsActivityItems.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Loj/v0$d;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "Lmd0/sn3;", "theme", "<init>", "(Ljava/lang/String;Lmd0/sn3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lmd0/sn3;", "()Lmd0/sn3;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oj.v0$d, reason: from toString */
    public static final /* data */ class Description {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final sn3 theme;

        public Description(@NotNull String text, sn3 sn3Var) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.text = text;
            this.theme = sn3Var;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* renamed from: b, reason: from getter */
        public final sn3 getTheme() {
            return this.theme;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Description)) {
                return false;
            }
            Description description = (Description) other;
            return Intrinsics.m123810e(this.text, description.text) && this.theme == description.theme;
        }

        public int hashCode() {
            int iHashCode = this.text.hashCode() * 31;
            sn3 sn3Var = this.theme;
            return iHashCode + (sn3Var == null ? 0 : sn3Var.hashCode());
        }

        @NotNull
        public String toString() {
            return "Description(text=" + this.text + ", theme=" + this.theme + ")";
        }
    }

    /* compiled from: LoyaltyRewardsActivityItems.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0015\u0010\u001aR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0018\u0010\u001dR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001e\u001a\u0004\b\u001b\u0010\u001f¨\u0006 "}, m122960d2 = {"Loj/v0$e;", "", "", "__typename", "Loj/v0$j;", "onIcon", "Loj/v0$l;", "onIllustration", "Loj/v0$n;", "onMark", "<init>", "(Ljava/lang/String;Loj/v0$j;Loj/v0$l;Loj/v0$n;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", "Loj/v0$j;", "()Loj/v0$j;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Loj/v0$l;", "()Loj/v0$l;", "Loj/v0$n;", "()Loj/v0$n;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oj.v0$e, reason: from toString */
    public static final /* data */ class DescriptionGraphic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final OnIcon1 onIcon;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final OnIllustration1 onIllustration;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final OnMark1 onMark;

        public DescriptionGraphic(@NotNull String __typename, OnIcon1 onIcon1, OnIllustration1 onIllustration1, OnMark1 onMark1) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.onIcon = onIcon1;
            this.onIllustration = onIllustration1;
            this.onMark = onMark1;
        }

        /* renamed from: a, reason: from getter */
        public final OnIcon1 getOnIcon() {
            return this.onIcon;
        }

        /* renamed from: b, reason: from getter */
        public final OnIllustration1 getOnIllustration() {
            return this.onIllustration;
        }

        /* renamed from: c, reason: from getter */
        public final OnMark1 getOnMark() {
            return this.onMark;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DescriptionGraphic)) {
                return false;
            }
            DescriptionGraphic descriptionGraphic = (DescriptionGraphic) other;
            return Intrinsics.m123810e(this.__typename, descriptionGraphic.__typename) && Intrinsics.m123810e(this.onIcon, descriptionGraphic.onIcon) && Intrinsics.m123810e(this.onIllustration, descriptionGraphic.onIllustration) && Intrinsics.m123810e(this.onMark, descriptionGraphic.onMark);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            OnIcon1 onIcon1 = this.onIcon;
            int iHashCode2 = (iHashCode + (onIcon1 == null ? 0 : onIcon1.hashCode())) * 31;
            OnIllustration1 onIllustration1 = this.onIllustration;
            int iHashCode3 = (iHashCode2 + (onIllustration1 == null ? 0 : onIllustration1.hashCode())) * 31;
            OnMark1 onMark1 = this.onMark;
            return iHashCode3 + (onMark1 != null ? onMark1.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "DescriptionGraphic(__typename=" + this.__typename + ", onIcon=" + this.onIcon + ", onIllustration=" + this.onIllustration + ", onMark=" + this.onMark + ")";
        }
    }

    /* compiled from: LoyaltyRewardsActivityItems.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Loj/v0$f;", "", "", "__typename", "Lke/d;", "clickstreamAnalyticsData", "<init>", "(Ljava/lang/String;Lke/d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/d;", "()Lke/d;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oj.v0$f, reason: from toString */
    public static final /* data */ class ExpandAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClickstreamAnalyticsData clickstreamAnalyticsData;

        public ExpandAnalytics(@NotNull String __typename, @NotNull ClickstreamAnalyticsData clickstreamAnalyticsData) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clickstreamAnalyticsData, "clickstreamAnalyticsData");
            this.__typename = __typename;
            this.clickstreamAnalyticsData = clickstreamAnalyticsData;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClickstreamAnalyticsData getClickstreamAnalyticsData() {
            return this.clickstreamAnalyticsData;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ExpandAnalytics)) {
                return false;
            }
            ExpandAnalytics expandAnalytics = (ExpandAnalytics) other;
            return Intrinsics.m123810e(this.__typename, expandAnalytics.__typename) && Intrinsics.m123810e(this.clickstreamAnalyticsData, expandAnalytics.clickstreamAnalyticsData);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clickstreamAnalyticsData.hashCode();
        }

        @NotNull
        public String toString() {
            return "ExpandAnalytics(__typename=" + this.__typename + ", clickstreamAnalyticsData=" + this.clickstreamAnalyticsData + ")";
        }
    }

    /* compiled from: LoyaltyRewardsActivityItems.kt */
    @Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001dR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010 R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b!\u0010#R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b$\u0010&¨\u0006'"}, m122960d2 = {"Loj/v0$g;", "", "Loj/v0$b;", "collapseAnalytics", "Loj/v0$f;", "expandAnalytics", "Loj/v0$h;", "expandoCard", "Loj/v0$i;", IconElement.JSON_PROPERTY_ICON, "Loj/v0$p;", "overview", "<init>", "(Loj/v0$b;Loj/v0$f;Loj/v0$h;Loj/v0$i;Loj/v0$p;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Loj/v0$b;", "()Loj/v0$b;", "b", "Loj/v0$f;", "()Loj/v0$f;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Loj/v0$h;", "()Loj/v0$h;", "d", "Loj/v0$i;", "()Loj/v0$i;", "e", "Loj/v0$p;", "()Loj/v0$p;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oj.v0$g, reason: from toString */
    public static final /* data */ class Expando {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final CollapseAnalytics collapseAnalytics;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final ExpandAnalytics expandAnalytics;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final ExpandoCard expandoCard;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final Icon icon;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final Overview overview;

        public Expando(CollapseAnalytics collapseAnalytics, ExpandAnalytics expandAnalytics, @NotNull ExpandoCard expandoCard, @NotNull Icon icon, Overview overview) {
            Intrinsics.checkNotNullParameter(expandoCard, "expandoCard");
            Intrinsics.checkNotNullParameter(icon, "icon");
            this.collapseAnalytics = collapseAnalytics;
            this.expandAnalytics = expandAnalytics;
            this.expandoCard = expandoCard;
            this.icon = icon;
            this.overview = overview;
        }

        /* renamed from: a, reason: from getter */
        public final CollapseAnalytics getCollapseAnalytics() {
            return this.collapseAnalytics;
        }

        /* renamed from: b, reason: from getter */
        public final ExpandAnalytics getExpandAnalytics() {
            return this.expandAnalytics;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final ExpandoCard getExpandoCard() {
            return this.expandoCard;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final Icon getIcon() {
            return this.icon;
        }

        /* renamed from: e, reason: from getter */
        public final Overview getOverview() {
            return this.overview;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Expando)) {
                return false;
            }
            Expando expando = (Expando) other;
            return Intrinsics.m123810e(this.collapseAnalytics, expando.collapseAnalytics) && Intrinsics.m123810e(this.expandAnalytics, expando.expandAnalytics) && Intrinsics.m123810e(this.expandoCard, expando.expandoCard) && Intrinsics.m123810e(this.icon, expando.icon) && Intrinsics.m123810e(this.overview, expando.overview);
        }

        public int hashCode() {
            CollapseAnalytics collapseAnalytics = this.collapseAnalytics;
            int iHashCode = (collapseAnalytics == null ? 0 : collapseAnalytics.hashCode()) * 31;
            ExpandAnalytics expandAnalytics = this.expandAnalytics;
            int iHashCode2 = (((((iHashCode + (expandAnalytics == null ? 0 : expandAnalytics.hashCode())) * 31) + this.expandoCard.hashCode()) * 31) + this.icon.hashCode()) * 31;
            Overview overview = this.overview;
            return iHashCode2 + (overview != null ? overview.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Expando(collapseAnalytics=" + this.collapseAnalytics + ", expandAnalytics=" + this.expandAnalytics + ", expandoCard=" + this.expandoCard + ", icon=" + this.icon + ", overview=" + this.overview + ")";
        }
    }

    /* compiled from: LoyaltyRewardsActivityItems.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u0019\u0010\rR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001a\u0010\rR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Loj/v0$h;", "", "", "collapsedLabel", "", "expanded", "expandedLabel", NotificationMessage.NOTIF_KEY_SUB_TITLE, "Lmd0/pt0;", "triggerPosition", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Lmd0/pt0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Z", "()Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", "Lmd0/pt0;", "()Lmd0/pt0;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oj.v0$h, reason: from toString */
    public static final /* data */ class ExpandoCard {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String collapsedLabel;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean expanded;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String expandedLabel;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final String subtitle;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final pt0 triggerPosition;

        public ExpandoCard(@NotNull String collapsedLabel, boolean z14, @NotNull String expandedLabel, String str, pt0 pt0Var) {
            Intrinsics.checkNotNullParameter(collapsedLabel, "collapsedLabel");
            Intrinsics.checkNotNullParameter(expandedLabel, "expandedLabel");
            this.collapsedLabel = collapsedLabel;
            this.expanded = z14;
            this.expandedLabel = expandedLabel;
            this.subtitle = str;
            this.triggerPosition = pt0Var;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getCollapsedLabel() {
            return this.collapsedLabel;
        }

        /* renamed from: b, reason: from getter */
        public final boolean getExpanded() {
            return this.expanded;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getExpandedLabel() {
            return this.expandedLabel;
        }

        /* renamed from: d, reason: from getter */
        public final String getSubtitle() {
            return this.subtitle;
        }

        /* renamed from: e, reason: from getter */
        public final pt0 getTriggerPosition() {
            return this.triggerPosition;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ExpandoCard)) {
                return false;
            }
            ExpandoCard expandoCard = (ExpandoCard) other;
            return Intrinsics.m123810e(this.collapsedLabel, expandoCard.collapsedLabel) && this.expanded == expandoCard.expanded && Intrinsics.m123810e(this.expandedLabel, expandoCard.expandedLabel) && Intrinsics.m123810e(this.subtitle, expandoCard.subtitle) && this.triggerPosition == expandoCard.triggerPosition;
        }

        public int hashCode() {
            int iHashCode = ((((this.collapsedLabel.hashCode() * 31) + Boolean.hashCode(this.expanded)) * 31) + this.expandedLabel.hashCode()) * 31;
            String str = this.subtitle;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            pt0 pt0Var = this.triggerPosition;
            return iHashCode2 + (pt0Var != null ? pt0Var.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ExpandoCard(collapsedLabel=" + this.collapsedLabel + ", expanded=" + this.expanded + ", expandedLabel=" + this.expandedLabel + ", subtitle=" + this.subtitle + ", triggerPosition=" + this.triggerPosition + ")";
        }
    }

    /* compiled from: LoyaltyRewardsActivityItems.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Loj/v0$i;", "", "", "__typename", "Lre/kx;", "iconFragment", "<init>", "(Ljava/lang/String;Lre/kx;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/kx;", "()Lre/kx;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oj.v0$i, reason: from toString */
    public static final /* data */ class Icon {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final IconFragment iconFragment;

        public Icon(@NotNull String __typename, @NotNull IconFragment iconFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(iconFragment, "iconFragment");
            this.__typename = __typename;
            this.iconFragment = iconFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final IconFragment getIconFragment() {
            return this.iconFragment;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Icon)) {
                return false;
            }
            Icon icon = (Icon) other;
            return Intrinsics.m123810e(this.__typename, icon.__typename) && Intrinsics.m123810e(this.iconFragment, icon.iconFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.iconFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Icon(__typename=" + this.__typename + ", iconFragment=" + this.iconFragment + ")";
        }
    }

    /* compiled from: LoyaltyRewardsActivityItems.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Loj/v0$j;", "", "", "__typename", "Lre/kx;", "iconFragment", "<init>", "(Ljava/lang/String;Lre/kx;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/kx;", "()Lre/kx;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oj.v0$j, reason: from toString */
    public static final /* data */ class OnIcon1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final IconFragment iconFragment;

        public OnIcon1(@NotNull String __typename, @NotNull IconFragment iconFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(iconFragment, "iconFragment");
            this.__typename = __typename;
            this.iconFragment = iconFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final IconFragment getIconFragment() {
            return this.iconFragment;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnIcon1)) {
                return false;
            }
            OnIcon1 onIcon1 = (OnIcon1) other;
            return Intrinsics.m123810e(this.__typename, onIcon1.__typename) && Intrinsics.m123810e(this.iconFragment, onIcon1.iconFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.iconFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnIcon1(__typename=" + this.__typename + ", iconFragment=" + this.iconFragment + ")";
        }
    }

    /* compiled from: LoyaltyRewardsActivityItems.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Loj/v0$k;", "", "", "__typename", "Lre/kx;", "iconFragment", "<init>", "(Ljava/lang/String;Lre/kx;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/kx;", "()Lre/kx;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oj.v0$k, reason: from toString */
    public static final /* data */ class OnIcon {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final IconFragment iconFragment;

        public OnIcon(@NotNull String __typename, @NotNull IconFragment iconFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(iconFragment, "iconFragment");
            this.__typename = __typename;
            this.iconFragment = iconFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final IconFragment getIconFragment() {
            return this.iconFragment;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnIcon)) {
                return false;
            }
            OnIcon onIcon = (OnIcon) other;
            return Intrinsics.m123810e(this.__typename, onIcon.__typename) && Intrinsics.m123810e(this.iconFragment, onIcon.iconFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.iconFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnIcon(__typename=" + this.__typename + ", iconFragment=" + this.iconFragment + ")";
        }
    }

    /* compiled from: LoyaltyRewardsActivityItems.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0014\u0010\t¨\u0006\u0015"}, m122960d2 = {"Loj/v0$l;", "", "", "description", "id", "url", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oj.v0$l, reason: from toString */
    public static final /* data */ class OnIllustration1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String description;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String id;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String url;

        public OnIllustration1(@NotNull String description, @NotNull String id4, @NotNull String url) {
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(id4, "id");
            Intrinsics.checkNotNullParameter(url, "url");
            this.description = description;
            this.id = id4;
            this.url = url;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getId() {
            return this.id;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnIllustration1)) {
                return false;
            }
            OnIllustration1 onIllustration1 = (OnIllustration1) other;
            return Intrinsics.m123810e(this.description, onIllustration1.description) && Intrinsics.m123810e(this.id, onIllustration1.id) && Intrinsics.m123810e(this.url, onIllustration1.url);
        }

        public int hashCode() {
            return (((this.description.hashCode() * 31) + this.id.hashCode()) * 31) + this.url.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnIllustration1(description=" + this.description + ", id=" + this.id + ", url=" + this.url + ")";
        }
    }

    /* compiled from: LoyaltyRewardsActivityItems.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0014\u0010\t¨\u0006\u0015"}, m122960d2 = {"Loj/v0$m;", "", "", "description", "id", "url", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oj.v0$m, reason: from toString */
    public static final /* data */ class OnIllustration {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String description;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String id;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String url;

        public OnIllustration(@NotNull String description, @NotNull String id4, @NotNull String url) {
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(id4, "id");
            Intrinsics.checkNotNullParameter(url, "url");
            this.description = description;
            this.id = id4;
            this.url = url;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getId() {
            return this.id;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnIllustration)) {
                return false;
            }
            OnIllustration onIllustration = (OnIllustration) other;
            return Intrinsics.m123810e(this.description, onIllustration.description) && Intrinsics.m123810e(this.id, onIllustration.id) && Intrinsics.m123810e(this.url, onIllustration.url);
        }

        public int hashCode() {
            return (((this.description.hashCode() * 31) + this.id.hashCode()) * 31) + this.url.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnIllustration(description=" + this.description + ", id=" + this.id + ", url=" + this.url + ")";
        }
    }

    /* compiled from: LoyaltyRewardsActivityItems.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0014\u0010\t¨\u0006\u0015"}, m122960d2 = {"Loj/v0$n;", "", "", "description", "id", "token", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oj.v0$n, reason: from toString */
    public static final /* data */ class OnMark1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String description;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String id;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String token;

        public OnMark1(@NotNull String description, @NotNull String id4, @NotNull String token) {
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(id4, "id");
            Intrinsics.checkNotNullParameter(token, "token");
            this.description = description;
            this.id = id4;
            this.token = token;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getId() {
            return this.id;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getToken() {
            return this.token;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnMark1)) {
                return false;
            }
            OnMark1 onMark1 = (OnMark1) other;
            return Intrinsics.m123810e(this.description, onMark1.description) && Intrinsics.m123810e(this.id, onMark1.id) && Intrinsics.m123810e(this.token, onMark1.token);
        }

        public int hashCode() {
            return (((this.description.hashCode() * 31) + this.id.hashCode()) * 31) + this.token.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnMark1(description=" + this.description + ", id=" + this.id + ", token=" + this.token + ")";
        }
    }

    /* compiled from: LoyaltyRewardsActivityItems.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0014\u0010\t¨\u0006\u0015"}, m122960d2 = {"Loj/v0$o;", "", "", "description", "id", "token", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oj.v0$o, reason: from toString */
    public static final /* data */ class OnMark {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String description;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String id;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String token;

        public OnMark(@NotNull String description, @NotNull String id4, @NotNull String token) {
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(id4, "id");
            Intrinsics.checkNotNullParameter(token, "token");
            this.description = description;
            this.id = id4;
            this.token = token;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getId() {
            return this.id;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getToken() {
            return this.token;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnMark)) {
                return false;
            }
            OnMark onMark = (OnMark) other;
            return Intrinsics.m123810e(this.description, onMark.description) && Intrinsics.m123810e(this.id, onMark.id) && Intrinsics.m123810e(this.token, onMark.token);
        }

        public int hashCode() {
            return (((this.description.hashCode() * 31) + this.id.hashCode()) * 31) + this.token.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnMark(description=" + this.description + ", id=" + this.id + ", token=" + this.token + ")";
        }
    }

    /* compiled from: LoyaltyRewardsActivityItems.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001e\u001a\u0004\b\u0016\u0010\u001fR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0018\u0010 \u001a\u0004\b\u001a\u0010!¨\u0006\""}, m122960d2 = {"Loj/v0$p;", "", "Loj/v0$r;", "rewardsProgramGraphic", "Loj/v0$e;", "descriptionGraphic", "Loj/v0$a;", "amountChanged", "Loj/v0$d;", "description", "<init>", "(Loj/v0$r;Loj/v0$e;Loj/v0$a;Loj/v0$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Loj/v0$r;", "d", "()Loj/v0$r;", "b", "Loj/v0$e;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Loj/v0$e;", "Loj/v0$a;", "()Loj/v0$a;", "Loj/v0$d;", "()Loj/v0$d;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oj.v0$p, reason: from toString */
    public static final /* data */ class Overview {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final RewardsProgramGraphic rewardsProgramGraphic;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final DescriptionGraphic descriptionGraphic;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final AmountChanged amountChanged;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final Description description;

        public Overview(RewardsProgramGraphic rewardsProgramGraphic, DescriptionGraphic descriptionGraphic, @NotNull AmountChanged amountChanged, Description description) {
            Intrinsics.checkNotNullParameter(amountChanged, "amountChanged");
            this.rewardsProgramGraphic = rewardsProgramGraphic;
            this.descriptionGraphic = descriptionGraphic;
            this.amountChanged = amountChanged;
            this.description = description;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AmountChanged getAmountChanged() {
            return this.amountChanged;
        }

        /* renamed from: b, reason: from getter */
        public final Description getDescription() {
            return this.description;
        }

        /* renamed from: c, reason: from getter */
        public final DescriptionGraphic getDescriptionGraphic() {
            return this.descriptionGraphic;
        }

        /* renamed from: d, reason: from getter */
        public final RewardsProgramGraphic getRewardsProgramGraphic() {
            return this.rewardsProgramGraphic;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Overview)) {
                return false;
            }
            Overview overview = (Overview) other;
            return Intrinsics.m123810e(this.rewardsProgramGraphic, overview.rewardsProgramGraphic) && Intrinsics.m123810e(this.descriptionGraphic, overview.descriptionGraphic) && Intrinsics.m123810e(this.amountChanged, overview.amountChanged) && Intrinsics.m123810e(this.description, overview.description);
        }

        public int hashCode() {
            RewardsProgramGraphic rewardsProgramGraphic = this.rewardsProgramGraphic;
            int iHashCode = (rewardsProgramGraphic == null ? 0 : rewardsProgramGraphic.hashCode()) * 31;
            DescriptionGraphic descriptionGraphic = this.descriptionGraphic;
            int iHashCode2 = (((iHashCode + (descriptionGraphic == null ? 0 : descriptionGraphic.hashCode())) * 31) + this.amountChanged.hashCode()) * 31;
            Description description = this.description;
            return iHashCode2 + (description != null ? description.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Overview(rewardsProgramGraphic=" + this.rewardsProgramGraphic + ", descriptionGraphic=" + this.descriptionGraphic + ", amountChanged=" + this.amountChanged + ", description=" + this.description + ")";
        }
    }

    /* compiled from: LoyaltyRewardsActivityItems.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Loj/v0$q;", "", "Loj/v0$c;", "content", "Loj/v0$g;", "expando", "<init>", "(Loj/v0$c;Loj/v0$g;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Loj/v0$c;", "()Loj/v0$c;", "b", "Loj/v0$g;", "()Loj/v0$g;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oj.v0$q, reason: from toString */
    public static final /* data */ class Record {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Content content;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Expando expando;

        public Record(@NotNull Content content, @NotNull Expando expando) {
            Intrinsics.checkNotNullParameter(content, "content");
            Intrinsics.checkNotNullParameter(expando, "expando");
            this.content = content;
            this.expando = expando;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Content getContent() {
            return this.content;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final Expando getExpando() {
            return this.expando;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Record)) {
                return false;
            }
            Record record = (Record) other;
            return Intrinsics.m123810e(this.content, record.content) && Intrinsics.m123810e(this.expando, record.expando);
        }

        public int hashCode() {
            return (this.content.hashCode() * 31) + this.expando.hashCode();
        }

        @NotNull
        public String toString() {
            return "Record(content=" + this.content + ", expando=" + this.expando + ")";
        }
    }

    /* compiled from: LoyaltyRewardsActivityItems.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0015\u0010\u001aR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0018\u0010\u001dR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001e\u001a\u0004\b\u001b\u0010\u001f¨\u0006 "}, m122960d2 = {"Loj/v0$r;", "", "", "__typename", "Loj/v0$k;", "onIcon", "Loj/v0$m;", "onIllustration", "Loj/v0$o;", "onMark", "<init>", "(Ljava/lang/String;Loj/v0$k;Loj/v0$m;Loj/v0$o;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", "Loj/v0$k;", "()Loj/v0$k;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Loj/v0$m;", "()Loj/v0$m;", "Loj/v0$o;", "()Loj/v0$o;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oj.v0$r, reason: from toString */
    public static final /* data */ class RewardsProgramGraphic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final OnIcon onIcon;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final OnIllustration onIllustration;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final OnMark onMark;

        public RewardsProgramGraphic(@NotNull String __typename, OnIcon onIcon, OnIllustration onIllustration, OnMark onMark) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.onIcon = onIcon;
            this.onIllustration = onIllustration;
            this.onMark = onMark;
        }

        /* renamed from: a, reason: from getter */
        public final OnIcon getOnIcon() {
            return this.onIcon;
        }

        /* renamed from: b, reason: from getter */
        public final OnIllustration getOnIllustration() {
            return this.onIllustration;
        }

        /* renamed from: c, reason: from getter */
        public final OnMark getOnMark() {
            return this.onMark;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RewardsProgramGraphic)) {
                return false;
            }
            RewardsProgramGraphic rewardsProgramGraphic = (RewardsProgramGraphic) other;
            return Intrinsics.m123810e(this.__typename, rewardsProgramGraphic.__typename) && Intrinsics.m123810e(this.onIcon, rewardsProgramGraphic.onIcon) && Intrinsics.m123810e(this.onIllustration, rewardsProgramGraphic.onIllustration) && Intrinsics.m123810e(this.onMark, rewardsProgramGraphic.onMark);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            OnIcon onIcon = this.onIcon;
            int iHashCode2 = (iHashCode + (onIcon == null ? 0 : onIcon.hashCode())) * 31;
            OnIllustration onIllustration = this.onIllustration;
            int iHashCode3 = (iHashCode2 + (onIllustration == null ? 0 : onIllustration.hashCode())) * 31;
            OnMark onMark = this.onMark;
            return iHashCode3 + (onMark != null ? onMark.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "RewardsProgramGraphic(__typename=" + this.__typename + ", onIcon=" + this.onIcon + ", onIllustration=" + this.onIllustration + ", onMark=" + this.onMark + ")";
        }
    }

    /* compiled from: LoyaltyRewardsActivityItems.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0012\u0010\nR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0015\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0016\u0010\n¨\u0006\u0017"}, m122960d2 = {"Loj/v0$s;", "", "", "__typename", "eventName", ClickstreamPayload.JSON_PROPERTY_EVENT_VERSION, "payload", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oj.v0$s, reason: from toString */
    public static final /* data */ class ShowLessAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String eventName;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String eventVersion;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final String payload;

        public ShowLessAnalytics(@NotNull String __typename, String str, String str2, @NotNull String payload) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(payload, "payload");
            this.__typename = __typename;
            this.eventName = str;
            this.eventVersion = str2;
            this.payload = payload;
        }

        /* renamed from: a, reason: from getter */
        public final String getEventName() {
            return this.eventName;
        }

        /* renamed from: b, reason: from getter */
        public final String getEventVersion() {
            return this.eventVersion;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getPayload() {
            return this.payload;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ShowLessAnalytics)) {
                return false;
            }
            ShowLessAnalytics showLessAnalytics = (ShowLessAnalytics) other;
            return Intrinsics.m123810e(this.__typename, showLessAnalytics.__typename) && Intrinsics.m123810e(this.eventName, showLessAnalytics.eventName) && Intrinsics.m123810e(this.eventVersion, showLessAnalytics.eventVersion) && Intrinsics.m123810e(this.payload, showLessAnalytics.payload);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            String str = this.eventName;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.eventVersion;
            return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.payload.hashCode();
        }

        @NotNull
        public String toString() {
            return "ShowLessAnalytics(__typename=" + this.__typename + ", eventName=" + this.eventName + ", eventVersion=" + this.eventVersion + ", payload=" + this.payload + ")";
        }
    }

    /* compiled from: LoyaltyRewardsActivityItems.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0012\u0010\nR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0015\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0016\u0010\n¨\u0006\u0017"}, m122960d2 = {"Loj/v0$t;", "", "", "__typename", "eventName", ClickstreamPayload.JSON_PROPERTY_EVENT_VERSION, "payload", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oj.v0$t, reason: from toString */
    public static final /* data */ class ShowMoreAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String eventName;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String eventVersion;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final String payload;

        public ShowMoreAnalytics(@NotNull String __typename, String str, String str2, @NotNull String payload) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(payload, "payload");
            this.__typename = __typename;
            this.eventName = str;
            this.eventVersion = str2;
            this.payload = payload;
        }

        /* renamed from: a, reason: from getter */
        public final String getEventName() {
            return this.eventName;
        }

        /* renamed from: b, reason: from getter */
        public final String getEventVersion() {
            return this.eventVersion;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getPayload() {
            return this.payload;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ShowMoreAnalytics)) {
                return false;
            }
            ShowMoreAnalytics showMoreAnalytics = (ShowMoreAnalytics) other;
            return Intrinsics.m123810e(this.__typename, showMoreAnalytics.__typename) && Intrinsics.m123810e(this.eventName, showMoreAnalytics.eventName) && Intrinsics.m123810e(this.eventVersion, showMoreAnalytics.eventVersion) && Intrinsics.m123810e(this.payload, showMoreAnalytics.payload);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            String str = this.eventName;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.eventVersion;
            return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.payload.hashCode();
        }

        @NotNull
        public String toString() {
            return "ShowMoreAnalytics(__typename=" + this.__typename + ", eventName=" + this.eventName + ", eventVersion=" + this.eventVersion + ", payload=" + this.payload + ")";
        }
    }

    /* compiled from: LoyaltyRewardsActivityItems.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Loj/v0$u;", "", "", "__typename", "Loj/t0;", "loyaltyRewardsActivityExpandoPeekFragment", "<init>", "(Ljava/lang/String;Loj/t0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Loj/t0;", "()Loj/t0;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oj.v0$u, reason: from toString */
    public static final /* data */ class ShowMorePeek {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LoyaltyRewardsActivityExpandoPeekFragment loyaltyRewardsActivityExpandoPeekFragment;

        public ShowMorePeek(@NotNull String __typename, @NotNull LoyaltyRewardsActivityExpandoPeekFragment loyaltyRewardsActivityExpandoPeekFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(loyaltyRewardsActivityExpandoPeekFragment, "loyaltyRewardsActivityExpandoPeekFragment");
            this.__typename = __typename;
            this.loyaltyRewardsActivityExpandoPeekFragment = loyaltyRewardsActivityExpandoPeekFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LoyaltyRewardsActivityExpandoPeekFragment getLoyaltyRewardsActivityExpandoPeekFragment() {
            return this.loyaltyRewardsActivityExpandoPeekFragment;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ShowMorePeek)) {
                return false;
            }
            ShowMorePeek showMorePeek = (ShowMorePeek) other;
            return Intrinsics.m123810e(this.__typename, showMorePeek.__typename) && Intrinsics.m123810e(this.loyaltyRewardsActivityExpandoPeekFragment, showMorePeek.loyaltyRewardsActivityExpandoPeekFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.loyaltyRewardsActivityExpandoPeekFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "ShowMorePeek(__typename=" + this.__typename + ", loyaltyRewardsActivityExpandoPeekFragment=" + this.loyaltyRewardsActivityExpandoPeekFragment + ")";
        }
    }

    public LoyaltyRewardsActivityItems(@NotNull List<Record> records, ShowMorePeek showMorePeek, Integer num, ShowMoreAnalytics showMoreAnalytics, ShowLessAnalytics showLessAnalytics) {
        Intrinsics.checkNotNullParameter(records, "records");
        this.records = records;
        this.showMorePeek = showMorePeek;
        this.initialVisibleItems = num;
        this.showMoreAnalytics = showMoreAnalytics;
        this.showLessAnalytics = showLessAnalytics;
    }

    /* renamed from: a, reason: from getter */
    public final Integer getInitialVisibleItems() {
        return this.initialVisibleItems;
    }

    @NotNull
    /* renamed from: b */
    public final List<Record> m180659b() {
        return this.records;
    }

    /* renamed from: c, reason: from getter */
    public final ShowLessAnalytics getShowLessAnalytics() {
        return this.showLessAnalytics;
    }

    /* renamed from: d, reason: from getter */
    public final ShowMoreAnalytics getShowMoreAnalytics() {
        return this.showMoreAnalytics;
    }

    /* renamed from: e, reason: from getter */
    public final ShowMorePeek getShowMorePeek() {
        return this.showMorePeek;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LoyaltyRewardsActivityItems)) {
            return false;
        }
        LoyaltyRewardsActivityItems loyaltyRewardsActivityItems = (LoyaltyRewardsActivityItems) other;
        return Intrinsics.m123810e(this.records, loyaltyRewardsActivityItems.records) && Intrinsics.m123810e(this.showMorePeek, loyaltyRewardsActivityItems.showMorePeek) && Intrinsics.m123810e(this.initialVisibleItems, loyaltyRewardsActivityItems.initialVisibleItems) && Intrinsics.m123810e(this.showMoreAnalytics, loyaltyRewardsActivityItems.showMoreAnalytics) && Intrinsics.m123810e(this.showLessAnalytics, loyaltyRewardsActivityItems.showLessAnalytics);
    }

    public int hashCode() {
        int iHashCode = this.records.hashCode() * 31;
        ShowMorePeek showMorePeek = this.showMorePeek;
        int iHashCode2 = (iHashCode + (showMorePeek == null ? 0 : showMorePeek.hashCode())) * 31;
        Integer num = this.initialVisibleItems;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        ShowMoreAnalytics showMoreAnalytics = this.showMoreAnalytics;
        int iHashCode4 = (iHashCode3 + (showMoreAnalytics == null ? 0 : showMoreAnalytics.hashCode())) * 31;
        ShowLessAnalytics showLessAnalytics = this.showLessAnalytics;
        return iHashCode4 + (showLessAnalytics != null ? showLessAnalytics.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "LoyaltyRewardsActivityItems(records=" + this.records + ", showMorePeek=" + this.showMorePeek + ", initialVisibleItems=" + this.initialVisibleItems + ", showMoreAnalytics=" + this.showMoreAnalytics + ", showLessAnalytics=" + this.showLessAnalytics + ")";
    }
}

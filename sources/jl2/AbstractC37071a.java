package jl2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsStandardBadge;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import wx1.DealPriceSection;
import wx1.DealsClickStreamEvent;

/* compiled from: InsightCardContent.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u000e\nB3\b\u0004\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u000b\u001a\u0004\b\u0013\u0010\rR\u001a\u0010\u0007\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u000b\u001a\u0004\b\u0015\u0010\r\u0082\u0001\u0002\u0016\u0017¨\u0006\u0018"}, m122960d2 = {"Ljl2/a;", "", "", "primary", "", "secondaries", "subscriptionId", Constants.HOTEL_FILTER_ACCESSIBILITY, "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getPrimary", "()Ljava/lang/String;", "b", "Ljava/util/List;", "getSecondaries", "()Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getSubscriptionId", "d", "getAccessibility", "Ljl2/a$a;", "Ljl2/a$b;", "pricing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jl2.a */
/* loaded from: classes2.dex */
public abstract class AbstractC37071a {

    /* renamed from: a, reason: from kotlin metadata */
    public final String primary;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final List<String> secondaries;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final String subscriptionId;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String accessibility;

    /* compiled from: InsightCardContent.kt */
    @Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u001e\b\u0087\b\u0018\u00002\u00020\u0001B\u007f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0004\u0012\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0004\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\n2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u0017R \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u001a\u0010\u0006\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b!\u0010 \u001a\u0004\b&\u0010\u0017R\u001a\u0010\u0007\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b'\u0010 \u001a\u0004\b(\u0010\u0017R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b$\u0010)\u001a\u0004\b*\u0010+R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b,\u0010.R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b&\u0010/\u001a\u0004\b\"\u00100R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b\u001f\u00103R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00048\u0006¢\u0006\f\n\u0004\b4\u0010#\u001a\u0004\b5\u0010%R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00048\u0006¢\u0006\f\n\u0004\b6\u0010#\u001a\u0004\b7\u0010%R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b8\u0010 \u001a\u0004\b'\u0010\u0017¨\u00069"}, m122960d2 = {"Ljl2/a$a;", "Ljl2/a;", "", "primary", "", "secondaries", "subscriptionId", Constants.HOTEL_FILTER_ACCESSIBILITY, "Lge/r7;", "dealsBadge", "", "showNotification", "Lwx1/b;", "priceSection", "Lwx1/f;", "displayEgcsAnalytics", "clickEgcsAnalytics", "Lke/l;", "clickAnalytics", "redirectionUrl", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lge/r7;ZLwx1/b;Lwx1/f;Ljava/util/List;Ljava/util/List;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "e", "Ljava/lang/String;", "g", PhoneLaunchActivity.TAG, "Ljava/util/List;", "i", "()Ljava/util/List;", "k", "h", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lge/r7;", "d", "()Lge/r7;", "j", "Z", "()Z", "Lwx1/b;", "()Lwx1/b;", "l", "Lwx1/f;", "()Lwx1/f;", "m", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "n", "b", "o", "pricing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jl2.a$a, reason: from toString */
    public static final /* data */ class DealsInsightsCardContent extends AbstractC37071a {

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final String primary;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<String> secondaries;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        @NotNull
        public final String subscriptionId;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        @NotNull
        public final String accessibility;

        /* renamed from: i, reason: from kotlin metadata and from toString */
        public final EgdsStandardBadge dealsBadge;

        /* renamed from: j, reason: from kotlin metadata and from toString */
        public final boolean showNotification;

        /* renamed from: k, reason: from kotlin metadata and from toString */
        @NotNull
        public final DealPriceSection priceSection;

        /* renamed from: l, reason: from kotlin metadata and from toString */
        @NotNull
        public final DealsClickStreamEvent displayEgcsAnalytics;

        /* renamed from: m, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<DealsClickStreamEvent> clickEgcsAnalytics;

        /* renamed from: n, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<ClientSideAnalytics> clickAnalytics;

        /* renamed from: o, reason: from kotlin metadata and from toString */
        public final String redirectionUrl;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DealsInsightsCardContent(String str, @NotNull List<String> secondaries, @NotNull String subscriptionId, @NotNull String accessibility, EgdsStandardBadge egdsStandardBadge, boolean z14, @NotNull DealPriceSection priceSection, @NotNull DealsClickStreamEvent displayEgcsAnalytics, @NotNull List<DealsClickStreamEvent> clickEgcsAnalytics, @NotNull List<ClientSideAnalytics> clickAnalytics, String str2) {
            super(str, secondaries, subscriptionId, accessibility, null);
            Intrinsics.checkNotNullParameter(secondaries, "secondaries");
            Intrinsics.checkNotNullParameter(subscriptionId, "subscriptionId");
            Intrinsics.checkNotNullParameter(accessibility, "accessibility");
            Intrinsics.checkNotNullParameter(priceSection, "priceSection");
            Intrinsics.checkNotNullParameter(displayEgcsAnalytics, "displayEgcsAnalytics");
            Intrinsics.checkNotNullParameter(clickEgcsAnalytics, "clickEgcsAnalytics");
            Intrinsics.checkNotNullParameter(clickAnalytics, "clickAnalytics");
            this.primary = str;
            this.secondaries = secondaries;
            this.subscriptionId = subscriptionId;
            this.accessibility = accessibility;
            this.dealsBadge = egdsStandardBadge;
            this.showNotification = z14;
            this.priceSection = priceSection;
            this.displayEgcsAnalytics = displayEgcsAnalytics;
            this.clickEgcsAnalytics = clickEgcsAnalytics;
            this.clickAnalytics = clickAnalytics;
            this.redirectionUrl = str2;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public String getAccessibility() {
            return this.accessibility;
        }

        @NotNull
        /* renamed from: b */
        public final List<ClientSideAnalytics> m110904b() {
            return this.clickAnalytics;
        }

        @NotNull
        /* renamed from: c */
        public final List<DealsClickStreamEvent> m110905c() {
            return this.clickEgcsAnalytics;
        }

        /* renamed from: d, reason: from getter */
        public final EgdsStandardBadge getDealsBadge() {
            return this.dealsBadge;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final DealsClickStreamEvent getDisplayEgcsAnalytics() {
            return this.displayEgcsAnalytics;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DealsInsightsCardContent)) {
                return false;
            }
            DealsInsightsCardContent dealsInsightsCardContent = (DealsInsightsCardContent) other;
            return Intrinsics.m123810e(this.primary, dealsInsightsCardContent.primary) && Intrinsics.m123810e(this.secondaries, dealsInsightsCardContent.secondaries) && Intrinsics.m123810e(this.subscriptionId, dealsInsightsCardContent.subscriptionId) && Intrinsics.m123810e(this.accessibility, dealsInsightsCardContent.accessibility) && Intrinsics.m123810e(this.dealsBadge, dealsInsightsCardContent.dealsBadge) && this.showNotification == dealsInsightsCardContent.showNotification && Intrinsics.m123810e(this.priceSection, dealsInsightsCardContent.priceSection) && Intrinsics.m123810e(this.displayEgcsAnalytics, dealsInsightsCardContent.displayEgcsAnalytics) && Intrinsics.m123810e(this.clickEgcsAnalytics, dealsInsightsCardContent.clickEgcsAnalytics) && Intrinsics.m123810e(this.clickAnalytics, dealsInsightsCardContent.clickAnalytics) && Intrinsics.m123810e(this.redirectionUrl, dealsInsightsCardContent.redirectionUrl);
        }

        @NotNull
        /* renamed from: f, reason: from getter */
        public final DealPriceSection getPriceSection() {
            return this.priceSection;
        }

        /* renamed from: g, reason: from getter */
        public String getPrimary() {
            return this.primary;
        }

        /* renamed from: h, reason: from getter */
        public final String getRedirectionUrl() {
            return this.redirectionUrl;
        }

        public int hashCode() {
            String str = this.primary;
            int iHashCode = (((((((str == null ? 0 : str.hashCode()) * 31) + this.secondaries.hashCode()) * 31) + this.subscriptionId.hashCode()) * 31) + this.accessibility.hashCode()) * 31;
            EgdsStandardBadge egdsStandardBadge = this.dealsBadge;
            int iHashCode2 = (((((((((((iHashCode + (egdsStandardBadge == null ? 0 : egdsStandardBadge.hashCode())) * 31) + Boolean.hashCode(this.showNotification)) * 31) + this.priceSection.hashCode()) * 31) + this.displayEgcsAnalytics.hashCode()) * 31) + this.clickEgcsAnalytics.hashCode()) * 31) + this.clickAnalytics.hashCode()) * 31;
            String str2 = this.redirectionUrl;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        /* renamed from: i */
        public List<String> m110911i() {
            return this.secondaries;
        }

        /* renamed from: j, reason: from getter */
        public final boolean getShowNotification() {
            return this.showNotification;
        }

        @NotNull
        /* renamed from: k, reason: from getter */
        public String getSubscriptionId() {
            return this.subscriptionId;
        }

        @NotNull
        public String toString() {
            return "DealsInsightsCardContent(primary=" + this.primary + ", secondaries=" + this.secondaries + ", subscriptionId=" + this.subscriptionId + ", accessibility=" + this.accessibility + ", dealsBadge=" + this.dealsBadge + ", showNotification=" + this.showNotification + ", priceSection=" + this.priceSection + ", displayEgcsAnalytics=" + this.displayEgcsAnalytics + ", clickEgcsAnalytics=" + this.clickEgcsAnalytics + ", clickAnalytics=" + this.clickAnalytics + ", redirectionUrl=" + this.redirectionUrl + ")";
        }
    }

    /* compiled from: InsightCardContent.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0017\b\u0087\b\u0018\u00002\u00020\u0001BU\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0010Jl\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\f2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u0014R \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001a\u0010\u0006\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b#\u0010\u001d\u001a\u0004\b$\u0010\u0014R\u001a\u0010\u0007\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001d\u001a\u0004\b%\u0010\u0014R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b!\u0010&\u001a\u0004\b#\u0010'R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b$\u0010(\u001a\u0004\b\u001c\u0010)R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b.\u0010\u001d\u001a\u0004\b\u001f\u0010\u0014¨\u0006/"}, m122960d2 = {"Ljl2/a$b;", "Ljl2/a;", "", "primary", "", "secondaries", "subscriptionId", Constants.HOTEL_FILTER_ACCESSIBILITY, "Ljl2/q;", "priceInsightLivePriceItem", "Ljl2/p0;", "livePriceUnavailableLabel", "", "hasErrors", "loadingAccessibility", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljl2/q;Ljl2/p0;ZLjava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljl2/q;Ljl2/p0;ZLjava/lang/String;)Ljl2/a$b;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "e", "Ljava/lang/String;", "h", PhoneLaunchActivity.TAG, "Ljava/util/List;", "i", "()Ljava/util/List;", "g", "j", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljl2/q;", "()Ljl2/q;", "Ljl2/p0;", "()Ljl2/p0;", "k", "Z", "d", "()Z", "l", "pricing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jl2.a$b, reason: from toString */
    public static final /* data */ class PriceInsightsCardContent extends AbstractC37071a {

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final String primary;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<String> secondaries;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        @NotNull
        public final String subscriptionId;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        @NotNull
        public final String accessibility;

        /* renamed from: i, reason: from kotlin metadata and from toString */
        public final PriceInsightLivePriceContent priceInsightLivePriceItem;

        /* renamed from: j, reason: from kotlin metadata and from toString */
        public final C37102p0 livePriceUnavailableLabel;

        /* renamed from: k, reason: from kotlin metadata and from toString */
        public final boolean hasErrors;

        /* renamed from: l, reason: from kotlin metadata and from toString */
        @NotNull
        public final String loadingAccessibility;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PriceInsightsCardContent(String str, @NotNull List<String> secondaries, @NotNull String subscriptionId, @NotNull String accessibility, PriceInsightLivePriceContent priceInsightLivePriceContent, C37102p0 c37102p0, boolean z14, @NotNull String loadingAccessibility) {
            super(str, secondaries, subscriptionId, accessibility, null);
            Intrinsics.checkNotNullParameter(secondaries, "secondaries");
            Intrinsics.checkNotNullParameter(subscriptionId, "subscriptionId");
            Intrinsics.checkNotNullParameter(accessibility, "accessibility");
            Intrinsics.checkNotNullParameter(loadingAccessibility, "loadingAccessibility");
            this.primary = str;
            this.secondaries = secondaries;
            this.subscriptionId = subscriptionId;
            this.accessibility = accessibility;
            this.priceInsightLivePriceItem = priceInsightLivePriceContent;
            this.livePriceUnavailableLabel = c37102p0;
            this.hasErrors = z14;
            this.loadingAccessibility = loadingAccessibility;
        }

        /* renamed from: b */
        public static /* synthetic */ PriceInsightsCardContent m110914b(PriceInsightsCardContent priceInsightsCardContent, String str, List list, String str2, String str3, PriceInsightLivePriceContent priceInsightLivePriceContent, C37102p0 c37102p0, boolean z14, String str4, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = priceInsightsCardContent.primary;
            }
            if ((i14 & 2) != 0) {
                list = priceInsightsCardContent.secondaries;
            }
            if ((i14 & 4) != 0) {
                str2 = priceInsightsCardContent.subscriptionId;
            }
            if ((i14 & 8) != 0) {
                str3 = priceInsightsCardContent.accessibility;
            }
            if ((i14 & 16) != 0) {
                priceInsightLivePriceContent = priceInsightsCardContent.priceInsightLivePriceItem;
            }
            if ((i14 & 32) != 0) {
                c37102p0 = priceInsightsCardContent.livePriceUnavailableLabel;
            }
            if ((i14 & 64) != 0) {
                z14 = priceInsightsCardContent.hasErrors;
            }
            if ((i14 & 128) != 0) {
                str4 = priceInsightsCardContent.loadingAccessibility;
            }
            boolean z15 = z14;
            String str5 = str4;
            PriceInsightLivePriceContent priceInsightLivePriceContent2 = priceInsightLivePriceContent;
            C37102p0 c37102p02 = c37102p0;
            return priceInsightsCardContent.m110915a(str, list, str2, str3, priceInsightLivePriceContent2, c37102p02, z15, str5);
        }

        @NotNull
        /* renamed from: a */
        public final PriceInsightsCardContent m110915a(String primary, @NotNull List<String> secondaries, @NotNull String subscriptionId, @NotNull String accessibility, PriceInsightLivePriceContent priceInsightLivePriceItem, C37102p0 livePriceUnavailableLabel, boolean hasErrors, @NotNull String loadingAccessibility) {
            Intrinsics.checkNotNullParameter(secondaries, "secondaries");
            Intrinsics.checkNotNullParameter(subscriptionId, "subscriptionId");
            Intrinsics.checkNotNullParameter(accessibility, "accessibility");
            Intrinsics.checkNotNullParameter(loadingAccessibility, "loadingAccessibility");
            return new PriceInsightsCardContent(primary, secondaries, subscriptionId, accessibility, priceInsightLivePriceItem, livePriceUnavailableLabel, hasErrors, loadingAccessibility);
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public String getAccessibility() {
            return this.accessibility;
        }

        /* renamed from: d, reason: from getter */
        public final boolean getHasErrors() {
            return this.hasErrors;
        }

        /* renamed from: e, reason: from getter */
        public final C37102p0 getLivePriceUnavailableLabel() {
            return this.livePriceUnavailableLabel;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PriceInsightsCardContent)) {
                return false;
            }
            PriceInsightsCardContent priceInsightsCardContent = (PriceInsightsCardContent) other;
            return Intrinsics.m123810e(this.primary, priceInsightsCardContent.primary) && Intrinsics.m123810e(this.secondaries, priceInsightsCardContent.secondaries) && Intrinsics.m123810e(this.subscriptionId, priceInsightsCardContent.subscriptionId) && Intrinsics.m123810e(this.accessibility, priceInsightsCardContent.accessibility) && Intrinsics.m123810e(this.priceInsightLivePriceItem, priceInsightsCardContent.priceInsightLivePriceItem) && Intrinsics.m123810e(this.livePriceUnavailableLabel, priceInsightsCardContent.livePriceUnavailableLabel) && this.hasErrors == priceInsightsCardContent.hasErrors && Intrinsics.m123810e(this.loadingAccessibility, priceInsightsCardContent.loadingAccessibility);
        }

        @NotNull
        /* renamed from: f, reason: from getter */
        public final String getLoadingAccessibility() {
            return this.loadingAccessibility;
        }

        /* renamed from: g, reason: from getter */
        public final PriceInsightLivePriceContent getPriceInsightLivePriceItem() {
            return this.priceInsightLivePriceItem;
        }

        /* renamed from: h, reason: from getter */
        public String getPrimary() {
            return this.primary;
        }

        public int hashCode() {
            String str = this.primary;
            int iHashCode = (((((((str == null ? 0 : str.hashCode()) * 31) + this.secondaries.hashCode()) * 31) + this.subscriptionId.hashCode()) * 31) + this.accessibility.hashCode()) * 31;
            PriceInsightLivePriceContent priceInsightLivePriceContent = this.priceInsightLivePriceItem;
            int iHashCode2 = (iHashCode + (priceInsightLivePriceContent == null ? 0 : priceInsightLivePriceContent.hashCode())) * 31;
            C37102p0 c37102p0 = this.livePriceUnavailableLabel;
            return ((((iHashCode2 + (c37102p0 != null ? c37102p0.hashCode() : 0)) * 31) + Boolean.hashCode(this.hasErrors)) * 31) + this.loadingAccessibility.hashCode();
        }

        @NotNull
        /* renamed from: i */
        public List<String> m110922i() {
            return this.secondaries;
        }

        @NotNull
        /* renamed from: j, reason: from getter */
        public String getSubscriptionId() {
            return this.subscriptionId;
        }

        @NotNull
        public String toString() {
            return "PriceInsightsCardContent(primary=" + this.primary + ", secondaries=" + this.secondaries + ", subscriptionId=" + this.subscriptionId + ", accessibility=" + this.accessibility + ", priceInsightLivePriceItem=" + this.priceInsightLivePriceItem + ", livePriceUnavailableLabel=" + this.livePriceUnavailableLabel + ", hasErrors=" + this.hasErrors + ", loadingAccessibility=" + this.loadingAccessibility + ")";
        }
    }

    public /* synthetic */ AbstractC37071a(String str, List list, String str2, String str3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, list, str2, str3);
    }

    public AbstractC37071a(String str, List<String> list, String str2, String str3) {
        this.primary = str;
        this.secondaries = list;
        this.subscriptionId = str2;
        this.accessibility = str3;
    }
}

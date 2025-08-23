package p479oj;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: PopoverDetailsFragment.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001:\u0003\u001c \u0019B7\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\u0017\u0010$R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010\u0018\u001a\u0004\b\u001a\u0010\u000e¨\u0006&"}, m122960d2 = {"Loj/e4;", "Lma/m0;", "", PillElement.JSON_PROPERTY_LABEL, "Loj/e4$a;", "content", "Loj/e4$b;", "impressionAnalytics", "Loj/e4$c;", "openAnalytics", "__typename", "<init>", "(Ljava/lang/String;Loj/e4$a;Loj/e4$b;Loj/e4$c;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "Loj/e4$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Loj/e4$a;", PhoneLaunchActivity.TAG, "Loj/e4$b;", "b", "()Loj/e4$b;", "g", "Loj/e4$c;", "()Loj/e4$c;", "h", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: oj.e4, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class PopoverDetailsFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String label;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final Content content;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final ImpressionAnalytics impressionAnalytics;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final OpenAnalytics openAnalytics;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* compiled from: PopoverDetailsFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Loj/e4$a;", "", "", "__typename", "Loj/n0;", "loyaltyPopoverDialogFragment", "<init>", "(Ljava/lang/String;Loj/n0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Loj/n0;", "()Loj/n0;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oj.e4$a, reason: from toString */
    public static final /* data */ class Content {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LoyaltyPopoverDialogFragment loyaltyPopoverDialogFragment;

        public Content(@NotNull String __typename, @NotNull LoyaltyPopoverDialogFragment loyaltyPopoverDialogFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(loyaltyPopoverDialogFragment, "loyaltyPopoverDialogFragment");
            this.__typename = __typename;
            this.loyaltyPopoverDialogFragment = loyaltyPopoverDialogFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LoyaltyPopoverDialogFragment getLoyaltyPopoverDialogFragment() {
            return this.loyaltyPopoverDialogFragment;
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
            return Intrinsics.m123810e(this.__typename, content.__typename) && Intrinsics.m123810e(this.loyaltyPopoverDialogFragment, content.loyaltyPopoverDialogFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.loyaltyPopoverDialogFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Content(__typename=" + this.__typename + ", loyaltyPopoverDialogFragment=" + this.loyaltyPopoverDialogFragment + ")";
        }
    }

    /* compiled from: PopoverDetailsFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Loj/e4$b;", "", "", "__typename", "Loj/a;", "clickstreamAnalyticsDataFragment", "<init>", "(Ljava/lang/String;Loj/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Loj/a;", "()Loj/a;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oj.e4$b, reason: from toString */
    public static final /* data */ class ImpressionAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClickstreamAnalyticsDataFragment clickstreamAnalyticsDataFragment;

        public ImpressionAnalytics(@NotNull String __typename, @NotNull ClickstreamAnalyticsDataFragment clickstreamAnalyticsDataFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clickstreamAnalyticsDataFragment, "clickstreamAnalyticsDataFragment");
            this.__typename = __typename;
            this.clickstreamAnalyticsDataFragment = clickstreamAnalyticsDataFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClickstreamAnalyticsDataFragment getClickstreamAnalyticsDataFragment() {
            return this.clickstreamAnalyticsDataFragment;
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
            if (!(other instanceof ImpressionAnalytics)) {
                return false;
            }
            ImpressionAnalytics impressionAnalytics = (ImpressionAnalytics) other;
            return Intrinsics.m123810e(this.__typename, impressionAnalytics.__typename) && Intrinsics.m123810e(this.clickstreamAnalyticsDataFragment, impressionAnalytics.clickstreamAnalyticsDataFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clickstreamAnalyticsDataFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "ImpressionAnalytics(__typename=" + this.__typename + ", clickstreamAnalyticsDataFragment=" + this.clickstreamAnalyticsDataFragment + ")";
        }
    }

    /* compiled from: PopoverDetailsFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Loj/e4$c;", "", "", "__typename", "Loj/a;", "clickstreamAnalyticsDataFragment", "<init>", "(Ljava/lang/String;Loj/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Loj/a;", "()Loj/a;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oj.e4$c, reason: from toString */
    public static final /* data */ class OpenAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClickstreamAnalyticsDataFragment clickstreamAnalyticsDataFragment;

        public OpenAnalytics(@NotNull String __typename, @NotNull ClickstreamAnalyticsDataFragment clickstreamAnalyticsDataFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clickstreamAnalyticsDataFragment, "clickstreamAnalyticsDataFragment");
            this.__typename = __typename;
            this.clickstreamAnalyticsDataFragment = clickstreamAnalyticsDataFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClickstreamAnalyticsDataFragment getClickstreamAnalyticsDataFragment() {
            return this.clickstreamAnalyticsDataFragment;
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
            if (!(other instanceof OpenAnalytics)) {
                return false;
            }
            OpenAnalytics openAnalytics = (OpenAnalytics) other;
            return Intrinsics.m123810e(this.__typename, openAnalytics.__typename) && Intrinsics.m123810e(this.clickstreamAnalyticsDataFragment, openAnalytics.clickstreamAnalyticsDataFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clickstreamAnalyticsDataFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "OpenAnalytics(__typename=" + this.__typename + ", clickstreamAnalyticsDataFragment=" + this.clickstreamAnalyticsDataFragment + ")";
        }
    }

    public PopoverDetailsFragment(String str, Content content, ImpressionAnalytics impressionAnalytics, OpenAnalytics openAnalytics, @NotNull String __typename) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.label = str;
        this.content = content;
        this.impressionAnalytics = impressionAnalytics;
        this.openAnalytics = openAnalytics;
        this.__typename = __typename;
    }

    /* renamed from: a, reason: from getter */
    public final Content getContent() {
        return this.content;
    }

    /* renamed from: b, reason: from getter */
    public final ImpressionAnalytics getImpressionAnalytics() {
        return this.impressionAnalytics;
    }

    /* renamed from: c, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* renamed from: d, reason: from getter */
    public final OpenAnalytics getOpenAnalytics() {
        return this.openAnalytics;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PopoverDetailsFragment)) {
            return false;
        }
        PopoverDetailsFragment popoverDetailsFragment = (PopoverDetailsFragment) other;
        return Intrinsics.m123810e(this.label, popoverDetailsFragment.label) && Intrinsics.m123810e(this.content, popoverDetailsFragment.content) && Intrinsics.m123810e(this.impressionAnalytics, popoverDetailsFragment.impressionAnalytics) && Intrinsics.m123810e(this.openAnalytics, popoverDetailsFragment.openAnalytics) && Intrinsics.m123810e(this.__typename, popoverDetailsFragment.__typename);
    }

    public int hashCode() {
        String str = this.label;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Content content = this.content;
        int iHashCode2 = (iHashCode + (content == null ? 0 : content.hashCode())) * 31;
        ImpressionAnalytics impressionAnalytics = this.impressionAnalytics;
        int iHashCode3 = (iHashCode2 + (impressionAnalytics == null ? 0 : impressionAnalytics.hashCode())) * 31;
        OpenAnalytics openAnalytics = this.openAnalytics;
        return ((iHashCode3 + (openAnalytics != null ? openAnalytics.hashCode() : 0)) * 31) + this.__typename.hashCode();
    }

    @NotNull
    public String toString() {
        return "PopoverDetailsFragment(label=" + this.label + ", content=" + this.content + ", impressionAnalytics=" + this.impressionAnalytics + ", openAnalytics=" + this.openAnalytics + ", __typename=" + this.__typename + ")";
    }
}

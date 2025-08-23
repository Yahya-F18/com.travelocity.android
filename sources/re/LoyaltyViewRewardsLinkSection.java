package re;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import ge.EgdsInlineLink;
import ke.ClickstreamAnalyticsData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: LoyaltyViewRewardsLinkSection.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001:\u0004\u001a\u001e\"\u0018B5\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b\u0018\u0010\u000fR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b\u001c\u0010(¨\u0006)"}, m122960d2 = {"Lre/n20;", "Lma/m0;", "Lre/n20$a;", "containerLink", "Lre/n20$c;", "rewardsIcon", "Lre/n20$b;", "containerLinkAnalytics", "", "rewardsText", "Lre/n20$d;", "triggerIcon", "<init>", "(Lre/n20$a;Lre/n20$c;Lre/n20$b;Ljava/lang/String;Lre/n20$d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lre/n20$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lre/n20$a;", "e", "Lre/n20$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lre/n20$c;", PhoneLaunchActivity.TAG, "Lre/n20$b;", "b", "()Lre/n20$b;", "g", "Ljava/lang/String;", "h", "Lre/n20$d;", "()Lre/n20$d;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.n20, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class LoyaltyViewRewardsLinkSection implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final ContainerLink containerLink;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final RewardsIcon rewardsIcon;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final ContainerLinkAnalytics containerLinkAnalytics;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final String rewardsText;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final TriggerIcon triggerIcon;

    /* compiled from: LoyaltyViewRewardsLinkSection.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/n20$a;", "", "", "__typename", "Lge/y4;", "egdsInlineLink", "<init>", "(Ljava/lang/String;Lge/y4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/y4;", "()Lge/y4;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.n20$a, reason: from toString */
    public static final /* data */ class ContainerLink {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsInlineLink egdsInlineLink;

        public ContainerLink(@NotNull String __typename, @NotNull EgdsInlineLink egdsInlineLink) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsInlineLink, "egdsInlineLink");
            this.__typename = __typename;
            this.egdsInlineLink = egdsInlineLink;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsInlineLink getEgdsInlineLink() {
            return this.egdsInlineLink;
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
            if (!(other instanceof ContainerLink)) {
                return false;
            }
            ContainerLink containerLink = (ContainerLink) other;
            return Intrinsics.m123810e(this.__typename, containerLink.__typename) && Intrinsics.m123810e(this.egdsInlineLink, containerLink.egdsInlineLink);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsInlineLink.hashCode();
        }

        @NotNull
        public String toString() {
            return "ContainerLink(__typename=" + this.__typename + ", egdsInlineLink=" + this.egdsInlineLink + ")";
        }
    }

    /* compiled from: LoyaltyViewRewardsLinkSection.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/n20$b;", "", "", "__typename", "Lke/d;", "clickstreamAnalyticsData", "<init>", "(Ljava/lang/String;Lke/d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/d;", "()Lke/d;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.n20$b, reason: from toString */
    public static final /* data */ class ContainerLinkAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClickstreamAnalyticsData clickstreamAnalyticsData;

        public ContainerLinkAnalytics(@NotNull String __typename, @NotNull ClickstreamAnalyticsData clickstreamAnalyticsData) {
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
            if (!(other instanceof ContainerLinkAnalytics)) {
                return false;
            }
            ContainerLinkAnalytics containerLinkAnalytics = (ContainerLinkAnalytics) other;
            return Intrinsics.m123810e(this.__typename, containerLinkAnalytics.__typename) && Intrinsics.m123810e(this.clickstreamAnalyticsData, containerLinkAnalytics.clickstreamAnalyticsData);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clickstreamAnalyticsData.hashCode();
        }

        @NotNull
        public String toString() {
            return "ContainerLinkAnalytics(__typename=" + this.__typename + ", clickstreamAnalyticsData=" + this.clickstreamAnalyticsData + ")";
        }
    }

    /* compiled from: LoyaltyViewRewardsLinkSection.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/n20$c;", "", "", "__typename", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "<init>", "(Ljava/lang/String;Lcom/bex/graphqlmodels/egds/fragment/Icon;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "()Lcom/bex/graphqlmodels/egds/fragment/Icon;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.n20$c, reason: from toString */
    public static final /* data */ class RewardsIcon {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Icon icon;

        public RewardsIcon(@NotNull String __typename, @NotNull Icon icon) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(icon, "icon");
            this.__typename = __typename;
            this.icon = icon;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Icon getIcon() {
            return this.icon;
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
            if (!(other instanceof RewardsIcon)) {
                return false;
            }
            RewardsIcon rewardsIcon = (RewardsIcon) other;
            return Intrinsics.m123810e(this.__typename, rewardsIcon.__typename) && Intrinsics.m123810e(this.icon, rewardsIcon.icon);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.icon.hashCode();
        }

        @NotNull
        public String toString() {
            return "RewardsIcon(__typename=" + this.__typename + ", icon=" + this.icon + ")";
        }
    }

    /* compiled from: LoyaltyViewRewardsLinkSection.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/n20$d;", "", "", "__typename", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "<init>", "(Ljava/lang/String;Lcom/bex/graphqlmodels/egds/fragment/Icon;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "()Lcom/bex/graphqlmodels/egds/fragment/Icon;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.n20$d, reason: from toString */
    public static final /* data */ class TriggerIcon {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Icon icon;

        public TriggerIcon(@NotNull String __typename, @NotNull Icon icon) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(icon, "icon");
            this.__typename = __typename;
            this.icon = icon;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Icon getIcon() {
            return this.icon;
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
            if (!(other instanceof TriggerIcon)) {
                return false;
            }
            TriggerIcon triggerIcon = (TriggerIcon) other;
            return Intrinsics.m123810e(this.__typename, triggerIcon.__typename) && Intrinsics.m123810e(this.icon, triggerIcon.icon);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.icon.hashCode();
        }

        @NotNull
        public String toString() {
            return "TriggerIcon(__typename=" + this.__typename + ", icon=" + this.icon + ")";
        }
    }

    public LoyaltyViewRewardsLinkSection(ContainerLink containerLink, RewardsIcon rewardsIcon, ContainerLinkAnalytics containerLinkAnalytics, @NotNull String rewardsText, @NotNull TriggerIcon triggerIcon) {
        Intrinsics.checkNotNullParameter(rewardsText, "rewardsText");
        Intrinsics.checkNotNullParameter(triggerIcon, "triggerIcon");
        this.containerLink = containerLink;
        this.rewardsIcon = rewardsIcon;
        this.containerLinkAnalytics = containerLinkAnalytics;
        this.rewardsText = rewardsText;
        this.triggerIcon = triggerIcon;
    }

    /* renamed from: a, reason: from getter */
    public final ContainerLink getContainerLink() {
        return this.containerLink;
    }

    /* renamed from: b, reason: from getter */
    public final ContainerLinkAnalytics getContainerLinkAnalytics() {
        return this.containerLinkAnalytics;
    }

    /* renamed from: c, reason: from getter */
    public final RewardsIcon getRewardsIcon() {
        return this.rewardsIcon;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getRewardsText() {
        return this.rewardsText;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final TriggerIcon getTriggerIcon() {
        return this.triggerIcon;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LoyaltyViewRewardsLinkSection)) {
            return false;
        }
        LoyaltyViewRewardsLinkSection loyaltyViewRewardsLinkSection = (LoyaltyViewRewardsLinkSection) other;
        return Intrinsics.m123810e(this.containerLink, loyaltyViewRewardsLinkSection.containerLink) && Intrinsics.m123810e(this.rewardsIcon, loyaltyViewRewardsLinkSection.rewardsIcon) && Intrinsics.m123810e(this.containerLinkAnalytics, loyaltyViewRewardsLinkSection.containerLinkAnalytics) && Intrinsics.m123810e(this.rewardsText, loyaltyViewRewardsLinkSection.rewardsText) && Intrinsics.m123810e(this.triggerIcon, loyaltyViewRewardsLinkSection.triggerIcon);
    }

    public int hashCode() {
        ContainerLink containerLink = this.containerLink;
        int iHashCode = (containerLink == null ? 0 : containerLink.hashCode()) * 31;
        RewardsIcon rewardsIcon = this.rewardsIcon;
        int iHashCode2 = (iHashCode + (rewardsIcon == null ? 0 : rewardsIcon.hashCode())) * 31;
        ContainerLinkAnalytics containerLinkAnalytics = this.containerLinkAnalytics;
        return ((((iHashCode2 + (containerLinkAnalytics != null ? containerLinkAnalytics.hashCode() : 0)) * 31) + this.rewardsText.hashCode()) * 31) + this.triggerIcon.hashCode();
    }

    @NotNull
    public String toString() {
        return "LoyaltyViewRewardsLinkSection(containerLink=" + this.containerLink + ", rewardsIcon=" + this.rewardsIcon + ", containerLinkAnalytics=" + this.containerLinkAnalytics + ", rewardsText=" + this.rewardsText + ", triggerIcon=" + this.triggerIcon + ")";
    }
}

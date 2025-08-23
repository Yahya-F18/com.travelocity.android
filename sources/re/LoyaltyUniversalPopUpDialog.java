package re;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import ke.ClickstreamAnalyticsData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.lp0;
import org.jetbrains.annotations.NotNull;

/* compiled from: LoyaltyUniversalPopUpDialog.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001:\u0004\u001c $\u001aB=\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b\u001a\u0010(R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b\u001e\u0010+¨\u0006,"}, m122960d2 = {"Lre/y10;", "Lma/m0;", "Lre/y10$a;", "dismissButton", "Lre/y10$b;", "impressionAnalytics", "", "Lre/y10$c;", "sections", "Lre/y10$d;", "toolbar", "Lmd0/lp0;", "type", "<init>", "(Lre/y10$a;Lre/y10$b;Ljava/util/List;Lre/y10$d;Lmd0/lp0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lre/y10$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lre/y10$a;", "e", "Lre/y10$b;", "b", "()Lre/y10$b;", PhoneLaunchActivity.TAG, "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/List;", "g", "Lre/y10$d;", "()Lre/y10$d;", "h", "Lmd0/lp0;", "()Lmd0/lp0;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.y10, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class LoyaltyUniversalPopUpDialog implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final DismissButton dismissButton;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final ImpressionAnalytics impressionAnalytics;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Section> sections;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final Toolbar toolbar;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final lp0 type;

    /* compiled from: LoyaltyUniversalPopUpDialog.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/y10$a;", "", "", "__typename", "Lre/r10;", "loyaltyUniversalPopUpButton", "<init>", "(Ljava/lang/String;Lre/r10;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/r10;", "()Lre/r10;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.y10$a, reason: from toString */
    public static final /* data */ class DismissButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LoyaltyUniversalPopUpButton loyaltyUniversalPopUpButton;

        public DismissButton(@NotNull String __typename, @NotNull LoyaltyUniversalPopUpButton loyaltyUniversalPopUpButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(loyaltyUniversalPopUpButton, "loyaltyUniversalPopUpButton");
            this.__typename = __typename;
            this.loyaltyUniversalPopUpButton = loyaltyUniversalPopUpButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LoyaltyUniversalPopUpButton getLoyaltyUniversalPopUpButton() {
            return this.loyaltyUniversalPopUpButton;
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
            if (!(other instanceof DismissButton)) {
                return false;
            }
            DismissButton dismissButton = (DismissButton) other;
            return Intrinsics.m123810e(this.__typename, dismissButton.__typename) && Intrinsics.m123810e(this.loyaltyUniversalPopUpButton, dismissButton.loyaltyUniversalPopUpButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.loyaltyUniversalPopUpButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "DismissButton(__typename=" + this.__typename + ", loyaltyUniversalPopUpButton=" + this.loyaltyUniversalPopUpButton + ")";
        }
    }

    /* compiled from: LoyaltyUniversalPopUpDialog.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/y10$b;", "", "", "__typename", "Lke/d;", "clickstreamAnalyticsData", "<init>", "(Ljava/lang/String;Lke/d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/d;", "()Lke/d;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.y10$b, reason: from toString */
    public static final /* data */ class ImpressionAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClickstreamAnalyticsData clickstreamAnalyticsData;

        public ImpressionAnalytics(@NotNull String __typename, @NotNull ClickstreamAnalyticsData clickstreamAnalyticsData) {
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
            if (!(other instanceof ImpressionAnalytics)) {
                return false;
            }
            ImpressionAnalytics impressionAnalytics = (ImpressionAnalytics) other;
            return Intrinsics.m123810e(this.__typename, impressionAnalytics.__typename) && Intrinsics.m123810e(this.clickstreamAnalyticsData, impressionAnalytics.clickstreamAnalyticsData);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clickstreamAnalyticsData.hashCode();
        }

        @NotNull
        public String toString() {
            return "ImpressionAnalytics(__typename=" + this.__typename + ", clickstreamAnalyticsData=" + this.clickstreamAnalyticsData + ")";
        }
    }

    /* compiled from: LoyaltyUniversalPopUpDialog.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/y10$c;", "", "", "__typename", "Lre/e20;", "loyaltyUniversalPopUpDialogSection", "<init>", "(Ljava/lang/String;Lre/e20;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/e20;", "()Lre/e20;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.y10$c, reason: from toString */
    public static final /* data */ class Section {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LoyaltyUniversalPopUpDialogSection loyaltyUniversalPopUpDialogSection;

        public Section(@NotNull String __typename, @NotNull LoyaltyUniversalPopUpDialogSection loyaltyUniversalPopUpDialogSection) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(loyaltyUniversalPopUpDialogSection, "loyaltyUniversalPopUpDialogSection");
            this.__typename = __typename;
            this.loyaltyUniversalPopUpDialogSection = loyaltyUniversalPopUpDialogSection;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LoyaltyUniversalPopUpDialogSection getLoyaltyUniversalPopUpDialogSection() {
            return this.loyaltyUniversalPopUpDialogSection;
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
            if (!(other instanceof Section)) {
                return false;
            }
            Section section = (Section) other;
            return Intrinsics.m123810e(this.__typename, section.__typename) && Intrinsics.m123810e(this.loyaltyUniversalPopUpDialogSection, section.loyaltyUniversalPopUpDialogSection);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.loyaltyUniversalPopUpDialogSection.hashCode();
        }

        @NotNull
        public String toString() {
            return "Section(__typename=" + this.__typename + ", loyaltyUniversalPopUpDialogSection=" + this.loyaltyUniversalPopUpDialogSection + ")";
        }
    }

    /* compiled from: LoyaltyUniversalPopUpDialog.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/y10$d;", "", "", "__typename", "Lre/hf0;", "uiToolbarFragment", "<init>", "(Ljava/lang/String;Lre/hf0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/hf0;", "()Lre/hf0;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.y10$d, reason: from toString */
    public static final /* data */ class Toolbar {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UiToolbarFragment uiToolbarFragment;

        public Toolbar(@NotNull String __typename, @NotNull UiToolbarFragment uiToolbarFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(uiToolbarFragment, "uiToolbarFragment");
            this.__typename = __typename;
            this.uiToolbarFragment = uiToolbarFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UiToolbarFragment getUiToolbarFragment() {
            return this.uiToolbarFragment;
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
            if (!(other instanceof Toolbar)) {
                return false;
            }
            Toolbar toolbar = (Toolbar) other;
            return Intrinsics.m123810e(this.__typename, toolbar.__typename) && Intrinsics.m123810e(this.uiToolbarFragment, toolbar.uiToolbarFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.uiToolbarFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Toolbar(__typename=" + this.__typename + ", uiToolbarFragment=" + this.uiToolbarFragment + ")";
        }
    }

    public LoyaltyUniversalPopUpDialog(DismissButton dismissButton, ImpressionAnalytics impressionAnalytics, @NotNull List<Section> sections, Toolbar toolbar, lp0 lp0Var) {
        Intrinsics.checkNotNullParameter(sections, "sections");
        this.dismissButton = dismissButton;
        this.impressionAnalytics = impressionAnalytics;
        this.sections = sections;
        this.toolbar = toolbar;
        this.type = lp0Var;
    }

    /* renamed from: a, reason: from getter */
    public final DismissButton getDismissButton() {
        return this.dismissButton;
    }

    /* renamed from: b, reason: from getter */
    public final ImpressionAnalytics getImpressionAnalytics() {
        return this.impressionAnalytics;
    }

    @NotNull
    /* renamed from: c */
    public final List<Section> m203895c() {
        return this.sections;
    }

    /* renamed from: d, reason: from getter */
    public final Toolbar getToolbar() {
        return this.toolbar;
    }

    /* renamed from: e, reason: from getter */
    public final lp0 getType() {
        return this.type;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LoyaltyUniversalPopUpDialog)) {
            return false;
        }
        LoyaltyUniversalPopUpDialog loyaltyUniversalPopUpDialog = (LoyaltyUniversalPopUpDialog) other;
        return Intrinsics.m123810e(this.dismissButton, loyaltyUniversalPopUpDialog.dismissButton) && Intrinsics.m123810e(this.impressionAnalytics, loyaltyUniversalPopUpDialog.impressionAnalytics) && Intrinsics.m123810e(this.sections, loyaltyUniversalPopUpDialog.sections) && Intrinsics.m123810e(this.toolbar, loyaltyUniversalPopUpDialog.toolbar) && this.type == loyaltyUniversalPopUpDialog.type;
    }

    public int hashCode() {
        DismissButton dismissButton = this.dismissButton;
        int iHashCode = (dismissButton == null ? 0 : dismissButton.hashCode()) * 31;
        ImpressionAnalytics impressionAnalytics = this.impressionAnalytics;
        int iHashCode2 = (((iHashCode + (impressionAnalytics == null ? 0 : impressionAnalytics.hashCode())) * 31) + this.sections.hashCode()) * 31;
        Toolbar toolbar = this.toolbar;
        int iHashCode3 = (iHashCode2 + (toolbar == null ? 0 : toolbar.hashCode())) * 31;
        lp0 lp0Var = this.type;
        return iHashCode3 + (lp0Var != null ? lp0Var.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "LoyaltyUniversalPopUpDialog(dismissButton=" + this.dismissButton + ", impressionAnalytics=" + this.impressionAnalytics + ", sections=" + this.sections + ", toolbar=" + this.toolbar + ", type=" + this.type + ")";
    }
}

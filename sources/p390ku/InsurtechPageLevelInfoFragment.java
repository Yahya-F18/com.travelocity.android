package p390ku;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import p813zj.UiToolbar;

/* compiled from: InsurtechPageLevelInfoFragment.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0086\b\u0018\u00002\u00020\u0001:\u0006 #\"$.\u001eBi\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0002\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u001f\u001a\u0004\b#\u0010!R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b&\u0010(\u001a\u0004\b)\u0010*R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b)\u0010+\u001a\u0004\b\u001e\u0010\u0015R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u001f\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b0\u0010\u001f\u001a\u0004\b\"\u0010!R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b1\u0010+\u001a\u0004\b$\u0010\u0015¨\u00062"}, m122960d2 = {"Lku/q4;", "Lma/m0;", "", "Lku/q4$a;", "banners", "Lku/q4$b;", "dialogs", "Lku/q4$e;", "toolbar", "Lku/q4$f;", "urgencySection", "", "insuranceContinuationToken", "Lku/q4$c;", "heading", "Lku/q4$d;", "priceSummaries", "redirectionUrl", "<init>", "(Ljava/util/List;Ljava/util/List;Lku/q4$e;Lku/q4$f;Ljava/lang/String;Lku/q4$c;Ljava/util/List;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "e", "b", PhoneLaunchActivity.TAG, "Lku/q4$e;", "g", "()Lku/q4$e;", "Lku/q4$f;", "h", "()Lku/q4$f;", "Ljava/lang/String;", "i", "Lku/q4$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lku/q4$c;", "j", "k", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ku.q4, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class InsurtechPageLevelInfoFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final List<Banner> banners;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final List<Dialog> dialogs;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final Toolbar toolbar;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final UrgencySection urgencySection;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final String insuranceContinuationToken;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final Heading heading;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final List<PriceSummary> priceSummaries;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final String redirectionUrl;

    /* compiled from: InsurtechPageLevelInfoFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lku/q4$a;", "", "", "__typename", "Lku/u;", "insurtechBanner", "<init>", "(Ljava/lang/String;Lku/u;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lku/u;", "()Lku/u;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ku.q4$a, reason: from toString */
    public static final /* data */ class Banner {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final InsurtechBanner insurtechBanner;

        public Banner(@NotNull String __typename, @NotNull InsurtechBanner insurtechBanner) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(insurtechBanner, "insurtechBanner");
            this.__typename = __typename;
            this.insurtechBanner = insurtechBanner;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final InsurtechBanner getInsurtechBanner() {
            return this.insurtechBanner;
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
            if (!(other instanceof Banner)) {
                return false;
            }
            Banner banner = (Banner) other;
            return Intrinsics.m123810e(this.__typename, banner.__typename) && Intrinsics.m123810e(this.insurtechBanner, banner.insurtechBanner);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.insurtechBanner.hashCode();
        }

        @NotNull
        public String toString() {
            return "Banner(__typename=" + this.__typename + ", insurtechBanner=" + this.insurtechBanner + ")";
        }
    }

    /* compiled from: InsurtechPageLevelInfoFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lku/q4$b;", "", "", "__typename", "Lku/h1;", "insurtechDialog", "<init>", "(Ljava/lang/String;Lku/h1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lku/h1;", "()Lku/h1;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ku.q4$b, reason: from toString */
    public static final /* data */ class Dialog {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final InsurtechDialog insurtechDialog;

        public Dialog(@NotNull String __typename, @NotNull InsurtechDialog insurtechDialog) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(insurtechDialog, "insurtechDialog");
            this.__typename = __typename;
            this.insurtechDialog = insurtechDialog;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final InsurtechDialog getInsurtechDialog() {
            return this.insurtechDialog;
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
            if (!(other instanceof Dialog)) {
                return false;
            }
            Dialog dialog = (Dialog) other;
            return Intrinsics.m123810e(this.__typename, dialog.__typename) && Intrinsics.m123810e(this.insurtechDialog, dialog.insurtechDialog);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.insurtechDialog.hashCode();
        }

        @NotNull
        public String toString() {
            return "Dialog(__typename=" + this.__typename + ", insurtechDialog=" + this.insurtechDialog + ")";
        }
    }

    /* compiled from: InsurtechPageLevelInfoFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lku/q4$c;", "", "", "__typename", "Lku/x3;", "insurtechModuleHeading", "<init>", "(Ljava/lang/String;Lku/x3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lku/x3;", "()Lku/x3;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ku.q4$c, reason: from toString */
    public static final /* data */ class Heading {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final InsurtechModuleHeading insurtechModuleHeading;

        public Heading(@NotNull String __typename, @NotNull InsurtechModuleHeading insurtechModuleHeading) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(insurtechModuleHeading, "insurtechModuleHeading");
            this.__typename = __typename;
            this.insurtechModuleHeading = insurtechModuleHeading;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final InsurtechModuleHeading getInsurtechModuleHeading() {
            return this.insurtechModuleHeading;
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
            if (!(other instanceof Heading)) {
                return false;
            }
            Heading heading = (Heading) other;
            return Intrinsics.m123810e(this.__typename, heading.__typename) && Intrinsics.m123810e(this.insurtechModuleHeading, heading.insurtechModuleHeading);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.insurtechModuleHeading.hashCode();
        }

        @NotNull
        public String toString() {
            return "Heading(__typename=" + this.__typename + ", insurtechModuleHeading=" + this.insurtechModuleHeading + ")";
        }
    }

    /* compiled from: InsurtechPageLevelInfoFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lku/q4$d;", "", "", "__typename", "Lku/i5;", "insurtechPriceSummary", "<init>", "(Ljava/lang/String;Lku/i5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lku/i5;", "()Lku/i5;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ku.q4$d, reason: from toString */
    public static final /* data */ class PriceSummary {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final InsurtechPriceSummary insurtechPriceSummary;

        public PriceSummary(@NotNull String __typename, @NotNull InsurtechPriceSummary insurtechPriceSummary) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(insurtechPriceSummary, "insurtechPriceSummary");
            this.__typename = __typename;
            this.insurtechPriceSummary = insurtechPriceSummary;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final InsurtechPriceSummary getInsurtechPriceSummary() {
            return this.insurtechPriceSummary;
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
            if (!(other instanceof PriceSummary)) {
                return false;
            }
            PriceSummary priceSummary = (PriceSummary) other;
            return Intrinsics.m123810e(this.__typename, priceSummary.__typename) && Intrinsics.m123810e(this.insurtechPriceSummary, priceSummary.insurtechPriceSummary);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.insurtechPriceSummary.hashCode();
        }

        @NotNull
        public String toString() {
            return "PriceSummary(__typename=" + this.__typename + ", insurtechPriceSummary=" + this.insurtechPriceSummary + ")";
        }
    }

    /* compiled from: InsurtechPageLevelInfoFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lku/q4$e;", "", "", "__typename", "Lzj/fd;", "uiToolbar", "<init>", "(Ljava/lang/String;Lzj/fd;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lzj/fd;", "()Lzj/fd;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ku.q4$e, reason: from toString */
    public static final /* data */ class Toolbar {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UiToolbar uiToolbar;

        public Toolbar(@NotNull String __typename, @NotNull UiToolbar uiToolbar) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(uiToolbar, "uiToolbar");
            this.__typename = __typename;
            this.uiToolbar = uiToolbar;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UiToolbar getUiToolbar() {
            return this.uiToolbar;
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
            return Intrinsics.m123810e(this.__typename, toolbar.__typename) && Intrinsics.m123810e(this.uiToolbar, toolbar.uiToolbar);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.uiToolbar.hashCode();
        }

        @NotNull
        public String toString() {
            return "Toolbar(__typename=" + this.__typename + ", uiToolbar=" + this.uiToolbar + ")";
        }
    }

    /* compiled from: InsurtechPageLevelInfoFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lku/q4$f;", "", "", "__typename", "Lku/qb;", "insurtechUrgencySection", "<init>", "(Ljava/lang/String;Lku/qb;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lku/qb;", "()Lku/qb;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ku.q4$f, reason: from toString */
    public static final /* data */ class UrgencySection {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final InsurtechUrgencySection insurtechUrgencySection;

        public UrgencySection(@NotNull String __typename, @NotNull InsurtechUrgencySection insurtechUrgencySection) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(insurtechUrgencySection, "insurtechUrgencySection");
            this.__typename = __typename;
            this.insurtechUrgencySection = insurtechUrgencySection;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final InsurtechUrgencySection getInsurtechUrgencySection() {
            return this.insurtechUrgencySection;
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
            if (!(other instanceof UrgencySection)) {
                return false;
            }
            UrgencySection urgencySection = (UrgencySection) other;
            return Intrinsics.m123810e(this.__typename, urgencySection.__typename) && Intrinsics.m123810e(this.insurtechUrgencySection, urgencySection.insurtechUrgencySection);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.insurtechUrgencySection.hashCode();
        }

        @NotNull
        public String toString() {
            return "UrgencySection(__typename=" + this.__typename + ", insurtechUrgencySection=" + this.insurtechUrgencySection + ")";
        }
    }

    public InsurtechPageLevelInfoFragment(List<Banner> list, List<Dialog> list2, Toolbar toolbar, UrgencySection urgencySection, String str, Heading heading, List<PriceSummary> list3, String str2) {
        this.banners = list;
        this.dialogs = list2;
        this.toolbar = toolbar;
        this.urgencySection = urgencySection;
        this.insuranceContinuationToken = str;
        this.heading = heading;
        this.priceSummaries = list3;
        this.redirectionUrl = str2;
    }

    /* renamed from: a */
    public final List<Banner> m132488a() {
        return this.banners;
    }

    /* renamed from: b */
    public final List<Dialog> m132489b() {
        return this.dialogs;
    }

    /* renamed from: c, reason: from getter */
    public final Heading getHeading() {
        return this.heading;
    }

    /* renamed from: d, reason: from getter */
    public final String getInsuranceContinuationToken() {
        return this.insuranceContinuationToken;
    }

    /* renamed from: e */
    public final List<PriceSummary> m132492e() {
        return this.priceSummaries;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InsurtechPageLevelInfoFragment)) {
            return false;
        }
        InsurtechPageLevelInfoFragment insurtechPageLevelInfoFragment = (InsurtechPageLevelInfoFragment) other;
        return Intrinsics.m123810e(this.banners, insurtechPageLevelInfoFragment.banners) && Intrinsics.m123810e(this.dialogs, insurtechPageLevelInfoFragment.dialogs) && Intrinsics.m123810e(this.toolbar, insurtechPageLevelInfoFragment.toolbar) && Intrinsics.m123810e(this.urgencySection, insurtechPageLevelInfoFragment.urgencySection) && Intrinsics.m123810e(this.insuranceContinuationToken, insurtechPageLevelInfoFragment.insuranceContinuationToken) && Intrinsics.m123810e(this.heading, insurtechPageLevelInfoFragment.heading) && Intrinsics.m123810e(this.priceSummaries, insurtechPageLevelInfoFragment.priceSummaries) && Intrinsics.m123810e(this.redirectionUrl, insurtechPageLevelInfoFragment.redirectionUrl);
    }

    /* renamed from: f, reason: from getter */
    public final String getRedirectionUrl() {
        return this.redirectionUrl;
    }

    /* renamed from: g, reason: from getter */
    public final Toolbar getToolbar() {
        return this.toolbar;
    }

    /* renamed from: h, reason: from getter */
    public final UrgencySection getUrgencySection() {
        return this.urgencySection;
    }

    public int hashCode() {
        List<Banner> list = this.banners;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<Dialog> list2 = this.dialogs;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        Toolbar toolbar = this.toolbar;
        int iHashCode3 = (iHashCode2 + (toolbar == null ? 0 : toolbar.hashCode())) * 31;
        UrgencySection urgencySection = this.urgencySection;
        int iHashCode4 = (iHashCode3 + (urgencySection == null ? 0 : urgencySection.hashCode())) * 31;
        String str = this.insuranceContinuationToken;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        Heading heading = this.heading;
        int iHashCode6 = (iHashCode5 + (heading == null ? 0 : heading.hashCode())) * 31;
        List<PriceSummary> list3 = this.priceSummaries;
        int iHashCode7 = (iHashCode6 + (list3 == null ? 0 : list3.hashCode())) * 31;
        String str2 = this.redirectionUrl;
        return iHashCode7 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "InsurtechPageLevelInfoFragment(banners=" + this.banners + ", dialogs=" + this.dialogs + ", toolbar=" + this.toolbar + ", urgencySection=" + this.urgencySection + ", insuranceContinuationToken=" + this.insuranceContinuationToken + ", heading=" + this.heading + ", priceSummaries=" + this.priceSummaries + ", redirectionUrl=" + this.redirectionUrl + ")";
    }
}

package p390ku;

import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import nu.InsurtechExperienceDialogTrigger;
import org.jetbrains.annotations.NotNull;

/* compiled from: InsurtechPriceSummary.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001:\u0005\u0016\u0019\u001b\u0018\"B-\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u0016\u0010\u001fR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006$"}, m122960d2 = {"Lku/i5;", "Lma/m0;", "", "priceSummaryId", "Lku/i5$d;", AppsFlyerConstants.PRICE, "Lku/i5$e;", "primaryAction", "Lku/i5$b;", "dialogTrigger", "<init>", "(Ljava/lang/String;Lku/i5$d;Lku/i5$e;Lku/i5$b;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "Lku/i5$d;", "b", "()Lku/i5$d;", PhoneLaunchActivity.TAG, "Lku/i5$e;", "()Lku/i5$e;", "g", "Lku/i5$b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lku/i5$b;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ku.i5, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class InsurtechPriceSummary implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String priceSummaryId;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final Price price;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final PrimaryAction primaryAction;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final DialogTrigger dialogTrigger;

    /* compiled from: InsurtechPriceSummary.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lku/i5$a;", "", "", "__typename", "Lku/e;", "insurancePricePresentation", "<init>", "(Ljava/lang/String;Lku/e;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lku/e;", "()Lku/e;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ku.i5$a, reason: from toString */
    public static final /* data */ class Content {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final InsurancePricePresentation insurancePricePresentation;

        public Content(@NotNull String __typename, InsurancePricePresentation insurancePricePresentation) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.insurancePricePresentation = insurancePricePresentation;
        }

        /* renamed from: a, reason: from getter */
        public final InsurancePricePresentation getInsurancePricePresentation() {
            return this.insurancePricePresentation;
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
            return Intrinsics.m123810e(this.__typename, content.__typename) && Intrinsics.m123810e(this.insurancePricePresentation, content.insurancePricePresentation);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            InsurancePricePresentation insurancePricePresentation = this.insurancePricePresentation;
            return iHashCode + (insurancePricePresentation == null ? 0 : insurancePricePresentation.hashCode());
        }

        @NotNull
        public String toString() {
            return "Content(__typename=" + this.__typename + ", insurancePricePresentation=" + this.insurancePricePresentation + ")";
        }
    }

    /* compiled from: InsurtechPriceSummary.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lku/i5$b;", "", "", "__typename", "Lnu/b0;", "insurtechExperienceDialogTrigger", "<init>", "(Ljava/lang/String;Lnu/b0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lnu/b0;", "()Lnu/b0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ku.i5$b, reason: from toString */
    public static final /* data */ class DialogTrigger {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final InsurtechExperienceDialogTrigger insurtechExperienceDialogTrigger;

        public DialogTrigger(@NotNull String __typename, @NotNull InsurtechExperienceDialogTrigger insurtechExperienceDialogTrigger) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(insurtechExperienceDialogTrigger, "insurtechExperienceDialogTrigger");
            this.__typename = __typename;
            this.insurtechExperienceDialogTrigger = insurtechExperienceDialogTrigger;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final InsurtechExperienceDialogTrigger getInsurtechExperienceDialogTrigger() {
            return this.insurtechExperienceDialogTrigger;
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
            if (!(other instanceof DialogTrigger)) {
                return false;
            }
            DialogTrigger dialogTrigger = (DialogTrigger) other;
            return Intrinsics.m123810e(this.__typename, dialogTrigger.__typename) && Intrinsics.m123810e(this.insurtechExperienceDialogTrigger, dialogTrigger.insurtechExperienceDialogTrigger);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.insurtechExperienceDialogTrigger.hashCode();
        }

        @NotNull
        public String toString() {
            return "DialogTrigger(__typename=" + this.__typename + ", insurtechExperienceDialogTrigger=" + this.insurtechExperienceDialogTrigger + ")";
        }
    }

    /* compiled from: InsurtechPriceSummary.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lku/i5$c;", "", "", "Lku/i5$a;", "contents", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ku.i5$c, reason: from toString */
    public static final /* data */ class OnInsurtechSpannableText {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Content> contents;

        public OnInsurtechSpannableText(@NotNull List<Content> contents) {
            Intrinsics.checkNotNullParameter(contents, "contents");
            this.contents = contents;
        }

        @NotNull
        /* renamed from: a */
        public final List<Content> m132133a() {
            return this.contents;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OnInsurtechSpannableText) && Intrinsics.m123810e(this.contents, ((OnInsurtechSpannableText) other).contents);
        }

        public int hashCode() {
            return this.contents.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnInsurtechSpannableText(contents=" + this.contents + ")";
        }
    }

    /* compiled from: InsurtechPriceSummary.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lku/i5$d;", "", "", "__typename", "Lku/i5$c;", "onInsurtechSpannableText", "<init>", "(Ljava/lang/String;Lku/i5$c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lku/i5$c;", "()Lku/i5$c;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ku.i5$d, reason: from toString */
    public static final /* data */ class Price {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OnInsurtechSpannableText onInsurtechSpannableText;

        public Price(@NotNull String __typename, @NotNull OnInsurtechSpannableText onInsurtechSpannableText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(onInsurtechSpannableText, "onInsurtechSpannableText");
            this.__typename = __typename;
            this.onInsurtechSpannableText = onInsurtechSpannableText;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OnInsurtechSpannableText getOnInsurtechSpannableText() {
            return this.onInsurtechSpannableText;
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
            if (!(other instanceof Price)) {
                return false;
            }
            Price price = (Price) other;
            return Intrinsics.m123810e(this.__typename, price.__typename) && Intrinsics.m123810e(this.onInsurtechSpannableText, price.onInsurtechSpannableText);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.onInsurtechSpannableText.hashCode();
        }

        @NotNull
        public String toString() {
            return "Price(__typename=" + this.__typename + ", onInsurtechSpannableText=" + this.onInsurtechSpannableText + ")";
        }
    }

    /* compiled from: InsurtechPriceSummary.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lku/i5$e;", "", "", "__typename", "Lku/y0;", "insurtechButtonFragment", "<init>", "(Ljava/lang/String;Lku/y0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lku/y0;", "()Lku/y0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ku.i5$e, reason: from toString */
    public static final /* data */ class PrimaryAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final InsurtechButtonFragment insurtechButtonFragment;

        public PrimaryAction(@NotNull String __typename, @NotNull InsurtechButtonFragment insurtechButtonFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(insurtechButtonFragment, "insurtechButtonFragment");
            this.__typename = __typename;
            this.insurtechButtonFragment = insurtechButtonFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final InsurtechButtonFragment getInsurtechButtonFragment() {
            return this.insurtechButtonFragment;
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
            if (!(other instanceof PrimaryAction)) {
                return false;
            }
            PrimaryAction primaryAction = (PrimaryAction) other;
            return Intrinsics.m123810e(this.__typename, primaryAction.__typename) && Intrinsics.m123810e(this.insurtechButtonFragment, primaryAction.insurtechButtonFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.insurtechButtonFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "PrimaryAction(__typename=" + this.__typename + ", insurtechButtonFragment=" + this.insurtechButtonFragment + ")";
        }
    }

    public InsurtechPriceSummary(String str, Price price, @NotNull PrimaryAction primaryAction, DialogTrigger dialogTrigger) {
        Intrinsics.checkNotNullParameter(primaryAction, "primaryAction");
        this.priceSummaryId = str;
        this.price = price;
        this.primaryAction = primaryAction;
        this.dialogTrigger = dialogTrigger;
    }

    /* renamed from: a, reason: from getter */
    public final DialogTrigger getDialogTrigger() {
        return this.dialogTrigger;
    }

    /* renamed from: b, reason: from getter */
    public final Price getPrice() {
        return this.price;
    }

    /* renamed from: c, reason: from getter */
    public final String getPriceSummaryId() {
        return this.priceSummaryId;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final PrimaryAction getPrimaryAction() {
        return this.primaryAction;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InsurtechPriceSummary)) {
            return false;
        }
        InsurtechPriceSummary insurtechPriceSummary = (InsurtechPriceSummary) other;
        return Intrinsics.m123810e(this.priceSummaryId, insurtechPriceSummary.priceSummaryId) && Intrinsics.m123810e(this.price, insurtechPriceSummary.price) && Intrinsics.m123810e(this.primaryAction, insurtechPriceSummary.primaryAction) && Intrinsics.m123810e(this.dialogTrigger, insurtechPriceSummary.dialogTrigger);
    }

    public int hashCode() {
        String str = this.priceSummaryId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Price price = this.price;
        int iHashCode2 = (((iHashCode + (price == null ? 0 : price.hashCode())) * 31) + this.primaryAction.hashCode()) * 31;
        DialogTrigger dialogTrigger = this.dialogTrigger;
        return iHashCode2 + (dialogTrigger != null ? dialogTrigger.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "InsurtechPriceSummary(priceSummaryId=" + this.priceSummaryId + ", price=" + this.price + ", primaryAction=" + this.primaryAction + ", dialogTrigger=" + this.dialogTrigger + ")";
    }
}

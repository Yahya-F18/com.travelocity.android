package p415lq;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.yu2;
import org.jetbrains.annotations.NotNull;

/* compiled from: PriceMatchPromiseToggleCard.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001:\u0003\u001a\u001e\"B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b\u0018\u0010&¨\u0006'"}, m122960d2 = {"Llq/nh;", "Lma/m0;", "Llq/nh$a;", "contentSection", "Llq/nh$b;", "headingSection", "", "Llq/nh$c;", "onDisplayAnalytics", "Lmd0/yu2;", "priceMatchPromiseState", "<init>", "(Llq/nh$a;Llq/nh$b;Ljava/util/List;Lmd0/yu2;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Llq/nh$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Llq/nh$a;", "e", "Llq/nh$b;", "b", "()Llq/nh$b;", PhoneLaunchActivity.TAG, "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/List;", "g", "Lmd0/yu2;", "()Lmd0/yu2;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lq.nh, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class PriceMatchPromiseToggleCard implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContentSection contentSection;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final HeadingSection headingSection;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<OnDisplayAnalytic> onDisplayAnalytics;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final yu2 priceMatchPromiseState;

    /* compiled from: PriceMatchPromiseToggleCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Llq/nh$a;", "", "", "__typename", "Llq/dh;", "priceMatchPromiseContentSection", "<init>", "(Ljava/lang/String;Llq/dh;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/dh;", "()Llq/dh;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.nh$a, reason: from toString */
    public static final /* data */ class ContentSection {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final PriceMatchPromiseContentSection priceMatchPromiseContentSection;

        public ContentSection(@NotNull String __typename, @NotNull PriceMatchPromiseContentSection priceMatchPromiseContentSection) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(priceMatchPromiseContentSection, "priceMatchPromiseContentSection");
            this.__typename = __typename;
            this.priceMatchPromiseContentSection = priceMatchPromiseContentSection;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PriceMatchPromiseContentSection getPriceMatchPromiseContentSection() {
            return this.priceMatchPromiseContentSection;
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
            if (!(other instanceof ContentSection)) {
                return false;
            }
            ContentSection contentSection = (ContentSection) other;
            return Intrinsics.m123810e(this.__typename, contentSection.__typename) && Intrinsics.m123810e(this.priceMatchPromiseContentSection, contentSection.priceMatchPromiseContentSection);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.priceMatchPromiseContentSection.hashCode();
        }

        @NotNull
        public String toString() {
            return "ContentSection(__typename=" + this.__typename + ", priceMatchPromiseContentSection=" + this.priceMatchPromiseContentSection + ")";
        }
    }

    /* compiled from: PriceMatchPromiseToggleCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Llq/nh$b;", "", "", "__typename", "Llq/jh;", "priceMatchPromiseHeadingSection", "<init>", "(Ljava/lang/String;Llq/jh;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/jh;", "()Llq/jh;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.nh$b, reason: from toString */
    public static final /* data */ class HeadingSection {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final PriceMatchPromiseHeadingSection priceMatchPromiseHeadingSection;

        public HeadingSection(@NotNull String __typename, @NotNull PriceMatchPromiseHeadingSection priceMatchPromiseHeadingSection) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(priceMatchPromiseHeadingSection, "priceMatchPromiseHeadingSection");
            this.__typename = __typename;
            this.priceMatchPromiseHeadingSection = priceMatchPromiseHeadingSection;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PriceMatchPromiseHeadingSection getPriceMatchPromiseHeadingSection() {
            return this.priceMatchPromiseHeadingSection;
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
            if (!(other instanceof HeadingSection)) {
                return false;
            }
            HeadingSection headingSection = (HeadingSection) other;
            return Intrinsics.m123810e(this.__typename, headingSection.__typename) && Intrinsics.m123810e(this.priceMatchPromiseHeadingSection, headingSection.priceMatchPromiseHeadingSection);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.priceMatchPromiseHeadingSection.hashCode();
        }

        @NotNull
        public String toString() {
            return "HeadingSection(__typename=" + this.__typename + ", priceMatchPromiseHeadingSection=" + this.priceMatchPromiseHeadingSection + ")";
        }
    }

    /* compiled from: PriceMatchPromiseToggleCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Llq/nh$c;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/l;", "()Lke/l;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.nh$c, reason: from toString */
    public static final /* data */ class OnDisplayAnalytic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics clientSideAnalytics;

        public OnDisplayAnalytic(@NotNull String __typename, @NotNull ClientSideAnalytics clientSideAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clientSideAnalytics, "clientSideAnalytics");
            this.__typename = __typename;
            this.clientSideAnalytics = clientSideAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClientSideAnalytics getClientSideAnalytics() {
            return this.clientSideAnalytics;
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
            if (!(other instanceof OnDisplayAnalytic)) {
                return false;
            }
            OnDisplayAnalytic onDisplayAnalytic = (OnDisplayAnalytic) other;
            return Intrinsics.m123810e(this.__typename, onDisplayAnalytic.__typename) && Intrinsics.m123810e(this.clientSideAnalytics, onDisplayAnalytic.clientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnDisplayAnalytic(__typename=" + this.__typename + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
        }
    }

    public PriceMatchPromiseToggleCard(@NotNull ContentSection contentSection, @NotNull HeadingSection headingSection, @NotNull List<OnDisplayAnalytic> onDisplayAnalytics, @NotNull yu2 priceMatchPromiseState) {
        Intrinsics.checkNotNullParameter(contentSection, "contentSection");
        Intrinsics.checkNotNullParameter(headingSection, "headingSection");
        Intrinsics.checkNotNullParameter(onDisplayAnalytics, "onDisplayAnalytics");
        Intrinsics.checkNotNullParameter(priceMatchPromiseState, "priceMatchPromiseState");
        this.contentSection = contentSection;
        this.headingSection = headingSection;
        this.onDisplayAnalytics = onDisplayAnalytics;
        this.priceMatchPromiseState = priceMatchPromiseState;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContentSection getContentSection() {
        return this.contentSection;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final HeadingSection getHeadingSection() {
        return this.headingSection;
    }

    @NotNull
    /* renamed from: c */
    public final List<OnDisplayAnalytic> m141302c() {
        return this.onDisplayAnalytics;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final yu2 getPriceMatchPromiseState() {
        return this.priceMatchPromiseState;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PriceMatchPromiseToggleCard)) {
            return false;
        }
        PriceMatchPromiseToggleCard priceMatchPromiseToggleCard = (PriceMatchPromiseToggleCard) other;
        return Intrinsics.m123810e(this.contentSection, priceMatchPromiseToggleCard.contentSection) && Intrinsics.m123810e(this.headingSection, priceMatchPromiseToggleCard.headingSection) && Intrinsics.m123810e(this.onDisplayAnalytics, priceMatchPromiseToggleCard.onDisplayAnalytics) && this.priceMatchPromiseState == priceMatchPromiseToggleCard.priceMatchPromiseState;
    }

    public int hashCode() {
        return (((((this.contentSection.hashCode() * 31) + this.headingSection.hashCode()) * 31) + this.onDisplayAnalytics.hashCode()) * 31) + this.priceMatchPromiseState.hashCode();
    }

    @NotNull
    public String toString() {
        return "PriceMatchPromiseToggleCard(contentSection=" + this.contentSection + ", headingSection=" + this.headingSection + ", onDisplayAnalytics=" + this.onDisplayAnalytics + ", priceMatchPromiseState=" + this.priceMatchPromiseState + ")";
    }
}

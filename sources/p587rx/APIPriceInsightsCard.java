package p587rx;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import ge.EgdsHeading;
import ge.EgdsSpannableText;
import ge.EgdsStylizedText;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: APIPriceInsightsCard.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b%\b\u0086\b\u0018\u00002\u00020\u0001:\u0014,9:3;<=>\"?@6. 02*$&ABc\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\n\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b&\u0010(\u001a\u0004\b$\u0010)R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u001f\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u001f\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b2\u0010/\u001a\u0004\b*\u00101R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b \u00105R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b.\u00108¨\u0006B"}, m122960d2 = {"Lrx/x0;", "Lma/m0;", "Lrx/x0$b;", Constants.HOTEL_FILTER_ACCESSIBILITY, "Lrx/x0$p;", "header", "Lrx/x0$o;", "forecast", "Lrx/x0$j;", "content", "", "Lrx/x0$l;", "displayAnalyticsList", "Lrx/x0$q;", "onClickAnalyticsList", "Lrx/x0$n;", "errorMessaging", "Lrx/x0$r;", "priceInsightsTrackingToast", "<init>", "(Lrx/x0$b;Lrx/x0$p;Lrx/x0$o;Lrx/x0$j;Ljava/util/List;Ljava/util/List;Lrx/x0$n;Lrx/x0$r;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lrx/x0$b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lrx/x0$b;", "e", "Lrx/x0$p;", PhoneLaunchActivity.TAG, "()Lrx/x0$p;", "Lrx/x0$o;", "()Lrx/x0$o;", "g", "Lrx/x0$j;", "b", "()Lrx/x0$j;", "h", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/List;", "i", "j", "Lrx/x0$n;", "()Lrx/x0$n;", "k", "Lrx/x0$r;", "()Lrx/x0$r;", "p", "o", "l", "q", "n", "r", "t", "s", "m", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rx.x0, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class APIPriceInsightsCard implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final Accessibility accessibility;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final Header header;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final Forecast forecast;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final Content content;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final List<DisplayAnalyticsList> displayAnalyticsList;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final List<OnClickAnalyticsList> onClickAnalyticsList;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final ErrorMessaging errorMessaging;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final PriceInsightsTrackingToast priceInsightsTrackingToast;

    /* compiled from: APIPriceInsightsCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrx/x0$a;", "", "", "__typename", "Lrx/a;", "aPIClientAccessibility", "<init>", "(Ljava/lang/String;Lrx/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lrx/a;", "()Lrx/a;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rx.x0$a, reason: from toString */
    public static final /* data */ class Accessibility1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final APIClientAccessibility aPIClientAccessibility;

        public Accessibility1(@NotNull String __typename, @NotNull APIClientAccessibility aPIClientAccessibility) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(aPIClientAccessibility, "aPIClientAccessibility");
            this.__typename = __typename;
            this.aPIClientAccessibility = aPIClientAccessibility;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final APIClientAccessibility getAPIClientAccessibility() {
            return this.aPIClientAccessibility;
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
            if (!(other instanceof Accessibility1)) {
                return false;
            }
            Accessibility1 accessibility1 = (Accessibility1) other;
            return Intrinsics.m123810e(this.__typename, accessibility1.__typename) && Intrinsics.m123810e(this.aPIClientAccessibility, accessibility1.aPIClientAccessibility);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.aPIClientAccessibility.hashCode();
        }

        @NotNull
        public String toString() {
            return "Accessibility1(__typename=" + this.__typename + ", aPIClientAccessibility=" + this.aPIClientAccessibility + ")";
        }
    }

    /* compiled from: APIPriceInsightsCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrx/x0$b;", "", "", "__typename", "Lrx/a;", "aPIClientAccessibility", "<init>", "(Ljava/lang/String;Lrx/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lrx/a;", "()Lrx/a;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rx.x0$b, reason: from toString */
    public static final /* data */ class Accessibility {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final APIClientAccessibility aPIClientAccessibility;

        public Accessibility(@NotNull String __typename, @NotNull APIClientAccessibility aPIClientAccessibility) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(aPIClientAccessibility, "aPIClientAccessibility");
            this.__typename = __typename;
            this.aPIClientAccessibility = aPIClientAccessibility;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final APIClientAccessibility getAPIClientAccessibility() {
            return this.aPIClientAccessibility;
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
            if (!(other instanceof Accessibility)) {
                return false;
            }
            Accessibility accessibility = (Accessibility) other;
            return Intrinsics.m123810e(this.__typename, accessibility.__typename) && Intrinsics.m123810e(this.aPIClientAccessibility, accessibility.aPIClientAccessibility);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.aPIClientAccessibility.hashCode();
        }

        @NotNull
        public String toString() {
            return "Accessibility(__typename=" + this.__typename + ", aPIClientAccessibility=" + this.aPIClientAccessibility + ")";
        }
    }

    /* compiled from: APIPriceInsightsCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrx/x0$c;", "", "", "__typename", "Lge/g4;", "egdsHeading", "<init>", "(Ljava/lang/String;Lge/g4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/g4;", "()Lge/g4;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rx.x0$c, reason: from toString */
    public static final /* data */ class CardSubHeading {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsHeading egdsHeading;

        public CardSubHeading(@NotNull String __typename, @NotNull EgdsHeading egdsHeading) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsHeading, "egdsHeading");
            this.__typename = __typename;
            this.egdsHeading = egdsHeading;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsHeading getEgdsHeading() {
            return this.egdsHeading;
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
            if (!(other instanceof CardSubHeading)) {
                return false;
            }
            CardSubHeading cardSubHeading = (CardSubHeading) other;
            return Intrinsics.m123810e(this.__typename, cardSubHeading.__typename) && Intrinsics.m123810e(this.egdsHeading, cardSubHeading.egdsHeading);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsHeading.hashCode();
        }

        @NotNull
        public String toString() {
            return "CardSubHeading(__typename=" + this.__typename + ", egdsHeading=" + this.egdsHeading + ")";
        }
    }

    /* compiled from: APIPriceInsightsCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrx/x0$d;", "", "", "__typename", "Lge/g4;", "egdsHeading", "<init>", "(Ljava/lang/String;Lge/g4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/g4;", "()Lge/g4;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rx.x0$d, reason: from toString */
    public static final /* data */ class CardSubTitle {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsHeading egdsHeading;

        public CardSubTitle(@NotNull String __typename, @NotNull EgdsHeading egdsHeading) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsHeading, "egdsHeading");
            this.__typename = __typename;
            this.egdsHeading = egdsHeading;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsHeading getEgdsHeading() {
            return this.egdsHeading;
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
            if (!(other instanceof CardSubTitle)) {
                return false;
            }
            CardSubTitle cardSubTitle = (CardSubTitle) other;
            return Intrinsics.m123810e(this.__typename, cardSubTitle.__typename) && Intrinsics.m123810e(this.egdsHeading, cardSubTitle.egdsHeading);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsHeading.hashCode();
        }

        @NotNull
        public String toString() {
            return "CardSubTitle(__typename=" + this.__typename + ", egdsHeading=" + this.egdsHeading + ")";
        }
    }

    /* compiled from: APIPriceInsightsCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrx/x0$e;", "", "", "__typename", "Lge/c9;", "egdsStylizedText", "<init>", "(Ljava/lang/String;Lge/c9;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/c9;", "()Lge/c9;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rx.x0$e, reason: from toString */
    public static final /* data */ class CardSubTitleDescription {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsStylizedText egdsStylizedText;

        public CardSubTitleDescription(@NotNull String __typename, @NotNull EgdsStylizedText egdsStylizedText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsStylizedText, "egdsStylizedText");
            this.__typename = __typename;
            this.egdsStylizedText = egdsStylizedText;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsStylizedText getEgdsStylizedText() {
            return this.egdsStylizedText;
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
            if (!(other instanceof CardSubTitleDescription)) {
                return false;
            }
            CardSubTitleDescription cardSubTitleDescription = (CardSubTitleDescription) other;
            return Intrinsics.m123810e(this.__typename, cardSubTitleDescription.__typename) && Intrinsics.m123810e(this.egdsStylizedText, cardSubTitleDescription.egdsStylizedText);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsStylizedText.hashCode();
        }

        @NotNull
        public String toString() {
            return "CardSubTitleDescription(__typename=" + this.__typename + ", egdsStylizedText=" + this.egdsStylizedText + ")";
        }
    }

    /* compiled from: APIPriceInsightsCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrx/x0$f;", "", "", "__typename", "Lge/c9;", "egdsStylizedText", "<init>", "(Ljava/lang/String;Lge/c9;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/c9;", "()Lge/c9;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rx.x0$f, reason: from toString */
    public static final /* data */ class CardSubTitleDescriptionText {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsStylizedText egdsStylizedText;

        public CardSubTitleDescriptionText(@NotNull String __typename, @NotNull EgdsStylizedText egdsStylizedText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsStylizedText, "egdsStylizedText");
            this.__typename = __typename;
            this.egdsStylizedText = egdsStylizedText;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsStylizedText getEgdsStylizedText() {
            return this.egdsStylizedText;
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
            if (!(other instanceof CardSubTitleDescriptionText)) {
                return false;
            }
            CardSubTitleDescriptionText cardSubTitleDescriptionText = (CardSubTitleDescriptionText) other;
            return Intrinsics.m123810e(this.__typename, cardSubTitleDescriptionText.__typename) && Intrinsics.m123810e(this.egdsStylizedText, cardSubTitleDescriptionText.egdsStylizedText);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsStylizedText.hashCode();
        }

        @NotNull
        public String toString() {
            return "CardSubTitleDescriptionText(__typename=" + this.__typename + ", egdsStylizedText=" + this.egdsStylizedText + ")";
        }
    }

    /* compiled from: APIPriceInsightsCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrx/x0$g;", "", "", "__typename", "Lge/n7;", "egdsSpannableText", "<init>", "(Ljava/lang/String;Lge/n7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/n7;", "()Lge/n7;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rx.x0$g, reason: from toString */
    public static final /* data */ class CardSubTitleText {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsSpannableText egdsSpannableText;

        public CardSubTitleText(@NotNull String __typename, @NotNull EgdsSpannableText egdsSpannableText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsSpannableText, "egdsSpannableText");
            this.__typename = __typename;
            this.egdsSpannableText = egdsSpannableText;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsSpannableText getEgdsSpannableText() {
            return this.egdsSpannableText;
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
            if (!(other instanceof CardSubTitleText)) {
                return false;
            }
            CardSubTitleText cardSubTitleText = (CardSubTitleText) other;
            return Intrinsics.m123810e(this.__typename, cardSubTitleText.__typename) && Intrinsics.m123810e(this.egdsSpannableText, cardSubTitleText.egdsSpannableText);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsSpannableText.hashCode();
        }

        @NotNull
        public String toString() {
            return "CardSubTitleText(__typename=" + this.__typename + ", egdsSpannableText=" + this.egdsSpannableText + ")";
        }
    }

    /* compiled from: APIPriceInsightsCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrx/x0$h;", "", "", "__typename", "Lge/g4;", "egdsHeading", "<init>", "(Ljava/lang/String;Lge/g4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/g4;", "()Lge/g4;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rx.x0$h, reason: from toString */
    public static final /* data */ class CardTitle {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsHeading egdsHeading;

        public CardTitle(@NotNull String __typename, @NotNull EgdsHeading egdsHeading) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsHeading, "egdsHeading");
            this.__typename = __typename;
            this.egdsHeading = egdsHeading;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsHeading getEgdsHeading() {
            return this.egdsHeading;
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
            if (!(other instanceof CardTitle)) {
                return false;
            }
            CardTitle cardTitle = (CardTitle) other;
            return Intrinsics.m123810e(this.__typename, cardTitle.__typename) && Intrinsics.m123810e(this.egdsHeading, cardTitle.egdsHeading);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsHeading.hashCode();
        }

        @NotNull
        public String toString() {
            return "CardTitle(__typename=" + this.__typename + ", egdsHeading=" + this.egdsHeading + ")";
        }
    }

    /* compiled from: APIPriceInsightsCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrx/x0$i;", "", "", "__typename", "Lge/n7;", "egdsSpannableText", "<init>", "(Ljava/lang/String;Lge/n7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/n7;", "()Lge/n7;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rx.x0$i, reason: from toString */
    public static final /* data */ class CardTitleDescription {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsSpannableText egdsSpannableText;

        public CardTitleDescription(@NotNull String __typename, @NotNull EgdsSpannableText egdsSpannableText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsSpannableText, "egdsSpannableText");
            this.__typename = __typename;
            this.egdsSpannableText = egdsSpannableText;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsSpannableText getEgdsSpannableText() {
            return this.egdsSpannableText;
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
            if (!(other instanceof CardTitleDescription)) {
                return false;
            }
            CardTitleDescription cardTitleDescription = (CardTitleDescription) other;
            return Intrinsics.m123810e(this.__typename, cardTitleDescription.__typename) && Intrinsics.m123810e(this.egdsSpannableText, cardTitleDescription.egdsSpannableText);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsSpannableText.hashCode();
        }

        @NotNull
        public String toString() {
            return "CardTitleDescription(__typename=" + this.__typename + ", egdsSpannableText=" + this.egdsSpannableText + ")";
        }
    }

    /* compiled from: APIPriceInsightsCard.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0016\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lrx/x0$j;", "", "", "__typename", "Lrx/h3;", "aPIPriceInsightsGraphBasedContent", "Lrx/e5;", "aPIPriceInsightsTextBasedContent", "<init>", "(Ljava/lang/String;Lrx/h3;Lrx/e5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lrx/h3;", "()Lrx/h3;", "Lrx/e5;", "()Lrx/e5;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rx.x0$j, reason: from toString */
    public static final /* data */ class Content {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final APIPriceInsightsGraphBasedContent aPIPriceInsightsGraphBasedContent;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final APIPriceInsightsTextBasedContent aPIPriceInsightsTextBasedContent;

        public Content(@NotNull String __typename, APIPriceInsightsGraphBasedContent aPIPriceInsightsGraphBasedContent, APIPriceInsightsTextBasedContent aPIPriceInsightsTextBasedContent) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.aPIPriceInsightsGraphBasedContent = aPIPriceInsightsGraphBasedContent;
            this.aPIPriceInsightsTextBasedContent = aPIPriceInsightsTextBasedContent;
        }

        /* renamed from: a, reason: from getter */
        public final APIPriceInsightsGraphBasedContent getAPIPriceInsightsGraphBasedContent() {
            return this.aPIPriceInsightsGraphBasedContent;
        }

        /* renamed from: b, reason: from getter */
        public final APIPriceInsightsTextBasedContent getAPIPriceInsightsTextBasedContent() {
            return this.aPIPriceInsightsTextBasedContent;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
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
            return Intrinsics.m123810e(this.__typename, content.__typename) && Intrinsics.m123810e(this.aPIPriceInsightsGraphBasedContent, content.aPIPriceInsightsGraphBasedContent) && Intrinsics.m123810e(this.aPIPriceInsightsTextBasedContent, content.aPIPriceInsightsTextBasedContent);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            APIPriceInsightsGraphBasedContent aPIPriceInsightsGraphBasedContent = this.aPIPriceInsightsGraphBasedContent;
            int iHashCode2 = (iHashCode + (aPIPriceInsightsGraphBasedContent == null ? 0 : aPIPriceInsightsGraphBasedContent.hashCode())) * 31;
            APIPriceInsightsTextBasedContent aPIPriceInsightsTextBasedContent = this.aPIPriceInsightsTextBasedContent;
            return iHashCode2 + (aPIPriceInsightsTextBasedContent != null ? aPIPriceInsightsTextBasedContent.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Content(__typename=" + this.__typename + ", aPIPriceInsightsGraphBasedContent=" + this.aPIPriceInsightsGraphBasedContent + ", aPIPriceInsightsTextBasedContent=" + this.aPIPriceInsightsTextBasedContent + ")";
        }
    }

    /* compiled from: APIPriceInsightsCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrx/x0$k;", "", "", "__typename", "Lrx/h1;", "aPIPriceInsightsCardDisclaimerToolTip", "<init>", "(Ljava/lang/String;Lrx/h1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lrx/h1;", "()Lrx/h1;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rx.x0$k, reason: from toString */
    public static final /* data */ class DisclaimerToolTip {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final APIPriceInsightsCardDisclaimerToolTip aPIPriceInsightsCardDisclaimerToolTip;

        public DisclaimerToolTip(@NotNull String __typename, @NotNull APIPriceInsightsCardDisclaimerToolTip aPIPriceInsightsCardDisclaimerToolTip) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(aPIPriceInsightsCardDisclaimerToolTip, "aPIPriceInsightsCardDisclaimerToolTip");
            this.__typename = __typename;
            this.aPIPriceInsightsCardDisclaimerToolTip = aPIPriceInsightsCardDisclaimerToolTip;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final APIPriceInsightsCardDisclaimerToolTip getAPIPriceInsightsCardDisclaimerToolTip() {
            return this.aPIPriceInsightsCardDisclaimerToolTip;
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
            if (!(other instanceof DisclaimerToolTip)) {
                return false;
            }
            DisclaimerToolTip disclaimerToolTip = (DisclaimerToolTip) other;
            return Intrinsics.m123810e(this.__typename, disclaimerToolTip.__typename) && Intrinsics.m123810e(this.aPIPriceInsightsCardDisclaimerToolTip, disclaimerToolTip.aPIPriceInsightsCardDisclaimerToolTip);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.aPIPriceInsightsCardDisclaimerToolTip.hashCode();
        }

        @NotNull
        public String toString() {
            return "DisclaimerToolTip(__typename=" + this.__typename + ", aPIPriceInsightsCardDisclaimerToolTip=" + this.aPIPriceInsightsCardDisclaimerToolTip + ")";
        }
    }

    /* compiled from: APIPriceInsightsCard.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lrx/x0$l;", "", "", "event", UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rx.x0$l, reason: from toString */
    public static final /* data */ class DisplayAnalyticsList {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String event;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String referrerId;

        public DisplayAnalyticsList(@NotNull String event, @NotNull String referrerId) {
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(referrerId, "referrerId");
            this.event = event;
            this.referrerId = referrerId;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getEvent() {
            return this.event;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getReferrerId() {
            return this.referrerId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DisplayAnalyticsList)) {
                return false;
            }
            DisplayAnalyticsList displayAnalyticsList = (DisplayAnalyticsList) other;
            return Intrinsics.m123810e(this.event, displayAnalyticsList.event) && Intrinsics.m123810e(this.referrerId, displayAnalyticsList.referrerId);
        }

        public int hashCode() {
            return (this.event.hashCode() * 31) + this.referrerId.hashCode();
        }

        @NotNull
        public String toString() {
            return "DisplayAnalyticsList(event=" + this.event + ", referrerId=" + this.referrerId + ")";
        }
    }

    /* compiled from: APIPriceInsightsCard.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lrx/x0$m;", "", "", "event", UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rx.x0$m, reason: from toString */
    public static final /* data */ class ErrorAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String event;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String referrerId;

        public ErrorAnalytics(@NotNull String event, @NotNull String referrerId) {
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(referrerId, "referrerId");
            this.event = event;
            this.referrerId = referrerId;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getEvent() {
            return this.event;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getReferrerId() {
            return this.referrerId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ErrorAnalytics)) {
                return false;
            }
            ErrorAnalytics errorAnalytics = (ErrorAnalytics) other;
            return Intrinsics.m123810e(this.event, errorAnalytics.event) && Intrinsics.m123810e(this.referrerId, errorAnalytics.referrerId);
        }

        public int hashCode() {
            return (this.event.hashCode() * 31) + this.referrerId.hashCode();
        }

        @NotNull
        public String toString() {
            return "ErrorAnalytics(event=" + this.event + ", referrerId=" + this.referrerId + ")";
        }
    }

    /* compiled from: APIPriceInsightsCard.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lrx/x0$n;", "", "Lrx/x0$m;", "errorAnalytics", "<init>", "(Lrx/x0$m;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lrx/x0$m;", "()Lrx/x0$m;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rx.x0$n, reason: from toString */
    public static final /* data */ class ErrorMessaging {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final ErrorAnalytics errorAnalytics;

        public ErrorMessaging(@NotNull ErrorAnalytics errorAnalytics) {
            Intrinsics.checkNotNullParameter(errorAnalytics, "errorAnalytics");
            this.errorAnalytics = errorAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ErrorAnalytics getErrorAnalytics() {
            return this.errorAnalytics;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ErrorMessaging) && Intrinsics.m123810e(this.errorAnalytics, ((ErrorMessaging) other).errorAnalytics);
        }

        public int hashCode() {
            return this.errorAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "ErrorMessaging(errorAnalytics=" + this.errorAnalytics + ")";
        }
    }

    /* compiled from: APIPriceInsightsCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrx/x0$o;", "", "", "__typename", "Lrx/p1;", "aPIPriceInsightsCardForecast", "<init>", "(Ljava/lang/String;Lrx/p1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lrx/p1;", "()Lrx/p1;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rx.x0$o, reason: from toString */
    public static final /* data */ class Forecast {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final APIPriceInsightsCardForecast aPIPriceInsightsCardForecast;

        public Forecast(@NotNull String __typename, @NotNull APIPriceInsightsCardForecast aPIPriceInsightsCardForecast) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(aPIPriceInsightsCardForecast, "aPIPriceInsightsCardForecast");
            this.__typename = __typename;
            this.aPIPriceInsightsCardForecast = aPIPriceInsightsCardForecast;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final APIPriceInsightsCardForecast getAPIPriceInsightsCardForecast() {
            return this.aPIPriceInsightsCardForecast;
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
            if (!(other instanceof Forecast)) {
                return false;
            }
            Forecast forecast = (Forecast) other;
            return Intrinsics.m123810e(this.__typename, forecast.__typename) && Intrinsics.m123810e(this.aPIPriceInsightsCardForecast, forecast.aPIPriceInsightsCardForecast);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.aPIPriceInsightsCardForecast.hashCode();
        }

        @NotNull
        public String toString() {
            return "Forecast(__typename=" + this.__typename + ", aPIPriceInsightsCardForecast=" + this.aPIPriceInsightsCardForecast + ")";
        }
    }

    /* compiled from: APIPriceInsightsCard.kt */
    @Metadata(m122959d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b)\b\u0086\b\u0018\u00002\u00020\u0001Bk\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\"\u0010#R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b$\u0010&R \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b'\u0010(\u0012\u0004\b+\u0010,\u001a\u0004\b)\u0010*R \u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b-\u0010.\u0012\u0004\b1\u0010,\u001a\u0004\b/\u00100R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R \u0010\r\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b:\u0010;\u0012\u0004\b=\u0010,\u001a\u0004\b-\u0010<R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b8\u0010>\u001a\u0004\b'\u0010?R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\b@\u0010BR\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b4\u0010C\u001a\u0004\b:\u0010DR \u0010\u0015\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b/\u0010E\u0012\u0004\bG\u0010,\u001a\u0004\b2\u0010FR\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\b)\u0010H\u001a\u0004\b6\u0010I¨\u0006J"}, m122960d2 = {"Lrx/x0$p;", "", "Lrx/x0$a;", Constants.HOTEL_FILTER_ACCESSIBILITY, "Lrx/x0$t;", "titleText", "Lrx/x0$s;", "subTitleText", "Lrx/x0$k;", "disclaimerToolTip", "Lrx/x0$h;", "cardTitle", "Lrx/x0$d;", "cardSubTitle", "Lrx/x0$c;", "cardSubHeading", "Lrx/x0$i;", "cardTitleDescription", "Lrx/x0$g;", "cardSubTitleText", "Lrx/x0$e;", "cardSubTitleDescription", "Lrx/x0$f;", "cardSubTitleDescriptionText", "<init>", "(Lrx/x0$a;Lrx/x0$t;Lrx/x0$s;Lrx/x0$k;Lrx/x0$h;Lrx/x0$d;Lrx/x0$c;Lrx/x0$i;Lrx/x0$g;Lrx/x0$e;Lrx/x0$f;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lrx/x0$a;", "()Lrx/x0$a;", "b", "Lrx/x0$t;", "k", "()Lrx/x0$t;", "getTitleText$annotations", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lrx/x0$s;", "j", "()Lrx/x0$s;", "getSubTitleText$annotations", "d", "Lrx/x0$k;", "i", "()Lrx/x0$k;", "e", "Lrx/x0$h;", "g", "()Lrx/x0$h;", PhoneLaunchActivity.TAG, "Lrx/x0$d;", "()Lrx/x0$d;", "getCardSubTitle$annotations", "Lrx/x0$c;", "()Lrx/x0$c;", "h", "Lrx/x0$i;", "()Lrx/x0$i;", "Lrx/x0$g;", "()Lrx/x0$g;", "Lrx/x0$e;", "()Lrx/x0$e;", "getCardSubTitleDescription$annotations", "Lrx/x0$f;", "()Lrx/x0$f;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rx.x0$p, reason: from toString */
    public static final /* data */ class Header {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final Accessibility1 accessibility;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TitleText titleText;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final SubTitleText subTitleText;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final DisclaimerToolTip disclaimerToolTip;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final CardTitle cardTitle;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        @NotNull
        public final CardSubTitle cardSubTitle;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final CardSubHeading cardSubHeading;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        public final CardTitleDescription cardTitleDescription;

        /* renamed from: i, reason: from kotlin metadata and from toString */
        public final CardSubTitleText cardSubTitleText;

        /* renamed from: j, reason: from kotlin metadata and from toString */
        @NotNull
        public final CardSubTitleDescription cardSubTitleDescription;

        /* renamed from: k, reason: from kotlin metadata and from toString */
        public final CardSubTitleDescriptionText cardSubTitleDescriptionText;

        public Header(Accessibility1 accessibility1, @NotNull TitleText titleText, @NotNull SubTitleText subTitleText, DisclaimerToolTip disclaimerToolTip, @NotNull CardTitle cardTitle, @NotNull CardSubTitle cardSubTitle, CardSubHeading cardSubHeading, CardTitleDescription cardTitleDescription, CardSubTitleText cardSubTitleText, @NotNull CardSubTitleDescription cardSubTitleDescription, CardSubTitleDescriptionText cardSubTitleDescriptionText) {
            Intrinsics.checkNotNullParameter(titleText, "titleText");
            Intrinsics.checkNotNullParameter(subTitleText, "subTitleText");
            Intrinsics.checkNotNullParameter(cardTitle, "cardTitle");
            Intrinsics.checkNotNullParameter(cardSubTitle, "cardSubTitle");
            Intrinsics.checkNotNullParameter(cardSubTitleDescription, "cardSubTitleDescription");
            this.accessibility = accessibility1;
            this.titleText = titleText;
            this.subTitleText = subTitleText;
            this.disclaimerToolTip = disclaimerToolTip;
            this.cardTitle = cardTitle;
            this.cardSubTitle = cardSubTitle;
            this.cardSubHeading = cardSubHeading;
            this.cardTitleDescription = cardTitleDescription;
            this.cardSubTitleText = cardSubTitleText;
            this.cardSubTitleDescription = cardSubTitleDescription;
            this.cardSubTitleDescriptionText = cardSubTitleDescriptionText;
        }

        /* renamed from: a, reason: from getter */
        public final Accessibility1 getAccessibility() {
            return this.accessibility;
        }

        /* renamed from: b, reason: from getter */
        public final CardSubHeading getCardSubHeading() {
            return this.cardSubHeading;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final CardSubTitle getCardSubTitle() {
            return this.cardSubTitle;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final CardSubTitleDescription getCardSubTitleDescription() {
            return this.cardSubTitleDescription;
        }

        /* renamed from: e, reason: from getter */
        public final CardSubTitleDescriptionText getCardSubTitleDescriptionText() {
            return this.cardSubTitleDescriptionText;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Header)) {
                return false;
            }
            Header header = (Header) other;
            return Intrinsics.m123810e(this.accessibility, header.accessibility) && Intrinsics.m123810e(this.titleText, header.titleText) && Intrinsics.m123810e(this.subTitleText, header.subTitleText) && Intrinsics.m123810e(this.disclaimerToolTip, header.disclaimerToolTip) && Intrinsics.m123810e(this.cardTitle, header.cardTitle) && Intrinsics.m123810e(this.cardSubTitle, header.cardSubTitle) && Intrinsics.m123810e(this.cardSubHeading, header.cardSubHeading) && Intrinsics.m123810e(this.cardTitleDescription, header.cardTitleDescription) && Intrinsics.m123810e(this.cardSubTitleText, header.cardSubTitleText) && Intrinsics.m123810e(this.cardSubTitleDescription, header.cardSubTitleDescription) && Intrinsics.m123810e(this.cardSubTitleDescriptionText, header.cardSubTitleDescriptionText);
        }

        /* renamed from: f, reason: from getter */
        public final CardSubTitleText getCardSubTitleText() {
            return this.cardSubTitleText;
        }

        @NotNull
        /* renamed from: g, reason: from getter */
        public final CardTitle getCardTitle() {
            return this.cardTitle;
        }

        /* renamed from: h, reason: from getter */
        public final CardTitleDescription getCardTitleDescription() {
            return this.cardTitleDescription;
        }

        public int hashCode() {
            Accessibility1 accessibility1 = this.accessibility;
            int iHashCode = (((((accessibility1 == null ? 0 : accessibility1.hashCode()) * 31) + this.titleText.hashCode()) * 31) + this.subTitleText.hashCode()) * 31;
            DisclaimerToolTip disclaimerToolTip = this.disclaimerToolTip;
            int iHashCode2 = (((((iHashCode + (disclaimerToolTip == null ? 0 : disclaimerToolTip.hashCode())) * 31) + this.cardTitle.hashCode()) * 31) + this.cardSubTitle.hashCode()) * 31;
            CardSubHeading cardSubHeading = this.cardSubHeading;
            int iHashCode3 = (iHashCode2 + (cardSubHeading == null ? 0 : cardSubHeading.hashCode())) * 31;
            CardTitleDescription cardTitleDescription = this.cardTitleDescription;
            int iHashCode4 = (iHashCode3 + (cardTitleDescription == null ? 0 : cardTitleDescription.hashCode())) * 31;
            CardSubTitleText cardSubTitleText = this.cardSubTitleText;
            int iHashCode5 = (((iHashCode4 + (cardSubTitleText == null ? 0 : cardSubTitleText.hashCode())) * 31) + this.cardSubTitleDescription.hashCode()) * 31;
            CardSubTitleDescriptionText cardSubTitleDescriptionText = this.cardSubTitleDescriptionText;
            return iHashCode5 + (cardSubTitleDescriptionText != null ? cardSubTitleDescriptionText.hashCode() : 0);
        }

        /* renamed from: i, reason: from getter */
        public final DisclaimerToolTip getDisclaimerToolTip() {
            return this.disclaimerToolTip;
        }

        @NotNull
        /* renamed from: j, reason: from getter */
        public final SubTitleText getSubTitleText() {
            return this.subTitleText;
        }

        @NotNull
        /* renamed from: k, reason: from getter */
        public final TitleText getTitleText() {
            return this.titleText;
        }

        @NotNull
        public String toString() {
            return "Header(accessibility=" + this.accessibility + ", titleText=" + this.titleText + ", subTitleText=" + this.subTitleText + ", disclaimerToolTip=" + this.disclaimerToolTip + ", cardTitle=" + this.cardTitle + ", cardSubTitle=" + this.cardSubTitle + ", cardSubHeading=" + this.cardSubHeading + ", cardTitleDescription=" + this.cardTitleDescription + ", cardSubTitleText=" + this.cardSubTitleText + ", cardSubTitleDescription=" + this.cardSubTitleDescription + ", cardSubTitleDescriptionText=" + this.cardSubTitleDescriptionText + ")";
        }
    }

    /* compiled from: APIPriceInsightsCard.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lrx/x0$q;", "", "", UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rx.x0$q, reason: from toString */
    public static final /* data */ class OnClickAnalyticsList {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String linkName;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String referrerId;

        public OnClickAnalyticsList(@NotNull String linkName, @NotNull String referrerId) {
            Intrinsics.checkNotNullParameter(linkName, "linkName");
            Intrinsics.checkNotNullParameter(referrerId, "referrerId");
            this.linkName = linkName;
            this.referrerId = referrerId;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getLinkName() {
            return this.linkName;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getReferrerId() {
            return this.referrerId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnClickAnalyticsList)) {
                return false;
            }
            OnClickAnalyticsList onClickAnalyticsList = (OnClickAnalyticsList) other;
            return Intrinsics.m123810e(this.linkName, onClickAnalyticsList.linkName) && Intrinsics.m123810e(this.referrerId, onClickAnalyticsList.referrerId);
        }

        public int hashCode() {
            return (this.linkName.hashCode() * 31) + this.referrerId.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnClickAnalyticsList(linkName=" + this.linkName + ", referrerId=" + this.referrerId + ")";
        }
    }

    /* compiled from: APIPriceInsightsCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrx/x0$r;", "", "", "__typename", "Lrx/pb;", "priceInsightsTrackingToast", "<init>", "(Ljava/lang/String;Lrx/pb;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lrx/pb;", "()Lrx/pb;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rx.x0$r, reason: from toString */
    public static final /* data */ class PriceInsightsTrackingToast {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final p587rx.PriceInsightsTrackingToast priceInsightsTrackingToast;

        public PriceInsightsTrackingToast(@NotNull String __typename, @NotNull p587rx.PriceInsightsTrackingToast priceInsightsTrackingToast) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(priceInsightsTrackingToast, "priceInsightsTrackingToast");
            this.__typename = __typename;
            this.priceInsightsTrackingToast = priceInsightsTrackingToast;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final p587rx.PriceInsightsTrackingToast getPriceInsightsTrackingToast() {
            return this.priceInsightsTrackingToast;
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
            if (!(other instanceof PriceInsightsTrackingToast)) {
                return false;
            }
            PriceInsightsTrackingToast priceInsightsTrackingToast = (PriceInsightsTrackingToast) other;
            return Intrinsics.m123810e(this.__typename, priceInsightsTrackingToast.__typename) && Intrinsics.m123810e(this.priceInsightsTrackingToast, priceInsightsTrackingToast.priceInsightsTrackingToast);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.priceInsightsTrackingToast.hashCode();
        }

        @NotNull
        public String toString() {
            return "PriceInsightsTrackingToast(__typename=" + this.__typename + ", priceInsightsTrackingToast=" + this.priceInsightsTrackingToast + ")";
        }
    }

    /* compiled from: APIPriceInsightsCard.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lrx/x0$s;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rx.x0$s, reason: from toString */
    public static final /* data */ class SubTitleText {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        public SubTitleText(@NotNull String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.text = text;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SubTitleText) && Intrinsics.m123810e(this.text, ((SubTitleText) other).text);
        }

        public int hashCode() {
            return this.text.hashCode();
        }

        @NotNull
        public String toString() {
            return "SubTitleText(text=" + this.text + ")";
        }
    }

    /* compiled from: APIPriceInsightsCard.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lrx/x0$t;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rx.x0$t, reason: from toString */
    public static final /* data */ class TitleText {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        public TitleText(@NotNull String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.text = text;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TitleText) && Intrinsics.m123810e(this.text, ((TitleText) other).text);
        }

        public int hashCode() {
            return this.text.hashCode();
        }

        @NotNull
        public String toString() {
            return "TitleText(text=" + this.text + ")";
        }
    }

    public APIPriceInsightsCard(Accessibility accessibility, Header header, Forecast forecast, Content content, List<DisplayAnalyticsList> list, List<OnClickAnalyticsList> list2, ErrorMessaging errorMessaging, PriceInsightsTrackingToast priceInsightsTrackingToast) {
        this.accessibility = accessibility;
        this.header = header;
        this.forecast = forecast;
        this.content = content;
        this.displayAnalyticsList = list;
        this.onClickAnalyticsList = list2;
        this.errorMessaging = errorMessaging;
        this.priceInsightsTrackingToast = priceInsightsTrackingToast;
    }

    /* renamed from: a, reason: from getter */
    public final Accessibility getAccessibility() {
        return this.accessibility;
    }

    /* renamed from: b, reason: from getter */
    public final Content getContent() {
        return this.content;
    }

    /* renamed from: c */
    public final List<DisplayAnalyticsList> m209150c() {
        return this.displayAnalyticsList;
    }

    /* renamed from: d, reason: from getter */
    public final ErrorMessaging getErrorMessaging() {
        return this.errorMessaging;
    }

    /* renamed from: e, reason: from getter */
    public final Forecast getForecast() {
        return this.forecast;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof APIPriceInsightsCard)) {
            return false;
        }
        APIPriceInsightsCard aPIPriceInsightsCard = (APIPriceInsightsCard) other;
        return Intrinsics.m123810e(this.accessibility, aPIPriceInsightsCard.accessibility) && Intrinsics.m123810e(this.header, aPIPriceInsightsCard.header) && Intrinsics.m123810e(this.forecast, aPIPriceInsightsCard.forecast) && Intrinsics.m123810e(this.content, aPIPriceInsightsCard.content) && Intrinsics.m123810e(this.displayAnalyticsList, aPIPriceInsightsCard.displayAnalyticsList) && Intrinsics.m123810e(this.onClickAnalyticsList, aPIPriceInsightsCard.onClickAnalyticsList) && Intrinsics.m123810e(this.errorMessaging, aPIPriceInsightsCard.errorMessaging) && Intrinsics.m123810e(this.priceInsightsTrackingToast, aPIPriceInsightsCard.priceInsightsTrackingToast);
    }

    /* renamed from: f, reason: from getter */
    public final Header getHeader() {
        return this.header;
    }

    /* renamed from: g */
    public final List<OnClickAnalyticsList> m209154g() {
        return this.onClickAnalyticsList;
    }

    /* renamed from: h, reason: from getter */
    public final PriceInsightsTrackingToast getPriceInsightsTrackingToast() {
        return this.priceInsightsTrackingToast;
    }

    public int hashCode() {
        Accessibility accessibility = this.accessibility;
        int iHashCode = (accessibility == null ? 0 : accessibility.hashCode()) * 31;
        Header header = this.header;
        int iHashCode2 = (iHashCode + (header == null ? 0 : header.hashCode())) * 31;
        Forecast forecast = this.forecast;
        int iHashCode3 = (iHashCode2 + (forecast == null ? 0 : forecast.hashCode())) * 31;
        Content content = this.content;
        int iHashCode4 = (iHashCode3 + (content == null ? 0 : content.hashCode())) * 31;
        List<DisplayAnalyticsList> list = this.displayAnalyticsList;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        List<OnClickAnalyticsList> list2 = this.onClickAnalyticsList;
        int iHashCode6 = (iHashCode5 + (list2 == null ? 0 : list2.hashCode())) * 31;
        ErrorMessaging errorMessaging = this.errorMessaging;
        int iHashCode7 = (iHashCode6 + (errorMessaging == null ? 0 : errorMessaging.hashCode())) * 31;
        PriceInsightsTrackingToast priceInsightsTrackingToast = this.priceInsightsTrackingToast;
        return iHashCode7 + (priceInsightsTrackingToast != null ? priceInsightsTrackingToast.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "APIPriceInsightsCard(accessibility=" + this.accessibility + ", header=" + this.header + ", forecast=" + this.forecast + ", content=" + this.content + ", displayAnalyticsList=" + this.displayAnalyticsList + ", onClickAnalyticsList=" + this.onClickAnalyticsList + ", errorMessaging=" + this.errorMessaging + ", priceInsightsTrackingToast=" + this.priceInsightsTrackingToast + ")";
    }
}

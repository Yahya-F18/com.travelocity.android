package p714wr;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsEgdsStylizedText;
import p415lq.UIGraphicFragment;
import p783yo.FlightsSpannableText;

/* compiled from: FlightsCategorizedListItem.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001a\b\u0086\b\u0018\u00002\u00020\u0001:\u0005\u00135!\u001f#BY\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u000b¢\u0006\u0004\b\u0011\u0010\u0012Jr\u0010\u0013\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000bHÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b\u001f\u0010%R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b#\u0010(R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b)\u0010+R\"\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b,\u0010-\u0012\u0004\b.\u0010/\u001a\u0004\b&\u0010\u0016R\u0019\u0010\r\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b0\u0010-\u001a\u0004\b,\u0010\u0016R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b0\u00103R\u0017\u0010\u0010\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b4\u0010-\u001a\u0004\b1\u0010\u0016¨\u00066"}, m122960d2 = {"Lwr/t4;", "Lma/m0;", "", "Lwr/t4$a;", "displayAnalytics", "Lwr/t4$b;", "graphic", "Lwr/t4$c;", "primary", "Lwr/t4$d;", "secondaryContent", "", "secondary", "tertiary", "Lwr/t4$e;", "tertiaryContent", "__typename", "<init>", "(Ljava/util/List;Lwr/t4$b;Lwr/t4$c;Lwr/t4$d;Ljava/lang/String;Ljava/lang/String;Lwr/t4$e;Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;Lwr/t4$b;Lwr/t4$c;Lwr/t4$d;Ljava/lang/String;Ljava/lang/String;Lwr/t4$e;Ljava/lang/String;)Lwr/t4;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/List;", "e", "Lwr/t4$b;", "()Lwr/t4$b;", PhoneLaunchActivity.TAG, "Lwr/t4$c;", "()Lwr/t4$c;", "g", "Lwr/t4$d;", "()Lwr/t4$d;", "h", "Ljava/lang/String;", "getSecondary$annotations", "()V", "i", "j", "Lwr/t4$e;", "()Lwr/t4$e;", "k", "b", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wr.t4, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class FlightsCategorizedListItem implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final List<DisplayAnalytic> displayAnalytics;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final Graphic graphic;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final Primary primary;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final SecondaryContent secondaryContent;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final String secondary;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final String tertiary;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final TertiaryContent tertiaryContent;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* compiled from: FlightsCategorizedListItem.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwr/t4$a;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/l;", "()Lke/l;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.t4$a, reason: from toString */
    public static final /* data */ class DisplayAnalytic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics clientSideAnalytics;

        public DisplayAnalytic(@NotNull String __typename, @NotNull ClientSideAnalytics clientSideAnalytics) {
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
            if (!(other instanceof DisplayAnalytic)) {
                return false;
            }
            DisplayAnalytic displayAnalytic = (DisplayAnalytic) other;
            return Intrinsics.m123810e(this.__typename, displayAnalytic.__typename) && Intrinsics.m123810e(this.clientSideAnalytics, displayAnalytic.clientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "DisplayAnalytic(__typename=" + this.__typename + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
        }
    }

    /* compiled from: FlightsCategorizedListItem.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwr/t4$b;", "", "", "__typename", "Llq/fi;", "uIGraphicFragment", "<init>", "(Ljava/lang/String;Llq/fi;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/fi;", "()Llq/fi;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.t4$b, reason: from toString */
    public static final /* data */ class Graphic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UIGraphicFragment uIGraphicFragment;

        public Graphic(@NotNull String __typename, @NotNull UIGraphicFragment uIGraphicFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(uIGraphicFragment, "uIGraphicFragment");
            this.__typename = __typename;
            this.uIGraphicFragment = uIGraphicFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UIGraphicFragment getUIGraphicFragment() {
            return this.uIGraphicFragment;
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
            if (!(other instanceof Graphic)) {
                return false;
            }
            Graphic graphic = (Graphic) other;
            return Intrinsics.m123810e(this.__typename, graphic.__typename) && Intrinsics.m123810e(this.uIGraphicFragment, graphic.uIGraphicFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.uIGraphicFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Graphic(__typename=" + this.__typename + ", uIGraphicFragment=" + this.uIGraphicFragment + ")";
        }
    }

    /* compiled from: FlightsCategorizedListItem.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwr/t4$c;", "", "", "__typename", "Lyo/a;", "flightsSpannableText", "<init>", "(Ljava/lang/String;Lyo/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lyo/a;", "()Lyo/a;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.t4$c, reason: from toString */
    public static final /* data */ class Primary {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsSpannableText flightsSpannableText;

        public Primary(@NotNull String __typename, @NotNull FlightsSpannableText flightsSpannableText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsSpannableText, "flightsSpannableText");
            this.__typename = __typename;
            this.flightsSpannableText = flightsSpannableText;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsSpannableText getFlightsSpannableText() {
            return this.flightsSpannableText;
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
            if (!(other instanceof Primary)) {
                return false;
            }
            Primary primary = (Primary) other;
            return Intrinsics.m123810e(this.__typename, primary.__typename) && Intrinsics.m123810e(this.flightsSpannableText, primary.flightsSpannableText);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsSpannableText.hashCode();
        }

        @NotNull
        public String toString() {
            return "Primary(__typename=" + this.__typename + ", flightsSpannableText=" + this.flightsSpannableText + ")";
        }
    }

    /* compiled from: FlightsCategorizedListItem.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwr/t4$d;", "", "", "__typename", "Lyo/a;", "flightsSpannableText", "<init>", "(Ljava/lang/String;Lyo/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lyo/a;", "()Lyo/a;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.t4$d, reason: from toString */
    public static final /* data */ class SecondaryContent {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsSpannableText flightsSpannableText;

        public SecondaryContent(@NotNull String __typename, @NotNull FlightsSpannableText flightsSpannableText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsSpannableText, "flightsSpannableText");
            this.__typename = __typename;
            this.flightsSpannableText = flightsSpannableText;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsSpannableText getFlightsSpannableText() {
            return this.flightsSpannableText;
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
            if (!(other instanceof SecondaryContent)) {
                return false;
            }
            SecondaryContent secondaryContent = (SecondaryContent) other;
            return Intrinsics.m123810e(this.__typename, secondaryContent.__typename) && Intrinsics.m123810e(this.flightsSpannableText, secondaryContent.flightsSpannableText);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsSpannableText.hashCode();
        }

        @NotNull
        public String toString() {
            return "SecondaryContent(__typename=" + this.__typename + ", flightsSpannableText=" + this.flightsSpannableText + ")";
        }
    }

    /* compiled from: FlightsCategorizedListItem.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwr/t4$e;", "", "", "__typename", "Llq/m5;", "flightsEgdsStylizedText", "<init>", "(Ljava/lang/String;Llq/m5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/m5;", "()Llq/m5;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.t4$e, reason: from toString */
    public static final /* data */ class TertiaryContent {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsEgdsStylizedText flightsEgdsStylizedText;

        public TertiaryContent(@NotNull String __typename, @NotNull FlightsEgdsStylizedText flightsEgdsStylizedText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsEgdsStylizedText, "flightsEgdsStylizedText");
            this.__typename = __typename;
            this.flightsEgdsStylizedText = flightsEgdsStylizedText;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsEgdsStylizedText getFlightsEgdsStylizedText() {
            return this.flightsEgdsStylizedText;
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
            if (!(other instanceof TertiaryContent)) {
                return false;
            }
            TertiaryContent tertiaryContent = (TertiaryContent) other;
            return Intrinsics.m123810e(this.__typename, tertiaryContent.__typename) && Intrinsics.m123810e(this.flightsEgdsStylizedText, tertiaryContent.flightsEgdsStylizedText);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsEgdsStylizedText.hashCode();
        }

        @NotNull
        public String toString() {
            return "TertiaryContent(__typename=" + this.__typename + ", flightsEgdsStylizedText=" + this.flightsEgdsStylizedText + ")";
        }
    }

    public FlightsCategorizedListItem(List<DisplayAnalytic> list, Graphic graphic, @NotNull Primary primary, SecondaryContent secondaryContent, String str, String str2, TertiaryContent tertiaryContent, @NotNull String __typename) {
        Intrinsics.checkNotNullParameter(primary, "primary");
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.displayAnalytics = list;
        this.graphic = graphic;
        this.primary = primary;
        this.secondaryContent = secondaryContent;
        this.secondary = str;
        this.tertiary = str2;
        this.tertiaryContent = tertiaryContent;
        this.__typename = __typename;
    }

    /* renamed from: b */
    public static /* synthetic */ FlightsCategorizedListItem m255132b(FlightsCategorizedListItem flightsCategorizedListItem, List list, Graphic graphic, Primary primary, SecondaryContent secondaryContent, String str, String str2, TertiaryContent tertiaryContent, String str3, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            list = flightsCategorizedListItem.displayAnalytics;
        }
        if ((i14 & 2) != 0) {
            graphic = flightsCategorizedListItem.graphic;
        }
        if ((i14 & 4) != 0) {
            primary = flightsCategorizedListItem.primary;
        }
        if ((i14 & 8) != 0) {
            secondaryContent = flightsCategorizedListItem.secondaryContent;
        }
        if ((i14 & 16) != 0) {
            str = flightsCategorizedListItem.secondary;
        }
        if ((i14 & 32) != 0) {
            str2 = flightsCategorizedListItem.tertiary;
        }
        if ((i14 & 64) != 0) {
            tertiaryContent = flightsCategorizedListItem.tertiaryContent;
        }
        if ((i14 & 128) != 0) {
            str3 = flightsCategorizedListItem.__typename;
        }
        TertiaryContent tertiaryContent2 = tertiaryContent;
        String str4 = str3;
        String str5 = str;
        String str6 = str2;
        return flightsCategorizedListItem.m255133a(list, graphic, primary, secondaryContent, str5, str6, tertiaryContent2, str4);
    }

    @NotNull
    /* renamed from: a */
    public final FlightsCategorizedListItem m255133a(List<DisplayAnalytic> displayAnalytics, Graphic graphic, @NotNull Primary primary, SecondaryContent secondaryContent, String secondary, String tertiary, TertiaryContent tertiaryContent, @NotNull String __typename) {
        Intrinsics.checkNotNullParameter(primary, "primary");
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        return new FlightsCategorizedListItem(displayAnalytics, graphic, primary, secondaryContent, secondary, tertiary, tertiaryContent, __typename);
    }

    /* renamed from: c */
    public final List<DisplayAnalytic> m255134c() {
        return this.displayAnalytics;
    }

    /* renamed from: d, reason: from getter */
    public final Graphic getGraphic() {
        return this.graphic;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final Primary getPrimary() {
        return this.primary;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsCategorizedListItem)) {
            return false;
        }
        FlightsCategorizedListItem flightsCategorizedListItem = (FlightsCategorizedListItem) other;
        return Intrinsics.m123810e(this.displayAnalytics, flightsCategorizedListItem.displayAnalytics) && Intrinsics.m123810e(this.graphic, flightsCategorizedListItem.graphic) && Intrinsics.m123810e(this.primary, flightsCategorizedListItem.primary) && Intrinsics.m123810e(this.secondaryContent, flightsCategorizedListItem.secondaryContent) && Intrinsics.m123810e(this.secondary, flightsCategorizedListItem.secondary) && Intrinsics.m123810e(this.tertiary, flightsCategorizedListItem.tertiary) && Intrinsics.m123810e(this.tertiaryContent, flightsCategorizedListItem.tertiaryContent) && Intrinsics.m123810e(this.__typename, flightsCategorizedListItem.__typename);
    }

    /* renamed from: f, reason: from getter */
    public final String getSecondary() {
        return this.secondary;
    }

    /* renamed from: g, reason: from getter */
    public final SecondaryContent getSecondaryContent() {
        return this.secondaryContent;
    }

    /* renamed from: h, reason: from getter */
    public final String getTertiary() {
        return this.tertiary;
    }

    public int hashCode() {
        List<DisplayAnalytic> list = this.displayAnalytics;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Graphic graphic = this.graphic;
        int iHashCode2 = (((iHashCode + (graphic == null ? 0 : graphic.hashCode())) * 31) + this.primary.hashCode()) * 31;
        SecondaryContent secondaryContent = this.secondaryContent;
        int iHashCode3 = (iHashCode2 + (secondaryContent == null ? 0 : secondaryContent.hashCode())) * 31;
        String str = this.secondary;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.tertiary;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        TertiaryContent tertiaryContent = this.tertiaryContent;
        return ((iHashCode5 + (tertiaryContent != null ? tertiaryContent.hashCode() : 0)) * 31) + this.__typename.hashCode();
    }

    /* renamed from: i, reason: from getter */
    public final TertiaryContent getTertiaryContent() {
        return this.tertiaryContent;
    }

    @NotNull
    /* renamed from: j, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    @NotNull
    public String toString() {
        return "FlightsCategorizedListItem(displayAnalytics=" + this.displayAnalytics + ", graphic=" + this.graphic + ", primary=" + this.primary + ", secondaryContent=" + this.secondaryContent + ", secondary=" + this.secondary + ", tertiary=" + this.tertiary + ", tertiaryContent=" + this.tertiaryContent + ", __typename=" + this.__typename + ")";
    }
}

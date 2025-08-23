package p650uq;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import p415lq.EGDSButtonFragment;

/* compiled from: FlightsOneClickFareUpgradeLoadedFragment.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001a\b\u0087\b\u0018\u00002\u00020\u0001:\u0007'\u001f%2!\u001d+BQ\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b!\u0010#R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001f\u0010$\u001a\u0004\b%\u0010&R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b'\u0010\u0017R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b\u001d\u0010/R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103¨\u00064"}, m122960d2 = {"Luq/i0;", "Lma/m0;", "", "Luq/i0$g;", "oneClickFareUpgradeCard", "Luq/i0$f;", "oneClickFareUpgrade", "Luq/i0$a;", "actionToast", "", "scrollIndex", "Luq/i0$c;", "flightsMaximumAmenitiesCount", "Luq/i0$e;", "lastSelectedOfferTokensInformation", "Luq/i0$d;", "headerSectionForSplit", "<init>", "(Ljava/util/List;Luq/i0$f;Luq/i0$a;ILuq/i0$c;Luq/i0$e;Luq/i0$d;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/util/List;", PhoneLaunchActivity.TAG, "()Ljava/util/List;", "e", "Luq/i0$f;", "()Luq/i0$f;", "Luq/i0$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Luq/i0$a;", "g", "I", "h", "Luq/i0$c;", "b", "()Luq/i0$c;", "i", "Luq/i0$e;", "()Luq/i0$e;", "j", "Luq/i0$d;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Luq/i0$d;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: uq.i0, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class FlightsOneClickFareUpgradeLoadedFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final List<OneClickFareUpgradeCard> oneClickFareUpgradeCard;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final OneClickFareUpgrade oneClickFareUpgrade;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final ActionToast actionToast;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final int scrollIndex;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final FlightsMaximumAmenitiesCount flightsMaximumAmenitiesCount;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final LastSelectedOfferTokensInformation lastSelectedOfferTokensInformation;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final HeaderSectionForSplit headerSectionForSplit;

    /* compiled from: FlightsOneClickFareUpgradeLoadedFragment.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0015\u0010\nR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Luq/i0$a;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "egdsElementId", "Luq/i0$b;", "button", "<init>", "(Ljava/lang/String;Ljava/lang/String;Luq/i0$b;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Luq/i0$b;", "()Luq/i0$b;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: uq.i0$a, reason: from toString */
    public static final /* data */ class ActionToast {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String egdsElementId;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final Button button;

        public ActionToast(@NotNull String text, String str, Button button) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.text = text;
            this.egdsElementId = str;
            this.button = button;
        }

        /* renamed from: a, reason: from getter */
        public final Button getButton() {
            return this.button;
        }

        /* renamed from: b, reason: from getter */
        public final String getEgdsElementId() {
            return this.egdsElementId;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ActionToast)) {
                return false;
            }
            ActionToast actionToast = (ActionToast) other;
            return Intrinsics.m123810e(this.text, actionToast.text) && Intrinsics.m123810e(this.egdsElementId, actionToast.egdsElementId) && Intrinsics.m123810e(this.button, actionToast.button);
        }

        public int hashCode() {
            int iHashCode = this.text.hashCode() * 31;
            String str = this.egdsElementId;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            Button button = this.button;
            return iHashCode2 + (button != null ? button.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ActionToast(text=" + this.text + ", egdsElementId=" + this.egdsElementId + ", button=" + this.button + ")";
        }
    }

    /* compiled from: FlightsOneClickFareUpgradeLoadedFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Luq/i0$b;", "", "", "__typename", "Llq/f0;", "eGDSButtonFragment", "<init>", "(Ljava/lang/String;Llq/f0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/f0;", "()Llq/f0;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: uq.i0$b, reason: from toString */
    public static final /* data */ class Button {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EGDSButtonFragment eGDSButtonFragment;

        public Button(@NotNull String __typename, @NotNull EGDSButtonFragment eGDSButtonFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(eGDSButtonFragment, "eGDSButtonFragment");
            this.__typename = __typename;
            this.eGDSButtonFragment = eGDSButtonFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EGDSButtonFragment getEGDSButtonFragment() {
            return this.eGDSButtonFragment;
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
            if (!(other instanceof Button)) {
                return false;
            }
            Button button = (Button) other;
            return Intrinsics.m123810e(this.__typename, button.__typename) && Intrinsics.m123810e(this.eGDSButtonFragment, button.eGDSButtonFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.eGDSButtonFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Button(__typename=" + this.__typename + ", eGDSButtonFragment=" + this.eGDSButtonFragment + ")";
        }
    }

    /* compiled from: FlightsOneClickFareUpgradeLoadedFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Luq/i0$c;", "", "", "__typename", "Luq/g;", "flightsMaximumAmenitiesCount", "<init>", "(Ljava/lang/String;Luq/g;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Luq/g;", "()Luq/g;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: uq.i0$c, reason: from toString */
    public static final /* data */ class FlightsMaximumAmenitiesCount {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final p650uq.FlightsMaximumAmenitiesCount flightsMaximumAmenitiesCount;

        public FlightsMaximumAmenitiesCount(@NotNull String __typename, @NotNull p650uq.FlightsMaximumAmenitiesCount flightsMaximumAmenitiesCount) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsMaximumAmenitiesCount, "flightsMaximumAmenitiesCount");
            this.__typename = __typename;
            this.flightsMaximumAmenitiesCount = flightsMaximumAmenitiesCount;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final p650uq.FlightsMaximumAmenitiesCount getFlightsMaximumAmenitiesCount() {
            return this.flightsMaximumAmenitiesCount;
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
            if (!(other instanceof FlightsMaximumAmenitiesCount)) {
                return false;
            }
            FlightsMaximumAmenitiesCount flightsMaximumAmenitiesCount = (FlightsMaximumAmenitiesCount) other;
            return Intrinsics.m123810e(this.__typename, flightsMaximumAmenitiesCount.__typename) && Intrinsics.m123810e(this.flightsMaximumAmenitiesCount, flightsMaximumAmenitiesCount.flightsMaximumAmenitiesCount);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsMaximumAmenitiesCount.hashCode();
        }

        @NotNull
        public String toString() {
            return "FlightsMaximumAmenitiesCount(__typename=" + this.__typename + ", flightsMaximumAmenitiesCount=" + this.flightsMaximumAmenitiesCount + ")";
        }
    }

    /* compiled from: FlightsOneClickFareUpgradeLoadedFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Luq/i0$d;", "", "", "__typename", "Luq/d1;", "oCUSplitTicketBannerFragment", "<init>", "(Ljava/lang/String;Luq/d1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Luq/d1;", "()Luq/d1;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: uq.i0$d, reason: from toString */
    public static final /* data */ class HeaderSectionForSplit {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OCUSplitTicketBannerFragment oCUSplitTicketBannerFragment;

        public HeaderSectionForSplit(@NotNull String __typename, @NotNull OCUSplitTicketBannerFragment oCUSplitTicketBannerFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(oCUSplitTicketBannerFragment, "oCUSplitTicketBannerFragment");
            this.__typename = __typename;
            this.oCUSplitTicketBannerFragment = oCUSplitTicketBannerFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OCUSplitTicketBannerFragment getOCUSplitTicketBannerFragment() {
            return this.oCUSplitTicketBannerFragment;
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
            if (!(other instanceof HeaderSectionForSplit)) {
                return false;
            }
            HeaderSectionForSplit headerSectionForSplit = (HeaderSectionForSplit) other;
            return Intrinsics.m123810e(this.__typename, headerSectionForSplit.__typename) && Intrinsics.m123810e(this.oCUSplitTicketBannerFragment, headerSectionForSplit.oCUSplitTicketBannerFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.oCUSplitTicketBannerFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "HeaderSectionForSplit(__typename=" + this.__typename + ", oCUSplitTicketBannerFragment=" + this.oCUSplitTicketBannerFragment + ")";
        }
    }

    /* compiled from: FlightsOneClickFareUpgradeLoadedFragment.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, m122960d2 = {"Luq/i0$e;", "", "", "lastChangedOfferToken", "lastSelectedOfferToken", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: uq.i0$e, reason: from toString */
    public static final /* data */ class LastSelectedOfferTokensInformation {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String lastChangedOfferToken;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String lastSelectedOfferToken;

        public LastSelectedOfferTokensInformation(String str, String str2) {
            this.lastChangedOfferToken = str;
            this.lastSelectedOfferToken = str2;
        }

        /* renamed from: a, reason: from getter */
        public final String getLastChangedOfferToken() {
            return this.lastChangedOfferToken;
        }

        /* renamed from: b, reason: from getter */
        public final String getLastSelectedOfferToken() {
            return this.lastSelectedOfferToken;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LastSelectedOfferTokensInformation)) {
                return false;
            }
            LastSelectedOfferTokensInformation lastSelectedOfferTokensInformation = (LastSelectedOfferTokensInformation) other;
            return Intrinsics.m123810e(this.lastChangedOfferToken, lastSelectedOfferTokensInformation.lastChangedOfferToken) && Intrinsics.m123810e(this.lastSelectedOfferToken, lastSelectedOfferTokensInformation.lastSelectedOfferToken);
        }

        public int hashCode() {
            String str = this.lastChangedOfferToken;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.lastSelectedOfferToken;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "LastSelectedOfferTokensInformation(lastChangedOfferToken=" + this.lastChangedOfferToken + ", lastSelectedOfferToken=" + this.lastSelectedOfferToken + ")";
        }
    }

    /* compiled from: FlightsOneClickFareUpgradeLoadedFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Luq/i0$f;", "", "", "__typename", "Luq/d0;", "flightsOneClickFareUpgradeFragment", "<init>", "(Ljava/lang/String;Luq/d0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Luq/d0;", "()Luq/d0;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: uq.i0$f, reason: from toString */
    public static final /* data */ class OneClickFareUpgrade {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsOneClickFareUpgradeFragment flightsOneClickFareUpgradeFragment;

        public OneClickFareUpgrade(@NotNull String __typename, @NotNull FlightsOneClickFareUpgradeFragment flightsOneClickFareUpgradeFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsOneClickFareUpgradeFragment, "flightsOneClickFareUpgradeFragment");
            this.__typename = __typename;
            this.flightsOneClickFareUpgradeFragment = flightsOneClickFareUpgradeFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsOneClickFareUpgradeFragment getFlightsOneClickFareUpgradeFragment() {
            return this.flightsOneClickFareUpgradeFragment;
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
            if (!(other instanceof OneClickFareUpgrade)) {
                return false;
            }
            OneClickFareUpgrade oneClickFareUpgrade = (OneClickFareUpgrade) other;
            return Intrinsics.m123810e(this.__typename, oneClickFareUpgrade.__typename) && Intrinsics.m123810e(this.flightsOneClickFareUpgradeFragment, oneClickFareUpgrade.flightsOneClickFareUpgradeFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsOneClickFareUpgradeFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "OneClickFareUpgrade(__typename=" + this.__typename + ", flightsOneClickFareUpgradeFragment=" + this.flightsOneClickFareUpgradeFragment + ")";
        }
    }

    /* compiled from: FlightsOneClickFareUpgradeLoadedFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Luq/i0$g;", "", "", "__typename", "Luq/i;", "flightsOneClickFareUpgradeCardLoadedFragment", "<init>", "(Ljava/lang/String;Luq/i;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Luq/i;", "()Luq/i;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: uq.i0$g, reason: from toString */
    public static final /* data */ class OneClickFareUpgradeCard {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsOneClickFareUpgradeCardLoadedFragment flightsOneClickFareUpgradeCardLoadedFragment;

        public OneClickFareUpgradeCard(@NotNull String __typename, @NotNull FlightsOneClickFareUpgradeCardLoadedFragment flightsOneClickFareUpgradeCardLoadedFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsOneClickFareUpgradeCardLoadedFragment, "flightsOneClickFareUpgradeCardLoadedFragment");
            this.__typename = __typename;
            this.flightsOneClickFareUpgradeCardLoadedFragment = flightsOneClickFareUpgradeCardLoadedFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsOneClickFareUpgradeCardLoadedFragment getFlightsOneClickFareUpgradeCardLoadedFragment() {
            return this.flightsOneClickFareUpgradeCardLoadedFragment;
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
            if (!(other instanceof OneClickFareUpgradeCard)) {
                return false;
            }
            OneClickFareUpgradeCard oneClickFareUpgradeCard = (OneClickFareUpgradeCard) other;
            return Intrinsics.m123810e(this.__typename, oneClickFareUpgradeCard.__typename) && Intrinsics.m123810e(this.flightsOneClickFareUpgradeCardLoadedFragment, oneClickFareUpgradeCard.flightsOneClickFareUpgradeCardLoadedFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsOneClickFareUpgradeCardLoadedFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "OneClickFareUpgradeCard(__typename=" + this.__typename + ", flightsOneClickFareUpgradeCardLoadedFragment=" + this.flightsOneClickFareUpgradeCardLoadedFragment + ")";
        }
    }

    public FlightsOneClickFareUpgradeLoadedFragment(List<OneClickFareUpgradeCard> list, OneClickFareUpgrade oneClickFareUpgrade, ActionToast actionToast, int i14, FlightsMaximumAmenitiesCount flightsMaximumAmenitiesCount, LastSelectedOfferTokensInformation lastSelectedOfferTokensInformation, HeaderSectionForSplit headerSectionForSplit) {
        this.oneClickFareUpgradeCard = list;
        this.oneClickFareUpgrade = oneClickFareUpgrade;
        this.actionToast = actionToast;
        this.scrollIndex = i14;
        this.flightsMaximumAmenitiesCount = flightsMaximumAmenitiesCount;
        this.lastSelectedOfferTokensInformation = lastSelectedOfferTokensInformation;
        this.headerSectionForSplit = headerSectionForSplit;
    }

    /* renamed from: a, reason: from getter */
    public final ActionToast getActionToast() {
        return this.actionToast;
    }

    /* renamed from: b, reason: from getter */
    public final FlightsMaximumAmenitiesCount getFlightsMaximumAmenitiesCount() {
        return this.flightsMaximumAmenitiesCount;
    }

    /* renamed from: c, reason: from getter */
    public final HeaderSectionForSplit getHeaderSectionForSplit() {
        return this.headerSectionForSplit;
    }

    /* renamed from: d, reason: from getter */
    public final LastSelectedOfferTokensInformation getLastSelectedOfferTokensInformation() {
        return this.lastSelectedOfferTokensInformation;
    }

    /* renamed from: e, reason: from getter */
    public final OneClickFareUpgrade getOneClickFareUpgrade() {
        return this.oneClickFareUpgrade;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsOneClickFareUpgradeLoadedFragment)) {
            return false;
        }
        FlightsOneClickFareUpgradeLoadedFragment flightsOneClickFareUpgradeLoadedFragment = (FlightsOneClickFareUpgradeLoadedFragment) other;
        return Intrinsics.m123810e(this.oneClickFareUpgradeCard, flightsOneClickFareUpgradeLoadedFragment.oneClickFareUpgradeCard) && Intrinsics.m123810e(this.oneClickFareUpgrade, flightsOneClickFareUpgradeLoadedFragment.oneClickFareUpgrade) && Intrinsics.m123810e(this.actionToast, flightsOneClickFareUpgradeLoadedFragment.actionToast) && this.scrollIndex == flightsOneClickFareUpgradeLoadedFragment.scrollIndex && Intrinsics.m123810e(this.flightsMaximumAmenitiesCount, flightsOneClickFareUpgradeLoadedFragment.flightsMaximumAmenitiesCount) && Intrinsics.m123810e(this.lastSelectedOfferTokensInformation, flightsOneClickFareUpgradeLoadedFragment.lastSelectedOfferTokensInformation) && Intrinsics.m123810e(this.headerSectionForSplit, flightsOneClickFareUpgradeLoadedFragment.headerSectionForSplit);
    }

    /* renamed from: f */
    public final List<OneClickFareUpgradeCard> m238565f() {
        return this.oneClickFareUpgradeCard;
    }

    /* renamed from: g, reason: from getter */
    public final int getScrollIndex() {
        return this.scrollIndex;
    }

    public int hashCode() {
        List<OneClickFareUpgradeCard> list = this.oneClickFareUpgradeCard;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        OneClickFareUpgrade oneClickFareUpgrade = this.oneClickFareUpgrade;
        int iHashCode2 = (iHashCode + (oneClickFareUpgrade == null ? 0 : oneClickFareUpgrade.hashCode())) * 31;
        ActionToast actionToast = this.actionToast;
        int iHashCode3 = (((iHashCode2 + (actionToast == null ? 0 : actionToast.hashCode())) * 31) + Integer.hashCode(this.scrollIndex)) * 31;
        FlightsMaximumAmenitiesCount flightsMaximumAmenitiesCount = this.flightsMaximumAmenitiesCount;
        int iHashCode4 = (iHashCode3 + (flightsMaximumAmenitiesCount == null ? 0 : flightsMaximumAmenitiesCount.hashCode())) * 31;
        LastSelectedOfferTokensInformation lastSelectedOfferTokensInformation = this.lastSelectedOfferTokensInformation;
        int iHashCode5 = (iHashCode4 + (lastSelectedOfferTokensInformation == null ? 0 : lastSelectedOfferTokensInformation.hashCode())) * 31;
        HeaderSectionForSplit headerSectionForSplit = this.headerSectionForSplit;
        return iHashCode5 + (headerSectionForSplit != null ? headerSectionForSplit.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FlightsOneClickFareUpgradeLoadedFragment(oneClickFareUpgradeCard=" + this.oneClickFareUpgradeCard + ", oneClickFareUpgrade=" + this.oneClickFareUpgrade + ", actionToast=" + this.actionToast + ", scrollIndex=" + this.scrollIndex + ", flightsMaximumAmenitiesCount=" + this.flightsMaximumAmenitiesCount + ", lastSelectedOfferTokensInformation=" + this.lastSelectedOfferTokensInformation + ", headerSectionForSplit=" + this.headerSectionForSplit + ")";
    }
}

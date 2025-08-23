package p488or;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import p415lq.EGDSButtonFragment;

/* compiled from: FlightsOneClickRefundabilityFareUpgradeCardFragment.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001:\u0004\u0017\u001d\u0019#B3\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u0017\u0010\u0011R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$¨\u0006%"}, m122960d2 = {"Lor/a;", "Lma/m0;", "", "Lor/a$d;", "oneClickFareUpgradeCard", "Lor/a$a;", "actionToast", "", "scrollIndex", "Lor/a$c;", "lastSelectedOfferTokensInformation", "<init>", "(Ljava/util/List;Lor/a$a;ILor/a$c;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/List;", "e", "Lor/a$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lor/a$a;", PhoneLaunchActivity.TAG, "I", "g", "Lor/a$c;", "b", "()Lor/a$c;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: or.a, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class FlightsOneClickRefundabilityFareUpgradeCardFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final List<OneClickFareUpgradeCard> oneClickFareUpgradeCard;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final ActionToast actionToast;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final int scrollIndex;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final LastSelectedOfferTokensInformation lastSelectedOfferTokensInformation;

    /* compiled from: FlightsOneClickRefundabilityFareUpgradeCardFragment.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0015\u0010\nR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lor/a$a;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "egdsElementId", "Lor/a$b;", "button", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lor/a$b;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lor/a$b;", "()Lor/a$b;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: or.a$a, reason: from toString */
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

    /* compiled from: FlightsOneClickRefundabilityFareUpgradeCardFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lor/a$b;", "", "", "__typename", "Llq/f0;", "eGDSButtonFragment", "<init>", "(Ljava/lang/String;Llq/f0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/f0;", "()Llq/f0;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: or.a$b, reason: from toString */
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

    /* compiled from: FlightsOneClickRefundabilityFareUpgradeCardFragment.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lor/a$c;", "", "", "lastChangedOfferToken", "lastSelectedOfferToken", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: or.a$c, reason: from toString */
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

    /* compiled from: FlightsOneClickRefundabilityFareUpgradeCardFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lor/a$d;", "", "", "__typename", "Lor/g;", "flightsOneClickRefundabilityFareUpgradeCardLoadedFragment", "<init>", "(Ljava/lang/String;Lor/g;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lor/g;", "()Lor/g;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: or.a$d, reason: from toString */
    public static final /* data */ class OneClickFareUpgradeCard {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsOneClickRefundabilityFareUpgradeCardLoadedFragment flightsOneClickRefundabilityFareUpgradeCardLoadedFragment;

        public OneClickFareUpgradeCard(@NotNull String __typename, @NotNull FlightsOneClickRefundabilityFareUpgradeCardLoadedFragment flightsOneClickRefundabilityFareUpgradeCardLoadedFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsOneClickRefundabilityFareUpgradeCardLoadedFragment, "flightsOneClickRefundabilityFareUpgradeCardLoadedFragment");
            this.__typename = __typename;
            this.flightsOneClickRefundabilityFareUpgradeCardLoadedFragment = flightsOneClickRefundabilityFareUpgradeCardLoadedFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsOneClickRefundabilityFareUpgradeCardLoadedFragment getFlightsOneClickRefundabilityFareUpgradeCardLoadedFragment() {
            return this.flightsOneClickRefundabilityFareUpgradeCardLoadedFragment;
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
            return Intrinsics.m123810e(this.__typename, oneClickFareUpgradeCard.__typename) && Intrinsics.m123810e(this.flightsOneClickRefundabilityFareUpgradeCardLoadedFragment, oneClickFareUpgradeCard.flightsOneClickRefundabilityFareUpgradeCardLoadedFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsOneClickRefundabilityFareUpgradeCardLoadedFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "OneClickFareUpgradeCard(__typename=" + this.__typename + ", flightsOneClickRefundabilityFareUpgradeCardLoadedFragment=" + this.flightsOneClickRefundabilityFareUpgradeCardLoadedFragment + ")";
        }
    }

    public FlightsOneClickRefundabilityFareUpgradeCardFragment(List<OneClickFareUpgradeCard> list, ActionToast actionToast, int i14, LastSelectedOfferTokensInformation lastSelectedOfferTokensInformation) {
        this.oneClickFareUpgradeCard = list;
        this.actionToast = actionToast;
        this.scrollIndex = i14;
        this.lastSelectedOfferTokensInformation = lastSelectedOfferTokensInformation;
    }

    /* renamed from: a, reason: from getter */
    public final ActionToast getActionToast() {
        return this.actionToast;
    }

    /* renamed from: b, reason: from getter */
    public final LastSelectedOfferTokensInformation getLastSelectedOfferTokensInformation() {
        return this.lastSelectedOfferTokensInformation;
    }

    /* renamed from: c */
    public final List<OneClickFareUpgradeCard> m182218c() {
        return this.oneClickFareUpgradeCard;
    }

    /* renamed from: d, reason: from getter */
    public final int getScrollIndex() {
        return this.scrollIndex;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsOneClickRefundabilityFareUpgradeCardFragment)) {
            return false;
        }
        FlightsOneClickRefundabilityFareUpgradeCardFragment flightsOneClickRefundabilityFareUpgradeCardFragment = (FlightsOneClickRefundabilityFareUpgradeCardFragment) other;
        return Intrinsics.m123810e(this.oneClickFareUpgradeCard, flightsOneClickRefundabilityFareUpgradeCardFragment.oneClickFareUpgradeCard) && Intrinsics.m123810e(this.actionToast, flightsOneClickRefundabilityFareUpgradeCardFragment.actionToast) && this.scrollIndex == flightsOneClickRefundabilityFareUpgradeCardFragment.scrollIndex && Intrinsics.m123810e(this.lastSelectedOfferTokensInformation, flightsOneClickRefundabilityFareUpgradeCardFragment.lastSelectedOfferTokensInformation);
    }

    public int hashCode() {
        List<OneClickFareUpgradeCard> list = this.oneClickFareUpgradeCard;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        ActionToast actionToast = this.actionToast;
        int iHashCode2 = (((iHashCode + (actionToast == null ? 0 : actionToast.hashCode())) * 31) + Integer.hashCode(this.scrollIndex)) * 31;
        LastSelectedOfferTokensInformation lastSelectedOfferTokensInformation = this.lastSelectedOfferTokensInformation;
        return iHashCode2 + (lastSelectedOfferTokensInformation != null ? lastSelectedOfferTokensInformation.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FlightsOneClickRefundabilityFareUpgradeCardFragment(oneClickFareUpgradeCard=" + this.oneClickFareUpgradeCard + ", actionToast=" + this.actionToast + ", scrollIndex=" + this.scrollIndex + ", lastSelectedOfferTokensInformation=" + this.lastSelectedOfferTokensInformation + ")";
    }
}

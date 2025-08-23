package p415lq;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import mp.FlightsBagExperienceActionLinkFragment;
import mp.FlightsBagSizeAndWeightLimitSheetFragment;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsAncillaryCardFragment.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001b\b\u0087\b\u0018\u00002\u00020\u0001:\u0006\u001d$(,\u001f\"BS\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010!R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b\"\u00100R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b&\u00103R\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b4\u0010\u001e\u001a\u0004\b*\u0010\u0014¨\u00065"}, m122960d2 = {"Llq/s2;", "Lma/m0;", "", "heading", "Llq/s2$d;", "highlightMessage", "Llq/s2$b;", "content", "Llq/s2$c;", "expandToggle", "Llq/s2$a;", "action", "Llq/s2$e;", "infoLink", "Llq/s2$f;", "sheetContent", "__typename", "<init>", "(Ljava/lang/String;Llq/s2$d;Llq/s2$b;Llq/s2$c;Llq/s2$a;Llq/s2$e;Llq/s2$f;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "e", "Llq/s2$d;", "()Llq/s2$d;", PhoneLaunchActivity.TAG, "Llq/s2$b;", "b", "()Llq/s2$b;", "g", "Llq/s2$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Llq/s2$c;", "h", "Llq/s2$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Llq/s2$a;", "i", "Llq/s2$e;", "()Llq/s2$e;", "j", "Llq/s2$f;", "()Llq/s2$f;", "k", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lq.s2, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class FlightsAncillaryCardFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String heading;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final HighlightMessage highlightMessage;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final Content content;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final ExpandToggle expandToggle;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final Action action;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final InfoLink infoLink;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final SheetContent sheetContent;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* compiled from: FlightsAncillaryCardFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Llq/s2$a;", "", "", "__typename", "Llq/j5;", "flightsDialogTriggerFragment", "<init>", "(Ljava/lang/String;Llq/j5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/j5;", "()Llq/j5;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.s2$a, reason: from toString */
    public static final /* data */ class Action {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsDialogTriggerFragment flightsDialogTriggerFragment;

        public Action(@NotNull String __typename, @NotNull FlightsDialogTriggerFragment flightsDialogTriggerFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsDialogTriggerFragment, "flightsDialogTriggerFragment");
            this.__typename = __typename;
            this.flightsDialogTriggerFragment = flightsDialogTriggerFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsDialogTriggerFragment getFlightsDialogTriggerFragment() {
            return this.flightsDialogTriggerFragment;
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
            if (!(other instanceof Action)) {
                return false;
            }
            Action action = (Action) other;
            return Intrinsics.m123810e(this.__typename, action.__typename) && Intrinsics.m123810e(this.flightsDialogTriggerFragment, action.flightsDialogTriggerFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsDialogTriggerFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Action(__typename=" + this.__typename + ", flightsDialogTriggerFragment=" + this.flightsDialogTriggerFragment + ")";
        }
    }

    /* compiled from: FlightsAncillaryCardFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Llq/s2$b;", "", "", "__typename", "Llq/u3;", "flightsCategorizedListFragment", "<init>", "(Ljava/lang/String;Llq/u3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/u3;", "()Llq/u3;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.s2$b, reason: from toString */
    public static final /* data */ class Content {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsCategorizedListFragment flightsCategorizedListFragment;

        public Content(@NotNull String __typename, @NotNull FlightsCategorizedListFragment flightsCategorizedListFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsCategorizedListFragment, "flightsCategorizedListFragment");
            this.__typename = __typename;
            this.flightsCategorizedListFragment = flightsCategorizedListFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsCategorizedListFragment getFlightsCategorizedListFragment() {
            return this.flightsCategorizedListFragment;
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
            return Intrinsics.m123810e(this.__typename, content.__typename) && Intrinsics.m123810e(this.flightsCategorizedListFragment, content.flightsCategorizedListFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsCategorizedListFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Content(__typename=" + this.__typename + ", flightsCategorizedListFragment=" + this.flightsCategorizedListFragment + ")";
        }
    }

    /* compiled from: FlightsAncillaryCardFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Llq/s2$c;", "", "", "__typename", "Llq/o0;", "eGDSExpandoPeekFragment", "<init>", "(Ljava/lang/String;Llq/o0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/o0;", "()Llq/o0;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.s2$c, reason: from toString */
    public static final /* data */ class ExpandToggle {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EGDSExpandoPeekFragment eGDSExpandoPeekFragment;

        public ExpandToggle(@NotNull String __typename, @NotNull EGDSExpandoPeekFragment eGDSExpandoPeekFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(eGDSExpandoPeekFragment, "eGDSExpandoPeekFragment");
            this.__typename = __typename;
            this.eGDSExpandoPeekFragment = eGDSExpandoPeekFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EGDSExpandoPeekFragment getEGDSExpandoPeekFragment() {
            return this.eGDSExpandoPeekFragment;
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
            if (!(other instanceof ExpandToggle)) {
                return false;
            }
            ExpandToggle expandToggle = (ExpandToggle) other;
            return Intrinsics.m123810e(this.__typename, expandToggle.__typename) && Intrinsics.m123810e(this.eGDSExpandoPeekFragment, expandToggle.eGDSExpandoPeekFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.eGDSExpandoPeekFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "ExpandToggle(__typename=" + this.__typename + ", eGDSExpandoPeekFragment=" + this.eGDSExpandoPeekFragment + ")";
        }
    }

    /* compiled from: FlightsAncillaryCardFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Llq/s2$d;", "", "", "__typename", "Llq/x0;", "eGDSTextFragment", "<init>", "(Ljava/lang/String;Llq/x0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/x0;", "()Llq/x0;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.s2$d, reason: from toString */
    public static final /* data */ class HighlightMessage {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EGDSTextFragment eGDSTextFragment;

        public HighlightMessage(@NotNull String __typename, @NotNull EGDSTextFragment eGDSTextFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(eGDSTextFragment, "eGDSTextFragment");
            this.__typename = __typename;
            this.eGDSTextFragment = eGDSTextFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EGDSTextFragment getEGDSTextFragment() {
            return this.eGDSTextFragment;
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
            if (!(other instanceof HighlightMessage)) {
                return false;
            }
            HighlightMessage highlightMessage = (HighlightMessage) other;
            return Intrinsics.m123810e(this.__typename, highlightMessage.__typename) && Intrinsics.m123810e(this.eGDSTextFragment, highlightMessage.eGDSTextFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.eGDSTextFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "HighlightMessage(__typename=" + this.__typename + ", eGDSTextFragment=" + this.eGDSTextFragment + ")";
        }
    }

    /* compiled from: FlightsAncillaryCardFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Llq/s2$e;", "", "", "__typename", "Lmp/c1;", "flightsBagExperienceActionLinkFragment", "<init>", "(Ljava/lang/String;Lmp/c1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lmp/c1;", "()Lmp/c1;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.s2$e, reason: from toString */
    public static final /* data */ class InfoLink {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsBagExperienceActionLinkFragment flightsBagExperienceActionLinkFragment;

        public InfoLink(@NotNull String __typename, @NotNull FlightsBagExperienceActionLinkFragment flightsBagExperienceActionLinkFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsBagExperienceActionLinkFragment, "flightsBagExperienceActionLinkFragment");
            this.__typename = __typename;
            this.flightsBagExperienceActionLinkFragment = flightsBagExperienceActionLinkFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsBagExperienceActionLinkFragment getFlightsBagExperienceActionLinkFragment() {
            return this.flightsBagExperienceActionLinkFragment;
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
            if (!(other instanceof InfoLink)) {
                return false;
            }
            InfoLink infoLink = (InfoLink) other;
            return Intrinsics.m123810e(this.__typename, infoLink.__typename) && Intrinsics.m123810e(this.flightsBagExperienceActionLinkFragment, infoLink.flightsBagExperienceActionLinkFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsBagExperienceActionLinkFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "InfoLink(__typename=" + this.__typename + ", flightsBagExperienceActionLinkFragment=" + this.flightsBagExperienceActionLinkFragment + ")";
        }
    }

    /* compiled from: FlightsAncillaryCardFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Llq/s2$f;", "", "", "__typename", "Lmp/w1;", "flightsBagSizeAndWeightLimitSheetFragment", "<init>", "(Ljava/lang/String;Lmp/w1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lmp/w1;", "()Lmp/w1;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.s2$f, reason: from toString */
    public static final /* data */ class SheetContent {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsBagSizeAndWeightLimitSheetFragment flightsBagSizeAndWeightLimitSheetFragment;

        public SheetContent(@NotNull String __typename, @NotNull FlightsBagSizeAndWeightLimitSheetFragment flightsBagSizeAndWeightLimitSheetFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsBagSizeAndWeightLimitSheetFragment, "flightsBagSizeAndWeightLimitSheetFragment");
            this.__typename = __typename;
            this.flightsBagSizeAndWeightLimitSheetFragment = flightsBagSizeAndWeightLimitSheetFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsBagSizeAndWeightLimitSheetFragment getFlightsBagSizeAndWeightLimitSheetFragment() {
            return this.flightsBagSizeAndWeightLimitSheetFragment;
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
            if (!(other instanceof SheetContent)) {
                return false;
            }
            SheetContent sheetContent = (SheetContent) other;
            return Intrinsics.m123810e(this.__typename, sheetContent.__typename) && Intrinsics.m123810e(this.flightsBagSizeAndWeightLimitSheetFragment, sheetContent.flightsBagSizeAndWeightLimitSheetFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsBagSizeAndWeightLimitSheetFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "SheetContent(__typename=" + this.__typename + ", flightsBagSizeAndWeightLimitSheetFragment=" + this.flightsBagSizeAndWeightLimitSheetFragment + ")";
        }
    }

    public FlightsAncillaryCardFragment(@NotNull String heading, HighlightMessage highlightMessage, Content content, ExpandToggle expandToggle, Action action, InfoLink infoLink, SheetContent sheetContent, @NotNull String __typename) {
        Intrinsics.checkNotNullParameter(heading, "heading");
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.heading = heading;
        this.highlightMessage = highlightMessage;
        this.content = content;
        this.expandToggle = expandToggle;
        this.action = action;
        this.infoLink = infoLink;
        this.sheetContent = sheetContent;
        this.__typename = __typename;
    }

    /* renamed from: a, reason: from getter */
    public final Action getAction() {
        return this.action;
    }

    /* renamed from: b, reason: from getter */
    public final Content getContent() {
        return this.content;
    }

    /* renamed from: c, reason: from getter */
    public final ExpandToggle getExpandToggle() {
        return this.expandToggle;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getHeading() {
        return this.heading;
    }

    /* renamed from: e, reason: from getter */
    public final HighlightMessage getHighlightMessage() {
        return this.highlightMessage;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsAncillaryCardFragment)) {
            return false;
        }
        FlightsAncillaryCardFragment flightsAncillaryCardFragment = (FlightsAncillaryCardFragment) other;
        return Intrinsics.m123810e(this.heading, flightsAncillaryCardFragment.heading) && Intrinsics.m123810e(this.highlightMessage, flightsAncillaryCardFragment.highlightMessage) && Intrinsics.m123810e(this.content, flightsAncillaryCardFragment.content) && Intrinsics.m123810e(this.expandToggle, flightsAncillaryCardFragment.expandToggle) && Intrinsics.m123810e(this.action, flightsAncillaryCardFragment.action) && Intrinsics.m123810e(this.infoLink, flightsAncillaryCardFragment.infoLink) && Intrinsics.m123810e(this.sheetContent, flightsAncillaryCardFragment.sheetContent) && Intrinsics.m123810e(this.__typename, flightsAncillaryCardFragment.__typename);
    }

    /* renamed from: f, reason: from getter */
    public final InfoLink getInfoLink() {
        return this.infoLink;
    }

    /* renamed from: g, reason: from getter */
    public final SheetContent getSheetContent() {
        return this.sheetContent;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public int hashCode() {
        int iHashCode = this.heading.hashCode() * 31;
        HighlightMessage highlightMessage = this.highlightMessage;
        int iHashCode2 = (iHashCode + (highlightMessage == null ? 0 : highlightMessage.hashCode())) * 31;
        Content content = this.content;
        int iHashCode3 = (iHashCode2 + (content == null ? 0 : content.hashCode())) * 31;
        ExpandToggle expandToggle = this.expandToggle;
        int iHashCode4 = (iHashCode3 + (expandToggle == null ? 0 : expandToggle.hashCode())) * 31;
        Action action = this.action;
        int iHashCode5 = (iHashCode4 + (action == null ? 0 : action.hashCode())) * 31;
        InfoLink infoLink = this.infoLink;
        int iHashCode6 = (iHashCode5 + (infoLink == null ? 0 : infoLink.hashCode())) * 31;
        SheetContent sheetContent = this.sheetContent;
        return ((iHashCode6 + (sheetContent != null ? sheetContent.hashCode() : 0)) * 31) + this.__typename.hashCode();
    }

    @NotNull
    public String toString() {
        return "FlightsAncillaryCardFragment(heading=" + this.heading + ", highlightMessage=" + this.highlightMessage + ", content=" + this.content + ", expandToggle=" + this.expandToggle + ", action=" + this.action + ", infoLink=" + this.infoLink + ", sheetContent=" + this.sheetContent + ", __typename=" + this.__typename + ")";
    }
}

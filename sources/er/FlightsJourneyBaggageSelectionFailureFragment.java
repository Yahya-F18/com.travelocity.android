package er;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import p415lq.EGDSTextFragment;
import p415lq.FlightsCategorizedListFragment;

/* compiled from: FlightsJourneyBaggageSelectionFailureFragment.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001:\u0003\u0015\u001b\u0019B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, m122960d2 = {"Ler/h0;", "Lma/m0;", "Ler/h0$a;", "errorMessage", "Ler/h0$c;", "staticAncillaries", "<init>", "(Ler/h0$a;Ler/h0$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ler/h0$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ler/h0$a;", "e", "Ler/h0$c;", "b", "()Ler/h0$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: er.h0, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class FlightsJourneyBaggageSelectionFailureFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final ErrorMessage errorMessage;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final StaticAncillaries staticAncillaries;

    /* compiled from: FlightsJourneyBaggageSelectionFailureFragment.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Ler/h0$a;", "", "Ler/h0$b;", GrowthMobileProviderImpl.MESSAGE, "<init>", "(Ler/h0$b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ler/h0$b;", "()Ler/h0$b;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: er.h0$a, reason: from toString */
    public static final /* data */ class ErrorMessage {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Message message;

        public ErrorMessage(@NotNull Message message) {
            Intrinsics.checkNotNullParameter(message, "message");
            this.message = message;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Message getMessage() {
            return this.message;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ErrorMessage) && Intrinsics.m123810e(this.message, ((ErrorMessage) other).message);
        }

        public int hashCode() {
            return this.message.hashCode();
        }

        @NotNull
        public String toString() {
            return "ErrorMessage(message=" + this.message + ")";
        }
    }

    /* compiled from: FlightsJourneyBaggageSelectionFailureFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ler/h0$b;", "", "", "__typename", "Llq/x0;", "eGDSTextFragment", "<init>", "(Ljava/lang/String;Llq/x0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/x0;", "()Llq/x0;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: er.h0$b, reason: from toString */
    public static final /* data */ class Message {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EGDSTextFragment eGDSTextFragment;

        public Message(@NotNull String __typename, @NotNull EGDSTextFragment eGDSTextFragment) {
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
            if (!(other instanceof Message)) {
                return false;
            }
            Message message = (Message) other;
            return Intrinsics.m123810e(this.__typename, message.__typename) && Intrinsics.m123810e(this.eGDSTextFragment, message.eGDSTextFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.eGDSTextFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Message(__typename=" + this.__typename + ", eGDSTextFragment=" + this.eGDSTextFragment + ")";
        }
    }

    /* compiled from: FlightsJourneyBaggageSelectionFailureFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ler/h0$c;", "", "", "__typename", "Llq/u3;", "flightsCategorizedListFragment", "<init>", "(Ljava/lang/String;Llq/u3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/u3;", "()Llq/u3;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: er.h0$c, reason: from toString */
    public static final /* data */ class StaticAncillaries {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsCategorizedListFragment flightsCategorizedListFragment;

        public StaticAncillaries(@NotNull String __typename, @NotNull FlightsCategorizedListFragment flightsCategorizedListFragment) {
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
            if (!(other instanceof StaticAncillaries)) {
                return false;
            }
            StaticAncillaries staticAncillaries = (StaticAncillaries) other;
            return Intrinsics.m123810e(this.__typename, staticAncillaries.__typename) && Intrinsics.m123810e(this.flightsCategorizedListFragment, staticAncillaries.flightsCategorizedListFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsCategorizedListFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "StaticAncillaries(__typename=" + this.__typename + ", flightsCategorizedListFragment=" + this.flightsCategorizedListFragment + ")";
        }
    }

    public FlightsJourneyBaggageSelectionFailureFragment(@NotNull ErrorMessage errorMessage, StaticAncillaries staticAncillaries) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        this.errorMessage = errorMessage;
        this.staticAncillaries = staticAncillaries;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ErrorMessage getErrorMessage() {
        return this.errorMessage;
    }

    /* renamed from: b, reason: from getter */
    public final StaticAncillaries getStaticAncillaries() {
        return this.staticAncillaries;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsJourneyBaggageSelectionFailureFragment)) {
            return false;
        }
        FlightsJourneyBaggageSelectionFailureFragment flightsJourneyBaggageSelectionFailureFragment = (FlightsJourneyBaggageSelectionFailureFragment) other;
        return Intrinsics.m123810e(this.errorMessage, flightsJourneyBaggageSelectionFailureFragment.errorMessage) && Intrinsics.m123810e(this.staticAncillaries, flightsJourneyBaggageSelectionFailureFragment.staticAncillaries);
    }

    public int hashCode() {
        int iHashCode = this.errorMessage.hashCode() * 31;
        StaticAncillaries staticAncillaries = this.staticAncillaries;
        return iHashCode + (staticAncillaries == null ? 0 : staticAncillaries.hashCode());
    }

    @NotNull
    public String toString() {
        return "FlightsJourneyBaggageSelectionFailureFragment(errorMessage=" + this.errorMessage + ", staticAncillaries=" + this.staticAncillaries + ")";
    }
}

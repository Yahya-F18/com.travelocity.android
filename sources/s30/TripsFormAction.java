package s30;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.cw3;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsFormAction.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0086\b\u0018\u00002\u00020\u0001:\u0005\u001b\"\u001d&\u0019B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u001f\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b(\u0010\u001e\u001a\u0004\b\u0019\u0010\u001f¨\u0006)"}, m122960d2 = {"Ls30/va;", "Lma/m0;", "Lmd0/cw3;", "type", "", "", "validatedInputIds", "Ls30/va$c;", "formData", "Ls30/va$b;", "analytics", "Ls30/va$e;", "validatedInputAnalytics", "<init>", "(Lmd0/cw3;Ljava/util/List;Ls30/va$c;Ls30/va$b;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lmd0/cw3;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lmd0/cw3;", "e", "Ljava/util/List;", "()Ljava/util/List;", PhoneLaunchActivity.TAG, "Ls30/va$c;", "b", "()Ls30/va$c;", "g", "Ls30/va$b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ls30/va$b;", "h", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: s30.va, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripsFormAction implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final cw3 type;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<String> validatedInputIds;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final FormData formData;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final Analytics analytics;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final List<ValidatedInputAnalytic> validatedInputAnalytics;

    /* compiled from: TripsFormAction.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ls30/va$a;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/l;", "()Lke/l;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s30.va$a, reason: from toString */
    public static final /* data */ class Analytics1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics clientSideAnalytics;

        public Analytics1(@NotNull String __typename, @NotNull ClientSideAnalytics clientSideAnalytics) {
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
            if (!(other instanceof Analytics1)) {
                return false;
            }
            Analytics1 analytics1 = (Analytics1) other;
            return Intrinsics.m123810e(this.__typename, analytics1.__typename) && Intrinsics.m123810e(this.clientSideAnalytics, analytics1.clientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "Analytics1(__typename=" + this.__typename + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
        }
    }

    /* compiled from: TripsFormAction.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ls30/va$b;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/l;", "()Lke/l;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s30.va$b, reason: from toString */
    public static final /* data */ class Analytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics clientSideAnalytics;

        public Analytics(@NotNull String __typename, @NotNull ClientSideAnalytics clientSideAnalytics) {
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
            if (!(other instanceof Analytics)) {
                return false;
            }
            Analytics analytics = (Analytics) other;
            return Intrinsics.m123810e(this.__typename, analytics.__typename) && Intrinsics.m123810e(this.clientSideAnalytics, analytics.clientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "Analytics(__typename=" + this.__typename + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
        }
    }

    /* compiled from: TripsFormAction.kt */
    @Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0086\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0013R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b\u001b\u0010(R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b \u0010)\u001a\u0004\b&\u0010*R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b$\u0010+\u001a\u0004\b\u001e\u0010,R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u001d\u0010-\u001a\u0004\b\"\u0010.¨\u0006/"}, m122960d2 = {"Ls30/va$c;", "", "", "__typename", "Ls30/xl;", "tripsSendItineraryEmail", "Ls30/uo;", "tripsUpdateTrip", "Ls30/y5;", "tripsCreateEmptyTrip", "Ls30/nd;", "tripsInvite", "Ls30/g6;", "tripsCreateTripFromItem", "Ls30/t7;", "tripsCreateTripFromMovedItem", "<init>", "(Ljava/lang/String;Ls30/xl;Ls30/uo;Ls30/y5;Ls30/nd;Ls30/g6;Ls30/t7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "g", "b", "Ls30/xl;", "e", "()Ls30/xl;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ls30/uo;", PhoneLaunchActivity.TAG, "()Ls30/uo;", "d", "Ls30/y5;", "()Ls30/y5;", "Ls30/nd;", "()Ls30/nd;", "Ls30/g6;", "()Ls30/g6;", "Ls30/t7;", "()Ls30/t7;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s30.va$c, reason: from toString */
    public static final /* data */ class FormData {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final TripsSendItineraryEmail tripsSendItineraryEmail;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final TripsUpdateTrip tripsUpdateTrip;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final TripsCreateEmptyTrip tripsCreateEmptyTrip;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final TripsInvite tripsInvite;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final TripsCreateTripFromItem tripsCreateTripFromItem;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final TripsCreateTripFromMovedItem tripsCreateTripFromMovedItem;

        public FormData(@NotNull String __typename, TripsSendItineraryEmail tripsSendItineraryEmail, TripsUpdateTrip tripsUpdateTrip, TripsCreateEmptyTrip tripsCreateEmptyTrip, TripsInvite tripsInvite, TripsCreateTripFromItem tripsCreateTripFromItem, TripsCreateTripFromMovedItem tripsCreateTripFromMovedItem) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.tripsSendItineraryEmail = tripsSendItineraryEmail;
            this.tripsUpdateTrip = tripsUpdateTrip;
            this.tripsCreateEmptyTrip = tripsCreateEmptyTrip;
            this.tripsInvite = tripsInvite;
            this.tripsCreateTripFromItem = tripsCreateTripFromItem;
            this.tripsCreateTripFromMovedItem = tripsCreateTripFromMovedItem;
        }

        /* renamed from: a, reason: from getter */
        public final TripsCreateEmptyTrip getTripsCreateEmptyTrip() {
            return this.tripsCreateEmptyTrip;
        }

        /* renamed from: b, reason: from getter */
        public final TripsCreateTripFromItem getTripsCreateTripFromItem() {
            return this.tripsCreateTripFromItem;
        }

        /* renamed from: c, reason: from getter */
        public final TripsCreateTripFromMovedItem getTripsCreateTripFromMovedItem() {
            return this.tripsCreateTripFromMovedItem;
        }

        /* renamed from: d, reason: from getter */
        public final TripsInvite getTripsInvite() {
            return this.tripsInvite;
        }

        /* renamed from: e, reason: from getter */
        public final TripsSendItineraryEmail getTripsSendItineraryEmail() {
            return this.tripsSendItineraryEmail;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FormData)) {
                return false;
            }
            FormData formData = (FormData) other;
            return Intrinsics.m123810e(this.__typename, formData.__typename) && Intrinsics.m123810e(this.tripsSendItineraryEmail, formData.tripsSendItineraryEmail) && Intrinsics.m123810e(this.tripsUpdateTrip, formData.tripsUpdateTrip) && Intrinsics.m123810e(this.tripsCreateEmptyTrip, formData.tripsCreateEmptyTrip) && Intrinsics.m123810e(this.tripsInvite, formData.tripsInvite) && Intrinsics.m123810e(this.tripsCreateTripFromItem, formData.tripsCreateTripFromItem) && Intrinsics.m123810e(this.tripsCreateTripFromMovedItem, formData.tripsCreateTripFromMovedItem);
        }

        /* renamed from: f, reason: from getter */
        public final TripsUpdateTrip getTripsUpdateTrip() {
            return this.tripsUpdateTrip;
        }

        @NotNull
        /* renamed from: g, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            TripsSendItineraryEmail tripsSendItineraryEmail = this.tripsSendItineraryEmail;
            int iHashCode2 = (iHashCode + (tripsSendItineraryEmail == null ? 0 : tripsSendItineraryEmail.hashCode())) * 31;
            TripsUpdateTrip tripsUpdateTrip = this.tripsUpdateTrip;
            int iHashCode3 = (iHashCode2 + (tripsUpdateTrip == null ? 0 : tripsUpdateTrip.hashCode())) * 31;
            TripsCreateEmptyTrip tripsCreateEmptyTrip = this.tripsCreateEmptyTrip;
            int iHashCode4 = (iHashCode3 + (tripsCreateEmptyTrip == null ? 0 : tripsCreateEmptyTrip.hashCode())) * 31;
            TripsInvite tripsInvite = this.tripsInvite;
            int iHashCode5 = (iHashCode4 + (tripsInvite == null ? 0 : tripsInvite.hashCode())) * 31;
            TripsCreateTripFromItem tripsCreateTripFromItem = this.tripsCreateTripFromItem;
            int iHashCode6 = (iHashCode5 + (tripsCreateTripFromItem == null ? 0 : tripsCreateTripFromItem.hashCode())) * 31;
            TripsCreateTripFromMovedItem tripsCreateTripFromMovedItem = this.tripsCreateTripFromMovedItem;
            return iHashCode6 + (tripsCreateTripFromMovedItem != null ? tripsCreateTripFromMovedItem.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "FormData(__typename=" + this.__typename + ", tripsSendItineraryEmail=" + this.tripsSendItineraryEmail + ", tripsUpdateTrip=" + this.tripsUpdateTrip + ", tripsCreateEmptyTrip=" + this.tripsCreateEmptyTrip + ", tripsInvite=" + this.tripsInvite + ", tripsCreateTripFromItem=" + this.tripsCreateTripFromItem + ", tripsCreateTripFromMovedItem=" + this.tripsCreateTripFromMovedItem + ")";
        }
    }

    /* compiled from: TripsFormAction.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Ls30/va$d;", "", "", "referenceValue", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s30.va$d, reason: from toString */
    public static final /* data */ class OnTripsValidatedInputChangeAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String referenceValue;

        public OnTripsValidatedInputChangeAnalytics(@NotNull String referenceValue) {
            Intrinsics.checkNotNullParameter(referenceValue, "referenceValue");
            this.referenceValue = referenceValue;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getReferenceValue() {
            return this.referenceValue;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OnTripsValidatedInputChangeAnalytics) && Intrinsics.m123810e(this.referenceValue, ((OnTripsValidatedInputChangeAnalytics) other).referenceValue);
        }

        public int hashCode() {
            return this.referenceValue.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnTripsValidatedInputChangeAnalytics(referenceValue=" + this.referenceValue + ")";
        }
    }

    /* compiled from: TripsFormAction.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0017\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0014\u0010\u001aR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u001b\u001a\u0004\b\u0018\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Ls30/va$e;", "", "", "__typename", "egdsElementId", "Ls30/va$a;", "analytics", "Ls30/va$d;", "onTripsValidatedInputChangeAnalytics", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ls30/va$a;Ls30/va$d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ls30/va$a;", "()Ls30/va$a;", "Ls30/va$d;", "()Ls30/va$d;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s30.va$e, reason: from toString */
    public static final /* data */ class ValidatedInputAnalytic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String egdsElementId;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final Analytics1 analytics;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final OnTripsValidatedInputChangeAnalytics onTripsValidatedInputChangeAnalytics;

        public ValidatedInputAnalytic(@NotNull String __typename, @NotNull String egdsElementId, @NotNull Analytics1 analytics, OnTripsValidatedInputChangeAnalytics onTripsValidatedInputChangeAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsElementId, "egdsElementId");
            Intrinsics.checkNotNullParameter(analytics, "analytics");
            this.__typename = __typename;
            this.egdsElementId = egdsElementId;
            this.analytics = analytics;
            this.onTripsValidatedInputChangeAnalytics = onTripsValidatedInputChangeAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Analytics1 getAnalytics() {
            return this.analytics;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getEgdsElementId() {
            return this.egdsElementId;
        }

        /* renamed from: c, reason: from getter */
        public final OnTripsValidatedInputChangeAnalytics getOnTripsValidatedInputChangeAnalytics() {
            return this.onTripsValidatedInputChangeAnalytics;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ValidatedInputAnalytic)) {
                return false;
            }
            ValidatedInputAnalytic validatedInputAnalytic = (ValidatedInputAnalytic) other;
            return Intrinsics.m123810e(this.__typename, validatedInputAnalytic.__typename) && Intrinsics.m123810e(this.egdsElementId, validatedInputAnalytic.egdsElementId) && Intrinsics.m123810e(this.analytics, validatedInputAnalytic.analytics) && Intrinsics.m123810e(this.onTripsValidatedInputChangeAnalytics, validatedInputAnalytic.onTripsValidatedInputChangeAnalytics);
        }

        public int hashCode() {
            int iHashCode = ((((this.__typename.hashCode() * 31) + this.egdsElementId.hashCode()) * 31) + this.analytics.hashCode()) * 31;
            OnTripsValidatedInputChangeAnalytics onTripsValidatedInputChangeAnalytics = this.onTripsValidatedInputChangeAnalytics;
            return iHashCode + (onTripsValidatedInputChangeAnalytics == null ? 0 : onTripsValidatedInputChangeAnalytics.hashCode());
        }

        @NotNull
        public String toString() {
            return "ValidatedInputAnalytic(__typename=" + this.__typename + ", egdsElementId=" + this.egdsElementId + ", analytics=" + this.analytics + ", onTripsValidatedInputChangeAnalytics=" + this.onTripsValidatedInputChangeAnalytics + ")";
        }
    }

    public TripsFormAction(@NotNull cw3 type, @NotNull List<String> validatedInputIds, FormData formData, @NotNull Analytics analytics, List<ValidatedInputAnalytic> list) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(validatedInputIds, "validatedInputIds");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        this.type = type;
        this.validatedInputIds = validatedInputIds;
        this.formData = formData;
        this.analytics = analytics;
        this.validatedInputAnalytics = list;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final Analytics getAnalytics() {
        return this.analytics;
    }

    /* renamed from: b, reason: from getter */
    public final FormData getFormData() {
        return this.formData;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final cw3 getType() {
        return this.type;
    }

    /* renamed from: d */
    public final List<ValidatedInputAnalytic> m212729d() {
        return this.validatedInputAnalytics;
    }

    @NotNull
    /* renamed from: e */
    public final List<String> m212730e() {
        return this.validatedInputIds;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsFormAction)) {
            return false;
        }
        TripsFormAction tripsFormAction = (TripsFormAction) other;
        return this.type == tripsFormAction.type && Intrinsics.m123810e(this.validatedInputIds, tripsFormAction.validatedInputIds) && Intrinsics.m123810e(this.formData, tripsFormAction.formData) && Intrinsics.m123810e(this.analytics, tripsFormAction.analytics) && Intrinsics.m123810e(this.validatedInputAnalytics, tripsFormAction.validatedInputAnalytics);
    }

    public int hashCode() {
        int iHashCode = ((this.type.hashCode() * 31) + this.validatedInputIds.hashCode()) * 31;
        FormData formData = this.formData;
        int iHashCode2 = (((iHashCode + (formData == null ? 0 : formData.hashCode())) * 31) + this.analytics.hashCode()) * 31;
        List<ValidatedInputAnalytic> list = this.validatedInputAnalytics;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TripsFormAction(type=" + this.type + ", validatedInputIds=" + this.validatedInputIds + ", formData=" + this.formData + ", analytics=" + this.analytics + ", validatedInputAnalytics=" + this.validatedInputAnalytics + ")";
    }
}

package p714wr;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import l10.ShoppingSearchCriteriaFragment;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import s30.CarRentalLocationFragment;
import s30.DateTimeFragment;

/* compiled from: CarSearchCriteria.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001:\u0007\u001b\u001c\u001d\u0015\u0019\u0013\u0017B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001e"}, m122960d2 = {"Lwr/e;", "Lma/m0;", "Lwr/e$f;", "primary", "Lwr/e$g;", "secondary", "<init>", "(Lwr/e$f;Lwr/e$g;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lwr/e$f;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lwr/e$f;", "e", "Lwr/e$g;", "b", "()Lwr/e$g;", PhoneLaunchActivity.TAG, "g", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wr.e, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class CarSearchCriteria implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final Primary primary;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final Secondary secondary;

    /* compiled from: CarSearchCriteria.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwr/e$a;", "", "", "__typename", "Ls30/s;", "dateTimeFragment", "<init>", "(Ljava/lang/String;Ls30/s;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ls30/s;", "()Ls30/s;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.e$a, reason: from toString */
    public static final /* data */ class DropOffDateTime {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final DateTimeFragment dateTimeFragment;

        public DropOffDateTime(@NotNull String __typename, @NotNull DateTimeFragment dateTimeFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(dateTimeFragment, "dateTimeFragment");
            this.__typename = __typename;
            this.dateTimeFragment = dateTimeFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DateTimeFragment getDateTimeFragment() {
            return this.dateTimeFragment;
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
            if (!(other instanceof DropOffDateTime)) {
                return false;
            }
            DropOffDateTime dropOffDateTime = (DropOffDateTime) other;
            return Intrinsics.m123810e(this.__typename, dropOffDateTime.__typename) && Intrinsics.m123810e(this.dateTimeFragment, dropOffDateTime.dateTimeFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.dateTimeFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "DropOffDateTime(__typename=" + this.__typename + ", dateTimeFragment=" + this.dateTimeFragment + ")";
        }
    }

    /* compiled from: CarSearchCriteria.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwr/e$b;", "", "", "__typename", "Ls30/e;", "carRentalLocationFragment", "<init>", "(Ljava/lang/String;Ls30/e;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ls30/e;", "()Ls30/e;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.e$b, reason: from toString */
    public static final /* data */ class DropOffLocation {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarRentalLocationFragment carRentalLocationFragment;

        public DropOffLocation(@NotNull String __typename, @NotNull CarRentalLocationFragment carRentalLocationFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carRentalLocationFragment, "carRentalLocationFragment");
            this.__typename = __typename;
            this.carRentalLocationFragment = carRentalLocationFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarRentalLocationFragment getCarRentalLocationFragment() {
            return this.carRentalLocationFragment;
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
            if (!(other instanceof DropOffLocation)) {
                return false;
            }
            DropOffLocation dropOffLocation = (DropOffLocation) other;
            return Intrinsics.m123810e(this.__typename, dropOffLocation.__typename) && Intrinsics.m123810e(this.carRentalLocationFragment, dropOffLocation.carRentalLocationFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carRentalLocationFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "DropOffLocation(__typename=" + this.__typename + ", carRentalLocationFragment=" + this.carRentalLocationFragment + ")";
        }
    }

    /* compiled from: CarSearchCriteria.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001eR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010!¨\u0006\""}, m122960d2 = {"Lwr/e$c;", "", "Lwr/e$a;", "dropOffDateTime", "Lwr/e$b;", "dropOffLocation", "Lwr/e$d;", "pickUpDateTime", "Lwr/e$e;", "pickUpLocation", "<init>", "(Lwr/e$a;Lwr/e$b;Lwr/e$d;Lwr/e$e;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lwr/e$a;", "()Lwr/e$a;", "b", "Lwr/e$b;", "()Lwr/e$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lwr/e$d;", "()Lwr/e$d;", "d", "Lwr/e$e;", "()Lwr/e$e;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.e$c, reason: from toString */
    public static final /* data */ class OnPrimaryCarCriteria {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final DropOffDateTime dropOffDateTime;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final DropOffLocation dropOffLocation;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final PickUpDateTime pickUpDateTime;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final PickUpLocation pickUpLocation;

        public OnPrimaryCarCriteria(@NotNull DropOffDateTime dropOffDateTime, DropOffLocation dropOffLocation, @NotNull PickUpDateTime pickUpDateTime, @NotNull PickUpLocation pickUpLocation) {
            Intrinsics.checkNotNullParameter(dropOffDateTime, "dropOffDateTime");
            Intrinsics.checkNotNullParameter(pickUpDateTime, "pickUpDateTime");
            Intrinsics.checkNotNullParameter(pickUpLocation, "pickUpLocation");
            this.dropOffDateTime = dropOffDateTime;
            this.dropOffLocation = dropOffLocation;
            this.pickUpDateTime = pickUpDateTime;
            this.pickUpLocation = pickUpLocation;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DropOffDateTime getDropOffDateTime() {
            return this.dropOffDateTime;
        }

        /* renamed from: b, reason: from getter */
        public final DropOffLocation getDropOffLocation() {
            return this.dropOffLocation;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final PickUpDateTime getPickUpDateTime() {
            return this.pickUpDateTime;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final PickUpLocation getPickUpLocation() {
            return this.pickUpLocation;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnPrimaryCarCriteria)) {
                return false;
            }
            OnPrimaryCarCriteria onPrimaryCarCriteria = (OnPrimaryCarCriteria) other;
            return Intrinsics.m123810e(this.dropOffDateTime, onPrimaryCarCriteria.dropOffDateTime) && Intrinsics.m123810e(this.dropOffLocation, onPrimaryCarCriteria.dropOffLocation) && Intrinsics.m123810e(this.pickUpDateTime, onPrimaryCarCriteria.pickUpDateTime) && Intrinsics.m123810e(this.pickUpLocation, onPrimaryCarCriteria.pickUpLocation);
        }

        public int hashCode() {
            int iHashCode = this.dropOffDateTime.hashCode() * 31;
            DropOffLocation dropOffLocation = this.dropOffLocation;
            return ((((iHashCode + (dropOffLocation == null ? 0 : dropOffLocation.hashCode())) * 31) + this.pickUpDateTime.hashCode()) * 31) + this.pickUpLocation.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnPrimaryCarCriteria(dropOffDateTime=" + this.dropOffDateTime + ", dropOffLocation=" + this.dropOffLocation + ", pickUpDateTime=" + this.pickUpDateTime + ", pickUpLocation=" + this.pickUpLocation + ")";
        }
    }

    /* compiled from: CarSearchCriteria.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwr/e$d;", "", "", "__typename", "Ls30/s;", "dateTimeFragment", "<init>", "(Ljava/lang/String;Ls30/s;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ls30/s;", "()Ls30/s;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.e$d, reason: from toString */
    public static final /* data */ class PickUpDateTime {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final DateTimeFragment dateTimeFragment;

        public PickUpDateTime(@NotNull String __typename, @NotNull DateTimeFragment dateTimeFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(dateTimeFragment, "dateTimeFragment");
            this.__typename = __typename;
            this.dateTimeFragment = dateTimeFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DateTimeFragment getDateTimeFragment() {
            return this.dateTimeFragment;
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
            if (!(other instanceof PickUpDateTime)) {
                return false;
            }
            PickUpDateTime pickUpDateTime = (PickUpDateTime) other;
            return Intrinsics.m123810e(this.__typename, pickUpDateTime.__typename) && Intrinsics.m123810e(this.dateTimeFragment, pickUpDateTime.dateTimeFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.dateTimeFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "PickUpDateTime(__typename=" + this.__typename + ", dateTimeFragment=" + this.dateTimeFragment + ")";
        }
    }

    /* compiled from: CarSearchCriteria.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwr/e$e;", "", "", "__typename", "Ls30/e;", "carRentalLocationFragment", "<init>", "(Ljava/lang/String;Ls30/e;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ls30/e;", "()Ls30/e;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.e$e, reason: from toString */
    public static final /* data */ class PickUpLocation {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarRentalLocationFragment carRentalLocationFragment;

        public PickUpLocation(@NotNull String __typename, @NotNull CarRentalLocationFragment carRentalLocationFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carRentalLocationFragment, "carRentalLocationFragment");
            this.__typename = __typename;
            this.carRentalLocationFragment = carRentalLocationFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarRentalLocationFragment getCarRentalLocationFragment() {
            return this.carRentalLocationFragment;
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
            if (!(other instanceof PickUpLocation)) {
                return false;
            }
            PickUpLocation pickUpLocation = (PickUpLocation) other;
            return Intrinsics.m123810e(this.__typename, pickUpLocation.__typename) && Intrinsics.m123810e(this.carRentalLocationFragment, pickUpLocation.carRentalLocationFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carRentalLocationFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "PickUpLocation(__typename=" + this.__typename + ", carRentalLocationFragment=" + this.carRentalLocationFragment + ")";
        }
    }

    /* compiled from: CarSearchCriteria.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwr/e$f;", "", "", "__typename", "Lwr/e$c;", "onPrimaryCarCriteria", "<init>", "(Ljava/lang/String;Lwr/e$c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwr/e$c;", "()Lwr/e$c;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.e$f, reason: from toString */
    public static final /* data */ class Primary {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OnPrimaryCarCriteria onPrimaryCarCriteria;

        public Primary(@NotNull String __typename, @NotNull OnPrimaryCarCriteria onPrimaryCarCriteria) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(onPrimaryCarCriteria, "onPrimaryCarCriteria");
            this.__typename = __typename;
            this.onPrimaryCarCriteria = onPrimaryCarCriteria;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OnPrimaryCarCriteria getOnPrimaryCarCriteria() {
            return this.onPrimaryCarCriteria;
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
            return Intrinsics.m123810e(this.__typename, primary.__typename) && Intrinsics.m123810e(this.onPrimaryCarCriteria, primary.onPrimaryCarCriteria);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.onPrimaryCarCriteria.hashCode();
        }

        @NotNull
        public String toString() {
            return "Primary(__typename=" + this.__typename + ", onPrimaryCarCriteria=" + this.onPrimaryCarCriteria + ")";
        }
    }

    /* compiled from: CarSearchCriteria.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwr/e$g;", "", "", "__typename", "Ll10/j2;", "shoppingSearchCriteriaFragment", "<init>", "(Ljava/lang/String;Ll10/j2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ll10/j2;", "()Ll10/j2;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.e$g, reason: from toString */
    public static final /* data */ class Secondary {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ShoppingSearchCriteriaFragment shoppingSearchCriteriaFragment;

        public Secondary(@NotNull String __typename, @NotNull ShoppingSearchCriteriaFragment shoppingSearchCriteriaFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(shoppingSearchCriteriaFragment, "shoppingSearchCriteriaFragment");
            this.__typename = __typename;
            this.shoppingSearchCriteriaFragment = shoppingSearchCriteriaFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ShoppingSearchCriteriaFragment getShoppingSearchCriteriaFragment() {
            return this.shoppingSearchCriteriaFragment;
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
            if (!(other instanceof Secondary)) {
                return false;
            }
            Secondary secondary = (Secondary) other;
            return Intrinsics.m123810e(this.__typename, secondary.__typename) && Intrinsics.m123810e(this.shoppingSearchCriteriaFragment, secondary.shoppingSearchCriteriaFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.shoppingSearchCriteriaFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Secondary(__typename=" + this.__typename + ", shoppingSearchCriteriaFragment=" + this.shoppingSearchCriteriaFragment + ")";
        }
    }

    public CarSearchCriteria(@NotNull Primary primary, Secondary secondary) {
        Intrinsics.checkNotNullParameter(primary, "primary");
        this.primary = primary;
        this.secondary = secondary;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final Primary getPrimary() {
        return this.primary;
    }

    /* renamed from: b, reason: from getter */
    public final Secondary getSecondary() {
        return this.secondary;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CarSearchCriteria)) {
            return false;
        }
        CarSearchCriteria carSearchCriteria = (CarSearchCriteria) other;
        return Intrinsics.m123810e(this.primary, carSearchCriteria.primary) && Intrinsics.m123810e(this.secondary, carSearchCriteria.secondary);
    }

    public int hashCode() {
        int iHashCode = this.primary.hashCode() * 31;
        Secondary secondary = this.secondary;
        return iHashCode + (secondary == null ? 0 : secondary.hashCode());
    }

    @NotNull
    public String toString() {
        return "CarSearchCriteria(primary=" + this.primary + ", secondary=" + this.secondary + ")";
    }
}

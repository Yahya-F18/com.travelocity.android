package z10;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import j10.EgdsSearchFormDatePickerField;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import n10.EgdsSearchFormLocationField;
import org.jetbrains.annotations.NotNull;
import x00.EGDSCheckBoxFragment;

/* compiled from: SoftPackagesFragment.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b!\b\u0087\b\u0018\u00002\u00020\u0001:\u0006#&*$!(B}\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\u0006\u0010\u0015\u001a\u00020\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cHÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010\u0019R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b!\u0010.R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b$\u00105R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b1\u00106\u001a\u0004\b/\u00107R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b8\u00106\u001a\u0004\b(\u00107R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b9\u0010\"\u001a\u0004\b3\u0010\u0019R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b:\u0010\"\u001a\u0004\b,\u0010\u0019R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b8\u0010=R\u0017\u0010\u0015\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b>\u0010\"\u001a\u0004\b9\u0010\u0019¨\u0006?"}, m122960d2 = {"Lz10/p0;", "Lma/m0;", "", "actionURL", "Lz10/p0$a;", "addCar", "Lz10/p0$b;", "addFlight", "Lz10/p0$c;", "addHotel", "Lz10/p0$e;", "origin", "Lz10/p0$d;", "datesForHotelStay", "", "maxNumberOfDaysSelected", "maxBookableTravelers", "maxTravelersErrorMessage", "maxDateRangeErrorMessage", "Lz10/p0$f;", "validDaysUpperBoundInclusive", "__typename", "<init>", "(Ljava/lang/String;Lz10/p0$a;Lz10/p0$b;Lz10/p0$c;Lz10/p0$e;Lz10/p0$d;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lz10/p0$f;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "Lz10/p0$a;", "b", "()Lz10/p0$a;", PhoneLaunchActivity.TAG, "Lz10/p0$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lz10/p0$b;", "g", "Lz10/p0$c;", "()Lz10/p0$c;", "h", "Lz10/p0$e;", "j", "()Lz10/p0$e;", "i", "Lz10/p0$d;", "()Lz10/p0$d;", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "k", "l", "m", "n", "Lz10/p0$f;", "()Lz10/p0$f;", "o", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: z10.p0, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class SoftPackagesFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String actionURL;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final AddCar addCar;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final AddFlight addFlight;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final AddHotel addHotel;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final Origin origin;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final DatesForHotelStay datesForHotelStay;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final Integer maxNumberOfDaysSelected;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final Integer maxBookableTravelers;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final String maxTravelersErrorMessage;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final String maxDateRangeErrorMessage;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    public final ValidDaysUpperBoundInclusive validDaysUpperBoundInclusive;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* compiled from: SoftPackagesFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lz10/p0$a;", "", "", "__typename", "Lx00/q;", "eGDSCheckBoxFragment", "<init>", "(Ljava/lang/String;Lx00/q;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lx00/q;", "()Lx00/q;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: z10.p0$a, reason: from toString */
    public static final /* data */ class AddCar {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EGDSCheckBoxFragment eGDSCheckBoxFragment;

        public AddCar(@NotNull String __typename, @NotNull EGDSCheckBoxFragment eGDSCheckBoxFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(eGDSCheckBoxFragment, "eGDSCheckBoxFragment");
            this.__typename = __typename;
            this.eGDSCheckBoxFragment = eGDSCheckBoxFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EGDSCheckBoxFragment getEGDSCheckBoxFragment() {
            return this.eGDSCheckBoxFragment;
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
            if (!(other instanceof AddCar)) {
                return false;
            }
            AddCar addCar = (AddCar) other;
            return Intrinsics.m123810e(this.__typename, addCar.__typename) && Intrinsics.m123810e(this.eGDSCheckBoxFragment, addCar.eGDSCheckBoxFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.eGDSCheckBoxFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "AddCar(__typename=" + this.__typename + ", eGDSCheckBoxFragment=" + this.eGDSCheckBoxFragment + ")";
        }
    }

    /* compiled from: SoftPackagesFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lz10/p0$b;", "", "", "__typename", "Lx00/q;", "eGDSCheckBoxFragment", "<init>", "(Ljava/lang/String;Lx00/q;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lx00/q;", "()Lx00/q;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: z10.p0$b, reason: from toString */
    public static final /* data */ class AddFlight {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EGDSCheckBoxFragment eGDSCheckBoxFragment;

        public AddFlight(@NotNull String __typename, @NotNull EGDSCheckBoxFragment eGDSCheckBoxFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(eGDSCheckBoxFragment, "eGDSCheckBoxFragment");
            this.__typename = __typename;
            this.eGDSCheckBoxFragment = eGDSCheckBoxFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EGDSCheckBoxFragment getEGDSCheckBoxFragment() {
            return this.eGDSCheckBoxFragment;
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
            if (!(other instanceof AddFlight)) {
                return false;
            }
            AddFlight addFlight = (AddFlight) other;
            return Intrinsics.m123810e(this.__typename, addFlight.__typename) && Intrinsics.m123810e(this.eGDSCheckBoxFragment, addFlight.eGDSCheckBoxFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.eGDSCheckBoxFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "AddFlight(__typename=" + this.__typename + ", eGDSCheckBoxFragment=" + this.eGDSCheckBoxFragment + ")";
        }
    }

    /* compiled from: SoftPackagesFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lz10/p0$c;", "", "", "__typename", "Lx00/q;", "eGDSCheckBoxFragment", "<init>", "(Ljava/lang/String;Lx00/q;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lx00/q;", "()Lx00/q;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: z10.p0$c, reason: from toString */
    public static final /* data */ class AddHotel {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EGDSCheckBoxFragment eGDSCheckBoxFragment;

        public AddHotel(@NotNull String __typename, @NotNull EGDSCheckBoxFragment eGDSCheckBoxFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(eGDSCheckBoxFragment, "eGDSCheckBoxFragment");
            this.__typename = __typename;
            this.eGDSCheckBoxFragment = eGDSCheckBoxFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EGDSCheckBoxFragment getEGDSCheckBoxFragment() {
            return this.eGDSCheckBoxFragment;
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
            if (!(other instanceof AddHotel)) {
                return false;
            }
            AddHotel addHotel = (AddHotel) other;
            return Intrinsics.m123810e(this.__typename, addHotel.__typename) && Intrinsics.m123810e(this.eGDSCheckBoxFragment, addHotel.eGDSCheckBoxFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.eGDSCheckBoxFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "AddHotel(__typename=" + this.__typename + ", eGDSCheckBoxFragment=" + this.eGDSCheckBoxFragment + ")";
        }
    }

    /* compiled from: SoftPackagesFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lz10/p0$d;", "", "", "__typename", "Lj10/f0;", "egdsSearchFormDatePickerField", "<init>", "(Ljava/lang/String;Lj10/f0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lj10/f0;", "()Lj10/f0;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: z10.p0$d, reason: from toString */
    public static final /* data */ class DatesForHotelStay {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsSearchFormDatePickerField egdsSearchFormDatePickerField;

        public DatesForHotelStay(@NotNull String __typename, @NotNull EgdsSearchFormDatePickerField egdsSearchFormDatePickerField) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsSearchFormDatePickerField, "egdsSearchFormDatePickerField");
            this.__typename = __typename;
            this.egdsSearchFormDatePickerField = egdsSearchFormDatePickerField;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsSearchFormDatePickerField getEgdsSearchFormDatePickerField() {
            return this.egdsSearchFormDatePickerField;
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
            if (!(other instanceof DatesForHotelStay)) {
                return false;
            }
            DatesForHotelStay datesForHotelStay = (DatesForHotelStay) other;
            return Intrinsics.m123810e(this.__typename, datesForHotelStay.__typename) && Intrinsics.m123810e(this.egdsSearchFormDatePickerField, datesForHotelStay.egdsSearchFormDatePickerField);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsSearchFormDatePickerField.hashCode();
        }

        @NotNull
        public String toString() {
            return "DatesForHotelStay(__typename=" + this.__typename + ", egdsSearchFormDatePickerField=" + this.egdsSearchFormDatePickerField + ")";
        }
    }

    /* compiled from: SoftPackagesFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lz10/p0$e;", "", "", "__typename", "Ln10/a;", "egdsSearchFormLocationField", "<init>", "(Ljava/lang/String;Ln10/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ln10/a;", "()Ln10/a;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: z10.p0$e, reason: from toString */
    public static final /* data */ class Origin {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsSearchFormLocationField egdsSearchFormLocationField;

        public Origin(@NotNull String __typename, @NotNull EgdsSearchFormLocationField egdsSearchFormLocationField) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsSearchFormLocationField, "egdsSearchFormLocationField");
            this.__typename = __typename;
            this.egdsSearchFormLocationField = egdsSearchFormLocationField;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsSearchFormLocationField getEgdsSearchFormLocationField() {
            return this.egdsSearchFormLocationField;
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
            if (!(other instanceof Origin)) {
                return false;
            }
            Origin origin = (Origin) other;
            return Intrinsics.m123810e(this.__typename, origin.__typename) && Intrinsics.m123810e(this.egdsSearchFormLocationField, origin.egdsSearchFormLocationField);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsSearchFormLocationField.hashCode();
        }

        @NotNull
        public String toString() {
            return "Origin(__typename=" + this.__typename + ", egdsSearchFormLocationField=" + this.egdsSearchFormLocationField + ")";
        }
    }

    /* compiled from: SoftPackagesFragment.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0014\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0015\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u000b¨\u0006\u0018"}, m122960d2 = {"Lz10/p0$f;", "", "", "day", "month", "year", "", "__typename", "<init>", "(IIILjava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Ljava/lang/String;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: z10.p0$f, reason: from toString */
    public static final /* data */ class ValidDaysUpperBoundInclusive {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final int day;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int month;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final int year;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        public ValidDaysUpperBoundInclusive(int i14, int i15, int i16, @NotNull String __typename) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.day = i14;
            this.month = i15;
            this.year = i16;
            this.__typename = __typename;
        }

        /* renamed from: a, reason: from getter */
        public final int getDay() {
            return this.day;
        }

        /* renamed from: b, reason: from getter */
        public final int getMonth() {
            return this.month;
        }

        /* renamed from: c, reason: from getter */
        public final int getYear() {
            return this.year;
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
            if (!(other instanceof ValidDaysUpperBoundInclusive)) {
                return false;
            }
            ValidDaysUpperBoundInclusive validDaysUpperBoundInclusive = (ValidDaysUpperBoundInclusive) other;
            return this.day == validDaysUpperBoundInclusive.day && this.month == validDaysUpperBoundInclusive.month && this.year == validDaysUpperBoundInclusive.year && Intrinsics.m123810e(this.__typename, validDaysUpperBoundInclusive.__typename);
        }

        public int hashCode() {
            return (((((Integer.hashCode(this.day) * 31) + Integer.hashCode(this.month)) * 31) + Integer.hashCode(this.year)) * 31) + this.__typename.hashCode();
        }

        @NotNull
        public String toString() {
            return "ValidDaysUpperBoundInclusive(day=" + this.day + ", month=" + this.month + ", year=" + this.year + ", __typename=" + this.__typename + ")";
        }
    }

    public SoftPackagesFragment(String str, AddCar addCar, AddFlight addFlight, AddHotel addHotel, Origin origin, DatesForHotelStay datesForHotelStay, Integer num, Integer num2, String str2, String str3, ValidDaysUpperBoundInclusive validDaysUpperBoundInclusive, @NotNull String __typename) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.actionURL = str;
        this.addCar = addCar;
        this.addFlight = addFlight;
        this.addHotel = addHotel;
        this.origin = origin;
        this.datesForHotelStay = datesForHotelStay;
        this.maxNumberOfDaysSelected = num;
        this.maxBookableTravelers = num2;
        this.maxTravelersErrorMessage = str2;
        this.maxDateRangeErrorMessage = str3;
        this.validDaysUpperBoundInclusive = validDaysUpperBoundInclusive;
        this.__typename = __typename;
    }

    /* renamed from: a, reason: from getter */
    public final String getActionURL() {
        return this.actionURL;
    }

    /* renamed from: b, reason: from getter */
    public final AddCar getAddCar() {
        return this.addCar;
    }

    /* renamed from: c, reason: from getter */
    public final AddFlight getAddFlight() {
        return this.addFlight;
    }

    /* renamed from: d, reason: from getter */
    public final AddHotel getAddHotel() {
        return this.addHotel;
    }

    /* renamed from: e, reason: from getter */
    public final DatesForHotelStay getDatesForHotelStay() {
        return this.datesForHotelStay;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SoftPackagesFragment)) {
            return false;
        }
        SoftPackagesFragment softPackagesFragment = (SoftPackagesFragment) other;
        return Intrinsics.m123810e(this.actionURL, softPackagesFragment.actionURL) && Intrinsics.m123810e(this.addCar, softPackagesFragment.addCar) && Intrinsics.m123810e(this.addFlight, softPackagesFragment.addFlight) && Intrinsics.m123810e(this.addHotel, softPackagesFragment.addHotel) && Intrinsics.m123810e(this.origin, softPackagesFragment.origin) && Intrinsics.m123810e(this.datesForHotelStay, softPackagesFragment.datesForHotelStay) && Intrinsics.m123810e(this.maxNumberOfDaysSelected, softPackagesFragment.maxNumberOfDaysSelected) && Intrinsics.m123810e(this.maxBookableTravelers, softPackagesFragment.maxBookableTravelers) && Intrinsics.m123810e(this.maxTravelersErrorMessage, softPackagesFragment.maxTravelersErrorMessage) && Intrinsics.m123810e(this.maxDateRangeErrorMessage, softPackagesFragment.maxDateRangeErrorMessage) && Intrinsics.m123810e(this.validDaysUpperBoundInclusive, softPackagesFragment.validDaysUpperBoundInclusive) && Intrinsics.m123810e(this.__typename, softPackagesFragment.__typename);
    }

    /* renamed from: f, reason: from getter */
    public final Integer getMaxBookableTravelers() {
        return this.maxBookableTravelers;
    }

    /* renamed from: g, reason: from getter */
    public final String getMaxDateRangeErrorMessage() {
        return this.maxDateRangeErrorMessage;
    }

    /* renamed from: h, reason: from getter */
    public final Integer getMaxNumberOfDaysSelected() {
        return this.maxNumberOfDaysSelected;
    }

    public int hashCode() {
        String str = this.actionURL;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        AddCar addCar = this.addCar;
        int iHashCode2 = (iHashCode + (addCar == null ? 0 : addCar.hashCode())) * 31;
        AddFlight addFlight = this.addFlight;
        int iHashCode3 = (iHashCode2 + (addFlight == null ? 0 : addFlight.hashCode())) * 31;
        AddHotel addHotel = this.addHotel;
        int iHashCode4 = (iHashCode3 + (addHotel == null ? 0 : addHotel.hashCode())) * 31;
        Origin origin = this.origin;
        int iHashCode5 = (iHashCode4 + (origin == null ? 0 : origin.hashCode())) * 31;
        DatesForHotelStay datesForHotelStay = this.datesForHotelStay;
        int iHashCode6 = (iHashCode5 + (datesForHotelStay == null ? 0 : datesForHotelStay.hashCode())) * 31;
        Integer num = this.maxNumberOfDaysSelected;
        int iHashCode7 = (iHashCode6 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.maxBookableTravelers;
        int iHashCode8 = (iHashCode7 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str2 = this.maxTravelersErrorMessage;
        int iHashCode9 = (iHashCode8 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.maxDateRangeErrorMessage;
        int iHashCode10 = (iHashCode9 + (str3 == null ? 0 : str3.hashCode())) * 31;
        ValidDaysUpperBoundInclusive validDaysUpperBoundInclusive = this.validDaysUpperBoundInclusive;
        return ((iHashCode10 + (validDaysUpperBoundInclusive != null ? validDaysUpperBoundInclusive.hashCode() : 0)) * 31) + this.__typename.hashCode();
    }

    /* renamed from: i, reason: from getter */
    public final String getMaxTravelersErrorMessage() {
        return this.maxTravelersErrorMessage;
    }

    /* renamed from: j, reason: from getter */
    public final Origin getOrigin() {
        return this.origin;
    }

    /* renamed from: k, reason: from getter */
    public final ValidDaysUpperBoundInclusive getValidDaysUpperBoundInclusive() {
        return this.validDaysUpperBoundInclusive;
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    @NotNull
    public String toString() {
        return "SoftPackagesFragment(actionURL=" + this.actionURL + ", addCar=" + this.addCar + ", addFlight=" + this.addFlight + ", addHotel=" + this.addHotel + ", origin=" + this.origin + ", datesForHotelStay=" + this.datesForHotelStay + ", maxNumberOfDaysSelected=" + this.maxNumberOfDaysSelected + ", maxBookableTravelers=" + this.maxBookableTravelers + ", maxTravelersErrorMessage=" + this.maxTravelersErrorMessage + ", maxDateRangeErrorMessage=" + this.maxDateRangeErrorMessage + ", validDaysUpperBoundInclusive=" + this.validDaysUpperBoundInclusive + ", __typename=" + this.__typename + ")";
    }
}

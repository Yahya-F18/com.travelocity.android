package hq2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import q10.EGDSBasicCheckBoxFragment;
import z10.SoftPackagesFragment;

/* compiled from: SoftPackagesState.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0081\b\u0018\u00002\u00020\u0001B[\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJd\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fHÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u001e\u0010\u001cR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001a\u001a\u0004\b\u001f\u0010\u001cR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010 \u001a\u0004\b!\u0010\"R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010#\u001a\u0004\b$\u0010%R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b$\u0010&\u001a\u0004\b'\u0010\u0013R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*¨\u0006+"}, m122960d2 = {"Lhq2/v;", "", "Lq10/a;", "addFlight", "addCar", "addHotel", "Lhq2/h;", "originState", "", "maxBookableTravelers", "", "maxTravelersErrorMessage", "Lz10/p0$f;", "validDaysUpperBoundInclusive", "<init>", "(Lq10/a;Lq10/a;Lq10/a;Lhq2/h;Ljava/lang/Integer;Ljava/lang/String;Lz10/p0$f;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lq10/a;Lq10/a;Lq10/a;Lhq2/h;Ljava/lang/Integer;Ljava/lang/String;Lz10/p0$f;)Lhq2/v;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lq10/a;", "d", "()Lq10/a;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "Lhq2/h;", "h", "()Lhq2/h;", "Ljava/lang/Integer;", PhoneLaunchActivity.TAG, "()Ljava/lang/Integer;", "Ljava/lang/String;", "g", "Lz10/p0$f;", "i", "()Lz10/p0$f;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hq2.v, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class SoftPackagesState {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final EGDSBasicCheckBoxFragment addFlight;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final EGDSBasicCheckBoxFragment addCar;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final EGDSBasicCheckBoxFragment addHotel;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final LodgingLocationState originState;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final Integer maxBookableTravelers;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String maxTravelersErrorMessage;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final SoftPackagesFragment.ValidDaysUpperBoundInclusive validDaysUpperBoundInclusive;

    public SoftPackagesState() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    /* renamed from: b */
    public static /* synthetic */ SoftPackagesState m97121b(SoftPackagesState softPackagesState, EGDSBasicCheckBoxFragment eGDSBasicCheckBoxFragment, EGDSBasicCheckBoxFragment eGDSBasicCheckBoxFragment2, EGDSBasicCheckBoxFragment eGDSBasicCheckBoxFragment3, LodgingLocationState lodgingLocationState, Integer num, String str, SoftPackagesFragment.ValidDaysUpperBoundInclusive validDaysUpperBoundInclusive, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            eGDSBasicCheckBoxFragment = softPackagesState.addFlight;
        }
        if ((i14 & 2) != 0) {
            eGDSBasicCheckBoxFragment2 = softPackagesState.addCar;
        }
        if ((i14 & 4) != 0) {
            eGDSBasicCheckBoxFragment3 = softPackagesState.addHotel;
        }
        if ((i14 & 8) != 0) {
            lodgingLocationState = softPackagesState.originState;
        }
        if ((i14 & 16) != 0) {
            num = softPackagesState.maxBookableTravelers;
        }
        if ((i14 & 32) != 0) {
            str = softPackagesState.maxTravelersErrorMessage;
        }
        if ((i14 & 64) != 0) {
            validDaysUpperBoundInclusive = softPackagesState.validDaysUpperBoundInclusive;
        }
        String str2 = str;
        SoftPackagesFragment.ValidDaysUpperBoundInclusive validDaysUpperBoundInclusive2 = validDaysUpperBoundInclusive;
        Integer num2 = num;
        EGDSBasicCheckBoxFragment eGDSBasicCheckBoxFragment4 = eGDSBasicCheckBoxFragment3;
        return softPackagesState.m97122a(eGDSBasicCheckBoxFragment, eGDSBasicCheckBoxFragment2, eGDSBasicCheckBoxFragment4, lodgingLocationState, num2, str2, validDaysUpperBoundInclusive2);
    }

    @NotNull
    /* renamed from: a */
    public final SoftPackagesState m97122a(EGDSBasicCheckBoxFragment addFlight, EGDSBasicCheckBoxFragment addCar, EGDSBasicCheckBoxFragment addHotel, LodgingLocationState originState, Integer maxBookableTravelers, String maxTravelersErrorMessage, SoftPackagesFragment.ValidDaysUpperBoundInclusive validDaysUpperBoundInclusive) {
        return new SoftPackagesState(addFlight, addCar, addHotel, originState, maxBookableTravelers, maxTravelersErrorMessage, validDaysUpperBoundInclusive);
    }

    /* renamed from: c, reason: from getter */
    public final EGDSBasicCheckBoxFragment getAddCar() {
        return this.addCar;
    }

    /* renamed from: d, reason: from getter */
    public final EGDSBasicCheckBoxFragment getAddFlight() {
        return this.addFlight;
    }

    /* renamed from: e, reason: from getter */
    public final EGDSBasicCheckBoxFragment getAddHotel() {
        return this.addHotel;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SoftPackagesState)) {
            return false;
        }
        SoftPackagesState softPackagesState = (SoftPackagesState) other;
        return Intrinsics.m123810e(this.addFlight, softPackagesState.addFlight) && Intrinsics.m123810e(this.addCar, softPackagesState.addCar) && Intrinsics.m123810e(this.addHotel, softPackagesState.addHotel) && Intrinsics.m123810e(this.originState, softPackagesState.originState) && Intrinsics.m123810e(this.maxBookableTravelers, softPackagesState.maxBookableTravelers) && Intrinsics.m123810e(this.maxTravelersErrorMessage, softPackagesState.maxTravelersErrorMessage) && Intrinsics.m123810e(this.validDaysUpperBoundInclusive, softPackagesState.validDaysUpperBoundInclusive);
    }

    /* renamed from: f, reason: from getter */
    public final Integer getMaxBookableTravelers() {
        return this.maxBookableTravelers;
    }

    /* renamed from: g, reason: from getter */
    public final String getMaxTravelersErrorMessage() {
        return this.maxTravelersErrorMessage;
    }

    /* renamed from: h, reason: from getter */
    public final LodgingLocationState getOriginState() {
        return this.originState;
    }

    public int hashCode() {
        EGDSBasicCheckBoxFragment eGDSBasicCheckBoxFragment = this.addFlight;
        int iHashCode = (eGDSBasicCheckBoxFragment == null ? 0 : eGDSBasicCheckBoxFragment.hashCode()) * 31;
        EGDSBasicCheckBoxFragment eGDSBasicCheckBoxFragment2 = this.addCar;
        int iHashCode2 = (iHashCode + (eGDSBasicCheckBoxFragment2 == null ? 0 : eGDSBasicCheckBoxFragment2.hashCode())) * 31;
        EGDSBasicCheckBoxFragment eGDSBasicCheckBoxFragment3 = this.addHotel;
        int iHashCode3 = (iHashCode2 + (eGDSBasicCheckBoxFragment3 == null ? 0 : eGDSBasicCheckBoxFragment3.hashCode())) * 31;
        LodgingLocationState lodgingLocationState = this.originState;
        int iHashCode4 = (iHashCode3 + (lodgingLocationState == null ? 0 : lodgingLocationState.hashCode())) * 31;
        Integer num = this.maxBookableTravelers;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.maxTravelersErrorMessage;
        int iHashCode6 = (iHashCode5 + (str == null ? 0 : str.hashCode())) * 31;
        SoftPackagesFragment.ValidDaysUpperBoundInclusive validDaysUpperBoundInclusive = this.validDaysUpperBoundInclusive;
        return iHashCode6 + (validDaysUpperBoundInclusive != null ? validDaysUpperBoundInclusive.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public final SoftPackagesFragment.ValidDaysUpperBoundInclusive getValidDaysUpperBoundInclusive() {
        return this.validDaysUpperBoundInclusive;
    }

    @NotNull
    public String toString() {
        return "SoftPackagesState(addFlight=" + this.addFlight + ", addCar=" + this.addCar + ", addHotel=" + this.addHotel + ", originState=" + this.originState + ", maxBookableTravelers=" + this.maxBookableTravelers + ", maxTravelersErrorMessage=" + this.maxTravelersErrorMessage + ", validDaysUpperBoundInclusive=" + this.validDaysUpperBoundInclusive + ")";
    }

    public SoftPackagesState(EGDSBasicCheckBoxFragment eGDSBasicCheckBoxFragment, EGDSBasicCheckBoxFragment eGDSBasicCheckBoxFragment2, EGDSBasicCheckBoxFragment eGDSBasicCheckBoxFragment3, LodgingLocationState lodgingLocationState, Integer num, String str, SoftPackagesFragment.ValidDaysUpperBoundInclusive validDaysUpperBoundInclusive) {
        this.addFlight = eGDSBasicCheckBoxFragment;
        this.addCar = eGDSBasicCheckBoxFragment2;
        this.addHotel = eGDSBasicCheckBoxFragment3;
        this.originState = lodgingLocationState;
        this.maxBookableTravelers = num;
        this.maxTravelersErrorMessage = str;
        this.validDaysUpperBoundInclusive = validDaysUpperBoundInclusive;
    }

    public /* synthetic */ SoftPackagesState(EGDSBasicCheckBoxFragment eGDSBasicCheckBoxFragment, EGDSBasicCheckBoxFragment eGDSBasicCheckBoxFragment2, EGDSBasicCheckBoxFragment eGDSBasicCheckBoxFragment3, LodgingLocationState lodgingLocationState, Integer num, String str, SoftPackagesFragment.ValidDaysUpperBoundInclusive validDaysUpperBoundInclusive, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : eGDSBasicCheckBoxFragment, (i14 & 2) != 0 ? null : eGDSBasicCheckBoxFragment2, (i14 & 4) != 0 ? null : eGDSBasicCheckBoxFragment3, (i14 & 8) != 0 ? null : lodgingLocationState, (i14 & 16) != 0 ? null : num, (i14 & 32) != 0 ? null : str, (i14 & 64) != 0 ? null : validDaysUpperBoundInclusive);
    }
}

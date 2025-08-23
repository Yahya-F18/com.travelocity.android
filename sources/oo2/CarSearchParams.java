package oo2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.SuggestionV4;
import java.time.LocalDate;
import java.time.LocalTime;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CarSearchParams.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u001a\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0019\u001a\u0004\b\u001d\u0010\u001bR$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R$\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010\u001e\u001a\u0004\b\u001c\u0010 \"\u0004\b$\u0010\"R$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R$\u0010\n\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010%\u001a\u0004\b#\u0010'\"\u0004\b*\u0010)R$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010+\u001a\u0004\b\u0018\u0010,\"\u0004\b-\u0010.¨\u0006/"}, m122960d2 = {"Loo2/a;", "", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;", "pickUpLocation", "dropOffLocation", "Ljava/time/LocalDate;", "pickUpDate", "dropOffDate", "Ljava/time/LocalTime;", "pickUpTime", "dropOffTime", "", "driverAge", "<init>", "(Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;Ljava/time/LocalDate;Ljava/time/LocalDate;Ljava/time/LocalTime;Ljava/time/LocalTime;Ljava/lang/Integer;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;", PhoneLaunchActivity.TAG, "()Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/time/LocalDate;", "e", "()Ljava/time/LocalDate;", "setPickUpDate", "(Ljava/time/LocalDate;)V", "d", "setDropOffDate", "Ljava/time/LocalTime;", "g", "()Ljava/time/LocalTime;", "setPickUpTime", "(Ljava/time/LocalTime;)V", "setDropOffTime", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "setDriverAge", "(Ljava/lang/Integer;)V", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: oo2.a, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class CarSearchParams {

    /* renamed from: h */
    public static final int f231196h = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final SuggestionV4 pickUpLocation;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final SuggestionV4 dropOffLocation;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public LocalDate pickUpDate;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public LocalDate dropOffDate;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public LocalTime pickUpTime;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public LocalTime dropOffTime;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public Integer driverAge;

    public CarSearchParams(SuggestionV4 suggestionV4, SuggestionV4 suggestionV42, LocalDate localDate, LocalDate localDate2, LocalTime localTime, LocalTime localTime2, Integer num) {
        this.pickUpLocation = suggestionV4;
        this.dropOffLocation = suggestionV42;
        this.pickUpDate = localDate;
        this.dropOffDate = localDate2;
        this.pickUpTime = localTime;
        this.dropOffTime = localTime2;
        this.driverAge = num;
    }

    /* renamed from: a, reason: from getter */
    public final Integer getDriverAge() {
        return this.driverAge;
    }

    /* renamed from: b, reason: from getter */
    public final LocalDate getDropOffDate() {
        return this.dropOffDate;
    }

    /* renamed from: c, reason: from getter */
    public final SuggestionV4 getDropOffLocation() {
        return this.dropOffLocation;
    }

    /* renamed from: d, reason: from getter */
    public final LocalTime getDropOffTime() {
        return this.dropOffTime;
    }

    /* renamed from: e, reason: from getter */
    public final LocalDate getPickUpDate() {
        return this.pickUpDate;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CarSearchParams)) {
            return false;
        }
        CarSearchParams carSearchParams = (CarSearchParams) other;
        return Intrinsics.m123810e(this.pickUpLocation, carSearchParams.pickUpLocation) && Intrinsics.m123810e(this.dropOffLocation, carSearchParams.dropOffLocation) && Intrinsics.m123810e(this.pickUpDate, carSearchParams.pickUpDate) && Intrinsics.m123810e(this.dropOffDate, carSearchParams.dropOffDate) && Intrinsics.m123810e(this.pickUpTime, carSearchParams.pickUpTime) && Intrinsics.m123810e(this.dropOffTime, carSearchParams.dropOffTime) && Intrinsics.m123810e(this.driverAge, carSearchParams.driverAge);
    }

    /* renamed from: f, reason: from getter */
    public final SuggestionV4 getPickUpLocation() {
        return this.pickUpLocation;
    }

    /* renamed from: g, reason: from getter */
    public final LocalTime getPickUpTime() {
        return this.pickUpTime;
    }

    public int hashCode() {
        SuggestionV4 suggestionV4 = this.pickUpLocation;
        int iHashCode = (suggestionV4 == null ? 0 : suggestionV4.hashCode()) * 31;
        SuggestionV4 suggestionV42 = this.dropOffLocation;
        int iHashCode2 = (iHashCode + (suggestionV42 == null ? 0 : suggestionV42.hashCode())) * 31;
        LocalDate localDate = this.pickUpDate;
        int iHashCode3 = (iHashCode2 + (localDate == null ? 0 : localDate.hashCode())) * 31;
        LocalDate localDate2 = this.dropOffDate;
        int iHashCode4 = (iHashCode3 + (localDate2 == null ? 0 : localDate2.hashCode())) * 31;
        LocalTime localTime = this.pickUpTime;
        int iHashCode5 = (iHashCode4 + (localTime == null ? 0 : localTime.hashCode())) * 31;
        LocalTime localTime2 = this.dropOffTime;
        int iHashCode6 = (iHashCode5 + (localTime2 == null ? 0 : localTime2.hashCode())) * 31;
        Integer num = this.driverAge;
        return iHashCode6 + (num != null ? num.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CarSearchParams(pickUpLocation=" + this.pickUpLocation + ", dropOffLocation=" + this.dropOffLocation + ", pickUpDate=" + this.pickUpDate + ", dropOffDate=" + this.dropOffDate + ", pickUpTime=" + this.pickUpTime + ", dropOffTime=" + this.dropOffTime + ", driverAge=" + this.driverAge + ")";
    }
}

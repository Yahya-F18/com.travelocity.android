package yh2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.time.LocalDate;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.EnumC51616xz;
import org.jetbrains.annotations.NotNull;

/* compiled from: PropertyAvailabilityData.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\"\b\u0081\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0017\u001a\u00020\n2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u0013R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u0019\u0010!R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010\u0015R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b\u001f\u0010'R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/¨\u00060"}, m122960d2 = {"Lyh2/b;", "", "Ljava/time/LocalDate;", "dateObj", "", "dateText", "Lyh2/g;", "availability", "", "minStay", "", "isSelectable", "Lmd0/xz;", "checkInSelectabilityMessage", "Lyh2/a;", "checkOutSelectabilityMessage", "<init>", "(Ljava/time/LocalDate;Ljava/lang/String;Lyh2/g;IZLmd0/xz;Lyh2/a;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/time/LocalDate;", "getDateObj", "()Ljava/time/LocalDate;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lyh2/g;", "()Lyh2/g;", "d", "I", "getMinStay", "e", "Z", "()Z", PhoneLaunchActivity.TAG, "Lmd0/xz;", "getCheckInSelectabilityMessage", "()Lmd0/xz;", "g", "Lyh2/a;", "getCheckOutSelectabilityMessage", "()Lyh2/a;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: yh2.b, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class AvailabilityDay {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final LocalDate dateObj;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String dateText;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC85449g availability;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final int minStay;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final boolean isSelectable;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final EnumC51616xz checkInSelectabilityMessage;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final EnumC85443a checkOutSelectabilityMessage;

    public AvailabilityDay(@NotNull LocalDate dateObj, @NotNull String dateText, @NotNull EnumC85449g availability, int i14, boolean z14, EnumC51616xz enumC51616xz, EnumC85443a enumC85443a) {
        Intrinsics.checkNotNullParameter(dateObj, "dateObj");
        Intrinsics.checkNotNullParameter(dateText, "dateText");
        Intrinsics.checkNotNullParameter(availability, "availability");
        this.dateObj = dateObj;
        this.dateText = dateText;
        this.availability = availability;
        this.minStay = i14;
        this.isSelectable = z14;
        this.checkInSelectabilityMessage = enumC51616xz;
        this.checkOutSelectabilityMessage = enumC85443a;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final EnumC85449g getAvailability() {
        return this.availability;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getDateText() {
        return this.dateText;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getIsSelectable() {
        return this.isSelectable;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AvailabilityDay)) {
            return false;
        }
        AvailabilityDay availabilityDay = (AvailabilityDay) other;
        return Intrinsics.m123810e(this.dateObj, availabilityDay.dateObj) && Intrinsics.m123810e(this.dateText, availabilityDay.dateText) && this.availability == availabilityDay.availability && this.minStay == availabilityDay.minStay && this.isSelectable == availabilityDay.isSelectable && this.checkInSelectabilityMessage == availabilityDay.checkInSelectabilityMessage && this.checkOutSelectabilityMessage == availabilityDay.checkOutSelectabilityMessage;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.dateObj.hashCode() * 31) + this.dateText.hashCode()) * 31) + this.availability.hashCode()) * 31) + Integer.hashCode(this.minStay)) * 31) + Boolean.hashCode(this.isSelectable)) * 31;
        EnumC51616xz enumC51616xz = this.checkInSelectabilityMessage;
        int iHashCode2 = (iHashCode + (enumC51616xz == null ? 0 : enumC51616xz.hashCode())) * 31;
        EnumC85443a enumC85443a = this.checkOutSelectabilityMessage;
        return iHashCode2 + (enumC85443a != null ? enumC85443a.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AvailabilityDay(dateObj=" + this.dateObj + ", dateText=" + this.dateText + ", availability=" + this.availability + ", minStay=" + this.minStay + ", isSelectable=" + this.isSelectable + ", checkInSelectabilityMessage=" + this.checkInSelectabilityMessage + ", checkOutSelectabilityMessage=" + this.checkOutSelectabilityMessage + ")";
    }
}

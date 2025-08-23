package c42;

import as.FlightsExperienceActionButtonFragment;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SeatDetailsModel.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u000eR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b\u0019\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0016\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u001a\u0010\u000eR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0017\u001a\u0004\b\u001d\u0010\u000eR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001b\u001a\u0004\b\u001e\u0010\u001cR\u0019\u0010\n\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001b\u001a\u0004\b\u001f\u0010\u001c¨\u0006 "}, m122960d2 = {"Lc42/h;", "", "", "seatName", "seatType", "Las/x0;", "seatDetailsButton", "seatSelectPrice", "seatUnselectPrice", "selectButton", "unselectButton", "<init>", "(Ljava/lang/String;Ljava/lang/String;Las/x0;Ljava/lang/String;Ljava/lang/String;Las/x0;Las/x0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "d", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Las/x0;", "()Las/x0;", "e", PhoneLaunchActivity.TAG, "g", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: c42.h, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class SeatSelectionFooter {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String seatName;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String seatType;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final FlightsExperienceActionButtonFragment seatDetailsButton;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String seatSelectPrice;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String seatUnselectPrice;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final FlightsExperienceActionButtonFragment selectButton;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final FlightsExperienceActionButtonFragment unselectButton;

    public SeatSelectionFooter(String str, String str2, @NotNull FlightsExperienceActionButtonFragment seatDetailsButton, @NotNull String seatSelectPrice, @NotNull String seatUnselectPrice, FlightsExperienceActionButtonFragment flightsExperienceActionButtonFragment, FlightsExperienceActionButtonFragment flightsExperienceActionButtonFragment2) {
        Intrinsics.checkNotNullParameter(seatDetailsButton, "seatDetailsButton");
        Intrinsics.checkNotNullParameter(seatSelectPrice, "seatSelectPrice");
        Intrinsics.checkNotNullParameter(seatUnselectPrice, "seatUnselectPrice");
        this.seatName = str;
        this.seatType = str2;
        this.seatDetailsButton = seatDetailsButton;
        this.seatSelectPrice = seatSelectPrice;
        this.seatUnselectPrice = seatUnselectPrice;
        this.selectButton = flightsExperienceActionButtonFragment;
        this.unselectButton = flightsExperienceActionButtonFragment2;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final FlightsExperienceActionButtonFragment getSeatDetailsButton() {
        return this.seatDetailsButton;
    }

    /* renamed from: b, reason: from getter */
    public final String getSeatName() {
        return this.seatName;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getSeatSelectPrice() {
        return this.seatSelectPrice;
    }

    /* renamed from: d, reason: from getter */
    public final String getSeatType() {
        return this.seatType;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getSeatUnselectPrice() {
        return this.seatUnselectPrice;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SeatSelectionFooter)) {
            return false;
        }
        SeatSelectionFooter seatSelectionFooter = (SeatSelectionFooter) other;
        return Intrinsics.m123810e(this.seatName, seatSelectionFooter.seatName) && Intrinsics.m123810e(this.seatType, seatSelectionFooter.seatType) && Intrinsics.m123810e(this.seatDetailsButton, seatSelectionFooter.seatDetailsButton) && Intrinsics.m123810e(this.seatSelectPrice, seatSelectionFooter.seatSelectPrice) && Intrinsics.m123810e(this.seatUnselectPrice, seatSelectionFooter.seatUnselectPrice) && Intrinsics.m123810e(this.selectButton, seatSelectionFooter.selectButton) && Intrinsics.m123810e(this.unselectButton, seatSelectionFooter.unselectButton);
    }

    /* renamed from: f, reason: from getter */
    public final FlightsExperienceActionButtonFragment getSelectButton() {
        return this.selectButton;
    }

    /* renamed from: g, reason: from getter */
    public final FlightsExperienceActionButtonFragment getUnselectButton() {
        return this.unselectButton;
    }

    public int hashCode() {
        String str = this.seatName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.seatType;
        int iHashCode2 = (((((((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.seatDetailsButton.hashCode()) * 31) + this.seatSelectPrice.hashCode()) * 31) + this.seatUnselectPrice.hashCode()) * 31;
        FlightsExperienceActionButtonFragment flightsExperienceActionButtonFragment = this.selectButton;
        int iHashCode3 = (iHashCode2 + (flightsExperienceActionButtonFragment == null ? 0 : flightsExperienceActionButtonFragment.hashCode())) * 31;
        FlightsExperienceActionButtonFragment flightsExperienceActionButtonFragment2 = this.unselectButton;
        return iHashCode3 + (flightsExperienceActionButtonFragment2 != null ? flightsExperienceActionButtonFragment2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SeatSelectionFooter(seatName=" + this.seatName + ", seatType=" + this.seatType + ", seatDetailsButton=" + this.seatDetailsButton + ", seatSelectPrice=" + this.seatSelectPrice + ", seatUnselectPrice=" + this.seatUnselectPrice + ", selectButton=" + this.selectButton + ", unselectButton=" + this.unselectButton + ")";
    }
}

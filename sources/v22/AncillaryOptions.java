package v22;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.EnumC46789an;
import md0.bz0;
import org.jetbrains.annotations.NotNull;

/* compiled from: BaggageAncillaryDetailsLoadedData.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0081\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u0011R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001e\u001a\u0004\b\u0019\u0010\u0011R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b$\u0010\u001e\u001a\u0004\b%\u0010\u0011R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b&\u0010\u001e\u001a\u0004\b \u0010\u0011R\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b\u001f\u0010)¨\u0006*"}, m122960d2 = {"Lv22/b;", "", "Lmd0/an;", "baggageType", "", "groupName", "errorMessage", "Lmd0/bz0;", "optionType", "selected", "subHeading", "", "Lv22/o;", UrlParamsAndKeys.optionsParam, "<init>", "(Lmd0/an;Ljava/lang/String;Ljava/lang/String;Lmd0/bz0;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/an;", "getBaggageType", "()Lmd0/an;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Lmd0/bz0;", "getOptionType", "()Lmd0/bz0;", "e", "getSelected", PhoneLaunchActivity.TAG, "g", "Ljava/util/List;", "()Ljava/util/List;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: v22.b, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class AncillaryOptions {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC46789an baggageType;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String groupName;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String errorMessage;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final bz0 optionType;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String selected;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String subHeading;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Options> options;

    public AncillaryOptions(@NotNull EnumC46789an baggageType, String str, String str2, @NotNull bz0 optionType, String str3, String str4, @NotNull List<Options> options) {
        Intrinsics.checkNotNullParameter(baggageType, "baggageType");
        Intrinsics.checkNotNullParameter(optionType, "optionType");
        Intrinsics.checkNotNullParameter(options, "options");
        this.baggageType = baggageType;
        this.groupName = str;
        this.errorMessage = str2;
        this.optionType = optionType;
        this.selected = str3;
        this.subHeading = str4;
        this.options = options;
    }

    /* renamed from: a, reason: from getter */
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    /* renamed from: b, reason: from getter */
    public final String getGroupName() {
        return this.groupName;
    }

    @NotNull
    /* renamed from: c */
    public final List<Options> m242361c() {
        return this.options;
    }

    /* renamed from: d, reason: from getter */
    public final String getSubHeading() {
        return this.subHeading;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AncillaryOptions)) {
            return false;
        }
        AncillaryOptions ancillaryOptions = (AncillaryOptions) other;
        return this.baggageType == ancillaryOptions.baggageType && Intrinsics.m123810e(this.groupName, ancillaryOptions.groupName) && Intrinsics.m123810e(this.errorMessage, ancillaryOptions.errorMessage) && this.optionType == ancillaryOptions.optionType && Intrinsics.m123810e(this.selected, ancillaryOptions.selected) && Intrinsics.m123810e(this.subHeading, ancillaryOptions.subHeading) && Intrinsics.m123810e(this.options, ancillaryOptions.options);
    }

    public int hashCode() {
        int iHashCode = this.baggageType.hashCode() * 31;
        String str = this.groupName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.errorMessage;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.optionType.hashCode()) * 31;
        String str3 = this.selected;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.subHeading;
        return ((iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.options.hashCode();
    }

    @NotNull
    public String toString() {
        return "AncillaryOptions(baggageType=" + this.baggageType + ", groupName=" + this.groupName + ", errorMessage=" + this.errorMessage + ", optionType=" + this.optionType + ", selected=" + this.selected + ", subHeading=" + this.subHeading + ", options=" + this.options + ")";
    }
}

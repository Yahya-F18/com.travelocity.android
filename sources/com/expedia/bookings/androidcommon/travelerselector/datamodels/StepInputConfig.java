package com.expedia.bookings.androidcommon.travelerselector.datamodels;

import android.os.Parcel;
import android.os.Parcelable;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TravelerSelectorConfig.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010 \u001a\u00020\bHÆ\u0003J\t\u0010!\u001a\u00020\bHÆ\u0003J\t\u0010\"\u001a\u00020\u000bHÆ\u0003J\t\u0010#\u001a\u00020\u000bHÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u000eHÆ\u0003J]\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eHÆ\u0001J\u0006\u0010&\u001a\u00020\bJ\u0013\u0010'\u001a\u00020\u000b2\b\u0010(\u001a\u0004\u0018\u00010)HÖ\u0003J\t\u0010*\u001a\u00020\bHÖ\u0001J\t\u0010+\u001a\u00020\u0005HÖ\u0001J\u0016\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0019R\u0011\u0010\f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c¨\u00061"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/StepInputConfig;", "Landroid/os/Parcelable;", Constants.HOTEL_FILTER_TRAVELER_TYPE, "Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/TravelerType;", PillElement.JSON_PROPERTY_LABEL, "", "caption", "minVal", "", "maxVal", "isAgeAssisted", "", "requireInfantSeatInput", "ageInputConfig", "Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/AgeInputConfig;", "<init>", "(Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/TravelerType;Ljava/lang/String;Ljava/lang/String;IIZZLcom/expedia/bookings/androidcommon/travelerselector/datamodels/AgeInputConfig;)V", "getTravelerType", "()Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/TravelerType;", "getLabel", "()Ljava/lang/String;", "getCaption", "getMinVal", "()I", "getMaxVal", "()Z", "getRequireInfantSeatInput", "getAgeInputConfig", "()Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/AgeInputConfig;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "describeContents", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class StepInputConfig implements Parcelable {
    public static final int $stable = 8;

    @NotNull
    public static final Parcelable.Creator<StepInputConfig> CREATOR = new Creator();
    private final AgeInputConfig ageInputConfig;
    private final String caption;
    private final boolean isAgeAssisted;

    @NotNull
    private final String label;
    private final int maxVal;
    private final int minVal;
    private final boolean requireInfantSeatInput;

    @NotNull
    private final TravelerType travelerType;

    /* compiled from: TravelerSelectorConfig.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Creator implements Parcelable.Creator<StepInputConfig> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final StepInputConfig createFromParcel(Parcel parcel) {
            boolean z14;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            TravelerType travelerTypeValueOf = TravelerType.valueOf(parcel.readString());
            String string = parcel.readString();
            String string2 = parcel.readString();
            int i14 = parcel.readInt();
            int i15 = parcel.readInt();
            boolean z15 = false;
            if (parcel.readInt() != 0) {
                z14 = false;
                z15 = true;
            } else {
                z14 = false;
            }
            return new StepInputConfig(travelerTypeValueOf, string, string2, i14, i15, z15, parcel.readInt() == 0 ? z14 : true, parcel.readInt() == 0 ? null : AgeInputConfig.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final StepInputConfig[] newArray(int i14) {
            return new StepInputConfig[i14];
        }
    }

    public StepInputConfig(@NotNull TravelerType travelerType, @NotNull String label, String str, int i14, int i15, boolean z14, boolean z15, AgeInputConfig ageInputConfig) {
        Intrinsics.checkNotNullParameter(travelerType, "travelerType");
        Intrinsics.checkNotNullParameter(label, "label");
        this.travelerType = travelerType;
        this.label = label;
        this.caption = str;
        this.minVal = i14;
        this.maxVal = i15;
        this.isAgeAssisted = z14;
        this.requireInfantSeatInput = z15;
        this.ageInputConfig = ageInputConfig;
    }

    public static /* synthetic */ StepInputConfig copy$default(StepInputConfig stepInputConfig, TravelerType travelerType, String str, String str2, int i14, int i15, boolean z14, boolean z15, AgeInputConfig ageInputConfig, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            travelerType = stepInputConfig.travelerType;
        }
        if ((i16 & 2) != 0) {
            str = stepInputConfig.label;
        }
        if ((i16 & 4) != 0) {
            str2 = stepInputConfig.caption;
        }
        if ((i16 & 8) != 0) {
            i14 = stepInputConfig.minVal;
        }
        if ((i16 & 16) != 0) {
            i15 = stepInputConfig.maxVal;
        }
        if ((i16 & 32) != 0) {
            z14 = stepInputConfig.isAgeAssisted;
        }
        if ((i16 & 64) != 0) {
            z15 = stepInputConfig.requireInfantSeatInput;
        }
        if ((i16 & 128) != 0) {
            ageInputConfig = stepInputConfig.ageInputConfig;
        }
        boolean z16 = z15;
        AgeInputConfig ageInputConfig2 = ageInputConfig;
        int i17 = i15;
        boolean z17 = z14;
        return stepInputConfig.copy(travelerType, str, str2, i14, i17, z17, z16, ageInputConfig2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final TravelerType getTravelerType() {
        return this.travelerType;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* renamed from: component3, reason: from getter */
    public final String getCaption() {
        return this.caption;
    }

    /* renamed from: component4, reason: from getter */
    public final int getMinVal() {
        return this.minVal;
    }

    /* renamed from: component5, reason: from getter */
    public final int getMaxVal() {
        return this.maxVal;
    }

    /* renamed from: component6, reason: from getter */
    public final boolean getIsAgeAssisted() {
        return this.isAgeAssisted;
    }

    /* renamed from: component7, reason: from getter */
    public final boolean getRequireInfantSeatInput() {
        return this.requireInfantSeatInput;
    }

    /* renamed from: component8, reason: from getter */
    public final AgeInputConfig getAgeInputConfig() {
        return this.ageInputConfig;
    }

    @NotNull
    public final StepInputConfig copy(@NotNull TravelerType travelerType, @NotNull String label, String caption, int minVal, int maxVal, boolean isAgeAssisted, boolean requireInfantSeatInput, AgeInputConfig ageInputConfig) {
        Intrinsics.checkNotNullParameter(travelerType, "travelerType");
        Intrinsics.checkNotNullParameter(label, "label");
        return new StepInputConfig(travelerType, label, caption, minVal, maxVal, isAgeAssisted, requireInfantSeatInput, ageInputConfig);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StepInputConfig)) {
            return false;
        }
        StepInputConfig stepInputConfig = (StepInputConfig) other;
        return this.travelerType == stepInputConfig.travelerType && Intrinsics.m123810e(this.label, stepInputConfig.label) && Intrinsics.m123810e(this.caption, stepInputConfig.caption) && this.minVal == stepInputConfig.minVal && this.maxVal == stepInputConfig.maxVal && this.isAgeAssisted == stepInputConfig.isAgeAssisted && this.requireInfantSeatInput == stepInputConfig.requireInfantSeatInput && Intrinsics.m123810e(this.ageInputConfig, stepInputConfig.ageInputConfig);
    }

    public final AgeInputConfig getAgeInputConfig() {
        return this.ageInputConfig;
    }

    public final String getCaption() {
        return this.caption;
    }

    @NotNull
    public final String getLabel() {
        return this.label;
    }

    public final int getMaxVal() {
        return this.maxVal;
    }

    public final int getMinVal() {
        return this.minVal;
    }

    public final boolean getRequireInfantSeatInput() {
        return this.requireInfantSeatInput;
    }

    @NotNull
    public final TravelerType getTravelerType() {
        return this.travelerType;
    }

    public int hashCode() {
        int iHashCode = ((this.travelerType.hashCode() * 31) + this.label.hashCode()) * 31;
        String str = this.caption;
        int iHashCode2 = (((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.minVal)) * 31) + Integer.hashCode(this.maxVal)) * 31) + Boolean.hashCode(this.isAgeAssisted)) * 31) + Boolean.hashCode(this.requireInfantSeatInput)) * 31;
        AgeInputConfig ageInputConfig = this.ageInputConfig;
        return iHashCode2 + (ageInputConfig != null ? ageInputConfig.hashCode() : 0);
    }

    public final boolean isAgeAssisted() {
        return this.isAgeAssisted;
    }

    @NotNull
    public String toString() {
        return "StepInputConfig(travelerType=" + this.travelerType + ", label=" + this.label + ", caption=" + this.caption + ", minVal=" + this.minVal + ", maxVal=" + this.maxVal + ", isAgeAssisted=" + this.isAgeAssisted + ", requireInfantSeatInput=" + this.requireInfantSeatInput + ", ageInputConfig=" + this.ageInputConfig + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.travelerType.name());
        dest.writeString(this.label);
        dest.writeString(this.caption);
        dest.writeInt(this.minVal);
        dest.writeInt(this.maxVal);
        dest.writeInt(this.isAgeAssisted ? 1 : 0);
        dest.writeInt(this.requireInfantSeatInput ? 1 : 0);
        AgeInputConfig ageInputConfig = this.ageInputConfig;
        if (ageInputConfig == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            ageInputConfig.writeToParcel(dest, flags);
        }
    }

    public /* synthetic */ StepInputConfig(TravelerType travelerType, String str, String str2, int i14, int i15, boolean z14, boolean z15, AgeInputConfig ageInputConfig, int i16, DefaultConstructorMarker defaultConstructorMarker) {
        this(travelerType, str, (i16 & 4) != 0 ? null : str2, (i16 & 8) != 0 ? 0 : i14, (i16 & 16) != 0 ? Integer.MAX_VALUE : i15, (i16 & 32) != 0 ? false : z14, (i16 & 64) != 0 ? false : z15, (i16 & 128) != 0 ? null : ageInputConfig);
    }
}

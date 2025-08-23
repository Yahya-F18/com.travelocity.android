package com.expedia.bookings.androidcommon.travelerselector.datamodels;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TravelerSelectorConfig.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010\u001e\u001a\u00020\fHÆ\u0003JQ\u0010\u001f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001J\u0006\u0010 \u001a\u00020!J\u0013\u0010\"\u001a\u00020\f2\b\u0010#\u001a\u0004\u0018\u00010$HÖ\u0003J\t\u0010%\u001a\u00020!HÖ\u0001J\t\u0010&\u001a\u00020\bHÖ\u0001J\u0016\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020!R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0013\u0010\n\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006,"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/TravelerSelectorInputConfig;", "Landroid/os/Parcelable;", "stepConfigList", "", "Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/StepInputConfig;", "validations", "Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/TravelerSelectorValidations;", "airLineAgeRules", "", "tooManyTravelersErrorMessage", "invalidChildAgesErrorMessage", "shouldShowSDUISearchFormNewDesign", "", "<init>", "(Ljava/util/List;Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/TravelerSelectorValidations;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getStepConfigList", "()Ljava/util/List;", "getValidations", "()Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/TravelerSelectorValidations;", "getAirLineAgeRules", "()Ljava/lang/String;", "getTooManyTravelersErrorMessage", "getInvalidChildAgesErrorMessage", "getShouldShowSDUISearchFormNewDesign", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class TravelerSelectorInputConfig implements Parcelable {
    public static final int $stable = 8;

    @NotNull
    public static final Parcelable.Creator<TravelerSelectorInputConfig> CREATOR = new Creator();
    private final String airLineAgeRules;
    private final String invalidChildAgesErrorMessage;
    private final boolean shouldShowSDUISearchFormNewDesign;

    @NotNull
    private final List<StepInputConfig> stepConfigList;
    private final String tooManyTravelersErrorMessage;

    @NotNull
    private final TravelerSelectorValidations validations;

    /* compiled from: TravelerSelectorConfig.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Creator implements Parcelable.Creator<TravelerSelectorInputConfig> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final TravelerSelectorInputConfig createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i14 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i14);
            for (int i15 = 0; i15 != i14; i15++) {
                arrayList.add(StepInputConfig.CREATOR.createFromParcel(parcel));
            }
            return new TravelerSelectorInputConfig(arrayList, TravelerSelectorValidations.CREATOR.createFromParcel(parcel), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() != 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final TravelerSelectorInputConfig[] newArray(int i14) {
            return new TravelerSelectorInputConfig[i14];
        }
    }

    public TravelerSelectorInputConfig(@NotNull List<StepInputConfig> stepConfigList, @NotNull TravelerSelectorValidations validations, String str, String str2, String str3, boolean z14) {
        Intrinsics.checkNotNullParameter(stepConfigList, "stepConfigList");
        Intrinsics.checkNotNullParameter(validations, "validations");
        this.stepConfigList = stepConfigList;
        this.validations = validations;
        this.airLineAgeRules = str;
        this.tooManyTravelersErrorMessage = str2;
        this.invalidChildAgesErrorMessage = str3;
        this.shouldShowSDUISearchFormNewDesign = z14;
    }

    public static /* synthetic */ TravelerSelectorInputConfig copy$default(TravelerSelectorInputConfig travelerSelectorInputConfig, List list, TravelerSelectorValidations travelerSelectorValidations, String str, String str2, String str3, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            list = travelerSelectorInputConfig.stepConfigList;
        }
        if ((i14 & 2) != 0) {
            travelerSelectorValidations = travelerSelectorInputConfig.validations;
        }
        if ((i14 & 4) != 0) {
            str = travelerSelectorInputConfig.airLineAgeRules;
        }
        if ((i14 & 8) != 0) {
            str2 = travelerSelectorInputConfig.tooManyTravelersErrorMessage;
        }
        if ((i14 & 16) != 0) {
            str3 = travelerSelectorInputConfig.invalidChildAgesErrorMessage;
        }
        if ((i14 & 32) != 0) {
            z14 = travelerSelectorInputConfig.shouldShowSDUISearchFormNewDesign;
        }
        String str4 = str3;
        boolean z15 = z14;
        return travelerSelectorInputConfig.copy(list, travelerSelectorValidations, str, str2, str4, z15);
    }

    @NotNull
    public final List<StepInputConfig> component1() {
        return this.stepConfigList;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final TravelerSelectorValidations getValidations() {
        return this.validations;
    }

    /* renamed from: component3, reason: from getter */
    public final String getAirLineAgeRules() {
        return this.airLineAgeRules;
    }

    /* renamed from: component4, reason: from getter */
    public final String getTooManyTravelersErrorMessage() {
        return this.tooManyTravelersErrorMessage;
    }

    /* renamed from: component5, reason: from getter */
    public final String getInvalidChildAgesErrorMessage() {
        return this.invalidChildAgesErrorMessage;
    }

    /* renamed from: component6, reason: from getter */
    public final boolean getShouldShowSDUISearchFormNewDesign() {
        return this.shouldShowSDUISearchFormNewDesign;
    }

    @NotNull
    public final TravelerSelectorInputConfig copy(@NotNull List<StepInputConfig> stepConfigList, @NotNull TravelerSelectorValidations validations, String airLineAgeRules, String tooManyTravelersErrorMessage, String invalidChildAgesErrorMessage, boolean shouldShowSDUISearchFormNewDesign) {
        Intrinsics.checkNotNullParameter(stepConfigList, "stepConfigList");
        Intrinsics.checkNotNullParameter(validations, "validations");
        return new TravelerSelectorInputConfig(stepConfigList, validations, airLineAgeRules, tooManyTravelersErrorMessage, invalidChildAgesErrorMessage, shouldShowSDUISearchFormNewDesign);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TravelerSelectorInputConfig)) {
            return false;
        }
        TravelerSelectorInputConfig travelerSelectorInputConfig = (TravelerSelectorInputConfig) other;
        return Intrinsics.m123810e(this.stepConfigList, travelerSelectorInputConfig.stepConfigList) && Intrinsics.m123810e(this.validations, travelerSelectorInputConfig.validations) && Intrinsics.m123810e(this.airLineAgeRules, travelerSelectorInputConfig.airLineAgeRules) && Intrinsics.m123810e(this.tooManyTravelersErrorMessage, travelerSelectorInputConfig.tooManyTravelersErrorMessage) && Intrinsics.m123810e(this.invalidChildAgesErrorMessage, travelerSelectorInputConfig.invalidChildAgesErrorMessage) && this.shouldShowSDUISearchFormNewDesign == travelerSelectorInputConfig.shouldShowSDUISearchFormNewDesign;
    }

    public final String getAirLineAgeRules() {
        return this.airLineAgeRules;
    }

    public final String getInvalidChildAgesErrorMessage() {
        return this.invalidChildAgesErrorMessage;
    }

    public final boolean getShouldShowSDUISearchFormNewDesign() {
        return this.shouldShowSDUISearchFormNewDesign;
    }

    @NotNull
    public final List<StepInputConfig> getStepConfigList() {
        return this.stepConfigList;
    }

    public final String getTooManyTravelersErrorMessage() {
        return this.tooManyTravelersErrorMessage;
    }

    @NotNull
    public final TravelerSelectorValidations getValidations() {
        return this.validations;
    }

    public int hashCode() {
        int iHashCode = ((this.stepConfigList.hashCode() * 31) + this.validations.hashCode()) * 31;
        String str = this.airLineAgeRules;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.tooManyTravelersErrorMessage;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.invalidChildAgesErrorMessage;
        return ((iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31) + Boolean.hashCode(this.shouldShowSDUISearchFormNewDesign);
    }

    @NotNull
    public String toString() {
        return "TravelerSelectorInputConfig(stepConfigList=" + this.stepConfigList + ", validations=" + this.validations + ", airLineAgeRules=" + this.airLineAgeRules + ", tooManyTravelersErrorMessage=" + this.tooManyTravelersErrorMessage + ", invalidChildAgesErrorMessage=" + this.invalidChildAgesErrorMessage + ", shouldShowSDUISearchFormNewDesign=" + this.shouldShowSDUISearchFormNewDesign + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        List<StepInputConfig> list = this.stepConfigList;
        dest.writeInt(list.size());
        Iterator<StepInputConfig> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, flags);
        }
        this.validations.writeToParcel(dest, flags);
        dest.writeString(this.airLineAgeRules);
        dest.writeString(this.tooManyTravelersErrorMessage);
        dest.writeString(this.invalidChildAgesErrorMessage);
        dest.writeInt(this.shouldShowSDUISearchFormNewDesign ? 1 : 0);
    }

    public /* synthetic */ TravelerSelectorInputConfig(List list, TravelerSelectorValidations travelerSelectorValidations, String str, String str2, String str3, boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, travelerSelectorValidations, (i14 & 4) != 0 ? null : str, (i14 & 8) != 0 ? null : str2, (i14 & 16) != 0 ? null : str3, (i14 & 32) != 0 ? false : z14);
    }
}

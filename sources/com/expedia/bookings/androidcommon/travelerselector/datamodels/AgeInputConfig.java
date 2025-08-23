package com.expedia.bookings.androidcommon.travelerselector.datamodels;

import android.os.Parcel;
import android.os.Parcelable;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TravelerSelectorConfig.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\bHÆ\u0003J-\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0006\u0010\u0015\u001a\u00020\u0016J\u0013\u0010\u0017\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0016HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006!"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/AgeInputConfig;", "Landroid/os/Parcelable;", PillElement.JSON_PROPERTY_LABEL, "", "dropDownValues", "", "Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/Age;", "shouldShowSDUISearchFormNewDesign", "", "<init>", "(Ljava/lang/String;Ljava/util/List;Z)V", "getLabel", "()Ljava/lang/String;", "getDropDownValues", "()Ljava/util/List;", "getShouldShowSDUISearchFormNewDesign", "()Z", "component1", "component2", "component3", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class AgeInputConfig implements Parcelable {
    public static final int $stable = 8;

    @NotNull
    public static final Parcelable.Creator<AgeInputConfig> CREATOR = new Creator();

    @NotNull
    private final List<Age> dropDownValues;

    @NotNull
    private final String label;
    private final boolean shouldShowSDUISearchFormNewDesign;

    /* compiled from: TravelerSelectorConfig.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Creator implements Parcelable.Creator<AgeInputConfig> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final AgeInputConfig createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            int i14 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i14);
            for (int i15 = 0; i15 != i14; i15++) {
                arrayList.add(Age.CREATOR.createFromParcel(parcel));
            }
            return new AgeInputConfig(string, arrayList, parcel.readInt() != 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final AgeInputConfig[] newArray(int i14) {
            return new AgeInputConfig[i14];
        }
    }

    public AgeInputConfig(@NotNull String label, @NotNull List<Age> dropDownValues, boolean z14) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(dropDownValues, "dropDownValues");
        this.label = label;
        this.dropDownValues = dropDownValues;
        this.shouldShowSDUISearchFormNewDesign = z14;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AgeInputConfig copy$default(AgeInputConfig ageInputConfig, String str, List list, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = ageInputConfig.label;
        }
        if ((i14 & 2) != 0) {
            list = ageInputConfig.dropDownValues;
        }
        if ((i14 & 4) != 0) {
            z14 = ageInputConfig.shouldShowSDUISearchFormNewDesign;
        }
        return ageInputConfig.copy(str, list, z14);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    @NotNull
    public final List<Age> component2() {
        return this.dropDownValues;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getShouldShowSDUISearchFormNewDesign() {
        return this.shouldShowSDUISearchFormNewDesign;
    }

    @NotNull
    public final AgeInputConfig copy(@NotNull String label, @NotNull List<Age> dropDownValues, boolean shouldShowSDUISearchFormNewDesign) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(dropDownValues, "dropDownValues");
        return new AgeInputConfig(label, dropDownValues, shouldShowSDUISearchFormNewDesign);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AgeInputConfig)) {
            return false;
        }
        AgeInputConfig ageInputConfig = (AgeInputConfig) other;
        return Intrinsics.m123810e(this.label, ageInputConfig.label) && Intrinsics.m123810e(this.dropDownValues, ageInputConfig.dropDownValues) && this.shouldShowSDUISearchFormNewDesign == ageInputConfig.shouldShowSDUISearchFormNewDesign;
    }

    @NotNull
    public final List<Age> getDropDownValues() {
        return this.dropDownValues;
    }

    @NotNull
    public final String getLabel() {
        return this.label;
    }

    public final boolean getShouldShowSDUISearchFormNewDesign() {
        return this.shouldShowSDUISearchFormNewDesign;
    }

    public int hashCode() {
        return (((this.label.hashCode() * 31) + this.dropDownValues.hashCode()) * 31) + Boolean.hashCode(this.shouldShowSDUISearchFormNewDesign);
    }

    @NotNull
    public String toString() {
        return "AgeInputConfig(label=" + this.label + ", dropDownValues=" + this.dropDownValues + ", shouldShowSDUISearchFormNewDesign=" + this.shouldShowSDUISearchFormNewDesign + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.label);
        List<Age> list = this.dropDownValues;
        dest.writeInt(list.size());
        Iterator<Age> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, flags);
        }
        dest.writeInt(this.shouldShowSDUISearchFormNewDesign ? 1 : 0);
    }

    public /* synthetic */ AgeInputConfig(String str, List list, boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, list, (i14 & 4) != 0 ? false : z14);
    }
}

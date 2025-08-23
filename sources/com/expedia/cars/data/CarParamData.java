package com.expedia.cars.data;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CarParamData.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\f\u001a\u00020\rJ\u0016\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\rR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/cars/data/CarParamData;", "Landroid/os/Parcelable;", "carSearchParamsData", "Lcom/expedia/cars/data/CarSearchParamsData;", "piid", "", "<init>", "(Lcom/expedia/cars/data/CarSearchParamsData;Ljava/lang/String;)V", "getCarSearchParamsData", "()Lcom/expedia/cars/data/CarSearchParamsData;", "getPiid", "()Ljava/lang/String;", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class CarParamData implements Parcelable {
    public static final int $stable = 8;

    @NotNull
    public static final Parcelable.Creator<CarParamData> CREATOR = new Creator();
    private final CarSearchParamsData carSearchParamsData;
    private final String piid;

    /* compiled from: CarParamData.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Creator implements Parcelable.Creator<CarParamData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CarParamData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new CarParamData(parcel.readInt() == 0 ? null : CarSearchParamsData.CREATOR.createFromParcel(parcel), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CarParamData[] newArray(int i14) {
            return new CarParamData[i14];
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CarParamData() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final CarSearchParamsData getCarSearchParamsData() {
        return this.carSearchParamsData;
    }

    public final String getPiid() {
        return this.piid;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        CarSearchParamsData carSearchParamsData = this.carSearchParamsData;
        if (carSearchParamsData == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            carSearchParamsData.writeToParcel(dest, flags);
        }
        dest.writeString(this.piid);
    }

    public CarParamData(CarSearchParamsData carSearchParamsData, String str) {
        this.carSearchParamsData = carSearchParamsData;
        this.piid = str;
    }

    public /* synthetic */ CarParamData(CarSearchParamsData carSearchParamsData, String str, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : carSearchParamsData, (i14 & 2) != 0 ? null : str);
    }
}

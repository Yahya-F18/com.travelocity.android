package com.expedia.data.lodging;

import android.os.Parcel;
import android.os.Parcelable;
import com.expedia.bookings.utils.ShoppingDeeplinkValues;
import com.expedia.data.UniversalDetailParams;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.PropertyTravelAdTrackingInfoInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: LodgingDetailParams.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001:\u00010B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0005¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0005¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0016J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJH\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b \u0010\u0016J\u0010\u0010!\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b!\u0010\u0014J\u001a\u0010%\u001a\u00020$2\b\u0010#\u001a\u0004\u0018\u00010\"HÖ\u0003¢\u0006\u0004\b%\u0010&R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010'\u001a\u0004\b(\u0010\u0016R\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010'\u001a\u0004\b)\u0010\u0016R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010*\u001a\u0004\b+\u0010\u0019R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010,\u001a\u0004\b-\u0010\u001bR\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010.\u001a\u0004\b/\u0010\u001d¨\u00061"}, m122960d2 = {"Lcom/expedia/data/lodging/LodgingDetailParams;", "Lcom/expedia/data/UniversalDetailParams;", "", "id", "idType", "", ShoppingDeeplinkValues.PARAMS_MCTC, "Lcom/expedia/data/lodging/LodgingSearchParams;", "lodgingSearchParams", "Lcom/expedia/data/lodging/PropertyTravelAdTrackingInfoInputData;", "adTrackingInfoInput", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lcom/expedia/data/lodging/LodgingSearchParams;Lcom/expedia/data/lodging/PropertyTravelAdTrackingInfoInputData;)V", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/lang/Integer;", "component4", "()Lcom/expedia/data/lodging/LodgingSearchParams;", "component5", "()Lcom/expedia/data/lodging/PropertyTravelAdTrackingInfoInputData;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lcom/expedia/data/lodging/LodgingSearchParams;Lcom/expedia/data/lodging/PropertyTravelAdTrackingInfoInputData;)Lcom/expedia/data/lodging/LodgingDetailParams;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "getIdType", "Ljava/lang/Integer;", "getMctc", "Lcom/expedia/data/lodging/LodgingSearchParams;", "getLodgingSearchParams", "Lcom/expedia/data/lodging/PropertyTravelAdTrackingInfoInputData;", "getAdTrackingInfoInput", "Builder", "shopping-store_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class LodgingDetailParams extends UniversalDetailParams {
    public static final int $stable = 8;

    @NotNull
    public static final Parcelable.Creator<LodgingDetailParams> CREATOR = new Creator();
    private final PropertyTravelAdTrackingInfoInputData adTrackingInfoInput;

    @NotNull
    private final String id;

    @NotNull
    private final String idType;
    private final LodgingSearchParams lodgingSearchParams;
    private final Integer mctc;

    /* compiled from: LodgingDetailParams.kt */
    @Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00002\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0015R\u0018\u0010\t\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u0016R\u0016\u0010\u0017\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0015R\u0018\u0010\r\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0018R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/data/lodging/LodgingDetailParams$Builder;", "", "<init>", "()V", "", "id", "setId", "(Ljava/lang/String;)Lcom/expedia/data/lodging/LodgingDetailParams$Builder;", "", ShoppingDeeplinkValues.PARAMS_MCTC, "setMCTC", "(Ljava/lang/Integer;)Lcom/expedia/data/lodging/LodgingDetailParams$Builder;", "Lcom/expedia/data/lodging/LodgingSearchParams;", "lodgingSearchParams", "(Lcom/expedia/data/lodging/LodgingSearchParams;)Lcom/expedia/data/lodging/LodgingDetailParams$Builder;", "Lmd0/m33;", "adTrackingInfoInput", "(Lmd0/m33;)Lcom/expedia/data/lodging/LodgingDetailParams$Builder;", "Lcom/expedia/data/lodging/LodgingDetailParams;", "build", "()Lcom/expedia/data/lodging/LodgingDetailParams;", "Ljava/lang/String;", "Ljava/lang/Integer;", "idType", "Lcom/expedia/data/lodging/LodgingSearchParams;", "Lcom/expedia/data/lodging/PropertyTravelAdTrackingInfoInputData;", "Lcom/expedia/data/lodging/PropertyTravelAdTrackingInfoInputData;", "shopping-store_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Builder {
        public static final int $stable = 8;
        private PropertyTravelAdTrackingInfoInputData adTrackingInfoInput;

        @NotNull
        private String id = "";

        @NotNull
        private String idType = "PROPERTY_ID";
        private LodgingSearchParams lodgingSearchParams;
        private Integer mctc;

        @NotNull
        public final Builder adTrackingInfoInput(@NotNull PropertyTravelAdTrackingInfoInput adTrackingInfoInput) {
            Intrinsics.checkNotNullParameter(adTrackingInfoInput, "adTrackingInfoInput");
            this.adTrackingInfoInput = PropertyTravelAdTrackingInfoInputDataKt.toPropertyTravelAdTrackingInfoInputData(adTrackingInfoInput);
            return this;
        }

        @NotNull
        public final LodgingDetailParams build() {
            return new LodgingDetailParams(this.id, this.idType, this.mctc, this.lodgingSearchParams, this.adTrackingInfoInput);
        }

        @NotNull
        public final Builder lodgingSearchParams(@NotNull LodgingSearchParams lodgingSearchParams) {
            Intrinsics.checkNotNullParameter(lodgingSearchParams, "lodgingSearchParams");
            this.lodgingSearchParams = lodgingSearchParams;
            return this;
        }

        @NotNull
        public final Builder setId(@NotNull String id4) {
            Intrinsics.checkNotNullParameter(id4, "id");
            this.id = id4;
            return this;
        }

        @NotNull
        public final Builder setMCTC(Integer mctc) {
            this.mctc = mctc;
            return this;
        }
    }

    /* compiled from: LodgingDetailParams.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Creator implements Parcelable.Creator<LodgingDetailParams> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final LodgingDetailParams createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new LodgingDetailParams(parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() != 0 ? LodgingSearchParams.CREATOR.createFromParcel(parcel) : null, (PropertyTravelAdTrackingInfoInputData) parcel.readValue(LodgingDetailParams.class.getClassLoader()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final LodgingDetailParams[] newArray(int i14) {
            return new LodgingDetailParams[i14];
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public LodgingDetailParams(@NotNull String id4, @NotNull String idType, Integer num, LodgingSearchParams lodgingSearchParams, PropertyTravelAdTrackingInfoInputData propertyTravelAdTrackingInfoInputData) {
        super(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(idType, "idType");
        this.id = id4;
        this.idType = idType;
        this.mctc = num;
        this.lodgingSearchParams = lodgingSearchParams;
        this.adTrackingInfoInput = propertyTravelAdTrackingInfoInputData;
    }

    public static /* synthetic */ LodgingDetailParams copy$default(LodgingDetailParams lodgingDetailParams, String str, String str2, Integer num, LodgingSearchParams lodgingSearchParams, PropertyTravelAdTrackingInfoInputData propertyTravelAdTrackingInfoInputData, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = lodgingDetailParams.id;
        }
        if ((i14 & 2) != 0) {
            str2 = lodgingDetailParams.idType;
        }
        if ((i14 & 4) != 0) {
            num = lodgingDetailParams.mctc;
        }
        if ((i14 & 8) != 0) {
            lodgingSearchParams = lodgingDetailParams.lodgingSearchParams;
        }
        if ((i14 & 16) != 0) {
            propertyTravelAdTrackingInfoInputData = lodgingDetailParams.adTrackingInfoInput;
        }
        PropertyTravelAdTrackingInfoInputData propertyTravelAdTrackingInfoInputData2 = propertyTravelAdTrackingInfoInputData;
        Integer num2 = num;
        return lodgingDetailParams.copy(str, str2, num2, lodgingSearchParams, propertyTravelAdTrackingInfoInputData2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getIdType() {
        return this.idType;
    }

    /* renamed from: component3, reason: from getter */
    public final Integer getMctc() {
        return this.mctc;
    }

    /* renamed from: component4, reason: from getter */
    public final LodgingSearchParams getLodgingSearchParams() {
        return this.lodgingSearchParams;
    }

    /* renamed from: component5, reason: from getter */
    public final PropertyTravelAdTrackingInfoInputData getAdTrackingInfoInput() {
        return this.adTrackingInfoInput;
    }

    @NotNull
    public final LodgingDetailParams copy(@NotNull String id4, @NotNull String idType, Integer mctc, LodgingSearchParams lodgingSearchParams, PropertyTravelAdTrackingInfoInputData adTrackingInfoInput) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(idType, "idType");
        return new LodgingDetailParams(id4, idType, mctc, lodgingSearchParams, adTrackingInfoInput);
    }

    @Override // com.expedia.data.UniversalDetailParams, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LodgingDetailParams)) {
            return false;
        }
        LodgingDetailParams lodgingDetailParams = (LodgingDetailParams) other;
        return Intrinsics.m123810e(this.id, lodgingDetailParams.id) && Intrinsics.m123810e(this.idType, lodgingDetailParams.idType) && Intrinsics.m123810e(this.mctc, lodgingDetailParams.mctc) && Intrinsics.m123810e(this.lodgingSearchParams, lodgingDetailParams.lodgingSearchParams) && Intrinsics.m123810e(this.adTrackingInfoInput, lodgingDetailParams.adTrackingInfoInput);
    }

    public final PropertyTravelAdTrackingInfoInputData getAdTrackingInfoInput() {
        return this.adTrackingInfoInput;
    }

    @Override // com.expedia.data.UniversalDetailParams
    @NotNull
    public String getId() {
        return this.id;
    }

    @Override // com.expedia.data.UniversalDetailParams
    @NotNull
    public String getIdType() {
        return this.idType;
    }

    public final LodgingSearchParams getLodgingSearchParams() {
        return this.lodgingSearchParams;
    }

    public final Integer getMctc() {
        return this.mctc;
    }

    public int hashCode() {
        int iHashCode = ((this.id.hashCode() * 31) + this.idType.hashCode()) * 31;
        Integer num = this.mctc;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        LodgingSearchParams lodgingSearchParams = this.lodgingSearchParams;
        int iHashCode3 = (iHashCode2 + (lodgingSearchParams == null ? 0 : lodgingSearchParams.hashCode())) * 31;
        PropertyTravelAdTrackingInfoInputData propertyTravelAdTrackingInfoInputData = this.adTrackingInfoInput;
        return iHashCode3 + (propertyTravelAdTrackingInfoInputData != null ? propertyTravelAdTrackingInfoInputData.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "LodgingDetailParams(id=" + this.id + ", idType=" + this.idType + ", mctc=" + this.mctc + ", lodgingSearchParams=" + this.lodgingSearchParams + ", adTrackingInfoInput=" + this.adTrackingInfoInput + ")";
    }

    @Override // com.expedia.data.UniversalDetailParams, android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.id);
        dest.writeString(this.idType);
        Integer num = this.mctc;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        LodgingSearchParams lodgingSearchParams = this.lodgingSearchParams;
        if (lodgingSearchParams == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            lodgingSearchParams.writeToParcel(dest, flags);
        }
        dest.writeValue(this.adTrackingInfoInput);
    }
}

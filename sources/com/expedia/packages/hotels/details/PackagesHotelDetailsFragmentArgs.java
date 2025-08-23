package com.expedia.packages.hotels.details;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.view.C4135s0;
import com.expedia.bookings.data.hotels.HotelFeeType;
import com.expedia.bookings.data.hotels.HotelTrackingInfo;
import java.io.Serializable;
import kotlin.InterfaceC33734i;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackagesHotelDetailsFragmentArgs.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u0000 '2\u00020\u0001:\u0001'B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J.\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0011J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cHÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010!\u001a\u0004\b\"\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010#\u001a\u0004\b$\u0010\u0013R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010%\u001a\u0004\b&\u0010\u0015¨\u0006("}, m122960d2 = {"Lcom/expedia/packages/hotels/details/PackagesHotelDetailsFragmentArgs;", "Li7/i;", "", "hotelId", "Lcom/expedia/bookings/data/hotels/HotelFeeType;", "hotelFeeType", "Lcom/expedia/bookings/data/hotels/HotelTrackingInfo;", "TravelAdTrackingInfo", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/data/hotels/HotelFeeType;Lcom/expedia/bookings/data/hotels/HotelTrackingInfo;)V", "Landroid/os/Bundle;", "toBundle", "()Landroid/os/Bundle;", "Landroidx/lifecycle/s0;", "toSavedStateHandle", "()Landroidx/lifecycle/s0;", "component1", "()Ljava/lang/String;", "component2", "()Lcom/expedia/bookings/data/hotels/HotelFeeType;", "component3", "()Lcom/expedia/bookings/data/hotels/HotelTrackingInfo;", "copy", "(Ljava/lang/String;Lcom/expedia/bookings/data/hotels/HotelFeeType;Lcom/expedia/bookings/data/hotels/HotelTrackingInfo;)Lcom/expedia/packages/hotels/details/PackagesHotelDetailsFragmentArgs;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getHotelId", "Lcom/expedia/bookings/data/hotels/HotelFeeType;", "getHotelFeeType", "Lcom/expedia/bookings/data/hotels/HotelTrackingInfo;", "getTravelAdTrackingInfo", "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class PackagesHotelDetailsFragmentArgs implements InterfaceC33734i {

    @NotNull
    private final HotelTrackingInfo TravelAdTrackingInfo;

    @NotNull
    private final HotelFeeType hotelFeeType;

    @NotNull
    private final String hotelId;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: PackagesHotelDetailsFragmentArgs.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lcom/expedia/packages/hotels/details/PackagesHotelDetailsFragmentArgs$Companion;", "", "<init>", "()V", "Landroid/os/Bundle;", "bundle", "Lcom/expedia/packages/hotels/details/PackagesHotelDetailsFragmentArgs;", "fromBundle", "(Landroid/os/Bundle;)Lcom/expedia/packages/hotels/details/PackagesHotelDetailsFragmentArgs;", "Landroidx/lifecycle/s0;", "savedStateHandle", "fromSavedStateHandle", "(Landroidx/lifecycle/s0;)Lcom/expedia/packages/hotels/details/PackagesHotelDetailsFragmentArgs;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final PackagesHotelDetailsFragmentArgs fromBundle(@NotNull Bundle bundle) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            bundle.setClassLoader(PackagesHotelDetailsFragmentArgs.class.getClassLoader());
            if (!bundle.containsKey("hotelId")) {
                throw new IllegalArgumentException("Required argument \"hotelId\" is missing and does not have an android:defaultValue");
            }
            String string = bundle.getString("hotelId");
            if (string == null) {
                throw new IllegalArgumentException("Argument \"hotelId\" is marked as non-null but was passed a null value.");
            }
            if (!bundle.containsKey("hotelFeeType")) {
                throw new IllegalArgumentException("Required argument \"hotelFeeType\" is missing and does not have an android:defaultValue");
            }
            if (!Parcelable.class.isAssignableFrom(HotelFeeType.class) && !Serializable.class.isAssignableFrom(HotelFeeType.class)) {
                throw new UnsupportedOperationException(HotelFeeType.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
            }
            HotelFeeType hotelFeeType = (HotelFeeType) bundle.get("hotelFeeType");
            if (hotelFeeType == null) {
                throw new IllegalArgumentException("Argument \"hotelFeeType\" is marked as non-null but was passed a null value.");
            }
            if (!bundle.containsKey("TravelAdTrackingInfo")) {
                throw new IllegalArgumentException("Required argument \"TravelAdTrackingInfo\" is missing and does not have an android:defaultValue");
            }
            if (Parcelable.class.isAssignableFrom(HotelTrackingInfo.class) || Serializable.class.isAssignableFrom(HotelTrackingInfo.class)) {
                HotelTrackingInfo hotelTrackingInfo = (HotelTrackingInfo) bundle.get("TravelAdTrackingInfo");
                if (hotelTrackingInfo != null) {
                    return new PackagesHotelDetailsFragmentArgs(string, hotelFeeType, hotelTrackingInfo);
                }
                throw new IllegalArgumentException("Argument \"TravelAdTrackingInfo\" is marked as non-null but was passed a null value.");
            }
            throw new UnsupportedOperationException(HotelTrackingInfo.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
        }

        @JvmStatic
        @NotNull
        public final PackagesHotelDetailsFragmentArgs fromSavedStateHandle(@NotNull C4135s0 savedStateHandle) {
            Intrinsics.checkNotNullParameter(savedStateHandle, "savedStateHandle");
            if (!savedStateHandle.m18772f("hotelId")) {
                throw new IllegalArgumentException("Required argument \"hotelId\" is missing and does not have an android:defaultValue");
            }
            String str = (String) savedStateHandle.m18773g("hotelId");
            if (str == null) {
                throw new IllegalArgumentException("Argument \"hotelId\" is marked as non-null but was passed a null value");
            }
            if (!savedStateHandle.m18772f("hotelFeeType")) {
                throw new IllegalArgumentException("Required argument \"hotelFeeType\" is missing and does not have an android:defaultValue");
            }
            if (!Parcelable.class.isAssignableFrom(HotelFeeType.class) && !Serializable.class.isAssignableFrom(HotelFeeType.class)) {
                throw new UnsupportedOperationException(HotelFeeType.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
            }
            HotelFeeType hotelFeeType = (HotelFeeType) savedStateHandle.m18773g("hotelFeeType");
            if (hotelFeeType == null) {
                throw new IllegalArgumentException("Argument \"hotelFeeType\" is marked as non-null but was passed a null value");
            }
            if (!savedStateHandle.m18772f("TravelAdTrackingInfo")) {
                throw new IllegalArgumentException("Required argument \"TravelAdTrackingInfo\" is missing and does not have an android:defaultValue");
            }
            if (Parcelable.class.isAssignableFrom(HotelTrackingInfo.class) || Serializable.class.isAssignableFrom(HotelTrackingInfo.class)) {
                HotelTrackingInfo hotelTrackingInfo = (HotelTrackingInfo) savedStateHandle.m18773g("TravelAdTrackingInfo");
                if (hotelTrackingInfo != null) {
                    return new PackagesHotelDetailsFragmentArgs(str, hotelFeeType, hotelTrackingInfo);
                }
                throw new IllegalArgumentException("Argument \"TravelAdTrackingInfo\" is marked as non-null but was passed a null value");
            }
            throw new UnsupportedOperationException(HotelTrackingInfo.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
        }

        private Companion() {
        }
    }

    public PackagesHotelDetailsFragmentArgs(@NotNull String hotelId, @NotNull HotelFeeType hotelFeeType, @NotNull HotelTrackingInfo TravelAdTrackingInfo) {
        Intrinsics.checkNotNullParameter(hotelId, "hotelId");
        Intrinsics.checkNotNullParameter(hotelFeeType, "hotelFeeType");
        Intrinsics.checkNotNullParameter(TravelAdTrackingInfo, "TravelAdTrackingInfo");
        this.hotelId = hotelId;
        this.hotelFeeType = hotelFeeType;
        this.TravelAdTrackingInfo = TravelAdTrackingInfo;
    }

    public static /* synthetic */ PackagesHotelDetailsFragmentArgs copy$default(PackagesHotelDetailsFragmentArgs packagesHotelDetailsFragmentArgs, String str, HotelFeeType hotelFeeType, HotelTrackingInfo hotelTrackingInfo, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = packagesHotelDetailsFragmentArgs.hotelId;
        }
        if ((i14 & 2) != 0) {
            hotelFeeType = packagesHotelDetailsFragmentArgs.hotelFeeType;
        }
        if ((i14 & 4) != 0) {
            hotelTrackingInfo = packagesHotelDetailsFragmentArgs.TravelAdTrackingInfo;
        }
        return packagesHotelDetailsFragmentArgs.copy(str, hotelFeeType, hotelTrackingInfo);
    }

    @JvmStatic
    @NotNull
    public static final PackagesHotelDetailsFragmentArgs fromBundle(@NotNull Bundle bundle) {
        return INSTANCE.fromBundle(bundle);
    }

    @JvmStatic
    @NotNull
    public static final PackagesHotelDetailsFragmentArgs fromSavedStateHandle(@NotNull C4135s0 c4135s0) {
        return INSTANCE.fromSavedStateHandle(c4135s0);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getHotelId() {
        return this.hotelId;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final HotelFeeType getHotelFeeType() {
        return this.hotelFeeType;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final HotelTrackingInfo getTravelAdTrackingInfo() {
        return this.TravelAdTrackingInfo;
    }

    @NotNull
    public final PackagesHotelDetailsFragmentArgs copy(@NotNull String hotelId, @NotNull HotelFeeType hotelFeeType, @NotNull HotelTrackingInfo TravelAdTrackingInfo) {
        Intrinsics.checkNotNullParameter(hotelId, "hotelId");
        Intrinsics.checkNotNullParameter(hotelFeeType, "hotelFeeType");
        Intrinsics.checkNotNullParameter(TravelAdTrackingInfo, "TravelAdTrackingInfo");
        return new PackagesHotelDetailsFragmentArgs(hotelId, hotelFeeType, TravelAdTrackingInfo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PackagesHotelDetailsFragmentArgs)) {
            return false;
        }
        PackagesHotelDetailsFragmentArgs packagesHotelDetailsFragmentArgs = (PackagesHotelDetailsFragmentArgs) other;
        return Intrinsics.m123810e(this.hotelId, packagesHotelDetailsFragmentArgs.hotelId) && this.hotelFeeType == packagesHotelDetailsFragmentArgs.hotelFeeType && Intrinsics.m123810e(this.TravelAdTrackingInfo, packagesHotelDetailsFragmentArgs.TravelAdTrackingInfo);
    }

    @NotNull
    public final HotelFeeType getHotelFeeType() {
        return this.hotelFeeType;
    }

    @NotNull
    public final String getHotelId() {
        return this.hotelId;
    }

    @NotNull
    public final HotelTrackingInfo getTravelAdTrackingInfo() {
        return this.TravelAdTrackingInfo;
    }

    public int hashCode() {
        return (((this.hotelId.hashCode() * 31) + this.hotelFeeType.hashCode()) * 31) + this.TravelAdTrackingInfo.hashCode();
    }

    @NotNull
    public final Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putString("hotelId", this.hotelId);
        if (Parcelable.class.isAssignableFrom(HotelFeeType.class)) {
            Object obj = this.hotelFeeType;
            Intrinsics.m123813h(obj, "null cannot be cast to non-null type android.os.Parcelable");
            bundle.putParcelable("hotelFeeType", (Parcelable) obj);
        } else {
            if (!Serializable.class.isAssignableFrom(HotelFeeType.class)) {
                throw new UnsupportedOperationException(HotelFeeType.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
            }
            HotelFeeType hotelFeeType = this.hotelFeeType;
            Intrinsics.m123813h(hotelFeeType, "null cannot be cast to non-null type java.io.Serializable");
            bundle.putSerializable("hotelFeeType", hotelFeeType);
        }
        if (Parcelable.class.isAssignableFrom(HotelTrackingInfo.class)) {
            Object obj2 = this.TravelAdTrackingInfo;
            Intrinsics.m123813h(obj2, "null cannot be cast to non-null type android.os.Parcelable");
            bundle.putParcelable("TravelAdTrackingInfo", (Parcelable) obj2);
            return bundle;
        }
        if (Serializable.class.isAssignableFrom(HotelTrackingInfo.class)) {
            HotelTrackingInfo hotelTrackingInfo = this.TravelAdTrackingInfo;
            Intrinsics.m123813h(hotelTrackingInfo, "null cannot be cast to non-null type java.io.Serializable");
            bundle.putSerializable("TravelAdTrackingInfo", hotelTrackingInfo);
            return bundle;
        }
        throw new UnsupportedOperationException(HotelTrackingInfo.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
    }

    @NotNull
    public final C4135s0 toSavedStateHandle() {
        C4135s0 c4135s0 = new C4135s0();
        c4135s0.m18777l("hotelId", this.hotelId);
        if (Parcelable.class.isAssignableFrom(HotelFeeType.class)) {
            Object obj = this.hotelFeeType;
            Intrinsics.m123813h(obj, "null cannot be cast to non-null type android.os.Parcelable");
            c4135s0.m18777l("hotelFeeType", (Parcelable) obj);
        } else {
            if (!Serializable.class.isAssignableFrom(HotelFeeType.class)) {
                throw new UnsupportedOperationException(HotelFeeType.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
            }
            HotelFeeType hotelFeeType = this.hotelFeeType;
            Intrinsics.m123813h(hotelFeeType, "null cannot be cast to non-null type java.io.Serializable");
            c4135s0.m18777l("hotelFeeType", hotelFeeType);
        }
        if (Parcelable.class.isAssignableFrom(HotelTrackingInfo.class)) {
            Object obj2 = this.TravelAdTrackingInfo;
            Intrinsics.m123813h(obj2, "null cannot be cast to non-null type android.os.Parcelable");
            c4135s0.m18777l("TravelAdTrackingInfo", (Parcelable) obj2);
            return c4135s0;
        }
        if (Serializable.class.isAssignableFrom(HotelTrackingInfo.class)) {
            HotelTrackingInfo hotelTrackingInfo = this.TravelAdTrackingInfo;
            Intrinsics.m123813h(hotelTrackingInfo, "null cannot be cast to non-null type java.io.Serializable");
            c4135s0.m18777l("TravelAdTrackingInfo", hotelTrackingInfo);
            return c4135s0;
        }
        throw new UnsupportedOperationException(HotelTrackingInfo.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
    }

    @NotNull
    public String toString() {
        return "PackagesHotelDetailsFragmentArgs(hotelId=" + this.hotelId + ", hotelFeeType=" + this.hotelFeeType + ", TravelAdTrackingInfo=" + this.TravelAdTrackingInfo + ")";
    }
}

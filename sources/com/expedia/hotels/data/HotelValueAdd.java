package com.expedia.hotels.data;

import com.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HotelValueAdd.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/hotels/data/HotelValueAdd;", "", MJExtensionShareKt.SHARE_TRIP_ICON_ID, "", "apiDescription", "", "additionalInfo", "<init>", "(ILjava/lang/String;Ljava/lang/String;)V", "getIconId", "()I", "getApiDescription", "()Ljava/lang/String;", "getAdditionalInfo", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class HotelValueAdd {
    public static final int $stable = 0;
    private final String additionalInfo;

    @NotNull
    private final String apiDescription;
    private final int iconId;

    public HotelValueAdd(int i14, @NotNull String apiDescription, String str) {
        Intrinsics.checkNotNullParameter(apiDescription, "apiDescription");
        this.iconId = i14;
        this.apiDescription = apiDescription;
        this.additionalInfo = str;
    }

    public static /* synthetic */ HotelValueAdd copy$default(HotelValueAdd hotelValueAdd, int i14, String str, String str2, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            i14 = hotelValueAdd.iconId;
        }
        if ((i15 & 2) != 0) {
            str = hotelValueAdd.apiDescription;
        }
        if ((i15 & 4) != 0) {
            str2 = hotelValueAdd.additionalInfo;
        }
        return hotelValueAdd.copy(i14, str, str2);
    }

    /* renamed from: component1, reason: from getter */
    public final int getIconId() {
        return this.iconId;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getApiDescription() {
        return this.apiDescription;
    }

    /* renamed from: component3, reason: from getter */
    public final String getAdditionalInfo() {
        return this.additionalInfo;
    }

    @NotNull
    public final HotelValueAdd copy(int iconId, @NotNull String apiDescription, String additionalInfo) {
        Intrinsics.checkNotNullParameter(apiDescription, "apiDescription");
        return new HotelValueAdd(iconId, apiDescription, additionalInfo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HotelValueAdd)) {
            return false;
        }
        HotelValueAdd hotelValueAdd = (HotelValueAdd) other;
        return this.iconId == hotelValueAdd.iconId && Intrinsics.m123810e(this.apiDescription, hotelValueAdd.apiDescription) && Intrinsics.m123810e(this.additionalInfo, hotelValueAdd.additionalInfo);
    }

    public final String getAdditionalInfo() {
        return this.additionalInfo;
    }

    @NotNull
    public final String getApiDescription() {
        return this.apiDescription;
    }

    public final int getIconId() {
        return this.iconId;
    }

    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.iconId) * 31) + this.apiDescription.hashCode()) * 31;
        String str = this.additionalInfo;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "HotelValueAdd(iconId=" + this.iconId + ", apiDescription=" + this.apiDescription + ", additionalInfo=" + this.additionalInfo + ")";
    }
}

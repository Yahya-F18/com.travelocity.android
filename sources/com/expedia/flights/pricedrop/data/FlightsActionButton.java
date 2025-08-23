package com.expedia.flights.pricedrop.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.expedia.bookings.utils.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PriceDropProtectionDialogModels.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J;\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\u0016\u001a\u00020\u0017J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u0017HÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u0017R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006#"}, m122960d2 = {"Lcom/expedia/flights/pricedrop/data/FlightsActionButton;", "Landroid/os/Parcelable;", Constants.HOTEL_FILTER_ACCESSIBILITY, "", "clientActionLinkName", "clientActionReferrerId", "primary", "style", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAccessibility", "()Ljava/lang/String;", "getClientActionLinkName", "getClientActionReferrerId", "getPrimary", "getStyle", "component1", "component2", "component3", "component4", "component5", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class FlightsActionButton implements Parcelable {
    public static final int $stable = 0;

    @NotNull
    public static final Parcelable.Creator<FlightsActionButton> CREATOR = new Creator();

    @NotNull
    private final String accessibility;

    @NotNull
    private final String clientActionLinkName;

    @NotNull
    private final String clientActionReferrerId;

    @NotNull
    private final String primary;

    @NotNull
    private final String style;

    /* compiled from: PriceDropProtectionDialogModels.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Creator implements Parcelable.Creator<FlightsActionButton> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FlightsActionButton createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new FlightsActionButton(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FlightsActionButton[] newArray(int i14) {
            return new FlightsActionButton[i14];
        }
    }

    public FlightsActionButton(@NotNull String accessibility, @NotNull String clientActionLinkName, @NotNull String clientActionReferrerId, @NotNull String primary, @NotNull String style) {
        Intrinsics.checkNotNullParameter(accessibility, "accessibility");
        Intrinsics.checkNotNullParameter(clientActionLinkName, "clientActionLinkName");
        Intrinsics.checkNotNullParameter(clientActionReferrerId, "clientActionReferrerId");
        Intrinsics.checkNotNullParameter(primary, "primary");
        Intrinsics.checkNotNullParameter(style, "style");
        this.accessibility = accessibility;
        this.clientActionLinkName = clientActionLinkName;
        this.clientActionReferrerId = clientActionReferrerId;
        this.primary = primary;
        this.style = style;
    }

    public static /* synthetic */ FlightsActionButton copy$default(FlightsActionButton flightsActionButton, String str, String str2, String str3, String str4, String str5, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = flightsActionButton.accessibility;
        }
        if ((i14 & 2) != 0) {
            str2 = flightsActionButton.clientActionLinkName;
        }
        if ((i14 & 4) != 0) {
            str3 = flightsActionButton.clientActionReferrerId;
        }
        if ((i14 & 8) != 0) {
            str4 = flightsActionButton.primary;
        }
        if ((i14 & 16) != 0) {
            str5 = flightsActionButton.style;
        }
        String str6 = str5;
        String str7 = str3;
        return flightsActionButton.copy(str, str2, str7, str4, str6);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getClientActionLinkName() {
        return this.clientActionLinkName;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getClientActionReferrerId() {
        return this.clientActionReferrerId;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getPrimary() {
        return this.primary;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getStyle() {
        return this.style;
    }

    @NotNull
    public final FlightsActionButton copy(@NotNull String accessibility, @NotNull String clientActionLinkName, @NotNull String clientActionReferrerId, @NotNull String primary, @NotNull String style) {
        Intrinsics.checkNotNullParameter(accessibility, "accessibility");
        Intrinsics.checkNotNullParameter(clientActionLinkName, "clientActionLinkName");
        Intrinsics.checkNotNullParameter(clientActionReferrerId, "clientActionReferrerId");
        Intrinsics.checkNotNullParameter(primary, "primary");
        Intrinsics.checkNotNullParameter(style, "style");
        return new FlightsActionButton(accessibility, clientActionLinkName, clientActionReferrerId, primary, style);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsActionButton)) {
            return false;
        }
        FlightsActionButton flightsActionButton = (FlightsActionButton) other;
        return Intrinsics.m123810e(this.accessibility, flightsActionButton.accessibility) && Intrinsics.m123810e(this.clientActionLinkName, flightsActionButton.clientActionLinkName) && Intrinsics.m123810e(this.clientActionReferrerId, flightsActionButton.clientActionReferrerId) && Intrinsics.m123810e(this.primary, flightsActionButton.primary) && Intrinsics.m123810e(this.style, flightsActionButton.style);
    }

    @NotNull
    public final String getAccessibility() {
        return this.accessibility;
    }

    @NotNull
    public final String getClientActionLinkName() {
        return this.clientActionLinkName;
    }

    @NotNull
    public final String getClientActionReferrerId() {
        return this.clientActionReferrerId;
    }

    @NotNull
    public final String getPrimary() {
        return this.primary;
    }

    @NotNull
    public final String getStyle() {
        return this.style;
    }

    public int hashCode() {
        return (((((((this.accessibility.hashCode() * 31) + this.clientActionLinkName.hashCode()) * 31) + this.clientActionReferrerId.hashCode()) * 31) + this.primary.hashCode()) * 31) + this.style.hashCode();
    }

    @NotNull
    public String toString() {
        return "FlightsActionButton(accessibility=" + this.accessibility + ", clientActionLinkName=" + this.clientActionLinkName + ", clientActionReferrerId=" + this.clientActionReferrerId + ", primary=" + this.primary + ", style=" + this.style + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.accessibility);
        dest.writeString(this.clientActionLinkName);
        dest.writeString(this.clientActionReferrerId);
        dest.writeString(this.primary);
        dest.writeString(this.style);
    }
}

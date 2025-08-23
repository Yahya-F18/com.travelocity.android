package com.expedia.bookings.itin.tripstore.data;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ItinHotel.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u001e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B]\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\r\u0010\u000eJ\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0011J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0011Jt\u0010\"\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010#J\u0013\u0010$\u001a\u00020\u00052\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020'HÖ\u0001J\t\u0010(\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0004\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0015\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0017\u0010\u0011R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0018\u0010\u0011R\u0015\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0019\u0010\u0011¨\u0006)"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/OccupantSelectedRoomOptions;", "", "bedTypeName", "", "isSmokingPreferenceSelected", "", "smokingPreference", "accessibilityOptions", "", "specialRequest", "hasExtraBedAdult", "hasExtraBedChild", "hasExtraBedInfant", "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "getBedTypeName", "()Ljava/lang/String;", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getSmokingPreference", "getAccessibilityOptions", "()Ljava/util/List;", "getSpecialRequest", "getHasExtraBedAdult", "getHasExtraBedChild", "getHasExtraBedInfant", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)Lcom/expedia/bookings/itin/tripstore/data/OccupantSelectedRoomOptions;", "equals", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class OccupantSelectedRoomOptions {
    private final List<String> accessibilityOptions;
    private final String bedTypeName;
    private final Boolean hasExtraBedAdult;
    private final Boolean hasExtraBedChild;
    private final Boolean hasExtraBedInfant;
    private final Boolean isSmokingPreferenceSelected;
    private final String smokingPreference;
    private final String specialRequest;

    public OccupantSelectedRoomOptions(String str, Boolean bool, String str2, List<String> list, String str3, Boolean bool2, Boolean bool3, Boolean bool4) {
        this.bedTypeName = str;
        this.isSmokingPreferenceSelected = bool;
        this.smokingPreference = str2;
        this.accessibilityOptions = list;
        this.specialRequest = str3;
        this.hasExtraBedAdult = bool2;
        this.hasExtraBedChild = bool3;
        this.hasExtraBedInfant = bool4;
    }

    public static /* synthetic */ OccupantSelectedRoomOptions copy$default(OccupantSelectedRoomOptions occupantSelectedRoomOptions, String str, Boolean bool, String str2, List list, String str3, Boolean bool2, Boolean bool3, Boolean bool4, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = occupantSelectedRoomOptions.bedTypeName;
        }
        if ((i14 & 2) != 0) {
            bool = occupantSelectedRoomOptions.isSmokingPreferenceSelected;
        }
        if ((i14 & 4) != 0) {
            str2 = occupantSelectedRoomOptions.smokingPreference;
        }
        if ((i14 & 8) != 0) {
            list = occupantSelectedRoomOptions.accessibilityOptions;
        }
        if ((i14 & 16) != 0) {
            str3 = occupantSelectedRoomOptions.specialRequest;
        }
        if ((i14 & 32) != 0) {
            bool2 = occupantSelectedRoomOptions.hasExtraBedAdult;
        }
        if ((i14 & 64) != 0) {
            bool3 = occupantSelectedRoomOptions.hasExtraBedChild;
        }
        if ((i14 & 128) != 0) {
            bool4 = occupantSelectedRoomOptions.hasExtraBedInfant;
        }
        Boolean bool5 = bool3;
        Boolean bool6 = bool4;
        String str4 = str3;
        Boolean bool7 = bool2;
        return occupantSelectedRoomOptions.copy(str, bool, str2, list, str4, bool7, bool5, bool6);
    }

    /* renamed from: component1, reason: from getter */
    public final String getBedTypeName() {
        return this.bedTypeName;
    }

    /* renamed from: component2, reason: from getter */
    public final Boolean getIsSmokingPreferenceSelected() {
        return this.isSmokingPreferenceSelected;
    }

    /* renamed from: component3, reason: from getter */
    public final String getSmokingPreference() {
        return this.smokingPreference;
    }

    public final List<String> component4() {
        return this.accessibilityOptions;
    }

    /* renamed from: component5, reason: from getter */
    public final String getSpecialRequest() {
        return this.specialRequest;
    }

    /* renamed from: component6, reason: from getter */
    public final Boolean getHasExtraBedAdult() {
        return this.hasExtraBedAdult;
    }

    /* renamed from: component7, reason: from getter */
    public final Boolean getHasExtraBedChild() {
        return this.hasExtraBedChild;
    }

    /* renamed from: component8, reason: from getter */
    public final Boolean getHasExtraBedInfant() {
        return this.hasExtraBedInfant;
    }

    @NotNull
    public final OccupantSelectedRoomOptions copy(String bedTypeName, Boolean isSmokingPreferenceSelected, String smokingPreference, List<String> accessibilityOptions, String specialRequest, Boolean hasExtraBedAdult, Boolean hasExtraBedChild, Boolean hasExtraBedInfant) {
        return new OccupantSelectedRoomOptions(bedTypeName, isSmokingPreferenceSelected, smokingPreference, accessibilityOptions, specialRequest, hasExtraBedAdult, hasExtraBedChild, hasExtraBedInfant);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OccupantSelectedRoomOptions)) {
            return false;
        }
        OccupantSelectedRoomOptions occupantSelectedRoomOptions = (OccupantSelectedRoomOptions) other;
        return Intrinsics.m123810e(this.bedTypeName, occupantSelectedRoomOptions.bedTypeName) && Intrinsics.m123810e(this.isSmokingPreferenceSelected, occupantSelectedRoomOptions.isSmokingPreferenceSelected) && Intrinsics.m123810e(this.smokingPreference, occupantSelectedRoomOptions.smokingPreference) && Intrinsics.m123810e(this.accessibilityOptions, occupantSelectedRoomOptions.accessibilityOptions) && Intrinsics.m123810e(this.specialRequest, occupantSelectedRoomOptions.specialRequest) && Intrinsics.m123810e(this.hasExtraBedAdult, occupantSelectedRoomOptions.hasExtraBedAdult) && Intrinsics.m123810e(this.hasExtraBedChild, occupantSelectedRoomOptions.hasExtraBedChild) && Intrinsics.m123810e(this.hasExtraBedInfant, occupantSelectedRoomOptions.hasExtraBedInfant);
    }

    public final List<String> getAccessibilityOptions() {
        return this.accessibilityOptions;
    }

    public final String getBedTypeName() {
        return this.bedTypeName;
    }

    public final Boolean getHasExtraBedAdult() {
        return this.hasExtraBedAdult;
    }

    public final Boolean getHasExtraBedChild() {
        return this.hasExtraBedChild;
    }

    public final Boolean getHasExtraBedInfant() {
        return this.hasExtraBedInfant;
    }

    public final String getSmokingPreference() {
        return this.smokingPreference;
    }

    public final String getSpecialRequest() {
        return this.specialRequest;
    }

    public int hashCode() {
        String str = this.bedTypeName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.isSmokingPreferenceSelected;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        String str2 = this.smokingPreference;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<String> list = this.accessibilityOptions;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        String str3 = this.specialRequest;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool2 = this.hasExtraBedAdult;
        int iHashCode6 = (iHashCode5 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.hasExtraBedChild;
        int iHashCode7 = (iHashCode6 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.hasExtraBedInfant;
        return iHashCode7 + (bool4 != null ? bool4.hashCode() : 0);
    }

    public final Boolean isSmokingPreferenceSelected() {
        return this.isSmokingPreferenceSelected;
    }

    @NotNull
    public String toString() {
        return "OccupantSelectedRoomOptions(bedTypeName=" + this.bedTypeName + ", isSmokingPreferenceSelected=" + this.isSmokingPreferenceSelected + ", smokingPreference=" + this.smokingPreference + ", accessibilityOptions=" + this.accessibilityOptions + ", specialRequest=" + this.specialRequest + ", hasExtraBedAdult=" + this.hasExtraBedAdult + ", hasExtraBedChild=" + this.hasExtraBedChild + ", hasExtraBedInfant=" + this.hasExtraBedInfant + ")";
    }
}

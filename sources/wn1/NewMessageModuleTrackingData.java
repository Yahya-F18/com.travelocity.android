package wn1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NewMessageModuleTracking.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0081\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0016\u0010\u000eR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001b\u001a\u0004\b\u001a\u0010\u000eR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001b\u001a\u0004\b\u001c\u0010\u000eR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001b\u001a\u0004\b\u001f\u0010\u000eR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001b\u001a\u0004\b\u001d\u0010\u000eR\u0019\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001b\u001a\u0004\b\u001e\u0010\u000e¨\u0006 "}, m122960d2 = {"Lwn1/p;", "", "Lwn1/q;", "eventName", "", "actionLocation", "actionReason", "componentElementName", "errorName", "errorCode", "errorDescription", "<init>", "(Lwn1/q;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lwn1/q;", "g", "()Lwn1/q;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", PhoneLaunchActivity.TAG, "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wn1.p, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class NewMessageModuleTrackingData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC80088q eventName;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String actionLocation;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String actionReason;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String componentElementName;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String errorName;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String errorCode;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String errorDescription;

    public NewMessageModuleTrackingData(@NotNull EnumC80088q eventName, String str, String str2, String str3, String str4, String str5, String str6) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        this.eventName = eventName;
        this.actionLocation = str;
        this.actionReason = str2;
        this.componentElementName = str3;
        this.errorName = str4;
        this.errorCode = str5;
        this.errorDescription = str6;
    }

    /* renamed from: a, reason: from getter */
    public final String getActionLocation() {
        return this.actionLocation;
    }

    /* renamed from: b, reason: from getter */
    public final String getActionReason() {
        return this.actionReason;
    }

    /* renamed from: c, reason: from getter */
    public final String getComponentElementName() {
        return this.componentElementName;
    }

    /* renamed from: d, reason: from getter */
    public final String getErrorCode() {
        return this.errorCode;
    }

    /* renamed from: e, reason: from getter */
    public final String getErrorDescription() {
        return this.errorDescription;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NewMessageModuleTrackingData)) {
            return false;
        }
        NewMessageModuleTrackingData newMessageModuleTrackingData = (NewMessageModuleTrackingData) other;
        return this.eventName == newMessageModuleTrackingData.eventName && Intrinsics.m123810e(this.actionLocation, newMessageModuleTrackingData.actionLocation) && Intrinsics.m123810e(this.actionReason, newMessageModuleTrackingData.actionReason) && Intrinsics.m123810e(this.componentElementName, newMessageModuleTrackingData.componentElementName) && Intrinsics.m123810e(this.errorName, newMessageModuleTrackingData.errorName) && Intrinsics.m123810e(this.errorCode, newMessageModuleTrackingData.errorCode) && Intrinsics.m123810e(this.errorDescription, newMessageModuleTrackingData.errorDescription);
    }

    /* renamed from: f, reason: from getter */
    public final String getErrorName() {
        return this.errorName;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final EnumC80088q getEventName() {
        return this.eventName;
    }

    public int hashCode() {
        int iHashCode = this.eventName.hashCode() * 31;
        String str = this.actionLocation;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.actionReason;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.componentElementName;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.errorName;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.errorCode;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.errorDescription;
        return iHashCode6 + (str6 != null ? str6.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "NewMessageModuleTrackingData(eventName=" + this.eventName + ", actionLocation=" + this.actionLocation + ", actionReason=" + this.actionReason + ", componentElementName=" + this.componentElementName + ", errorName=" + this.errorName + ", errorCode=" + this.errorCode + ", errorDescription=" + this.errorDescription + ")";
    }

    public /* synthetic */ NewMessageModuleTrackingData(EnumC80088q enumC80088q, String str, String str2, String str3, String str4, String str5, String str6, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(enumC80088q, (i14 & 2) != 0 ? null : str, (i14 & 4) != 0 ? null : str2, (i14 & 8) != 0 ? null : str3, (i14 & 16) != 0 ? null : str4, (i14 & 32) != 0 ? null : str5, (i14 & 64) != 0 ? null : str6);
    }
}

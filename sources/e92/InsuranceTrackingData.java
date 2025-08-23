package e92;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AnalyticsDataAndConstants.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0081\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J2\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u000bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0016\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0017\u0010\u000b¨\u0006\u0018"}, m122960d2 = {"Le92/b;", "", "", "eventName", "actionReason", "payLoad", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Le92/b;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "d", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: e92.b, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class InsuranceTrackingData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String eventName;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String actionReason;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String payLoad;

    public InsuranceTrackingData(@NotNull String eventName, String str, String str2) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        this.eventName = eventName;
        this.actionReason = str;
        this.payLoad = str2;
    }

    /* renamed from: b */
    public static /* synthetic */ InsuranceTrackingData m71947b(InsuranceTrackingData insuranceTrackingData, String str, String str2, String str3, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = insuranceTrackingData.eventName;
        }
        if ((i14 & 2) != 0) {
            str2 = insuranceTrackingData.actionReason;
        }
        if ((i14 & 4) != 0) {
            str3 = insuranceTrackingData.payLoad;
        }
        return insuranceTrackingData.m71948a(str, str2, str3);
    }

    @NotNull
    /* renamed from: a */
    public final InsuranceTrackingData m71948a(@NotNull String eventName, String actionReason, String payLoad) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        return new InsuranceTrackingData(eventName, actionReason, payLoad);
    }

    /* renamed from: c, reason: from getter */
    public final String getActionReason() {
        return this.actionReason;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getEventName() {
        return this.eventName;
    }

    /* renamed from: e, reason: from getter */
    public final String getPayLoad() {
        return this.payLoad;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InsuranceTrackingData)) {
            return false;
        }
        InsuranceTrackingData insuranceTrackingData = (InsuranceTrackingData) other;
        return Intrinsics.m123810e(this.eventName, insuranceTrackingData.eventName) && Intrinsics.m123810e(this.actionReason, insuranceTrackingData.actionReason) && Intrinsics.m123810e(this.payLoad, insuranceTrackingData.payLoad);
    }

    public int hashCode() {
        int iHashCode = this.eventName.hashCode() * 31;
        String str = this.actionReason;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.payLoad;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "InsuranceTrackingData(eventName=" + this.eventName + ", actionReason=" + this.actionReason + ", payLoad=" + this.payLoad + ")";
    }

    public /* synthetic */ InsuranceTrackingData(String str, String str2, String str3, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i14 & 2) != 0 ? null : str2, (i14 & 4) != 0 ? null : str3);
    }
}

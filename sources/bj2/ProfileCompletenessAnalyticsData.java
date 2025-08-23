package bj2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProfileCompletenessData.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\fR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0018\u0010\fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u001a\u0010\fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0015\u001a\u0004\b\u001c\u0010\fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0015\u001a\u0004\b\u001e\u0010\fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0015\u001a\u0004\b \u0010\f¨\u0006!"}, m122960d2 = {"Lbj2/b;", "", "", "impressionEventPayload", "dismissEventPayload", "postponedEventPayload", "primaryButtonClickedEventPayload", "successfulMutationEventPayload", "failedMutationEventPayload", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getImpressionEventPayload", "b", "getDismissEventPayload", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getPostponedEventPayload", "d", "getPrimaryButtonClickedEventPayload", "e", "getSuccessfulMutationEventPayload", PhoneLaunchActivity.TAG, "getFailedMutationEventPayload", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bj2.b, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class ProfileCompletenessAnalyticsData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String impressionEventPayload;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String dismissEventPayload;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String postponedEventPayload;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String primaryButtonClickedEventPayload;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String successfulMutationEventPayload;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String failedMutationEventPayload;

    public ProfileCompletenessAnalyticsData() {
        this(null, null, null, null, null, null, 63, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProfileCompletenessAnalyticsData)) {
            return false;
        }
        ProfileCompletenessAnalyticsData profileCompletenessAnalyticsData = (ProfileCompletenessAnalyticsData) other;
        return Intrinsics.m123810e(this.impressionEventPayload, profileCompletenessAnalyticsData.impressionEventPayload) && Intrinsics.m123810e(this.dismissEventPayload, profileCompletenessAnalyticsData.dismissEventPayload) && Intrinsics.m123810e(this.postponedEventPayload, profileCompletenessAnalyticsData.postponedEventPayload) && Intrinsics.m123810e(this.primaryButtonClickedEventPayload, profileCompletenessAnalyticsData.primaryButtonClickedEventPayload) && Intrinsics.m123810e(this.successfulMutationEventPayload, profileCompletenessAnalyticsData.successfulMutationEventPayload) && Intrinsics.m123810e(this.failedMutationEventPayload, profileCompletenessAnalyticsData.failedMutationEventPayload);
    }

    public int hashCode() {
        String str = this.impressionEventPayload;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.dismissEventPayload;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.postponedEventPayload;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.primaryButtonClickedEventPayload;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.successfulMutationEventPayload;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.failedMutationEventPayload;
        return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ProfileCompletenessAnalyticsData(impressionEventPayload=" + this.impressionEventPayload + ", dismissEventPayload=" + this.dismissEventPayload + ", postponedEventPayload=" + this.postponedEventPayload + ", primaryButtonClickedEventPayload=" + this.primaryButtonClickedEventPayload + ", successfulMutationEventPayload=" + this.successfulMutationEventPayload + ", failedMutationEventPayload=" + this.failedMutationEventPayload + ")";
    }

    public ProfileCompletenessAnalyticsData(String str, String str2, String str3, String str4, String str5, String str6) {
        this.impressionEventPayload = str;
        this.dismissEventPayload = str2;
        this.postponedEventPayload = str3;
        this.primaryButtonClickedEventPayload = str4;
        this.successfulMutationEventPayload = str5;
        this.failedMutationEventPayload = str6;
    }

    public /* synthetic */ ProfileCompletenessAnalyticsData(String str, String str2, String str3, String str4, String str5, String str6, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : str2, (i14 & 4) != 0 ? null : str3, (i14 & 8) != 0 ? null : str4, (i14 & 16) != 0 ? null : str5, (i14 & 32) != 0 ? null : str6);
    }
}

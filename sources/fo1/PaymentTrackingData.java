package fo1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AnalyticsDataAndConstants.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0081\b\u0018\u00002\u00020\u0001Bo\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0004\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001a\u0010 R\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\u001f\u001a\u0004\b\"\u0010 R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u001c\u0010#\u001a\u0004\b$\u0010\u0012R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\u001e\u0010\u0012R\u0019\u0010\f\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b%\u0010#\u001a\u0004\b!\u0010\u0012R\u0019\u0010\r\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b&\u0010#\u001a\u0004\b%\u0010\u0012R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b$\u0010#\u001a\u0004\b&\u0010\u0012¨\u0006'"}, m122960d2 = {"Lfo1/g;", "", "Lfo1/c;", "eventName", "", "Lfo1/b;", "errors", "Lfo1/a;", "formAttributes", "", "shortFieldName", "eventActionReasonAgencySubtype", "eventActionReloadReason", "formName", "formVersion", "<init>", "(Lfo1/c;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lfo1/c;", "d", "()Lfo1/c;", "b", "Ljava/util/List;", "()Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "Ljava/lang/String;", "h", PhoneLaunchActivity.TAG, "g", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fo1.g, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class PaymentTrackingData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC27675c eventName;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final List<PaymentFailedAttributes> errors;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final List<PaymentDataAttributes> formAttributes;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String shortFieldName;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String eventActionReasonAgencySubtype;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String eventActionReloadReason;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String formName;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final String formVersion;

    public PaymentTrackingData(@NotNull EnumC27675c eventName, List<PaymentFailedAttributes> list, List<PaymentDataAttributes> list2, String str, String str2, String str3, String str4, String str5) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        this.eventName = eventName;
        this.errors = list;
        this.formAttributes = list2;
        this.shortFieldName = str;
        this.eventActionReasonAgencySubtype = str2;
        this.eventActionReloadReason = str3;
        this.formName = str4;
        this.formVersion = str5;
    }

    /* renamed from: a */
    public final List<PaymentFailedAttributes> m82481a() {
        return this.errors;
    }

    /* renamed from: b, reason: from getter */
    public final String getEventActionReasonAgencySubtype() {
        return this.eventActionReasonAgencySubtype;
    }

    /* renamed from: c, reason: from getter */
    public final String getEventActionReloadReason() {
        return this.eventActionReloadReason;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final EnumC27675c getEventName() {
        return this.eventName;
    }

    /* renamed from: e */
    public final List<PaymentDataAttributes> m82485e() {
        return this.formAttributes;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentTrackingData)) {
            return false;
        }
        PaymentTrackingData paymentTrackingData = (PaymentTrackingData) other;
        return this.eventName == paymentTrackingData.eventName && Intrinsics.m123810e(this.errors, paymentTrackingData.errors) && Intrinsics.m123810e(this.formAttributes, paymentTrackingData.formAttributes) && Intrinsics.m123810e(this.shortFieldName, paymentTrackingData.shortFieldName) && Intrinsics.m123810e(this.eventActionReasonAgencySubtype, paymentTrackingData.eventActionReasonAgencySubtype) && Intrinsics.m123810e(this.eventActionReloadReason, paymentTrackingData.eventActionReloadReason) && Intrinsics.m123810e(this.formName, paymentTrackingData.formName) && Intrinsics.m123810e(this.formVersion, paymentTrackingData.formVersion);
    }

    /* renamed from: f, reason: from getter */
    public final String getFormName() {
        return this.formName;
    }

    /* renamed from: g, reason: from getter */
    public final String getFormVersion() {
        return this.formVersion;
    }

    /* renamed from: h, reason: from getter */
    public final String getShortFieldName() {
        return this.shortFieldName;
    }

    public int hashCode() {
        int iHashCode = this.eventName.hashCode() * 31;
        List<PaymentFailedAttributes> list = this.errors;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<PaymentDataAttributes> list2 = this.formAttributes;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str = this.shortFieldName;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.eventActionReasonAgencySubtype;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.eventActionReloadReason;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.formName;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.formVersion;
        return iHashCode7 + (str5 != null ? str5.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PaymentTrackingData(eventName=" + this.eventName + ", errors=" + this.errors + ", formAttributes=" + this.formAttributes + ", shortFieldName=" + this.shortFieldName + ", eventActionReasonAgencySubtype=" + this.eventActionReasonAgencySubtype + ", eventActionReloadReason=" + this.eventActionReloadReason + ", formName=" + this.formName + ", formVersion=" + this.formVersion + ")";
    }

    public /* synthetic */ PaymentTrackingData(EnumC27675c enumC27675c, List list, List list2, String str, String str2, String str3, String str4, String str5, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(enumC27675c, (i14 & 2) != 0 ? null : list, (i14 & 4) != 0 ? null : list2, (i14 & 8) != 0 ? null : str, (i14 & 16) != 0 ? null : str2, (i14 & 32) != 0 ? null : str3, (i14 & 64) != 0 ? null : str4, (i14 & 128) != 0 ? null : str5);
    }
}

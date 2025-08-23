package com.expedia.analytics.legacy.uisprime;

import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: UISPrimeReferrer.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J)\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/analytics/legacy/uisprime/UISPrimeReferrer;", "", UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, "", UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, ProductTemplateFailureEventKeys.EVENT_TYPE, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getReferrerId", "()Ljava/lang/String;", "getLinkName", "getEventType", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class UISPrimeReferrer {

    @NotNull
    private final String eventType;
    private final String linkName;

    @NotNull
    private final String referrerId;

    public UISPrimeReferrer(@NotNull String referrerId, String str, @NotNull String eventType) {
        Intrinsics.checkNotNullParameter(referrerId, "referrerId");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        this.referrerId = referrerId;
        this.linkName = str;
        this.eventType = eventType;
    }

    public static /* synthetic */ UISPrimeReferrer copy$default(UISPrimeReferrer uISPrimeReferrer, String str, String str2, String str3, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = uISPrimeReferrer.referrerId;
        }
        if ((i14 & 2) != 0) {
            str2 = uISPrimeReferrer.linkName;
        }
        if ((i14 & 4) != 0) {
            str3 = uISPrimeReferrer.eventType;
        }
        return uISPrimeReferrer.copy(str, str2, str3);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getReferrerId() {
        return this.referrerId;
    }

    /* renamed from: component2, reason: from getter */
    public final String getLinkName() {
        return this.linkName;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getEventType() {
        return this.eventType;
    }

    @NotNull
    public final UISPrimeReferrer copy(@NotNull String referrerId, String linkName, @NotNull String eventType) {
        Intrinsics.checkNotNullParameter(referrerId, "referrerId");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        return new UISPrimeReferrer(referrerId, linkName, eventType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UISPrimeReferrer)) {
            return false;
        }
        UISPrimeReferrer uISPrimeReferrer = (UISPrimeReferrer) other;
        return Intrinsics.m123810e(this.referrerId, uISPrimeReferrer.referrerId) && Intrinsics.m123810e(this.linkName, uISPrimeReferrer.linkName) && Intrinsics.m123810e(this.eventType, uISPrimeReferrer.eventType);
    }

    @NotNull
    public final String getEventType() {
        return this.eventType;
    }

    public final String getLinkName() {
        return this.linkName;
    }

    @NotNull
    public final String getReferrerId() {
        return this.referrerId;
    }

    public int hashCode() {
        int iHashCode = this.referrerId.hashCode() * 31;
        String str = this.linkName;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.eventType.hashCode();
    }

    @NotNull
    public String toString() {
        return "UISPrimeReferrer(referrerId=" + this.referrerId + ", linkName=" + this.linkName + ", eventType=" + this.eventType + ")";
    }
}

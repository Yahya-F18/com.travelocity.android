package com.expedia.bookings.apollographql.Checkout.fragment;

import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: SignalDetail.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ.\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0019\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u001a\u0010\t¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Checkout/fragment/SignalDetail;", "Lma/m0;", "", "detailedDescription", OTUXParamsKeys.OT_UX_SUMMARY, "reasonUrn", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/expedia/bookings/apollographql/Checkout/fragment/SignalDetail;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getDetailedDescription", "getSummary", "getReasonUrn", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class SignalDetail implements InterfaceC46486m0 {

    @NotNull
    private final String detailedDescription;

    @NotNull
    private final String reasonUrn;

    @NotNull
    private final String summary;

    public SignalDetail(@NotNull String detailedDescription, @NotNull String summary, @NotNull String reasonUrn) {
        Intrinsics.checkNotNullParameter(detailedDescription, "detailedDescription");
        Intrinsics.checkNotNullParameter(summary, "summary");
        Intrinsics.checkNotNullParameter(reasonUrn, "reasonUrn");
        this.detailedDescription = detailedDescription;
        this.summary = summary;
        this.reasonUrn = reasonUrn;
    }

    public static /* synthetic */ SignalDetail copy$default(SignalDetail signalDetail, String str, String str2, String str3, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = signalDetail.detailedDescription;
        }
        if ((i14 & 2) != 0) {
            str2 = signalDetail.summary;
        }
        if ((i14 & 4) != 0) {
            str3 = signalDetail.reasonUrn;
        }
        return signalDetail.copy(str, str2, str3);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getDetailedDescription() {
        return this.detailedDescription;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getSummary() {
        return this.summary;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getReasonUrn() {
        return this.reasonUrn;
    }

    @NotNull
    public final SignalDetail copy(@NotNull String detailedDescription, @NotNull String summary, @NotNull String reasonUrn) {
        Intrinsics.checkNotNullParameter(detailedDescription, "detailedDescription");
        Intrinsics.checkNotNullParameter(summary, "summary");
        Intrinsics.checkNotNullParameter(reasonUrn, "reasonUrn");
        return new SignalDetail(detailedDescription, summary, reasonUrn);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SignalDetail)) {
            return false;
        }
        SignalDetail signalDetail = (SignalDetail) other;
        return Intrinsics.m123810e(this.detailedDescription, signalDetail.detailedDescription) && Intrinsics.m123810e(this.summary, signalDetail.summary) && Intrinsics.m123810e(this.reasonUrn, signalDetail.reasonUrn);
    }

    @NotNull
    public final String getDetailedDescription() {
        return this.detailedDescription;
    }

    @NotNull
    public final String getReasonUrn() {
        return this.reasonUrn;
    }

    @NotNull
    public final String getSummary() {
        return this.summary;
    }

    public int hashCode() {
        return (((this.detailedDescription.hashCode() * 31) + this.summary.hashCode()) * 31) + this.reasonUrn.hashCode();
    }

    @NotNull
    public String toString() {
        return "SignalDetail(detailedDescription=" + this.detailedDescription + ", summary=" + this.summary + ", reasonUrn=" + this.reasonUrn + ")";
    }
}

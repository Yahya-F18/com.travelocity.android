package com.expedia.bookings.apollographql.Checkout.fragment;

import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: UISignalSummary.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ2\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0019\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u001a\u0010\t¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Checkout/fragment/UISignalSummary;", "Lma/m0;", "", "description", "reasonUrn", OTUXParamsKeys.OT_UX_SUMMARY, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/expedia/bookings/apollographql/Checkout/fragment/UISignalSummary;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getDescription", "getReasonUrn", "getSummary", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class UISignalSummary implements InterfaceC46486m0 {
    private final String description;

    @NotNull
    private final String reasonUrn;
    private final String summary;

    public UISignalSummary(String str, @NotNull String reasonUrn, String str2) {
        Intrinsics.checkNotNullParameter(reasonUrn, "reasonUrn");
        this.description = str;
        this.reasonUrn = reasonUrn;
        this.summary = str2;
    }

    public static /* synthetic */ UISignalSummary copy$default(UISignalSummary uISignalSummary, String str, String str2, String str3, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = uISignalSummary.description;
        }
        if ((i14 & 2) != 0) {
            str2 = uISignalSummary.reasonUrn;
        }
        if ((i14 & 4) != 0) {
            str3 = uISignalSummary.summary;
        }
        return uISignalSummary.copy(str, str2, str3);
    }

    /* renamed from: component1, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getReasonUrn() {
        return this.reasonUrn;
    }

    /* renamed from: component3, reason: from getter */
    public final String getSummary() {
        return this.summary;
    }

    @NotNull
    public final UISignalSummary copy(String description, @NotNull String reasonUrn, String summary) {
        Intrinsics.checkNotNullParameter(reasonUrn, "reasonUrn");
        return new UISignalSummary(description, reasonUrn, summary);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UISignalSummary)) {
            return false;
        }
        UISignalSummary uISignalSummary = (UISignalSummary) other;
        return Intrinsics.m123810e(this.description, uISignalSummary.description) && Intrinsics.m123810e(this.reasonUrn, uISignalSummary.reasonUrn) && Intrinsics.m123810e(this.summary, uISignalSummary.summary);
    }

    public final String getDescription() {
        return this.description;
    }

    @NotNull
    public final String getReasonUrn() {
        return this.reasonUrn;
    }

    public final String getSummary() {
        return this.summary;
    }

    public int hashCode() {
        String str = this.description;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.reasonUrn.hashCode()) * 31;
        String str2 = this.summary;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "UISignalSummary(description=" + this.description + ", reasonUrn=" + this.reasonUrn + ", summary=" + this.summary + ")";
    }
}

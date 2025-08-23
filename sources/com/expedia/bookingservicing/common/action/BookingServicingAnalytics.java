package com.expedia.bookingservicing.common.action;

import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.vr0;
import org.jetbrains.annotations.NotNull;

/* compiled from: BookingServicingAction.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ0\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\nJ\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001a\u0010\nR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001c\u0010\r¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/bookingservicing/common/action/BookingServicingAnalytics;", "", "", UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, "Lmd0/vr0;", ProductTemplateFailureEventKeys.EVENT_TYPE, "<init>", "(Ljava/lang/String;Ljava/lang/String;Lmd0/vr0;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lmd0/vr0;", "copy", "(Ljava/lang/String;Ljava/lang/String;Lmd0/vr0;)Lcom/expedia/bookingservicing/common/action/BookingServicingAnalytics;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getLinkName", "getReferrerId", "Lmd0/vr0;", "getEventType", "BookingServicing_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class BookingServicingAnalytics {
    public static final int $stable = 0;
    private final vr0 eventType;

    @NotNull
    private final String linkName;

    @NotNull
    private final String referrerId;

    public BookingServicingAnalytics(@NotNull String linkName, @NotNull String referrerId, vr0 vr0Var) {
        Intrinsics.checkNotNullParameter(linkName, "linkName");
        Intrinsics.checkNotNullParameter(referrerId, "referrerId");
        this.linkName = linkName;
        this.referrerId = referrerId;
        this.eventType = vr0Var;
    }

    public static /* synthetic */ BookingServicingAnalytics copy$default(BookingServicingAnalytics bookingServicingAnalytics, String str, String str2, vr0 vr0Var, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = bookingServicingAnalytics.linkName;
        }
        if ((i14 & 2) != 0) {
            str2 = bookingServicingAnalytics.referrerId;
        }
        if ((i14 & 4) != 0) {
            vr0Var = bookingServicingAnalytics.eventType;
        }
        return bookingServicingAnalytics.copy(str, str2, vr0Var);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getLinkName() {
        return this.linkName;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getReferrerId() {
        return this.referrerId;
    }

    /* renamed from: component3, reason: from getter */
    public final vr0 getEventType() {
        return this.eventType;
    }

    @NotNull
    public final BookingServicingAnalytics copy(@NotNull String linkName, @NotNull String referrerId, vr0 eventType) {
        Intrinsics.checkNotNullParameter(linkName, "linkName");
        Intrinsics.checkNotNullParameter(referrerId, "referrerId");
        return new BookingServicingAnalytics(linkName, referrerId, eventType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BookingServicingAnalytics)) {
            return false;
        }
        BookingServicingAnalytics bookingServicingAnalytics = (BookingServicingAnalytics) other;
        return Intrinsics.m123810e(this.linkName, bookingServicingAnalytics.linkName) && Intrinsics.m123810e(this.referrerId, bookingServicingAnalytics.referrerId) && this.eventType == bookingServicingAnalytics.eventType;
    }

    public final vr0 getEventType() {
        return this.eventType;
    }

    @NotNull
    public final String getLinkName() {
        return this.linkName;
    }

    @NotNull
    public final String getReferrerId() {
        return this.referrerId;
    }

    public int hashCode() {
        int iHashCode = ((this.linkName.hashCode() * 31) + this.referrerId.hashCode()) * 31;
        vr0 vr0Var = this.eventType;
        return iHashCode + (vr0Var == null ? 0 : vr0Var.hashCode());
    }

    @NotNull
    public String toString() {
        return "BookingServicingAnalytics(linkName=" + this.linkName + ", referrerId=" + this.referrerId + ", eventType=" + this.eventType + ")";
    }
}

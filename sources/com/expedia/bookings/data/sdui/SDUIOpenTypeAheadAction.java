package com.expedia.bookings.data.sdui;

import com.expedia.bookings.data.sdui.search.TypeaheadInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchActions.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J+\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/SDUIOpenTypeAheadAction;", "Lcom/expedia/bookings/data/sdui/SDUISearchFormAction;", "info", "Lcom/expedia/bookings/data/sdui/search/TypeaheadInfo;", "analytics", "Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "hint", "", "<init>", "(Lcom/expedia/bookings/data/sdui/search/TypeaheadInfo;Lcom/expedia/bookings/data/sdui/SDUIAnalytics;Ljava/lang/String;)V", "getInfo", "()Lcom/expedia/bookings/data/sdui/search/TypeaheadInfo;", "getAnalytics", "()Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "getHint", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class SDUIOpenTypeAheadAction implements SDUISearchFormAction {
    private final SDUIAnalytics analytics;
    private final String hint;

    @NotNull
    private final TypeaheadInfo info;

    public SDUIOpenTypeAheadAction(@NotNull TypeaheadInfo info, SDUIAnalytics sDUIAnalytics, String str) {
        Intrinsics.checkNotNullParameter(info, "info");
        this.info = info;
        this.analytics = sDUIAnalytics;
        this.hint = str;
    }

    public static /* synthetic */ SDUIOpenTypeAheadAction copy$default(SDUIOpenTypeAheadAction sDUIOpenTypeAheadAction, TypeaheadInfo typeaheadInfo, SDUIAnalytics sDUIAnalytics, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            typeaheadInfo = sDUIOpenTypeAheadAction.info;
        }
        if ((i14 & 2) != 0) {
            sDUIAnalytics = sDUIOpenTypeAheadAction.analytics;
        }
        if ((i14 & 4) != 0) {
            str = sDUIOpenTypeAheadAction.hint;
        }
        return sDUIOpenTypeAheadAction.copy(typeaheadInfo, sDUIAnalytics, str);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final TypeaheadInfo getInfo() {
        return this.info;
    }

    /* renamed from: component2, reason: from getter */
    public final SDUIAnalytics getAnalytics() {
        return this.analytics;
    }

    /* renamed from: component3, reason: from getter */
    public final String getHint() {
        return this.hint;
    }

    @NotNull
    public final SDUIOpenTypeAheadAction copy(@NotNull TypeaheadInfo info, SDUIAnalytics analytics, String hint) {
        Intrinsics.checkNotNullParameter(info, "info");
        return new SDUIOpenTypeAheadAction(info, analytics, hint);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDUIOpenTypeAheadAction)) {
            return false;
        }
        SDUIOpenTypeAheadAction sDUIOpenTypeAheadAction = (SDUIOpenTypeAheadAction) other;
        return Intrinsics.m123810e(this.info, sDUIOpenTypeAheadAction.info) && Intrinsics.m123810e(this.analytics, sDUIOpenTypeAheadAction.analytics) && Intrinsics.m123810e(this.hint, sDUIOpenTypeAheadAction.hint);
    }

    @Override // com.expedia.bookings.data.sdui.SDUIAction
    public SDUIAnalytics getAnalytics() {
        return this.analytics;
    }

    public final String getHint() {
        return this.hint;
    }

    @NotNull
    public final TypeaheadInfo getInfo() {
        return this.info;
    }

    public int hashCode() {
        int iHashCode = this.info.hashCode() * 31;
        SDUIAnalytics sDUIAnalytics = this.analytics;
        int iHashCode2 = (iHashCode + (sDUIAnalytics == null ? 0 : sDUIAnalytics.hashCode())) * 31;
        String str = this.hint;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SDUIOpenTypeAheadAction(info=" + this.info + ", analytics=" + this.analytics + ", hint=" + this.hint + ")";
    }

    public /* synthetic */ SDUIOpenTypeAheadAction(TypeaheadInfo typeaheadInfo, SDUIAnalytics sDUIAnalytics, String str, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(typeaheadInfo, sDUIAnalytics, (i14 & 4) != 0 ? null : str);
    }
}

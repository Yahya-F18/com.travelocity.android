package com.expedia.p125lx.searchresults.header;

import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SortDisclaimer.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/lx/searchresults/header/Analytics;", "", UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, "", UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getLinkName", "()Ljava/lang/String;", "getReferrerId", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class Analytics {
    public static final int $stable = 0;
    private final String linkName;
    private final String referrerId;

    public Analytics(String str, String str2) {
        this.linkName = str;
        this.referrerId = str2;
    }

    public static /* synthetic */ Analytics copy$default(Analytics analytics, String str, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = analytics.linkName;
        }
        if ((i14 & 2) != 0) {
            str2 = analytics.referrerId;
        }
        return analytics.copy(str, str2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getLinkName() {
        return this.linkName;
    }

    /* renamed from: component2, reason: from getter */
    public final String getReferrerId() {
        return this.referrerId;
    }

    @NotNull
    public final Analytics copy(String linkName, String referrerId) {
        return new Analytics(linkName, referrerId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Analytics)) {
            return false;
        }
        Analytics analytics = (Analytics) other;
        return Intrinsics.m123810e(this.linkName, analytics.linkName) && Intrinsics.m123810e(this.referrerId, analytics.referrerId);
    }

    public final String getLinkName() {
        return this.linkName;
    }

    public final String getReferrerId() {
        return this.referrerId;
    }

    public int hashCode() {
        String str = this.linkName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.referrerId;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Analytics(linkName=" + this.linkName + ", referrerId=" + this.referrerId + ")";
    }
}

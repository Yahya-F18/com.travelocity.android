package br2;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p813zj.UisPrimeMessages;

/* compiled from: ShoppingSortAndFilterFooterExtensions.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0012\b\u0081\b\u0018\u00002\u00020\u0001BA\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0014\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u0016\u0010\u000fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001d\u001a\u0004\b\u0019\u0010\u001eR\u001f\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010!¨\u0006\""}, m122960d2 = {"Lbr2/i;", "", "", "primary", "", "disabled", Constants.HOTEL_FILTER_ACCESSIBILITY, "Lke/l;", "clickAnalytics", "", "Lzj/nd$a;", "uisPrimeMessages", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Lke/l;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", "Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Z", "Lke/l;", "()Lke/l;", "e", "Ljava/util/List;", "()Ljava/util/List;", "sort-and-filter_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: br2.i, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class SortAndFilterApplyAction {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String primary;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean disabled;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String accessibility;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final ClientSideAnalytics clickAnalytics;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final List<UisPrimeMessages.UisPrimeMessage> uisPrimeMessages;

    public SortAndFilterApplyAction(String str, boolean z14, String str2, ClientSideAnalytics clientSideAnalytics, List<UisPrimeMessages.UisPrimeMessage> list) {
        this.primary = str;
        this.disabled = z14;
        this.accessibility = str2;
        this.clickAnalytics = clientSideAnalytics;
        this.uisPrimeMessages = list;
    }

    /* renamed from: a, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    /* renamed from: b, reason: from getter */
    public final ClientSideAnalytics getClickAnalytics() {
        return this.clickAnalytics;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getDisabled() {
        return this.disabled;
    }

    /* renamed from: d, reason: from getter */
    public final String getPrimary() {
        return this.primary;
    }

    /* renamed from: e */
    public final List<UisPrimeMessages.UisPrimeMessage> m29735e() {
        return this.uisPrimeMessages;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SortAndFilterApplyAction)) {
            return false;
        }
        SortAndFilterApplyAction sortAndFilterApplyAction = (SortAndFilterApplyAction) other;
        return Intrinsics.m123810e(this.primary, sortAndFilterApplyAction.primary) && this.disabled == sortAndFilterApplyAction.disabled && Intrinsics.m123810e(this.accessibility, sortAndFilterApplyAction.accessibility) && Intrinsics.m123810e(this.clickAnalytics, sortAndFilterApplyAction.clickAnalytics) && Intrinsics.m123810e(this.uisPrimeMessages, sortAndFilterApplyAction.uisPrimeMessages);
    }

    public int hashCode() {
        String str = this.primary;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + Boolean.hashCode(this.disabled)) * 31;
        String str2 = this.accessibility;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        ClientSideAnalytics clientSideAnalytics = this.clickAnalytics;
        int iHashCode3 = (iHashCode2 + (clientSideAnalytics == null ? 0 : clientSideAnalytics.hashCode())) * 31;
        List<UisPrimeMessages.UisPrimeMessage> list = this.uisPrimeMessages;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SortAndFilterApplyAction(primary=" + this.primary + ", disabled=" + this.disabled + ", accessibility=" + this.accessibility + ", clickAnalytics=" + this.clickAnalytics + ", uisPrimeMessages=" + this.uisPrimeMessages + ")";
    }

    public /* synthetic */ SortAndFilterApplyAction(String str, boolean z14, String str2, ClientSideAnalytics clientSideAnalytics, List list, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, z14, str2, (i14 & 8) != 0 ? null : clientSideAnalytics, (i14 & 16) != 0 ? null : list);
    }
}

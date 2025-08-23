package dr2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PropertySortAndFilterAction.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0013\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u001a\u001a\u0004\b\u0017\u0010\u000b¨\u0006\u001b"}, m122960d2 = {"Ldr2/d;", "Ldr2/e;", "", "show", "Lke/l;", "analytics", "", "filterTitle", "<init>", "(ZLke/l;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Z", "b", "Lke/l;", "()Lke/l;", "Ljava/lang/String;", "sort-and-filter_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dr2.d, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class OnFilterPill extends AbstractC23031e {

    /* renamed from: d */
    public static final int f79768d = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean show;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final ClientSideAnalytics analytics;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String filterTitle;

    public /* synthetic */ OnFilterPill(boolean z14, ClientSideAnalytics clientSideAnalytics, String str, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(z14, (i14 & 2) != 0 ? null : clientSideAnalytics, (i14 & 4) != 0 ? "" : str);
    }

    /* renamed from: a, reason: from getter */
    public final ClientSideAnalytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getFilterTitle() {
        return this.filterTitle;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getShow() {
        return this.show;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OnFilterPill)) {
            return false;
        }
        OnFilterPill onFilterPill = (OnFilterPill) other;
        return this.show == onFilterPill.show && Intrinsics.m123810e(this.analytics, onFilterPill.analytics) && Intrinsics.m123810e(this.filterTitle, onFilterPill.filterTitle);
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.show) * 31;
        ClientSideAnalytics clientSideAnalytics = this.analytics;
        return ((iHashCode + (clientSideAnalytics == null ? 0 : clientSideAnalytics.hashCode())) * 31) + this.filterTitle.hashCode();
    }

    @NotNull
    public String toString() {
        return "OnFilterPill(show=" + this.show + ", analytics=" + this.analytics + ", filterTitle=" + this.filterTitle + ")";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnFilterPill(boolean z14, ClientSideAnalytics clientSideAnalytics, @NotNull String filterTitle) {
        super(null);
        Intrinsics.checkNotNullParameter(filterTitle, "filterTitle");
        this.show = z14;
        this.analytics = clientSideAnalytics;
        this.filterTitle = filterTitle;
    }
}

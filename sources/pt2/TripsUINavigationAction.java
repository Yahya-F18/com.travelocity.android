package pt2;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.BottomSheetElement;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsUINavigationAction.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b\u0014\u0010\u0019R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001b\u0010\rR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006 "}, m122960d2 = {"Lpt2/e;", "", "", "resource", "", BottomSheetElement.JSON_PROPERTY_IS_MODAL, "openExternally", Constants.HOTEL_FILTER_ACCESSIBILITY, "Lke/l;", "analytics", "<init>", "(Ljava/lang/String;ZZLjava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Z", "d", "getAccessibility", "e", "Lke/l;", "getAnalytics", "()Lke/l;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pt2.e, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class TripsUINavigationAction {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String resource;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean isModal;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean openExternally;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String accessibility;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final ClientSideAnalytics analytics;

    public TripsUINavigationAction(@NotNull String resource, boolean z14, boolean z15, String str, ClientSideAnalytics clientSideAnalytics) {
        Intrinsics.checkNotNullParameter(resource, "resource");
        this.resource = resource;
        this.isModal = z14;
        this.openExternally = z15;
        this.accessibility = str;
        this.analytics = clientSideAnalytics;
    }

    /* renamed from: a, reason: from getter */
    public final boolean getOpenExternally() {
        return this.openExternally;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getResource() {
        return this.resource;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getIsModal() {
        return this.isModal;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsUINavigationAction)) {
            return false;
        }
        TripsUINavigationAction tripsUINavigationAction = (TripsUINavigationAction) other;
        return Intrinsics.m123810e(this.resource, tripsUINavigationAction.resource) && this.isModal == tripsUINavigationAction.isModal && this.openExternally == tripsUINavigationAction.openExternally && Intrinsics.m123810e(this.accessibility, tripsUINavigationAction.accessibility) && Intrinsics.m123810e(this.analytics, tripsUINavigationAction.analytics);
    }

    public int hashCode() {
        int iHashCode = ((((this.resource.hashCode() * 31) + Boolean.hashCode(this.isModal)) * 31) + Boolean.hashCode(this.openExternally)) * 31;
        String str = this.accessibility;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        ClientSideAnalytics clientSideAnalytics = this.analytics;
        return iHashCode2 + (clientSideAnalytics != null ? clientSideAnalytics.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TripsUINavigationAction(resource=" + this.resource + ", isModal=" + this.isModal + ", openExternally=" + this.openExternally + ", accessibility=" + this.accessibility + ", analytics=" + this.analytics + ")";
    }

    public /* synthetic */ TripsUINavigationAction(String str, boolean z14, boolean z15, String str2, ClientSideAnalytics clientSideAnalytics, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i14 & 2) != 0 ? false : z14, (i14 & 4) != 0 ? false : z15, (i14 & 8) != 0 ? null : str2, (i14 & 16) != 0 ? null : clientSideAnalytics);
    }
}

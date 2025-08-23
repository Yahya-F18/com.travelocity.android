package aj2;

import com.expedia.cars.utils.Navigation;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.libraries.places.api.model.PlaceTypes;
import kotlin.AbstractC33737j0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: OffersInquiryFormNavigation.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0001\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00018\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0016R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Laj2/q1;", "", "", PlaceTypes.ROUTE, Navigation.CAR_SEARCH_PARAMS, "Li7/j0$a;", "navigatorExtras", "<init>", "(Ljava/lang/String;Ljava/lang/Object;Li7/j0$a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ljava/lang/Object;", "()Ljava/lang/Object;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Li7/j0$a;", "getNavigatorExtras", "()Li7/j0$a;", "inquiry_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: aj2.q1, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class OffersInquiryNavigationData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String route;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final Object params;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final AbstractC33737j0.a navigatorExtras;

    public OffersInquiryNavigationData() {
        this(null, null, null, 7, null);
    }

    /* renamed from: a, reason: from getter */
    public final Object getParams() {
        return this.params;
    }

    /* renamed from: b, reason: from getter */
    public final String getRoute() {
        return this.route;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OffersInquiryNavigationData)) {
            return false;
        }
        OffersInquiryNavigationData offersInquiryNavigationData = (OffersInquiryNavigationData) other;
        return Intrinsics.m123810e(this.route, offersInquiryNavigationData.route) && Intrinsics.m123810e(this.params, offersInquiryNavigationData.params) && Intrinsics.m123810e(this.navigatorExtras, offersInquiryNavigationData.navigatorExtras);
    }

    public int hashCode() {
        String str = this.route;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Object obj = this.params;
        int iHashCode2 = (iHashCode + (obj == null ? 0 : obj.hashCode())) * 31;
        AbstractC33737j0.a aVar = this.navigatorExtras;
        return iHashCode2 + (aVar != null ? aVar.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "OffersInquiryNavigationData(route=" + this.route + ", params=" + this.params + ", navigatorExtras=" + this.navigatorExtras + ")";
    }

    public OffersInquiryNavigationData(String str, Object obj, AbstractC33737j0.a aVar) {
        this.route = str;
        this.params = obj;
        this.navigatorExtras = aVar;
    }

    public /* synthetic */ OffersInquiryNavigationData(String str, Object obj, AbstractC33737j0.a aVar, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : obj, (i14 & 4) != 0 ? null : aVar);
    }
}

package oh3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.libraries.places.api.model.PlaceTypes;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.LodgingSRPParams;
import ih3.CarsDeepLinkParam;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import nh3.EnumC55158d;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchFormsState.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ>\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010 R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0018\u0010!\u001a\u0004\b\"\u0010\u000f¨\u0006#"}, m122960d2 = {"Loh3/b;", "", "Lnh3/d;", PlaceTypes.ROUTE, "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/LodgingSRPParams;", "lodgingSearchParam", "Lih3/a;", "carsDeepLinkParam", "", "webViewUrl", "<init>", "(Lnh3/d;Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/LodgingSRPParams;Lih3/a;Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lnh3/d;Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/LodgingSRPParams;Lih3/a;Ljava/lang/String;)Loh3/b;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lnh3/d;", "d", "()Lnh3/d;", "b", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/LodgingSRPParams;", "getLodgingSearchParam", "()Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/LodgingSRPParams;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lih3/a;", "()Lih3/a;", "Ljava/lang/String;", "getWebViewUrl", "search-entry_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: oh3.b, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class SearchFormsState {

    /* renamed from: e */
    public static final int f228557e = LodgingSRPParams.$stable;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC55158d route;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final LodgingSRPParams lodgingSearchParam;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final CarsDeepLinkParam carsDeepLinkParam;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String webViewUrl;

    public SearchFormsState() {
        this(null, null, null, null, 15, null);
    }

    /* renamed from: b */
    public static /* synthetic */ SearchFormsState m179657b(SearchFormsState searchFormsState, EnumC55158d enumC55158d, LodgingSRPParams lodgingSRPParams, CarsDeepLinkParam carsDeepLinkParam, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            enumC55158d = searchFormsState.route;
        }
        if ((i14 & 2) != 0) {
            lodgingSRPParams = searchFormsState.lodgingSearchParam;
        }
        if ((i14 & 4) != 0) {
            carsDeepLinkParam = searchFormsState.carsDeepLinkParam;
        }
        if ((i14 & 8) != 0) {
            str = searchFormsState.webViewUrl;
        }
        return searchFormsState.m179658a(enumC55158d, lodgingSRPParams, carsDeepLinkParam, str);
    }

    @NotNull
    /* renamed from: a */
    public final SearchFormsState m179658a(@NotNull EnumC55158d route, LodgingSRPParams lodgingSearchParam, CarsDeepLinkParam carsDeepLinkParam, String webViewUrl) {
        Intrinsics.checkNotNullParameter(route, "route");
        return new SearchFormsState(route, lodgingSearchParam, carsDeepLinkParam, webViewUrl);
    }

    /* renamed from: c, reason: from getter */
    public final CarsDeepLinkParam getCarsDeepLinkParam() {
        return this.carsDeepLinkParam;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final EnumC55158d getRoute() {
        return this.route;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SearchFormsState)) {
            return false;
        }
        SearchFormsState searchFormsState = (SearchFormsState) other;
        return this.route == searchFormsState.route && Intrinsics.m123810e(this.lodgingSearchParam, searchFormsState.lodgingSearchParam) && Intrinsics.m123810e(this.carsDeepLinkParam, searchFormsState.carsDeepLinkParam) && Intrinsics.m123810e(this.webViewUrl, searchFormsState.webViewUrl);
    }

    public int hashCode() {
        int iHashCode = this.route.hashCode() * 31;
        LodgingSRPParams lodgingSRPParams = this.lodgingSearchParam;
        int iHashCode2 = (iHashCode + (lodgingSRPParams == null ? 0 : lodgingSRPParams.hashCode())) * 31;
        CarsDeepLinkParam carsDeepLinkParam = this.carsDeepLinkParam;
        int iHashCode3 = (iHashCode2 + (carsDeepLinkParam == null ? 0 : carsDeepLinkParam.hashCode())) * 31;
        String str = this.webViewUrl;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SearchFormsState(route=" + this.route + ", lodgingSearchParam=" + this.lodgingSearchParam + ", carsDeepLinkParam=" + this.carsDeepLinkParam + ", webViewUrl=" + this.webViewUrl + ")";
    }

    public SearchFormsState(@NotNull EnumC55158d route, LodgingSRPParams lodgingSRPParams, CarsDeepLinkParam carsDeepLinkParam, String str) {
        Intrinsics.checkNotNullParameter(route, "route");
        this.route = route;
        this.lodgingSearchParam = lodgingSRPParams;
        this.carsDeepLinkParam = carsDeepLinkParam;
        this.webViewUrl = str;
    }

    public /* synthetic */ SearchFormsState(EnumC55158d enumC55158d, LodgingSRPParams lodgingSRPParams, CarsDeepLinkParam carsDeepLinkParam, String str, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? EnumC55158d.f218311d : enumC55158d, (i14 & 2) != 0 ? null : lodgingSRPParams, (i14 & 4) != 0 ? null : carsDeepLinkParam, (i14 & 8) != 0 ? null : str);
    }
}

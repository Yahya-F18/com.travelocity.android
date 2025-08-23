package p734xb;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import p699wb.PackageSearchResultsQuery;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: PackageSearchResultsQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lxb/ke;", "Lma/a;", "Lwb/t0$n;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lwb/t0$n;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lwb/t0$n;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xb.ke */
/* loaded from: classes12.dex */
public final class C82128ke implements InterfaceC46460a<PackageSearchResultsQuery.OnPackageSearchResultsSuccessResponse> {

    /* renamed from: a */
    @NotNull
    public static final C82128ke f339375a = new C82128ke();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("adaptExEvents", "mapAction", "disclaimer", "recommendedPropertiesSelectionInfo", "packageSearchResults", "searchContext");

    /* renamed from: c */
    public static final int f339377c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public PackageSearchResultsQuery.OnPackageSearchResultsSuccessResponse fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        List listFromJson = null;
        PackageSearchResultsQuery.MapAction mapAction = null;
        String strFromJson = null;
        PackageSearchResultsQuery.RecommendedPropertiesSelectionInfo recommendedPropertiesSelectionInfo = null;
        List listFromJson2 = null;
        PackageSearchResultsQuery.SearchContext searchContext = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                listFromJson = C46463b.m146337a(C46463b.m146340d(C82401yd.f340118a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                mapAction = (PackageSearchResultsQuery.MapAction) C46463b.m146338b(C46463b.m146340d(C82069he.f339208a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                recommendedPropertiesSelectionInfo = (PackageSearchResultsQuery.RecommendedPropertiesSelectionInfo) C46463b.m146338b(C46463b.m146339c(C82268re.f339757a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                listFromJson2 = C46463b.m146337a(C46463b.m146339c(C82188ne.f339541a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                searchContext = (PackageSearchResultsQuery.SearchContext) C46463b.m146339c(C82288se.f339805a, true).fromJson(reader, customScalarAdapters);
            }
        }
        if (listFromJson == null) {
            C46471f.m146418a(reader, "adaptExEvents");
            throw new KotlinNothingValueException();
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, "disclaimer");
            throw new KotlinNothingValueException();
        }
        if (listFromJson2 == null) {
            C46471f.m146418a(reader, "packageSearchResults");
            throw new KotlinNothingValueException();
        }
        if (searchContext != null) {
            return new PackageSearchResultsQuery.OnPackageSearchResultsSuccessResponse(listFromJson, mapAction, strFromJson, recommendedPropertiesSelectionInfo, listFromJson2, searchContext);
        }
        C46471f.m146418a(reader, "searchContext");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PackageSearchResultsQuery.OnPackageSearchResultsSuccessResponse value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("adaptExEvents");
        C46463b.m146337a(C46463b.m146340d(C82401yd.f340118a, false, 1, null)).toJson(writer, customScalarAdapters, value.m249270a());
        writer.mo193593r0("mapAction");
        C46463b.m146338b(C46463b.m146340d(C82069he.f339208a, false, 1, null)).toJson(writer, customScalarAdapters, value.getMapAction());
        writer.mo193593r0("disclaimer");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getDisclaimer());
        writer.mo193593r0("recommendedPropertiesSelectionInfo");
        C46463b.m146338b(C46463b.m146339c(C82268re.f339757a, true)).toJson(writer, customScalarAdapters, value.getRecommendedPropertiesSelectionInfo());
        writer.mo193593r0("packageSearchResults");
        C46463b.m146337a(C46463b.m146339c(C82188ne.f339541a, true)).toJson(writer, customScalarAdapters, value.m249273d());
        writer.mo193593r0("searchContext");
        C46463b.m146339c(C82288se.f339805a, true).toJson(writer, customScalarAdapters, value.getSearchContext());
    }
}

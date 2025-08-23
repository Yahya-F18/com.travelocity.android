package s00;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.C46496r0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import s00.SearchLocationBasicItemFragment;

/* compiled from: SearchLocationBasicItemFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ls00/r;", "Lma/a;", "Ls00/l;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ls00/l;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ls00/l;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: s00.r */
/* loaded from: classes15.dex */
public final class C66985r implements InterfaceC46460a<SearchLocationBasicItemFragment> {

    /* renamed from: a */
    @NotNull
    public static final C66985r f268128a = new C66985r();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("airportCode", "coordinates", "geoType", "graphic", "itemAccessibilityText", "analyticsInfo", "impressionAnalytics", "primaryText", "propertyId", "regionId", "locationFullName", "secondaryText", "remove");

    /* renamed from: c */
    public static final int f268130c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public SearchLocationBasicItemFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        String str;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        SearchLocationBasicItemFragment.Coordinates coordinates = null;
        String strFromJson2 = null;
        SearchLocationBasicItemFragment.Graphic graphic = null;
        String strFromJson3 = null;
        SearchLocationBasicItemFragment.AnalyticsInfo analyticsInfo = null;
        SearchLocationBasicItemFragment.ImpressionAnalytics impressionAnalytics = null;
        String strFromJson4 = null;
        String strFromJson5 = null;
        String strFromJson6 = null;
        String strFromJson7 = null;
        String strFromJson8 = null;
        SearchLocationBasicItemFragment.Remove remove = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    continue;
                case 1:
                    str = strFromJson;
                    coordinates = (SearchLocationBasicItemFragment.Coordinates) C46463b.m146338b(C46463b.m146340d(C66977n.f268104a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    continue;
                case 3:
                    graphic = (SearchLocationBasicItemFragment.Graphic) C46463b.m146338b(C46463b.m146339c(C66979o.f268110a, true)).fromJson(reader, customScalarAdapters);
                    continue;
                case 4:
                    strFromJson3 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    continue;
                case 5:
                    str = strFromJson;
                    analyticsInfo = (SearchLocationBasicItemFragment.AnalyticsInfo) C46463b.m146338b(C46463b.m146340d(C66975m.f268098a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    str = strFromJson;
                    impressionAnalytics = (SearchLocationBasicItemFragment.ImpressionAnalytics) C46463b.m146338b(C46463b.m146340d(C66981p.f268116a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    strFromJson4 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    continue;
                case 8:
                    strFromJson5 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    continue;
                case 9:
                    strFromJson6 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    continue;
                case 10:
                    strFromJson7 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    continue;
                case 11:
                    strFromJson8 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    continue;
                case 12:
                    remove = (SearchLocationBasicItemFragment.Remove) C46463b.m146338b(C46463b.m146339c(C66983q.f268122a, true)).fromJson(reader, customScalarAdapters);
                    continue;
                default:
                    if (strFromJson3 == null) {
                        C46471f.m146418a(reader, "itemAccessibilityText");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson4 == null) {
                        C46471f.m146418a(reader, "primaryText");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson7 != null) {
                        return new SearchLocationBasicItemFragment(strFromJson, coordinates, strFromJson2, graphic, strFromJson3, analyticsInfo, impressionAnalytics, strFromJson4, strFromJson5, strFromJson6, strFromJson7, strFromJson8, remove);
                    }
                    C46471f.m146418a(reader, "locationFullName");
                    throw new KotlinNothingValueException();
            }
            strFromJson = str;
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull SearchLocationBasicItemFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("airportCode");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getAirportCode());
        writer.mo193593r0("coordinates");
        C46463b.m146338b(C46463b.m146340d(C66977n.f268104a, false, 1, null)).toJson(writer, customScalarAdapters, value.getCoordinates());
        writer.mo193593r0("geoType");
        c46496r0.toJson(writer, customScalarAdapters, value.getGeoType());
        writer.mo193593r0("graphic");
        C46463b.m146338b(C46463b.m146339c(C66979o.f268110a, true)).toJson(writer, customScalarAdapters, value.getGraphic());
        writer.mo193593r0("itemAccessibilityText");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getItemAccessibilityText());
        writer.mo193593r0("analyticsInfo");
        C46463b.m146338b(C46463b.m146340d(C66975m.f268098a, false, 1, null)).toJson(writer, customScalarAdapters, value.getAnalyticsInfo());
        writer.mo193593r0("impressionAnalytics");
        C46463b.m146338b(C46463b.m146340d(C66981p.f268116a, false, 1, null)).toJson(writer, customScalarAdapters, value.getImpressionAnalytics());
        writer.mo193593r0("primaryText");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getPrimaryText());
        writer.mo193593r0("propertyId");
        c46496r0.toJson(writer, customScalarAdapters, value.getPropertyId());
        writer.mo193593r0("regionId");
        c46496r0.toJson(writer, customScalarAdapters, value.getRegionId());
        writer.mo193593r0("locationFullName");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getLocationFullName());
        writer.mo193593r0("secondaryText");
        c46496r0.toJson(writer, customScalarAdapters, value.getSecondaryText());
        writer.mo193593r0("remove");
        C46463b.m146338b(C46463b.m146339c(C66983q.f268122a, true)).toJson(writer, customScalarAdapters, value.getRemove());
    }
}

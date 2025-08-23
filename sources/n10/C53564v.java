package n10;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.libraries.places.api.model.PlaceTypes;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46496r0;
import ma.InterfaceC46460a;
import n10.SearchLocationContentFragment;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: SearchLocationContentFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ln10/v;", "Lma/a;", "Ln10/t$b;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ln10/t$b;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ln10/t$b;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: n10.v */
/* loaded from: classes15.dex */
public final class C53564v implements InterfaceC46460a<SearchLocationContentFragment.Categories> {

    /* renamed from: a */
    @NotNull
    public static final C53564v f214536a = new C53564v();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q(PlaceTypes.ADDRESS, PlaceTypes.AIRPORT, "alternate", "attraction", "city", "history", Constants.PRODUCT_HOTEL, "metroStation", "nearby", "popular", "trainStation", "trending", "trendingSearch");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public SearchLocationContentFragment.Categories fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        String strFromJson4 = null;
        String strFromJson5 = null;
        String strFromJson6 = null;
        String strFromJson7 = null;
        String strFromJson8 = null;
        String strFromJson9 = null;
        String strFromJson10 = null;
        String strFromJson11 = null;
        String strFromJson12 = null;
        String strFromJson13 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    strFromJson3 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    strFromJson4 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    strFromJson5 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    strFromJson6 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    strFromJson7 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    strFromJson8 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    strFromJson9 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    strFromJson10 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 10:
                    strFromJson11 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 11:
                    strFromJson12 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 12:
                    strFromJson13 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                default:
                    return new SearchLocationContentFragment.Categories(strFromJson, strFromJson2, strFromJson3, strFromJson4, strFromJson5, strFromJson6, strFromJson7, strFromJson8, strFromJson9, strFromJson10, strFromJson11, strFromJson12, strFromJson13);
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull SearchLocationContentFragment.Categories value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(PlaceTypes.ADDRESS);
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getAddress());
        writer.mo193593r0(PlaceTypes.AIRPORT);
        c46496r0.toJson(writer, customScalarAdapters, value.getAirport());
        writer.mo193593r0("alternate");
        c46496r0.toJson(writer, customScalarAdapters, value.getAlternate());
        writer.mo193593r0("attraction");
        c46496r0.toJson(writer, customScalarAdapters, value.getAttraction());
        writer.mo193593r0("city");
        c46496r0.toJson(writer, customScalarAdapters, value.getCity());
        writer.mo193593r0("history");
        c46496r0.toJson(writer, customScalarAdapters, value.getHistory());
        writer.mo193593r0(Constants.PRODUCT_HOTEL);
        c46496r0.toJson(writer, customScalarAdapters, value.getHotel());
        writer.mo193593r0("metroStation");
        c46496r0.toJson(writer, customScalarAdapters, value.getMetroStation());
        writer.mo193593r0("nearby");
        c46496r0.toJson(writer, customScalarAdapters, value.getNearby());
        writer.mo193593r0("popular");
        c46496r0.toJson(writer, customScalarAdapters, value.getPopular());
        writer.mo193593r0("trainStation");
        c46496r0.toJson(writer, customScalarAdapters, value.getTrainStation());
        writer.mo193593r0("trending");
        c46496r0.toJson(writer, customScalarAdapters, value.getTrending());
        writer.mo193593r0("trendingSearch");
        c46496r0.toJson(writer, customScalarAdapters, value.getTrendingSearch());
    }
}

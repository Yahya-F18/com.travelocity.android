package sy;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.libraries.places.api.model.PlaceTypes;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import sy.PropertyLocation;

/* compiled from: PropertyLocationImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lsy/bm;", "Lma/a;", "Lsy/wl;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lsy/wl;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lsy/wl;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sy.bm */
/* loaded from: classes15.dex */
public final class C70294bm implements InterfaceC46460a<PropertyLocation> {

    /* renamed from: a */
    @NotNull
    public static final C70294bm f281597a = new C70294bm();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q(PlaceTypes.ADDRESS, "parentRegion", "coordinates", "multiCityRegion");

    /* renamed from: c */
    public static final int f281599c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public PropertyLocation fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        PropertyLocation.Address address = null;
        PropertyLocation.ParentRegion parentRegion = null;
        PropertyLocation.Coordinates coordinates = null;
        PropertyLocation.MultiCityRegion multiCityRegion = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                address = (PropertyLocation.Address) C46463b.m146338b(C46463b.m146340d(C71109xl.f284992a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                parentRegion = (PropertyLocation.ParentRegion) C46463b.m146338b(C46463b.m146340d(C70256am.f281452a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                coordinates = (PropertyLocation.Coordinates) C46463b.m146338b(C46463b.m146339c(C71146yl.f285108a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 3) {
                    return new PropertyLocation(address, parentRegion, coordinates, multiCityRegion);
                }
                multiCityRegion = (PropertyLocation.MultiCityRegion) C46463b.m146338b(C46463b.m146340d(C71183zl.f285254a, false, 1, null)).fromJson(reader, customScalarAdapters);
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PropertyLocation value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(PlaceTypes.ADDRESS);
        C46463b.m146338b(C46463b.m146340d(C71109xl.f284992a, false, 1, null)).toJson(writer, customScalarAdapters, value.getAddress());
        writer.mo193593r0("parentRegion");
        C46463b.m146338b(C46463b.m146340d(C70256am.f281452a, false, 1, null)).toJson(writer, customScalarAdapters, value.getParentRegion());
        writer.mo193593r0("coordinates");
        C46463b.m146338b(C46463b.m146339c(C71146yl.f285108a, true)).toJson(writer, customScalarAdapters, value.getCoordinates());
        writer.mo193593r0("multiCityRegion");
        C46463b.m146338b(C46463b.m146340d(C71183zl.f285254a, false, 1, null)).toJson(writer, customScalarAdapters, value.getMultiCityRegion());
    }
}

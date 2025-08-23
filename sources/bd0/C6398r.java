package bd0;

import bd0.TripUIFullScreenMap;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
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
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: TripUIFullScreenMapImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lbd0/r;", "Lma/a;", "Lbd0/l;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lbd0/l;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lbd0/l;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bd0.r */
/* loaded from: classes16.dex */
public final class C6398r implements InterfaceC46460a<TripUIFullScreenMap> {

    /* renamed from: a */
    @NotNull
    public static final C6398r f33321a = new C6398r();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("map", "impressionAnalytics", "cards", OTUXParamsKeys.OT_UX_CLOSE_BUTTON, "enrichedCards");

    /* renamed from: c */
    public static final int f33323c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TripUIFullScreenMap fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        TripUIFullScreenMap.Map map = null;
        TripUIFullScreenMap.ImpressionAnalytics impressionAnalytics = null;
        List list = null;
        TripUIFullScreenMap.CloseButton closeButton = null;
        List list2 = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                map = (TripUIFullScreenMap.Map) C46463b.m146339c(C6396q.f33315a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                impressionAnalytics = (TripUIFullScreenMap.ImpressionAnalytics) C46463b.m146338b(C46463b.m146339c(C6394p.f33309a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C6388m.f33284a, true))).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                closeButton = (TripUIFullScreenMap.CloseButton) C46463b.m146339c(C6390n.f33290a, true).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    break;
                }
                list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C6392o.f33296a, true))).fromJson(reader, customScalarAdapters);
            }
        }
        if (map == null) {
            C46471f.m146418a(reader, "map");
            throw new KotlinNothingValueException();
        }
        if (closeButton != null) {
            return new TripUIFullScreenMap(map, impressionAnalytics, list, closeButton, list2);
        }
        C46471f.m146418a(reader, OTUXParamsKeys.OT_UX_CLOSE_BUTTON);
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TripUIFullScreenMap value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("map");
        C46463b.m146339c(C6396q.f33315a, true).toJson(writer, customScalarAdapters, value.getMap());
        writer.mo193593r0("impressionAnalytics");
        C46463b.m146338b(C46463b.m146339c(C6394p.f33309a, true)).toJson(writer, customScalarAdapters, value.getImpressionAnalytics());
        writer.mo193593r0("cards");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C6388m.f33284a, true))).toJson(writer, customScalarAdapters, value.m27804a());
        writer.mo193593r0(OTUXParamsKeys.OT_UX_CLOSE_BUTTON);
        C46463b.m146339c(C6390n.f33290a, true).toJson(writer, customScalarAdapters, value.getCloseButton());
        writer.mo193593r0("enrichedCards");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C6392o.f33296a, true))).toJson(writer, customScalarAdapters, value.m27806c());
    }
}

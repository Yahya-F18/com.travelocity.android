package p189du;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
import java.io.IOException;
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
import p189du.CollectionOfferTileOption;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: CollectionOfferTileOptionImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ldu/c0;", "Lma/a;", "Ldu/a0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ldu/a0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ldu/a0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: du.c0 */
/* loaded from: classes14.dex */
public final class C23169c0 implements InterfaceC46460a<CollectionOfferTileOption> {

    /* renamed from: a */
    @NotNull
    public static final C23169c0 f80783a = new C23169c0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("info", "time", "badge", "origin", "destination", "stops", ImageElement.JSON_PROPERTY_ACCESSIBILITY_LABEL);

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public CollectionOfferTileOption fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        CollectionOfferTileOption.Info info = null;
        CollectionOfferTileOption.Time time = null;
        CollectionOfferTileOption.Badge badge = null;
        CollectionOfferTileOption.Origin origin = null;
        CollectionOfferTileOption.Destination destination = null;
        CollectionOfferTileOption.Stops stops = null;
        String strFromJson = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    info = (CollectionOfferTileOption.Info) C46463b.m146339c(C23177e0.f80810a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    time = (CollectionOfferTileOption.Time) C46463b.m146339c(C23189h0.f80834a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    badge = (CollectionOfferTileOption.Badge) C46463b.m146339c(C23165b0.f80759a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    origin = (CollectionOfferTileOption.Origin) C46463b.m146339c(C23181f0.f80818a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    destination = (CollectionOfferTileOption.Destination) C46463b.m146339c(C23173d0.f80791a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    stops = (CollectionOfferTileOption.Stops) C46463b.m146338b(C46463b.m146339c(C23185g0.f80826a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (info == null) {
                        C46471f.m146418a(reader, "info");
                        throw new KotlinNothingValueException();
                    }
                    if (time == null) {
                        C46471f.m146418a(reader, "time");
                        throw new KotlinNothingValueException();
                    }
                    if (badge == null) {
                        C46471f.m146418a(reader, "badge");
                        throw new KotlinNothingValueException();
                    }
                    if (origin == null) {
                        C46471f.m146418a(reader, "origin");
                        throw new KotlinNothingValueException();
                    }
                    if (destination != null) {
                        return new CollectionOfferTileOption(info, time, badge, origin, destination, stops, strFromJson);
                    }
                    C46471f.m146418a(reader, "destination");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull CollectionOfferTileOption value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("info");
        C46463b.m146339c(C23177e0.f80810a, true).toJson(writer, customScalarAdapters, value.getInfo());
        writer.mo193593r0("time");
        C46463b.m146339c(C23189h0.f80834a, true).toJson(writer, customScalarAdapters, value.getTime());
        writer.mo193593r0("badge");
        C46463b.m146339c(C23165b0.f80759a, true).toJson(writer, customScalarAdapters, value.getBadge());
        writer.mo193593r0("origin");
        C46463b.m146339c(C23181f0.f80818a, true).toJson(writer, customScalarAdapters, value.getOrigin());
        writer.mo193593r0("destination");
        C46463b.m146339c(C23173d0.f80791a, true).toJson(writer, customScalarAdapters, value.getDestination());
        writer.mo193593r0("stops");
        C46463b.m146338b(C46463b.m146339c(C23185g0.f80826a, true)).toJson(writer, customScalarAdapters, value.getStops());
        writer.mo193593r0(ImageElement.JSON_PROPERTY_ACCESSIBILITY_LABEL);
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getAccessibilityLabel());
    }
}

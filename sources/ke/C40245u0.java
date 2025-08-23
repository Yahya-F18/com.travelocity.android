package ke;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import java.util.List;
import ke.EgdsBasicMap;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.InterfaceC46460a;
import md0.on0;
import nd0.C54837x9;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: EgdsBasicMapImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lke/u0;", "Lma/a;", "Lke/n0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lke/n0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lke/n0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ke.u0 */
/* loaded from: classes12.dex */
public final class C40245u0 implements InterfaceC46460a<EgdsBasicMap> {

    /* renamed from: a */
    @NotNull
    public static final C40245u0 f156590a = new C40245u0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("center", "bounds", "zoom", PillElement.JSON_PROPERTY_LABEL, "markers", "initialViewport", "config", "centeredBoundsOptions", "tnlFields");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public EgdsBasicMap fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        EgdsBasicMap.Center center = null;
        EgdsBasicMap.Bounds bounds = null;
        Integer numFromJson = null;
        String strFromJson = null;
        List listFromJson = null;
        on0 on0Var = null;
        EgdsBasicMap.Config config = null;
        EgdsBasicMap.CenteredBoundsOptions centeredBoundsOptions = null;
        List list = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    center = (EgdsBasicMap.Center) C46463b.m146338b(C46463b.m146339c(C40216p0.f156512a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    bounds = (EgdsBasicMap.Bounds) C46463b.m146338b(C46463b.m146340d(C40210o0.f156495a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    numFromJson = C46463b.f186417k.fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    listFromJson = C46463b.m146337a(C46463b.m146339c(C40250v0.f156601a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    on0Var = (on0) C46463b.m146338b(C54837x9.f217237a).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    config = (EgdsBasicMap.Config) C46463b.m146339c(C40234s0.f156558a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    centeredBoundsOptions = (EgdsBasicMap.CenteredBoundsOptions) C46463b.m146338b(C46463b.m146340d(C40222q0.f156528a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C40127a1.f156153a, false, 1, null))).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (listFromJson == null) {
                        C46471f.m146418a(reader, "markers");
                        throw new KotlinNothingValueException();
                    }
                    if (config != null) {
                        return new EgdsBasicMap(center, bounds, numFromJson, strFromJson, listFromJson, on0Var, config, centeredBoundsOptions, list);
                    }
                    C46471f.m146418a(reader, "config");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull EgdsBasicMap value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("center");
        C46463b.m146338b(C46463b.m146339c(C40216p0.f156512a, true)).toJson(writer, customScalarAdapters, value.getCenter());
        writer.mo193593r0("bounds");
        C46463b.m146338b(C46463b.m146340d(C40210o0.f156495a, false, 1, null)).toJson(writer, customScalarAdapters, value.getBounds());
        writer.mo193593r0("zoom");
        C46463b.f186417k.toJson(writer, customScalarAdapters, value.getZoom());
        writer.mo193593r0(PillElement.JSON_PROPERTY_LABEL);
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getLabel());
        writer.mo193593r0("markers");
        C46463b.m146337a(C46463b.m146339c(C40250v0.f156601a, true)).toJson(writer, customScalarAdapters, value.m120770i());
        writer.mo193593r0("initialViewport");
        C46463b.m146338b(C54837x9.f217237a).toJson(writer, customScalarAdapters, value.getInitialViewport());
        writer.mo193593r0("config");
        C46463b.m146339c(C40234s0.f156558a, true).toJson(writer, customScalarAdapters, value.getConfig());
        writer.mo193593r0("centeredBoundsOptions");
        C46463b.m146338b(C46463b.m146340d(C40222q0.f156528a, false, 1, null)).toJson(writer, customScalarAdapters, value.getCenteredBoundsOptions());
        writer.mo193593r0("tnlFields");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C40127a1.f156153a, false, 1, null))).toJson(writer, customScalarAdapters, value.m120771j());
    }
}

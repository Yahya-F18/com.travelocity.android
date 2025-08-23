package tl;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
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
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import tl.CarDetailsMap;

/* compiled from: CarDetailsMapImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ltl/u0;", "Lma/a;", "Ltl/o0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ltl/o0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ltl/o0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tl.u0 */
/* loaded from: classes14.dex */
public final class C73144u0 implements InterfaceC46460a<CarDetailsMap> {

    /* renamed from: a */
    @NotNull
    public static final C73144u0 f295264a = new C73144u0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("title", "dialogAccessibility", "zoomLevel", "bounds", "center", OTUXParamsKeys.OT_UX_CLOSE_BUTTON, "marker", "viewInMapButton");

    /* renamed from: c */
    public static final int f295266c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public CarDetailsMap fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Integer numFromJson = null;
        String strFromJson = null;
        String strFromJson2 = null;
        CarDetailsMap.Bounds bounds = null;
        CarDetailsMap.Center center = null;
        CarDetailsMap.CloseButton closeButton = null;
        CarDetailsMap.Marker marker = null;
        CarDetailsMap.ViewInMapButton viewInMapButton = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    numFromJson = C46463b.f186408b.fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    bounds = (CarDetailsMap.Bounds) C46463b.m146339c(C73133t0.f295214a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    center = (CarDetailsMap.Center) C46463b.m146339c(C73155v0.f295369a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    closeButton = (CarDetailsMap.CloseButton) C46463b.m146339c(C73166w0.f295410a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    marker = (CarDetailsMap.Marker) C46463b.m146339c(C73177x0.f295583a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    viewInMapButton = (CarDetailsMap.ViewInMapButton) C46463b.m146339c(C73188y0.f295624a, true).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "title");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson2 == null) {
                        C46471f.m146418a(reader, "dialogAccessibility");
                        throw new KotlinNothingValueException();
                    }
                    if (numFromJson == null) {
                        C46471f.m146418a(reader, "zoomLevel");
                        throw new KotlinNothingValueException();
                    }
                    int iIntValue = numFromJson.intValue();
                    if (bounds == null) {
                        C46471f.m146418a(reader, "bounds");
                        throw new KotlinNothingValueException();
                    }
                    if (center == null) {
                        C46471f.m146418a(reader, "center");
                        throw new KotlinNothingValueException();
                    }
                    if (closeButton == null) {
                        C46471f.m146418a(reader, OTUXParamsKeys.OT_UX_CLOSE_BUTTON);
                        throw new KotlinNothingValueException();
                    }
                    if (marker == null) {
                        C46471f.m146418a(reader, "marker");
                        throw new KotlinNothingValueException();
                    }
                    if (viewInMapButton != null) {
                        return new CarDetailsMap(strFromJson, strFromJson2, iIntValue, bounds, center, closeButton, marker, viewInMapButton);
                    }
                    C46471f.m146418a(reader, "viewInMapButton");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull CarDetailsMap value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("title");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getTitle());
        writer.mo193593r0("dialogAccessibility");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getDialogAccessibility());
        writer.mo193593r0("zoomLevel");
        C46463b.f186408b.toJson(writer, customScalarAdapters, Integer.valueOf(value.getZoomLevel()));
        writer.mo193593r0("bounds");
        C46463b.m146339c(C73133t0.f295214a, true).toJson(writer, customScalarAdapters, value.getBounds());
        writer.mo193593r0("center");
        C46463b.m146339c(C73155v0.f295369a, true).toJson(writer, customScalarAdapters, value.getCenter());
        writer.mo193593r0(OTUXParamsKeys.OT_UX_CLOSE_BUTTON);
        C46463b.m146339c(C73166w0.f295410a, true).toJson(writer, customScalarAdapters, value.getCloseButton());
        writer.mo193593r0("marker");
        C46463b.m146339c(C73177x0.f295583a, true).toJson(writer, customScalarAdapters, value.getMarker());
        writer.mo193593r0("viewInMapButton");
        C46463b.m146339c(C73188y0.f295624a, true).toJson(writer, customScalarAdapters, value.getViewInMapButton());
    }
}

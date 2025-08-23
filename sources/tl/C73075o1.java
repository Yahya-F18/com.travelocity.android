package tl;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.DialogElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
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
import tl.CarMap;

/* compiled from: CarMapImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ltl/o1;", "Lma/a;", "Ltl/n1;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ltl/n1;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ltl/n1;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tl.o1 */
/* loaded from: classes14.dex */
public final class C73075o1 implements InterfaceC46460a<CarMap> {

    /* renamed from: a */
    @NotNull
    public static final C73075o1 f295018a = new C73075o1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("__typename", "center", "closeIcon", DialogElement.JSON_PROPERTY_CLOSE_ACTION, "mapButton", TextNodeElement.JSON_PROPERTY_TEXT, "title", "zoomLevel", "markers");

    /* renamed from: c */
    public static final int f295020c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public CarMap fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Integer numFromJson = null;
        String strFromJson = null;
        CarMap.Center center = null;
        CarMap.CloseIcon closeIcon = null;
        CarMap.CloseAction closeAction = null;
        CarMap.MapButton mapButton = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        List listFromJson = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    center = (CarMap.Center) C46463b.m146339c(C73087p1.f295066a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    closeIcon = (CarMap.CloseIcon) C46463b.m146339c(C73111r1.f295149a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    closeAction = (CarMap.CloseAction) C46463b.m146339c(C73099q1.f295113a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    mapButton = (CarMap.MapButton) C46463b.m146339c(C73123s1.f295184a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    strFromJson3 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    numFromJson = C46463b.f186408b.fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    listFromJson = C46463b.m146337a(C46463b.m146339c(C73134t1.f295217a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "__typename");
                        throw new KotlinNothingValueException();
                    }
                    if (center == null) {
                        C46471f.m146418a(reader, "center");
                        throw new KotlinNothingValueException();
                    }
                    if (closeIcon == null) {
                        C46471f.m146418a(reader, "closeIcon");
                        throw new KotlinNothingValueException();
                    }
                    if (closeAction == null) {
                        C46471f.m146418a(reader, DialogElement.JSON_PROPERTY_CLOSE_ACTION);
                        throw new KotlinNothingValueException();
                    }
                    if (mapButton == null) {
                        C46471f.m146418a(reader, "mapButton");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson2 == null) {
                        C46471f.m146418a(reader, TextNodeElement.JSON_PROPERTY_TEXT);
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson3 == null) {
                        C46471f.m146418a(reader, "title");
                        throw new KotlinNothingValueException();
                    }
                    if (numFromJson == null) {
                        C46471f.m146418a(reader, "zoomLevel");
                        throw new KotlinNothingValueException();
                    }
                    int iIntValue = numFromJson.intValue();
                    if (listFromJson != null) {
                        return new CarMap(strFromJson, center, closeIcon, closeAction, mapButton, strFromJson2, strFromJson3, iIntValue, listFromJson);
                    }
                    C46471f.m146418a(reader, "markers");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull CarMap value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.get__typename());
        writer.mo193593r0("center");
        C46463b.m146339c(C73087p1.f295066a, true).toJson(writer, customScalarAdapters, value.getCenter());
        writer.mo193593r0("closeIcon");
        C46463b.m146339c(C73111r1.f295149a, true).toJson(writer, customScalarAdapters, value.getCloseIcon());
        writer.mo193593r0(DialogElement.JSON_PROPERTY_CLOSE_ACTION);
        C46463b.m146339c(C73099q1.f295113a, true).toJson(writer, customScalarAdapters, value.getCloseAction());
        writer.mo193593r0("mapButton");
        C46463b.m146339c(C73123s1.f295184a, true).toJson(writer, customScalarAdapters, value.getMapButton());
        writer.mo193593r0(TextNodeElement.JSON_PROPERTY_TEXT);
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getText());
        writer.mo193593r0("title");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getTitle());
        writer.mo193593r0("zoomLevel");
        C46463b.f186408b.toJson(writer, customScalarAdapters, Integer.valueOf(value.getZoomLevel()));
        writer.mo193593r0("markers");
        C46463b.m146337a(C46463b.m146339c(C73134t1.f295217a, true)).toJson(writer, customScalarAdapters, value.m230116e());
    }
}

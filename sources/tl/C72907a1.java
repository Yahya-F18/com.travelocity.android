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
import tl.CarDetailsMapLocationCard;

/* compiled from: CarDetailsMapLocationCardImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ltl/a1;", "Lma/a;", "Ltl/z0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ltl/z0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ltl/z0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tl.a1 */
/* loaded from: classes14.dex */
public final class C72907a1 implements InterfaceC46460a<CarDetailsMapLocationCard> {

    /* renamed from: a */
    @NotNull
    public static final C72907a1 f294265a = new C72907a1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("__typename", "addressText", "locationSubInfo", "vendorName", "vendorImage", OTUXParamsKeys.OT_UX_CLOSE_BUTTON, "getDirectionButton");

    /* renamed from: c */
    public static final int f294267c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public CarDetailsMapLocationCard fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        String strFromJson2 = null;
        List list = null;
        String strFromJson3 = null;
        CarDetailsMapLocationCard.VendorImage vendorImage = null;
        CarDetailsMapLocationCard.CloseButton closeButton = null;
        CarDetailsMapLocationCard.GetDirectionButton getDirectionButton = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.f186407a)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    strFromJson3 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    vendorImage = (CarDetailsMapLocationCard.VendorImage) C46463b.m146338b(C46463b.m146339c(C72943d1.f294461a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    closeButton = (CarDetailsMapLocationCard.CloseButton) C46463b.m146339c(C72919b1.f294301a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    getDirectionButton = (CarDetailsMapLocationCard.GetDirectionButton) C46463b.m146339c(C72931c1.f294337a, true).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "__typename");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson2 == null) {
                        C46471f.m146418a(reader, "addressText");
                        throw new KotlinNothingValueException();
                    }
                    if (closeButton == null) {
                        C46471f.m146418a(reader, OTUXParamsKeys.OT_UX_CLOSE_BUTTON);
                        throw new KotlinNothingValueException();
                    }
                    if (getDirectionButton != null) {
                        return new CarDetailsMapLocationCard(strFromJson, strFromJson2, list, strFromJson3, vendorImage, closeButton, getDirectionButton);
                    }
                    C46471f.m146418a(reader, "getDirectionButton");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull CarDetailsMapLocationCard value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.get__typename());
        writer.mo193593r0("addressText");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getAddressText());
        writer.mo193593r0("locationSubInfo");
        C46463b.m146338b(C46463b.m146337a(interfaceC46460a)).toJson(writer, customScalarAdapters, value.m230765d());
        writer.mo193593r0("vendorName");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getVendorName());
        writer.mo193593r0("vendorImage");
        C46463b.m146338b(C46463b.m146339c(C72943d1.f294461a, true)).toJson(writer, customScalarAdapters, value.getVendorImage());
        writer.mo193593r0(OTUXParamsKeys.OT_UX_CLOSE_BUTTON);
        C46463b.m146339c(C72919b1.f294301a, true).toJson(writer, customScalarAdapters, value.getCloseButton());
        writer.mo193593r0("getDirectionButton");
        C46463b.m146339c(C72931c1.f294337a, true).toJson(writer, customScalarAdapters, value.getGetDirectionButton());
    }
}

package g60;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import g60.TripsUISaveCarOfferAttributes;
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

/* compiled from: TripsUISaveCarOfferAttributesImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lg60/t2;", "Lma/a;", "Lg60/m2;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lg60/m2;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lg60/m2;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: g60.t2 */
/* loaded from: classes16.dex */
public final class C29009t2 implements InterfaceC46460a<TripsUISaveCarOfferAttributes> {

    /* renamed from: a */
    @NotNull
    public static final C29009t2 f107666a = new C29009t2();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("categoryCode", "fuelAcCode", "offerToken", "searchCriteria", "transmissionDriveCode", "typeCode", "vendorCode");

    /* renamed from: c */
    public static final int f107668c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TripsUISaveCarOfferAttributes fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        TripsUISaveCarOfferAttributes.SearchCriteria searchCriteria = null;
        String strFromJson4 = null;
        String strFromJson5 = null;
        String strFromJson6 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    strFromJson3 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    searchCriteria = (TripsUISaveCarOfferAttributes.SearchCriteria) C46463b.m146339c(C29004s2.f107640a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    strFromJson4 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    strFromJson5 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    strFromJson6 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "categoryCode");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson2 == null) {
                        C46471f.m146418a(reader, "fuelAcCode");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson3 == null) {
                        C46471f.m146418a(reader, "offerToken");
                        throw new KotlinNothingValueException();
                    }
                    if (searchCriteria == null) {
                        C46471f.m146418a(reader, "searchCriteria");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson4 == null) {
                        C46471f.m146418a(reader, "transmissionDriveCode");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson5 == null) {
                        C46471f.m146418a(reader, "typeCode");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson6 != null) {
                        return new TripsUISaveCarOfferAttributes(strFromJson, strFromJson2, strFromJson3, searchCriteria, strFromJson4, strFromJson5, strFromJson6);
                    }
                    C46471f.m146418a(reader, "vendorCode");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TripsUISaveCarOfferAttributes value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("categoryCode");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getCategoryCode());
        writer.mo193593r0("fuelAcCode");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getFuelAcCode());
        writer.mo193593r0("offerToken");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getOfferToken());
        writer.mo193593r0("searchCriteria");
        C46463b.m146339c(C29004s2.f107640a, true).toJson(writer, customScalarAdapters, value.getSearchCriteria());
        writer.mo193593r0("transmissionDriveCode");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getTransmissionDriveCode());
        writer.mo193593r0("typeCode");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getTypeCode());
        writer.mo193593r0("vendorCode");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getVendorCode());
    }
}

package p707wk;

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
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import p707wk.Offers;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: OffersImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lwk/vb;", "Lma/a;", "Lwk/cb;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lwk/cb;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lwk/cb;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wk.vb */
/* loaded from: classes13.dex */
public final class C79893vb implements InterfaceC46460a<Offers> {

    /* renamed from: a */
    @NotNull
    public static final C79893vb f329784a = new C79893vb();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("bookButton", "createTripAction", "description", "elementId", "features", "heading", "selections", "priceDetails", "tripUpdateButtons");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Offers fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Offers.BookButton bookButton = null;
        Offers.CreateTripAction createTripAction = null;
        Offers.Description description = null;
        String strFromJson = null;
        Offers.Features features = null;
        String strFromJson2 = null;
        List list = null;
        Offers.PriceDetails priceDetails = null;
        Offers.TripUpdateButtons tripUpdateButtons = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    bookButton = (Offers.BookButton) C46463b.m146339c(C79660eb.f328771a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    createTripAction = (Offers.CreateTripAction) C46463b.m146340d(C79688gb.f328879a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    description = (Offers.Description) C46463b.m146338b(C46463b.m146340d(C79702hb.f328947a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    features = (Offers.Features) C46463b.m146338b(C46463b.m146340d(C79786nb.f329225a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C79647dc.f328719a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    priceDetails = (Offers.PriceDetails) C46463b.m146340d(C79945zb.f329947a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    tripUpdateButtons = (Offers.TripUpdateButtons) C46463b.m146338b(C46463b.m146339c(C79703hc.f328949a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (bookButton == null) {
                        C46471f.m146418a(reader, "bookButton");
                        throw new KotlinNothingValueException();
                    }
                    if (createTripAction == null) {
                        C46471f.m146418a(reader, "createTripAction");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "elementId");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson2 == null) {
                        C46471f.m146418a(reader, "heading");
                        throw new KotlinNothingValueException();
                    }
                    if (priceDetails != null) {
                        return new Offers(bookButton, createTripAction, description, strFromJson, features, strFromJson2, list, priceDetails, tripUpdateButtons);
                    }
                    C46471f.m146418a(reader, "priceDetails");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull Offers value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("bookButton");
        C46463b.m146339c(C79660eb.f328771a, true).toJson(writer, customScalarAdapters, value.getBookButton());
        writer.mo193593r0("createTripAction");
        C46463b.m146340d(C79688gb.f328879a, false, 1, null).toJson(writer, customScalarAdapters, value.getCreateTripAction());
        writer.mo193593r0("description");
        C46463b.m146338b(C46463b.m146340d(C79702hb.f328947a, false, 1, null)).toJson(writer, customScalarAdapters, value.getDescription());
        writer.mo193593r0("elementId");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getElementId());
        writer.mo193593r0("features");
        C46463b.m146338b(C46463b.m146340d(C79786nb.f329225a, false, 1, null)).toJson(writer, customScalarAdapters, value.getFeatures());
        writer.mo193593r0("heading");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getHeading());
        writer.mo193593r0("selections");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C79647dc.f328719a, true))).toJson(writer, customScalarAdapters, value.m251045h());
        writer.mo193593r0("priceDetails");
        C46463b.m146340d(C79945zb.f329947a, false, 1, null).toJson(writer, customScalarAdapters, value.getPriceDetails());
        writer.mo193593r0("tripUpdateButtons");
        C46463b.m146338b(C46463b.m146339c(C79703hc.f328949a, true)).toJson(writer, customScalarAdapters, value.getTripUpdateButtons());
    }
}

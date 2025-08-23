package p714wr;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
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
import p714wr.FlightsBargainFareOffer;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: FlightsBargainFareOfferImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lwr/q3;", "Lma/a;", "Lwr/l3;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lwr/l3;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lwr/l3;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wr.q3 */
/* loaded from: classes14.dex */
public final class C80595q3 implements InterfaceC46460a<FlightsBargainFareOffer> {

    /* renamed from: a */
    @NotNull
    public static final C80595q3 f333173a = new C80595q3();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("header", "description", "bargainPricingInformation", "priceDisplay", "bargainFareAccessibilityHeading", "bargainFareAccessibilityMessage", "selectOfferAction", "journeys", "flightsBargainOfferAnalytics");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public FlightsBargainFareOffer fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        FlightsBargainFareOffer.Header header = null;
        FlightsBargainFareOffer.Description description = null;
        FlightsBargainFareOffer.BargainPricingInformation bargainPricingInformation = null;
        FlightsBargainFareOffer.PriceDisplay priceDisplay = null;
        String strFromJson = null;
        String strFromJson2 = null;
        FlightsBargainFareOffer.SelectOfferAction selectOfferAction = null;
        List listFromJson = null;
        FlightsBargainFareOffer.FlightsBargainOfferAnalytics flightsBargainOfferAnalytics = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    header = (FlightsBargainFareOffer.Header) C46463b.m146340d(C80637s3.f333306a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    description = (FlightsBargainFareOffer.Description) C46463b.m146340d(C80553o3.f333025a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    bargainPricingInformation = (FlightsBargainFareOffer.BargainPricingInformation) C46463b.m146338b(C46463b.m146340d(C80532n3.f332968a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    priceDisplay = (FlightsBargainFareOffer.PriceDisplay) C46463b.m146338b(C46463b.m146339c(C80742x3.f333714a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    selectOfferAction = (FlightsBargainFareOffer.SelectOfferAction) C46463b.m146340d(C80763y3.f333778a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    listFromJson = C46463b.m146337a(C46463b.m146340d(C80679u3.f333478a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    flightsBargainOfferAnalytics = (FlightsBargainFareOffer.FlightsBargainOfferAnalytics) C46463b.m146338b(C46463b.m146340d(C80616r3.f333230a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (header == null) {
                        C46471f.m146418a(reader, "header");
                        throw new KotlinNothingValueException();
                    }
                    if (description == null) {
                        C46471f.m146418a(reader, "description");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson2 == null) {
                        C46471f.m146418a(reader, "bargainFareAccessibilityMessage");
                        throw new KotlinNothingValueException();
                    }
                    if (selectOfferAction == null) {
                        C46471f.m146418a(reader, "selectOfferAction");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson != null) {
                        return new FlightsBargainFareOffer(header, description, bargainPricingInformation, priceDisplay, strFromJson, strFromJson2, selectOfferAction, listFromJson, flightsBargainOfferAnalytics);
                    }
                    C46471f.m146418a(reader, "journeys");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull FlightsBargainFareOffer value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("header");
        C46463b.m146340d(C80637s3.f333306a, false, 1, null).toJson(writer, customScalarAdapters, value.getHeader());
        writer.mo193593r0("description");
        C46463b.m146340d(C80553o3.f333025a, false, 1, null).toJson(writer, customScalarAdapters, value.getDescription());
        writer.mo193593r0("bargainPricingInformation");
        C46463b.m146338b(C46463b.m146340d(C80532n3.f332968a, false, 1, null)).toJson(writer, customScalarAdapters, value.getBargainPricingInformation());
        writer.mo193593r0("priceDisplay");
        C46463b.m146338b(C46463b.m146339c(C80742x3.f333714a, true)).toJson(writer, customScalarAdapters, value.getPriceDisplay());
        writer.mo193593r0("bargainFareAccessibilityHeading");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getBargainFareAccessibilityHeading());
        writer.mo193593r0("bargainFareAccessibilityMessage");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getBargainFareAccessibilityMessage());
        writer.mo193593r0("selectOfferAction");
        C46463b.m146340d(C80763y3.f333778a, false, 1, null).toJson(writer, customScalarAdapters, value.getSelectOfferAction());
        writer.mo193593r0("journeys");
        C46463b.m146337a(C46463b.m146340d(C80679u3.f333478a, false, 1, null)).toJson(writer, customScalarAdapters, value.m254550g());
        writer.mo193593r0("flightsBargainOfferAnalytics");
        C46463b.m146338b(C46463b.m146340d(C80616r3.f333230a, false, 1, null)).toJson(writer, customScalarAdapters, value.getFlightsBargainOfferAnalytics());
    }
}

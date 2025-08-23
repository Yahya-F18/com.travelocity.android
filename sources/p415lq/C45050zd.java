package p415lq;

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
import p415lq.FlightsPriceSummary;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: FlightsPriceSummaryImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Llq/zd;", "Lma/a;", "Llq/hd$q;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Llq/hd$q;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Llq/hd$q;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lq.zd */
/* loaded from: classes14.dex */
public final class C45050zd implements InterfaceC46460a<FlightsPriceSummary.OnFlightsLoadedPriceSummary> {

    /* renamed from: a */
    @NotNull
    public static final C45050zd f180940a = new C45050zd();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("__typename", "title", "viewPriceSummary", "pricePresentation", "dismiss", "tripTotalDetails", "flightsAncillaryAlertDialogList", "signInMessagingCard", "bannerMessage", "breakdown", "totals", "tripTotalPriceDisplay", "disclaimers", "displayAnalytics", "responseMetric");

    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x0027. Please report as an issue. */
    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public FlightsPriceSummary.OnFlightsLoadedPriceSummary fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        FlightsPriceSummary.ResponseMetric responseMetric;
        String str;
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        String strFromJson2 = null;
        FlightsPriceSummary.ViewPriceSummary viewPriceSummary = null;
        FlightsPriceSummary.PricePresentation pricePresentation = null;
        FlightsPriceSummary.Dismiss dismiss = null;
        FlightsPriceSummary.TripTotalDetails tripTotalDetails = null;
        List list = null;
        FlightsPriceSummary.SignInMessagingCard signInMessagingCard = null;
        FlightsPriceSummary.BannerMessage bannerMessage = null;
        List listFromJson = null;
        List list2 = null;
        FlightsPriceSummary.TripTotalPriceDisplay tripTotalPriceDisplay = null;
        List listFromJson2 = null;
        List list3 = null;
        FlightsPriceSummary.ResponseMetric responseMetric2 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                case 1:
                    responseMetric = responseMetric2;
                    str = strFromJson;
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    strFromJson = str;
                    responseMetric2 = responseMetric;
                case 2:
                    str2 = strFromJson2;
                    responseMetric = responseMetric2;
                    str3 = strFromJson;
                    viewPriceSummary = (FlightsPriceSummary.ViewPriceSummary) C46463b.m146339c(C44743je.f179773a, true).fromJson(reader, customScalarAdapters);
                    strFromJson = str3;
                    strFromJson2 = str2;
                    responseMetric2 = responseMetric;
                case 3:
                    str2 = strFromJson2;
                    responseMetric = responseMetric2;
                    str3 = strFromJson;
                    pricePresentation = (FlightsPriceSummary.PricePresentation) C46463b.m146338b(C46463b.m146339c(C44564ae.f179034a, true)).fromJson(reader, customScalarAdapters);
                    strFromJson = str3;
                    strFromJson2 = str2;
                    responseMetric2 = responseMetric;
                case 4:
                    str2 = strFromJson2;
                    responseMetric = responseMetric2;
                    str3 = strFromJson;
                    dismiss = (FlightsPriceSummary.Dismiss) C46463b.m146340d(C44898rd.f180425a, false, 1, null).fromJson(reader, customScalarAdapters);
                    strFromJson = str3;
                    strFromJson2 = str2;
                    responseMetric2 = responseMetric;
                case 5:
                    str2 = strFromJson2;
                    responseMetric = responseMetric2;
                    str3 = strFromJson;
                    tripTotalDetails = (FlightsPriceSummary.TripTotalDetails) C46463b.m146340d(C44704he.f179663a, false, 1, null).fromJson(reader, customScalarAdapters);
                    strFromJson = str3;
                    strFromJson2 = str2;
                    responseMetric2 = responseMetric;
                case 6:
                    responseMetric = responseMetric2;
                    str = strFromJson;
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C45012xd.f180838a, true))).fromJson(reader, customScalarAdapters);
                    strFromJson = str;
                    responseMetric2 = responseMetric;
                case 7:
                    responseMetric = responseMetric2;
                    str = strFromJson;
                    signInMessagingCard = (FlightsPriceSummary.SignInMessagingCard) C46463b.m146338b(C46463b.m146339c(C44624de.f179329a, true)).fromJson(reader, customScalarAdapters);
                    strFromJson = str;
                    responseMetric2 = responseMetric;
                case 8:
                    responseMetric = responseMetric2;
                    str = strFromJson;
                    bannerMessage = (FlightsPriceSummary.BannerMessage) C46463b.m146338b(C46463b.m146339c(C44782ld.f179920a, true)).fromJson(reader, customScalarAdapters);
                    strFromJson = str;
                    responseMetric2 = responseMetric;
                case 9:
                    str2 = strFromJson2;
                    responseMetric = responseMetric2;
                    str3 = strFromJson;
                    listFromJson = C46463b.m146337a(C46463b.m146340d(C44822nd.f180055a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    strFromJson = str3;
                    strFromJson2 = str2;
                    responseMetric2 = responseMetric;
                case 10:
                    str2 = strFromJson2;
                    responseMetric = responseMetric2;
                    str3 = strFromJson;
                    list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C44664fe.f179487a, false, 1, null))).fromJson(reader, customScalarAdapters);
                    strFromJson = str3;
                    strFromJson2 = str2;
                    responseMetric2 = responseMetric;
                case 11:
                    responseMetric = responseMetric2;
                    str = strFromJson;
                    tripTotalPriceDisplay = (FlightsPriceSummary.TripTotalPriceDisplay) C46463b.m146338b(C46463b.m146339c(C44724ie.f179716a, true)).fromJson(reader, customScalarAdapters);
                    strFromJson = str;
                    responseMetric2 = responseMetric;
                case 12:
                    responseMetric = responseMetric2;
                    listFromJson2 = C46463b.m146337a(C46463b.f186407a).fromJson(reader, customScalarAdapters);
                    responseMetric2 = responseMetric;
                case 13:
                    responseMetric = responseMetric2;
                    str = strFromJson;
                    list3 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C44917sd.f180485a, true))).fromJson(reader, customScalarAdapters);
                    strFromJson = str;
                    responseMetric2 = responseMetric;
                case 14:
                    strFromJson = strFromJson;
                    strFromJson2 = strFromJson2;
                    responseMetric2 = (FlightsPriceSummary.ResponseMetric) C46463b.m146338b(C46463b.m146340d(C44604ce.f179267a, false, 1, null)).fromJson(reader, customScalarAdapters);
            }
            if (strFromJson == null) {
                C46471f.m146418a(reader, "__typename");
                throw new KotlinNothingValueException();
            }
            if (strFromJson2 == null) {
                C46471f.m146418a(reader, "title");
                throw new KotlinNothingValueException();
            }
            if (viewPriceSummary == null) {
                C46471f.m146418a(reader, "viewPriceSummary");
                throw new KotlinNothingValueException();
            }
            if (dismiss == null) {
                C46471f.m146418a(reader, "dismiss");
                throw new KotlinNothingValueException();
            }
            if (tripTotalDetails == null) {
                C46471f.m146418a(reader, "tripTotalDetails");
                throw new KotlinNothingValueException();
            }
            if (listFromJson == null) {
                C46471f.m146418a(reader, "breakdown");
                throw new KotlinNothingValueException();
            }
            if (listFromJson2 != null) {
                return new FlightsPriceSummary.OnFlightsLoadedPriceSummary(strFromJson, strFromJson2, viewPriceSummary, pricePresentation, dismiss, tripTotalDetails, list, signInMessagingCard, bannerMessage, listFromJson, list2, tripTotalPriceDisplay, listFromJson2, list3, responseMetric2);
            }
            C46471f.m146418a(reader, "disclaimers");
            throw new KotlinNothingValueException();
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull FlightsPriceSummary.OnFlightsLoadedPriceSummary value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.get__typename());
        writer.mo193593r0("title");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getTitle());
        writer.mo193593r0("viewPriceSummary");
        C46463b.m146339c(C44743je.f179773a, true).toJson(writer, customScalarAdapters, value.getViewPriceSummary());
        writer.mo193593r0("pricePresentation");
        C46463b.m146338b(C46463b.m146339c(C44564ae.f179034a, true)).toJson(writer, customScalarAdapters, value.getPricePresentation());
        writer.mo193593r0("dismiss");
        C46463b.m146340d(C44898rd.f180425a, false, 1, null).toJson(writer, customScalarAdapters, value.getDismiss());
        writer.mo193593r0("tripTotalDetails");
        C46463b.m146340d(C44704he.f179663a, false, 1, null).toJson(writer, customScalarAdapters, value.getTripTotalDetails());
        writer.mo193593r0("flightsAncillaryAlertDialogList");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C45012xd.f180838a, true))).toJson(writer, customScalarAdapters, value.m140863f());
        writer.mo193593r0("signInMessagingCard");
        C46463b.m146338b(C46463b.m146339c(C44624de.f179329a, true)).toJson(writer, customScalarAdapters, value.getSignInMessagingCard());
        writer.mo193593r0("bannerMessage");
        C46463b.m146338b(C46463b.m146339c(C44782ld.f179920a, true)).toJson(writer, customScalarAdapters, value.getBannerMessage());
        writer.mo193593r0("breakdown");
        C46463b.m146337a(C46463b.m146340d(C44822nd.f180055a, false, 1, null)).toJson(writer, customScalarAdapters, value.m140859b());
        writer.mo193593r0("totals");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C44664fe.f179487a, false, 1, null))).toJson(writer, customScalarAdapters, value.m140868k());
        writer.mo193593r0("tripTotalPriceDisplay");
        C46463b.m146338b(C46463b.m146339c(C44724ie.f179716a, true)).toJson(writer, customScalarAdapters, value.getTripTotalPriceDisplay());
        writer.mo193593r0("disclaimers");
        C46463b.m146337a(interfaceC46460a).toJson(writer, customScalarAdapters, value.m140860c());
        writer.mo193593r0("displayAnalytics");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C44917sd.f180485a, true))).toJson(writer, customScalarAdapters, value.m140862e());
        writer.mo193593r0("responseMetric");
        C46463b.m146338b(C46463b.m146340d(C44604ce.f179267a, false, 1, null)).toJson(writer, customScalarAdapters, value.getResponseMetric());
    }
}

package p185dq;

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
import nd0.C54840xc;
import org.jetbrains.annotations.NotNull;
import p185dq.FlightDetailPriceSummary;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: FlightDetailPriceSummaryImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ldq/p;", "Lma/a;", "Ldq/i;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ldq/i;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ldq/i;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dq.p */
/* loaded from: classes14.dex */
public final class C22931p implements InterfaceC46460a<FlightDetailPriceSummary> {

    /* renamed from: a */
    @NotNull
    public static final C22931p f79449a = new C22931p();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("title", "viewPriceSummary", "displayAnalytics", "selectedAncillaries", "pricePresentation", "disclaimers", "dismiss", "tripTotalLabel", "tripTotalDetails", "tripTotalPriceDisplay", "stepperDialog", "signInMessagingCard", "stackedFooter", "stepperAction", "bannerMessage", "breakdown", "buttonAction", "responseMetric");

    /* renamed from: c */
    public static final int f79451c = 8;

    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x002d. Please report as an issue. */
    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public FlightDetailPriceSummary fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        FlightDetailPriceSummary.ResponseMetric responseMetric;
        String str;
        FlightDetailPriceSummary.ViewPriceSummary viewPriceSummary;
        String str2;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        FlightDetailPriceSummary.ViewPriceSummary viewPriceSummary2 = null;
        List list = null;
        List list2 = null;
        FlightDetailPriceSummary.PricePresentation pricePresentation = null;
        List listFromJson = null;
        FlightDetailPriceSummary.Dismiss dismiss = null;
        String strFromJson2 = null;
        FlightDetailPriceSummary.TripTotalDetails tripTotalDetails = null;
        FlightDetailPriceSummary.TripTotalPriceDisplay tripTotalPriceDisplay = null;
        FlightDetailPriceSummary.StepperDialog stepperDialog = null;
        FlightDetailPriceSummary.SignInMessagingCard signInMessagingCard = null;
        FlightDetailPriceSummary.StackedFooter stackedFooter = null;
        FlightDetailPriceSummary.StepperAction stepperAction = null;
        FlightDetailPriceSummary.BannerMessage bannerMessage = null;
        List listFromJson2 = null;
        FlightDetailPriceSummary.ButtonAction buttonAction = null;
        FlightDetailPriceSummary.ResponseMetric responseMetric2 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                case 1:
                    responseMetric = responseMetric2;
                    str = strFromJson;
                    viewPriceSummary2 = (FlightDetailPriceSummary.ViewPriceSummary) C46463b.m146339c(C22898a0.f79270a, true).fromJson(reader, customScalarAdapters);
                    strFromJson = str;
                    responseMetric2 = responseMetric;
                case 2:
                    viewPriceSummary = viewPriceSummary2;
                    responseMetric = responseMetric2;
                    str2 = strFromJson;
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C22929o.f79443a, true))).fromJson(reader, customScalarAdapters);
                    strFromJson = str2;
                    viewPriceSummary2 = viewPriceSummary;
                    responseMetric2 = responseMetric;
                case 3:
                    responseMetric = responseMetric2;
                    str = strFromJson;
                    list2 = (List) C46463b.m146338b(C46463b.m146337a(C54840xc.f217240a)).fromJson(reader, customScalarAdapters);
                    strFromJson = str;
                    responseMetric2 = responseMetric;
                case 4:
                    viewPriceSummary = viewPriceSummary2;
                    responseMetric = responseMetric2;
                    str2 = strFromJson;
                    pricePresentation = (FlightDetailPriceSummary.PricePresentation) C46463b.m146338b(C46463b.m146339c(C22935r.f79464a, true)).fromJson(reader, customScalarAdapters);
                    strFromJson = str2;
                    viewPriceSummary2 = viewPriceSummary;
                    responseMetric2 = responseMetric;
                case 5:
                    responseMetric = responseMetric2;
                    str = strFromJson;
                    listFromJson = C46463b.m146337a(C46463b.f186407a).fromJson(reader, customScalarAdapters);
                    strFromJson = str;
                    responseMetric2 = responseMetric;
                case 6:
                    viewPriceSummary = viewPriceSummary2;
                    responseMetric = responseMetric2;
                    str2 = strFromJson;
                    dismiss = (FlightDetailPriceSummary.Dismiss) C46463b.m146340d(C22927n.f79437a, false, 1, null).fromJson(reader, customScalarAdapters);
                    strFromJson = str2;
                    viewPriceSummary2 = viewPriceSummary;
                    responseMetric2 = responseMetric;
                case 7:
                    responseMetric = responseMetric2;
                    str = strFromJson;
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    strFromJson = str;
                    responseMetric2 = responseMetric;
                case 8:
                    viewPriceSummary = viewPriceSummary2;
                    responseMetric = responseMetric2;
                    str2 = strFromJson;
                    tripTotalDetails = (FlightDetailPriceSummary.TripTotalDetails) C46463b.m146340d(C22949y.f79510a, false, 1, null).fromJson(reader, customScalarAdapters);
                    strFromJson = str2;
                    viewPriceSummary2 = viewPriceSummary;
                    responseMetric2 = responseMetric;
                case 9:
                    responseMetric = responseMetric2;
                    str = strFromJson;
                    tripTotalPriceDisplay = (FlightDetailPriceSummary.TripTotalPriceDisplay) C46463b.m146338b(C46463b.m146339c(C22951z.f79516a, true)).fromJson(reader, customScalarAdapters);
                    strFromJson = str;
                    responseMetric2 = responseMetric;
                case 10:
                    responseMetric = responseMetric2;
                    str = strFromJson;
                    stepperDialog = (FlightDetailPriceSummary.StepperDialog) C46463b.m146338b(C46463b.m146339c(C22945w.f79494a, true)).fromJson(reader, customScalarAdapters);
                    strFromJson = str;
                    responseMetric2 = responseMetric;
                case 11:
                    responseMetric = responseMetric2;
                    str = strFromJson;
                    signInMessagingCard = (FlightDetailPriceSummary.SignInMessagingCard) C46463b.m146338b(C46463b.m146339c(C22939t.f79476a, true)).fromJson(reader, customScalarAdapters);
                    strFromJson = str;
                    responseMetric2 = responseMetric;
                case 12:
                    responseMetric = responseMetric2;
                    str = strFromJson;
                    stackedFooter = (FlightDetailPriceSummary.StackedFooter) C46463b.m146338b(C46463b.m146339c(C22941u.f79482a, true)).fromJson(reader, customScalarAdapters);
                    strFromJson = str;
                    responseMetric2 = responseMetric;
                case 13:
                    responseMetric = responseMetric2;
                    str = strFromJson;
                    stepperAction = (FlightDetailPriceSummary.StepperAction) C46463b.m146338b(C46463b.m146339c(C22943v.f79488a, true)).fromJson(reader, customScalarAdapters);
                    strFromJson = str;
                    responseMetric2 = responseMetric;
                case 14:
                    responseMetric = responseMetric2;
                    str = strFromJson;
                    bannerMessage = (FlightDetailPriceSummary.BannerMessage) C46463b.m146338b(C46463b.m146339c(C22921k.f79419a, true)).fromJson(reader, customScalarAdapters);
                    strFromJson = str;
                    responseMetric2 = responseMetric;
                case 15:
                    responseMetric = responseMetric2;
                    str = strFromJson;
                    listFromJson2 = C46463b.m146337a(C46463b.m146339c(C22923l.f79425a, true)).fromJson(reader, customScalarAdapters);
                    strFromJson = str;
                    responseMetric2 = responseMetric;
                case 16:
                    responseMetric = responseMetric2;
                    str = strFromJson;
                    buttonAction = (FlightDetailPriceSummary.ButtonAction) C46463b.m146339c(C22925m.f79431a, true).fromJson(reader, customScalarAdapters);
                    strFromJson = str;
                    responseMetric2 = responseMetric;
                case 17:
                    strFromJson = strFromJson;
                    viewPriceSummary2 = viewPriceSummary2;
                    responseMetric2 = (FlightDetailPriceSummary.ResponseMetric) C46463b.m146338b(C46463b.m146340d(C22937s.f79470a, false, 1, null)).fromJson(reader, customScalarAdapters);
            }
            if (strFromJson == null) {
                C46471f.m146418a(reader, "title");
                throw new KotlinNothingValueException();
            }
            if (viewPriceSummary2 == null) {
                C46471f.m146418a(reader, "viewPriceSummary");
                throw new KotlinNothingValueException();
            }
            if (listFromJson == null) {
                C46471f.m146418a(reader, "disclaimers");
                throw new KotlinNothingValueException();
            }
            if (dismiss == null) {
                C46471f.m146418a(reader, "dismiss");
                throw new KotlinNothingValueException();
            }
            if (strFromJson2 == null) {
                C46471f.m146418a(reader, "tripTotalLabel");
                throw new KotlinNothingValueException();
            }
            if (tripTotalDetails == null) {
                C46471f.m146418a(reader, "tripTotalDetails");
                throw new KotlinNothingValueException();
            }
            if (listFromJson2 == null) {
                C46471f.m146418a(reader, "breakdown");
                throw new KotlinNothingValueException();
            }
            if (buttonAction != null) {
                return new FlightDetailPriceSummary(strFromJson, viewPriceSummary2, list, list2, pricePresentation, listFromJson, dismiss, strFromJson2, tripTotalDetails, tripTotalPriceDisplay, stepperDialog, signInMessagingCard, stackedFooter, stepperAction, bannerMessage, listFromJson2, buttonAction, responseMetric2);
            }
            C46471f.m146418a(reader, "buttonAction");
            throw new KotlinNothingValueException();
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull FlightDetailPriceSummary value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("title");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getTitle());
        writer.mo193593r0("viewPriceSummary");
        C46463b.m146339c(C22898a0.f79270a, true).toJson(writer, customScalarAdapters, value.getViewPriceSummary());
        writer.mo193593r0("displayAnalytics");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C22929o.f79443a, true))).toJson(writer, customScalarAdapters, value.m67148f());
        writer.mo193593r0("selectedAncillaries");
        C46463b.m146338b(C46463b.m146337a(C54840xc.f217240a)).toJson(writer, customScalarAdapters, value.m67151i());
        writer.mo193593r0("pricePresentation");
        C46463b.m146338b(C46463b.m146339c(C22935r.f79464a, true)).toJson(writer, customScalarAdapters, value.getPricePresentation());
        writer.mo193593r0("disclaimers");
        C46463b.m146337a(interfaceC46460a).toJson(writer, customScalarAdapters, value.m67146d());
        writer.mo193593r0("dismiss");
        C46463b.m146340d(C22927n.f79437a, false, 1, null).toJson(writer, customScalarAdapters, value.getDismiss());
        writer.mo193593r0("tripTotalLabel");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getTripTotalLabel());
        writer.mo193593r0("tripTotalDetails");
        C46463b.m146340d(C22949y.f79510a, false, 1, null).toJson(writer, customScalarAdapters, value.getTripTotalDetails());
        writer.mo193593r0("tripTotalPriceDisplay");
        C46463b.m146338b(C46463b.m146339c(C22951z.f79516a, true)).toJson(writer, customScalarAdapters, value.getTripTotalPriceDisplay());
        writer.mo193593r0("stepperDialog");
        C46463b.m146338b(C46463b.m146339c(C22945w.f79494a, true)).toJson(writer, customScalarAdapters, value.getStepperDialog());
        writer.mo193593r0("signInMessagingCard");
        C46463b.m146338b(C46463b.m146339c(C22939t.f79476a, true)).toJson(writer, customScalarAdapters, value.getSignInMessagingCard());
        writer.mo193593r0("stackedFooter");
        C46463b.m146338b(C46463b.m146339c(C22941u.f79482a, true)).toJson(writer, customScalarAdapters, value.getStackedFooter());
        writer.mo193593r0("stepperAction");
        C46463b.m146338b(C46463b.m146339c(C22943v.f79488a, true)).toJson(writer, customScalarAdapters, value.getStepperAction());
        writer.mo193593r0("bannerMessage");
        C46463b.m146338b(C46463b.m146339c(C22921k.f79419a, true)).toJson(writer, customScalarAdapters, value.getBannerMessage());
        writer.mo193593r0("breakdown");
        C46463b.m146337a(C46463b.m146339c(C22923l.f79425a, true)).toJson(writer, customScalarAdapters, value.m67144b());
        writer.mo193593r0("buttonAction");
        C46463b.m146339c(C22925m.f79431a, true).toJson(writer, customScalarAdapters, value.getButtonAction());
        writer.mo193593r0("responseMetric");
        C46463b.m146338b(C46463b.m146340d(C22937s.f79470a, false, 1, null)).toJson(writer, customScalarAdapters, value.getResponseMetric());
    }
}

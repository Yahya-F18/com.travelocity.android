package p356jr;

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
import p356jr.FlightsPostPriceSummary;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: FlightsPostPriceSummaryImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ljr/y1;", "Lma/a;", "Ljr/h1;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ljr/h1;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ljr/h1;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jr.y1 */
/* loaded from: classes14.dex */
public final class C37903y1 implements InterfaceC46460a<FlightsPostPriceSummary> {

    /* renamed from: a */
    @NotNull
    public static final C37903y1 f145711a = new C37903y1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("title", "viewPriceSummary", "displayAnalytics", "selectedAncillaries", "pricePresentation", "dismiss", "tripTotalDetails", "flightsAncillaryAlertDialogList", "signInMessagingCard", "bannerMessage", "breakdown", "totals", "buttonAction");

    /* renamed from: c */
    public static final int f145713c = 8;

    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x0023. Please report as an issue. */
    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public FlightsPostPriceSummary fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        FlightsPostPriceSummary.ButtonAction buttonAction;
        String str;
        FlightsPostPriceSummary.ViewPriceSummary viewPriceSummary;
        String str2;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        FlightsPostPriceSummary.ViewPriceSummary viewPriceSummary2 = null;
        List list = null;
        List list2 = null;
        FlightsPostPriceSummary.PricePresentation pricePresentation = null;
        FlightsPostPriceSummary.Dismiss dismiss = null;
        FlightsPostPriceSummary.TripTotalDetails tripTotalDetails = null;
        List list3 = null;
        FlightsPostPriceSummary.SignInMessagingCard signInMessagingCard = null;
        FlightsPostPriceSummary.BannerMessage bannerMessage = null;
        List listFromJson = null;
        List list4 = null;
        FlightsPostPriceSummary.ButtonAction buttonAction2 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                case 1:
                    buttonAction = buttonAction2;
                    str = strFromJson;
                    viewPriceSummary2 = (FlightsPostPriceSummary.ViewPriceSummary) C46463b.m146339c(C37846h2.f145494a, true).fromJson(reader, customScalarAdapters);
                    strFromJson = str;
                    buttonAction2 = buttonAction;
                case 2:
                    viewPriceSummary = viewPriceSummary2;
                    buttonAction = buttonAction2;
                    str2 = strFromJson;
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C37885s1.f145653a, true))).fromJson(reader, customScalarAdapters);
                    strFromJson = str2;
                    viewPriceSummary2 = viewPriceSummary;
                    buttonAction2 = buttonAction;
                case 3:
                    buttonAction = buttonAction2;
                    str = strFromJson;
                    list2 = (List) C46463b.m146338b(C46463b.m146337a(C54840xc.f217240a)).fromJson(reader, customScalarAdapters);
                    strFromJson = str;
                    buttonAction2 = buttonAction;
                case 4:
                    viewPriceSummary = viewPriceSummary2;
                    buttonAction = buttonAction2;
                    str2 = strFromJson;
                    pricePresentation = (FlightsPostPriceSummary.PricePresentation) C46463b.m146338b(C46463b.m146339c(C37906z1.f145720a, true)).fromJson(reader, customScalarAdapters);
                    strFromJson = str2;
                    viewPriceSummary2 = viewPriceSummary;
                    buttonAction2 = buttonAction;
                case 5:
                    viewPriceSummary = viewPriceSummary2;
                    buttonAction = buttonAction2;
                    str2 = strFromJson;
                    dismiss = (FlightsPostPriceSummary.Dismiss) C46463b.m146340d(C37882r1.f145644a, false, 1, null).fromJson(reader, customScalarAdapters);
                    strFromJson = str2;
                    viewPriceSummary2 = viewPriceSummary;
                    buttonAction2 = buttonAction;
                case 6:
                    viewPriceSummary = viewPriceSummary2;
                    buttonAction = buttonAction2;
                    str2 = strFromJson;
                    tripTotalDetails = (FlightsPostPriceSummary.TripTotalDetails) C46463b.m146340d(C37842g2.f145419a, false, 1, null).fromJson(reader, customScalarAdapters);
                    strFromJson = str2;
                    viewPriceSummary2 = viewPriceSummary;
                    buttonAction2 = buttonAction;
                case 7:
                    buttonAction = buttonAction2;
                    str = strFromJson;
                    list3 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C37900x1.f145702a, true))).fromJson(reader, customScalarAdapters);
                    strFromJson = str;
                    buttonAction2 = buttonAction;
                case 8:
                    buttonAction = buttonAction2;
                    str = strFromJson;
                    signInMessagingCard = (FlightsPostPriceSummary.SignInMessagingCard) C46463b.m146338b(C46463b.m146339c(C37822b2.f145330a, true)).fromJson(reader, customScalarAdapters);
                    strFromJson = str;
                    buttonAction2 = buttonAction;
                case 9:
                    buttonAction = buttonAction2;
                    str = strFromJson;
                    bannerMessage = (FlightsPostPriceSummary.BannerMessage) C46463b.m146338b(C46463b.m146339c(C37861l1.f145558a, true)).fromJson(reader, customScalarAdapters);
                    strFromJson = str;
                    buttonAction2 = buttonAction;
                case 10:
                    viewPriceSummary = viewPriceSummary2;
                    buttonAction = buttonAction2;
                    str2 = strFromJson;
                    listFromJson = C46463b.m146337a(C46463b.m146340d(C37869n1.f145582a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    strFromJson = str2;
                    viewPriceSummary2 = viewPriceSummary;
                    buttonAction2 = buttonAction;
                case 11:
                    viewPriceSummary = viewPriceSummary2;
                    buttonAction = buttonAction2;
                    str2 = strFromJson;
                    list4 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C37834e2.f145373a, false, 1, null))).fromJson(reader, customScalarAdapters);
                    strFromJson = str2;
                    viewPriceSummary2 = viewPriceSummary;
                    buttonAction2 = buttonAction;
                case 12:
                    strFromJson = strFromJson;
                    viewPriceSummary2 = viewPriceSummary2;
                    buttonAction2 = (FlightsPostPriceSummary.ButtonAction) C46463b.m146340d(C37873o1.f145595a, false, 1, null).fromJson(reader, customScalarAdapters);
            }
            if (strFromJson == null) {
                C46471f.m146418a(reader, "title");
                throw new KotlinNothingValueException();
            }
            if (viewPriceSummary2 == null) {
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
            if (buttonAction2 != null) {
                return new FlightsPostPriceSummary(strFromJson, viewPriceSummary2, list, list2, pricePresentation, dismiss, tripTotalDetails, list3, signInMessagingCard, bannerMessage, listFromJson, list4, buttonAction2);
            }
            C46471f.m146418a(reader, "buttonAction");
            throw new KotlinNothingValueException();
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull FlightsPostPriceSummary value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("title");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getTitle());
        writer.mo193593r0("viewPriceSummary");
        C46463b.m146339c(C37846h2.f145494a, true).toJson(writer, customScalarAdapters, value.getViewPriceSummary());
        writer.mo193593r0("displayAnalytics");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C37885s1.f145653a, true))).toJson(writer, customScalarAdapters, value.m113345e());
        writer.mo193593r0("selectedAncillaries");
        C46463b.m146338b(C46463b.m146337a(C54840xc.f217240a)).toJson(writer, customScalarAdapters, value.m113348h());
        writer.mo193593r0("pricePresentation");
        C46463b.m146338b(C46463b.m146339c(C37906z1.f145720a, true)).toJson(writer, customScalarAdapters, value.getPricePresentation());
        writer.mo193593r0("dismiss");
        C46463b.m146340d(C37882r1.f145644a, false, 1, null).toJson(writer, customScalarAdapters, value.getDismiss());
        writer.mo193593r0("tripTotalDetails");
        C46463b.m146340d(C37842g2.f145419a, false, 1, null).toJson(writer, customScalarAdapters, value.getTripTotalDetails());
        writer.mo193593r0("flightsAncillaryAlertDialogList");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C37900x1.f145702a, true))).toJson(writer, customScalarAdapters, value.m113346f());
        writer.mo193593r0("signInMessagingCard");
        C46463b.m146338b(C46463b.m146339c(C37822b2.f145330a, true)).toJson(writer, customScalarAdapters, value.getSignInMessagingCard());
        writer.mo193593r0("bannerMessage");
        C46463b.m146338b(C46463b.m146339c(C37861l1.f145558a, true)).toJson(writer, customScalarAdapters, value.getBannerMessage());
        writer.mo193593r0("breakdown");
        C46463b.m146337a(C46463b.m146340d(C37869n1.f145582a, false, 1, null)).toJson(writer, customScalarAdapters, value.m113342b());
        writer.mo193593r0("totals");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C37834e2.f145373a, false, 1, null))).toJson(writer, customScalarAdapters, value.m113351k());
        writer.mo193593r0("buttonAction");
        C46463b.m146340d(C37873o1.f145595a, false, 1, null).toJson(writer, customScalarAdapters, value.getButtonAction());
    }
}

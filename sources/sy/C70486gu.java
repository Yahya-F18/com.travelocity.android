package sy;

import com.expedia.bookings.utils.Constants;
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
import ma.C46496r0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import sy.RatePlan;

/* compiled from: RatePlanImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lsy/gu;", "Lma/a;", "Lsy/qt;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lsy/qt;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lsy/qt;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sy.gu */
/* loaded from: classes15.dex */
public final class C70486gu implements InterfaceC46460a<RatePlan> {

    /* renamed from: a */
    @NotNull
    public static final C70486gu f282340a = new C70486gu();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("__typename", "id", "name", "description", "badge", Constants.HOTEL_FILTER_AMENITIES_KEY, "clientSideAnalytics", "highlightedMessages", "priceDetails", "standardBadge", "confidenceMessage", "loyaltyMessage", "loyaltyMessages", "paymentPolicy", "paymentReassuranceMessage", "offerNotifications", "reserveCallToAction", "etpDialogTopMessage", "etpPresentedEvent", "shoppingButton");

    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x0031. Please report as an issue. */
    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public RatePlan fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        String strFromJson4 = null;
        RatePlan.Badge badge = null;
        List list = null;
        RatePlan.ClientSideAnalytics clientSideAnalytics = null;
        List list2 = null;
        List listFromJson = null;
        RatePlan.StandardBadge standardBadge = null;
        String strFromJson5 = null;
        RatePlan.LoyaltyMessage loyaltyMessage = null;
        RatePlan.LoyaltyMessages loyaltyMessages = null;
        List listFromJson2 = null;
        RatePlan.PaymentReassuranceMessage1 paymentReassuranceMessage1 = null;
        RatePlan.OfferNotifications offerNotifications = null;
        RatePlan.ReserveCallToAction reserveCallToAction = null;
        RatePlan.EtpDialogTopMessage etpDialogTopMessage = null;
        RatePlan.EtpPresentedEvent etpPresentedEvent = null;
        RatePlan.ShoppingButton shoppingButton = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    str = strFromJson2;
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    strFromJson2 = str;
                case 1:
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                case 2:
                    str = strFromJson2;
                    strFromJson3 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    strFromJson2 = str;
                case 3:
                    str = strFromJson2;
                    strFromJson4 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    strFromJson2 = str;
                case 4:
                    str = strFromJson2;
                    badge = (RatePlan.Badge) C46463b.m146338b(C46463b.m146339c(C70932st.f284401a, true)).fromJson(reader, customScalarAdapters);
                    strFromJson2 = str;
                case 5:
                    str2 = strFromJson;
                    str = strFromJson2;
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C70895rt.f284279a, false, 1, null))).fromJson(reader, customScalarAdapters);
                    strFromJson = str2;
                    strFromJson2 = str;
                case 6:
                    clientSideAnalytics = (RatePlan.ClientSideAnalytics) C46463b.m146338b(C46463b.m146339c(C70969tt.f284528a, true)).fromJson(reader, customScalarAdapters);
                case 7:
                    list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C71117xt.f285009a, true))).fromJson(reader, customScalarAdapters);
                case 8:
                    listFromJson = C46463b.m146337a(C46463b.m146339c(C70449fu.f282176a, true)).fromJson(reader, customScalarAdapters);
                case 9:
                    str2 = strFromJson;
                    str = strFromJson2;
                    standardBadge = (RatePlan.StandardBadge) C46463b.m146338b(C46463b.m146340d(C70637ku.f283050a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    strFromJson = str2;
                    strFromJson2 = str;
                case 10:
                    strFromJson5 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                case 11:
                    loyaltyMessage = (RatePlan.LoyaltyMessage) C46463b.m146338b(C46463b.m146339c(C71191zt.f285283a, true)).fromJson(reader, customScalarAdapters);
                case 12:
                    loyaltyMessages = (RatePlan.LoyaltyMessages) C46463b.m146338b(C46463b.m146339c(C70264au.f281471a, true)).fromJson(reader, customScalarAdapters);
                case 13:
                    str2 = strFromJson;
                    str = strFromJson2;
                    listFromJson2 = C46463b.m146337a(C46463b.m146340d(C70338cu.f281792a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    strFromJson = str2;
                    strFromJson2 = str;
                case 14:
                    paymentReassuranceMessage1 = (RatePlan.PaymentReassuranceMessage1) C46463b.m146338b(C46463b.m146339c(C70374du.f281935a, true)).fromJson(reader, customScalarAdapters);
                case 15:
                    offerNotifications = (RatePlan.OfferNotifications) C46463b.m146338b(C46463b.m146339c(C70302bu.f281616a, true)).fromJson(reader, customScalarAdapters);
                case 16:
                    reserveCallToAction = (RatePlan.ReserveCallToAction) C46463b.m146338b(C46463b.m146339c(C70528hu.f282511a, true)).fromJson(reader, customScalarAdapters);
                case 17:
                    str2 = strFromJson;
                    str = strFromJson2;
                    etpDialogTopMessage = (RatePlan.EtpDialogTopMessage) C46463b.m146338b(C46463b.m146340d(C71043vt.f284766a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    strFromJson = str2;
                    strFromJson2 = str;
                case 18:
                    str2 = strFromJson;
                    str = strFromJson2;
                    etpPresentedEvent = (RatePlan.EtpPresentedEvent) C46463b.m146338b(C46463b.m146340d(C71080wt.f284898a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    strFromJson = str2;
                    strFromJson2 = str;
                case 19:
                    shoppingButton = (RatePlan.ShoppingButton) C46463b.m146338b(C46463b.m146339c(C70563iu.f282695a, true)).fromJson(reader, customScalarAdapters);
            }
            reader.rewind();
            FreeCancellation freeCancellationFromJson = C70459g3.f282232a.fromJson(reader, customScalarAdapters);
            if (strFromJson == null) {
                C46471f.m146418a(reader, "__typename");
                throw new KotlinNothingValueException();
            }
            if (strFromJson2 == null) {
                C46471f.m146418a(reader, "id");
                throw new KotlinNothingValueException();
            }
            if (listFromJson == null) {
                C46471f.m146418a(reader, "priceDetails");
                throw new KotlinNothingValueException();
            }
            if (listFromJson2 != null) {
                return new RatePlan(strFromJson, strFromJson2, strFromJson3, strFromJson4, badge, list, clientSideAnalytics, list2, listFromJson, standardBadge, strFromJson5, loyaltyMessage, loyaltyMessages, listFromJson2, paymentReassuranceMessage1, offerNotifications, reserveCallToAction, etpDialogTopMessage, etpPresentedEvent, shoppingButton, freeCancellationFromJson);
            }
            C46471f.m146418a(reader, "paymentPolicy");
            throw new KotlinNothingValueException();
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull RatePlan value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.get__typename());
        writer.mo193593r0("id");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getId());
        writer.mo193593r0("name");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getName());
        writer.mo193593r0("description");
        c46496r0.toJson(writer, customScalarAdapters, value.getDescription());
        writer.mo193593r0("badge");
        C46463b.m146338b(C46463b.m146339c(C70932st.f284401a, true)).toJson(writer, customScalarAdapters, value.getBadge());
        writer.mo193593r0(Constants.HOTEL_FILTER_AMENITIES_KEY);
        C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C70895rt.f284279a, false, 1, null))).toJson(writer, customScalarAdapters, value.m221632a());
        writer.mo193593r0("clientSideAnalytics");
        C46463b.m146338b(C46463b.m146339c(C70969tt.f284528a, true)).toJson(writer, customScalarAdapters, value.getClientSideAnalytics());
        writer.mo193593r0("highlightedMessages");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C71117xt.f285009a, true))).toJson(writer, customScalarAdapters, value.m221640i());
        writer.mo193593r0("priceDetails");
        C46463b.m146337a(C46463b.m146339c(C70449fu.f282176a, true)).toJson(writer, customScalarAdapters, value.m221648q());
        writer.mo193593r0("standardBadge");
        C46463b.m146338b(C46463b.m146340d(C70637ku.f283050a, false, 1, null)).toJson(writer, customScalarAdapters, value.getStandardBadge());
        writer.mo193593r0("confidenceMessage");
        c46496r0.toJson(writer, customScalarAdapters, value.getConfidenceMessage());
        writer.mo193593r0("loyaltyMessage");
        C46463b.m146338b(C46463b.m146339c(C71191zt.f285283a, true)).toJson(writer, customScalarAdapters, value.getLoyaltyMessage());
        writer.mo193593r0("loyaltyMessages");
        C46463b.m146338b(C46463b.m146339c(C70264au.f281471a, true)).toJson(writer, customScalarAdapters, value.getLoyaltyMessages());
        writer.mo193593r0("paymentPolicy");
        C46463b.m146337a(C46463b.m146340d(C70338cu.f281792a, false, 1, null)).toJson(writer, customScalarAdapters, value.m221646o());
        writer.mo193593r0("paymentReassuranceMessage");
        C46463b.m146338b(C46463b.m146339c(C70374du.f281935a, true)).toJson(writer, customScalarAdapters, value.getPaymentReassuranceMessage());
        writer.mo193593r0("offerNotifications");
        C46463b.m146338b(C46463b.m146339c(C70302bu.f281616a, true)).toJson(writer, customScalarAdapters, value.getOfferNotifications());
        writer.mo193593r0("reserveCallToAction");
        C46463b.m146338b(C46463b.m146339c(C70528hu.f282511a, true)).toJson(writer, customScalarAdapters, value.getReserveCallToAction());
        writer.mo193593r0("etpDialogTopMessage");
        C46463b.m146338b(C46463b.m146340d(C71043vt.f284766a, false, 1, null)).toJson(writer, customScalarAdapters, value.getEtpDialogTopMessage());
        writer.mo193593r0("etpPresentedEvent");
        C46463b.m146338b(C46463b.m146340d(C71080wt.f284898a, false, 1, null)).toJson(writer, customScalarAdapters, value.getEtpPresentedEvent());
        writer.mo193593r0("shoppingButton");
        C46463b.m146338b(C46463b.m146339c(C70563iu.f282695a, true)).toJson(writer, customScalarAdapters, value.getShoppingButton());
        C70459g3.f282232a.toJson(writer, customScalarAdapters, value.getFreeCancellation());
    }
}

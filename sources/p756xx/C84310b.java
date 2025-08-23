package p756xx;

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
import p756xx.APIDealsTrackingCard;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: APIDealsTrackingCardImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lxx/b;", "Lma/a;", "Lxx/a;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lxx/a;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lxx/a;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xx.b */
/* loaded from: classes15.dex */
public final class C84310b implements InterfaceC46460a<APIDealsTrackingCard> {

    /* renamed from: a */
    @NotNull
    public static final C84310b f347419a = new C84310b();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("dealsTrackingCardAction", "dealsBadge", "notificationBadge", "priceSection", "dealsTrackingCardPrimary", "secondaries", "subscriptionId", "dealsTrackingAccessibility", "displayAnalytics");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public APIDealsTrackingCard fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        APIDealsTrackingCard.DealsTrackingCardAction dealsTrackingCardAction = null;
        APIDealsTrackingCard.DealsBadge dealsBadge = null;
        APIDealsTrackingCard.NotificationBadge notificationBadge = null;
        APIDealsTrackingCard.PriceSection priceSection = null;
        APIDealsTrackingCard.DealsTrackingCardPrimary dealsTrackingCardPrimary = null;
        List listFromJson = null;
        String strFromJson = null;
        APIDealsTrackingCard.DealsTrackingAccessibility dealsTrackingAccessibility = null;
        APIDealsTrackingCard.DisplayAnalytics displayAnalytics = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    dealsTrackingCardAction = (APIDealsTrackingCard.DealsTrackingCardAction) C46463b.m146339c(C84313e.f347425a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    dealsBadge = (APIDealsTrackingCard.DealsBadge) C46463b.m146338b(C46463b.m146339c(C84311c.f347421a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    notificationBadge = (APIDealsTrackingCard.NotificationBadge) C46463b.m146338b(C46463b.m146340d(C84317i.f347433a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    priceSection = (APIDealsTrackingCard.PriceSection) C46463b.m146338b(C46463b.m146340d(C84318j.f347435a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    dealsTrackingCardPrimary = (APIDealsTrackingCard.DealsTrackingCardPrimary) C46463b.m146339c(C84314f.f347427a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    listFromJson = C46463b.m146337a(C46463b.f186407a).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    dealsTrackingAccessibility = (APIDealsTrackingCard.DealsTrackingAccessibility) C46463b.m146339c(C84312d.f347423a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    displayAnalytics = (APIDealsTrackingCard.DisplayAnalytics) C46463b.m146339c(C84315g.f347429a, true).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (dealsTrackingCardAction == null) {
                        C46471f.m146418a(reader, "dealsTrackingCardAction");
                        throw new KotlinNothingValueException();
                    }
                    if (dealsTrackingCardPrimary == null) {
                        C46471f.m146418a(reader, "dealsTrackingCardPrimary");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson == null) {
                        C46471f.m146418a(reader, "secondaries");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "subscriptionId");
                        throw new KotlinNothingValueException();
                    }
                    if (dealsTrackingAccessibility == null) {
                        C46471f.m146418a(reader, "dealsTrackingAccessibility");
                        throw new KotlinNothingValueException();
                    }
                    if (displayAnalytics != null) {
                        return new APIDealsTrackingCard(dealsTrackingCardAction, dealsBadge, notificationBadge, priceSection, dealsTrackingCardPrimary, listFromJson, strFromJson, dealsTrackingAccessibility, displayAnalytics);
                    }
                    C46471f.m146418a(reader, "displayAnalytics");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull APIDealsTrackingCard value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("dealsTrackingCardAction");
        C46463b.m146339c(C84313e.f347425a, true).toJson(writer, customScalarAdapters, value.getDealsTrackingCardAction());
        writer.mo193593r0("dealsBadge");
        C46463b.m146338b(C46463b.m146339c(C84311c.f347421a, true)).toJson(writer, customScalarAdapters, value.getDealsBadge());
        writer.mo193593r0("notificationBadge");
        C46463b.m146338b(C46463b.m146340d(C84317i.f347433a, false, 1, null)).toJson(writer, customScalarAdapters, value.getNotificationBadge());
        writer.mo193593r0("priceSection");
        C46463b.m146338b(C46463b.m146340d(C84318j.f347435a, false, 1, null)).toJson(writer, customScalarAdapters, value.getPriceSection());
        writer.mo193593r0("dealsTrackingCardPrimary");
        C46463b.m146339c(C84314f.f347427a, true).toJson(writer, customScalarAdapters, value.getDealsTrackingCardPrimary());
        writer.mo193593r0("secondaries");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        C46463b.m146337a(interfaceC46460a).toJson(writer, customScalarAdapters, value.m265309h());
        writer.mo193593r0("subscriptionId");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getSubscriptionId());
        writer.mo193593r0("dealsTrackingAccessibility");
        C46463b.m146339c(C84312d.f347423a, true).toJson(writer, customScalarAdapters, value.getDealsTrackingAccessibility());
        writer.mo193593r0("displayAnalytics");
        C46463b.m146339c(C84315g.f347429a, true).toJson(writer, customScalarAdapters, value.getDisplayAnalytics());
    }
}

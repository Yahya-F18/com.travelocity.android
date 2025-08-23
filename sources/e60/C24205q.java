package e60;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import e60.TripsPlannedItemCard;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.InterfaceC46460a;
import md0.ec4;
import nd0.C54490nw;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: TripsPlannedItemCardImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Le60/q;", "Lma/a;", "Le60/e;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Le60/e;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Le60/e;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: e60.q */
/* loaded from: classes16.dex */
public final class C24205q implements InterfaceC46460a<TripsPlannedItemCard> {

    /* renamed from: a */
    @NotNull
    public static final C24205q f85534a = new C24205q();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q(Constants.HOTEL_FILTER_ACCESSIBILITY, "plannedCardAction", "media", "mediaPosition", "analytics", "menu", "badge", "primary", "enrichedSecondaries", "itemPricePrimer", "priceAlertsToggle", "commentsAndVotes", "logo", "contextualCardPrimer", ConditionArgument.JSON_PROPERTY_IDENTIFIER);

    /* renamed from: c */
    public static final int f85536c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TripsPlannedItemCard fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        TripsPlannedItemCard.PlannedCardAction plannedCardAction = null;
        TripsPlannedItemCard.Media media = null;
        ec4 ec4VarFromJson = null;
        TripsPlannedItemCard.Analytics analytics = null;
        TripsPlannedItemCard.Menu menu = null;
        TripsPlannedItemCard.Badge badge = null;
        String strFromJson2 = null;
        List list = null;
        TripsPlannedItemCard.ItemPricePrimer itemPricePrimer = null;
        TripsPlannedItemCard.PriceAlertsToggle priceAlertsToggle = null;
        List list2 = null;
        TripsPlannedItemCard.Logo logo = null;
        TripsPlannedItemCard.ContextualCardPrimer contextualCardPrimer = null;
        String strFromJson3 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    plannedCardAction = (TripsPlannedItemCard.PlannedCardAction) C46463b.m146339c(C24195o.f85497a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    media = (TripsPlannedItemCard.Media) C46463b.m146338b(C46463b.m146339c(C24185m.f85464a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    ec4VarFromJson = C54490nw.f216890a.fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    analytics = (TripsPlannedItemCard.Analytics) C46463b.m146338b(C46463b.m146339c(C24150f.f85333a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    menu = (TripsPlannedItemCard.Menu) C46463b.m146338b(C46463b.m146339c(C24190n.f85479a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    badge = (TripsPlannedItemCard.Badge) C46463b.m146338b(C46463b.m146339c(C24155g.f85355a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C24170j.f85415a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    itemPricePrimer = (TripsPlannedItemCard.ItemPricePrimer) C46463b.m146338b(C46463b.m146339c(C24175k.f85430a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 10:
                    priceAlertsToggle = (TripsPlannedItemCard.PriceAlertsToggle) C46463b.m146338b(C46463b.m146339c(C24200p.f85519a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 11:
                    list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C24160h.f85382a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 12:
                    logo = (TripsPlannedItemCard.Logo) C46463b.m146338b(C46463b.m146339c(C24180l.f85449a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 13:
                    contextualCardPrimer = (TripsPlannedItemCard.ContextualCardPrimer) C46463b.m146338b(C46463b.m146339c(C24165i.f85400a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 14:
                    strFromJson3 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (plannedCardAction == null) {
                        C46471f.m146418a(reader, "plannedCardAction");
                        throw new KotlinNothingValueException();
                    }
                    if (ec4VarFromJson == null) {
                        C46471f.m146418a(reader, "mediaPosition");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson2 == null) {
                        C46471f.m146418a(reader, "primary");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson3 != null) {
                        return new TripsPlannedItemCard(strFromJson, plannedCardAction, media, ec4VarFromJson, analytics, menu, badge, strFromJson2, list, itemPricePrimer, priceAlertsToggle, list2, logo, contextualCardPrimer, strFromJson3);
                    }
                    C46471f.m146418a(reader, ConditionArgument.JSON_PROPERTY_IDENTIFIER);
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TripsPlannedItemCard value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(Constants.HOTEL_FILTER_ACCESSIBILITY);
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getAccessibility());
        writer.mo193593r0("plannedCardAction");
        C46463b.m146339c(C24195o.f85497a, true).toJson(writer, customScalarAdapters, value.getPlannedCardAction());
        writer.mo193593r0("media");
        C46463b.m146338b(C46463b.m146339c(C24185m.f85464a, true)).toJson(writer, customScalarAdapters, value.getMedia());
        writer.mo193593r0("mediaPosition");
        C54490nw.f216890a.toJson(writer, customScalarAdapters, value.getMediaPosition());
        writer.mo193593r0("analytics");
        C46463b.m146338b(C46463b.m146339c(C24150f.f85333a, true)).toJson(writer, customScalarAdapters, value.getAnalytics());
        writer.mo193593r0("menu");
        C46463b.m146338b(C46463b.m146339c(C24190n.f85479a, true)).toJson(writer, customScalarAdapters, value.getMenu());
        writer.mo193593r0("badge");
        C46463b.m146338b(C46463b.m146339c(C24155g.f85355a, true)).toJson(writer, customScalarAdapters, value.getBadge());
        writer.mo193593r0("primary");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getPrimary());
        writer.mo193593r0("enrichedSecondaries");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C24170j.f85415a, true))).toJson(writer, customScalarAdapters, value.m71108f());
        writer.mo193593r0("itemPricePrimer");
        C46463b.m146338b(C46463b.m146339c(C24175k.f85430a, true)).toJson(writer, customScalarAdapters, value.getItemPricePrimer());
        writer.mo193593r0("priceAlertsToggle");
        C46463b.m146338b(C46463b.m146339c(C24200p.f85519a, true)).toJson(writer, customScalarAdapters, value.getPriceAlertsToggle());
        writer.mo193593r0("commentsAndVotes");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C24160h.f85382a, true))).toJson(writer, customScalarAdapters, value.m71106d());
        writer.mo193593r0("logo");
        C46463b.m146338b(C46463b.m146339c(C24180l.f85449a, true)).toJson(writer, customScalarAdapters, value.getLogo());
        writer.mo193593r0("contextualCardPrimer");
        C46463b.m146338b(C46463b.m146339c(C24165i.f85400a, true)).toJson(writer, customScalarAdapters, value.getContextualCardPrimer());
        writer.mo193593r0(ConditionArgument.JSON_PROPERTY_IDENTIFIER);
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getIdentifier());
    }
}

package e60;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import e60.TripsUIBookedItemCard;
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

/* compiled from: TripsUIBookedItemCardImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Le60/q0;", "Lma/a;", "Le60/e0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Le60/e0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Le60/e0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: e60.q0 */
/* loaded from: classes16.dex */
public final class C24206q0 implements InterfaceC46460a<TripsUIBookedItemCard> {

    /* renamed from: a */
    @NotNull
    public static final C24206q0 f85537a = new C24206q0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q(Constants.HOTEL_FILTER_ACCESSIBILITY, "bookedCardAction", "analytics", "clickstreamAnalytics", "badge", "enrichedSecondaries", "logo", "media", "mediaPosition", "menu", "contextualCardPrimer", "commentsAndVotes", "primary", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "asset");

    /* renamed from: c */
    public static final int f85539c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TripsUIBookedItemCard fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        TripsUIBookedItemCard.BookedCardAction bookedCardAction = null;
        TripsUIBookedItemCard.Analytics analytics = null;
        TripsUIBookedItemCard.ClickstreamAnalytics clickstreamAnalytics = null;
        TripsUIBookedItemCard.Badge badge = null;
        List list = null;
        TripsUIBookedItemCard.Logo logo = null;
        TripsUIBookedItemCard.Media media = null;
        ec4 ec4VarFromJson = null;
        TripsUIBookedItemCard.Menu menu = null;
        TripsUIBookedItemCard.ContextualCardPrimer contextualCardPrimer = null;
        List list2 = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        TripsUIBookedItemCard.Asset asset = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    bookedCardAction = (TripsUIBookedItemCard.BookedCardAction) C46463b.m146338b(C46463b.m146339c(C24166i0.f85403a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    analytics = (TripsUIBookedItemCard.Analytics) C46463b.m146338b(C46463b.m146339c(C24151f0.f85336a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    clickstreamAnalytics = (TripsUIBookedItemCard.ClickstreamAnalytics) C46463b.m146338b(C46463b.m146339c(C24171j0.f85418a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    badge = (TripsUIBookedItemCard.Badge) C46463b.m146338b(C46463b.m146339c(C24161h0.f85385a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C24186m0.f85467a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    logo = (TripsUIBookedItemCard.Logo) C46463b.m146338b(C46463b.m146339c(C24191n0.f85482a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    media = (TripsUIBookedItemCard.Media) C46463b.m146338b(C46463b.m146339c(C24196o0.f85500a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    ec4VarFromJson = C54490nw.f216890a.fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    menu = (TripsUIBookedItemCard.Menu) C46463b.m146338b(C46463b.m146339c(C24201p0.f85522a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 10:
                    contextualCardPrimer = (TripsUIBookedItemCard.ContextualCardPrimer) C46463b.m146338b(C46463b.m146339c(C24181l0.f85452a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 11:
                    list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C24176k0.f85433a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 12:
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 13:
                    strFromJson3 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 14:
                    asset = (TripsUIBookedItemCard.Asset) C46463b.m146338b(C46463b.m146339c(C24156g0.f85358a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (ec4VarFromJson == null) {
                        C46471f.m146418a(reader, "mediaPosition");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson2 == null) {
                        C46471f.m146418a(reader, "primary");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson3 != null) {
                        return new TripsUIBookedItemCard(strFromJson, bookedCardAction, analytics, clickstreamAnalytics, badge, list, logo, media, ec4VarFromJson, menu, contextualCardPrimer, list2, strFromJson2, strFromJson3, asset);
                    }
                    C46471f.m146418a(reader, ConditionArgument.JSON_PROPERTY_IDENTIFIER);
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TripsUIBookedItemCard value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(Constants.HOTEL_FILTER_ACCESSIBILITY);
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getAccessibility());
        writer.mo193593r0("bookedCardAction");
        C46463b.m146338b(C46463b.m146339c(C24166i0.f85403a, true)).toJson(writer, customScalarAdapters, value.getBookedCardAction());
        writer.mo193593r0("analytics");
        C46463b.m146338b(C46463b.m146339c(C24151f0.f85336a, true)).toJson(writer, customScalarAdapters, value.getAnalytics());
        writer.mo193593r0("clickstreamAnalytics");
        C46463b.m146338b(C46463b.m146339c(C24171j0.f85418a, true)).toJson(writer, customScalarAdapters, value.getClickstreamAnalytics());
        writer.mo193593r0("badge");
        C46463b.m146338b(C46463b.m146339c(C24161h0.f85385a, true)).toJson(writer, customScalarAdapters, value.getBadge());
        writer.mo193593r0("enrichedSecondaries");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C24186m0.f85467a, true))).toJson(writer, customScalarAdapters, value.m71149i());
        writer.mo193593r0("logo");
        C46463b.m146338b(C46463b.m146339c(C24191n0.f85482a, true)).toJson(writer, customScalarAdapters, value.getLogo());
        writer.mo193593r0("media");
        C46463b.m146338b(C46463b.m146339c(C24196o0.f85500a, true)).toJson(writer, customScalarAdapters, value.getMedia());
        writer.mo193593r0("mediaPosition");
        C54490nw.f216890a.toJson(writer, customScalarAdapters, value.getMediaPosition());
        writer.mo193593r0("menu");
        C46463b.m146338b(C46463b.m146339c(C24201p0.f85522a, true)).toJson(writer, customScalarAdapters, value.getMenu());
        writer.mo193593r0("contextualCardPrimer");
        C46463b.m146338b(C46463b.m146339c(C24181l0.f85452a, true)).toJson(writer, customScalarAdapters, value.getContextualCardPrimer());
        writer.mo193593r0("commentsAndVotes");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C24176k0.f85433a, true))).toJson(writer, customScalarAdapters, value.m71147g());
        writer.mo193593r0("primary");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getPrimary());
        writer.mo193593r0(ConditionArgument.JSON_PROPERTY_IDENTIFIER);
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getIdentifier());
        writer.mo193593r0("asset");
        C46463b.m146338b(C46463b.m146339c(C24156g0.f85358a, true)).toJson(writer, customScalarAdapters, value.getAsset());
    }
}

package kw;

import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import kw.OfferRecommendationCards;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: OfferRecommendationCardsImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lkw/l;", "Lma/a;", "Lkw/a;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lkw/a;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lkw/a;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kw.l */
/* loaded from: classes15.dex */
public final class C42257l implements InterfaceC46460a<OfferRecommendationCards> {

    /* renamed from: a */
    @NotNull
    public static final C42257l f167644a = new C42257l();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("media", "heading", "details", "tripSaveItem", "impression", "cardAction", AppsFlyerConstants.PRICE, "badges", "render");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public OfferRecommendationCards fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        OfferRecommendationCards.Media media = null;
        OfferRecommendationCards.Heading heading = null;
        List listFromJson = null;
        OfferRecommendationCards.TripSaveItem tripSaveItem = null;
        OfferRecommendationCards.Impression impression = null;
        OfferRecommendationCards.CardAction cardAction = null;
        OfferRecommendationCards.Price price = null;
        OfferRecommendationCards.Badges badges = null;
        OfferRecommendationCards.Render render = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    media = (OfferRecommendationCards.Media) C46463b.m146339c(C42254k.f167638a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    heading = (OfferRecommendationCards.Heading) C46463b.m146340d(C42242g.f167598a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    listFromJson = C46463b.m146337a(C46463b.m146340d(C42239f.f167592a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    tripSaveItem = (OfferRecommendationCards.TripSaveItem) C46463b.m146338b(C46463b.m146339c(C42295z.f167749a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    impression = (OfferRecommendationCards.Impression) C46463b.m146339c(C42248i.f167626a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    cardAction = (OfferRecommendationCards.CardAction) C46463b.m146340d(C42233d.f167580a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    price = (OfferRecommendationCards.Price) C46463b.m146339c(C42287v.f167729a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    badges = (OfferRecommendationCards.Badges) C46463b.m146338b(C46463b.m146339c(C42230c.f167574a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    render = (OfferRecommendationCards.Render) C46463b.m146338b(C46463b.m146339c(C42289w.f167733a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (media == null) {
                        C46471f.m146418a(reader, "media");
                        throw new KotlinNothingValueException();
                    }
                    if (heading == null) {
                        C46471f.m146418a(reader, "heading");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson == null) {
                        C46471f.m146418a(reader, "details");
                        throw new KotlinNothingValueException();
                    }
                    if (impression == null) {
                        C46471f.m146418a(reader, "impression");
                        throw new KotlinNothingValueException();
                    }
                    if (cardAction == null) {
                        C46471f.m146418a(reader, "cardAction");
                        throw new KotlinNothingValueException();
                    }
                    if (price != null) {
                        return new OfferRecommendationCards(media, heading, listFromJson, tripSaveItem, impression, cardAction, price, badges, render);
                    }
                    C46471f.m146418a(reader, AppsFlyerConstants.PRICE);
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull OfferRecommendationCards value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("media");
        C46463b.m146339c(C42254k.f167638a, true).toJson(writer, customScalarAdapters, value.getMedia());
        writer.mo193593r0("heading");
        C46463b.m146340d(C42242g.f167598a, false, 1, null).toJson(writer, customScalarAdapters, value.getHeading());
        writer.mo193593r0("details");
        C46463b.m146337a(C46463b.m146340d(C42239f.f167592a, false, 1, null)).toJson(writer, customScalarAdapters, value.m132968c());
        writer.mo193593r0("tripSaveItem");
        C46463b.m146338b(C46463b.m146339c(C42295z.f167749a, true)).toJson(writer, customScalarAdapters, value.getTripSaveItem());
        writer.mo193593r0("impression");
        C46463b.m146339c(C42248i.f167626a, true).toJson(writer, customScalarAdapters, value.getImpression());
        writer.mo193593r0("cardAction");
        C46463b.m146340d(C42233d.f167580a, false, 1, null).toJson(writer, customScalarAdapters, value.getCardAction());
        writer.mo193593r0(AppsFlyerConstants.PRICE);
        C46463b.m146339c(C42287v.f167729a, true).toJson(writer, customScalarAdapters, value.getPrice());
        writer.mo193593r0("badges");
        C46463b.m146338b(C46463b.m146339c(C42230c.f167574a, true)).toJson(writer, customScalarAdapters, value.getBadges());
        writer.mo193593r0("render");
        C46463b.m146338b(C46463b.m146339c(C42289w.f167733a, true)).toJson(writer, customScalarAdapters, value.getRender());
    }
}

package jo;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.util.List;
import jo.DiscoveryCard;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: DiscoveryCardImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ljo/r2;", "Lma/a;", "Ljo/b2$j;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ljo/b2$j;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ljo/b2$j;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jo.r2 */
/* loaded from: classes14.dex */
public final class C37544r2 implements InterfaceC46460a<DiscoveryCard.OnGenericDiscoveryCard> {

    /* renamed from: a */
    @NotNull
    public static final C37544r2 f144088a = new C37544r2();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("__typename", "id", "heading", "media", "badges", "detailsList", "rating", "legacyPrice", "tripSaveItem", "impression", "render", "cardAction", "starRating", "uniqueness");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public DiscoveryCard.OnGenericDiscoveryCard fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        String strFromJson2 = null;
        DiscoveryCard.Heading heading = null;
        DiscoveryCard.Media media = null;
        DiscoveryCard.Badges badges = null;
        DiscoveryCard.DetailsList detailsList = null;
        DiscoveryCard.Rating rating = null;
        DiscoveryCard.LegacyPrice legacyPrice = null;
        DiscoveryCard.TripSaveItem tripSaveItem = null;
        DiscoveryCard.Impression impression = null;
        DiscoveryCard.Render render = null;
        DiscoveryCard.CardAction cardAction = null;
        DiscoveryCard.StarRating starRating = null;
        DiscoveryCard.Uniqueness uniqueness = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    heading = (DiscoveryCard.Heading) C46463b.m146338b(C46463b.m146339c(C37473l2.f143851a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    media = (DiscoveryCard.Media) C46463b.m146338b(C46463b.m146339c(C37509o2.f143966a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    badges = (DiscoveryCard.Badges) C46463b.m146338b(C46463b.m146339c(C37425h2.f143707a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    detailsList = (DiscoveryCard.DetailsList) C46463b.m146338b(C46463b.m146339c(C37449j2.f143776a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    rating = (DiscoveryCard.Rating) C46463b.m146338b(C46463b.m146339c(C37566t2.f144194a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    legacyPrice = (DiscoveryCard.LegacyPrice) C46463b.m146338b(C46463b.m146339c(C37497n2.f143925a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    tripSaveItem = (DiscoveryCard.TripSaveItem) C46463b.m146338b(C46463b.m146339c(C37599w2.f144291a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    impression = (DiscoveryCard.Impression) C46463b.m146339c(C37485m2.f143901a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 10:
                    render = (DiscoveryCard.Render) C46463b.m146338b(C46463b.m146339c(C37577u2.f144230a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 11:
                    cardAction = (DiscoveryCard.CardAction) C46463b.m146339c(C37437i2.f143752a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 12:
                    starRating = (DiscoveryCard.StarRating) C46463b.m146338b(C46463b.m146339c(C37588v2.f144265a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 13:
                    uniqueness = (DiscoveryCard.Uniqueness) C46463b.m146338b(C46463b.m146339c(C37610x2.f144345a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "__typename");
                        throw new KotlinNothingValueException();
                    }
                    if (impression == null) {
                        C46471f.m146418a(reader, "impression");
                        throw new KotlinNothingValueException();
                    }
                    if (cardAction != null) {
                        return new DiscoveryCard.OnGenericDiscoveryCard(strFromJson, strFromJson2, heading, media, badges, detailsList, rating, legacyPrice, tripSaveItem, impression, render, cardAction, starRating, uniqueness);
                    }
                    C46471f.m146418a(reader, "cardAction");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull DiscoveryCard.OnGenericDiscoveryCard value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        writer.mo193593r0("id");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getId());
        writer.mo193593r0("heading");
        C46463b.m146338b(C46463b.m146339c(C37473l2.f143851a, true)).toJson(writer, customScalarAdapters, value.getHeading());
        writer.mo193593r0("media");
        C46463b.m146338b(C46463b.m146339c(C37509o2.f143966a, true)).toJson(writer, customScalarAdapters, value.getMedia());
        writer.mo193593r0("badges");
        C46463b.m146338b(C46463b.m146339c(C37425h2.f143707a, true)).toJson(writer, customScalarAdapters, value.getBadges());
        writer.mo193593r0("detailsList");
        C46463b.m146338b(C46463b.m146339c(C37449j2.f143776a, true)).toJson(writer, customScalarAdapters, value.getDetailsList());
        writer.mo193593r0("rating");
        C46463b.m146338b(C46463b.m146339c(C37566t2.f144194a, true)).toJson(writer, customScalarAdapters, value.getRating());
        writer.mo193593r0("legacyPrice");
        C46463b.m146338b(C46463b.m146339c(C37497n2.f143925a, true)).toJson(writer, customScalarAdapters, value.getLegacyPrice());
        writer.mo193593r0("tripSaveItem");
        C46463b.m146338b(C46463b.m146339c(C37599w2.f144291a, true)).toJson(writer, customScalarAdapters, value.getTripSaveItem());
        writer.mo193593r0("impression");
        C46463b.m146339c(C37485m2.f143901a, true).toJson(writer, customScalarAdapters, value.getImpression());
        writer.mo193593r0("render");
        C46463b.m146338b(C46463b.m146339c(C37577u2.f144230a, true)).toJson(writer, customScalarAdapters, value.getRender());
        writer.mo193593r0("cardAction");
        C46463b.m146339c(C37437i2.f143752a, true).toJson(writer, customScalarAdapters, value.getCardAction());
        writer.mo193593r0("starRating");
        C46463b.m146338b(C46463b.m146339c(C37588v2.f144265a, true)).toJson(writer, customScalarAdapters, value.getStarRating());
        writer.mo193593r0("uniqueness");
        C46463b.m146338b(C46463b.m146339c(C37610x2.f144345a, true)).toJson(writer, customScalarAdapters, value.getUniqueness());
    }
}

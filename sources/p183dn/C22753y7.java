package p183dn;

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
import p183dn.PropertyRecommendationsCard;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: PropertyRecommendationsCardImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ldn/y7;", "Lma/a;", "Ldn/o7;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ldn/o7;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ldn/o7;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dn.y7 */
/* loaded from: classes14.dex */
public final class C22753y7 implements InterfaceC46460a<PropertyRecommendationsCard> {

    /* renamed from: a */
    @NotNull
    public static final C22753y7 f78738a = new C22753y7();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("__typename", "heading", "media", "rating", "cardAction", "impression", "legacyPrice", "tripSaveItem");

    /* renamed from: c */
    public static final int f78740c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public PropertyRecommendationsCard fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        PropertyRecommendationsCard.Heading heading = null;
        PropertyRecommendationsCard.Media media = null;
        PropertyRecommendationsCard.Rating rating = null;
        PropertyRecommendationsCard.CardAction cardAction = null;
        PropertyRecommendationsCard.Impression impression = null;
        PropertyRecommendationsCard.LegacyPrice legacyPrice = null;
        PropertyRecommendationsCard.TripSaveItem tripSaveItem = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    heading = (PropertyRecommendationsCard.Heading) C46463b.m146338b(C46463b.m146339c(C22712u7.f78587a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    media = (PropertyRecommendationsCard.Media) C46463b.m146338b(C46463b.m146339c(C22743x7.f78712a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    rating = (PropertyRecommendationsCard.Rating) C46463b.m146338b(C46463b.m146339c(C22763z7.f78766a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    cardAction = (PropertyRecommendationsCard.CardAction) C46463b.m146339c(C22701t7.f78549a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    impression = (PropertyRecommendationsCard.Impression) C46463b.m146339c(C22723v7.f78620a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    legacyPrice = (PropertyRecommendationsCard.LegacyPrice) C46463b.m146338b(C46463b.m146339c(C22733w7.f78666a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    tripSaveItem = (PropertyRecommendationsCard.TripSaveItem) C46463b.m146338b(C46463b.m146339c(C22493a8.f77733a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "__typename");
                        throw new KotlinNothingValueException();
                    }
                    if (cardAction == null) {
                        C46471f.m146418a(reader, "cardAction");
                        throw new KotlinNothingValueException();
                    }
                    if (impression != null) {
                        return new PropertyRecommendationsCard(strFromJson, heading, media, rating, cardAction, impression, legacyPrice, tripSaveItem);
                    }
                    C46471f.m146418a(reader, "impression");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PropertyRecommendationsCard value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        writer.mo193593r0("heading");
        C46463b.m146338b(C46463b.m146339c(C22712u7.f78587a, true)).toJson(writer, customScalarAdapters, value.getHeading());
        writer.mo193593r0("media");
        C46463b.m146338b(C46463b.m146339c(C22743x7.f78712a, true)).toJson(writer, customScalarAdapters, value.getMedia());
        writer.mo193593r0("rating");
        C46463b.m146338b(C46463b.m146339c(C22763z7.f78766a, true)).toJson(writer, customScalarAdapters, value.getRating());
        writer.mo193593r0("cardAction");
        C46463b.m146339c(C22701t7.f78549a, true).toJson(writer, customScalarAdapters, value.getCardAction());
        writer.mo193593r0("impression");
        C46463b.m146339c(C22723v7.f78620a, true).toJson(writer, customScalarAdapters, value.getImpression());
        writer.mo193593r0("legacyPrice");
        C46463b.m146338b(C46463b.m146339c(C22733w7.f78666a, true)).toJson(writer, customScalarAdapters, value.getLegacyPrice());
        writer.mo193593r0("tripSaveItem");
        C46463b.m146338b(C46463b.m146339c(C22493a8.f77733a, true)).toJson(writer, customScalarAdapters, value.getTripSaveItem());
    }
}

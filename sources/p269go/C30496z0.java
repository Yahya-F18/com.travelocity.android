package p269go;

import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import fo.CollectionLodgingCarouselComponentLoadQuery;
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
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: CollectionLodgingCarouselComponentLoadQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lgo/z0;", "Lma/a;", "Lfo/b$v0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lfo/b$v0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lfo/b$v0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: go.z0 */
/* loaded from: classes14.dex */
public final class C30496z0 implements InterfaceC46460a<CollectionLodgingCarouselComponentLoadQuery.OnIncentivesMediaTile> {

    /* renamed from: a */
    @NotNull
    public static final C30496z0 f113928a = new C30496z0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("media", "rating", "content", AppsFlyerConstants.PRICE, "cardLink", "action", "productRatingSummary");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public CollectionLodgingCarouselComponentLoadQuery.OnIncentivesMediaTile fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        CollectionLodgingCarouselComponentLoadQuery.Media media = null;
        CollectionLodgingCarouselComponentLoadQuery.Rating rating = null;
        CollectionLodgingCarouselComponentLoadQuery.Content1 content1 = null;
        CollectionLodgingCarouselComponentLoadQuery.Price price = null;
        CollectionLodgingCarouselComponentLoadQuery.CardLink cardLink = null;
        CollectionLodgingCarouselComponentLoadQuery.Action action = null;
        CollectionLodgingCarouselComponentLoadQuery.ProductRatingSummary productRatingSummary = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    media = (CollectionLodgingCarouselComponentLoadQuery.Media) C46463b.m146339c(C30432e0.f113803a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    rating = (CollectionLodgingCarouselComponentLoadQuery.Rating) C46463b.m146339c(C30461n1.f113860a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    content1 = (CollectionLodgingCarouselComponentLoadQuery.Content1) C46463b.m146339c(C30474s.f113886a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    price = (CollectionLodgingCarouselComponentLoadQuery.Price) C46463b.m146339c(C30452k1.f113842a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    cardLink = (CollectionLodgingCarouselComponentLoadQuery.CardLink) C46463b.m146339c(C30450k.f113838a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    action = (CollectionLodgingCarouselComponentLoadQuery.Action) C46463b.m146338b(C46463b.m146339c(C30435f.f113808a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    productRatingSummary = (CollectionLodgingCarouselComponentLoadQuery.ProductRatingSummary) C46463b.m146338b(C46463b.m146339c(C30455l1.f113848a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (media == null) {
                        C46471f.m146418a(reader, "media");
                        throw new KotlinNothingValueException();
                    }
                    if (rating == null) {
                        C46471f.m146418a(reader, "rating");
                        throw new KotlinNothingValueException();
                    }
                    if (content1 == null) {
                        C46471f.m146418a(reader, "content");
                        throw new KotlinNothingValueException();
                    }
                    if (price == null) {
                        C46471f.m146418a(reader, AppsFlyerConstants.PRICE);
                        throw new KotlinNothingValueException();
                    }
                    if (cardLink != null) {
                        return new CollectionLodgingCarouselComponentLoadQuery.OnIncentivesMediaTile(media, rating, content1, price, cardLink, action, productRatingSummary);
                    }
                    C46471f.m146418a(reader, "cardLink");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull CollectionLodgingCarouselComponentLoadQuery.OnIncentivesMediaTile value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("media");
        C46463b.m146339c(C30432e0.f113803a, true).toJson(writer, customScalarAdapters, value.getMedia());
        writer.mo193593r0("rating");
        C46463b.m146339c(C30461n1.f113860a, true).toJson(writer, customScalarAdapters, value.getRating());
        writer.mo193593r0("content");
        C46463b.m146339c(C30474s.f113886a, true).toJson(writer, customScalarAdapters, value.getContent());
        writer.mo193593r0(AppsFlyerConstants.PRICE);
        C46463b.m146339c(C30452k1.f113842a, true).toJson(writer, customScalarAdapters, value.getPrice());
        writer.mo193593r0("cardLink");
        C46463b.m146339c(C30450k.f113838a, true).toJson(writer, customScalarAdapters, value.getCardLink());
        writer.mo193593r0("action");
        C46463b.m146338b(C46463b.m146339c(C30435f.f113808a, true)).toJson(writer, customScalarAdapters, value.getAction());
        writer.mo193593r0("productRatingSummary");
        C46463b.m146338b(C46463b.m146339c(C30455l1.f113848a, true)).toJson(writer, customScalarAdapters, value.getProductRatingSummary());
    }
}

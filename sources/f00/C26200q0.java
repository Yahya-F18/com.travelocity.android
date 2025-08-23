package f00;

import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import f00.ReviewCollectionCard;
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

/* compiled from: ReviewCollectionCardImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lf00/q0;", "Lma/a;", "Lf00/k0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lf00/k0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lf00/k0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: f00.q0 */
/* loaded from: classes15.dex */
public final class C26200q0 implements InterfaceC46460a<ReviewCollectionCard> {

    /* renamed from: a */
    @NotNull
    public static final C26200q0 f95016a = new C26200q0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("openedAnalytics", "heading", "description", "link", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "subHeading", "ratingLinks", CancelUrlParams.orderNumber);

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ReviewCollectionCard fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String str = null;
        ReviewCollectionCard.Heading heading = null;
        ReviewCollectionCard.Description description = null;
        ReviewCollectionCard.Link link = null;
        ReviewCollectionCard.Image image = null;
        ReviewCollectionCard.SubHeading subHeading = null;
        List list = null;
        String strFromJson = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    str = (String) C46463b.m146338b(C46463b.f186407a).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    heading = (ReviewCollectionCard.Heading) C46463b.m146339c(C26188m0.f94968a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    description = (ReviewCollectionCard.Description) C46463b.m146339c(C26185l0.f94960a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    link = (ReviewCollectionCard.Link) C46463b.m146338b(C46463b.m146339c(C26194o0.f95000a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    image = (ReviewCollectionCard.Image) C46463b.m146339c(C26191n0.f94992a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    subHeading = (ReviewCollectionCard.SubHeading) C46463b.m146339c(C26203r0.f95024a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C26197p0.f95008a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (heading == null) {
                        C46471f.m146418a(reader, "heading");
                        throw new KotlinNothingValueException();
                    }
                    if (description == null) {
                        C46471f.m146418a(reader, "description");
                        throw new KotlinNothingValueException();
                    }
                    if (image == null) {
                        C46471f.m146418a(reader, ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG);
                        throw new KotlinNothingValueException();
                    }
                    if (subHeading != null) {
                        return new ReviewCollectionCard(str, heading, description, link, image, subHeading, list, strFromJson);
                    }
                    C46471f.m146418a(reader, "subHeading");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ReviewCollectionCard value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("openedAnalytics");
        C46463b.m146338b(C46463b.f186407a).toJson(writer, customScalarAdapters, value.getOpenedAnalytics());
        writer.mo193593r0("heading");
        C46463b.m146339c(C26188m0.f94968a, true).toJson(writer, customScalarAdapters, value.getHeading());
        writer.mo193593r0("description");
        C46463b.m146339c(C26185l0.f94960a, true).toJson(writer, customScalarAdapters, value.getDescription());
        writer.mo193593r0("link");
        C46463b.m146338b(C46463b.m146339c(C26194o0.f95000a, true)).toJson(writer, customScalarAdapters, value.getLink());
        writer.mo193593r0(ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG);
        C46463b.m146339c(C26191n0.f94992a, true).toJson(writer, customScalarAdapters, value.getImage());
        writer.mo193593r0("subHeading");
        C46463b.m146339c(C26203r0.f95024a, true).toJson(writer, customScalarAdapters, value.getSubHeading());
        writer.mo193593r0("ratingLinks");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C26197p0.f95008a, true))).toJson(writer, customScalarAdapters, value.m77648g());
        writer.mo193593r0(CancelUrlParams.orderNumber);
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getOrderNumber());
    }
}

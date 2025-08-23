package sy;

import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.expedia.productdetails.template.ProductDetailsComponentIdKt;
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
import sy.SimilarProperty;

/* compiled from: SimilarPropertyImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lsy/ay;", "Lma/a;", "Lsy/px;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lsy/px;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lsy/px;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sy.ay */
/* loaded from: classes15.dex */
public final class C70268ay implements InterfaceC46460a<SimilarProperty> {

    /* renamed from: a */
    @NotNull
    public static final C70268ay f281482a = new C70268ay();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("featuredMessages", "title", "items", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, ProductDetailsComponentIdKt.REVIEWS_TEMPLATE_ID, AppsFlyerConstants.PRICE, "action");

    /* renamed from: c */
    public static final int f281484c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public SimilarProperty fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        List listFromJson = null;
        SimilarProperty.Title title = null;
        List listFromJson2 = null;
        SimilarProperty.Image image = null;
        SimilarProperty.Reviews reviews = null;
        SimilarProperty.Price price = null;
        SimilarProperty.Action action = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    listFromJson = C46463b.m146337a(C46463b.m146340d(C70899rx.f284289a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    title = (SimilarProperty.Title) C46463b.m146340d(C70342cy.f281803a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    listFromJson2 = C46463b.m146337a(C46463b.m146339c(C71047vx.f284779a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    image = (SimilarProperty.Image) C46463b.m146338b(C46463b.m146340d(C71010ux.f284651a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    reviews = (SimilarProperty.Reviews) C46463b.m146338b(C46463b.m146339c(C71195zx.f285294a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    price = (SimilarProperty.Price) C46463b.m146338b(C46463b.m146339c(C71158yx.f285162a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    action = (SimilarProperty.Action) C46463b.m146340d(C70862qx.f284125a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (listFromJson == null) {
                        C46471f.m146418a(reader, "featuredMessages");
                        throw new KotlinNothingValueException();
                    }
                    if (title == null) {
                        C46471f.m146418a(reader, "title");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson2 == null) {
                        C46471f.m146418a(reader, "items");
                        throw new KotlinNothingValueException();
                    }
                    if (action != null) {
                        return new SimilarProperty(listFromJson, title, listFromJson2, image, reviews, price, action);
                    }
                    C46471f.m146418a(reader, "action");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull SimilarProperty value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("featuredMessages");
        C46463b.m146337a(C46463b.m146340d(C70899rx.f284289a, false, 1, null)).toJson(writer, customScalarAdapters, value.m221522b());
        writer.mo193593r0("title");
        C46463b.m146340d(C70342cy.f281803a, false, 1, null).toJson(writer, customScalarAdapters, value.getTitle());
        writer.mo193593r0("items");
        C46463b.m146337a(C46463b.m146339c(C71047vx.f284779a, true)).toJson(writer, customScalarAdapters, value.m221524d());
        writer.mo193593r0(ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG);
        C46463b.m146338b(C46463b.m146340d(C71010ux.f284651a, false, 1, null)).toJson(writer, customScalarAdapters, value.getImage());
        writer.mo193593r0(ProductDetailsComponentIdKt.REVIEWS_TEMPLATE_ID);
        C46463b.m146338b(C46463b.m146339c(C71195zx.f285294a, true)).toJson(writer, customScalarAdapters, value.getReviews());
        writer.mo193593r0(AppsFlyerConstants.PRICE);
        C46463b.m146338b(C46463b.m146339c(C71158yx.f285162a, true)).toJson(writer, customScalarAdapters, value.getPrice());
        writer.mo193593r0("action");
        C46463b.m146340d(C70862qx.f284125a, false, 1, null).toJson(writer, customScalarAdapters, value.getAction());
    }
}

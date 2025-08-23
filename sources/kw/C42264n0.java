package kw;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import kw.OffersRecommendationCarousel;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: OffersRecommendationCarouselImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lkw/n0;", "Lma/a;", "Lkw/h0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lkw/h0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lkw/h0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kw.n0 */
/* loaded from: classes15.dex */
public final class C42264n0 implements InterfaceC46460a<OffersRecommendationCarousel> {

    /* renamed from: a */
    @NotNull
    public static final C42264n0 f167665a = new C42264n0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("cards", "container", "heading", "impression", "moreOffers");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public OffersRecommendationCarousel fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        List listFromJson = null;
        OffersRecommendationCarousel.Container container = null;
        OffersRecommendationCarousel.Heading heading = null;
        OffersRecommendationCarousel.Impression impression = null;
        OffersRecommendationCarousel.MoreOffers moreOffers = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                listFromJson = C46463b.m146337a(C46463b.m146339c(C42249i0.f167628a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                container = (OffersRecommendationCarousel.Container) C46463b.m146338b(C46463b.m146339c(C42252j0.f167634a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                heading = (OffersRecommendationCarousel.Heading) C46463b.m146338b(C46463b.m146339c(C42255k0.f167640a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                impression = (OffersRecommendationCarousel.Impression) C46463b.m146338b(C46463b.m146339c(C42258l0.f167646a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    break;
                }
                moreOffers = (OffersRecommendationCarousel.MoreOffers) C46463b.m146338b(C46463b.m146339c(C42261m0.f167659a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (listFromJson != null) {
            return new OffersRecommendationCarousel(listFromJson, container, heading, impression, moreOffers);
        }
        C46471f.m146418a(reader, "cards");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull OffersRecommendationCarousel value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("cards");
        C46463b.m146337a(C46463b.m146339c(C42249i0.f167628a, true)).toJson(writer, customScalarAdapters, value.m133102a());
        writer.mo193593r0("container");
        C46463b.m146338b(C46463b.m146339c(C42252j0.f167634a, true)).toJson(writer, customScalarAdapters, value.getContainer());
        writer.mo193593r0("heading");
        C46463b.m146338b(C46463b.m146339c(C42255k0.f167640a, true)).toJson(writer, customScalarAdapters, value.getHeading());
        writer.mo193593r0("impression");
        C46463b.m146338b(C46463b.m146339c(C42258l0.f167646a, true)).toJson(writer, customScalarAdapters, value.getImpression());
        writer.mo193593r0("moreOffers");
        C46463b.m146338b(C46463b.m146339c(C42261m0.f167659a, true)).toJson(writer, customScalarAdapters, value.getMoreOffers());
    }
}

package k00;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.util.List;
import k00.ReviewsCarouselCardFragment;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46496r0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: ReviewsCarouselCardFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lk00/p0;", "Lma/a;", "Lk00/j0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lk00/j0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lk00/j0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: k00.p0 */
/* loaded from: classes15.dex */
public final class C38548p0 implements InterfaceC46460a<ReviewsCarouselCardFragment> {

    /* renamed from: a */
    @NotNull
    public static final C38548p0 f149026a = new C38548p0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("id", "disclaimer", GrowthMobileProviderImpl.MESSAGE, "footer", "heading", "impressionAnalytics", "link");

    /* renamed from: c */
    public static final int f149028c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ReviewsCarouselCardFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        ReviewsCarouselCardFragment.Disclaimer disclaimer = null;
        String strFromJson2 = null;
        ReviewsCarouselCardFragment.Footer footer = null;
        ReviewsCarouselCardFragment.Heading heading = null;
        ReviewsCarouselCardFragment.ImpressionAnalytics impressionAnalytics = null;
        ReviewsCarouselCardFragment.Link link = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    disclaimer = (ReviewsCarouselCardFragment.Disclaimer) C46463b.m146338b(C46463b.m146339c(C38538k0.f148991a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    footer = (ReviewsCarouselCardFragment.Footer) C46463b.m146338b(C46463b.m146339c(C38540l0.f148997a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    heading = (ReviewsCarouselCardFragment.Heading) C46463b.m146338b(C46463b.m146339c(C38542m0.f149008a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    impressionAnalytics = (ReviewsCarouselCardFragment.ImpressionAnalytics) C46463b.m146338b(C46463b.m146339c(C38544n0.f149014a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    link = (ReviewsCarouselCardFragment.Link) C46463b.m146338b(C46463b.m146339c(C38546o0.f149020a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    return new ReviewsCarouselCardFragment(strFromJson, disclaimer, strFromJson2, footer, heading, impressionAnalytics, link);
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ReviewsCarouselCardFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("id");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getId());
        writer.mo193593r0("disclaimer");
        C46463b.m146338b(C46463b.m146339c(C38538k0.f148991a, true)).toJson(writer, customScalarAdapters, value.getDisclaimer());
        writer.mo193593r0(GrowthMobileProviderImpl.MESSAGE);
        c46496r0.toJson(writer, customScalarAdapters, value.getMessage());
        writer.mo193593r0("footer");
        C46463b.m146338b(C46463b.m146339c(C38540l0.f148997a, true)).toJson(writer, customScalarAdapters, value.getFooter());
        writer.mo193593r0("heading");
        C46463b.m146338b(C46463b.m146339c(C38542m0.f149008a, true)).toJson(writer, customScalarAdapters, value.getHeading());
        writer.mo193593r0("impressionAnalytics");
        C46463b.m146338b(C46463b.m146339c(C38544n0.f149014a, true)).toJson(writer, customScalarAdapters, value.getImpressionAnalytics());
        writer.mo193593r0("link");
        C46463b.m146338b(C46463b.m146339c(C38546o0.f149020a, true)).toJson(writer, customScalarAdapters, value.getLink());
    }
}

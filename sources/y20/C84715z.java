package y20;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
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
import x20.MultiListingAdQuery;
import z20.C86606r1;
import z20.C86626w1;
import z20.MultiListingAdCarousel;
import z20.MultiListingAdHead;

/* compiled from: MultiListingAdQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ly20/z;", "Lma/a;", "Lx20/f$f;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lx20/f$f;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lx20/f$f;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: y20.z */
/* loaded from: classes15.dex */
public final class C84715z implements InterfaceC46460a<MultiListingAdQuery.MultiListingAd> {

    /* renamed from: a */
    @NotNull
    public static final C84715z f348913a = new C84715z();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("__typename", "carouselAnalytics", "beacons", "link");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public MultiListingAdQuery.MultiListingAd fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        MultiListingAdQuery.CarouselAnalytics carouselAnalytics = null;
        MultiListingAdQuery.Beacons beacons = null;
        MultiListingAdQuery.Link link = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                carouselAnalytics = (MultiListingAdQuery.CarouselAnalytics) C46463b.m146338b(C46463b.m146339c(C84712w.f348907a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                beacons = (MultiListingAdQuery.Beacons) C46463b.m146338b(C46463b.m146339c(C84711v.f348905a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 3) {
                    break;
                }
                link = (MultiListingAdQuery.Link) C46463b.m146339c(C84714y.f348911a, true).fromJson(reader, customScalarAdapters);
            }
        }
        reader.rewind();
        MultiListingAdHead multiListingAdHeadM271931a = C86626w1.f357437a.fromJson(reader, customScalarAdapters);
        reader.rewind();
        MultiListingAdCarousel multiListingAdCarouselFromJson = C86606r1.f357366a.fromJson(reader, customScalarAdapters);
        if (strFromJson == null) {
            C46471f.m146418a(reader, "__typename");
            throw new KotlinNothingValueException();
        }
        if (link != null) {
            return new MultiListingAdQuery.MultiListingAd(strFromJson, carouselAnalytics, beacons, link, multiListingAdHeadM271931a, multiListingAdCarouselFromJson);
        }
        C46471f.m146418a(reader, "link");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull MultiListingAdQuery.MultiListingAd value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        writer.mo193593r0("carouselAnalytics");
        C46463b.m146338b(C46463b.m146339c(C84712w.f348907a, true)).toJson(writer, customScalarAdapters, value.getCarouselAnalytics());
        writer.mo193593r0("beacons");
        C46463b.m146338b(C46463b.m146339c(C84711v.f348905a, true)).toJson(writer, customScalarAdapters, value.getBeacons());
        writer.mo193593r0("link");
        C46463b.m146339c(C84714y.f348911a, true).toJson(writer, customScalarAdapters, value.getLink());
        C86626w1.f357437a.toJson(writer, customScalarAdapters, value.getMultiListingAdHead());
        C86606r1.f357366a.toJson(writer, customScalarAdapters, value.getMultiListingAdCarousel());
    }
}

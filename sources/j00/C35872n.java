package j00;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import i00.AndroidProductDetailPageReviewsOverviewComponentQuery;
import java.io.IOException;
import java.util.List;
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

/* compiled from: AndroidProductDetailPageReviewsOverviewComponentQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lj00/n;", "Lma/a;", "Li00/a$o;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Li00/a$o;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Li00/a$o;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: j00.n */
/* loaded from: classes15.dex */
public final class C35872n implements InterfaceC46460a<AndroidProductDetailPageReviewsOverviewComponentQuery.ReviewsOverview> {

    /* renamed from: a */
    @NotNull
    public static final C35872n f137324a = new C35872n();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q(Constants.HOTEL_FILTER_ACCESSIBILITY, "category", "secondaryDisclaimer", "superlative", "heading", "images", "impressionAnalytics", "noResultsMessage", "overallRating", "primaryDisclaimer", "sectionHeading", "seeAllReviewsButton", "carousel", "tnlFields");

    /* renamed from: c */
    public static final int f137326c = 8;

    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x0025. Please report as an issue. */
    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AndroidProductDetailPageReviewsOverviewComponentQuery.ReviewsOverview fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        List list;
        AndroidProductDetailPageReviewsOverviewComponentQuery.Category category;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        AndroidProductDetailPageReviewsOverviewComponentQuery.Category category2 = null;
        String strFromJson2 = null;
        AndroidProductDetailPageReviewsOverviewComponentQuery.Superlative superlative = null;
        AndroidProductDetailPageReviewsOverviewComponentQuery.Heading heading = null;
        AndroidProductDetailPageReviewsOverviewComponentQuery.Images images = null;
        AndroidProductDetailPageReviewsOverviewComponentQuery.ImpressionAnalytics impressionAnalytics = null;
        AndroidProductDetailPageReviewsOverviewComponentQuery.NoResultsMessage noResultsMessage = null;
        List list2 = null;
        AndroidProductDetailPageReviewsOverviewComponentQuery.PrimaryDisclaimer primaryDisclaimer = null;
        AndroidProductDetailPageReviewsOverviewComponentQuery.SectionHeading sectionHeading = null;
        AndroidProductDetailPageReviewsOverviewComponentQuery.SeeAllReviewsButton seeAllReviewsButton = null;
        AndroidProductDetailPageReviewsOverviewComponentQuery.Carousel carousel = null;
        List list3 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    category2 = category2;
                case 1:
                    list = list3;
                    category2 = (AndroidProductDetailPageReviewsOverviewComponentQuery.Category) C46463b.m146338b(C46463b.m146339c(C35860b.f137288a, true)).fromJson(reader, customScalarAdapters);
                    list3 = list;
                case 2:
                    category = category2;
                    list = list3;
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    category2 = category;
                    list3 = list;
                case 3:
                    category = category2;
                    list = list3;
                    superlative = (AndroidProductDetailPageReviewsOverviewComponentQuery.Superlative) C46463b.m146338b(C46463b.m146339c(C35875q.f137333a, true)).fromJson(reader, customScalarAdapters);
                    category2 = category;
                    list3 = list;
                case 4:
                    category = category2;
                    list = list3;
                    heading = (AndroidProductDetailPageReviewsOverviewComponentQuery.Heading) C46463b.m146338b(C46463b.m146339c(C35863e.f137297a, true)).fromJson(reader, customScalarAdapters);
                    category2 = category;
                    list3 = list;
                case 5:
                    category = category2;
                    list = list3;
                    images = (AndroidProductDetailPageReviewsOverviewComponentQuery.Images) C46463b.m146338b(C46463b.m146339c(C35864f.f137300a, true)).fromJson(reader, customScalarAdapters);
                    category2 = category;
                    list3 = list;
                case 6:
                    category = category2;
                    list = list3;
                    impressionAnalytics = (AndroidProductDetailPageReviewsOverviewComponentQuery.ImpressionAnalytics) C46463b.m146338b(C46463b.m146339c(C35865g.f137303a, true)).fromJson(reader, customScalarAdapters);
                    category2 = category;
                    list3 = list;
                case 7:
                    category = category2;
                    list = list3;
                    noResultsMessage = (AndroidProductDetailPageReviewsOverviewComponentQuery.NoResultsMessage) C46463b.m146338b(C46463b.m146339c(C35868j.f137312a, true)).fromJson(reader, customScalarAdapters);
                    category2 = category;
                    list3 = list;
                case 8:
                    category = category2;
                    list = list3;
                    list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C35869k.f137315a, true))).fromJson(reader, customScalarAdapters);
                    category2 = category;
                    list3 = list;
                case 9:
                    category = category2;
                    list = list3;
                    primaryDisclaimer = (AndroidProductDetailPageReviewsOverviewComponentQuery.PrimaryDisclaimer) C46463b.m146338b(C46463b.m146339c(C35871m.f137321a, true)).fromJson(reader, customScalarAdapters);
                    category2 = category;
                    list3 = list;
                case 10:
                    category = category2;
                    list = list3;
                    sectionHeading = (AndroidProductDetailPageReviewsOverviewComponentQuery.SectionHeading) C46463b.m146338b(C46463b.m146339c(C35873o.f137327a, true)).fromJson(reader, customScalarAdapters);
                    category2 = category;
                    list3 = list;
                case 11:
                    category = category2;
                    list = list3;
                    seeAllReviewsButton = (AndroidProductDetailPageReviewsOverviewComponentQuery.SeeAllReviewsButton) C46463b.m146338b(C46463b.m146339c(C35874p.f137330a, true)).fromJson(reader, customScalarAdapters);
                    category2 = category;
                    list3 = list;
                case 12:
                    list = list3;
                    carousel = (AndroidProductDetailPageReviewsOverviewComponentQuery.Carousel) C46463b.m146338b(C46463b.m146340d(C35859a.f137285a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    category2 = category2;
                    strFromJson = strFromJson;
                    list3 = list;
                case 13:
                    category2 = category2;
                    strFromJson = strFromJson;
                    list3 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C35876r.f137336a, false, 1, null))).fromJson(reader, customScalarAdapters);
            }
            return new AndroidProductDetailPageReviewsOverviewComponentQuery.ReviewsOverview(strFromJson, category2, strFromJson2, superlative, heading, images, impressionAnalytics, noResultsMessage, list2, primaryDisclaimer, sectionHeading, seeAllReviewsButton, carousel, list3);
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull AndroidProductDetailPageReviewsOverviewComponentQuery.ReviewsOverview value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(Constants.HOTEL_FILTER_ACCESSIBILITY);
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getAccessibility());
        writer.mo193593r0("category");
        C46463b.m146338b(C46463b.m146339c(C35860b.f137288a, true)).toJson(writer, customScalarAdapters, value.getCategory());
        writer.mo193593r0("secondaryDisclaimer");
        c46496r0.toJson(writer, customScalarAdapters, value.getSecondaryDisclaimer());
        writer.mo193593r0("superlative");
        C46463b.m146338b(C46463b.m146339c(C35875q.f137333a, true)).toJson(writer, customScalarAdapters, value.getSuperlative());
        writer.mo193593r0("heading");
        C46463b.m146338b(C46463b.m146339c(C35863e.f137297a, true)).toJson(writer, customScalarAdapters, value.getHeading());
        writer.mo193593r0("images");
        C46463b.m146338b(C46463b.m146339c(C35864f.f137300a, true)).toJson(writer, customScalarAdapters, value.getImages());
        writer.mo193593r0("impressionAnalytics");
        C46463b.m146338b(C46463b.m146339c(C35865g.f137303a, true)).toJson(writer, customScalarAdapters, value.getImpressionAnalytics());
        writer.mo193593r0("noResultsMessage");
        C46463b.m146338b(C46463b.m146339c(C35868j.f137312a, true)).toJson(writer, customScalarAdapters, value.getNoResultsMessage());
        writer.mo193593r0("overallRating");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C35869k.f137315a, true))).toJson(writer, customScalarAdapters, value.m99144h());
        writer.mo193593r0("primaryDisclaimer");
        C46463b.m146338b(C46463b.m146339c(C35871m.f137321a, true)).toJson(writer, customScalarAdapters, value.getPrimaryDisclaimer());
        writer.mo193593r0("sectionHeading");
        C46463b.m146338b(C46463b.m146339c(C35873o.f137327a, true)).toJson(writer, customScalarAdapters, value.getSectionHeading());
        writer.mo193593r0("seeAllReviewsButton");
        C46463b.m146338b(C46463b.m146339c(C35874p.f137330a, true)).toJson(writer, customScalarAdapters, value.getSeeAllReviewsButton());
        writer.mo193593r0("carousel");
        C46463b.m146338b(C46463b.m146340d(C35859a.f137285a, false, 1, null)).toJson(writer, customScalarAdapters, value.getCarousel());
        writer.mo193593r0("tnlFields");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C35876r.f137336a, false, 1, null))).toJson(writer, customScalarAdapters, value.m99150n());
    }
}

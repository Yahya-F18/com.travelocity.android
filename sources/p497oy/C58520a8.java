package p497oy;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.C46496r0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import p497oy.LodgingGalleryCarousel;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: LodgingGalleryCarouselImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Loy/a8;", "Lma/a;", "Loy/v7;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Loy/v7;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Loy/v7;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: oy.a8 */
/* loaded from: classes15.dex */
public final class C58520a8 implements InterfaceC46460a<LodgingGalleryCarousel> {

    /* renamed from: a */
    @NotNull
    public static final C58520a8 f232712a = new C58520a8();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("accessibilityHeadingText", "media", "intersectionAnalytics", "imageClickAnalytics", "nextButtonText", "previousButtonText", "navClickAnalytics", "adaptExAnalyticsAttemptEvents", "adaptExAnalyticsSuccessEvents");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public LodgingGalleryCarousel fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        List listFromJson = null;
        LodgingGalleryCarousel.IntersectionAnalytics intersectionAnalytics = null;
        LodgingGalleryCarousel.ImageClickAnalytics imageClickAnalytics = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        LodgingGalleryCarousel.NavClickAnalytics navClickAnalytics = null;
        List list = null;
        List list2 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    listFromJson = C46463b.m146337a(C46463b.m146339c(C58538b8.f232760a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    intersectionAnalytics = (LodgingGalleryCarousel.IntersectionAnalytics) C46463b.m146338b(C46463b.m146339c(C58961z7.f234353a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    imageClickAnalytics = (LodgingGalleryCarousel.ImageClickAnalytics) C46463b.m146338b(C46463b.m146339c(C58944y7.f234273a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    strFromJson3 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    navClickAnalytics = (LodgingGalleryCarousel.NavClickAnalytics) C46463b.m146338b(C46463b.m146339c(C58556c8.f232975a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C58910w7.f234157a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C58927x7.f234222a, true))).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "accessibilityHeadingText");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson != null) {
                        return new LodgingGalleryCarousel(strFromJson, listFromJson, intersectionAnalytics, imageClickAnalytics, strFromJson2, strFromJson3, navClickAnalytics, list, list2);
                    }
                    C46471f.m146418a(reader, "media");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull LodgingGalleryCarousel value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("accessibilityHeadingText");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getAccessibilityHeadingText());
        writer.mo193593r0("media");
        C46463b.m146337a(C46463b.m146339c(C58538b8.f232760a, true)).toJson(writer, customScalarAdapters, value.m184238f());
        writer.mo193593r0("intersectionAnalytics");
        C46463b.m146338b(C46463b.m146339c(C58961z7.f234353a, true)).toJson(writer, customScalarAdapters, value.getIntersectionAnalytics());
        writer.mo193593r0("imageClickAnalytics");
        C46463b.m146338b(C46463b.m146339c(C58944y7.f234273a, true)).toJson(writer, customScalarAdapters, value.getImageClickAnalytics());
        writer.mo193593r0("nextButtonText");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getNextButtonText());
        writer.mo193593r0("previousButtonText");
        c46496r0.toJson(writer, customScalarAdapters, value.getPreviousButtonText());
        writer.mo193593r0("navClickAnalytics");
        C46463b.m146338b(C46463b.m146339c(C58556c8.f232975a, true)).toJson(writer, customScalarAdapters, value.getNavClickAnalytics());
        writer.mo193593r0("adaptExAnalyticsAttemptEvents");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C58910w7.f234157a, true))).toJson(writer, customScalarAdapters, value.m184234b());
        writer.mo193593r0("adaptExAnalyticsSuccessEvents");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C58927x7.f234222a, true))).toJson(writer, customScalarAdapters, value.m184235c());
    }
}

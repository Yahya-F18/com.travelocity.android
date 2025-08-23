package x60;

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
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import x60.ImageGallerySuccessResponse;

/* compiled from: ImageGallerySuccessResponseImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lx60/g0;", "Lma/a;", "Lx60/d0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lx60/d0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lx60/d0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: x60.g0 */
/* loaded from: classes16.dex */
public final class C81666g0 implements InterfaceC46460a<ImageGallerySuccessResponse> {

    /* renamed from: a */
    @NotNull
    public static final C81666g0 f337654a = new C81666g0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("primary", "media", "impressionClickstreamAnalytics", "gallerySheet", "floatingButton");

    /* renamed from: c */
    public static final int f337656c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ImageGallerySuccessResponse fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        List listFromJson = null;
        ImageGallerySuccessResponse.ImpressionClickstreamAnalytics impressionClickstreamAnalytics = null;
        ImageGallerySuccessResponse.GallerySheet gallerySheet = null;
        ImageGallerySuccessResponse.FloatingButton floatingButton = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                listFromJson = C46463b.m146337a(C46463b.m146339c(C81672i0.f337672a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                impressionClickstreamAnalytics = (ImageGallerySuccessResponse.ImpressionClickstreamAnalytics) C46463b.m146339c(C81669h0.f337663a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                gallerySheet = (ImageGallerySuccessResponse.GallerySheet) C46463b.m146339c(C81663f0.f337633a, true).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    break;
                }
                floatingButton = (ImageGallerySuccessResponse.FloatingButton) C46463b.m146338b(C46463b.m146339c(C81660e0.f337624a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, "primary");
            throw new KotlinNothingValueException();
        }
        if (listFromJson == null) {
            C46471f.m146418a(reader, "media");
            throw new KotlinNothingValueException();
        }
        if (impressionClickstreamAnalytics == null) {
            C46471f.m146418a(reader, "impressionClickstreamAnalytics");
            throw new KotlinNothingValueException();
        }
        if (gallerySheet != null) {
            return new ImageGallerySuccessResponse(strFromJson, listFromJson, impressionClickstreamAnalytics, gallerySheet, floatingButton);
        }
        C46471f.m146418a(reader, "gallerySheet");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ImageGallerySuccessResponse value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("primary");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getPrimary());
        writer.mo193593r0("media");
        C46463b.m146337a(C46463b.m146339c(C81672i0.f337672a, true)).toJson(writer, customScalarAdapters, value.m258580d());
        writer.mo193593r0("impressionClickstreamAnalytics");
        C46463b.m146339c(C81669h0.f337663a, true).toJson(writer, customScalarAdapters, value.getImpressionClickstreamAnalytics());
        writer.mo193593r0("gallerySheet");
        C46463b.m146339c(C81663f0.f337633a, true).toJson(writer, customScalarAdapters, value.getGallerySheet());
        writer.mo193593r0("floatingButton");
        C46463b.m146338b(C46463b.m146339c(C81660e0.f337624a, true)).toJson(writer, customScalarAdapters, value.getFloatingButton());
    }
}

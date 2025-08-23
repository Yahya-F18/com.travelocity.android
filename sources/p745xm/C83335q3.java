package p745xm;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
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
import md0.EnumC46996bm;
import nd0.C54903z1;
import org.jetbrains.annotations.NotNull;
import p709wm.DiscoverDestinationsGalleryQuery;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: DiscoverDestinationsGalleryQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lxm/q3;", "Lma/a;", "Lwm/l$h;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lwm/l$h;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lwm/l$h;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xm.q3 */
/* loaded from: classes14.dex */
public final class C83335q3 implements InterfaceC46460a<DiscoverDestinationsGalleryQuery.Image> {

    /* renamed from: a */
    @NotNull
    public static final C83335q3 f343731a = new C83335q3();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q(ImageElement.JSON_PROPERTY_ASPECT_RATIO, "description", "url", "thumbnailClickAnalytics");

    /* renamed from: c */
    public static final int f343733c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public DiscoverDestinationsGalleryQuery.Image fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        EnumC46996bm enumC46996bm = null;
        String strFromJson = null;
        String strFromJson2 = null;
        DiscoverDestinationsGalleryQuery.ThumbnailClickAnalytics thumbnailClickAnalytics = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                enumC46996bm = (EnumC46996bm) C46463b.m146338b(C54903z1.f217303a).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 3) {
                    break;
                }
                thumbnailClickAnalytics = (DiscoverDestinationsGalleryQuery.ThumbnailClickAnalytics) C46463b.m146338b(C46463b.m146339c(C83371w3.f343824a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, "description");
            throw new KotlinNothingValueException();
        }
        if (strFromJson2 != null) {
            return new DiscoverDestinationsGalleryQuery.Image(enumC46996bm, strFromJson, strFromJson2, thumbnailClickAnalytics);
        }
        C46471f.m146418a(reader, "url");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull DiscoverDestinationsGalleryQuery.Image value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(ImageElement.JSON_PROPERTY_ASPECT_RATIO);
        C46463b.m146338b(C54903z1.f217303a).toJson(writer, customScalarAdapters, value.getAspectRatio());
        writer.mo193593r0("description");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getDescription());
        writer.mo193593r0("url");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getUrl());
        writer.mo193593r0("thumbnailClickAnalytics");
        C46463b.m146338b(C46463b.m146339c(C83371w3.f343824a, true)).toJson(writer, customScalarAdapters, value.getThumbnailClickAnalytics());
    }
}

package p453ns;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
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
import p453ns.ProductImageGallery;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: ProductImageGalleryImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lns/r0;", "Lma/a;", "Lns/m0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lns/m0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lns/m0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ns.r0 */
/* loaded from: classes14.dex */
public final class C55961r0 implements InterfaceC46460a<ProductImageGallery> {

    /* renamed from: a */
    @NotNull
    public static final C55961r0 f222065a = new C55961r0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("__typename", "productIdentifierId", ImageElement.JSON_PROPERTY_ACCESSIBILITY_LABEL, "categoryIdAll", "categorizedImages", "featured", "mediaGalleryDialog", "thumbnailGalleryDialog", "galleryButtons");

    /* renamed from: c */
    public static final int f222067c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ProductImageGallery fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        String strFromJson4 = null;
        List listFromJson = null;
        ProductImageGallery.Featured featured = null;
        ProductImageGallery.MediaGalleryDialog mediaGalleryDialog = null;
        ProductImageGallery.ThumbnailGalleryDialog thumbnailGalleryDialog = null;
        List list = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    strFromJson3 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    strFromJson4 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    listFromJson = C46463b.m146337a(C46463b.m146339c(C55953n0.f222041a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    featured = (ProductImageGallery.Featured) C46463b.m146338b(C46463b.m146339c(C55955o0.f222047a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    mediaGalleryDialog = (ProductImageGallery.MediaGalleryDialog) C46463b.m146338b(C46463b.m146339c(C55959q0.f222059a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    thumbnailGalleryDialog = (ProductImageGallery.ThumbnailGalleryDialog) C46463b.m146338b(C46463b.m146339c(C55963s0.f222079a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C55957p0.f222053a, true))).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "__typename");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson4 == null) {
                        C46471f.m146418a(reader, "categoryIdAll");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson != null) {
                        return new ProductImageGallery(strFromJson, strFromJson2, strFromJson3, strFromJson4, listFromJson, featured, mediaGalleryDialog, thumbnailGalleryDialog, list);
                    }
                    C46471f.m146418a(reader, "categorizedImages");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ProductImageGallery value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.get__typename());
        writer.mo193593r0("productIdentifierId");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getProductIdentifierId());
        writer.mo193593r0(ImageElement.JSON_PROPERTY_ACCESSIBILITY_LABEL);
        c46496r0.toJson(writer, customScalarAdapters, value.getAccessibilityLabel());
        writer.mo193593r0("categoryIdAll");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getCategoryIdAll());
        writer.mo193593r0("categorizedImages");
        C46463b.m146337a(C46463b.m146339c(C55953n0.f222041a, true)).toJson(writer, customScalarAdapters, value.m174598d());
        writer.mo193593r0("featured");
        C46463b.m146338b(C46463b.m146339c(C55955o0.f222047a, true)).toJson(writer, customScalarAdapters, value.getFeatured());
        writer.mo193593r0("mediaGalleryDialog");
        C46463b.m146338b(C46463b.m146339c(C55959q0.f222059a, true)).toJson(writer, customScalarAdapters, value.getMediaGalleryDialog());
        writer.mo193593r0("thumbnailGalleryDialog");
        C46463b.m146338b(C46463b.m146339c(C55963s0.f222079a, true)).toJson(writer, customScalarAdapters, value.getThumbnailGalleryDialog());
        writer.mo193593r0("galleryButtons");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C55957p0.f222053a, true))).toJson(writer, customScalarAdapters, value.m174601g());
    }
}

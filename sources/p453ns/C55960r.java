package p453ns;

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
import org.jetbrains.annotations.NotNull;
import p453ns.ProductCategorizedImages;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: ProductCategorizedImagesImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lns/r;", "Lma/a;", "Lns/m;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lns/m;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lns/m;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ns.r */
/* loaded from: classes14.dex */
public final class C55960r implements InterfaceC46460a<ProductCategorizedImages> {

    /* renamed from: a */
    @NotNull
    public static final C55960r f222062a = new C55960r();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q(ImageElement.JSON_PROPERTY_ACCESSIBILITY_LABEL, "categoryContent", "categoryId", "categoryName", "galleryButton", "clientSideAnalytics", "images", "__typename");

    /* renamed from: c */
    public static final int f222064c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ProductCategorizedImages fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        List list = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        ProductCategorizedImages.GalleryButton galleryButton = null;
        ProductCategorizedImages.ClientSideAnalytics clientSideAnalytics = null;
        List listFromJson = null;
        String strFromJson4 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C55952n.f222038a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    strFromJson3 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    galleryButton = (ProductCategorizedImages.GalleryButton) C46463b.m146338b(C46463b.m146339c(C55956p.f222050a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    clientSideAnalytics = (ProductCategorizedImages.ClientSideAnalytics) C46463b.m146338b(C46463b.m146339c(C55954o.f222044a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    listFromJson = C46463b.m146337a(C46463b.m146339c(C55958q.f222056a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    strFromJson4 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson2 == null) {
                        C46471f.m146418a(reader, "categoryId");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson3 == null) {
                        C46471f.m146418a(reader, "categoryName");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson == null) {
                        C46471f.m146418a(reader, "images");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson4 != null) {
                        return new ProductCategorizedImages(strFromJson, list, strFromJson2, strFromJson3, galleryButton, clientSideAnalytics, listFromJson, strFromJson4);
                    }
                    C46471f.m146418a(reader, "__typename");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ProductCategorizedImages value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(ImageElement.JSON_PROPERTY_ACCESSIBILITY_LABEL);
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getAccessibilityLabel());
        writer.mo193593r0("categoryContent");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C55952n.f222038a, true))).toJson(writer, customScalarAdapters, value.m174580d());
        writer.mo193593r0("categoryId");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getCategoryId());
        writer.mo193593r0("categoryName");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getCategoryName());
        writer.mo193593r0("galleryButton");
        C46463b.m146338b(C46463b.m146339c(C55956p.f222050a, true)).toJson(writer, customScalarAdapters, value.getGalleryButton());
        writer.mo193593r0("clientSideAnalytics");
        C46463b.m146338b(C46463b.m146339c(C55954o.f222044a, true)).toJson(writer, customScalarAdapters, value.getClientSideAnalytics());
        writer.mo193593r0("images");
        C46463b.m146337a(C46463b.m146339c(C55958q.f222056a, true)).toJson(writer, customScalarAdapters, value.m174585i());
        writer.mo193593r0("__typename");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.get__typename());
    }
}

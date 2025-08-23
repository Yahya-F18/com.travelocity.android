package pk;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.libraries.places.api.model.PlaceTypes;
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
import pk.ProductLocation;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: ProductLocationImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lpk/y;", "Lma/a;", "Lpk/a;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lpk/a;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lpk/a;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pk.y */
/* loaded from: classes13.dex */
public final class C60423y implements InterfaceC46460a<ProductLocation> {

    /* renamed from: a */
    @NotNull
    public static final C60423y f240325a = new C60423y();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("__typename", "header", PlaceTypes.ADDRESS, "contents", "placesSection", "mapSection", "shoppingJoinListContainer", "imagesSection");

    /* renamed from: c */
    public static final int f240327c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ProductLocation fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        ProductLocation.Header header = null;
        ProductLocation.Address address = null;
        List list = null;
        ProductLocation.PlacesSection placesSection = null;
        ProductLocation.MapSection mapSection = null;
        ProductLocation.ShoppingJoinListContainer shoppingJoinListContainer = null;
        ProductLocation.ImagesSection imagesSection = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    header = (ProductLocation.Header) C46463b.m146338b(C46463b.m146339c(C60415u.f240301a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    address = (ProductLocation.Address) C46463b.m146338b(C46463b.m146339c(C60411s.f240282a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C60413t.f240288a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    placesSection = (ProductLocation.PlacesSection) C46463b.m146338b(C46463b.m146339c(C60421x.f240319a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    mapSection = (ProductLocation.MapSection) C46463b.m146338b(C46463b.m146339c(C60419w.f240313a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    shoppingJoinListContainer = (ProductLocation.ShoppingJoinListContainer) C46463b.m146338b(C46463b.m146339c(C60425z.f240332a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    imagesSection = (ProductLocation.ImagesSection) C46463b.m146338b(C46463b.m146339c(C60417v.f240307a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson != null) {
                        return new ProductLocation(strFromJson, header, address, list, placesSection, mapSection, shoppingJoinListContainer, imagesSection);
                    }
                    C46471f.m146418a(reader, "__typename");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ProductLocation value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        writer.mo193593r0("header");
        C46463b.m146338b(C46463b.m146339c(C60415u.f240301a, true)).toJson(writer, customScalarAdapters, value.getHeader());
        writer.mo193593r0(PlaceTypes.ADDRESS);
        C46463b.m146338b(C46463b.m146339c(C60411s.f240282a, true)).toJson(writer, customScalarAdapters, value.getAddress());
        writer.mo193593r0("contents");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C60413t.f240288a, true))).toJson(writer, customScalarAdapters, value.m188603b());
        writer.mo193593r0("placesSection");
        C46463b.m146338b(C46463b.m146339c(C60421x.f240319a, true)).toJson(writer, customScalarAdapters, value.getPlacesSection());
        writer.mo193593r0("mapSection");
        C46463b.m146338b(C46463b.m146339c(C60419w.f240313a, true)).toJson(writer, customScalarAdapters, value.getMapSection());
        writer.mo193593r0("shoppingJoinListContainer");
        C46463b.m146338b(C46463b.m146339c(C60425z.f240332a, true)).toJson(writer, customScalarAdapters, value.getShoppingJoinListContainer());
        writer.mo193593r0("imagesSection");
        C46463b.m146338b(C46463b.m146339c(C60417v.f240307a, true)).toJson(writer, customScalarAdapters, value.getImagesSection());
    }
}

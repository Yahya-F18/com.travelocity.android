package et;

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
import ma.C46496r0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import p188dt.ProductHeadlineQuery;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: ProductHeadlineQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Let/e;", "Lma/a;", "Ldt/a$f;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ldt/a$f;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ldt/a$f;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: et.e */
/* loaded from: classes14.dex */
public final class C25611e implements InterfaceC46460a<ProductHeadlineQuery.ProductHeadline> {

    /* renamed from: a */
    @NotNull
    public static final C25611e f92588a = new C25611e();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q(ImageElement.JSON_PROPERTY_ACCESSIBILITY_LABEL, "addressDetails", "primary", "secondary", "rating", "featuredMessages", "highlights", "supportingMessages");

    /* renamed from: c */
    public static final int f92590c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ProductHeadlineQuery.ProductHeadline fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        ProductHeadlineQuery.AddressDetails addressDetails = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        ProductHeadlineQuery.Rating rating = null;
        List listFromJson = null;
        List list = null;
        List listFromJson2 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    addressDetails = (ProductHeadlineQuery.AddressDetails) C46463b.m146338b(C46463b.m146339c(C25607a.f92576a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    strFromJson3 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    rating = (ProductHeadlineQuery.Rating) C46463b.m146338b(C46463b.m146339c(C25612f.f92591a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    listFromJson = C46463b.m146337a(C46463b.m146339c(C25609c.f92582a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C25610d.f92585a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    listFromJson2 = C46463b.m146337a(C46463b.m146339c(C25613g.f92594a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson2 == null) {
                        C46471f.m146418a(reader, "primary");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson == null) {
                        C46471f.m146418a(reader, "featuredMessages");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson2 != null) {
                        return new ProductHeadlineQuery.ProductHeadline(strFromJson, addressDetails, strFromJson2, strFromJson3, rating, listFromJson, list, listFromJson2);
                    }
                    C46471f.m146418a(reader, "supportingMessages");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ProductHeadlineQuery.ProductHeadline value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(ImageElement.JSON_PROPERTY_ACCESSIBILITY_LABEL);
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getAccessibilityLabel());
        writer.mo193593r0("addressDetails");
        C46463b.m146338b(C46463b.m146339c(C25607a.f92576a, true)).toJson(writer, customScalarAdapters, value.getAddressDetails());
        writer.mo193593r0("primary");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getPrimary());
        writer.mo193593r0("secondary");
        c46496r0.toJson(writer, customScalarAdapters, value.getSecondary());
        writer.mo193593r0("rating");
        C46463b.m146338b(C46463b.m146339c(C25612f.f92591a, true)).toJson(writer, customScalarAdapters, value.getRating());
        writer.mo193593r0("featuredMessages");
        C46463b.m146337a(C46463b.m146339c(C25609c.f92582a, true)).toJson(writer, customScalarAdapters, value.m67687c());
        writer.mo193593r0("highlights");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C25610d.f92585a, true))).toJson(writer, customScalarAdapters, value.m67688d());
        writer.mo193593r0("supportingMessages");
        C46463b.m146337a(C46463b.m146339c(C25613g.f92594a, true)).toJson(writer, customScalarAdapters, value.m67692h());
    }
}

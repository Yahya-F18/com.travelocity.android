package vu;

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
import p653uu.PostPurchaseInsurtechShoppingQuery;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: PostPurchaseInsurtechShoppingQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lvu/l;", "Lma/a;", "Luu/b$g;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Luu/b$g;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Luu/b$g;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: vu.l */
/* loaded from: classes15.dex */
public final class C78348l implements InterfaceC46460a<PostPurchaseInsurtechShoppingQuery.InsurtechShopping> {

    /* renamed from: a */
    @NotNull
    public static final C78348l f320936a = new C78348l();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("error", "pageLevelInfo", "priceSummary", "primaryProductDetails", "shoppingCarousel", "testimonial");

    /* renamed from: c */
    public static final int f320938c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public PostPurchaseInsurtechShoppingQuery.InsurtechShopping fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        List listFromJson = null;
        PostPurchaseInsurtechShoppingQuery.PageLevelInfo pageLevelInfo = null;
        PostPurchaseInsurtechShoppingQuery.PriceSummary priceSummary = null;
        PostPurchaseInsurtechShoppingQuery.PrimaryProductDetails primaryProductDetails = null;
        PostPurchaseInsurtechShoppingQuery.ShoppingCarousel shoppingCarousel = null;
        PostPurchaseInsurtechShoppingQuery.Testimonial testimonial = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                listFromJson = C46463b.m146337a(C46463b.m146339c(C78346j.f320930a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                pageLevelInfo = (PostPurchaseInsurtechShoppingQuery.PageLevelInfo) C46463b.m146338b(C46463b.m146339c(C78350n.f320942a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                priceSummary = (PostPurchaseInsurtechShoppingQuery.PriceSummary) C46463b.m146338b(C46463b.m146339c(C78351o.f320945a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                primaryProductDetails = (PostPurchaseInsurtechShoppingQuery.PrimaryProductDetails) C46463b.m146338b(C46463b.m146339c(C78352p.f320948a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                shoppingCarousel = (PostPurchaseInsurtechShoppingQuery.ShoppingCarousel) C46463b.m146338b(C46463b.m146339c(C78354r.f320954a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                testimonial = (PostPurchaseInsurtechShoppingQuery.Testimonial) C46463b.m146338b(C46463b.m146339c(C78355s.f320957a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (listFromJson != null) {
            return new PostPurchaseInsurtechShoppingQuery.InsurtechShopping(listFromJson, pageLevelInfo, priceSummary, primaryProductDetails, shoppingCarousel, testimonial);
        }
        C46471f.m146418a(reader, "error");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PostPurchaseInsurtechShoppingQuery.InsurtechShopping value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("error");
        C46463b.m146337a(C46463b.m146339c(C78346j.f320930a, true)).toJson(writer, customScalarAdapters, value.m239538a());
        writer.mo193593r0("pageLevelInfo");
        C46463b.m146338b(C46463b.m146339c(C78350n.f320942a, true)).toJson(writer, customScalarAdapters, value.getPageLevelInfo());
        writer.mo193593r0("priceSummary");
        C46463b.m146338b(C46463b.m146339c(C78351o.f320945a, true)).toJson(writer, customScalarAdapters, value.getPriceSummary());
        writer.mo193593r0("primaryProductDetails");
        C46463b.m146338b(C46463b.m146339c(C78352p.f320948a, true)).toJson(writer, customScalarAdapters, value.getPrimaryProductDetails());
        writer.mo193593r0("shoppingCarousel");
        C46463b.m146338b(C46463b.m146339c(C78354r.f320954a, true)).toJson(writer, customScalarAdapters, value.getShoppingCarousel());
        writer.mo193593r0("testimonial");
        C46463b.m146338b(C46463b.m146339c(C78355s.f320957a, true)).toJson(writer, customScalarAdapters, value.getTestimonial());
    }
}

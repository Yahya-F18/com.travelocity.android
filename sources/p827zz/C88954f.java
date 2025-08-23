package p827zz;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import p793yz.ProductReviewDetailsQuery;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: ProductReviewDetailsQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lzz/f;", "Lma/a;", "Lyz/a$g;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lyz/a$g;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lyz/a$g;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zz.f */
/* loaded from: classes15.dex */
public final class C88954f implements InterfaceC46460a<ProductReviewDetailsQuery.ProductReviewDetails> {

    /* renamed from: a */
    @NotNull
    public static final C88954f f367855a = new C88954f();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q(OTUXParamsKeys.OT_UX_SUMMARY, "disclaimer", Constants.DEEPLINK_CATEGORIES_KEY, "images", "tnlFields");

    /* renamed from: c */
    public static final int f367857c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ProductReviewDetailsQuery.ProductReviewDetails fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        ProductReviewDetailsQuery.Summary summary = null;
        ProductReviewDetailsQuery.Disclaimer disclaimer = null;
        ProductReviewDetailsQuery.Categories categories = null;
        ProductReviewDetailsQuery.Images images = null;
        List list = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                summary = (ProductReviewDetailsQuery.Summary) C46463b.m146338b(C46463b.m146340d(C88957i.f367864a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                disclaimer = (ProductReviewDetailsQuery.Disclaimer) C46463b.m146338b(C46463b.m146339c(C88951c.f367846a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                categories = (ProductReviewDetailsQuery.Categories) C46463b.m146338b(C46463b.m146340d(C88949a.f367840a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                images = (ProductReviewDetailsQuery.Images) C46463b.m146338b(C46463b.m146339c(C88953e.f367852a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    return new ProductReviewDetailsQuery.ProductReviewDetails(summary, disclaimer, categories, images, list);
                }
                list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C88958j.f367867a, false, 1, null))).fromJson(reader, customScalarAdapters);
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ProductReviewDetailsQuery.ProductReviewDetails value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(OTUXParamsKeys.OT_UX_SUMMARY);
        C46463b.m146338b(C46463b.m146340d(C88957i.f367864a, false, 1, null)).toJson(writer, customScalarAdapters, value.getSummary());
        writer.mo193593r0("disclaimer");
        C46463b.m146338b(C46463b.m146339c(C88951c.f367846a, true)).toJson(writer, customScalarAdapters, value.getDisclaimer());
        writer.mo193593r0(Constants.DEEPLINK_CATEGORIES_KEY);
        C46463b.m146338b(C46463b.m146340d(C88949a.f367840a, false, 1, null)).toJson(writer, customScalarAdapters, value.getCategories());
        writer.mo193593r0("images");
        C46463b.m146338b(C46463b.m146339c(C88953e.f367852a, true)).toJson(writer, customScalarAdapters, value.getImages());
        writer.mo193593r0("tnlFields");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C88958j.f367867a, false, 1, null))).toJson(writer, customScalarAdapters, value.m271107e());
    }
}

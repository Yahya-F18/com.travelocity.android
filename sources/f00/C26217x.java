package f00;

import com.expedia.cars.utils.Navigation;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import f00.ProductReviewFragment;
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
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: ProductReviewFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lf00/x;", "Lma/a;", "Lf00/u;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lf00/u;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lf00/u;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: f00.x */
/* loaded from: classes15.dex */
public final class C26217x implements InterfaceC46460a<ProductReviewFragment> {

    /* renamed from: a */
    @NotNull
    public static final C26217x f95104a = new C26217x();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("disclaimer", "id", "impressionAnalytics", "managementResponses", "reportReview", Navigation.NAV_CUSTOMER_RECOMMENDATION, "reviewFeedback", "sentiments", OTUXParamsKeys.OT_UX_SUMMARY, "translationInfo", "tripSummary");

    /* renamed from: c */
    public static final int f95106c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ProductReviewFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        String strFromJson2 = null;
        String str = null;
        List list = null;
        ProductReviewFragment.ReportReview reportReview = null;
        ProductReviewFragment.Review review = null;
        ProductReviewFragment.ReviewFeedback reviewFeedback = null;
        List list2 = null;
        ProductReviewFragment.Summary summary = null;
        ProductReviewFragment.TranslationInfo translationInfo = null;
        ProductReviewFragment.TripSummary tripSummary = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    str = (String) C46463b.m146338b(C46463b.f186407a).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C26215w.f95099a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    reportReview = (ProductReviewFragment.ReportReview) C46463b.m146338b(C46463b.m146339c(C26219y.f95109a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    review = (ProductReviewFragment.Review) C46463b.m146338b(C46463b.m146339c(C26221z.f95114a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    reviewFeedback = (ProductReviewFragment.ReviewFeedback) C46463b.m146338b(C46463b.m146339c(C26152a0.f94778a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C26155b0.f94802a, false, 1, null))).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    summary = (ProductReviewFragment.Summary) C46463b.m146339c(C26158c0.f94811a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    translationInfo = (ProductReviewFragment.TranslationInfo) C46463b.m146338b(C46463b.m146339c(C26161d0.f94828a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 10:
                    tripSummary = (ProductReviewFragment.TripSummary) C46463b.m146338b(C46463b.m146339c(C26164e0.f94837a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson2 == null) {
                        C46471f.m146418a(reader, "id");
                        throw new KotlinNothingValueException();
                    }
                    if (summary != null) {
                        return new ProductReviewFragment(strFromJson, strFromJson2, str, list, reportReview, review, reviewFeedback, list2, summary, translationInfo, tripSummary);
                    }
                    C46471f.m146418a(reader, OTUXParamsKeys.OT_UX_SUMMARY);
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ProductReviewFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("disclaimer");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getDisclaimer());
        writer.mo193593r0("id");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getId());
        writer.mo193593r0("impressionAnalytics");
        C46463b.m146338b(interfaceC46460a).toJson(writer, customScalarAdapters, value.getImpressionAnalytics());
        writer.mo193593r0("managementResponses");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C26215w.f95099a, true))).toJson(writer, customScalarAdapters, value.m77751d());
        writer.mo193593r0("reportReview");
        C46463b.m146338b(C46463b.m146339c(C26219y.f95109a, true)).toJson(writer, customScalarAdapters, value.getReportReview());
        writer.mo193593r0(Navigation.NAV_CUSTOMER_RECOMMENDATION);
        C46463b.m146338b(C46463b.m146339c(C26221z.f95114a, true)).toJson(writer, customScalarAdapters, value.getReview());
        writer.mo193593r0("reviewFeedback");
        C46463b.m146338b(C46463b.m146339c(C26152a0.f94778a, true)).toJson(writer, customScalarAdapters, value.getReviewFeedback());
        writer.mo193593r0("sentiments");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C26155b0.f94802a, false, 1, null))).toJson(writer, customScalarAdapters, value.m77755h());
        writer.mo193593r0(OTUXParamsKeys.OT_UX_SUMMARY);
        C46463b.m146339c(C26158c0.f94811a, true).toJson(writer, customScalarAdapters, value.getSummary());
        writer.mo193593r0("translationInfo");
        C46463b.m146338b(C46463b.m146339c(C26161d0.f94828a, true)).toJson(writer, customScalarAdapters, value.getTranslationInfo());
        writer.mo193593r0("tripSummary");
        C46463b.m146338b(C46463b.m146339c(C26164e0.f94837a, true)).toJson(writer, customScalarAdapters, value.getTripSummary());
    }
}

package e00;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import d00.ProductRatingSummaryQuery;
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

/* compiled from: ProductRatingSummaryQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Le00/v;", "Lma/a;", "Ld00/c$o;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ld00/c$o;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ld00/c$o;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: e00.v */
/* loaded from: classes15.dex */
public final class C23776v implements InterfaceC46460a<ProductRatingSummaryQuery.ProductRatingSummary> {

    /* renamed from: a */
    @NotNull
    public static final C23776v f83318a = new C23776v();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("info", OTUXParamsKeys.OT_UX_SUMMARY, "sectionHeadingAccessibilityText", "impressionAnalytics", "experienceScoreInfo", "categorySection");

    /* renamed from: c */
    public static final int f83320c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ProductRatingSummaryQuery.ProductRatingSummary fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        ProductRatingSummaryQuery.Info info = null;
        ProductRatingSummaryQuery.Summary summary = null;
        String strFromJson = null;
        String str = null;
        ProductRatingSummaryQuery.ExperienceScoreInfo experienceScoreInfo = null;
        ProductRatingSummaryQuery.CategorySection categorySection = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                info = (ProductRatingSummaryQuery.Info) C46463b.m146338b(C46463b.m146340d(C23771q.f83303a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                summary = (ProductRatingSummaryQuery.Summary) C46463b.m146340d(C23777w.f83321a, false, 1, null).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                str = (String) C46463b.m146338b(C46463b.f186407a).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                experienceScoreInfo = (ProductRatingSummaryQuery.ExperienceScoreInfo) C46463b.m146338b(C46463b.m146340d(C23766l.f83288a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                categorySection = (ProductRatingSummaryQuery.CategorySection) C46463b.m146338b(C46463b.m146339c(C23760i.f83274a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (summary != null) {
            return new ProductRatingSummaryQuery.ProductRatingSummary(info, summary, strFromJson, str, experienceScoreInfo, categorySection);
        }
        C46471f.m146418a(reader, OTUXParamsKeys.OT_UX_SUMMARY);
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ProductRatingSummaryQuery.ProductRatingSummary value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("info");
        C46463b.m146338b(C46463b.m146340d(C23771q.f83303a, false, 1, null)).toJson(writer, customScalarAdapters, value.getInfo());
        writer.mo193593r0(OTUXParamsKeys.OT_UX_SUMMARY);
        C46463b.m146340d(C23777w.f83321a, false, 1, null).toJson(writer, customScalarAdapters, value.getSummary());
        writer.mo193593r0("sectionHeadingAccessibilityText");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getSectionHeadingAccessibilityText());
        writer.mo193593r0("impressionAnalytics");
        C46463b.m146338b(C46463b.f186407a).toJson(writer, customScalarAdapters, value.getImpressionAnalytics());
        writer.mo193593r0("experienceScoreInfo");
        C46463b.m146338b(C46463b.m146340d(C23766l.f83288a, false, 1, null)).toJson(writer, customScalarAdapters, value.getExperienceScoreInfo());
        writer.mo193593r0("categorySection");
        C46463b.m146338b(C46463b.m146339c(C23760i.f83274a, true)).toJson(writer, customScalarAdapters, value.getCategorySection());
    }
}

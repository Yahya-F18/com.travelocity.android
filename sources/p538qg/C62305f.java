package p538qg;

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
import p538qg.PropertyReviewSummary;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: PropertyReviewSummaryImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lqg/f;", "Lma/a;", "Lqg/a;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lqg/a;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lqg/a;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qg.f */
/* loaded from: classes13.dex */
public final class C62305f implements InterfaceC46460a<PropertyReviewSummary> {

    /* renamed from: a */
    @NotNull
    public static final C62305f f248243a = new C62305f();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("reviewSummaryDetails", "overallScoreWithDescriptionA11y", "propertyId", "reviewDisclaimer", "reviewDisclaimerUrl", "propertyReviewCountDetails", "totalCount");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public PropertyReviewSummary fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        List list = null;
        PropertyReviewSummary.OverallScoreWithDescriptionA11y overallScoreWithDescriptionA11y = null;
        String strFromJson = null;
        String strFromJson2 = null;
        PropertyReviewSummary.ReviewDisclaimerUrl reviewDisclaimerUrl = null;
        PropertyReviewSummary.PropertyReviewCountDetails propertyReviewCountDetails = null;
        PropertyReviewSummary.TotalCount totalCount = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C62307h.f248247a, false, 1, null))).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    overallScoreWithDescriptionA11y = (PropertyReviewSummary.OverallScoreWithDescriptionA11y) C46463b.m146338b(C46463b.m146340d(C62303d.f248239a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    reviewDisclaimerUrl = (PropertyReviewSummary.ReviewDisclaimerUrl) C46463b.m146338b(C46463b.m146340d(C62306g.f248245a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    propertyReviewCountDetails = (PropertyReviewSummary.PropertyReviewCountDetails) C46463b.m146338b(C46463b.m146340d(C62304e.f248241a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    totalCount = (PropertyReviewSummary.TotalCount) C46463b.m146340d(C62308i.f248249a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "propertyId");
                        throw new KotlinNothingValueException();
                    }
                    if (totalCount != null) {
                        return new PropertyReviewSummary(list, overallScoreWithDescriptionA11y, strFromJson, strFromJson2, reviewDisclaimerUrl, propertyReviewCountDetails, totalCount);
                    }
                    C46471f.m146418a(reader, "totalCount");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PropertyReviewSummary value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("reviewSummaryDetails");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C62307h.f248247a, false, 1, null))).toJson(writer, customScalarAdapters, value.m194116f());
        writer.mo193593r0("overallScoreWithDescriptionA11y");
        C46463b.m146338b(C46463b.m146340d(C62303d.f248239a, false, 1, null)).toJson(writer, customScalarAdapters, value.getOverallScoreWithDescriptionA11y());
        writer.mo193593r0("propertyId");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getPropertyId());
        writer.mo193593r0("reviewDisclaimer");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getReviewDisclaimer());
        writer.mo193593r0("reviewDisclaimerUrl");
        C46463b.m146338b(C46463b.m146340d(C62306g.f248245a, false, 1, null)).toJson(writer, customScalarAdapters, value.getReviewDisclaimerUrl());
        writer.mo193593r0("propertyReviewCountDetails");
        C46463b.m146338b(C46463b.m146340d(C62304e.f248241a, false, 1, null)).toJson(writer, customScalarAdapters, value.getPropertyReviewCountDetails());
        writer.mo193593r0("totalCount");
        C46463b.m146340d(C62308i.f248249a, false, 1, null).toJson(writer, customScalarAdapters, value.getTotalCount());
    }
}

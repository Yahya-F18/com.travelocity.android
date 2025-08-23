package sy;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46496r0;
import ma.InterfaceC46460a;
import md0.x53;
import nd0.C54045br;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import sy.PropertyDetailsReviewSummary;

/* compiled from: PropertyDetailsReviewSummaryImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lsy/aj;", "Lma/a;", "Lsy/ui$e;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lsy/ui$e;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lsy/ui$e;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sy.aj */
/* loaded from: classes15.dex */
public final class C70253aj implements InterfaceC46460a<PropertyDetailsReviewSummary.ReviewSummary> {

    /* renamed from: a */
    @NotNull
    public static final C70253aj f281443a = new C70253aj();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("overallScoreWithDescriptionA11y", "reviewDisclaimerHeading", "reviewDisclaimerLabel", "reviewDisclaimerAccessibilityLabel", "reviewDisclaimerValues", "strategy");

    /* renamed from: c */
    public static final int f281445c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public PropertyDetailsReviewSummary.ReviewSummary fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        PropertyDetailsReviewSummary.OverallScoreWithDescriptionA11y overallScoreWithDescriptionA11y = null;
        String strFromJson = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        List list = null;
        x53 x53Var = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                overallScoreWithDescriptionA11y = (PropertyDetailsReviewSummary.OverallScoreWithDescriptionA11y) C46463b.m146338b(C46463b.m146340d(C71069wi.f284840a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                strFromJson3 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C71180zi.f285224a, false, 1, null))).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    return new PropertyDetailsReviewSummary.ReviewSummary(overallScoreWithDescriptionA11y, strFromJson, strFromJson2, strFromJson3, list, x53Var);
                }
                x53Var = (x53) C46463b.m146338b(C54045br.f216433a).fromJson(reader, customScalarAdapters);
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PropertyDetailsReviewSummary.ReviewSummary value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("overallScoreWithDescriptionA11y");
        C46463b.m146338b(C46463b.m146340d(C71069wi.f284840a, false, 1, null)).toJson(writer, customScalarAdapters, value.getOverallScoreWithDescriptionA11y());
        writer.mo193593r0("reviewDisclaimerHeading");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getReviewDisclaimerHeading());
        writer.mo193593r0("reviewDisclaimerLabel");
        c46496r0.toJson(writer, customScalarAdapters, value.getReviewDisclaimerLabel());
        writer.mo193593r0("reviewDisclaimerAccessibilityLabel");
        c46496r0.toJson(writer, customScalarAdapters, value.getReviewDisclaimerAccessibilityLabel());
        writer.mo193593r0("reviewDisclaimerValues");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C71180zi.f285224a, false, 1, null))).toJson(writer, customScalarAdapters, value.m222154e());
        writer.mo193593r0("strategy");
        C46463b.m146338b(C54045br.f216433a).toJson(writer, customScalarAdapters, value.getStrategy());
    }
}

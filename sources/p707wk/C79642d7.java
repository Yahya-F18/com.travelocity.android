package p707wk;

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
import p707wk.ActivityReviewSummary;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: ActivityReviewSummaryImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lwk/d7;", "Lma/a;", "Lwk/c7;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lwk/c7;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lwk/c7;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wk.d7 */
/* loaded from: classes13.dex */
public final class C79642d7 implements InterfaceC46460a<ActivityReviewSummary> {

    /* renamed from: a */
    @NotNull
    public static final C79642d7 f328706a = new C79642d7();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("averageScore", "reviewSuperlative", "disclaimer", "reviewCountMessage");

    /* renamed from: c */
    public static final int f328708c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ActivityReviewSummary fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        ActivityReviewSummary.AverageScore averageScore = null;
        ActivityReviewSummary.ReviewSuperlative reviewSuperlative = null;
        ActivityReviewSummary.Disclaimer disclaimer = null;
        String strFromJson = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                averageScore = (ActivityReviewSummary.AverageScore) C46463b.m146339c(C79656e7.f328753a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                reviewSuperlative = (ActivityReviewSummary.ReviewSuperlative) C46463b.m146338b(C46463b.m146339c(C79684g7.f328867a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                disclaimer = (ActivityReviewSummary.Disclaimer) C46463b.m146338b(C46463b.m146339c(C79670f7.f328823a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 3) {
                    break;
                }
                strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            }
        }
        if (averageScore != null) {
            return new ActivityReviewSummary(averageScore, reviewSuperlative, disclaimer, strFromJson);
        }
        C46471f.m146418a(reader, "averageScore");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ActivityReviewSummary value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("averageScore");
        C46463b.m146339c(C79656e7.f328753a, true).toJson(writer, customScalarAdapters, value.getAverageScore());
        writer.mo193593r0("reviewSuperlative");
        C46463b.m146338b(C46463b.m146339c(C79684g7.f328867a, true)).toJson(writer, customScalarAdapters, value.getReviewSuperlative());
        writer.mo193593r0("disclaimer");
        C46463b.m146338b(C46463b.m146339c(C79670f7.f328823a, true)).toJson(writer, customScalarAdapters, value.getDisclaimer());
        writer.mo193593r0("reviewCountMessage");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getReviewCountMessage());
    }
}

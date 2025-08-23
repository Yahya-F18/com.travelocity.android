package p475of;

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
import p475of.Activity;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: ActivityImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lof/z;", "Lma/a;", "Lof/a$r;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lof/a$r;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lof/a$r;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: of.z */
/* loaded from: classes13.dex */
public final class C57450z implements InterfaceC46460a<Activity.ReviewSummary> {

    /* renamed from: a */
    @NotNull
    public static final C57450z f228286a = new C57450z();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("score", "averageScorePhraseParts", "disclaimer", "reviewRatingBadge", "reviewSuperlative", "total");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Activity.ReviewSummary fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Activity.Score score = null;
        List list = null;
        Activity.Disclaimer disclaimer = null;
        Activity.ReviewRatingBadge reviewRatingBadge = null;
        Activity.ReviewSuperlative reviewSuperlative = null;
        String strFromJson = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                score = (Activity.Score) C46463b.m146340d(C57413c0.f228188a, false, 1, null).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C57424i.f228229a, true))).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                disclaimer = (Activity.Disclaimer) C46463b.m146338b(C46463b.m146339c(C57434n.f228249a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                reviewRatingBadge = (Activity.ReviewRatingBadge) C46463b.m146338b(C46463b.m146339c(C57449y.f228284a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                reviewSuperlative = (Activity.ReviewSuperlative) C46463b.m146338b(C46463b.m146339c(C57409a0.f228173a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            }
        }
        if (score == null) {
            C46471f.m146418a(reader, "score");
            throw new KotlinNothingValueException();
        }
        if (strFromJson != null) {
            return new Activity.ReviewSummary(score, list, disclaimer, reviewRatingBadge, reviewSuperlative, strFromJson);
        }
        C46471f.m146418a(reader, "total");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull Activity.ReviewSummary value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("score");
        C46463b.m146340d(C57413c0.f228188a, false, 1, null).toJson(writer, customScalarAdapters, value.getScore());
        writer.mo193593r0("averageScorePhraseParts");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C57424i.f228229a, true))).toJson(writer, customScalarAdapters, value.m179332a());
        writer.mo193593r0("disclaimer");
        C46463b.m146338b(C46463b.m146339c(C57434n.f228249a, true)).toJson(writer, customScalarAdapters, value.getDisclaimer());
        writer.mo193593r0("reviewRatingBadge");
        C46463b.m146338b(C46463b.m146339c(C57449y.f228284a, true)).toJson(writer, customScalarAdapters, value.getReviewRatingBadge());
        writer.mo193593r0("reviewSuperlative");
        C46463b.m146338b(C46463b.m146339c(C57409a0.f228173a, true)).toJson(writer, customScalarAdapters, value.getReviewSuperlative());
        writer.mo193593r0("total");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getTotal());
    }
}

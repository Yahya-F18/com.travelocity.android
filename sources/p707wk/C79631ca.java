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
import p707wk.ActivityTile;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: ActivityTileImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lwk/ca;", "Lma/a;", "Lwk/p8$p;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lwk/p8$p;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lwk/p8$p;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wk.ca */
/* loaded from: classes13.dex */
public final class C79631ca implements InterfaceC46460a<ActivityTile.ReviewSummary> {

    /* renamed from: a */
    @NotNull
    public static final C79631ca f328591a = new C79631ca();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("averageScore", "averageScorePhraseParts", "total", "reviewCountMessage", "disclaimer", "reviewRatingBadge", "reviewSuperlative");

    /* renamed from: c */
    public static final int f328593c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ActivityTile.ReviewSummary fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        ActivityTile.AverageScore averageScore = null;
        List list = null;
        String strFromJson = null;
        String strFromJson2 = null;
        ActivityTile.Disclaimer disclaimer = null;
        ActivityTile.ReviewRatingBadge reviewRatingBadge = null;
        ActivityTile.ReviewSuperlative reviewSuperlative = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    averageScore = (ActivityTile.AverageScore) C46463b.m146339c(C79798o9.f329292a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C79812p9.f329400a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    disclaimer = (ActivityTile.Disclaimer) C46463b.m146338b(C46463b.m146339c(C79852s9.f329614a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    reviewRatingBadge = (ActivityTile.ReviewRatingBadge) C46463b.m146338b(C46463b.m146339c(C79617ba.f328533a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    reviewSuperlative = (ActivityTile.ReviewSuperlative) C46463b.m146338b(C46463b.m146339c(C79645da.f328714a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (averageScore == null) {
                        C46471f.m146418a(reader, "averageScore");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson != null) {
                        return new ActivityTile.ReviewSummary(averageScore, list, strFromJson, strFromJson2, disclaimer, reviewRatingBadge, reviewSuperlative);
                    }
                    C46471f.m146418a(reader, "total");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ActivityTile.ReviewSummary value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("averageScore");
        C46463b.m146339c(C79798o9.f329292a, true).toJson(writer, customScalarAdapters, value.getAverageScore());
        writer.mo193593r0("averageScorePhraseParts");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C79812p9.f329400a, true))).toJson(writer, customScalarAdapters, value.m251736b());
        writer.mo193593r0("total");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getTotal());
        writer.mo193593r0("reviewCountMessage");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getReviewCountMessage());
        writer.mo193593r0("disclaimer");
        C46463b.m146338b(C46463b.m146339c(C79852s9.f329614a, true)).toJson(writer, customScalarAdapters, value.getDisclaimer());
        writer.mo193593r0("reviewRatingBadge");
        C46463b.m146338b(C46463b.m146339c(C79617ba.f328533a, true)).toJson(writer, customScalarAdapters, value.getReviewRatingBadge());
        writer.mo193593r0("reviewSuperlative");
        C46463b.m146338b(C46463b.m146339c(C79645da.f328714a, true)).toJson(writer, customScalarAdapters, value.getReviewSuperlative());
    }
}

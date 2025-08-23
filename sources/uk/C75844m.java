package uk;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import uk.ActivityCardReviewsRatingContentFragment;

/* compiled from: ActivityCardReviewsRatingContentFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Luk/m;", "Lma/a;", "Luk/l;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Luk/l;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Luk/l;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: uk.m */
/* loaded from: classes13.dex */
public final class C75844m implements InterfaceC46460a<ActivityCardReviewsRatingContentFragment> {

    /* renamed from: a */
    @NotNull
    public static final C75844m f307194a = new C75844m();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("disclaimer", "primary", "secondaries", "reviewRatingBadge", "reviewSuperlative");

    /* renamed from: c */
    public static final int f307196c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ActivityCardReviewsRatingContentFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        ActivityCardReviewsRatingContentFragment.Disclaimer disclaimer = null;
        ActivityCardReviewsRatingContentFragment.Primary primary = null;
        List list = null;
        ActivityCardReviewsRatingContentFragment.ReviewRatingBadge reviewRatingBadge = null;
        ActivityCardReviewsRatingContentFragment.ReviewSuperlative reviewSuperlative = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                disclaimer = (ActivityCardReviewsRatingContentFragment.Disclaimer) C46463b.m146338b(C46463b.m146339c(C75846n.f307200a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                primary = (ActivityCardReviewsRatingContentFragment.Primary) C46463b.m146338b(C46463b.m146339c(C75848o.f307211a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C75854r.f307231a, true))).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                reviewRatingBadge = (ActivityCardReviewsRatingContentFragment.ReviewRatingBadge) C46463b.m146338b(C46463b.m146339c(C75850p.f307217a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    return new ActivityCardReviewsRatingContentFragment(disclaimer, primary, list, reviewRatingBadge, reviewSuperlative);
                }
                reviewSuperlative = (ActivityCardReviewsRatingContentFragment.ReviewSuperlative) C46463b.m146338b(C46463b.m146339c(C75852q.f307225a, true)).fromJson(reader, customScalarAdapters);
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ActivityCardReviewsRatingContentFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("disclaimer");
        C46463b.m146338b(C46463b.m146339c(C75846n.f307200a, true)).toJson(writer, customScalarAdapters, value.getDisclaimer());
        writer.mo193593r0("primary");
        C46463b.m146338b(C46463b.m146339c(C75848o.f307211a, true)).toJson(writer, customScalarAdapters, value.getPrimary());
        writer.mo193593r0("secondaries");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C75854r.f307231a, true))).toJson(writer, customScalarAdapters, value.m237578e());
        writer.mo193593r0("reviewRatingBadge");
        C46463b.m146338b(C46463b.m146339c(C75850p.f307217a, true)).toJson(writer, customScalarAdapters, value.getReviewRatingBadge());
        writer.mo193593r0("reviewSuperlative");
        C46463b.m146338b(C46463b.m146339c(C75852q.f307225a, true)).toJson(writer, customScalarAdapters, value.getReviewSuperlative());
    }
}

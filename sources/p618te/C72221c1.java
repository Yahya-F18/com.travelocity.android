package p618te;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import p618te.DynamicCardCompositionFragment;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: DynamicCardCompositionFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lte/c1;", "Lma/a;", "Lte/a1;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lte/a1;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lte/a1;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: te.c1 */
/* loaded from: classes13.dex */
public final class C72221c1 implements InterfaceC46460a<DynamicCardCompositionFragment> {

    /* renamed from: a */
    @NotNull
    public static final C72221c1 f289699a = new C72221c1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("rating", "progressBar", "stepIndicator", "starRatingAndDetails", "title");

    /* renamed from: c */
    public static final int f289701c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public DynamicCardCompositionFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        DynamicCardCompositionFragment.Rating rating = null;
        DynamicCardCompositionFragment.ProgressBar progressBar = null;
        DynamicCardCompositionFragment.StepIndicator stepIndicator = null;
        DynamicCardCompositionFragment.StarRatingAndDetails starRatingAndDetails = null;
        DynamicCardCompositionFragment.Title title = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                rating = (DynamicCardCompositionFragment.Rating) C46463b.m146338b(C46463b.m146340d(C72265g1.f289861a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                progressBar = (DynamicCardCompositionFragment.ProgressBar) C46463b.m146338b(C46463b.m146340d(C72254f1.f289828a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                stepIndicator = (DynamicCardCompositionFragment.StepIndicator) C46463b.m146338b(C46463b.m146340d(C72298j1.f290053a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                starRatingAndDetails = (DynamicCardCompositionFragment.StarRatingAndDetails) C46463b.m146338b(C46463b.m146340d(C72276h1.f289909a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    return new DynamicCardCompositionFragment(rating, progressBar, stepIndicator, starRatingAndDetails, title);
                }
                title = (DynamicCardCompositionFragment.Title) C46463b.m146338b(C46463b.m146340d(C72309k1.f290116a, false, 1, null)).fromJson(reader, customScalarAdapters);
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull DynamicCardCompositionFragment value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("rating");
        C46463b.m146338b(C46463b.m146340d(C72265g1.f289861a, false, 1, null)).toJson(writer, customScalarAdapters, value.getRating());
        writer.mo193593r0("progressBar");
        C46463b.m146338b(C46463b.m146340d(C72254f1.f289828a, false, 1, null)).toJson(writer, customScalarAdapters, value.getProgressBar());
        writer.mo193593r0("stepIndicator");
        C46463b.m146338b(C46463b.m146340d(C72298j1.f290053a, false, 1, null)).toJson(writer, customScalarAdapters, value.getStepIndicator());
        writer.mo193593r0("starRatingAndDetails");
        C46463b.m146338b(C46463b.m146340d(C72276h1.f289909a, false, 1, null)).toJson(writer, customScalarAdapters, value.getStarRatingAndDetails());
        writer.mo193593r0("title");
        C46463b.m146338b(C46463b.m146340d(C72309k1.f290116a, false, 1, null)).toJson(writer, customScalarAdapters, value.getTitle());
    }
}

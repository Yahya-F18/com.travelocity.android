package ac;

import ac.AffiliatesHeroCarouselVideoItemFragment;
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
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: AffiliatesHeroCarouselVideoItemFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lac/h4;", "Lma/a;", "Lac/g4;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lac/g4;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lac/g4;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ac.h4 */
/* loaded from: classes12.dex */
public final class C0500h4 implements InterfaceC46460a<AffiliatesHeroCarouselVideoItemFragment> {

    /* renamed from: a */
    @NotNull
    public static final C0500h4 f2458a = new C0500h4();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("prevAction", "nextAction", "video");

    /* renamed from: c */
    public static final int f2460c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AffiliatesHeroCarouselVideoItemFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        AffiliatesHeroCarouselVideoItemFragment.PrevAction prevAction = null;
        AffiliatesHeroCarouselVideoItemFragment.NextAction nextAction = null;
        AffiliatesHeroCarouselVideoItemFragment.Video video = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                prevAction = (AffiliatesHeroCarouselVideoItemFragment.PrevAction) C46463b.m146338b(C46463b.m146339c(C0516j4.f2512a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                nextAction = (AffiliatesHeroCarouselVideoItemFragment.NextAction) C46463b.m146338b(C46463b.m146339c(C0508i4.f2488a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 2) {
                    break;
                }
                video = (AffiliatesHeroCarouselVideoItemFragment.Video) C46463b.m146339c(C0524k4.f2540a, true).fromJson(reader, customScalarAdapters);
            }
        }
        if (video != null) {
            return new AffiliatesHeroCarouselVideoItemFragment(prevAction, nextAction, video);
        }
        C46471f.m146418a(reader, "video");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull AffiliatesHeroCarouselVideoItemFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("prevAction");
        C46463b.m146338b(C46463b.m146339c(C0516j4.f2512a, true)).toJson(writer, customScalarAdapters, value.getPrevAction());
        writer.mo193593r0("nextAction");
        C46463b.m146338b(C46463b.m146339c(C0508i4.f2488a, true)).toJson(writer, customScalarAdapters, value.getNextAction());
        writer.mo193593r0("video");
        C46463b.m146339c(C0524k4.f2540a, true).toJson(writer, customScalarAdapters, value.getVideo());
    }
}

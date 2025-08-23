package p707wk;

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
import p707wk.ActivityTileFragment;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: ActivityTileFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lwk/z8;", "Lma/a;", "Lwk/q8$h;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lwk/q8$h;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lwk/q8$h;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wk.z8 */
/* loaded from: classes13.dex */
public final class C79942z8 implements InterfaceC46460a<ActivityTileFragment.Features> {

    /* renamed from: a */
    @NotNull
    public static final C79942z8 f329939a = new C79942z8();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("selectedOfferDetails", "enhancedCleaningFeature", "freeCancellationFeature", "pinnedTopBottom");

    /* renamed from: c */
    public static final int f329941c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ActivityTileFragment.Features fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        List list = null;
        ActivityTileFragment.EnhancedCleaningFeature enhancedCleaningFeature = null;
        ActivityTileFragment.FreeCancellationFeature freeCancellationFeature = null;
        ActivityTileFragment.PinnedTopBottom pinnedTopBottom = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C79714i9.f328983a, true))).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                enhancedCleaningFeature = (ActivityTileFragment.EnhancedCleaningFeature) C46463b.m146338b(C46463b.m146339c(C79929y8.f329901a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                freeCancellationFeature = (ActivityTileFragment.FreeCancellationFeature) C46463b.m146338b(C46463b.m146339c(C79602a9.f328467a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 3) {
                    return new ActivityTileFragment.Features(list, enhancedCleaningFeature, freeCancellationFeature, pinnedTopBottom);
                }
                pinnedTopBottom = (ActivityTileFragment.PinnedTopBottom) C46463b.m146338b(C46463b.m146340d(C79644d9.f328711a, false, 1, null)).fromJson(reader, customScalarAdapters);
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ActivityTileFragment.Features value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("selectedOfferDetails");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C79714i9.f328983a, true))).toJson(writer, customScalarAdapters, value.m251825d());
        writer.mo193593r0("enhancedCleaningFeature");
        C46463b.m146338b(C46463b.m146339c(C79929y8.f329901a, true)).toJson(writer, customScalarAdapters, value.getEnhancedCleaningFeature());
        writer.mo193593r0("freeCancellationFeature");
        C46463b.m146338b(C46463b.m146339c(C79602a9.f328467a, true)).toJson(writer, customScalarAdapters, value.getFreeCancellationFeature());
        writer.mo193593r0("pinnedTopBottom");
        C46463b.m146338b(C46463b.m146340d(C79644d9.f328711a, false, 1, null)).toJson(writer, customScalarAdapters, value.getPinnedTopBottom());
    }
}

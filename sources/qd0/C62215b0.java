package qd0;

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
import qd0.VideoExperienceImmersiveInteractionAnalyticsV2VideosCarousalFragment;

/* compiled from: VideoExperienceImmersiveInteractionAnalyticsV2VideosCarousalFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lqd0/b0;", "Lma/a;", "Lqd0/y;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lqd0/y;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lqd0/y;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qd0.b0 */
/* loaded from: classes17.dex */
public final class C62215b0 implements InterfaceC46460a<VideoExperienceImmersiveInteractionAnalyticsV2VideosCarousalFragment> {

    /* renamed from: a */
    @NotNull
    public static final C62215b0 f247674a = new C62215b0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("scrollRight", "scrollLeft", "watchAllSelected");

    /* renamed from: c */
    public static final int f247676c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public VideoExperienceImmersiveInteractionAnalyticsV2VideosCarousalFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        VideoExperienceImmersiveInteractionAnalyticsV2VideosCarousalFragment.ScrollRight scrollRight = null;
        VideoExperienceImmersiveInteractionAnalyticsV2VideosCarousalFragment.ScrollLeft scrollLeft = null;
        VideoExperienceImmersiveInteractionAnalyticsV2VideosCarousalFragment.WatchAllSelected watchAllSelected = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                scrollRight = (VideoExperienceImmersiveInteractionAnalyticsV2VideosCarousalFragment.ScrollRight) C46463b.m146338b(C46463b.m146339c(C62213a0.f247668a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                scrollLeft = (VideoExperienceImmersiveInteractionAnalyticsV2VideosCarousalFragment.ScrollLeft) C46463b.m146338b(C46463b.m146339c(C62242z.f247803a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 2) {
                    return new VideoExperienceImmersiveInteractionAnalyticsV2VideosCarousalFragment(scrollRight, scrollLeft, watchAllSelected);
                }
                watchAllSelected = (VideoExperienceImmersiveInteractionAnalyticsV2VideosCarousalFragment.WatchAllSelected) C46463b.m146338b(C46463b.m146339c(C62217c0.f247680a, true)).fromJson(reader, customScalarAdapters);
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull VideoExperienceImmersiveInteractionAnalyticsV2VideosCarousalFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("scrollRight");
        C46463b.m146338b(C46463b.m146339c(C62213a0.f247668a, true)).toJson(writer, customScalarAdapters, value.getScrollRight());
        writer.mo193593r0("scrollLeft");
        C46463b.m146338b(C46463b.m146339c(C62242z.f247803a, true)).toJson(writer, customScalarAdapters, value.getScrollLeft());
        writer.mo193593r0("watchAllSelected");
        C46463b.m146338b(C46463b.m146339c(C62217c0.f247680a, true)).toJson(writer, customScalarAdapters, value.getWatchAllSelected());
    }
}

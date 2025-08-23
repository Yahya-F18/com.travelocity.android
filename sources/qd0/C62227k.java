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
import qd0.VideoExperienceCarousalImpressesionAnalyticsV2Fragment;

/* compiled from: VideoExperienceCarousalImpressesionAnalyticsV2FragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lqd0/k;", "Lma/a;", "Lqd0/e;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lqd0/e;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lqd0/e;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qd0.k */
/* loaded from: classes17.dex */
public final class C62227k implements InterfaceC46460a<VideoExperienceCarousalImpressesionAnalyticsV2Fragment> {

    /* renamed from: a */
    @NotNull
    public static final C62227k f247722a = new C62227k();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("immersiveViewItemViewedFirstQuartile", "immersiveViewItemViewedFullQuartile", "immersiveViewItemViewedMidQuartile", "immersiveViewItemViewedStartQuartile", "immersiveViewItemViewedThirdQuartile");

    /* renamed from: c */
    public static final int f247724c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public VideoExperienceCarousalImpressesionAnalyticsV2Fragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        VideoExperienceCarousalImpressesionAnalyticsV2Fragment.ImmersiveViewItemViewedFirstQuartile immersiveViewItemViewedFirstQuartile = null;
        VideoExperienceCarousalImpressesionAnalyticsV2Fragment.ImmersiveViewItemViewedFullQuartile immersiveViewItemViewedFullQuartile = null;
        VideoExperienceCarousalImpressesionAnalyticsV2Fragment.ImmersiveViewItemViewedMidQuartile immersiveViewItemViewedMidQuartile = null;
        VideoExperienceCarousalImpressesionAnalyticsV2Fragment.ImmersiveViewItemViewedStartQuartile immersiveViewItemViewedStartQuartile = null;
        VideoExperienceCarousalImpressesionAnalyticsV2Fragment.ImmersiveViewItemViewedThirdQuartile immersiveViewItemViewedThirdQuartile = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                immersiveViewItemViewedFirstQuartile = (VideoExperienceCarousalImpressesionAnalyticsV2Fragment.ImmersiveViewItemViewedFirstQuartile) C46463b.m146338b(C46463b.m146339c(C62222f.f247707a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                immersiveViewItemViewedFullQuartile = (VideoExperienceCarousalImpressesionAnalyticsV2Fragment.ImmersiveViewItemViewedFullQuartile) C46463b.m146338b(C46463b.m146339c(C62223g.f247710a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                immersiveViewItemViewedMidQuartile = (VideoExperienceCarousalImpressesionAnalyticsV2Fragment.ImmersiveViewItemViewedMidQuartile) C46463b.m146338b(C46463b.m146339c(C62224h.f247713a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                immersiveViewItemViewedStartQuartile = (VideoExperienceCarousalImpressesionAnalyticsV2Fragment.ImmersiveViewItemViewedStartQuartile) C46463b.m146338b(C46463b.m146339c(C62225i.f247716a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    return new VideoExperienceCarousalImpressesionAnalyticsV2Fragment(immersiveViewItemViewedFirstQuartile, immersiveViewItemViewedFullQuartile, immersiveViewItemViewedMidQuartile, immersiveViewItemViewedStartQuartile, immersiveViewItemViewedThirdQuartile);
                }
                immersiveViewItemViewedThirdQuartile = (VideoExperienceCarousalImpressesionAnalyticsV2Fragment.ImmersiveViewItemViewedThirdQuartile) C46463b.m146338b(C46463b.m146339c(C62226j.f247719a, true)).fromJson(reader, customScalarAdapters);
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull VideoExperienceCarousalImpressesionAnalyticsV2Fragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("immersiveViewItemViewedFirstQuartile");
        C46463b.m146338b(C46463b.m146339c(C62222f.f247707a, true)).toJson(writer, customScalarAdapters, value.getImmersiveViewItemViewedFirstQuartile());
        writer.mo193593r0("immersiveViewItemViewedFullQuartile");
        C46463b.m146338b(C46463b.m146339c(C62223g.f247710a, true)).toJson(writer, customScalarAdapters, value.getImmersiveViewItemViewedFullQuartile());
        writer.mo193593r0("immersiveViewItemViewedMidQuartile");
        C46463b.m146338b(C46463b.m146339c(C62224h.f247713a, true)).toJson(writer, customScalarAdapters, value.getImmersiveViewItemViewedMidQuartile());
        writer.mo193593r0("immersiveViewItemViewedStartQuartile");
        C46463b.m146338b(C46463b.m146339c(C62225i.f247716a, true)).toJson(writer, customScalarAdapters, value.getImmersiveViewItemViewedStartQuartile());
        writer.mo193593r0("immersiveViewItemViewedThirdQuartile");
        C46463b.m146338b(C46463b.m146339c(C62226j.f247719a, true)).toJson(writer, customScalarAdapters, value.getImmersiveViewItemViewedThirdQuartile());
    }
}

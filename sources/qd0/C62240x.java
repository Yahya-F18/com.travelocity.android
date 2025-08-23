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
import qd0.VideoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment;

/* compiled from: VideoExperienceImmersiveInteractionAnalyticsV2VideoElementFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lqd0/x;", "Lma/a;", "Lqd0/l;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lqd0/l;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lqd0/l;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qd0.x */
/* loaded from: classes17.dex */
public final class C62240x implements InterfaceC46460a<VideoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment> {

    /* renamed from: a */
    @NotNull
    public static final C62240x f247791a = new C62240x();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("carouselItemSelected", "immersiveViewItemClosed", "immersiveViewItemMute", "immersiveViewItemUnmute", "immersiveViewItemPlay", "scrollUp", "scrollDown", "immersiveViewItemPaused", "immersiveViewAvatarSelected", "immersiveViewCallToAction", "moreOptions");

    /* renamed from: c */
    public static final int f247793c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public VideoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        VideoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment.CarouselItemSelected carouselItemSelected = null;
        VideoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment.ImmersiveViewItemClosed immersiveViewItemClosed = null;
        VideoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment.ImmersiveViewItemMute immersiveViewItemMute = null;
        VideoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment.ImmersiveViewItemUnmute immersiveViewItemUnmute = null;
        VideoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment.ImmersiveViewItemPlay immersiveViewItemPlay = null;
        VideoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment.ScrollUp scrollUp = null;
        VideoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment.ScrollDown scrollDown = null;
        VideoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment.ImmersiveViewItemPaused immersiveViewItemPaused = null;
        VideoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment.ImmersiveViewAvatarSelected immersiveViewAvatarSelected = null;
        VideoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment.ImmersiveViewCallToAction immersiveViewCallToAction = null;
        VideoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment.MoreOptions moreOptions = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    carouselItemSelected = (VideoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment.CarouselItemSelected) C46463b.m146338b(C46463b.m146339c(C62229m.f247758a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    immersiveViewItemClosed = (VideoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment.ImmersiveViewItemClosed) C46463b.m146338b(C46463b.m146339c(C62232p.f247767a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    immersiveViewItemMute = (VideoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment.ImmersiveViewItemMute) C46463b.m146338b(C46463b.m146339c(C62233q.f247770a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    immersiveViewItemUnmute = (VideoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment.ImmersiveViewItemUnmute) C46463b.m146338b(C46463b.m146339c(C62236t.f247779a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    immersiveViewItemPlay = (VideoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment.ImmersiveViewItemPlay) C46463b.m146338b(C46463b.m146339c(C62235s.f247776a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    scrollUp = (VideoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment.ScrollUp) C46463b.m146338b(C46463b.m146339c(C62239w.f247788a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    scrollDown = (VideoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment.ScrollDown) C46463b.m146338b(C46463b.m146339c(C62238v.f247785a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    immersiveViewItemPaused = (VideoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment.ImmersiveViewItemPaused) C46463b.m146338b(C46463b.m146339c(C62234r.f247773a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    immersiveViewAvatarSelected = (VideoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment.ImmersiveViewAvatarSelected) C46463b.m146338b(C46463b.m146339c(C62230n.f247761a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    immersiveViewCallToAction = (VideoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment.ImmersiveViewCallToAction) C46463b.m146338b(C46463b.m146339c(C62231o.f247764a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 10:
                    moreOptions = (VideoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment.MoreOptions) C46463b.m146338b(C46463b.m146339c(C62237u.f247782a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    return new VideoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment(carouselItemSelected, immersiveViewItemClosed, immersiveViewItemMute, immersiveViewItemUnmute, immersiveViewItemPlay, scrollUp, scrollDown, immersiveViewItemPaused, immersiveViewAvatarSelected, immersiveViewCallToAction, moreOptions);
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull VideoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("carouselItemSelected");
        C46463b.m146338b(C46463b.m146339c(C62229m.f247758a, true)).toJson(writer, customScalarAdapters, value.getCarouselItemSelected());
        writer.mo193593r0("immersiveViewItemClosed");
        C46463b.m146338b(C46463b.m146339c(C62232p.f247767a, true)).toJson(writer, customScalarAdapters, value.getImmersiveViewItemClosed());
        writer.mo193593r0("immersiveViewItemMute");
        C46463b.m146338b(C46463b.m146339c(C62233q.f247770a, true)).toJson(writer, customScalarAdapters, value.getImmersiveViewItemMute());
        writer.mo193593r0("immersiveViewItemUnmute");
        C46463b.m146338b(C46463b.m146339c(C62236t.f247779a, true)).toJson(writer, customScalarAdapters, value.getImmersiveViewItemUnmute());
        writer.mo193593r0("immersiveViewItemPlay");
        C46463b.m146338b(C46463b.m146339c(C62235s.f247776a, true)).toJson(writer, customScalarAdapters, value.getImmersiveViewItemPlay());
        writer.mo193593r0("scrollUp");
        C46463b.m146338b(C46463b.m146339c(C62239w.f247788a, true)).toJson(writer, customScalarAdapters, value.getScrollUp());
        writer.mo193593r0("scrollDown");
        C46463b.m146338b(C46463b.m146339c(C62238v.f247785a, true)).toJson(writer, customScalarAdapters, value.getScrollDown());
        writer.mo193593r0("immersiveViewItemPaused");
        C46463b.m146338b(C46463b.m146339c(C62234r.f247773a, true)).toJson(writer, customScalarAdapters, value.getImmersiveViewItemPaused());
        writer.mo193593r0("immersiveViewAvatarSelected");
        C46463b.m146338b(C46463b.m146339c(C62230n.f247761a, true)).toJson(writer, customScalarAdapters, value.getImmersiveViewAvatarSelected());
        writer.mo193593r0("immersiveViewCallToAction");
        C46463b.m146338b(C46463b.m146339c(C62231o.f247764a, true)).toJson(writer, customScalarAdapters, value.getImmersiveViewCallToAction());
        writer.mo193593r0("moreOptions");
        C46463b.m146338b(C46463b.m146339c(C62237u.f247782a, true)).toJson(writer, customScalarAdapters, value.getMoreOptions());
    }
}

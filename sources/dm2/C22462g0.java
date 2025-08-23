package dm2;

import androidx.media3.common.PlaybackException;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import fm2.AbstractC27554c;
import gm2.EnumC30365s;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p214em.ProductVideoInfo;
import p425m5.InterfaceC46184b;
import tz2.InterfaceC74590v;

/* compiled from: VideoPlaybackEventAnalyticsListner.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0014\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR#\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!¨\u0006\""}, m122960d2 = {"Ldm2/g0;", "Lm5/b;", "Lem/s;", "videoInfo", "Ltz2/v;", "tracking", "Lkotlin/Function1;", "Lfm2/c;", "", "actionHandler", "<init>", "(Lem/s;Ltz2/v;Lkotlin/jvm/functions/Function1;)V", "Lm5/b$a;", "eventTime", "", "isPlaying", "k0", "(Lm5/b$a;Z)V", "Landroidx/media3/common/PlaybackException;", "error", "W", "(Lm5/b$a;Landroidx/media3/common/PlaybackException;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lem/s;", "getVideoInfo", "()Lem/s;", "b", "Ltz2/v;", "getTracking", "()Ltz2/v;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lkotlin/jvm/functions/Function1;", "getActionHandler", "()Lkotlin/jvm/functions/Function1;", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dm2.g0 */
/* loaded from: classes2.dex */
public final class C22462g0 implements InterfaceC46184b {

    /* renamed from: a, reason: from kotlin metadata */
    public final ProductVideoInfo videoInfo;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74590v tracking;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Function1<AbstractC27554c, Unit> actionHandler;

    /* JADX WARN: Multi-variable type inference failed */
    public C22462g0(ProductVideoInfo productVideoInfo, @NotNull InterfaceC74590v tracking, @NotNull Function1<? super AbstractC27554c, Unit> actionHandler) {
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        this.videoInfo = productVideoInfo;
        this.tracking = tracking;
        this.actionHandler = actionHandler;
    }

    @Override // p425m5.InterfaceC46184b
    /* renamed from: W */
    public void mo65635W(@NotNull InterfaceC46184b.a eventTime, @NotNull PlaybackException error) {
        Intrinsics.checkNotNullParameter(eventTime, "eventTime");
        Intrinsics.checkNotNullParameter(error, "error");
        super.mo65635W(eventTime, error);
        Function1<AbstractC27554c, Unit> function1 = this.actionHandler;
        ProductVideoInfo productVideoInfo = this.videoInfo;
        String strM65645i = productVideoInfo != null ? C22464h0.m65645i(productVideoInfo) : null;
        String strM18856a = error.m18856a();
        Throwable cause = error.getCause();
        function1.invoke(new AbstractC27554c.ProductGalleryVideoTracking(strM65645i, "Single Image View", strM18856a, cause != null ? cause.getMessage() : null, EnumC30365s.f113631i));
    }

    @Override // p425m5.InterfaceC46184b
    /* renamed from: k0 */
    public void mo65636k0(@NotNull InterfaceC46184b.a eventTime, boolean isPlaying) {
        Intrinsics.checkNotNullParameter(eventTime, "eventTime");
        super.mo65636k0(eventTime, isPlaying);
        if (isPlaying) {
            Function1<AbstractC27554c, Unit> function1 = this.actionHandler;
            ProductVideoInfo productVideoInfo = this.videoInfo;
            function1.invoke(new AbstractC27554c.ProductGalleryVideoTracking(productVideoInfo != null ? C22464h0.m65647k(productVideoInfo) : null, "Single Image View", null, null, EnumC30365s.f113627e, 12, null));
        } else {
            Function1<AbstractC27554c, Unit> function12 = this.actionHandler;
            EnumC30365s enumC30365s = EnumC30365s.f113628f;
            ProductVideoInfo productVideoInfo2 = this.videoInfo;
            function12.invoke(new AbstractC27554c.ProductGalleryVideoTracking(productVideoInfo2 != null ? C22464h0.m65646j(productVideoInfo2) : null, "Single Image View", null, null, enumC30365s, 12, null));
        }
    }
}

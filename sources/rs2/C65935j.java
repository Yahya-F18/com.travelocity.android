package rs2;

import androidx.media3.exoplayer.C4347g2;
import androidx.media3.exoplayer.InterfaceC4371k;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.safetynet.SafetyNetStatusCodes;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p425m5.InterfaceC46184b;
import rs2.AbstractC65936k;

/* compiled from: MeSoExoPlayerAnalyticsListener.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0014\b\u0007\u0018\u00002\u00020\u0001B]\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\t\u0012\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\n0\u000e¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001b\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u001c\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010$R\u001c\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010&R \u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\n0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006*"}, m122960d2 = {"Lrs2/j;", "Lm5/b;", "Landroidx/media3/exoplayer/k;", "player", "", "Lrs2/k;", "playbackUpdateMessagesList", "Lrs2/m;", "meSoVideoEventsListener", "Lkotlin/Function0;", "", "onFirstLoopStarted", "", "getCompletedLoops", "Lkotlin/Function1;", "setCompletedLoops", "<init>", "(Landroidx/media3/exoplayer/k;Ljava/util/List;Lrs2/m;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "Lm5/b$a;", "eventTime", "", "output", "", "renderTimeMs", "t", "(Lm5/b$a;Ljava/lang/Object;J)V", "state", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lm5/b$a;I)V", "playbackUpdateMessage", "L", "(Lrs2/k;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/media3/exoplayer/k;", "b", "Ljava/util/List;", "Lrs2/m;", "d", "Lkotlin/jvm/functions/Function0;", "e", PhoneLaunchActivity.TAG, "Lkotlin/jvm/functions/Function1;", "sponsored-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: rs2.j */
/* loaded from: classes2.dex */
public final class C65935j implements InterfaceC46184b {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC4371k player;

    /* renamed from: b, reason: from kotlin metadata */
    public final List<AbstractC65936k> playbackUpdateMessagesList;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC65938m meSoVideoEventsListener;

    /* renamed from: d, reason: from kotlin metadata */
    public final Function0<Unit> onFirstLoopStarted;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Function0<Integer> getCompletedLoops;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Function1<Integer, Unit> setCompletedLoops;

    /* JADX WARN: Multi-variable type inference failed */
    public C65935j(@NotNull InterfaceC4371k player, List<? extends AbstractC65936k> list, @NotNull InterfaceC65938m meSoVideoEventsListener, Function0<Unit> function0, @NotNull Function0<Integer> getCompletedLoops, @NotNull Function1<? super Integer, Unit> setCompletedLoops) {
        Intrinsics.checkNotNullParameter(player, "player");
        Intrinsics.checkNotNullParameter(meSoVideoEventsListener, "meSoVideoEventsListener");
        Intrinsics.checkNotNullParameter(getCompletedLoops, "getCompletedLoops");
        Intrinsics.checkNotNullParameter(setCompletedLoops, "setCompletedLoops");
        this.player = player;
        this.playbackUpdateMessagesList = list;
        this.meSoVideoEventsListener = meSoVideoEventsListener;
        this.onFirstLoopStarted = function0;
        this.getCompletedLoops = getCompletedLoops;
        this.setCompletedLoops = setCompletedLoops;
    }

    /* renamed from: P */
    public static final void m206959P(C65935j c65935j, int i14, Object obj) {
        if (obj instanceof AbstractC65936k.OnVideoComplete) {
            c65935j.setCompletedLoops.invoke(Integer.valueOf(c65935j.getCompletedLoops.invoke().intValue() + 1));
        }
        InterfaceC65938m interfaceC65938m = c65935j.meSoVideoEventsListener;
        Intrinsics.m123813h(obj, "null cannot be cast to non-null type com.eg.shareduicomponents.sponsoredcontent.video.player.analytics.MeSoPlaybackUpdateMessage");
        interfaceC65938m.mo25007a((AbstractC65936k) obj);
    }

    /* renamed from: L */
    public final void m206961L(AbstractC65936k playbackUpdateMessage) {
        this.player.mo20576P(new C4347g2.b() { // from class: rs2.i
            @Override // androidx.media3.exoplayer.C4347g2.b
            /* renamed from: n */
            public final void mo790n(int i14, Object obj) {
                C65935j.m206959P(this.f264853d, i14, obj);
            }
        }).m20369n(playbackUpdateMessage).m20370o(playbackUpdateMessage.getPlaybackPositionMs()).m20371p(SafetyNetStatusCodes.SAFE_BROWSING_UNSUPPORTED_THREAT_TYPES).m20368m(playbackUpdateMessage.getDeleteAfterDelivery()).m20367l();
    }

    @Override // p425m5.InterfaceC46184b
    /* renamed from: c */
    public void mo145682c(@NotNull InterfaceC46184b.a eventTime, int state) {
        Intrinsics.checkNotNullParameter(eventTime, "eventTime");
        if (state == 2) {
            this.meSoVideoEventsListener.mo25008b(eventTime.f185435e);
            return;
        }
        if (state != 3) {
            return;
        }
        long duration = this.player.getDuration();
        List<AbstractC65936k> list = this.playbackUpdateMessagesList;
        if (list != null) {
            for (AbstractC65936k abstractC65936k : list) {
                if (abstractC65936k instanceof AbstractC65936k.a) {
                    AbstractC65936k.a aVar = (AbstractC65936k.a) abstractC65936k;
                    aVar.m206965d((long) ((duration * aVar.getPercentage()) / 100));
                }
                m206961L(abstractC65936k);
            }
        }
    }

    @Override // p425m5.InterfaceC46184b
    /* renamed from: t */
    public void mo145713t(@NotNull InterfaceC46184b.a eventTime, @NotNull Object output, long renderTimeMs) {
        Function0<Unit> function0;
        Intrinsics.checkNotNullParameter(eventTime, "eventTime");
        Intrinsics.checkNotNullParameter(output, "output");
        if (this.getCompletedLoops.invoke().intValue() != 0 || (function0 = this.onFirstLoopStarted) == null) {
            return;
        }
        function0.invoke();
    }

    public /* synthetic */ C65935j(InterfaceC4371k interfaceC4371k, List list, InterfaceC65938m interfaceC65938m, Function0 function0, Function0 function02, Function1 function1, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC4371k, (i14 & 2) != 0 ? null : list, interfaceC65938m, (i14 & 8) != 0 ? null : function0, function02, function1);
    }
}

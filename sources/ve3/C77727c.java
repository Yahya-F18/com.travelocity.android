package ve3;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.media3.datasource.C4224b;
import androidx.media3.datasource.C4225c;
import androidx.media3.datasource.InterfaceC4223a;
import androidx.media3.exoplayer.C4348h;
import androidx.media3.exoplayer.C4367j;
import androidx.media3.exoplayer.InterfaceC4371k;
import androidx.view.AbstractC4086d1;
import androidx.view.AbstractC4088e0;
import androidx.view.C4089e1;
import androidx.view.C4103j0;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.GuestsPickerUtils;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xv3.C84086k;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;

/* compiled from: EGDSTeamVideoGestureControlsViewModel.kt */
@Metadata(m122959d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\nJ\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0019\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\"\u0010 \u001a\u0010\u0012\f\u0012\n \u001d*\u0004\u0018\u00010\u00060\u00060\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001d\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00060!8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\"\u0010(\u001a\u0010\u0012\f\u0012\n \u001d*\u0004\u0018\u00010\u00060\u00060\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\u001fR\u001d\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00060!8\u0006¢\u0006\f\n\u0004\b)\u0010#\u001a\u0004\b*\u0010%R\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00060,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u001d\u00105\u001a\b\u0012\u0004\u0012\u00020\u0006008\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u001a\u00108\u001a\b\u0012\u0004\u0012\u0002060,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u0010.R\u0018\u0010<\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;¨\u0006="}, m122960d2 = {"Lve3/c;", "Landroidx/lifecycle/d1;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "isVideoMuted", "", "x3", "(Z)V", "Lve3/b;", "videoParams", "u3", "(Lve3/b;)V", "y3", "()V", "state", "z3", "Landroidx/media3/exoplayer/k;", "q3", "(Lve3/b;)Landroidx/media3/exoplayer/k;", "Landroidx/media3/datasource/a$a;", "r3", "(Landroid/content/Context;)Landroidx/media3/datasource/a$a;", "t3", "d", "Landroid/content/Context;", "Landroidx/lifecycle/j0;", "kotlin.jvm.PlatformType", "e", "Landroidx/lifecycle/j0;", "_isMuted", "Landroidx/lifecycle/e0;", PhoneLaunchActivity.TAG, "Landroidx/lifecycle/e0;", "v3", "()Landroidx/lifecycle/e0;", "isMuted", "g", "_isPlaying", "h", "w3", "isPlaying", "Law3/e0;", "i", "Law3/e0;", "_showMuteIcon", "Law3/s0;", "j", "Law3/s0;", "s3", "()Law3/s0;", "showMuteIcon", "", "k", "_muteIconAlpha", "Lxv3/b2;", "l", "Lxv3/b2;", "muteIconFadeJob", "one-graph_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@SuppressLint({"StaticFieldLeak"})
/* renamed from: ve3.c */
/* loaded from: classes9.dex */
public final class C77727c extends AbstractC4086d1 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final C4103j0<Boolean> _isMuted;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final AbstractC4088e0<Boolean> isMuted;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final C4103j0<Boolean> _isPlaying;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final AbstractC4088e0<Boolean> isPlaying;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<Boolean> _showMuteIcon;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<Boolean> showMuteIcon;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<Float> _muteIconAlpha;

    /* renamed from: l, reason: from kotlin metadata */
    public InterfaceC84046b2 muteIconFadeJob;

    /* compiled from: EGDSTeamVideoGestureControlsViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @DebugMetadata(m123674c = "com.expediagroup.egds.components.one_graph.model.video.EGDSTeamVideoGestureControlsViewModel$hideMuteIconAfterDelay$1", m123675f = "EGDSTeamVideoGestureControlsViewModel.kt", m123676l = {60, GuestsPickerUtils.MAX_RAIL_SENIORS_AGE}, m123677m = "invokeSuspend")
    /* renamed from: ve3.c$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f317137d;

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return C77727c.this.new a(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0042, code lost:
        
            if (xv3.C84143y0.m264760b(500, r5) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r5.f317137d
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.m122984b(r6)
                goto L45
            L12:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L1a:
                kotlin.ResultKt.m122984b(r6)
                goto L2c
            L1e:
                kotlin.ResultKt.m122984b(r6)
                r5.f317137d = r3
                r3 = 1000(0x3e8, double:4.94E-321)
                java.lang.Object r6 = xv3.C84143y0.m264760b(r3, r5)
                if (r6 != r0) goto L2c
                goto L44
            L2c:
                ve3.c r6 = ve3.C77727c.this
                aw3.e0 r6 = ve3.C77727c.m243815o3(r6)
                r1 = 0
                java.lang.Float r1 = kotlin.coroutines.jvm.internal.Boxing.m123671c(r1)
                r6.setValue(r1)
                r5.f317137d = r2
                r1 = 500(0x1f4, double:2.47E-321)
                java.lang.Object r6 = xv3.C84143y0.m264760b(r1, r5)
                if (r6 != r0) goto L45
            L44:
                return r0
            L45:
                ve3.c r5 = ve3.C77727c.this
                aw3.e0 r5 = ve3.C77727c.m243816p3(r5)
                r6 = 0
                java.lang.Boolean r6 = kotlin.coroutines.jvm.internal.Boxing.m123669a(r6)
                r5.setValue(r6)
                kotlin.Unit r5 = kotlin.Unit.f159932a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: ve3.C77727c.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C77727c(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        Boolean bool = Boolean.FALSE;
        C4103j0<Boolean> c4103j0 = new C4103j0<>(bool);
        this._isMuted = c4103j0;
        this.isMuted = c4103j0;
        C4103j0<Boolean> c4103j02 = new C4103j0<>(bool);
        this._isPlaying = c4103j02;
        this.isPlaying = c4103j02;
        InterfaceC5597e0<Boolean> interfaceC5597e0M25784a = C5629u0.m25784a(bool);
        this._showMuteIcon = interfaceC5597e0M25784a;
        this.showMuteIcon = interfaceC5597e0M25784a;
        this._muteIconAlpha = C5629u0.m25784a(Float.valueOf(1.0f));
    }

    @NotNull
    /* renamed from: q3 */
    public final InterfaceC4371k m243817q3(@NotNull EGDSTeamVideoGestureControlsParams videoParams) {
        Intrinsics.checkNotNullParameter(videoParams, "videoParams");
        C4367j c4367jM20560j = new C4367j(this.context).m20560j();
        Intrinsics.checkNotNullExpressionValue(c4367jM20560j, "forceEnableMediaCodecAsynchronousQueueing(...)");
        C4348h c4348hM20386a = new C4348h.a().m20387b(Constants.LX_LAST_PAGE_INDEX, 30000, 1000, 2000).m20386a();
        Intrinsics.checkNotNullExpressionValue(c4348hM20386a, "build(...)");
        InterfaceC4371k interfaceC4371kM20588g = new InterfaceC4371k.b(this.context).m20590i(c4367jM20560j).m20589h(c4348hM20386a).m20588g();
        interfaceC4371kM20588g.mo20976h(videoParams.getPlayerVolume());
        interfaceC4371kM20588g.mo20980i0(1);
        interfaceC4371kM20588g.mo20946Q(videoParams.getAutoPlayVideo());
        Intrinsics.checkNotNullExpressionValue(interfaceC4371kM20588g, "apply(...)");
        return interfaceC4371kM20588g;
    }

    @NotNull
    /* renamed from: r3 */
    public final InterfaceC4223a.a m243818r3(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C4225c.b bVarM19473c = new C4225c.b().m19473c(true);
        Intrinsics.checkNotNullExpressionValue(bVarM19473c, "setAllowCrossProtocolRedirects(...)");
        return new C4224b.a(context, bVarM19473c);
    }

    @NotNull
    /* renamed from: s3 */
    public final InterfaceC5625s0<Boolean> m243819s3() {
        return this.showMuteIcon;
    }

    /* renamed from: t3 */
    public final void m243820t3() {
        InterfaceC84046b2 interfaceC84046b2 = this.muteIconFadeJob;
        if (interfaceC84046b2 != null) {
            InterfaceC84046b2.a.m264439a(interfaceC84046b2, null, 1, null);
        }
        this.muteIconFadeJob = C84086k.m264625d(C4089e1.m18680a(this), null, null, new a(null), 3, null);
    }

    /* renamed from: u3 */
    public final void m243821u3(@NotNull EGDSTeamVideoGestureControlsParams videoParams) {
        Intrinsics.checkNotNullParameter(videoParams, "videoParams");
        this._isMuted.mo18675p(Boolean.valueOf(videoParams.getPlayerVolume() == 0.0f));
        this._isPlaying.mo18675p(Boolean.valueOf(videoParams.getAutoPlayVideo()));
    }

    @NotNull
    /* renamed from: v3 */
    public final AbstractC4088e0<Boolean> m243822v3() {
        return this.isMuted;
    }

    @NotNull
    /* renamed from: w3 */
    public final AbstractC4088e0<Boolean> m243823w3() {
        return this.isPlaying;
    }

    /* renamed from: x3 */
    public final void m243824x3(boolean isVideoMuted) {
        this._isMuted.mo18675p(Boolean.valueOf(isVideoMuted));
    }

    /* renamed from: y3 */
    public final void m243825y3() {
        this._showMuteIcon.setValue(Boolean.TRUE);
        this._muteIconAlpha.setValue(Float.valueOf(1.0f));
        m243820t3();
    }

    /* renamed from: z3 */
    public final void m243826z3(boolean state) {
        this._isPlaying.mo18675p(Boolean.valueOf(state));
    }
}

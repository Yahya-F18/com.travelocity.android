package rs2;

import a30.SponsoredContentVideoAnalytics;
import androidx.media3.exoplayer.InterfaceC4371k;
import aw3.C5609k0;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5606j;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.fido.u2f.api.common.RegisterRequest;
import com.google.android.gms.safetynet.SafetyNetStatusCodes;
import du3.C23268a;
import js2.C37960h;
import ke.ClientSideAnalytics;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import md0.vr0;
import org.jetbrains.annotations.NotNull;
import p425m5.InterfaceC46184b;
import qs2.PlayerAttributes;
import rs2.InterfaceC65939n;
import ts2.AbstractC74123a;
import ts2.C74125c;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: BrlVideoAnalyticsListener.kt */
@Metadata(m122959d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002BT\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012!\u0010\u0013\u001a\u001d\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00120\r¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010!\u001a\u00020\u00122\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b!\u0010\"J!\u0010%\u001a\u00020\u00122\b\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b%\u0010&J+\u0010+\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\t2\b\u0010(\u001a\u0004\u0018\u00010'2\b\u0010*\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0004\b+\u0010,J\u0019\u0010/\u001a\u00020\u00122\b\u0010.\u001a\u0004\u0018\u00010-H\u0016¢\u0006\u0004\b/\u00100J\u0019\u00103\u001a\u00020\u00122\b\u00102\u001a\u0004\u0018\u000101H\u0016¢\u0006\u0004\b3\u00104J\u0019\u00107\u001a\u00020\u00122\b\u00106\u001a\u0004\u0018\u000105H\u0016¢\u0006\u0004\b7\u00108JF\u0010<\u001a\u00020\u00122\b\u0010:\u001a\u0004\u0018\u0001092\b\u0010;\u001a\u0004\u0018\u00010\u00182!\u0010\u0013\u001a\u001d\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00120\rH\u0016¢\u0006\u0004\b<\u0010=R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010AR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010ER\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010FR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bK\u0010LR/\u0010\u0013\u001a\u001d\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00120\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010MR\u001a\u0010Q\u001a\b\u0012\u0004\u0012\u00020\u00180N8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\u001a\u0010U\u001a\b\u0012\u0004\u0012\u00020\u00180R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR\u0016\u0010X\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010W¨\u0006Y"}, m122960d2 = {"Lrs2/g;", "Lm5/b;", "Lrs2/n;", "Landroidx/media3/exoplayer/k;", "player", "La30/i;", "analyticsData", "Lqs2/a;", "playerAttributes", "", "analyticsPlaybackMessagesInitiated", "Lxv3/o0;", "coroutineScope", "Lkotlin/Function1;", "Lts2/a;", "Lkotlin/ParameterName;", "name", "playerEvents", "", "playerEventsCallback", "<init>", "(Landroidx/media3/exoplayer/k;La30/i;Lqs2/a;ZLxv3/o0;Lkotlin/jvm/functions/Function1;)V", "Lm5/b$a;", "eventTime", "", "state", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lm5/b$a;I)V", "isPlaying", "k0", "(Lm5/b$a;Z)V", "La30/i$k;", "videoBufferAnalytics", "L0", "(La30/i$k;)V", "La30/i$m;", "videoViewAnalytics", "N0", "(La30/i$m;Lqs2/a;)V", "La30/i$f;", "pauseAnalytics", "La30/i$h;", "resumeAnalytics", "I0", "(ZLa30/i$f;La30/i$h;)V", "La30/i$b;", "firstQuartileAnalytics", "D0", "(La30/i$b;)V", "La30/i$c;", "midpointAnalytics", "G0", "(La30/i$c;)V", "La30/i$i;", "thirdQuartileAnalytics", "J0", "(La30/i$i;)V", "La30/i$l;", "videoCompleteAnalytics", "videoLoopCompletedCount", PhoneLaunchActivity.TAG, "(La30/i$l;Ljava/lang/Integer;Lkotlin/jvm/functions/Function1;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/media3/exoplayer/k;", "getPlayer", "()Landroidx/media3/exoplayer/k;", "b", "La30/i;", "getAnalyticsData", "()La30/i;", "Lqs2/a;", "d", "Z", "e", "Lxv3/o0;", "getCoroutineScope", "()Lxv3/o0;", "Lkotlin/jvm/functions/Function1;", "Law3/d0;", "g", "Law3/d0;", "videoCompletedCounterFlow", "Law3/i0;", "h", "Law3/i0;", "videoCompleteCountFlow", "i", "I", "videoLoopCompletedTracker", "sponsored-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rs2.g */
/* loaded from: classes2.dex */
public final class C65932g implements InterfaceC46184b, InterfaceC65939n {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC4371k player;

    /* renamed from: b, reason: from kotlin metadata */
    public final SponsoredContentVideoAnalytics analyticsData;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final PlayerAttributes playerAttributes;

    /* renamed from: d, reason: from kotlin metadata */
    public final boolean analyticsPlaybackMessagesInitiated;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC84103o0 coroutineScope;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Function1<AbstractC74123a, Unit> playerEventsCallback;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5595d0<Integer> videoCompletedCounterFlow;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5605i0<Integer> videoCompleteCountFlow;

    /* renamed from: i, reason: from kotlin metadata */
    public int videoLoopCompletedTracker;

    /* compiled from: BrlVideoAnalyticsListener.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.sponsoredcontent.video.player.analytics.BrlVideoAnalyticsListener$1", m123675f = "BrlVideoAnalyticsListener.kt", m123676l = {39}, m123677m = "invokeSuspend")
    /* renamed from: rs2.g$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f264847d;

        /* compiled from: BrlVideoAnalyticsListener.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: rs2.g$a$a, reason: collision with other inner class name */
        public static final class C90100a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C65932g f264849d;

            public C90100a(C65932g c65932g) {
                this.f264849d = c65932g;
            }

            /* renamed from: a */
            public final Object m206950a(int i14, Continuation<? super Unit> continuation) {
                this.f264849d.videoLoopCompletedTracker = i14;
                return Unit.f159932a;
            }

            @Override // aw3.InterfaceC5606j
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return m206950a(((Number) obj).intValue(), continuation);
            }
        }

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C65932g.this.new a(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f264847d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5605i0 interfaceC5605i0 = C65932g.this.videoCompleteCountFlow;
                C90100a c90100a = new C90100a(C65932g.this);
                this.f264847d = 1;
                if (interfaceC5605i0.collect(c90100a, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: BrlVideoAnalyticsListener.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.sponsoredcontent.video.player.analytics.BrlVideoAnalyticsListener$onIsPlayingChanged$1$1", m123675f = "BrlVideoAnalyticsListener.kt", m123676l = {RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH}, m123677m = "invokeSuspend")
    /* renamed from: rs2.g$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f264850d;

        /* renamed from: f */
        public final /* synthetic */ AbstractC74123a f264852f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(AbstractC74123a abstractC74123a, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f264852f = abstractC74123a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C65932g.this.new b(this.f264852f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f264850d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5595d0 interfaceC5595d0 = C65932g.this.videoCompletedCounterFlow;
                Integer numM123672d = Boxing.m123672d(((AbstractC74123a.OnVideoLoopCompleteEvent) this.f264852f).getCount());
                this.f264850d = 1;
                if (interfaceC5595d0.emit(numM123672d, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C65932g(@NotNull InterfaceC4371k player, SponsoredContentVideoAnalytics sponsoredContentVideoAnalytics, @NotNull PlayerAttributes playerAttributes, boolean z14, @NotNull InterfaceC84103o0 coroutineScope, @NotNull Function1<? super AbstractC74123a, Unit> playerEventsCallback) {
        Intrinsics.checkNotNullParameter(player, "player");
        Intrinsics.checkNotNullParameter(playerAttributes, "playerAttributes");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(playerEventsCallback, "playerEventsCallback");
        this.player = player;
        this.analyticsData = sponsoredContentVideoAnalytics;
        this.playerAttributes = playerAttributes;
        this.analyticsPlaybackMessagesInitiated = z14;
        this.coroutineScope = coroutineScope;
        this.playerEventsCallback = playerEventsCallback;
        InterfaceC5595d0<Integer> interfaceC5595d0M25715b = C5609k0.m25715b(0, 0, null, 7, null);
        this.videoCompletedCounterFlow = interfaceC5595d0M25715b;
        this.videoCompleteCountFlow = interfaceC5595d0M25715b;
        C84086k.m264625d(coroutineScope, null, null, new a(null), 3, null);
    }

    /* renamed from: E0 */
    public static final Unit m206931E0(C65932g c65932g, ClientSideAnalytics clientSideAnalytics, Object obj) {
        c65932g.playerEventsCallback.invoke(new AbstractC74123a.UisPrimeAnalyticsEvent(clientSideAnalytics.getReferrerId(), String.valueOf(obj), vr0.f205001h.getRawValue()));
        return Unit.f159932a;
    }

    /* renamed from: F0 */
    public static final Unit m206932F0(C65932g c65932g, AbstractC74123a playerEvents) {
        Intrinsics.checkNotNullParameter(playerEvents, "playerEvents");
        if (playerEvents instanceof AbstractC74123a.UisPrimeAnalyticsEvent) {
            c65932g.playerEventsCallback.invoke(playerEvents);
        } else if (playerEvents instanceof AbstractC74123a.OnVideoLoopCompleteEvent) {
            C84086k.m264625d(c65932g.coroutineScope, null, null, c65932g.new b(playerEvents, null), 3, null);
        }
        return Unit.f159932a;
    }

    /* renamed from: H0 */
    public static final Unit m206933H0(C65932g c65932g, ClientSideAnalytics clientSideAnalytics, Object obj) {
        c65932g.playerEventsCallback.invoke(new AbstractC74123a.UisPrimeAnalyticsEvent(clientSideAnalytics.getReferrerId(), String.valueOf(obj), vr0.f205001h.getRawValue()));
        return Unit.f159932a;
    }

    /* renamed from: K0 */
    public static final Unit m206934K0(C65932g c65932g, ClientSideAnalytics clientSideAnalytics, Object obj) {
        c65932g.playerEventsCallback.invoke(new AbstractC74123a.UisPrimeAnalyticsEvent(clientSideAnalytics.getReferrerId(), String.valueOf(obj), vr0.f205001h.getRawValue()));
        return Unit.f159932a;
    }

    /* renamed from: M0 */
    public static final Unit m206936M0(C65932g c65932g, Ref.IntRef intRef, ClientSideAnalytics clientSideAnalytics, Function1 function1, Object obj) {
        int i14 = c65932g.videoLoopCompletedTracker;
        if (i14 < 10) {
            intRef.f160326d = i14 + 1;
            function1.invoke(new AbstractC74123a.UisPrimeAnalyticsEvent(C37960h.m113785d(clientSideAnalytics.getReferrerId(), String.valueOf(intRef.f160326d), false, 4, null), String.valueOf(obj), vr0.f205001h.getRawValue()));
        }
        function1.invoke(new AbstractC74123a.OnVideoLoopCompleteEvent(intRef.f160326d));
        return Unit.f159932a;
    }

    /* renamed from: O0 */
    public static final Unit m206937O0(C65932g c65932g, ClientSideAnalytics clientSideAnalytics, Object obj) {
        c65932g.playerEventsCallback.invoke(new AbstractC74123a.UisPrimeAnalyticsEvent(clientSideAnalytics.getReferrerId(), String.valueOf(obj), vr0.f205001h.getRawValue()));
        return Unit.f159932a;
    }

    /* renamed from: D0 */
    public void m206943D0(SponsoredContentVideoAnalytics.FirstQuartileAnalytics firstQuartileAnalytics) {
        final ClientSideAnalytics clientSideAnalytics;
        if (firstQuartileAnalytics == null || (clientSideAnalytics = firstQuartileAnalytics.getClientSideAnalytics()) == null) {
            return;
        }
        C74125c.m233702c(this.player, clientSideAnalytics.getLinkName(), this.player.getDuration() / 4, SafetyNetStatusCodes.SAFE_BROWSING_UNSUPPORTED_THREAT_TYPES, false, new Function1() { // from class: rs2.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C65932g.m206931E0(this.f264832d, clientSideAnalytics, obj);
            }
        }, 8, null);
    }

    /* renamed from: G0 */
    public void m206944G0(SponsoredContentVideoAnalytics.MidpointAnalytics midpointAnalytics) {
        final ClientSideAnalytics clientSideAnalytics;
        if (midpointAnalytics == null || (clientSideAnalytics = midpointAnalytics.getClientSideAnalytics()) == null) {
            return;
        }
        C74125c.m233702c(this.player, clientSideAnalytics.getLinkName(), this.player.getDuration() / 2, SafetyNetStatusCodes.SAFE_BROWSING_UNSUPPORTED_THREAT_TYPES, false, new Function1() { // from class: rs2.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C65932g.m206933H0(this.f264830d, clientSideAnalytics, obj);
            }
        }, 8, null);
    }

    /* renamed from: I0 */
    public void m206945I0(boolean isPlaying, SponsoredContentVideoAnalytics.PauseAnalytics pauseAnalytics, SponsoredContentVideoAnalytics.ResumeAnalytics resumeAnalytics) {
        ClientSideAnalytics clientSideAnalytics;
        ClientSideAnalytics clientSideAnalytics2;
        if (isPlaying) {
            if (resumeAnalytics == null || (clientSideAnalytics2 = resumeAnalytics.getClientSideAnalytics()) == null) {
                return;
            }
            this.playerEventsCallback.invoke(new AbstractC74123a.UisPrimeAnalyticsEvent(clientSideAnalytics2.getReferrerId(), clientSideAnalytics2.getLinkName(), vr0.f205001h.getRawValue()));
            return;
        }
        if (pauseAnalytics == null || (clientSideAnalytics = pauseAnalytics.getClientSideAnalytics()) == null) {
            return;
        }
        this.playerEventsCallback.invoke(new AbstractC74123a.UisPrimeAnalyticsEvent(clientSideAnalytics.getReferrerId(), clientSideAnalytics.getLinkName(), vr0.f205001h.getRawValue()));
    }

    /* renamed from: J0 */
    public void m206946J0(SponsoredContentVideoAnalytics.ThirdQuartileAnalytics thirdQuartileAnalytics) {
        final ClientSideAnalytics clientSideAnalytics;
        if (thirdQuartileAnalytics == null || (clientSideAnalytics = thirdQuartileAnalytics.getClientSideAnalytics()) == null) {
            return;
        }
        C74125c.m233702c(this.player, clientSideAnalytics.getLinkName(), (this.player.getDuration() * 3) / 4, SafetyNetStatusCodes.SAFE_BROWSING_UNSUPPORTED_THREAT_TYPES, false, new Function1() { // from class: rs2.e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C65932g.m206934K0(this.f264834d, clientSideAnalytics, obj);
            }
        }, 8, null);
    }

    /* renamed from: L0 */
    public void m206947L0(SponsoredContentVideoAnalytics.VideoBufferingAnalytics videoBufferAnalytics) {
        ClientSideAnalytics clientSideAnalytics;
        if (videoBufferAnalytics == null || (clientSideAnalytics = videoBufferAnalytics.getClientSideAnalytics()) == null) {
            return;
        }
        this.playerEventsCallback.invoke(new AbstractC74123a.UisPrimeAnalyticsEvent(clientSideAnalytics.getReferrerId(), clientSideAnalytics.getLinkName(), null));
    }

    /* renamed from: N0 */
    public void m206948N0(SponsoredContentVideoAnalytics.ViewAnalytics videoViewAnalytics, @NotNull PlayerAttributes playerAttributes) {
        final ClientSideAnalytics clientSideAnalytics;
        Intrinsics.checkNotNullParameter(playerAttributes, "playerAttributes");
        if (videoViewAnalytics == null || (clientSideAnalytics = videoViewAnalytics.getClientSideAnalytics()) == null) {
            return;
        }
        C74125c.m233702c(this.player, clientSideAnalytics.getLinkName(), playerAttributes.getViewViewedTimeThreshold(), SafetyNetStatusCodes.SAFE_BROWSING_UNSUPPORTED_THREAT_TYPES, false, new Function1() { // from class: rs2.f
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C65932g.m206937O0(this.f264836d, clientSideAnalytics, obj);
            }
        }, 8, null);
    }

    @Override // p425m5.InterfaceC46184b
    /* renamed from: c */
    public void mo145682c(@NotNull InterfaceC46184b.a eventTime, int state) {
        Intrinsics.checkNotNullParameter(eventTime, "eventTime");
        if (state == 2) {
            SponsoredContentVideoAnalytics sponsoredContentVideoAnalytics = this.analyticsData;
            m206947L0(sponsoredContentVideoAnalytics != null ? sponsoredContentVideoAnalytics.getVideoBufferingAnalytics() : null);
        }
    }

    @Override // rs2.InterfaceC65939n
    /* renamed from: f */
    public void mo206949f(SponsoredContentVideoAnalytics.VideoCompleteAnalytics videoCompleteAnalytics, Integer videoLoopCompletedCount, @NotNull final Function1<? super AbstractC74123a, Unit> playerEventsCallback) {
        final ClientSideAnalytics clientSideAnalytics;
        Intrinsics.checkNotNullParameter(playerEventsCallback, "playerEventsCallback");
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.f160326d = this.videoLoopCompletedTracker;
        if (videoCompleteAnalytics == null || (clientSideAnalytics = videoCompleteAnalytics.getClientSideAnalytics()) == null) {
            return;
        }
        C74125c.m233701b(this.player, clientSideAnalytics.getLinkName(), Long.MIN_VALUE, SafetyNetStatusCodes.SAFE_BROWSING_UNSUPPORTED_THREAT_TYPES, false, new Function1() { // from class: rs2.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C65932g.m206936M0(this.f264826d, intRef, clientSideAnalytics, playerEventsCallback, obj);
            }
        });
    }

    @Override // p425m5.InterfaceC46184b
    /* renamed from: k0 */
    public void mo65636k0(@NotNull InterfaceC46184b.a eventTime, boolean isPlaying) {
        Intrinsics.checkNotNullParameter(eventTime, "eventTime");
        if (this.analyticsPlaybackMessagesInitiated) {
            return;
        }
        SponsoredContentVideoAnalytics sponsoredContentVideoAnalytics = this.analyticsData;
        m206948N0(sponsoredContentVideoAnalytics != null ? sponsoredContentVideoAnalytics.getViewAnalytics() : null, this.playerAttributes);
        SponsoredContentVideoAnalytics sponsoredContentVideoAnalytics2 = this.analyticsData;
        SponsoredContentVideoAnalytics.PauseAnalytics pauseAnalytics = sponsoredContentVideoAnalytics2 != null ? sponsoredContentVideoAnalytics2.getPauseAnalytics() : null;
        SponsoredContentVideoAnalytics sponsoredContentVideoAnalytics3 = this.analyticsData;
        m206945I0(isPlaying, pauseAnalytics, sponsoredContentVideoAnalytics3 != null ? sponsoredContentVideoAnalytics3.getResumeAnalytics() : null);
        SponsoredContentVideoAnalytics sponsoredContentVideoAnalytics4 = this.analyticsData;
        m206943D0(sponsoredContentVideoAnalytics4 != null ? sponsoredContentVideoAnalytics4.getFirstQuartileAnalytics() : null);
        SponsoredContentVideoAnalytics sponsoredContentVideoAnalytics5 = this.analyticsData;
        m206944G0(sponsoredContentVideoAnalytics5 != null ? sponsoredContentVideoAnalytics5.getMidpointAnalytics() : null);
        SponsoredContentVideoAnalytics sponsoredContentVideoAnalytics6 = this.analyticsData;
        m206946J0(sponsoredContentVideoAnalytics6 != null ? sponsoredContentVideoAnalytics6.getThirdQuartileAnalytics() : null);
        SponsoredContentVideoAnalytics sponsoredContentVideoAnalytics7 = this.analyticsData;
        InterfaceC65939n.a.m206968a(this, sponsoredContentVideoAnalytics7 != null ? sponsoredContentVideoAnalytics7.getVideoCompleteAnalytics() : null, null, new Function1() { // from class: rs2.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C65932g.m206932F0(this.f264825d, (AbstractC74123a) obj);
            }
        }, 2, null);
    }
}

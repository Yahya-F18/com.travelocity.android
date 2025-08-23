package ms2;

import android.content.Context;
import androidx.media3.datasource.InterfaceC4223a;
import androidx.media3.exoplayer.InterfaceC4371k;
import androidx.view.AbstractC4086d1;
import androidx.view.AbstractC4126q;
import androidx.view.C4089e1;
import aw3.C5608k;
import aw3.C5609k0;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5606j;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import du3.C23268a;
import jf3.AbstractC36591b;
import jf3.EnumC36592c;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import lf3.AbstractC43826c;
import org.jetbrains.annotations.NotNull;
import ss2.C69656a;
import ss2.C69657b;
import ss2.C69658c;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: SponsoredVideoPlayerViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ3\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\b2\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0012\u0010\u0013JJ\u0010\u001e\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\b2#\b\u0002\u0010\u001d\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020\n0\u0019¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010\"\u001a\u00020\n2\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#J\r\u0010$\u001a\u00020 ¢\u0006\u0004\b$\u0010%J\u0015\u0010(\u001a\u00020\n2\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b(\u0010)J\r\u0010*\u001a\u00020&¢\u0006\u0004\b*\u0010+J\u0015\u0010-\u001a\u00020\n2\u0006\u0010,\u001a\u00020\r¢\u0006\u0004\b-\u0010.J\u0015\u00101\u001a\u00020\n2\u0006\u00100\u001a\u00020/¢\u0006\u0004\b1\u00102J\r\u00103\u001a\u00020\n¢\u0006\u0004\b3\u0010\u0003J%\u00106\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u00104\u001a\u00020\b2\u0006\u00105\u001a\u00020\b¢\u0006\u0004\b6\u00107R\u0016\u0010:\u001a\u00020\u00118\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010>\u001a\u00020;8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b<\u0010=R\u0016\u0010B\u001a\u00020?8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010F\u001a\u00020C8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bD\u0010ER\"\u0010M\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR\"\u0010O\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bN\u0010H\u001a\u0004\bO\u0010J\"\u0004\bP\u0010LR\u001d\u0010V\u001a\b\u0012\u0004\u0012\u00020\u00060Q8\u0006¢\u0006\f\n\u0004\bR\u0010S\u001a\u0004\bT\u0010UR\u001d\u0010\\\u001a\b\u0012\u0004\u0012\u00020\u00060W8\u0006¢\u0006\f\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[R\u001d\u0010_\u001a\b\u0012\u0004\u0012\u00020\b0Q8\u0006¢\u0006\f\n\u0004\b]\u0010S\u001a\u0004\b^\u0010UR\u001d\u0010b\u001a\b\u0012\u0004\u0012\u00020\b0W8\u0006¢\u0006\f\n\u0004\b`\u0010Y\u001a\u0004\ba\u0010[R\u0016\u0010!\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010dR\u0016\u0010g\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010fR\u0016\u0010j\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010iR\u001a\u0010m\u001a\b\u0012\u0004\u0012\u00020k0Q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bl\u0010SR\u001d\u0010p\u001a\b\u0012\u0004\u0012\u00020k0W8\u0006¢\u0006\f\n\u0004\bn\u0010Y\u001a\u0004\bo\u0010[¨\u0006q"}, m122960d2 = {"Lms2/d;", "Landroidx/lifecycle/d1;", "<init>", "()V", "Landroid/content/Context;", "context", "", "cacheDir", "", "useSingleton", "", "q3", "(Landroid/content/Context;Ljava/lang/String;Z)V", "", "t3", "()F", "useCache", "Landroidx/media3/datasource/a$a;", "u3", "(Landroid/content/Context;ZLjava/lang/String;Z)Landroidx/media3/datasource/a$a;", "Landroidx/lifecycle/q$a;", "event", "Landroidx/media3/exoplayer/k;", "player", "resumeVideoPlayback", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "value", "onPlaybackStateChanged", "z3", "(Landroidx/lifecycle/q$a;Landroidx/media3/exoplayer/k;ZLkotlin/jvm/functions/Function1;)V", "", "completedLoops", "C3", "(I)V", "s3", "()I", "", "seek", "F3", "(J)V", "y3", "()J", "volume", "D3", "(F)V", "Llf3/c;", ProductTemplateFailureEventKeys.EVENT_TYPE, "A3", "(Llf3/c;)V", "p3", "isPairedResumeEvent", "wasPausedByPairedPauseEvent", "G3", "(Landroidx/media3/exoplayer/k;ZZ)Z", "d", "Landroidx/media3/datasource/a$a;", "dataSourceFactory", "Lss2/b;", "e", "Lss2/b;", "cacheSingletonDataSourceFactoryInstance", "Lss2/a;", PhoneLaunchActivity.TAG, "Lss2/a;", "cacheDataSourceFactoryInstance", "Lss2/c;", "g", "Lss2/c;", "defaultDataSourceFactoryInstance", "h", "Z", "getClickedToScroll", "()Z", "B3", "(Z)V", "clickedToScroll", "i", "isPageSwiped", "E3", "Law3/d0;", "j", "Law3/d0;", "getClickedToSwipeFlow", "()Law3/d0;", "clickedToSwipeFlow", "Law3/i0;", "k", "Law3/i0;", "r3", "()Law3/i0;", "clickToSwipeSharedFlow", "l", "getPageSwipeFlow", "pageSwipeFlow", "m", "x3", "pageSwipeSharedFlow", "n", "I", "o", "J", "playerSeekPosition", "p", "F", "playerCurrentVolume", "Ljf3/b;", "q", "_externalPlayerEvent", "r", "w3", "externalPlayerEvent", "sponsored-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ms2.d */
/* loaded from: classes2.dex */
public final class C53122d extends AbstractC4086d1 {

    /* renamed from: d, reason: from kotlin metadata */
    public InterfaceC4223a.a dataSourceFactory;

    /* renamed from: e, reason: from kotlin metadata */
    public C69657b cacheSingletonDataSourceFactoryInstance;

    /* renamed from: f, reason: from kotlin metadata */
    public C69656a cacheDataSourceFactoryInstance;

    /* renamed from: g, reason: from kotlin metadata */
    public C69658c defaultDataSourceFactoryInstance;

    /* renamed from: h, reason: from kotlin metadata */
    public boolean clickedToScroll;

    /* renamed from: i, reason: from kotlin metadata */
    public boolean isPageSwiped;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5595d0<String> clickedToSwipeFlow;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5605i0<String> clickToSwipeSharedFlow;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5595d0<Boolean> pageSwipeFlow;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5605i0<Boolean> pageSwipeSharedFlow;

    /* renamed from: n, reason: from kotlin metadata */
    public int completedLoops;

    /* renamed from: o, reason: from kotlin metadata */
    public long playerSeekPosition;

    /* renamed from: p, reason: from kotlin metadata */
    public float playerCurrentVolume;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5595d0<AbstractC36591b> _externalPlayerEvent;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5605i0<AbstractC36591b> externalPlayerEvent;

    /* compiled from: SponsoredVideoPlayerViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.sponsoredcontent.video.SponsoredVideoPlayerViewModel$1", m123675f = "SponsoredVideoPlayerViewModel.kt", m123676l = {64}, m123677m = "invokeSuspend")
    /* renamed from: ms2.d$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f213013d;

        /* compiled from: SponsoredVideoPlayerViewModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: ms2.d$a$a, reason: collision with other inner class name */
        public static final class C89980a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C53122d f213015d;

            public C89980a(C53122d c53122d) {
                this.f213015d = c53122d;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(String str, Continuation<? super Unit> continuation) {
                this.f213015d.m166750B3(true);
                return Unit.f159932a;
            }
        }

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C53122d.this.new a(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f213013d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5605i0<String> interfaceC5605i0M166758r3 = C53122d.this.m166758r3();
                C89980a c89980a = new C89980a(C53122d.this);
                this.f213013d = 1;
                if (interfaceC5605i0M166758r3.collect(c89980a, this) == objM68194g) {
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

    /* compiled from: SponsoredVideoPlayerViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.sponsoredcontent.video.SponsoredVideoPlayerViewModel$2", m123675f = "SponsoredVideoPlayerViewModel.kt", m123676l = {69}, m123677m = "invokeSuspend")
    /* renamed from: ms2.d$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f213016d;

        /* compiled from: SponsoredVideoPlayerViewModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: ms2.d$b$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C53122d f213018d;

            public a(C53122d c53122d) {
                this.f213018d = c53122d;
            }

            /* renamed from: a */
            public final Object m166767a(boolean z14, Continuation<? super Unit> continuation) {
                this.f213018d.m166753E3(true);
                return Unit.f159932a;
            }

            @Override // aw3.InterfaceC5606j
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return m166767a(((Boolean) obj).booleanValue(), continuation);
            }
        }

        public b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C53122d.this.new b(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f213016d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5605i0<Boolean> interfaceC5605i0M166763x3 = C53122d.this.m166763x3();
                a aVar = new a(C53122d.this);
                this.f213016d = 1;
                if (interfaceC5605i0M166763x3.collect(aVar, this) == objM68194g) {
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
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SponsoredVideoPlayerViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ms2.d$c */
    public /* synthetic */ class c {

        /* renamed from: a */
        public static final /* synthetic */ int[] f213019a;

        static {
            int[] iArr = new int[AbstractC4126q.a.values().length];
            try {
                iArr[AbstractC4126q.a.ON_RESUME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AbstractC4126q.a.ON_PAUSE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AbstractC4126q.a.ON_STOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AbstractC4126q.a.ON_DESTROY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f213019a = iArr;
        }
    }

    /* compiled from: SponsoredVideoPlayerViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.sponsoredcontent.video.SponsoredVideoPlayerViewModel$pushPlayerExternalEvent$1", m123675f = "SponsoredVideoPlayerViewModel.kt", m123676l = {293}, m123677m = "invokeSuspend")
    /* renamed from: ms2.d$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f213020d;

        /* renamed from: f */
        public final /* synthetic */ AbstractC43826c f213022f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(AbstractC43826c abstractC43826c, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f213022f = abstractC43826c;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C53122d.this.new d(this.f213022f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f213020d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5595d0 interfaceC5595d0 = C53122d.this._externalPlayerEvent;
                AbstractC36591b.OnClick onClick = new AbstractC36591b.OnClick(this.f213022f, EnumC36592c.f140384e);
                this.f213020d = 1;
                if (interfaceC5595d0.emit(onClick, this) == objM68194g) {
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
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C53122d() {
        InterfaceC5595d0<String> interfaceC5595d0M25715b = C5609k0.m25715b(0, 0, null, 7, null);
        this.clickedToSwipeFlow = interfaceC5595d0M25715b;
        this.clickToSwipeSharedFlow = interfaceC5595d0M25715b;
        InterfaceC5595d0<Boolean> interfaceC5595d0M25715b2 = C5609k0.m25715b(0, 0, null, 7, null);
        this.pageSwipeFlow = interfaceC5595d0M25715b2;
        this.pageSwipeSharedFlow = interfaceC5595d0M25715b2;
        this.playerCurrentVolume = -1.0f;
        InterfaceC5595d0<AbstractC36591b> interfaceC5595d0M25715b3 = C5609k0.m25715b(1, 0, null, 6, null);
        this._externalPlayerEvent = interfaceC5595d0M25715b3;
        this.externalPlayerEvent = C5608k.m25676a(interfaceC5595d0M25715b3);
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new a(null), 3, null);
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new b(null), 3, null);
    }

    /* renamed from: v3 */
    public static /* synthetic */ InterfaceC4223a.a m166748v3(C53122d c53122d, Context context, boolean z14, String str, boolean z15, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            str = null;
        }
        if ((i14 & 8) != 0) {
            z15 = false;
        }
        return c53122d.m166761u3(context, z14, str, z15);
    }

    /* renamed from: A3 */
    public final void m166749A3(@NotNull AbstractC43826c eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new d(eventType, null), 3, null);
    }

    /* renamed from: B3 */
    public final void m166750B3(boolean z14) {
        this.clickedToScroll = z14;
    }

    /* renamed from: C3 */
    public final void m166751C3(int completedLoops) {
        this.completedLoops = completedLoops;
    }

    /* renamed from: D3 */
    public final void m166752D3(float volume) {
        this.playerCurrentVolume = volume;
    }

    /* renamed from: E3 */
    public final void m166753E3(boolean z14) {
        this.isPageSwiped = z14;
    }

    /* renamed from: F3 */
    public final void m166754F3(long seek) {
        this.playerSeekPosition = seek;
    }

    /* renamed from: G3 */
    public final boolean m166755G3(@NotNull InterfaceC4371k player, boolean isPairedResumeEvent, boolean wasPausedByPairedPauseEvent) {
        Intrinsics.checkNotNullParameter(player, "player");
        if (isPairedResumeEvent) {
            if (!wasPausedByPairedPauseEvent || player.mo70615F()) {
                return false;
            }
            m166749A3(new AbstractC43826c.Play(null, 1, null));
            m166756p3();
            return false;
        }
        if (!player.mo70615F()) {
            return wasPausedByPairedPauseEvent;
        }
        m166752D3(player.mo20964b0());
        m166749A3(new AbstractC43826c.Pause(null, 1, null));
        m166749A3(new AbstractC43826c.Mute(null, 1, null));
        return true;
    }

    /* renamed from: p3 */
    public final void m166756p3() {
        if (getPlayerCurrentVolume() >= 1.0f) {
            m166749A3(new AbstractC43826c.UnMute(null, 1, null));
        }
    }

    /* renamed from: q3 */
    public final void m166757q3(Context context, String cacheDir, boolean useSingleton) {
        C69656a c69656a = null;
        C69657b c69657b = null;
        if (useSingleton) {
            if (this.cacheSingletonDataSourceFactoryInstance == null) {
                this.cacheSingletonDataSourceFactoryInstance = C69657b.Companion.m217522b(C69657b.INSTANCE, 0L, cacheDir, 1, null);
            }
            C69657b c69657b2 = this.cacheSingletonDataSourceFactoryInstance;
            if (c69657b2 == null) {
                Intrinsics.m123828w("cacheSingletonDataSourceFactoryInstance");
            } else {
                c69657b = c69657b2;
            }
            this.dataSourceFactory = c69657b.m217520c(context);
            return;
        }
        if (this.cacheDataSourceFactoryInstance == null) {
            this.cacheDataSourceFactoryInstance = new C69656a(0L, cacheDir, 1, null);
        }
        C69656a c69656a2 = this.cacheDataSourceFactoryInstance;
        if (c69656a2 == null) {
            Intrinsics.m123828w("cacheDataSourceFactoryInstance");
        } else {
            c69656a = c69656a2;
        }
        this.dataSourceFactory = c69656a.m217516a(context);
    }

    @NotNull
    /* renamed from: r3 */
    public final InterfaceC5605i0<String> m166758r3() {
        return this.clickToSwipeSharedFlow;
    }

    /* renamed from: s3, reason: from getter */
    public final int getCompletedLoops() {
        return this.completedLoops;
    }

    /* renamed from: t3, reason: from getter */
    public final float getPlayerCurrentVolume() {
        return this.playerCurrentVolume;
    }

    @NotNull
    /* renamed from: u3 */
    public final InterfaceC4223a.a m166761u3(@NotNull Context context, boolean useCache, String cacheDir, boolean useSingleton) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!useCache || cacheDir == null) {
            if (this.defaultDataSourceFactoryInstance == null) {
                this.defaultDataSourceFactoryInstance = new C69658c();
            }
            C69658c c69658c = this.defaultDataSourceFactoryInstance;
            if (c69658c == null) {
                Intrinsics.m123828w("defaultDataSourceFactoryInstance");
                c69658c = null;
            }
            this.dataSourceFactory = c69658c.m217524a(context);
        } else {
            m166757q3(context, cacheDir, useSingleton);
        }
        InterfaceC4223a.a aVar = this.dataSourceFactory;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.m123828w("dataSourceFactory");
        return null;
    }

    @NotNull
    /* renamed from: w3 */
    public final InterfaceC5605i0<AbstractC36591b> m166762w3() {
        return this.externalPlayerEvent;
    }

    @NotNull
    /* renamed from: x3 */
    public final InterfaceC5605i0<Boolean> m166763x3() {
        return this.pageSwipeSharedFlow;
    }

    /* renamed from: y3, reason: from getter */
    public final long getPlayerSeekPosition() {
        return this.playerSeekPosition;
    }

    /* renamed from: z3 */
    public final void m166765z3(@NotNull AbstractC4126q.a event, @NotNull InterfaceC4371k player, boolean resumeVideoPlayback, @NotNull Function1<? super Boolean, Unit> onPlaybackStateChanged) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(player, "player");
        Intrinsics.checkNotNullParameter(onPlaybackStateChanged, "onPlaybackStateChanged");
        int i14 = c.f213019a[event.ordinal()];
        if (i14 == 1) {
            if (resumeVideoPlayback) {
                m166749A3(new AbstractC43826c.Play(null, 1, null));
                onPlaybackStateChanged.invoke(Boolean.FALSE);
                return;
            }
            return;
        }
        if (i14 == 2) {
            if (player.mo70615F()) {
                m166752D3(player.mo20964b0());
            }
            if (player.mo20964b0() >= 1.0f) {
                m166752D3(player.mo20964b0());
                m166749A3(new AbstractC43826c.Mute(null, 1, null));
                return;
            }
            return;
        }
        if (i14 != 3) {
            if (i14 != 4) {
                return;
            }
            player.stop();
            player.release();
            return;
        }
        if (player.mo70615F()) {
            m166749A3(new AbstractC43826c.Pause(null, 1, null));
        } else {
            onPlaybackStateChanged.invoke(Boolean.TRUE);
        }
        if (player.mo20964b0() >= 1.0f) {
            m166752D3(player.mo20964b0());
            m166749A3(new AbstractC43826c.Mute(null, 1, null));
        }
    }
}

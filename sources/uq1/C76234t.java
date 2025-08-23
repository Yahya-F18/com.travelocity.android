package uq1;

import com.expedia.bookings.data.SuggestionResultType;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import io.ably.lib.transport.Defaults;
import kotlin.C76878a;
import kotlin.C76882b;
import kotlin.C76926m;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p165d1.C21062h;
import p396l2.C42769r;
import xv3.C84086k;
import xv3.C84107p0;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;

/* compiled from: ZoomState.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0017\u0018\u00002\u00020\u0001BW\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0002H\u0082@¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0002H\u0082@¢\u0006\u0004\b\u0013\u0010\u0011J\u0018\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0002H\u0082@¢\u0006\u0004\b\u0015\u0010\u0011J\u0018\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u0002H\u0082@¢\u0006\u0004\b\u0017\u0010\u0011J\u0018\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0002H\u0082@¢\u0006\u0004\b\u0018\u0010\u0011J\u0018\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0002H\u0082@¢\u0006\u0004\b\u0019\u0010\u0011J\u0018\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0002H\u0082@¢\u0006\u0004\b\u001a\u0010\u0011J\u0018\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u0002H\u0082@¢\u0006\u0004\b\u001b\u0010\u0011J#\u0010\u001f\u001a\u00020\u000f2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001cH\u0010¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\u001c2\u0006\u0010\"\u001a\u00020!H\u0010¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u001cH\u0014¢\u0006\u0004\b%\u0010&J2\u0010+\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020\u001c2\u0006\u0010(\u001a\u00020\u001c2\u0006\u0010)\u001a\u00020\u00022\b\b\u0002\u0010*\u001a\u00020\u0002H\u0096@¢\u0006\u0004\b+\u0010,J.\u0010/\u001a\u00020.2\b\b\u0002\u0010-\u001a\u00020\u001c2\b\b\u0002\u0010\u0014\u001a\u00020\u00022\b\b\u0002\u0010\u0016\u001a\u00020\u0002H\u0090@¢\u0006\u0004\b/\u00100R\u001a\u0010\b\u001a\u00020\u00078\u0010X\u0090\u0004¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u001a\u0010\t\u001a\u00020\u00078\u0010X\u0090\u0004¢\u0006\f\n\u0004\b5\u00102\u001a\u0004\b6\u00104R\u001a\u0010\n\u001a\u00020\u00078\u0010X\u0090\u0004¢\u0006\f\n\u0004\b7\u00102\u001a\u0004\b8\u00104R\u001a\u0010\u000b\u001a\u00020\u00078\u0010X\u0090\u0004¢\u0006\f\n\u0004\b9\u00102\u001a\u0004\b:\u00104R\u0017\u0010>\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010;\u001a\u0004\b<\u0010=R\u0017\u0010@\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010;\u001a\u0004\b?\u0010=R\u0014\u0010A\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010;R\u0014\u0010B\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010;R&\u0010H\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020D0C8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bE\u0010GR&\u0010J\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020D0C8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bI\u0010F\u001a\u0004\bI\u0010GR \u0010K\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020D0C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010FR \u0010L\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020D0C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010FR\"\u0010\"\u001a\u00020!8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b:\u0010M\u001a\u0004\bN\u0010&\"\u0004\bO\u0010PR\u0011\u0010-\u001a\u00020\u001c8F¢\u0006\u0006\u001a\u0004\bQ\u0010&R\u0011\u0010\u0014\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\bR\u0010=R\u0011\u0010\u0016\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\bS\u0010=¨\u0006T"}, m122960d2 = {"Luq1/t;", "", "", "initialZoom", "initialRotation", "minZoom", "maxZoom", "", "zoomable", "pannable", "rotatable", "limitPan", "<init>", "(FFFFZZZZ)V", "panX", "", "e", "(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "panY", PhoneLaunchActivity.TAG, "zoom", "h", "rotation", "g", "z", "A", "C", "B", "Ld1/g;", "lowerBound", "upperBound", "D", "(Ld1/g;Ld1/g;)V", "Ll2/r;", "size", "k", "(J)J", "l", "()J", "centroid", "panChange", "zoomChange", "rotationChange", "E", "(JJFFLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pan", "Lxv3/b2;", Defaults.ABLY_VERSION_PARAM, "(JFFLkotlin/coroutines/Continuation;)Ljava/lang/Object;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "u", "()Z", "b", "o", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "p", "d", "m", "F", "t", "()F", "zoomMin", "s", "zoomMax", "zoomInitial", "rotationInitial", "Lv/a;", "Lv/m;", "i", "Lv/a;", "()Lv/a;", "animatablePanX", "j", "animatablePanY", "animatableZoom", "animatableRotation", "J", "getSize-YbymL2g$common_productionRelease", "y", "(J)V", "n", "r", "q", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: uq1.t */
/* loaded from: classes18.dex */
public class C76234t {

    /* renamed from: a, reason: from kotlin metadata */
    public final boolean zoomable;

    /* renamed from: b, reason: from kotlin metadata */
    public final boolean pannable;

    /* renamed from: c, reason: from kotlin metadata */
    public final boolean rotatable;

    /* renamed from: d, reason: from kotlin metadata */
    public final boolean limitPan;

    /* renamed from: e, reason: from kotlin metadata */
    public final float zoomMin;

    /* renamed from: f, reason: from kotlin metadata */
    public final float zoomMax;

    /* renamed from: g, reason: from kotlin metadata */
    public final float zoomInitial;

    /* renamed from: h, reason: from kotlin metadata */
    public final float rotationInitial;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final C76878a<Float, C76926m> animatablePanX;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final C76878a<Float, C76926m> animatablePanY;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final C76878a<Float, C76926m> animatableZoom;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final C76878a<Float, C76926m> animatableRotation;

    /* renamed from: m, reason: from kotlin metadata */
    public long size;

    /* compiled from: ZoomState.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "Lxv3/b2;", "<anonymous>", "(Lxv3/o0;)Lxv3/b2;"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.common.composable.image.zoom.ZoomState$resetWithAnimation$2", m123675f = "ZoomState.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: uq1.t$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super InterfaceC84046b2>, Object> {

        /* renamed from: d */
        public int f309247d;

        /* renamed from: e */
        public /* synthetic */ Object f309248e;

        /* renamed from: g */
        public final /* synthetic */ long f309250g;

        /* renamed from: h */
        public final /* synthetic */ float f309251h;

        /* renamed from: i */
        public final /* synthetic */ float f309252i;

        /* compiled from: ZoomState.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.common.composable.image.zoom.ZoomState$resetWithAnimation$2$1", m123675f = "ZoomState.kt", m123676l = {383}, m123677m = "invokeSuspend")
        /* renamed from: uq1.t$a$a, reason: collision with other inner class name */
        public static final class C90194a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f309253d;

            /* renamed from: e */
            public final /* synthetic */ C76234t f309254e;

            /* renamed from: f */
            public final /* synthetic */ long f309255f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C90194a(C76234t c76234t, long j14, Continuation<? super C90194a> continuation) {
                super(2, continuation);
                this.f309254e = c76234t;
                this.f309255f = j14;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C90194a(this.f309254e, this.f309255f, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f309253d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    C76234t c76234t = this.f309254e;
                    float fM61896m = C21061g.m61896m(this.f309255f);
                    this.f309253d = 1;
                    if (c76234t.m238821e(fM61896m, this) == objM68194g) {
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
                return ((C90194a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* compiled from: ZoomState.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.common.composable.image.zoom.ZoomState$resetWithAnimation$2$2", m123675f = "ZoomState.kt", m123676l = {384}, m123677m = "invokeSuspend")
        /* renamed from: uq1.t$a$b */
        public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f309256d;

            /* renamed from: e */
            public final /* synthetic */ C76234t f309257e;

            /* renamed from: f */
            public final /* synthetic */ long f309258f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(C76234t c76234t, long j14, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f309257e = c76234t;
                this.f309258f = j14;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.f309257e, this.f309258f, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f309256d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    C76234t c76234t = this.f309257e;
                    float fM61897n = C21061g.m61897n(this.f309258f);
                    this.f309256d = 1;
                    if (c76234t.m238822f(fM61897n, this) == objM68194g) {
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

        /* compiled from: ZoomState.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.common.composable.image.zoom.ZoomState$resetWithAnimation$2$3", m123675f = "ZoomState.kt", m123676l = {385}, m123677m = "invokeSuspend")
        /* renamed from: uq1.t$a$c */
        public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f309259d;

            /* renamed from: e */
            public final /* synthetic */ C76234t f309260e;

            /* renamed from: f */
            public final /* synthetic */ float f309261f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(C76234t c76234t, float f14, Continuation<? super c> continuation) {
                super(2, continuation);
                this.f309260e = c76234t;
                this.f309261f = f14;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new c(this.f309260e, this.f309261f, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f309259d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    C76234t c76234t = this.f309260e;
                    float f14 = this.f309261f;
                    this.f309259d = 1;
                    if (c76234t.m238824h(f14, this) == objM68194g) {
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
                return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* compiled from: ZoomState.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.common.composable.image.zoom.ZoomState$resetWithAnimation$2$4", m123675f = "ZoomState.kt", m123676l = {386}, m123677m = "invokeSuspend")
        /* renamed from: uq1.t$a$d */
        public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f309262d;

            /* renamed from: e */
            public final /* synthetic */ C76234t f309263e;

            /* renamed from: f */
            public final /* synthetic */ float f309264f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(C76234t c76234t, float f14, Continuation<? super d> continuation) {
                super(2, continuation);
                this.f309263e = c76234t;
                this.f309264f = f14;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new d(this.f309263e, this.f309264f, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f309262d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    C76234t c76234t = this.f309263e;
                    float f14 = this.f309264f;
                    this.f309262d = 1;
                    if (c76234t.m238823g(f14, this) == objM68194g) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(long j14, float f14, float f15, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f309250g = j14;
            this.f309251h = f14;
            this.f309252i = f15;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = C76234t.this.new a(this.f309250g, this.f309251h, this.f309252i, continuation);
            aVar.f309248e = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f309247d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f309248e;
            C84086k.m264625d(interfaceC84103o0, null, null, new C90194a(C76234t.this, this.f309250g, null), 3, null);
            C84086k.m264625d(interfaceC84103o0, null, null, new b(C76234t.this, this.f309250g, null), 3, null);
            C84086k.m264625d(interfaceC84103o0, null, null, new c(C76234t.this, this.f309251h, null), 3, null);
            return C84086k.m264625d(interfaceC84103o0, null, null, new d(C76234t.this, this.f309252i, null), 3, null);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super InterfaceC84046b2> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ZoomState.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.common.composable.image.zoom.ZoomState", m123675f = "ZoomState.kt", m123676l = {354, 360, 370, 371}, m123677m = "updateZoomState-IUXd7x4$suspendImpl")
    /* renamed from: uq1.t$b */
    public static final class b extends ContinuationImpl {

        /* renamed from: d */
        public Object f309265d;

        /* renamed from: e */
        public long f309266e;

        /* renamed from: f */
        public float f309267f;

        /* renamed from: g */
        public /* synthetic */ Object f309268g;

        /* renamed from: i */
        public int f309270i;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f309268g = obj;
            this.f309270i |= Integer.MIN_VALUE;
            return C76234t.m238809F(C76234t.this, 0L, 0L, 0.0f, 0.0f, this);
        }
    }

    public C76234t() {
        this(0.0f, 0.0f, 0.0f, 0.0f, false, false, false, false, SuggestionResultType.REGION, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x00e4, code lost:
    
        if (r5.m238816A(r7, r6) != r12) goto L43;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: F */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ java.lang.Object m238809F(uq1.C76234t r5, long r6, long r8, float r10, float r11, kotlin.coroutines.Continuation<? super kotlin.Unit> r12) {
        /*
            Method dump skipped, instructions count: 237
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: uq1.C76234t.m238809F(uq1.t, long, long, float, float, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: w */
    public static /* synthetic */ Object m238814w(C76234t c76234t, long j14, float f14, float f15, Continuation continuation, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: resetWithAnimation-M_7yMNQ");
        }
        if ((i14 & 1) != 0) {
            j14 = C21061g.INSTANCE.m61908c();
        }
        long j15 = j14;
        if ((i14 & 2) != 0) {
            f14 = 1.0f;
        }
        float f16 = f14;
        if ((i14 & 4) != 0) {
            f15 = 0.0f;
        }
        return c76234t.m238837v(j15, f16, f15, continuation);
    }

    /* renamed from: x */
    public static /* synthetic */ Object m238815x(C76234t c76234t, long j14, float f14, float f15, Continuation<? super InterfaceC84046b2> continuation) {
        return C84107p0.m264718e(c76234t.new a(j14, f14, f15, null), continuation);
    }

    /* renamed from: A */
    public final Object m238816A(float f14, Continuation<? super Unit> continuation) {
        if (!getPannable()) {
            return Unit.f159932a;
        }
        Object objM240829u = this.animatablePanY.m240829u(Boxing.m123671c(f14), continuation);
        return objM240829u == C23268a.m68194g() ? objM240829u : Unit.f159932a;
    }

    /* renamed from: B */
    public final Object m238817B(float f14, Continuation<? super Unit> continuation) {
        if (!getRotatable()) {
            return Unit.f159932a;
        }
        Object objM240829u = this.animatableRotation.m240829u(Boxing.m123671c(f14), continuation);
        return objM240829u == C23268a.m68194g() ? objM240829u : Unit.f159932a;
    }

    /* renamed from: C */
    public final Object m238818C(float f14, Continuation<? super Unit> continuation) {
        if (!getZoomable()) {
            return Unit.f159932a;
        }
        Object objM240829u = this.animatableZoom.m240829u(Boxing.m123671c(C41123b.m123978p(f14, this.zoomMin, this.zoomMax)), continuation);
        return objM240829u == C23268a.m68194g() ? objM240829u : Unit.f159932a;
    }

    /* renamed from: D */
    public void m238819D(C21061g lowerBound, C21061g upperBound) {
        this.animatablePanX.m240831w(lowerBound != null ? Float.valueOf(C21061g.m61896m(lowerBound.getPackedValue())) : null, upperBound != null ? Float.valueOf(C21061g.m61896m(upperBound.getPackedValue())) : null);
        this.animatablePanY.m240831w(lowerBound != null ? Float.valueOf(C21061g.m61897n(lowerBound.getPackedValue())) : null, upperBound != null ? Float.valueOf(C21061g.m61897n(upperBound.getPackedValue())) : null);
    }

    /* renamed from: E */
    public Object m238820E(long j14, long j15, float f14, float f15, @NotNull Continuation<? super Unit> continuation) {
        return m238809F(this, j14, j15, f14, f15, continuation);
    }

    /* renamed from: e */
    public final Object m238821e(float f14, Continuation<? super Unit> continuation) {
        Object objM240813g;
        return (getPannable() && C21061g.m61896m(m238829n()) != f14 && (objM240813g = C76878a.m240813g(this.animatablePanX, Boxing.m123671c(f14), null, null, null, continuation, 14, null)) == C23268a.m68194g()) ? objM240813g : Unit.f159932a;
    }

    /* renamed from: f */
    public final Object m238822f(float f14, Continuation<? super Unit> continuation) {
        Object objM240813g;
        return (getPannable() && C21061g.m61897n(m238829n()) != f14 && (objM240813g = C76878a.m240813g(this.animatablePanY, Boxing.m123671c(f14), null, null, null, continuation, 14, null)) == C23268a.m68194g()) ? objM240813g : Unit.f159932a;
    }

    /* renamed from: g */
    public final Object m238823g(float f14, Continuation<? super Unit> continuation) {
        Object objM240813g;
        return (getRotatable() && m238832q() != f14 && (objM240813g = C76878a.m240813g(this.animatableRotation, Boxing.m123671c(f14), null, null, null, continuation, 14, null)) == C23268a.m68194g()) ? objM240813g : Unit.f159932a;
    }

    /* renamed from: h */
    public final Object m238824h(float f14, Continuation<? super Unit> continuation) {
        if (getZoomable() && m238833r() != f14) {
            Object objM240813g = C76878a.m240813g(this.animatableZoom, Boxing.m123671c(C41123b.m123978p(f14, this.zoomMin, this.zoomMax)), null, null, null, continuation, 14, null);
            if (objM240813g == C23268a.m68194g()) {
                return objM240813g;
            }
        }
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: i */
    public final C76878a<Float, C76926m> m238825i() {
        return this.animatablePanX;
    }

    @NotNull
    /* renamed from: j */
    public final C76878a<Float, C76926m> m238826j() {
        return this.animatablePanY;
    }

    /* renamed from: k */
    public long mo238765k(long size) {
        float f14 = 1;
        return C21062h.m61909a(C41123b.m123968f((C42769r.m134846g(size) * (m238833r() - f14)) / 2.0f, 0.0f), C41123b.m123968f((C42769r.m134845f(size) * (m238833r() - f14)) / 2.0f, 0.0f));
    }

    /* renamed from: l */
    public long m238827l() {
        return mo238765k(this.size);
    }

    /* renamed from: m, reason: from getter */
    public boolean getLimitPan() {
        return this.limitPan;
    }

    /* renamed from: n */
    public final long m238829n() {
        return C21062h.m61909a(this.animatablePanX.m240822n().floatValue(), this.animatablePanY.m240822n().floatValue());
    }

    /* renamed from: o, reason: from getter */
    public boolean getPannable() {
        return this.pannable;
    }

    /* renamed from: p, reason: from getter */
    public boolean getRotatable() {
        return this.rotatable;
    }

    /* renamed from: q */
    public final float m238832q() {
        return this.animatableRotation.m240822n().floatValue();
    }

    /* renamed from: r */
    public final float m238833r() {
        return this.animatableZoom.m240822n().floatValue();
    }

    /* renamed from: s, reason: from getter */
    public final float getZoomMax() {
        return this.zoomMax;
    }

    /* renamed from: t, reason: from getter */
    public final float getZoomMin() {
        return this.zoomMin;
    }

    /* renamed from: u, reason: from getter */
    public boolean getZoomable() {
        return this.zoomable;
    }

    /* renamed from: v */
    public Object m238837v(long j14, float f14, float f15, @NotNull Continuation<? super InterfaceC84046b2> continuation) {
        return m238815x(this, j14, f14, f15, continuation);
    }

    /* renamed from: y */
    public final void m238838y(long j14) {
        this.size = j14;
    }

    /* renamed from: z */
    public final Object m238839z(float f14, Continuation<? super Unit> continuation) {
        if (!getPannable()) {
            return Unit.f159932a;
        }
        Object objM240829u = this.animatablePanX.m240829u(Boxing.m123671c(f14), continuation);
        return objM240829u == C23268a.m68194g() ? objM240829u : Unit.f159932a;
    }

    public C76234t(float f14, float f15, float f16, float f17, boolean z14, boolean z15, boolean z16, boolean z17) {
        this.zoomable = z14;
        this.pannable = z15;
        this.rotatable = z16;
        this.limitPan = z17;
        float fM123968f = C41123b.m123968f(f16, 0.5f);
        this.zoomMin = fM123968f;
        float fM123968f2 = C41123b.m123968f(f17, 1.0f);
        this.zoomMax = fM123968f2;
        float fM123978p = C41123b.m123978p(f14, fM123968f, fM123968f2);
        this.zoomInitial = fM123978p;
        float f18 = f15 % 360;
        this.rotationInitial = f18;
        this.animatablePanX = C76882b.m240842b(0.0f, 0.0f, 2, null);
        this.animatablePanY = C76882b.m240842b(0.0f, 0.0f, 2, null);
        C76878a<Float, C76926m> c76878aM240842b = C76882b.m240842b(fM123978p, 0.0f, 2, null);
        this.animatableZoom = c76878aM240842b;
        this.animatableRotation = C76882b.m240842b(f18, 0.0f, 2, null);
        this.size = C42769r.INSTANCE.m134850a();
        c76878aM240842b.m240831w(Float.valueOf(fM123968f), Float.valueOf(fM123968f2));
        if (fM123968f2 < fM123968f) {
            throw new IllegalArgumentException("Failed requirement.");
        }
    }

    public /* synthetic */ C76234t(float f14, float f15, float f16, float f17, boolean z14, boolean z15, boolean z16, boolean z17, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? 1.0f : f14, (i14 & 2) != 0 ? 0.0f : f15, (i14 & 4) != 0 ? 1.0f : f16, (i14 & 8) != 0 ? 5.0f : f17, (i14 & 16) != 0 ? true : z14, (i14 & 32) != 0 ? true : z15, (i14 & 64) != 0 ? true : z16, (i14 & 128) != 0 ? false : z17);
    }
}

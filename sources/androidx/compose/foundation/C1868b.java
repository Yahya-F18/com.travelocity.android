package androidx.compose.foundation;

import android.content.Context;
import android.os.Build;
import android.widget.EdgeEffect;
import androidx.compose.foundation.gestures.C1900a0;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.ColorKt;
import androidx.compose.p019ui.platform.C3513p1;
import androidx.compose.p019ui.platform.C3523r1;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import ju3.C38171b;
import kotlin.C53493s2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p165d1.C21062h;
import p165d1.C21067m;
import p165d1.C21068n;
import p396l2.C42770s;
import p421m1.C45869m0;
import p421m1.C45882w;
import p421m1.InterfaceC45848c;
import p421m1.InterfaceC45853e0;

/* compiled from: AndroidOverscroll.android.kt */
@Metadata(m122959d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J6\u0010\u000e\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\fH\u0016ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ?\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00102\"\u0010\u0015\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u0012H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u0019H\u0000ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001d\u001a\u00020\bH\u0000ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0016H\u0000¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0016H\u0002¢\u0006\u0004\b$\u0010 J\u001a\u0010%\u001a\u00020!2\u0006\u0010\t\u001a\u00020\bH\u0002ø\u0001\u0000¢\u0006\u0004\b%\u0010&J\u001a\u0010)\u001a\u00020(2\u0006\u0010'\u001a\u00020\bH\u0002ø\u0001\u0000¢\u0006\u0004\b)\u0010*J\u001a\u0010+\u001a\u00020(2\u0006\u0010'\u001a\u00020\bH\u0002ø\u0001\u0000¢\u0006\u0004\b+\u0010*J\u001a\u0010,\u001a\u00020(2\u0006\u0010'\u001a\u00020\bH\u0002ø\u0001\u0000¢\u0006\u0004\b,\u0010*J\u001a\u0010-\u001a\u00020(2\u0006\u0010'\u001a\u00020\bH\u0002ø\u0001\u0000¢\u0006\u0004\b-\u0010*R\u001e\u00100\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u00104\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R \u00109\u001a\b\u0012\u0004\u0012\u00020\u0016058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000e\u00106\u001a\u0004\b7\u00108R(\u0010?\u001a\u00020!8\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\b\u0017\u0010:\u0012\u0004\b>\u0010 \u001a\u0004\b;\u0010#\"\u0004\b<\u0010=R\u0016\u0010A\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010:R\u001c\u0010D\u001a\u00020\u00198\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\bB\u0010CR\u001e\u0010H\u001a\u0004\u0018\u00010E8\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\bF\u0010GR\u001a\u0010L\u001a\u00020I8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b$\u0010J\u001a\u0004\b2\u0010KR\u0014\u0010M\u001a\u00020!8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b.\u0010#\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006N"}, m122960d2 = {"Landroidx/compose/foundation/b;", "Landroidx/compose/foundation/b1;", "Landroid/content/Context;", "context", "Landroidx/compose/foundation/z0;", "overscrollConfig", "<init>", "(Landroid/content/Context;Landroidx/compose/foundation/z0;)V", "Ld1/g;", "delta", "Landroidx/compose/ui/input/nestedscroll/f;", "source", "Lkotlin/Function1;", "performScroll", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(JILkotlin/jvm/functions/Function1;)J", "Ll2/y;", "velocity", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "performFling", "", "d", "(JLkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ld1/m;", "size", "r", "(J)V", "i", "()J", "k", "()V", "", "q", "()Z", "h", "p", "(J)Z", "scroll", "", "o", "(J)F", "l", "m", "n", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ld1/g;", "pointerPosition", "Landroidx/compose/foundation/y;", "b", "Landroidx/compose/foundation/y;", "edgeEffectWrapper", "Ln0/i1;", "Ln0/i1;", "j", "()Ln0/i1;", "redrawSignal", "Z", "getInvalidationEnabled$foundation_release", "setInvalidationEnabled$foundation_release", "(Z)V", "getInvalidationEnabled$foundation_release$annotations", "invalidationEnabled", "e", "scrollCycleInProgress", PhoneLaunchActivity.TAG, "J", "containerSize", "Lm1/w;", "g", "Lm1/w;", "pointerId", "Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/Modifier;", "()Landroidx/compose/ui/Modifier;", "effectModifier", "isInProgress", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.b */
/* loaded from: classes.dex */
public final class C1868b implements InterfaceC1870b1 {

    /* renamed from: a, reason: from kotlin metadata */
    public C21061g pointerPosition;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C2662y edgeEffectWrapper;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<Unit> redrawSignal;

    /* renamed from: d, reason: from kotlin metadata */
    public boolean invalidationEnabled;

    /* renamed from: e, reason: from kotlin metadata */
    public boolean scrollCycleInProgress;

    /* renamed from: f, reason: from kotlin metadata */
    public long containerSize;

    /* renamed from: g, reason: from kotlin metadata */
    public C45882w pointerId;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final Modifier effectModifier;

    /* compiled from: AndroidOverscroll.android.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect", m123675f = "AndroidOverscroll.android.kt", m123676l = {533, 559}, m123677m = "applyToFling-BMRW4eQ")
    /* renamed from: androidx.compose.foundation.b$a */
    public static final class a extends ContinuationImpl {

        /* renamed from: d */
        public Object f9118d;

        /* renamed from: e */
        public long f9119e;

        /* renamed from: f */
        public /* synthetic */ Object f9120f;

        /* renamed from: h */
        public int f9122h;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f9120f = obj;
            this.f9122h |= Integer.MIN_VALUE;
            return C1868b.this.mo6720d(0L, null, this);
        }
    }

    /* compiled from: AndroidOverscroll.android.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lm1/e0;", "", "<anonymous>", "(Lm1/e0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect$effectModifier$1", m123675f = "AndroidOverscroll.android.kt", m123676l = {638}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.b$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC45853e0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f9123d;

        /* renamed from: e */
        public /* synthetic */ Object f9124e;

        /* compiled from: AndroidOverscroll.android.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lm1/c;", "", "<anonymous>", "(Lm1/c;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        @DebugMetadata(m123674c = "androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect$effectModifier$1$1", m123675f = "AndroidOverscroll.android.kt", m123676l = {639, 643}, m123677m = "invokeSuspend")
        @SourceDebugExtension
        /* renamed from: androidx.compose.foundation.b$b$a */
        public static final class a extends RestrictedSuspendLambda implements Function2<InterfaceC45848c, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f9126d;

            /* renamed from: e */
            public /* synthetic */ Object f9127e;

            /* renamed from: f */
            public final /* synthetic */ C1868b f9128f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C1868b c1868b, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f9128f = c1868b;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                a aVar = new a(this.f9128f, continuation);
                aVar.f9127e = obj;
                return aVar;
            }

            /* JADX WARN: Code restructure failed: missing block: B:16:0x0066, code lost:
            
                if (r13 != r0) goto L18;
             */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0066 -> B:18:0x0069). Please report as a decompilation issue!!! */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r13) {
                /*
                    Method dump skipped, instructions count: 234
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.C1868b.b.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(@NotNull InterfaceC45848c interfaceC45848c, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC45848c, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        public b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            b bVar = C1868b.this.new b(continuation);
            bVar.f9124e = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f9123d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC45853e0 interfaceC45853e0 = (InterfaceC45853e0) this.f9124e;
                a aVar = new a(C1868b.this, null);
                this.f9123d = 1;
                if (C1900a0.m6816d(interfaceC45853e0, aVar, this) == objM68194g) {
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
        public final Object invoke(@NotNull InterfaceC45853e0 interfaceC45853e0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC45853e0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: InspectableValue.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/platform/r1;", "", "invoke", "(Landroidx/compose/ui/platform/r1;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.b$c */
    public static final class c extends Lambda implements Function1<C3523r1, Unit> {
        public c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3523r1 c3523r1) {
            invoke2(c3523r1);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull C3523r1 c3523r1) {
            c3523r1.m15214d("overscroll");
            c3523r1.m15215e(C1868b.this);
        }
    }

    /* compiled from: InspectableValue.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/platform/r1;", "", "invoke", "(Landroidx/compose/ui/platform/r1;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.b$d */
    public static final class d extends Lambda implements Function1<C3523r1, Unit> {
        public d() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3523r1 c3523r1) {
            invoke2(c3523r1);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull C3523r1 c3523r1) {
            c3523r1.m15214d("overscroll");
            c3523r1.m15215e(C1868b.this);
        }
    }

    public C1868b(@NotNull Context context, @NotNull OverscrollConfiguration overscrollConfiguration) {
        Modifier drawGlowOverscrollModifier;
        C2662y c2662y = new C2662y(context, ColorKt.m279789toArgb8_81llA(overscrollConfiguration.getGlowColor()));
        this.edgeEffectWrapper = c2662y;
        Unit unit = Unit.f159932a;
        this.redrawSignal = C53493s2.m167623j(unit, C53493s2.m167625l());
        this.invalidationEnabled = true;
        this.containerSize = C21067m.INSTANCE.m61975b();
        Modifier modifierM144485d = C45869m0.m144485d(Modifier.INSTANCE, unit, new b(null));
        if (Build.VERSION.SDK_INT >= 31) {
            drawGlowOverscrollModifier = new DrawStretchOverscrollModifier(this, c2662y, C3513p1.m15203b() ? new c() : C3513p1.m15202a());
        } else {
            drawGlowOverscrollModifier = new DrawGlowOverscrollModifier(this, c2662y, overscrollConfiguration, C3513p1.m15203b() ? new d() : C3513p1.m15202a());
        }
        this.effectModifier = modifierM144485d.then(drawGlowOverscrollModifier);
    }

    @Override // androidx.compose.foundation.InterfaceC1870b1
    /* renamed from: a */
    public boolean mo6717a() {
        C2662y c2662y = this.edgeEffectWrapper;
        EdgeEffect edgeEffect = c2662y.topEffect;
        if (edgeEffect != null && C2660x.f13787a.m10497b(edgeEffect) != 0.0f) {
            return true;
        }
        EdgeEffect edgeEffect2 = c2662y.bottomEffect;
        if (edgeEffect2 != null && C2660x.f13787a.m10497b(edgeEffect2) != 0.0f) {
            return true;
        }
        EdgeEffect edgeEffect3 = c2662y.leftEffect;
        if (edgeEffect3 != null && C2660x.f13787a.m10497b(edgeEffect3) != 0.0f) {
            return true;
        }
        EdgeEffect edgeEffect4 = c2662y.rightEffect;
        return (edgeEffect4 == null || C2660x.f13787a.m10497b(edgeEffect4) == 0.0f) ? false : true;
    }

    @Override // androidx.compose.foundation.InterfaceC1870b1
    @NotNull
    /* renamed from: b, reason: from getter */
    public Modifier getEffectModifier() {
        return this.effectModifier;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x011b A[ADDED_TO_REGION] */
    @Override // androidx.compose.foundation.InterfaceC1870b1
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public long mo6719c(long r11, int r13, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super p165d1.C21061g, p165d1.C21061g> r14) {
        /*
            Method dump skipped, instructions count: 304
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.C1868b.mo6719c(long, int, kotlin.jvm.functions.Function1):long");
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x005b, code lost:
    
        if (r16.invoke(r0, r3) == r4) goto L50;
     */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // androidx.compose.foundation.InterfaceC1870b1
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object mo6720d(long r14, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function2<? super p396l2.C42776y, ? super kotlin.coroutines.Continuation<? super p396l2.C42776y>, ? extends java.lang.Object> r16, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r17) {
        /*
            Method dump skipped, instructions count: 449
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.C1868b.mo6720d(long, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: h */
    public final void m6721h() {
        boolean zIsFinished;
        C2662y c2662y = this.edgeEffectWrapper;
        EdgeEffect edgeEffect = c2662y.topEffect;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            zIsFinished = edgeEffect.isFinished();
        } else {
            zIsFinished = false;
        }
        EdgeEffect edgeEffect2 = c2662y.bottomEffect;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            zIsFinished = edgeEffect2.isFinished() || zIsFinished;
        }
        EdgeEffect edgeEffect3 = c2662y.leftEffect;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            zIsFinished = edgeEffect3.isFinished() || zIsFinished;
        }
        EdgeEffect edgeEffect4 = c2662y.rightEffect;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            zIsFinished = edgeEffect4.isFinished() || zIsFinished;
        }
        if (zIsFinished) {
            m6724k();
        }
    }

    /* renamed from: i */
    public final long m6722i() {
        C21061g c21061g = this.pointerPosition;
        long packedValue = c21061g != null ? c21061g.getPackedValue() : C21068n.m61977b(this.containerSize);
        return C21062h.m61909a(C21061g.m61896m(packedValue) / C21067m.m61968i(this.containerSize), C21061g.m61897n(packedValue) / C21067m.m61966g(this.containerSize));
    }

    @NotNull
    /* renamed from: j */
    public final InterfaceC53449i1<Unit> m6723j() {
        return this.redrawSignal;
    }

    /* renamed from: k */
    public final void m6724k() {
        if (this.invalidationEnabled) {
            this.redrawSignal.setValue(Unit.f159932a);
        }
    }

    /* renamed from: l */
    public final float m6725l(long scroll) {
        float fM61896m = C21061g.m61896m(m6722i());
        float fM61897n = C21061g.m61897n(scroll) / C21067m.m61966g(this.containerSize);
        EdgeEffect edgeEffectM10508f = this.edgeEffectWrapper.m10508f();
        C2660x c2660x = C2660x.f13787a;
        return c2660x.m10497b(edgeEffectM10508f) == 0.0f ? (-c2660x.m10499d(edgeEffectM10508f, -fM61897n, 1 - fM61896m)) * C21067m.m61966g(this.containerSize) : C21061g.m61897n(scroll);
    }

    /* renamed from: m */
    public final float m6726m(long scroll) {
        float fM61897n = C21061g.m61897n(m6722i());
        float fM61896m = C21061g.m61896m(scroll) / C21067m.m61968i(this.containerSize);
        EdgeEffect edgeEffectM10510h = this.edgeEffectWrapper.m10510h();
        C2660x c2660x = C2660x.f13787a;
        return c2660x.m10497b(edgeEffectM10510h) == 0.0f ? c2660x.m10499d(edgeEffectM10510h, fM61896m, 1 - fM61897n) * C21067m.m61968i(this.containerSize) : C21061g.m61896m(scroll);
    }

    /* renamed from: n */
    public final float m6727n(long scroll) {
        float fM61897n = C21061g.m61897n(m6722i());
        float fM61896m = C21061g.m61896m(scroll) / C21067m.m61968i(this.containerSize);
        EdgeEffect edgeEffectM10512j = this.edgeEffectWrapper.m10512j();
        C2660x c2660x = C2660x.f13787a;
        return c2660x.m10497b(edgeEffectM10512j) == 0.0f ? (-c2660x.m10499d(edgeEffectM10512j, -fM61896m, fM61897n)) * C21067m.m61968i(this.containerSize) : C21061g.m61896m(scroll);
    }

    /* renamed from: o */
    public final float m6728o(long scroll) {
        float fM61896m = C21061g.m61896m(m6722i());
        float fM61897n = C21061g.m61897n(scroll) / C21067m.m61966g(this.containerSize);
        EdgeEffect edgeEffectM10514l = this.edgeEffectWrapper.m10514l();
        C2660x c2660x = C2660x.f13787a;
        return c2660x.m10497b(edgeEffectM10514l) == 0.0f ? c2660x.m10499d(edgeEffectM10514l, fM61897n, fM61896m) * C21067m.m61966g(this.containerSize) : C21061g.m61897n(scroll);
    }

    /* renamed from: p */
    public final boolean m6729p(long delta) {
        boolean z14;
        if (!this.edgeEffectWrapper.m10520r() || C21061g.m61896m(delta) >= 0.0f) {
            z14 = false;
        } else {
            C2660x.f13787a.m10500e(this.edgeEffectWrapper.m10510h(), C21061g.m61896m(delta));
            z14 = !this.edgeEffectWrapper.m10520r();
        }
        if (this.edgeEffectWrapper.m10523u() && C21061g.m61896m(delta) > 0.0f) {
            C2660x.f13787a.m10500e(this.edgeEffectWrapper.m10512j(), C21061g.m61896m(delta));
            z14 = z14 || !this.edgeEffectWrapper.m10523u();
        }
        if (this.edgeEffectWrapper.m10527y() && C21061g.m61897n(delta) < 0.0f) {
            C2660x.f13787a.m10500e(this.edgeEffectWrapper.m10514l(), C21061g.m61897n(delta));
            z14 = z14 || !this.edgeEffectWrapper.m10527y();
        }
        if (!this.edgeEffectWrapper.m10517o() || C21061g.m61897n(delta) <= 0.0f) {
            return z14;
        }
        C2660x.f13787a.m10500e(this.edgeEffectWrapper.m10508f(), C21061g.m61897n(delta));
        return z14 || !this.edgeEffectWrapper.m10517o();
    }

    /* renamed from: q */
    public final boolean m6730q() {
        boolean z14;
        if (this.edgeEffectWrapper.m10522t()) {
            m6726m(C21061g.INSTANCE.m61908c());
            z14 = true;
        } else {
            z14 = false;
        }
        if (this.edgeEffectWrapper.m10525w()) {
            m6727n(C21061g.INSTANCE.m61908c());
            z14 = true;
        }
        if (this.edgeEffectWrapper.m10505A()) {
            m6728o(C21061g.INSTANCE.m61908c());
            z14 = true;
        }
        if (!this.edgeEffectWrapper.m10519q()) {
            return z14;
        }
        m6725l(C21061g.INSTANCE.m61908c());
        return true;
    }

    /* renamed from: r */
    public final void m6731r(long size) {
        boolean zM61965f = C21067m.m61965f(this.containerSize, C21067m.INSTANCE.m61975b());
        boolean zM61965f2 = C21067m.m61965f(size, this.containerSize);
        this.containerSize = size;
        if (!zM61965f2) {
            this.edgeEffectWrapper.m10506B(C42770s.m134851a(C38171b.m114355d(C21067m.m61968i(size)), C38171b.m114355d(C21067m.m61966g(size))));
        }
        if (zM61965f || zM61965f2) {
            return;
        }
        m6724k();
        m6721h();
    }
}

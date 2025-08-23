package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.gestures.C1900a0;
import androidx.compose.foundation.gestures.C1931p;
import androidx.compose.foundation.text.InterfaceC2395i0;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.InterfaceC3450c3;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import du3.C23268a;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p165d1.C21062h;
import p421m1.C45861i0;
import p421m1.C45868m;
import p421m1.C45869m0;
import p421m1.C45870n;
import p421m1.InterfaceC45848c;
import p421m1.InterfaceC45853e0;
import p421m1.PointerInputChange;

/* compiled from: SelectionGestures.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u001a'\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a#\u0010\u000b\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a$\u0010\u0011\u001a\u00020\u0003*\u00020\r2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000fH\u0082@¢\u0006\u0004\b\u0011\u0010\u0012\u001a,\u0010\u0015\u001a\u00020\u0003*\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000fH\u0082@¢\u0006\u0004\b\u0015\u0010\u0016\u001a$\u0010\u0018\u001a\u00020\u0003*\u00020\u00172\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0080@¢\u0006\u0004\b\u0018\u0010\u0019\u001a$\u0010\u001b\u001a\u00020\u0003*\u00020\r2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\u000fH\u0082@¢\u0006\u0004\b\u001b\u0010\u0012\u001a$\u0010\u001c\u001a\u00020\u0003*\u00020\r2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\u000fH\u0082@¢\u0006\u0004\b\u001c\u0010\u0012\u001a,\u0010\u001d\u001a\u00020\u0003*\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000fH\u0082@¢\u0006\u0004\b\u001d\u0010\u0016\u001a\u0014\u0010\u001e\u001a\u00020\u000f*\u00020\rH\u0082@¢\u0006\u0004\b\u001e\u0010\u001f\u001a'\u0010%\u001a\u00020\u00022\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\"H\u0002¢\u0006\u0004\b%\u0010&\"\u0018\u0010)\u001a\u00020\u0002*\u00020\u000f8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(¨\u0006*"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "Lkotlin/Function1;", "", "", "updateTouchMode", "r", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/Modifier;", "Landroidx/compose/foundation/text/selection/j;", "mouseSelectionObserver", "Landroidx/compose/foundation/text/i0;", "textDragObserver", "m", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/text/selection/j;Landroidx/compose/foundation/text/i0;)Landroidx/compose/ui/Modifier;", "Lm1/c;", "observer", "Lm1/m;", "down", "o", "(Lm1/c;Landroidx/compose/foundation/text/i0;Lm1/m;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/foundation/text/selection/d;", "clicksCounter", "k", "(Lm1/c;Landroidx/compose/foundation/text/selection/j;Landroidx/compose/foundation/text/selection/d;Lm1/m;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lm1/e0;", "n", "(Lm1/e0;Landroidx/compose/foundation/text/selection/j;Landroidx/compose/foundation/text/i0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "downEvent", "p", "q", "l", "h", "(Lm1/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/ui/platform/c3;", "viewConfiguration", "Lm1/x;", "change1", "change2", "i", "(Landroidx/compose/ui/platform/c3;Lm1/x;Lm1/x;)Z", "j", "(Lm1/m;)Z", "isPrecisePointer", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.text.selection.z */
/* loaded from: classes.dex */
public final class C2639z {

    /* compiled from: SelectionGestures.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.compose.foundation.text.selection.SelectionGesturesKt", m123675f = "SelectionGestures.kt", m123676l = {425}, m123677m = "awaitDown")
    /* renamed from: androidx.compose.foundation.text.selection.z$a */
    public static final class a extends ContinuationImpl {

        /* renamed from: d */
        public Object f13621d;

        /* renamed from: e */
        public /* synthetic */ Object f13622e;

        /* renamed from: f */
        public int f13623f;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f13622e = obj;
            this.f13623f |= Integer.MIN_VALUE;
            return C2639z.m10379h(null, this);
        }
    }

    /* compiled from: SelectionGestures.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.compose.foundation.text.selection.SelectionGesturesKt", m123675f = "SelectionGestures.kt", m123676l = {158, 181}, m123677m = "mouseSelection")
    /* renamed from: androidx.compose.foundation.text.selection.z$b */
    public static final class b extends ContinuationImpl {

        /* renamed from: d */
        public Object f13624d;

        /* renamed from: e */
        public Object f13625e;

        /* renamed from: f */
        public /* synthetic */ Object f13626f;

        /* renamed from: g */
        public int f13627g;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f13626f = obj;
            this.f13627g |= Integer.MIN_VALUE;
            return C2639z.m10382k(null, null, null, null, this);
        }
    }

    /* compiled from: SelectionGestures.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lm1/x;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lm1/x;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.selection.z$c */
    public static final class c extends Lambda implements Function1<PointerInputChange, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC2610j f13628d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InterfaceC2610j interfaceC2610j) {
            super(1);
            this.f13628d = interfaceC2610j;
        }

        /* renamed from: a */
        public final void m10390a(@NotNull PointerInputChange pointerInputChange) {
            if (this.f13628d.mo9722c(pointerInputChange.getPosition())) {
                pointerInputChange.m144570a();
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(PointerInputChange pointerInputChange) {
            m10390a(pointerInputChange);
            return Unit.f159932a;
        }
    }

    /* compiled from: SelectionGestures.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lm1/x;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lm1/x;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.selection.z$d */
    public static final class d extends Lambda implements Function1<PointerInputChange, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC2610j f13629d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC2636w f13630e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(InterfaceC2610j interfaceC2610j, InterfaceC2636w interfaceC2636w) {
            super(1);
            this.f13629d = interfaceC2610j;
            this.f13630e = interfaceC2636w;
        }

        /* renamed from: a */
        public final void m10391a(@NotNull PointerInputChange pointerInputChange) {
            if (this.f13629d.mo9720a(pointerInputChange.getPosition(), this.f13630e)) {
                pointerInputChange.m144570a();
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(PointerInputChange pointerInputChange) {
            m10391a(pointerInputChange);
            return Unit.f159932a;
        }
    }

    /* compiled from: SelectionGestures.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.compose.foundation.text.selection.SelectionGesturesKt", m123675f = "SelectionGestures.kt", m123676l = {351, 377}, m123677m = "mouseSelectionBtf2")
    /* renamed from: androidx.compose.foundation.text.selection.z$e */
    public static final class e extends ContinuationImpl {

        /* renamed from: d */
        public Object f13631d;

        /* renamed from: e */
        public Object f13632e;

        /* renamed from: f */
        public /* synthetic */ Object f13633f;

        /* renamed from: g */
        public int f13634g;

        public e(Continuation<? super e> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f13633f = obj;
            this.f13634g |= Integer.MIN_VALUE;
            return C2639z.m10383l(null, null, null, null, this);
        }
    }

    /* compiled from: SelectionGestures.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lm1/x;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lm1/x;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.selection.z$f */
    public static final class f extends Lambda implements Function1<PointerInputChange, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC2610j f13635d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(InterfaceC2610j interfaceC2610j) {
            super(1);
            this.f13635d = interfaceC2610j;
        }

        /* renamed from: a */
        public final void m10392a(@NotNull PointerInputChange pointerInputChange) {
            if (this.f13635d.mo9722c(pointerInputChange.getPosition())) {
                pointerInputChange.m144570a();
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(PointerInputChange pointerInputChange) {
            m10392a(pointerInputChange);
            return Unit.f159932a;
        }
    }

    /* compiled from: SelectionGestures.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lm1/x;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lm1/x;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.selection.z$g */
    public static final class g extends Lambda implements Function1<PointerInputChange, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC2610j f13636d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC2636w f13637e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(InterfaceC2610j interfaceC2610j, InterfaceC2636w interfaceC2636w) {
            super(1);
            this.f13636d = interfaceC2610j;
            this.f13637e = interfaceC2636w;
        }

        /* renamed from: a */
        public final void m10393a(@NotNull PointerInputChange pointerInputChange) {
            if (this.f13636d.mo9720a(pointerInputChange.getPosition(), this.f13637e)) {
                pointerInputChange.m144570a();
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(PointerInputChange pointerInputChange) {
            m10393a(pointerInputChange);
            return Unit.f159932a;
        }
    }

    /* compiled from: SelectionGestures.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lm1/e0;", "", "<anonymous>", "(Lm1/e0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.text.selection.SelectionGesturesKt$selectionGestureInput$1", m123675f = "SelectionGestures.kt", m123676l = {104}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.text.selection.z$h */
    public static final class h extends SuspendLambda implements Function2<InterfaceC45853e0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f13638d;

        /* renamed from: e */
        public /* synthetic */ Object f13639e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC2610j f13640f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC2395i0 f13641g;

        /* compiled from: SelectionGestures.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lm1/c;", "", "<anonymous>", "(Lm1/c;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        @DebugMetadata(m123674c = "androidx.compose.foundation.text.selection.SelectionGesturesKt$selectionGestureInput$1$1", m123675f = "SelectionGestures.kt", m123676l = {105, OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_NEW_GROUP_ADDED, 113}, m123677m = "invokeSuspend")
        @SourceDebugExtension
        /* renamed from: androidx.compose.foundation.text.selection.z$h$a */
        public static final class a extends RestrictedSuspendLambda implements Function2<InterfaceC45848c, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f13642d;

            /* renamed from: e */
            public /* synthetic */ Object f13643e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC2610j f13644f;

            /* renamed from: g */
            public final /* synthetic */ C2598d f13645g;

            /* renamed from: h */
            public final /* synthetic */ InterfaceC2395i0 f13646h;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC2610j interfaceC2610j, C2598d c2598d, InterfaceC2395i0 interfaceC2395i0, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f13644f = interfaceC2610j;
                this.f13645g = c2598d;
                this.f13646h = interfaceC2395i0;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                a aVar = new a(this.f13644f, this.f13645g, this.f13646h, continuation);
                aVar.f13643e = obj;
                return aVar;
            }

            /* JADX WARN: Code restructure failed: missing block: B:26:0x0074, code lost:
            
                if (androidx.compose.foundation.text.selection.C2639z.m10382k(r1, r2, r4, r10, r9) == r0) goto L32;
             */
            /* JADX WARN: Code restructure failed: missing block: B:31:0x0087, code lost:
            
                if (androidx.compose.foundation.text.selection.C2639z.m10386o(r1, r3, r10, r9) == r0) goto L32;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r10) {
                /*
                    r9 = this;
                    java.lang.Object r0 = du3.C23268a.m68194g()
                    int r1 = r9.f13642d
                    r2 = 3
                    r3 = 2
                    r4 = 1
                    if (r1 == 0) goto L27
                    if (r1 == r4) goto L1f
                    if (r1 == r3) goto L1a
                    if (r1 != r2) goto L12
                    goto L1a
                L12:
                    java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                    java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                    r9.<init>(r10)
                    throw r9
                L1a:
                    kotlin.ResultKt.m122984b(r10)
                    goto L8a
                L1f:
                    java.lang.Object r1 = r9.f13643e
                    m1.c r1 = (p421m1.InterfaceC45848c) r1
                    kotlin.ResultKt.m122984b(r10)
                    goto L3a
                L27:
                    kotlin.ResultKt.m122984b(r10)
                    java.lang.Object r10 = r9.f13643e
                    r1 = r10
                    m1.c r1 = (p421m1.InterfaceC45848c) r1
                    r9.f13643e = r1
                    r9.f13642d = r4
                    java.lang.Object r10 = androidx.compose.foundation.text.selection.C2639z.m10372a(r1, r9)
                    if (r10 != r0) goto L3a
                    goto L89
                L3a:
                    m1.m r10 = (p421m1.C45868m) r10
                    boolean r4 = androidx.compose.foundation.text.selection.C2639z.m10381j(r10)
                    r5 = 0
                    if (r4 == 0) goto L77
                    int r4 = r10.getButtons()
                    boolean r4 = p421m1.C45876q.m144532b(r4)
                    if (r4 == 0) goto L77
                    java.util.List r4 = r10.m144477c()
                    int r6 = r4.size()
                    r7 = 0
                L56:
                    if (r7 >= r6) goto L68
                    java.lang.Object r8 = r4.get(r7)
                    m1.x r8 = (p421m1.PointerInputChange) r8
                    boolean r8 = r8.m144584p()
                    if (r8 == 0) goto L65
                    goto L77
                L65:
                    int r7 = r7 + 1
                    goto L56
                L68:
                    androidx.compose.foundation.text.selection.j r2 = r9.f13644f
                    androidx.compose.foundation.text.selection.d r4 = r9.f13645g
                    r9.f13643e = r5
                    r9.f13642d = r3
                    java.lang.Object r9 = androidx.compose.foundation.text.selection.C2639z.m10374c(r1, r2, r4, r10, r9)
                    if (r9 != r0) goto L8a
                    goto L89
                L77:
                    boolean r3 = androidx.compose.foundation.text.selection.C2639z.m10381j(r10)
                    if (r3 != 0) goto L8a
                    androidx.compose.foundation.text.i0 r3 = r9.f13646h
                    r9.f13643e = r5
                    r9.f13642d = r2
                    java.lang.Object r9 = androidx.compose.foundation.text.selection.C2639z.m10376e(r1, r3, r10, r9)
                    if (r9 != r0) goto L8a
                L89:
                    return r0
                L8a:
                    kotlin.Unit r9 = kotlin.Unit.f159932a
                    return r9
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.selection.C2639z.h.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(@NotNull InterfaceC45848c interfaceC45848c, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC45848c, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(InterfaceC2610j interfaceC2610j, InterfaceC2395i0 interfaceC2395i0, Continuation<? super h> continuation) {
            super(2, continuation);
            this.f13640f = interfaceC2610j;
            this.f13641g = interfaceC2395i0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            h hVar = new h(this.f13640f, this.f13641g, continuation);
            hVar.f13639e = obj;
            return hVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f13638d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC45853e0 interfaceC45853e0 = (InterfaceC45853e0) this.f13639e;
                a aVar = new a(this.f13640f, new C2598d(interfaceC45853e0.getViewConfiguration()), this.f13641g, null);
                this.f13638d = 1;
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
            return ((h) create(interfaceC45853e0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SelectionGestures.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lm1/c;", "", "<anonymous>", "(Lm1/c;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.text.selection.SelectionGesturesKt$selectionGesturePointerInputBtf2$2", m123675f = "SelectionGestures.kt", m123676l = {OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_MOVED_REGION, 217, PhoneLaunchActivity.RequestCodeConstants.LEARN_MORE_ABOUT_LOYALTY_REQUEST_CODE, 221}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.text.selection.z$i */
    public static final class i extends RestrictedSuspendLambda implements Function2<InterfaceC45848c, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f13647d;

        /* renamed from: e */
        public /* synthetic */ Object f13648e;

        /* renamed from: f */
        public final /* synthetic */ C2598d f13649f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC2610j f13650g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC2395i0 f13651h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(C2598d c2598d, InterfaceC2610j interfaceC2610j, InterfaceC2395i0 interfaceC2395i0, Continuation<? super i> continuation) {
            super(2, continuation);
            this.f13649f = c2598d;
            this.f13650g = interfaceC2610j;
            this.f13651h = interfaceC2395i0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            i iVar = new i(this.f13649f, this.f13650g, this.f13651h, continuation);
            iVar.f13648e = obj;
            return iVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:27:0x007c, code lost:
        
            if (androidx.compose.foundation.text.selection.C2639z.m10383l(r1, r2, r3, r13, r12) == r0) goto L37;
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x0093, code lost:
        
            if (androidx.compose.foundation.text.selection.C2639z.m10387p(r1, r2, r13, r12) == r0) goto L37;
         */
        /* JADX WARN: Code restructure failed: missing block: B:36:0x00a0, code lost:
        
            if (androidx.compose.foundation.text.selection.C2639z.m10388q(r1, r3, r13, r12) == r0) goto L37;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r13) {
            /*
                r12 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r12.f13647d
                r2 = 4
                r3 = 3
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L2a
                if (r1 == r5) goto L22
                if (r1 == r4) goto L1d
                if (r1 == r3) goto L1d
                if (r1 != r2) goto L15
                goto L1d
            L15:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r13)
                throw r12
            L1d:
                kotlin.ResultKt.m122984b(r13)
                goto La3
            L22:
                java.lang.Object r1 = r12.f13648e
                m1.c r1 = (p421m1.InterfaceC45848c) r1
                kotlin.ResultKt.m122984b(r13)
                goto L3d
            L2a:
                kotlin.ResultKt.m122984b(r13)
                java.lang.Object r13 = r12.f13648e
                r1 = r13
                m1.c r1 = (p421m1.InterfaceC45848c) r1
                r12.f13648e = r1
                r12.f13647d = r5
                java.lang.Object r13 = androidx.compose.foundation.text.selection.C2639z.m10372a(r1, r12)
                if (r13 != r0) goto L3d
                goto La2
            L3d:
                m1.m r13 = (p421m1.C45868m) r13
                androidx.compose.foundation.text.selection.d r6 = r12.f13649f
                r6.m9990d(r13)
                boolean r6 = androidx.compose.foundation.text.selection.C2639z.m10381j(r13)
                r7 = 0
                if (r6 == 0) goto L7f
                int r8 = r13.getButtons()
                boolean r8 = p421m1.C45876q.m144532b(r8)
                if (r8 == 0) goto L7f
                java.util.List r8 = r13.m144477c()
                int r9 = r8.size()
                r10 = 0
            L5e:
                if (r10 >= r9) goto L70
                java.lang.Object r11 = r8.get(r10)
                m1.x r11 = (p421m1.PointerInputChange) r11
                boolean r11 = r11.m144584p()
                if (r11 == 0) goto L6d
                goto L7f
            L6d:
                int r10 = r10 + 1
                goto L5e
            L70:
                androidx.compose.foundation.text.selection.j r2 = r12.f13650g
                androidx.compose.foundation.text.selection.d r3 = r12.f13649f
                r12.f13648e = r7
                r12.f13647d = r4
                java.lang.Object r12 = androidx.compose.foundation.text.selection.C2639z.m10375d(r1, r2, r3, r13, r12)
                if (r12 != r0) goto La3
                goto La2
            L7f:
                if (r6 != 0) goto La3
                androidx.compose.foundation.text.selection.d r4 = r12.f13649f
                int r4 = r4.m9987a()
                if (r4 != r5) goto L96
                androidx.compose.foundation.text.i0 r2 = r12.f13651h
                r12.f13648e = r7
                r12.f13647d = r3
                java.lang.Object r12 = androidx.compose.foundation.text.selection.C2639z.m10377f(r1, r2, r13, r12)
                if (r12 != r0) goto La3
                goto La2
            L96:
                androidx.compose.foundation.text.i0 r3 = r12.f13651h
                r12.f13648e = r7
                r12.f13647d = r2
                java.lang.Object r12 = androidx.compose.foundation.text.selection.C2639z.m10378g(r1, r3, r13, r12)
                if (r12 != r0) goto La3
            La2:
                return r0
            La3:
                kotlin.Unit r12 = kotlin.Unit.f159932a
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.selection.C2639z.i.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC45848c interfaceC45848c, Continuation<? super Unit> continuation) {
            return ((i) create(interfaceC45848c, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SelectionGestures.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.compose.foundation.text.selection.SelectionGesturesKt", m123675f = "SelectionGestures.kt", m123676l = {124, 128}, m123677m = "touchSelection")
    /* renamed from: androidx.compose.foundation.text.selection.z$j */
    public static final class j extends ContinuationImpl {

        /* renamed from: d */
        public Object f13652d;

        /* renamed from: e */
        public Object f13653e;

        /* renamed from: f */
        public Object f13654f;

        /* renamed from: g */
        public /* synthetic */ Object f13655g;

        /* renamed from: h */
        public int f13656h;

        public j(Continuation<? super j> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f13655g = obj;
            this.f13656h |= Integer.MIN_VALUE;
            return C2639z.m10386o(null, null, null, this);
        }
    }

    /* compiled from: SelectionGestures.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lm1/x;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lm1/x;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.selection.z$k */
    public static final class k extends Lambda implements Function1<PointerInputChange, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC2395i0 f13657d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(InterfaceC2395i0 interfaceC2395i0) {
            super(1);
            this.f13657d = interfaceC2395i0;
        }

        /* renamed from: a */
        public final void m10394a(@NotNull PointerInputChange pointerInputChange) {
            this.f13657d.mo9035b(C45870n.m144493g(pointerInputChange));
            pointerInputChange.m144570a();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(PointerInputChange pointerInputChange) {
            m10394a(pointerInputChange);
            return Unit.f159932a;
        }
    }

    /* compiled from: SelectionGestures.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.compose.foundation.text.selection.SelectionGesturesKt", m123675f = "SelectionGestures.kt", m123676l = {238, 241}, m123677m = "touchSelectionFirstPress")
    /* renamed from: androidx.compose.foundation.text.selection.z$l */
    public static final class l extends ContinuationImpl {

        /* renamed from: d */
        public Object f13658d;

        /* renamed from: e */
        public Object f13659e;

        /* renamed from: f */
        public Object f13660f;

        /* renamed from: g */
        public /* synthetic */ Object f13661g;

        /* renamed from: h */
        public int f13662h;

        public l(Continuation<? super l> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f13661g = obj;
            this.f13662h |= Integer.MIN_VALUE;
            return C2639z.m10387p(null, null, null, this);
        }
    }

    /* compiled from: SelectionGestures.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lm1/x;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lm1/x;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.selection.z$m */
    public static final class m extends Lambda implements Function1<PointerInputChange, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC2395i0 f13663d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(InterfaceC2395i0 interfaceC2395i0) {
            super(1);
            this.f13663d = interfaceC2395i0;
        }

        /* renamed from: a */
        public final void m10395a(@NotNull PointerInputChange pointerInputChange) {
            this.f13663d.mo9035b(C45870n.m144493g(pointerInputChange));
            pointerInputChange.m144570a();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(PointerInputChange pointerInputChange) {
            m10395a(pointerInputChange);
            return Unit.f159932a;
        }
    }

    /* compiled from: SelectionGestures.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.compose.foundation.text.selection.SelectionGesturesKt", m123675f = "SelectionGestures.kt", m123676l = {276, 315}, m123677m = "touchSelectionSubsequentPress")
    /* renamed from: androidx.compose.foundation.text.selection.z$n */
    public static final class n extends ContinuationImpl {

        /* renamed from: d */
        public Object f13664d;

        /* renamed from: e */
        public Object f13665e;

        /* renamed from: f */
        public Object f13666f;

        /* renamed from: g */
        public Object f13667g;

        /* renamed from: h */
        public long f13668h;

        /* renamed from: i */
        public /* synthetic */ Object f13669i;

        /* renamed from: j */
        public int f13670j;

        public n(Continuation<? super n> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f13669i = obj;
            this.f13670j |= Integer.MIN_VALUE;
            return C2639z.m10388q(null, null, null, this);
        }
    }

    /* compiled from: SelectionGestures.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lm1/c;", "Landroidx/compose/foundation/text/selection/g;", "<anonymous>", "(Lm1/c;)Landroidx/compose/foundation/text/selection/g;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.text.selection.SelectionGesturesKt$touchSelectionSubsequentPress$downResolution$1", m123675f = "SelectionGestures.kt", m123676l = {277}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.text.selection.z$o */
    public static final class o extends RestrictedSuspendLambda implements Function2<InterfaceC45848c, Continuation<? super EnumC2604g>, Object> {

        /* renamed from: d */
        public int f13671d;

        /* renamed from: e */
        public /* synthetic */ Object f13672e;

        /* renamed from: f */
        public final /* synthetic */ long f13673f;

        /* renamed from: g */
        public final /* synthetic */ Ref.LongRef f13674g;

        /* compiled from: SelectionGestures.kt */
        @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Lm1/x;", "change", "Ld1/g;", "slop", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lm1/x;J)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.foundation.text.selection.z$o$a */
        public static final class a extends Lambda implements Function2<PointerInputChange, C21061g, Unit> {

            /* renamed from: d */
            public final /* synthetic */ Ref.LongRef f13675d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Ref.LongRef longRef) {
                super(2);
                this.f13675d = longRef;
            }

            /* renamed from: a */
            public final void m10396a(@NotNull PointerInputChange pointerInputChange, long j14) {
                pointerInputChange.m144570a();
                this.f13675d.f160327d = j14;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(PointerInputChange pointerInputChange, C21061g c21061g) {
                m10396a(pointerInputChange, c21061g.getPackedValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(long j14, Ref.LongRef longRef, Continuation<? super o> continuation) {
            super(2, continuation);
            this.f13673f = j14;
            this.f13674g = longRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            o oVar = new o(this.f13673f, this.f13674g, continuation);
            oVar.f13672e = obj;
            return oVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            InterfaceC45848c interfaceC45848c;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f13671d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC45848c interfaceC45848c2 = (InterfaceC45848c) this.f13672e;
                long j14 = this.f13673f;
                a aVar = new a(this.f13674g);
                this.f13672e = interfaceC45848c2;
                this.f13671d = 1;
                Object objM6983e = C1931p.m6983e(interfaceC45848c2, j14, aVar, this);
                if (objM6983e == objM68194g) {
                    return objM68194g;
                }
                interfaceC45848c = interfaceC45848c2;
                obj = objM6983e;
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC45848c = (InterfaceC45848c) this.f13672e;
                ResultKt.m122984b(obj);
            }
            if (((PointerInputChange) obj) != null && C21062h.m61911c(this.f13674g.f160327d)) {
                return EnumC2604g.Drag;
            }
            PointerInputChange pointerInputChange = (PointerInputChange) CollectionsKt.m123361v0(interfaceC45848c.mo144397b1().m144477c());
            if (!C45870n.m144490d(pointerInputChange)) {
                return EnumC2604g.Cancel;
            }
            pointerInputChange.m144570a();
            return EnumC2604g.Up;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC45848c interfaceC45848c, Continuation<? super EnumC2604g> continuation) {
            return ((o) create(interfaceC45848c, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SelectionGestures.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lm1/x;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lm1/x;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.selection.z$p */
    public static final class p extends Lambda implements Function1<PointerInputChange, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC2395i0 f13676d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(InterfaceC2395i0 interfaceC2395i0) {
            super(1);
            this.f13676d = interfaceC2395i0;
        }

        /* renamed from: a */
        public final void m10397a(@NotNull PointerInputChange pointerInputChange) {
            this.f13676d.mo9035b(C45870n.m144493g(pointerInputChange));
            pointerInputChange.m144570a();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(PointerInputChange pointerInputChange) {
            m10397a(pointerInputChange);
            return Unit.f159932a;
        }
    }

    /* compiled from: SelectionGestures.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lm1/e0;", "", "<anonymous>", "(Lm1/e0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.text.selection.SelectionGesturesKt$updateSelectionTouchMode$1", m123675f = "SelectionGestures.kt", m123676l = {91}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.text.selection.z$q */
    public static final class q extends SuspendLambda implements Function2<InterfaceC45853e0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f13677d;

        /* renamed from: e */
        public /* synthetic */ Object f13678e;

        /* renamed from: f */
        public final /* synthetic */ Function1<Boolean, Unit> f13679f;

        /* compiled from: SelectionGestures.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lm1/c;", "", "<anonymous>", "(Lm1/c;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        @DebugMetadata(m123674c = "androidx.compose.foundation.text.selection.SelectionGesturesKt$updateSelectionTouchMode$1$1", m123675f = "SelectionGestures.kt", m123676l = {93}, m123677m = "invokeSuspend")
        /* renamed from: androidx.compose.foundation.text.selection.z$q$a */
        public static final class a extends RestrictedSuspendLambda implements Function2<InterfaceC45848c, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f13680d;

            /* renamed from: e */
            public /* synthetic */ Object f13681e;

            /* renamed from: f */
            public final /* synthetic */ Function1<Boolean, Unit> f13682f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(Function1<? super Boolean, Unit> function1, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f13682f = function1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                a aVar = new a(this.f13682f, continuation);
                aVar.f13681e = obj;
                return aVar;
            }

            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                */
            /* JADX WARN: Removed duplicated region for block: B:11:0x002f A[RETURN] */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x002d -> B:12:0x0030). Please report as a decompilation issue!!! */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r5) {
                /*
                    r4 = this;
                    java.lang.Object r0 = du3.C23268a.m68194g()
                    int r1 = r4.f13680d
                    r2 = 1
                    if (r1 == 0) goto L1b
                    if (r1 != r2) goto L13
                    java.lang.Object r1 = r4.f13681e
                    m1.c r1 = (p421m1.InterfaceC45848c) r1
                    kotlin.ResultKt.m122984b(r5)
                    goto L30
                L13:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L1b:
                    kotlin.ResultKt.m122984b(r5)
                    java.lang.Object r5 = r4.f13681e
                    m1.c r5 = (p421m1.InterfaceC45848c) r5
                    r1 = r5
                L23:
                    m1.o r5 = p421m1.EnumC45872o.Initial
                    r4.f13681e = r1
                    r4.f13680d = r2
                    java.lang.Object r5 = r1.mo144396b0(r5, r4)
                    if (r5 != r0) goto L30
                    return r0
                L30:
                    m1.m r5 = (p421m1.C45868m) r5
                    kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> r3 = r4.f13682f
                    boolean r5 = androidx.compose.foundation.text.selection.C2639z.m10381j(r5)
                    r5 = r5 ^ r2
                    java.lang.Boolean r5 = kotlin.coroutines.jvm.internal.Boxing.m123669a(r5)
                    r3.invoke(r5)
                    goto L23
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.selection.C2639z.q.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(@NotNull InterfaceC45848c interfaceC45848c, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC45848c, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public q(Function1<? super Boolean, Unit> function1, Continuation<? super q> continuation) {
            super(2, continuation);
            this.f13679f = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            q qVar = new q(this.f13679f, continuation);
            qVar.f13678e = obj;
            return qVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f13677d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC45853e0 interfaceC45853e0 = (InterfaceC45853e0) this.f13678e;
                a aVar = new a(this.f13679f, null);
                this.f13677d = 1;
                if (interfaceC45853e0.mo6756F0(aVar, this) == objM68194g) {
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
            return ((q) create(interfaceC45853e0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0044 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0042 -> B:18:0x0045). Please report as a decompilation issue!!! */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m10379h(p421m1.InterfaceC45848c r7, kotlin.coroutines.Continuation<? super p421m1.C45868m> r8) {
        /*
            boolean r0 = r8 instanceof androidx.compose.foundation.text.selection.C2639z.a
            if (r0 == 0) goto L13
            r0 = r8
            androidx.compose.foundation.text.selection.z$a r0 = (androidx.compose.foundation.text.selection.C2639z.a) r0
            int r1 = r0.f13623f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f13623f = r1
            goto L18
        L13:
            androidx.compose.foundation.text.selection.z$a r0 = new androidx.compose.foundation.text.selection.z$a
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f13622e
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f13623f
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r7 = r0.f13621d
            m1.c r7 = (p421m1.InterfaceC45848c) r7
            kotlin.ResultKt.m122984b(r8)
            goto L45
        L2d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L35:
            kotlin.ResultKt.m122984b(r8)
        L38:
            m1.o r8 = p421m1.EnumC45872o.Main
            r0.f13621d = r7
            r0.f13623f = r3
            java.lang.Object r8 = r7.mo144396b0(r8, r0)
            if (r8 != r1) goto L45
            return r1
        L45:
            m1.m r8 = (p421m1.C45868m) r8
            java.util.List r2 = r8.m144477c()
            int r4 = r2.size()
            r5 = 0
        L50:
            if (r5 >= r4) goto L62
            java.lang.Object r6 = r2.get(r5)
            m1.x r6 = (p421m1.PointerInputChange) r6
            boolean r6 = p421m1.C45870n.m144488b(r6)
            if (r6 != 0) goto L5f
            goto L38
        L5f:
            int r5 = r5 + 1
            goto L50
        L62:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.selection.C2639z.m10379h(m1.c, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: i */
    public static final boolean m10380i(InterfaceC3450c3 interfaceC3450c3, PointerInputChange pointerInputChange, PointerInputChange pointerInputChange2) {
        return C21061g.m61894k(C21061g.m61900q(pointerInputChange.getPosition(), pointerInputChange2.getPosition())) < C1931p.m6994p(interfaceC3450c3, pointerInputChange.getType());
    }

    /* renamed from: j */
    public static final boolean m10381j(@NotNull C45868m c45868m) {
        List<PointerInputChange> listM144477c = c45868m.m144477c();
        int size = listM144477c.size();
        for (int i14 = 0; i14 < size; i14++) {
            if (!C45861i0.m144447g(listM144477c.get(i14).getType(), C45861i0.INSTANCE.m144451b())) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x007f, code lost:
    
        if (r11 == r1) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00e7, code lost:
    
        if (r11 == r1) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00e9, code lost:
    
        return r1;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m10382k(p421m1.InterfaceC45848c r7, androidx.compose.foundation.text.selection.InterfaceC2610j r8, androidx.compose.foundation.text.selection.C2598d r9, p421m1.C45868m r10, kotlin.coroutines.Continuation<? super kotlin.Unit> r11) {
        /*
            Method dump skipped, instructions count: 280
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.selection.C2639z.m10382k(m1.c, androidx.compose.foundation.text.selection.j, androidx.compose.foundation.text.selection.d, m1.m, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x00f5, code lost:
    
        if (r11 == r1) goto L52;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0090 A[Catch: all -> 0x004f, TryCatch #1 {all -> 0x004f, blocks: (B:20:0x004b, B:31:0x0088, B:33:0x0090, B:35:0x009e, B:37:0x00aa, B:28:0x006e), top: B:66:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m10383l(p421m1.InterfaceC45848c r7, androidx.compose.foundation.text.selection.InterfaceC2610j r8, androidx.compose.foundation.text.selection.C2598d r9, p421m1.C45868m r10, kotlin.coroutines.Continuation<? super kotlin.Unit> r11) {
        /*
            Method dump skipped, instructions count: 299
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.selection.C2639z.m10383l(m1.c, androidx.compose.foundation.text.selection.j, androidx.compose.foundation.text.selection.d, m1.m, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @NotNull
    /* renamed from: m */
    public static final Modifier m10384m(@NotNull Modifier modifier, @NotNull InterfaceC2610j interfaceC2610j, @NotNull InterfaceC2395i0 interfaceC2395i0) {
        return C45869m0.m144484c(modifier, interfaceC2610j, interfaceC2395i0, new h(interfaceC2610j, interfaceC2395i0, null));
    }

    /* renamed from: n */
    public static final Object m10385n(@NotNull InterfaceC45853e0 interfaceC45853e0, @NotNull InterfaceC2610j interfaceC2610j, @NotNull InterfaceC2395i0 interfaceC2395i0, @NotNull Continuation<? super Unit> continuation) {
        Object objM6816d = C1900a0.m6816d(interfaceC45853e0, new i(new C2598d(interfaceC45853e0.getViewConfiguration()), interfaceC2610j, interfaceC2395i0, null), continuation);
        return objM6816d == C23268a.m68194g() ? objM6816d : Unit.f159932a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x009e, code lost:
    
        if (r11 == r1) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m10386o(p421m1.InterfaceC45848c r8, androidx.compose.foundation.text.InterfaceC2395i0 r9, p421m1.C45868m r10, kotlin.coroutines.Continuation<? super kotlin.Unit> r11) {
        /*
            boolean r0 = r11 instanceof androidx.compose.foundation.text.selection.C2639z.j
            if (r0 == 0) goto L13
            r0 = r11
            androidx.compose.foundation.text.selection.z$j r0 = (androidx.compose.foundation.text.selection.C2639z.j) r0
            int r1 = r0.f13656h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f13656h = r1
            goto L18
        L13:
            androidx.compose.foundation.text.selection.z$j r0 = new androidx.compose.foundation.text.selection.z$j
            r0.<init>(r11)
        L18:
            java.lang.Object r11 = r0.f13655g
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f13656h
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L53
            if (r2 == r4) goto L40
            if (r2 != r3) goto L38
            java.lang.Object r8 = r0.f13653e
            r9 = r8
            androidx.compose.foundation.text.i0 r9 = (androidx.compose.foundation.text.InterfaceC2395i0) r9
            java.lang.Object r8 = r0.f13652d
            m1.c r8 = (p421m1.InterfaceC45848c) r8
            kotlin.ResultKt.m122984b(r11)     // Catch: java.util.concurrent.CancellationException -> L35
            goto La1
        L35:
            r8 = move-exception
            goto Ld4
        L38:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L40:
            java.lang.Object r8 = r0.f13654f
            m1.x r8 = (p421m1.PointerInputChange) r8
            java.lang.Object r9 = r0.f13653e
            androidx.compose.foundation.text.i0 r9 = (androidx.compose.foundation.text.InterfaceC2395i0) r9
            java.lang.Object r10 = r0.f13652d
            m1.c r10 = (p421m1.InterfaceC45848c) r10
            kotlin.ResultKt.m122984b(r11)     // Catch: java.util.concurrent.CancellationException -> L35
            r7 = r10
            r10 = r8
            r8 = r7
            goto L73
        L53:
            kotlin.ResultKt.m122984b(r11)
            java.util.List r10 = r10.m144477c()     // Catch: java.util.concurrent.CancellationException -> L35
            java.lang.Object r10 = kotlin.collections.CollectionsKt.m123361v0(r10)     // Catch: java.util.concurrent.CancellationException -> L35
            m1.x r10 = (p421m1.PointerInputChange) r10     // Catch: java.util.concurrent.CancellationException -> L35
            long r5 = r10.getId()     // Catch: java.util.concurrent.CancellationException -> L35
            r0.f13652d = r8     // Catch: java.util.concurrent.CancellationException -> L35
            r0.f13653e = r9     // Catch: java.util.concurrent.CancellationException -> L35
            r0.f13654f = r10     // Catch: java.util.concurrent.CancellationException -> L35
            r0.f13656h = r4     // Catch: java.util.concurrent.CancellationException -> L35
            java.lang.Object r11 = androidx.compose.foundation.gestures.C1931p.m6982d(r8, r5, r0)     // Catch: java.util.concurrent.CancellationException -> L35
            if (r11 != r1) goto L73
            goto La0
        L73:
            m1.x r11 = (p421m1.PointerInputChange) r11     // Catch: java.util.concurrent.CancellationException -> L35
            if (r11 == 0) goto Ld1
            androidx.compose.ui.platform.c3 r2 = r8.getViewConfiguration()     // Catch: java.util.concurrent.CancellationException -> L35
            boolean r10 = m10380i(r2, r10, r11)     // Catch: java.util.concurrent.CancellationException -> L35
            if (r10 == 0) goto Ld1
            long r4 = r11.getPosition()     // Catch: java.util.concurrent.CancellationException -> L35
            r9.mo9036c(r4)     // Catch: java.util.concurrent.CancellationException -> L35
            long r10 = r11.getId()     // Catch: java.util.concurrent.CancellationException -> L35
            androidx.compose.foundation.text.selection.z$k r2 = new androidx.compose.foundation.text.selection.z$k     // Catch: java.util.concurrent.CancellationException -> L35
            r2.<init>(r9)     // Catch: java.util.concurrent.CancellationException -> L35
            r0.f13652d = r8     // Catch: java.util.concurrent.CancellationException -> L35
            r0.f13653e = r9     // Catch: java.util.concurrent.CancellationException -> L35
            r4 = 0
            r0.f13654f = r4     // Catch: java.util.concurrent.CancellationException -> L35
            r0.f13656h = r3     // Catch: java.util.concurrent.CancellationException -> L35
            java.lang.Object r11 = androidx.compose.foundation.gestures.C1931p.m6991m(r8, r10, r2, r0)     // Catch: java.util.concurrent.CancellationException -> L35
            if (r11 != r1) goto La1
        La0:
            return r1
        La1:
            java.lang.Boolean r11 = (java.lang.Boolean) r11     // Catch: java.util.concurrent.CancellationException -> L35
            boolean r10 = r11.booleanValue()     // Catch: java.util.concurrent.CancellationException -> L35
            if (r10 == 0) goto Lce
            m1.m r8 = r8.mo144397b1()     // Catch: java.util.concurrent.CancellationException -> L35
            java.util.List r8 = r8.m144477c()     // Catch: java.util.concurrent.CancellationException -> L35
            int r10 = r8.size()     // Catch: java.util.concurrent.CancellationException -> L35
            r11 = 0
        Lb6:
            if (r11 >= r10) goto Lca
            java.lang.Object r0 = r8.get(r11)     // Catch: java.util.concurrent.CancellationException -> L35
            m1.x r0 = (p421m1.PointerInputChange) r0     // Catch: java.util.concurrent.CancellationException -> L35
            boolean r1 = p421m1.C45870n.m144489c(r0)     // Catch: java.util.concurrent.CancellationException -> L35
            if (r1 == 0) goto Lc7
            r0.m144570a()     // Catch: java.util.concurrent.CancellationException -> L35
        Lc7:
            int r11 = r11 + 1
            goto Lb6
        Lca:
            r9.onStop()     // Catch: java.util.concurrent.CancellationException -> L35
            goto Ld1
        Lce:
            r9.onCancel()     // Catch: java.util.concurrent.CancellationException -> L35
        Ld1:
            kotlin.Unit r8 = kotlin.Unit.f159932a
            return r8
        Ld4:
            r9.onCancel()
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.selection.C2639z.m10386o(m1.c, androidx.compose.foundation.text.i0, m1.m, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x009e, code lost:
    
        if (r11 == r1) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m10387p(p421m1.InterfaceC45848c r8, androidx.compose.foundation.text.InterfaceC2395i0 r9, p421m1.C45868m r10, kotlin.coroutines.Continuation<? super kotlin.Unit> r11) {
        /*
            boolean r0 = r11 instanceof androidx.compose.foundation.text.selection.C2639z.l
            if (r0 == 0) goto L13
            r0 = r11
            androidx.compose.foundation.text.selection.z$l r0 = (androidx.compose.foundation.text.selection.C2639z.l) r0
            int r1 = r0.f13662h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f13662h = r1
            goto L18
        L13:
            androidx.compose.foundation.text.selection.z$l r0 = new androidx.compose.foundation.text.selection.z$l
            r0.<init>(r11)
        L18:
            java.lang.Object r11 = r0.f13661g
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f13662h
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L53
            if (r2 == r4) goto L40
            if (r2 != r3) goto L38
            java.lang.Object r8 = r0.f13659e
            r9 = r8
            androidx.compose.foundation.text.i0 r9 = (androidx.compose.foundation.text.InterfaceC2395i0) r9
            java.lang.Object r8 = r0.f13658d
            m1.c r8 = (p421m1.InterfaceC45848c) r8
            kotlin.ResultKt.m122984b(r11)     // Catch: java.util.concurrent.CancellationException -> L35
            goto La1
        L35:
            r8 = move-exception
            goto Ld4
        L38:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L40:
            java.lang.Object r8 = r0.f13660f
            m1.x r8 = (p421m1.PointerInputChange) r8
            java.lang.Object r9 = r0.f13659e
            androidx.compose.foundation.text.i0 r9 = (androidx.compose.foundation.text.InterfaceC2395i0) r9
            java.lang.Object r10 = r0.f13658d
            m1.c r10 = (p421m1.InterfaceC45848c) r10
            kotlin.ResultKt.m122984b(r11)     // Catch: java.util.concurrent.CancellationException -> L35
            r7 = r10
            r10 = r8
            r8 = r7
            goto L73
        L53:
            kotlin.ResultKt.m122984b(r11)
            java.util.List r10 = r10.m144477c()     // Catch: java.util.concurrent.CancellationException -> L35
            java.lang.Object r10 = kotlin.collections.CollectionsKt.m123361v0(r10)     // Catch: java.util.concurrent.CancellationException -> L35
            m1.x r10 = (p421m1.PointerInputChange) r10     // Catch: java.util.concurrent.CancellationException -> L35
            long r5 = r10.getId()     // Catch: java.util.concurrent.CancellationException -> L35
            r0.f13658d = r8     // Catch: java.util.concurrent.CancellationException -> L35
            r0.f13659e = r9     // Catch: java.util.concurrent.CancellationException -> L35
            r0.f13660f = r10     // Catch: java.util.concurrent.CancellationException -> L35
            r0.f13662h = r4     // Catch: java.util.concurrent.CancellationException -> L35
            java.lang.Object r11 = androidx.compose.foundation.gestures.C1931p.m6982d(r8, r5, r0)     // Catch: java.util.concurrent.CancellationException -> L35
            if (r11 != r1) goto L73
            goto La0
        L73:
            m1.x r11 = (p421m1.PointerInputChange) r11     // Catch: java.util.concurrent.CancellationException -> L35
            if (r11 == 0) goto Ld1
            androidx.compose.ui.platform.c3 r2 = r8.getViewConfiguration()     // Catch: java.util.concurrent.CancellationException -> L35
            boolean r10 = m10380i(r2, r10, r11)     // Catch: java.util.concurrent.CancellationException -> L35
            if (r10 == 0) goto Ld1
            long r4 = r11.getPosition()     // Catch: java.util.concurrent.CancellationException -> L35
            r9.mo9036c(r4)     // Catch: java.util.concurrent.CancellationException -> L35
            long r10 = r11.getId()     // Catch: java.util.concurrent.CancellationException -> L35
            androidx.compose.foundation.text.selection.z$m r2 = new androidx.compose.foundation.text.selection.z$m     // Catch: java.util.concurrent.CancellationException -> L35
            r2.<init>(r9)     // Catch: java.util.concurrent.CancellationException -> L35
            r0.f13658d = r8     // Catch: java.util.concurrent.CancellationException -> L35
            r0.f13659e = r9     // Catch: java.util.concurrent.CancellationException -> L35
            r4 = 0
            r0.f13660f = r4     // Catch: java.util.concurrent.CancellationException -> L35
            r0.f13662h = r3     // Catch: java.util.concurrent.CancellationException -> L35
            java.lang.Object r11 = androidx.compose.foundation.gestures.C1931p.m6991m(r8, r10, r2, r0)     // Catch: java.util.concurrent.CancellationException -> L35
            if (r11 != r1) goto La1
        La0:
            return r1
        La1:
            java.lang.Boolean r11 = (java.lang.Boolean) r11     // Catch: java.util.concurrent.CancellationException -> L35
            boolean r10 = r11.booleanValue()     // Catch: java.util.concurrent.CancellationException -> L35
            if (r10 == 0) goto Lce
            m1.m r8 = r8.mo144397b1()     // Catch: java.util.concurrent.CancellationException -> L35
            java.util.List r8 = r8.m144477c()     // Catch: java.util.concurrent.CancellationException -> L35
            int r10 = r8.size()     // Catch: java.util.concurrent.CancellationException -> L35
            r11 = 0
        Lb6:
            if (r11 >= r10) goto Lca
            java.lang.Object r0 = r8.get(r11)     // Catch: java.util.concurrent.CancellationException -> L35
            m1.x r0 = (p421m1.PointerInputChange) r0     // Catch: java.util.concurrent.CancellationException -> L35
            boolean r1 = p421m1.C45870n.m144489c(r0)     // Catch: java.util.concurrent.CancellationException -> L35
            if (r1 == 0) goto Lc7
            r0.m144570a()     // Catch: java.util.concurrent.CancellationException -> L35
        Lc7:
            int r11 = r11 + 1
            goto Lb6
        Lca:
            r9.onStop()     // Catch: java.util.concurrent.CancellationException -> L35
            goto Ld1
        Lce:
            r9.onCancel()     // Catch: java.util.concurrent.CancellationException -> L35
        Ld1:
            kotlin.Unit r8 = kotlin.Unit.f159932a
            return r8
        Ld4:
            r9.onCancel()
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.selection.C2639z.m10387p(m1.c, androidx.compose.foundation.text.i0, m1.m, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x00dc, code lost:
    
        if (r15 == r1) goto L44;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m10388q(p421m1.InterfaceC45848c r12, androidx.compose.foundation.text.InterfaceC2395i0 r13, p421m1.C45868m r14, kotlin.coroutines.Continuation<? super kotlin.Unit> r15) {
        /*
            Method dump skipped, instructions count: 278
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.selection.C2639z.m10388q(m1.c, androidx.compose.foundation.text.i0, m1.m, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @NotNull
    /* renamed from: r */
    public static final Modifier m10389r(@NotNull Modifier modifier, @NotNull Function1<? super Boolean, Unit> function1) {
        return C45869m0.m144485d(modifier, 8675309, new q(function1, null));
    }
}

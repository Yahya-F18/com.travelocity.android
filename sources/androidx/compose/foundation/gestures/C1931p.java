package androidx.compose.foundation.gestures;

import androidx.compose.p019ui.platform.InterfaceC3450c3;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p396l2.C42759h;
import p421m1.C45861i0;
import p421m1.C45868m;
import p421m1.C45870n;
import p421m1.C45882w;
import p421m1.InterfaceC45848c;
import p421m1.InterfaceC45853e0;
import p421m1.PointerInputChange;

/* compiled from: DragGestureDetector.kt */
@Metadata(m122959d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aY\u0010\f\u001a\u0004\u0018\u00010\u0004*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u000126\u0010\u000b\u001a2\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0003H\u0086@ø\u0001\u0000¢\u0006\u0004\b\f\u0010\r\u001a3\u0010\u0011\u001a\u00020\u0010*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n0\u000eH\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a!\u0010\u0013\u001a\u0004\u0018\u00010\u0004*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0082\u0001\u0010\u001b\u001a\u00020\n*\u00020\u00152\u0014\b\u0002\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\n0\u000e2\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\n0\u00172\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\n0\u001726\u0010\u000f\u001a2\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u00020\n0\u0003H\u0086@¢\u0006\u0004\b\u001b\u0010\u001c\u001aâ\u0001\u0010$\u001a\u00020\n*\u00020\u00152K\u0010\u0016\u001aG\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u001e\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u001f\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b( \u0012\u0004\u0012\u00020\n0\u001d2!\u0010\u0018\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\n0\u000e2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\n0\u00172\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00100\u00172\b\u0010#\u001a\u0004\u0018\u00010\"26\u0010\u000f\u001a2\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u00020\n0\u0003H\u0080@¢\u0006\u0004\b$\u0010%\u001a\u0082\u0001\u0010&\u001a\u00020\n*\u00020\u00152\u0014\b\u0002\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\n0\u000e2\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\n0\u00172\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\n0\u001726\u0010\u000f\u001a2\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u00020\n0\u0003H\u0086@¢\u0006\u0004\b&\u0010\u001c\u001aa\u0010+\u001a\u0004\u0018\u00010\u0004*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010(\u001a\u00020'26\u0010*\u001a2\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110)¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0003H\u0080@ø\u0001\u0000¢\u0006\u0004\b+\u0010,\u001a3\u0010-\u001a\u00020\u0010*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n0\u000eH\u0086@ø\u0001\u0000¢\u0006\u0004\b-\u0010\u0012\u001a\u0082\u0001\u0010/\u001a\u00020\n*\u00020\u00152\u0014\b\u0002\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\n0\u000e2\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\n0\u00172\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\n0\u001726\u0010.\u001a2\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110)¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u00020\n0\u0003H\u0086@¢\u0006\u0004\b/\u0010\u001c\u001a!\u00100\u001a\u0004\u0018\u00010\u0004*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0086@ø\u0001\u0000¢\u0006\u0004\b0\u0010\u0014\u001a\u001e\u00102\u001a\u00020\u0010*\u0002012\u0006\u0010\u0002\u001a\u00020\u0001H\u0002ø\u0001\u0000¢\u0006\u0004\b2\u00103\u001a\u001e\u00105\u001a\u00020)*\u0002042\u0006\u0010(\u001a\u00020'H\u0000ø\u0001\u0000¢\u0006\u0004\b5\u00106\"\u0014\u0010:\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109\"\u0014\u0010;\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u00109\"\u0014\u0010<\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u00109\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006="}, m122960d2 = {"Lm1/c;", "Lm1/w;", "pointerId", "Lkotlin/Function2;", "Lm1/x;", "Lkotlin/ParameterName;", "name", "change", "Ld1/g;", "overSlop", "", "onTouchSlopReached", "e", "(Lm1/c;JLkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function1;", "onDrag", "", "m", "(Lm1/c;JLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "(Lm1/c;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lm1/e0;", "onDragStart", "Lkotlin/Function0;", "onDragEnd", "onDragCancel", "dragAmount", PhoneLaunchActivity.TAG, "(Lm1/e0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function3;", "down", "slopTriggerChange", "overSlopOffset", "shouldAwaitTouchSlop", "Landroidx/compose/foundation/gestures/c0;", "orientationLock", "g", "(Lm1/e0;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/foundation/gestures/c0;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "i", "Lm1/i0;", "pointerType", "", "onPointerSlopReached", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lm1/c;JILkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "n", "onHorizontalDrag", "k", "d", "Lm1/m;", "o", "(Lm1/m;J)Z", "Landroidx/compose/ui/platform/c3;", "p", "(Landroidx/compose/ui/platform/c3;I)F", "Ll2/h;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "F", "mouseSlop", "defaultTouchSlop", "mouseToTouchSlopRatio", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.gestures.p */
/* loaded from: classes.dex */
public final class C1931p {

    /* renamed from: a */
    public static final float f9473a;

    /* renamed from: b */
    public static final float f9474b;

    /* renamed from: c */
    public static final float f9475c;

    /* compiled from: DragGestureDetector.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.compose.foundation.gestures.DragGestureDetectorKt", m123675f = "DragGestureDetector.kt", m123676l = {967}, m123677m = "awaitDragOrCancellation-rnUCldI")
    /* renamed from: androidx.compose.foundation.gestures.p$a */
    public static final class a extends ContinuationImpl {

        /* renamed from: d */
        public Object f9476d;

        /* renamed from: e */
        public Object f9477e;

        /* renamed from: f */
        public /* synthetic */ Object f9478f;

        /* renamed from: g */
        public int f9479g;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f9478f = obj;
            this.f9479g |= Integer.MIN_VALUE;
            return C1931p.m6980b(null, 0L, this);
        }
    }

    /* compiled from: DragGestureDetector.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.compose.foundation.gestures.DragGestureDetectorKt", m123675f = "DragGestureDetector.kt", m123676l = {972, 1014}, m123677m = "awaitHorizontalPointerSlopOrCancellation-gDDlDlE")
    /* renamed from: androidx.compose.foundation.gestures.p$b */
    public static final class b extends ContinuationImpl {

        /* renamed from: d */
        public Object f9480d;

        /* renamed from: e */
        public Object f9481e;

        /* renamed from: f */
        public Object f9482f;

        /* renamed from: g */
        public Object f9483g;

        /* renamed from: h */
        public Object f9484h;

        /* renamed from: i */
        public float f9485i;

        /* renamed from: j */
        public /* synthetic */ Object f9486j;

        /* renamed from: k */
        public int f9487k;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f9486j = obj;
            this.f9487k |= Integer.MIN_VALUE;
            return C1931p.m6981c(null, 0L, 0, null, this);
        }
    }

    /* compiled from: DragGestureDetector.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.compose.foundation.gestures.DragGestureDetectorKt", m123675f = "DragGestureDetector.kt", m123676l = {898}, m123677m = "awaitLongPressOrCancellation-rnUCldI")
    /* renamed from: androidx.compose.foundation.gestures.p$c */
    public static final class c extends ContinuationImpl {

        /* renamed from: d */
        public Object f9488d;

        /* renamed from: e */
        public Object f9489e;

        /* renamed from: f */
        public /* synthetic */ Object f9490f;

        /* renamed from: g */
        public int f9491g;

        public c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f9490f = obj;
            this.f9491g |= Integer.MIN_VALUE;
            return C1931p.m6982d(null, 0L, this);
        }
    }

    /* compiled from: DragGestureDetector.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lm1/c;", "", "<anonymous>", "(Lm1/c;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitLongPressOrCancellation$2", m123675f = "DragGestureDetector.kt", m123676l = {901, 918}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.gestures.p$d */
    public static final class d extends RestrictedSuspendLambda implements Function2<InterfaceC45848c, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public Object f9492d;

        /* renamed from: e */
        public int f9493e;

        /* renamed from: f */
        public int f9494f;

        /* renamed from: g */
        public /* synthetic */ Object f9495g;

        /* renamed from: h */
        public final /* synthetic */ Ref.ObjectRef<PointerInputChange> f9496h;

        /* renamed from: i */
        public final /* synthetic */ Ref.ObjectRef<PointerInputChange> f9497i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Ref.ObjectRef<PointerInputChange> objectRef, Ref.ObjectRef<PointerInputChange> objectRef2, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f9496h = objectRef;
            this.f9497i = objectRef2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            d dVar = new d(this.f9496h, this.f9497i, continuation);
            dVar.f9495g = obj;
            return dVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:30:0x009a, code lost:
        
            r2 = r6;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:12:0x0041  */
        /* JADX WARN: Removed duplicated region for block: B:17:0x005f  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x007b  */
        /* JADX WARN: Removed duplicated region for block: B:34:0x00ac  */
        /* JADX WARN: Removed duplicated region for block: B:37:0x00bc  */
        /* JADX WARN: Removed duplicated region for block: B:43:0x00dd  */
        /* JADX WARN: Removed duplicated region for block: B:54:0x010c  */
        /* JADX WARN: Removed duplicated region for block: B:63:0x0145  */
        /* JADX WARN: Removed duplicated region for block: B:65:0x00cd A[EDGE_INSN: B:65:0x00cd->B:41:0x00cd BREAK  A[LOOP:0: B:36:0x00ba->B:40:0x00ca], SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:69:0x006f A[SYNTHETIC] */
        /* JADX WARN: Type inference failed for: r11v6 */
        /* JADX WARN: Type inference failed for: r11v8, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r9v7, types: [T, m1.x] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x00ac -> B:35:0x00af). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r17) {
            /*
                Method dump skipped, instructions count: 328
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.C1931p.d.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC45848c interfaceC45848c, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC45848c, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: DragGestureDetector.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.compose.foundation.gestures.DragGestureDetectorKt", m123675f = "DragGestureDetector.kt", m123676l = {972, 1014}, m123677m = "awaitTouchSlopOrCancellation-jO51t88")
    /* renamed from: androidx.compose.foundation.gestures.p$e */
    public static final class e extends ContinuationImpl {

        /* renamed from: d */
        public Object f9498d;

        /* renamed from: e */
        public Object f9499e;

        /* renamed from: f */
        public Object f9500f;

        /* renamed from: g */
        public Object f9501g;

        /* renamed from: h */
        public Object f9502h;

        /* renamed from: i */
        public float f9503i;

        /* renamed from: j */
        public /* synthetic */ Object f9504j;

        /* renamed from: k */
        public int f9505k;

        public e(Continuation<? super e> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f9504j = obj;
            this.f9505k |= Integer.MIN_VALUE;
            return C1931p.m6983e(null, 0L, null, this);
        }
    }

    /* compiled from: DragGestureDetector.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.gestures.p$g */
    public static final class g extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public static final g f9507d = new g();

        public g() {
            super(0);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }
    }

    /* compiled from: DragGestureDetector.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.gestures.p$h */
    public static final class h extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public static final h f9508d = new h();

        public h() {
            super(0);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }
    }

    /* compiled from: DragGestureDetector.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"Lm1/x;", "<anonymous parameter 0>", "slopTriggerChange", "Ld1/g;", "<anonymous parameter 2>", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lm1/x;Lm1/x;J)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.gestures.p$i */
    public static final class i extends Lambda implements Function3<PointerInputChange, PointerInputChange, C21061g, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function1<C21061g, Unit> f9509d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public i(Function1<? super C21061g, Unit> function1) {
            super(3);
            this.f9509d = function1;
        }

        /* renamed from: a */
        public final void m6996a(@NotNull PointerInputChange pointerInputChange, @NotNull PointerInputChange pointerInputChange2, long j14) {
            this.f9509d.invoke(C21061g.m61887d(pointerInputChange2.getPosition()));
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(PointerInputChange pointerInputChange, PointerInputChange pointerInputChange2, C21061g c21061g) {
            m6996a(pointerInputChange, pointerInputChange2, c21061g.getPackedValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: DragGestureDetector.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lm1/x;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lm1/x;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.gestures.p$j */
    public static final class j extends Lambda implements Function1<PointerInputChange, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function0<Unit> f9510d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(Function0<Unit> function0) {
            super(1);
            this.f9510d = function0;
        }

        /* renamed from: a */
        public final void m6997a(@NotNull PointerInputChange pointerInputChange) {
            this.f9510d.invoke();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(PointerInputChange pointerInputChange) {
            m6997a(pointerInputChange);
            return Unit.f159932a;
        }
    }

    /* compiled from: DragGestureDetector.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.gestures.p$k */
    public static final class k extends Lambda implements Function0<Boolean> {

        /* renamed from: d */
        public static final k f9511d = new k();

        public k() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Boolean invoke() {
            return Boolean.TRUE;
        }
    }

    /* compiled from: DragGestureDetector.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lm1/c;", "", "<anonymous>", "(Lm1/c;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.gestures.DragGestureDetectorKt$detectDragGestures$9", m123675f = "DragGestureDetector.kt", m123676l = {247, 253, 972, 1014, 1025}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.gestures.p$l */
    public static final class l extends RestrictedSuspendLambda implements Function2<InterfaceC45848c, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public Object f9512d;

        /* renamed from: e */
        public Object f9513e;

        /* renamed from: f */
        public Object f9514f;

        /* renamed from: g */
        public Object f9515g;

        /* renamed from: h */
        public Object f9516h;

        /* renamed from: i */
        public Object f9517i;

        /* renamed from: j */
        public boolean f9518j;

        /* renamed from: k */
        public float f9519k;

        /* renamed from: l */
        public int f9520l;

        /* renamed from: m */
        public /* synthetic */ Object f9521m;

        /* renamed from: n */
        public final /* synthetic */ Function0<Boolean> f9522n;

        /* renamed from: o */
        public final /* synthetic */ Ref.LongRef f9523o;

        /* renamed from: p */
        public final /* synthetic */ EnumC1906c0 f9524p;

        /* renamed from: q */
        public final /* synthetic */ Function3<PointerInputChange, PointerInputChange, C21061g, Unit> f9525q;

        /* renamed from: r */
        public final /* synthetic */ Function2<PointerInputChange, C21061g, Unit> f9526r;

        /* renamed from: s */
        public final /* synthetic */ Function0<Unit> f9527s;

        /* renamed from: t */
        public final /* synthetic */ Function1<PointerInputChange, Unit> f9528t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public l(Function0<Boolean> function0, Ref.LongRef longRef, EnumC1906c0 enumC1906c0, Function3<? super PointerInputChange, ? super PointerInputChange, ? super C21061g, Unit> function3, Function2<? super PointerInputChange, ? super C21061g, Unit> function2, Function0<Unit> function02, Function1<? super PointerInputChange, Unit> function1, Continuation<? super l> continuation) {
            super(2, continuation);
            this.f9522n = function0;
            this.f9523o = longRef;
            this.f9524p = enumC1906c0;
            this.f9525q = function3;
            this.f9526r = function2;
            this.f9527s = function02;
            this.f9528t = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            l lVar = new l(this.f9522n, this.f9523o, this.f9524p, this.f9525q, this.f9526r, this.f9527s, this.f9528t, continuation);
            lVar.f9521m = obj;
            return lVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:124:0x02fb, code lost:
        
            if (((r2 != null ? r2 == androidx.compose.foundation.gestures.EnumC1906c0.Vertical ? p165d1.C21061g.m61897n(r7) : p165d1.C21061g.m61896m(r7) : p165d1.C21061g.m61894k(r7)) == 0.0f) == false) goto L125;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x00f9, code lost:
        
            if (r0 == false) goto L82;
         */
        /* JADX WARN: Code restructure failed: missing block: B:84:0x024e, code lost:
        
            if (androidx.compose.foundation.gestures.C1931p.m6993o(r2.mo144397b1(), r0) != false) goto L85;
         */
        /* JADX WARN: Code restructure failed: missing block: B:88:0x0275, code lost:
        
            if (r10 != r6) goto L90;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Path cross not found for [B:102:0x02b2, B:113:0x02db], limit reached: 134 */
        /* JADX WARN: Removed duplicated region for block: B:144:0x0171 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:30:0x0111  */
        /* JADX WARN: Removed duplicated region for block: B:31:0x0115  */
        /* JADX WARN: Removed duplicated region for block: B:35:0x0145 A[PHI: r0 r1 r2 r4 r5 r13 r14 r15
  0x0145: PHI (r0v9 float) = (r0v10 float), (r0v30 float) binds: [B:33:0x0141, B:13:0x006b] A[DONT_GENERATE, DONT_INLINE]
  0x0145: PHI (r1v8 m1.x) = (r1v10 m1.x), (r1v26 m1.x) binds: [B:33:0x0141, B:13:0x006b] A[DONT_GENERATE, DONT_INLINE]
  0x0145: PHI (r2v10 m1.c) = (r2v13 m1.c), (r2v29 m1.c) binds: [B:33:0x0141, B:13:0x006b] A[DONT_GENERATE, DONT_INLINE]
  0x0145: PHI (r4v7 m1.c) = (r4v8 m1.c), (r4v18 m1.c) binds: [B:33:0x0141, B:13:0x006b] A[DONT_GENERATE, DONT_INLINE]
  0x0145: PHI (r5v3 androidx.compose.foundation.gestures.t0) = (r5v4 androidx.compose.foundation.gestures.t0), (r5v14 androidx.compose.foundation.gestures.t0) binds: [B:33:0x0141, B:13:0x006b] A[DONT_GENERATE, DONT_INLINE]
  0x0145: PHI (r13v4 java.lang.Object) = (r13v9 java.lang.Object), (r13v20 java.lang.Object) binds: [B:33:0x0141, B:13:0x006b] A[DONT_GENERATE, DONT_INLINE]
  0x0145: PHI (r14v2 kotlin.jvm.internal.Ref$LongRef) = (r14v4 kotlin.jvm.internal.Ref$LongRef), (r14v16 kotlin.jvm.internal.Ref$LongRef) binds: [B:33:0x0141, B:13:0x006b] A[DONT_GENERATE, DONT_INLINE]
  0x0145: PHI (r15v0 kotlin.jvm.internal.Ref$LongRef) = (r15v1 kotlin.jvm.internal.Ref$LongRef), (r15v10 kotlin.jvm.internal.Ref$LongRef) binds: [B:33:0x0141, B:13:0x006b] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:37:0x0152  */
        /* JADX WARN: Removed duplicated region for block: B:51:0x018d  */
        /* JADX WARN: Removed duplicated region for block: B:62:0x01b6  */
        /* JADX WARN: Removed duplicated region for block: B:75:0x0203  */
        /* JADX WARN: Removed duplicated region for block: B:77:0x0209  */
        /* JADX WARN: Removed duplicated region for block: B:81:0x0218  */
        /* JADX WARN: Removed duplicated region for block: B:83:0x0224  */
        /* JADX WARN: Type inference failed for: r12v0 */
        /* JADX WARN: Type inference failed for: r12v1 */
        /* JADX WARN: Type inference failed for: r12v2 */
        /* JADX WARN: Type inference failed for: r12v5, types: [java.lang.Object, m1.o] */
        /* JADX WARN: Type inference failed for: r12v6 */
        /* JADX WARN: Type inference failed for: r12v7 */
        /* JADX WARN: Type inference failed for: r12v8 */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x0111 -> B:76:0x0207). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x017b -> B:45:0x017d). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:66:0x01cb -> B:76:0x0207). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:72:0x01f7 -> B:73:0x01fd). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:88:0x0275 -> B:90:0x0278). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r20) {
            /*
                Method dump skipped, instructions count: 826
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.C1931p.l.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC45848c interfaceC45848c, Continuation<? super Unit> continuation) {
            return ((l) create(interfaceC45848c, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: DragGestureDetector.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.gestures.p$n */
    public static final class n extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public static final n f9530d = new n();

        public n() {
            super(0);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }
    }

    /* compiled from: DragGestureDetector.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.gestures.p$o */
    public static final class o extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public static final o f9531d = new o();

        public o() {
            super(0);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }
    }

    /* compiled from: DragGestureDetector.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lm1/c;", "", "<anonymous>", "(Lm1/c;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.gestures.DragGestureDetectorKt$detectDragGesturesAfterLongPress$5", m123675f = "DragGestureDetector.kt", m123676l = {323, 324, 329}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.gestures.p$p */
    public static final class p extends RestrictedSuspendLambda implements Function2<InterfaceC45848c, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f9532d;

        /* renamed from: e */
        public /* synthetic */ Object f9533e;

        /* renamed from: f */
        public final /* synthetic */ Function1<C21061g, Unit> f9534f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f9535g;

        /* renamed from: h */
        public final /* synthetic */ Function0<Unit> f9536h;

        /* renamed from: i */
        public final /* synthetic */ Function2<PointerInputChange, C21061g, Unit> f9537i;

        /* compiled from: DragGestureDetector.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lm1/x;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lm1/x;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.foundation.gestures.p$p$a */
        public static final class a extends Lambda implements Function1<PointerInputChange, Unit> {

            /* renamed from: d */
            public final /* synthetic */ Function2<PointerInputChange, C21061g, Unit> f9538d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(Function2<? super PointerInputChange, ? super C21061g, Unit> function2) {
                super(1);
                this.f9538d = function2;
            }

            /* renamed from: a */
            public final void m6999a(@NotNull PointerInputChange pointerInputChange) {
                this.f9538d.invoke(pointerInputChange, C21061g.m61887d(C45870n.m144493g(pointerInputChange)));
                pointerInputChange.m144570a();
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PointerInputChange pointerInputChange) {
                m6999a(pointerInputChange);
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public p(Function1<? super C21061g, Unit> function1, Function0<Unit> function0, Function0<Unit> function02, Function2<? super PointerInputChange, ? super C21061g, Unit> function2, Continuation<? super p> continuation) {
            super(2, continuation);
            this.f9534f = function1;
            this.f9535g = function0;
            this.f9536h = function02;
            this.f9537i = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            p pVar = new p(this.f9534f, this.f9535g, this.f9536h, this.f9537i, continuation);
            pVar.f9533e = obj;
            return pVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:29:0x0063  */
        /* JADX WARN: Removed duplicated region for block: B:30:0x0064 A[Catch: CancellationException -> 0x00b3, PHI: r1 r8 r12
  0x0064: PHI (r1v7 m1.c) = (r1v4 m1.c), (r1v8 m1.c) binds: [B:16:0x002f, B:28:0x0061] A[DONT_GENERATE, DONT_INLINE]
  0x0064: PHI (r8v6 androidx.compose.foundation.gestures.p$p) = (r8v2 androidx.compose.foundation.gestures.p$p), (r8v7 androidx.compose.foundation.gestures.p$p) binds: [B:16:0x002f, B:28:0x0061] A[DONT_GENERATE, DONT_INLINE]
  0x0064: PHI (r12v7 java.lang.Object) = (r12v0 java.lang.Object), (r12v12 java.lang.Object) binds: [B:16:0x002f, B:28:0x0061] A[DONT_GENERATE, DONT_INLINE], TryCatch #2 {CancellationException -> 0x00b3, blocks: (B:36:0x008c, B:38:0x0094, B:40:0x00a3, B:42:0x00af, B:45:0x00b6, B:46:0x00b9, B:47:0x00bf, B:30:0x0064, B:32:0x0068, B:27:0x0053, B:23:0x004b), top: B:57:0x004b }] */
        /* JADX WARN: Removed duplicated region for block: B:32:0x0068 A[Catch: CancellationException -> 0x00b3, TryCatch #2 {CancellationException -> 0x00b3, blocks: (B:36:0x008c, B:38:0x0094, B:40:0x00a3, B:42:0x00af, B:45:0x00b6, B:46:0x00b9, B:47:0x00bf, B:30:0x0064, B:32:0x0068, B:27:0x0053, B:23:0x004b), top: B:57:0x004b }] */
        /* JADX WARN: Removed duplicated region for block: B:38:0x0094 A[Catch: CancellationException -> 0x00b3, TryCatch #2 {CancellationException -> 0x00b3, blocks: (B:36:0x008c, B:38:0x0094, B:40:0x00a3, B:42:0x00af, B:45:0x00b6, B:46:0x00b9, B:47:0x00bf, B:30:0x0064, B:32:0x0068, B:27:0x0053, B:23:0x004b), top: B:57:0x004b }] */
        /* JADX WARN: Removed duplicated region for block: B:47:0x00bf A[Catch: CancellationException -> 0x00b3, TRY_LEAVE, TryCatch #2 {CancellationException -> 0x00b3, blocks: (B:36:0x008c, B:38:0x0094, B:40:0x00a3, B:42:0x00af, B:45:0x00b6, B:46:0x00b9, B:47:0x00bf, B:30:0x0064, B:32:0x0068, B:27:0x0053, B:23:0x004b), top: B:57:0x004b }] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r12) {
            /*
                Method dump skipped, instructions count: 208
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.C1931p.p.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC45848c interfaceC45848c, Continuation<? super Unit> continuation) {
            return ((p) create(interfaceC45848c, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: DragGestureDetector.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.gestures.p$r */
    public static final class r extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public static final r f9540d = new r();

        public r() {
            super(0);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }
    }

    /* compiled from: DragGestureDetector.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.gestures.p$s */
    public static final class s extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public static final s f9541d = new s();

        public s() {
            super(0);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }
    }

    /* compiled from: DragGestureDetector.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lm1/c;", "", "<anonymous>", "(Lm1/c;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.gestures.DragGestureDetectorKt$detectHorizontalDragGestures$5", m123675f = "DragGestureDetector.kt", m123676l = {627, 629, 640}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.gestures.p$t */
    public static final class t extends RestrictedSuspendLambda implements Function2<InterfaceC45848c, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public Object f9542d;

        /* renamed from: e */
        public int f9543e;

        /* renamed from: f */
        public /* synthetic */ Object f9544f;

        /* renamed from: g */
        public final /* synthetic */ Function1<C21061g, Unit> f9545g;

        /* renamed from: h */
        public final /* synthetic */ Function2<PointerInputChange, Float, Unit> f9546h;

        /* renamed from: i */
        public final /* synthetic */ Function0<Unit> f9547i;

        /* renamed from: j */
        public final /* synthetic */ Function0<Unit> f9548j;

        /* compiled from: DragGestureDetector.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lm1/x;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lm1/x;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.foundation.gestures.p$t$a */
        public static final class a extends Lambda implements Function1<PointerInputChange, Unit> {

            /* renamed from: d */
            public final /* synthetic */ Function2<PointerInputChange, Float, Unit> f9549d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(Function2<? super PointerInputChange, ? super Float, Unit> function2) {
                super(1);
                this.f9549d = function2;
            }

            /* renamed from: a */
            public final void m7001a(@NotNull PointerInputChange pointerInputChange) {
                this.f9549d.invoke(pointerInputChange, Float.valueOf(C21061g.m61896m(C45870n.m144493g(pointerInputChange))));
                pointerInputChange.m144570a();
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PointerInputChange pointerInputChange) {
                m7001a(pointerInputChange);
                return Unit.f159932a;
            }
        }

        /* compiled from: DragGestureDetector.kt */
        @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Lm1/x;", "change", "", "over", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lm1/x;F)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.foundation.gestures.p$t$b */
        public static final class b extends Lambda implements Function2<PointerInputChange, Float, Unit> {

            /* renamed from: d */
            public final /* synthetic */ Ref.FloatRef f9550d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(Ref.FloatRef floatRef) {
                super(2);
                this.f9550d = floatRef;
            }

            /* renamed from: a */
            public final void m7002a(@NotNull PointerInputChange pointerInputChange, float f14) {
                pointerInputChange.m144570a();
                this.f9550d.f160325d = f14;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(PointerInputChange pointerInputChange, Float f14) {
                m7002a(pointerInputChange, f14.floatValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public t(Function1<? super C21061g, Unit> function1, Function2<? super PointerInputChange, ? super Float, Unit> function2, Function0<Unit> function0, Function0<Unit> function02, Continuation<? super t> continuation) {
            super(2, continuation);
            this.f9545g = function1;
            this.f9546h = function2;
            this.f9547i = function0;
            this.f9548j = function02;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            t tVar = new t(this.f9545g, this.f9546h, this.f9547i, this.f9548j, continuation);
            tVar.f9544f = obj;
            return tVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:23:0x00a5, code lost:
        
            if (r13 == r0) goto L24;
         */
        /* JADX WARN: Removed duplicated region for block: B:22:0x0077  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r13) {
            /*
                r12 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r12.f9543e
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L36
                if (r1 == r4) goto L2c
                if (r1 == r3) goto L1f
                if (r1 != r2) goto L17
                kotlin.ResultKt.m122984b(r13)
                r8 = r12
                goto La8
            L17:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r13)
                throw r12
            L1f:
                java.lang.Object r1 = r12.f9542d
                kotlin.jvm.internal.Ref$FloatRef r1 = (kotlin.jvm.internal.Ref.FloatRef) r1
                java.lang.Object r3 = r12.f9544f
                m1.c r3 = (p421m1.InterfaceC45848c) r3
                kotlin.ResultKt.m122984b(r13)
                r8 = r12
                goto L73
            L2c:
                java.lang.Object r1 = r12.f9544f
                m1.c r1 = (p421m1.InterfaceC45848c) r1
                kotlin.ResultKt.m122984b(r13)
                r8 = r12
                r6 = r1
                goto L4f
            L36:
                kotlin.ResultKt.m122984b(r13)
                java.lang.Object r13 = r12.f9544f
                r5 = r13
                m1.c r5 = (p421m1.InterfaceC45848c) r5
                r12.f9544f = r5
                r12.f9543e = r4
                r6 = 0
                r7 = 0
                r9 = 2
                r10 = 0
                r8 = r12
                java.lang.Object r13 = androidx.compose.foundation.gestures.C1934q0.m7064e(r5, r6, r7, r8, r9, r10)
                if (r13 != r0) goto L4e
                goto La7
            L4e:
                r6 = r5
            L4f:
                m1.x r13 = (p421m1.PointerInputChange) r13
                kotlin.jvm.internal.Ref$FloatRef r1 = new kotlin.jvm.internal.Ref$FloatRef
                r1.<init>()
                r11 = r8
                long r7 = r13.getId()
                int r9 = r13.getType()
                androidx.compose.foundation.gestures.p$t$b r10 = new androidx.compose.foundation.gestures.p$t$b
                r10.<init>(r1)
                r11.f9544f = r6
                r11.f9542d = r1
                r11.f9543e = r3
                java.lang.Object r13 = androidx.compose.foundation.gestures.C1931p.m6981c(r6, r7, r9, r10, r11)
                r8 = r11
                if (r13 != r0) goto L72
                goto La7
            L72:
                r3 = r6
            L73:
                m1.x r13 = (p421m1.PointerInputChange) r13
                if (r13 == 0) goto Lbb
                kotlin.jvm.functions.Function1<d1.g, kotlin.Unit> r12 = r8.f9545g
                long r4 = r13.getPosition()
                d1.g r4 = p165d1.C21061g.m61887d(r4)
                r12.invoke(r4)
                kotlin.jvm.functions.Function2<m1.x, java.lang.Float, kotlin.Unit> r12 = r8.f9546h
                float r1 = r1.f160325d
                java.lang.Float r1 = kotlin.coroutines.jvm.internal.Boxing.m123671c(r1)
                r12.invoke(r13, r1)
                long r12 = r13.getId()
                androidx.compose.foundation.gestures.p$t$a r1 = new androidx.compose.foundation.gestures.p$t$a
                kotlin.jvm.functions.Function2<m1.x, java.lang.Float, kotlin.Unit> r4 = r8.f9546h
                r1.<init>(r4)
                r4 = 0
                r8.f9544f = r4
                r8.f9542d = r4
                r8.f9543e = r2
                java.lang.Object r13 = androidx.compose.foundation.gestures.C1931p.m6992n(r3, r12, r1, r8)
                if (r13 != r0) goto La8
            La7:
                return r0
            La8:
                java.lang.Boolean r13 = (java.lang.Boolean) r13
                boolean r12 = r13.booleanValue()
                if (r12 == 0) goto Lb6
                kotlin.jvm.functions.Function0<kotlin.Unit> r12 = r8.f9547i
                r12.invoke()
                goto Lbb
            Lb6:
                kotlin.jvm.functions.Function0<kotlin.Unit> r12 = r8.f9548j
                r12.invoke()
            Lbb:
                kotlin.Unit r12 = kotlin.Unit.f159932a
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.C1931p.t.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC45848c interfaceC45848c, Continuation<? super Unit> continuation) {
            return ((t) create(interfaceC45848c, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: DragGestureDetector.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.compose.foundation.gestures.DragGestureDetectorKt", m123675f = "DragGestureDetector.kt", m123676l = {108}, m123677m = "drag-jO51t88")
    /* renamed from: androidx.compose.foundation.gestures.p$u */
    public static final class u extends ContinuationImpl {

        /* renamed from: d */
        public Object f9551d;

        /* renamed from: e */
        public Object f9552e;

        /* renamed from: f */
        public /* synthetic */ Object f9553f;

        /* renamed from: g */
        public int f9554g;

        public u(Continuation<? super u> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f9553f = obj;
            this.f9554g |= Integer.MIN_VALUE;
            return C1931p.m6991m(null, 0L, null, this);
        }
    }

    /* compiled from: DragGestureDetector.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.compose.foundation.gestures.DragGestureDetectorKt", m123675f = "DragGestureDetector.kt", m123676l = {973}, m123677m = "horizontalDrag-jO51t88")
    /* renamed from: androidx.compose.foundation.gestures.p$v */
    public static final class v extends ContinuationImpl {

        /* renamed from: d */
        public Object f9555d;

        /* renamed from: e */
        public Object f9556e;

        /* renamed from: f */
        public Object f9557f;

        /* renamed from: g */
        public Object f9558g;

        /* renamed from: h */
        public Object f9559h;

        /* renamed from: i */
        public /* synthetic */ Object f9560i;

        /* renamed from: j */
        public int f9561j;

        public v(Continuation<? super v> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f9560i = obj;
            this.f9561j |= Integer.MIN_VALUE;
            return C1931p.m6992n(null, 0L, null, this);
        }
    }

    static {
        float fM134762p = C42759h.m134762p((float) 0.125d);
        f9473a = fM134762p;
        float fM134762p2 = C42759h.m134762p(18);
        f9474b = fM134762p2;
        f9475c = fM134762p / fM134762p2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x00ca, code lost:
    
        if (p421m1.C45870n.m144497k(r11) != false) goto L47;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0066 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0091 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0067 -> B:22:0x006c). Please report as a decompilation issue!!! */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m6980b(@org.jetbrains.annotations.NotNull p421m1.InterfaceC45848c r17, long r18, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super p421m1.PointerInputChange> r20) {
        /*
            Method dump skipped, instructions count: 216
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.C1931p.m6980b(m1.c, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0177 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00eb A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:62:0x016b -> B:63:0x0171). Please report as a decompilation issue!!! */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m6981c(@org.jetbrains.annotations.NotNull p421m1.InterfaceC45848c r19, long r20, int r22, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function2<? super p421m1.PointerInputChange, ? super java.lang.Float, kotlin.Unit> r23, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super p421m1.PointerInputChange> r24) {
        /*
            Method dump skipped, instructions count: 378
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.C1931p.m6981c(m1.c, long, int, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:47:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r10v2, types: [T, java.lang.Object, m1.x] */
    /* JADX WARN: Type inference failed for: r10v7, types: [m1.x] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m6982d(@org.jetbrains.annotations.NotNull p421m1.InterfaceC45848c r9, long r10, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super p421m1.PointerInputChange> r12) {
        /*
            boolean r0 = r12 instanceof androidx.compose.foundation.gestures.C1931p.c
            if (r0 == 0) goto L13
            r0 = r12
            androidx.compose.foundation.gestures.p$c r0 = (androidx.compose.foundation.gestures.C1931p.c) r0
            int r1 = r0.f9491g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f9491g = r1
            goto L18
        L13:
            androidx.compose.foundation.gestures.p$c r0 = new androidx.compose.foundation.gestures.p$c
            r0.<init>(r12)
        L18:
            java.lang.Object r12 = r0.f9490f
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f9491g
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L3a
            if (r2 != r3) goto L32
            java.lang.Object r9 = r0.f9489e
            kotlin.jvm.internal.Ref$ObjectRef r9 = (kotlin.jvm.internal.Ref.ObjectRef) r9
            java.lang.Object r10 = r0.f9488d
            m1.x r10 = (p421m1.PointerInputChange) r10
            kotlin.ResultKt.m122984b(r12)     // Catch: androidx.compose.p019ui.input.pointer.PointerEventTimeoutCancellationException -> L9b
            goto L99
        L32:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L3a:
            kotlin.ResultKt.m122984b(r12)
            m1.m r12 = r9.mo144397b1()
            boolean r12 = m6993o(r12, r10)
            if (r12 == 0) goto L48
            return r4
        L48:
            m1.m r12 = r9.mo144397b1()
            java.util.List r12 = r12.m144477c()
            int r2 = r12.size()
            r5 = 0
        L55:
            if (r5 >= r2) goto L6c
            java.lang.Object r6 = r12.get(r5)
            r7 = r6
            m1.x r7 = (p421m1.PointerInputChange) r7
            long r7 = r7.getId()
            boolean r7 = p421m1.C45882w.m144565d(r7, r10)
            if (r7 == 0) goto L69
            goto L6d
        L69:
            int r5 = r5 + 1
            goto L55
        L6c:
            r6 = r4
        L6d:
            r10 = r6
            m1.x r10 = (p421m1.PointerInputChange) r10
            if (r10 != 0) goto L73
            return r4
        L73:
            kotlin.jvm.internal.Ref$ObjectRef r11 = new kotlin.jvm.internal.Ref$ObjectRef
            r11.<init>()
            kotlin.jvm.internal.Ref$ObjectRef r12 = new kotlin.jvm.internal.Ref$ObjectRef
            r12.<init>()
            r12.f160328d = r10
            androidx.compose.ui.platform.c3 r2 = r9.getViewConfiguration()
            long r5 = r2.mo14333f()
            androidx.compose.foundation.gestures.p$d r2 = new androidx.compose.foundation.gestures.p$d     // Catch: androidx.compose.p019ui.input.pointer.PointerEventTimeoutCancellationException -> L9a
            r2.<init>(r12, r11, r4)     // Catch: androidx.compose.p019ui.input.pointer.PointerEventTimeoutCancellationException -> L9a
            r0.f9488d = r10     // Catch: androidx.compose.p019ui.input.pointer.PointerEventTimeoutCancellationException -> L9a
            r0.f9489e = r11     // Catch: androidx.compose.p019ui.input.pointer.PointerEventTimeoutCancellationException -> L9a
            r0.f9491g = r3     // Catch: androidx.compose.p019ui.input.pointer.PointerEventTimeoutCancellationException -> L9a
            java.lang.Object r9 = r9.mo144394X(r5, r2, r0)     // Catch: androidx.compose.p019ui.input.pointer.PointerEventTimeoutCancellationException -> L9a
            if (r9 != r1) goto L99
            return r1
        L99:
            return r4
        L9a:
            r9 = r11
        L9b:
            T r9 = r9.f160328d
            m1.x r9 = (p421m1.PointerInputChange) r9
            if (r9 != 0) goto La2
            goto La3
        La2:
            r10 = r9
        La3:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.C1931p.m6982d(m1.c, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x016f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ef A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:61:0x0163 -> B:62:0x0169). Please report as a decompilation issue!!! */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m6983e(@org.jetbrains.annotations.NotNull p421m1.InterfaceC45848c r19, long r20, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function2<? super p421m1.PointerInputChange, ? super p165d1.C21061g, kotlin.Unit> r22, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super p421m1.PointerInputChange> r23) {
        /*
            Method dump skipped, instructions count: 370
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.C1931p.m6983e(m1.c, long, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: f */
    public static final Object m6984f(@NotNull InterfaceC45853e0 interfaceC45853e0, @NotNull Function1<? super C21061g, Unit> function1, @NotNull Function0<Unit> function0, @NotNull Function0<Unit> function02, @NotNull Function2<? super PointerInputChange, ? super C21061g, Unit> function2, @NotNull Continuation<? super Unit> continuation) {
        Object objM6985g = m6985g(interfaceC45853e0, new i(function1), new j(function0), function02, k.f9511d, null, function2, continuation);
        return objM6985g == C23268a.m68194g() ? objM6985g : Unit.f159932a;
    }

    /* renamed from: g */
    public static final Object m6985g(@NotNull InterfaceC45853e0 interfaceC45853e0, @NotNull Function3<? super PointerInputChange, ? super PointerInputChange, ? super C21061g, Unit> function3, @NotNull Function1<? super PointerInputChange, Unit> function1, @NotNull Function0<Unit> function0, @NotNull Function0<Boolean> function02, EnumC1906c0 enumC1906c0, @NotNull Function2<? super PointerInputChange, ? super C21061g, Unit> function2, @NotNull Continuation<? super Unit> continuation) {
        Object objM6816d = C1900a0.m6816d(interfaceC45853e0, new l(function02, new Ref.LongRef(), enumC1906c0, function3, function2, function0, function1, null), continuation);
        return objM6816d == C23268a.m68194g() ? objM6816d : Unit.f159932a;
    }

    /* renamed from: h */
    public static /* synthetic */ Object m6986h(InterfaceC45853e0 interfaceC45853e0, Function1 function1, Function0 function0, Function0 function02, Function2 function2, Continuation continuation, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            function1 = f.f9506d;
        }
        if ((i14 & 2) != 0) {
            function0 = g.f9507d;
        }
        if ((i14 & 4) != 0) {
            function02 = h.f9508d;
        }
        Function0 function03 = function02;
        return m6984f(interfaceC45853e0, function1, function0, function03, function2, continuation);
    }

    /* renamed from: i */
    public static final Object m6987i(@NotNull InterfaceC45853e0 interfaceC45853e0, @NotNull Function1<? super C21061g, Unit> function1, @NotNull Function0<Unit> function0, @NotNull Function0<Unit> function02, @NotNull Function2<? super PointerInputChange, ? super C21061g, Unit> function2, @NotNull Continuation<? super Unit> continuation) {
        Object objM6816d = C1900a0.m6816d(interfaceC45853e0, new p(function1, function0, function02, function2, null), continuation);
        return objM6816d == C23268a.m68194g() ? objM6816d : Unit.f159932a;
    }

    /* renamed from: j */
    public static /* synthetic */ Object m6988j(InterfaceC45853e0 interfaceC45853e0, Function1 function1, Function0 function0, Function0 function02, Function2 function2, Continuation continuation, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            function1 = m.f9529d;
        }
        if ((i14 & 2) != 0) {
            function0 = n.f9530d;
        }
        if ((i14 & 4) != 0) {
            function02 = o.f9531d;
        }
        Function0 function03 = function02;
        return m6987i(interfaceC45853e0, function1, function0, function03, function2, continuation);
    }

    /* renamed from: k */
    public static final Object m6989k(@NotNull InterfaceC45853e0 interfaceC45853e0, @NotNull Function1<? super C21061g, Unit> function1, @NotNull Function0<Unit> function0, @NotNull Function0<Unit> function02, @NotNull Function2<? super PointerInputChange, ? super Float, Unit> function2, @NotNull Continuation<? super Unit> continuation) {
        Object objM6816d = C1900a0.m6816d(interfaceC45853e0, new t(function1, function2, function0, function02, null), continuation);
        return objM6816d == C23268a.m68194g() ? objM6816d : Unit.f159932a;
    }

    /* renamed from: l */
    public static /* synthetic */ Object m6990l(InterfaceC45853e0 interfaceC45853e0, Function1 function1, Function0 function0, Function0 function02, Function2 function2, Continuation continuation, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            function1 = q.f9539d;
        }
        if ((i14 & 2) != 0) {
            function0 = r.f9540d;
        }
        if ((i14 & 4) != 0) {
            function02 = s.f9541d;
        }
        Function0 function03 = function02;
        return m6989k(interfaceC45853e0, function1, function0, function03, function2, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0048 -> B:18:0x004b). Please report as a decompilation issue!!! */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m6991m(@org.jetbrains.annotations.NotNull p421m1.InterfaceC45848c r4, long r5, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super p421m1.PointerInputChange, kotlin.Unit> r7, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.lang.Boolean> r8) {
        /*
            boolean r0 = r8 instanceof androidx.compose.foundation.gestures.C1931p.u
            if (r0 == 0) goto L13
            r0 = r8
            androidx.compose.foundation.gestures.p$u r0 = (androidx.compose.foundation.gestures.C1931p.u) r0
            int r1 = r0.f9554g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f9554g = r1
            goto L18
        L13:
            androidx.compose.foundation.gestures.p$u r0 = new androidx.compose.foundation.gestures.p$u
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f9553f
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f9554g
            r3 = 1
            if (r2 == 0) goto L3b
            if (r2 != r3) goto L33
            java.lang.Object r4 = r0.f9552e
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            java.lang.Object r5 = r0.f9551d
            m1.c r5 = (p421m1.InterfaceC45848c) r5
            kotlin.ResultKt.m122984b(r8)
            r7 = r4
            r4 = r5
            goto L4b
        L33:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L3b:
            kotlin.ResultKt.m122984b(r8)
        L3e:
            r0.f9551d = r4
            r0.f9552e = r7
            r0.f9554g = r3
            java.lang.Object r8 = m6980b(r4, r5, r0)
            if (r8 != r1) goto L4b
            return r1
        L4b:
            m1.x r8 = (p421m1.PointerInputChange) r8
            if (r8 != 0) goto L55
            r4 = 0
            java.lang.Boolean r4 = kotlin.coroutines.jvm.internal.Boxing.m123669a(r4)
            return r4
        L55:
            boolean r5 = p421m1.C45870n.m144490d(r8)
            if (r5 == 0) goto L60
            java.lang.Boolean r4 = kotlin.coroutines.jvm.internal.Boxing.m123669a(r3)
            return r4
        L60:
            r7.invoke(r8)
            long r5 = r8.getId()
            goto L3e
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.C1931p.m6991m(m1.c, long, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:57:0x010b, code lost:
    
        if (((r8 != null ? r8 == androidx.compose.foundation.gestures.EnumC1906c0.Vertical ? p165d1.C21061g.m61897n(r4) : p165d1.C21061g.m61896m(r4) : p165d1.C21061g.m61894k(r4)) == 0.0f) == false) goto L58;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:35:0x00c2, B:46:0x00eb], limit reached: 72 */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0082 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00b3 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0083 -> B:23:0x0089). Please report as a decompilation issue!!! */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m6992n(@org.jetbrains.annotations.NotNull p421m1.InterfaceC45848c r17, long r18, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super p421m1.PointerInputChange, kotlin.Unit> r20, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.lang.Boolean> r21) {
        /*
            Method dump skipped, instructions count: 321
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.C1931p.m6992n(m1.c, long, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: o */
    public static final boolean m6993o(C45868m c45868m, long j14) {
        PointerInputChange pointerInputChange;
        List<PointerInputChange> listM144477c = c45868m.m144477c();
        int size = listM144477c.size();
        boolean z14 = false;
        int i14 = 0;
        while (true) {
            if (i14 >= size) {
                pointerInputChange = null;
                break;
            }
            pointerInputChange = listM144477c.get(i14);
            if (C45882w.m144565d(pointerInputChange.getId(), j14)) {
                break;
            }
            i14++;
        }
        PointerInputChange pointerInputChange2 = pointerInputChange;
        if (pointerInputChange2 != null && pointerInputChange2.getPressed()) {
            z14 = true;
        }
        return true ^ z14;
    }

    /* renamed from: p */
    public static final float m6994p(@NotNull InterfaceC3450c3 interfaceC3450c3, int i14) {
        return C45861i0.m144447g(i14, C45861i0.INSTANCE.m144451b()) ? interfaceC3450c3.mo14331c() * f9475c : interfaceC3450c3.mo14331c();
    }

    /* compiled from: DragGestureDetector.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ld1/g;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.gestures.p$f */
    public static final class f extends Lambda implements Function1<C21061g, Unit> {

        /* renamed from: d */
        public static final f f9506d = new f();

        public f() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C21061g c21061g) {
            m6995a(c21061g.getPackedValue());
            return Unit.f159932a;
        }

        /* renamed from: a */
        public final void m6995a(long j14) {
        }
    }

    /* compiled from: DragGestureDetector.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ld1/g;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.gestures.p$m */
    public static final class m extends Lambda implements Function1<C21061g, Unit> {

        /* renamed from: d */
        public static final m f9529d = new m();

        public m() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C21061g c21061g) {
            m6998a(c21061g.getPackedValue());
            return Unit.f159932a;
        }

        /* renamed from: a */
        public final void m6998a(long j14) {
        }
    }

    /* compiled from: DragGestureDetector.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ld1/g;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.gestures.p$q */
    public static final class q extends Lambda implements Function1<C21061g, Unit> {

        /* renamed from: d */
        public static final q f9539d = new q();

        public q() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C21061g c21061g) {
            m7000a(c21061g.getPackedValue());
            return Unit.f159932a;
        }

        /* renamed from: a */
        public final void m7000a(long j14) {
        }
    }
}

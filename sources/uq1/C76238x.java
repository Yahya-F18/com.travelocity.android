package uq1;

import androidx.compose.foundation.gestures.C1900a0;
import com.expedia.bookings.utils.GuestsPickerUtils;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p421m1.InterfaceC45848c;
import p421m1.InterfaceC45853e0;
import p421m1.PointerInputChange;

/* compiled from: ZoomTransformGesture.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0006\u001aè\u0001\u0010\u0016\u001a\u00020\u0006*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00012\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0091\u0001\u0010\u0014\u001a\u008c\u0001\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0010\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0011\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00050\u0012¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u00060\b2\u0014\b\u0002\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0086@¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lm1/e0;", "", "panZoomLock", "consume", "Lkotlin/Function1;", "Lm1/x;", "", "onGestureStart", "Lkotlin/Function6;", "Ld1/g;", "Lkotlin/ParameterName;", "name", "centroid", "pan", "", "zoom", "rotation", "mainPointer", "", "changes", "onGesture", "onGestureEnd", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lm1/e0;ZZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function6;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "common_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: uq1.x */
/* loaded from: classes18.dex */
public final class C76238x {

    /* compiled from: ZoomTransformGesture.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lm1/e0;", "", "<anonymous>", "(Lm1/e0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.common.composable.image.zoom.ZoomTransformGestureKt$detectTransformGestures$4", m123675f = "ZoomTransformGesture.kt", m123676l = {GuestsPickerUtils.MAX_RAIL_SENIORS_AGE}, m123677m = "invokeSuspend")
    /* renamed from: uq1.x$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC45853e0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f309271d;

        /* renamed from: e */
        public /* synthetic */ Object f309272e;

        /* renamed from: f */
        public final /* synthetic */ Function1<PointerInputChange, Unit> f309273f;

        /* renamed from: g */
        public final /* synthetic */ boolean f309274g;

        /* renamed from: h */
        public final /* synthetic */ Function6<C21061g, C21061g, Float, Float, PointerInputChange, List<PointerInputChange>, Unit> f309275h;

        /* renamed from: i */
        public final /* synthetic */ boolean f309276i;

        /* renamed from: j */
        public final /* synthetic */ Function1<PointerInputChange, Unit> f309277j;

        /* compiled from: ZoomTransformGesture.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lm1/c;", "", "<anonymous>", "(Lm1/c;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.common.composable.image.zoom.ZoomTransformGestureKt$detectTransformGestures$4$1", m123675f = "ZoomTransformGesture.kt", m123676l = {71, 79}, m123677m = "invokeSuspend")
        @SourceDebugExtension
        /* renamed from: uq1.x$a$a, reason: collision with other inner class name */
        public static final class C90195a extends RestrictedSuspendLambda implements Function2<InterfaceC45848c, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public Object f309278d;

            /* renamed from: e */
            public Object f309279e;

            /* renamed from: f */
            public float f309280f;

            /* renamed from: g */
            public float f309281g;

            /* renamed from: h */
            public float f309282h;

            /* renamed from: i */
            public long f309283i;

            /* renamed from: j */
            public int f309284j;

            /* renamed from: k */
            public int f309285k;

            /* renamed from: l */
            public int f309286l;

            /* renamed from: m */
            public /* synthetic */ Object f309287m;

            /* renamed from: n */
            public final /* synthetic */ Function1<PointerInputChange, Unit> f309288n;

            /* renamed from: o */
            public final /* synthetic */ boolean f309289o;

            /* renamed from: p */
            public final /* synthetic */ Function6<C21061g, C21061g, Float, Float, PointerInputChange, List<PointerInputChange>, Unit> f309290p;

            /* renamed from: q */
            public final /* synthetic */ boolean f309291q;

            /* renamed from: r */
            public final /* synthetic */ Function1<PointerInputChange, Unit> f309292r;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C90195a(Function1<? super PointerInputChange, Unit> function1, boolean z14, Function6<? super C21061g, ? super C21061g, ? super Float, ? super Float, ? super PointerInputChange, ? super List<PointerInputChange>, Unit> function6, boolean z15, Function1<? super PointerInputChange, Unit> function12, Continuation<? super C90195a> continuation) {
                super(2, continuation);
                this.f309288n = function1;
                this.f309289o = z14;
                this.f309290p = function6;
                this.f309291q = z15;
                this.f309292r = function12;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C90195a c90195a = new C90195a(this.f309288n, this.f309289o, this.f309290p, this.f309291q, this.f309292r, continuation);
                c90195a.f309287m = obj;
                return c90195a;
            }

            /* JADX WARN: Code restructure failed: missing block: B:16:0x00c6, code lost:
            
                if (r10 != r6) goto L18;
             */
            /* JADX WARN: Code restructure failed: missing block: B:28:0x00f8, code lost:
            
                r7 = true;
             */
            /* JADX WARN: Path cross not found for [B:23:0x00e2, B:22:0x00e0], limit reached: 107 */
            /* JADX WARN: Removed duplicated region for block: B:60:0x01a4  */
            /* JADX WARN: Removed duplicated region for block: B:74:0x01e5  */
            /* JADX WARN: Removed duplicated region for block: B:80:0x0205  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x00c6 -> B:18:0x00c9). Please report as a decompilation issue!!! */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r32) {
                /*
                    Method dump skipped, instructions count: 592
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: uq1.C76238x.a.C90195a.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC45848c interfaceC45848c, Continuation<? super Unit> continuation) {
                return ((C90195a) create(interfaceC45848c, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Function1<? super PointerInputChange, Unit> function1, boolean z14, Function6<? super C21061g, ? super C21061g, ? super Float, ? super Float, ? super PointerInputChange, ? super List<PointerInputChange>, Unit> function6, boolean z15, Function1<? super PointerInputChange, Unit> function12, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f309273f = function1;
            this.f309274g = z14;
            this.f309275h = function6;
            this.f309276i = z15;
            this.f309277j = function12;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f309273f, this.f309274g, this.f309275h, this.f309276i, this.f309277j, continuation);
            aVar.f309272e = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f309271d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC45853e0 interfaceC45853e0 = (InterfaceC45853e0) this.f309272e;
                C90195a c90195a = new C90195a(this.f309273f, this.f309274g, this.f309275h, this.f309276i, this.f309277j, null);
                this.f309271d = 1;
                if (interfaceC45853e0.mo6756F0(c90195a, this) == objM68194g) {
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
        public final Object invoke(InterfaceC45853e0 interfaceC45853e0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC45853e0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: c */
    public static final Object m238843c(@NotNull InterfaceC45853e0 interfaceC45853e0, boolean z14, boolean z15, @NotNull Function1<? super PointerInputChange, Unit> function1, @NotNull Function6<? super C21061g, ? super C21061g, ? super Float, ? super Float, ? super PointerInputChange, ? super List<PointerInputChange>, Unit> function6, @NotNull Function1<? super PointerInputChange, Unit> function12, @NotNull Continuation<? super Unit> continuation) {
        Object objM6817e = C1900a0.m6817e(interfaceC45853e0, new a(function1, z14, function6, z15, function12, null), continuation);
        return objM6817e == C23268a.m68194g() ? objM6817e : Unit.f159932a;
    }

    /* renamed from: d */
    public static /* synthetic */ Object m238844d(InterfaceC45853e0 interfaceC45853e0, boolean z14, boolean z15, Function1 function1, Function6 function6, Function1 function12, Continuation continuation, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = false;
        }
        if ((i14 & 2) != 0) {
            z15 = true;
        }
        if ((i14 & 4) != 0) {
            function1 = new Function1() { // from class: uq1.v
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C76238x.m238845e((PointerInputChange) obj2);
                }
            };
        }
        if ((i14 & 16) != 0) {
            function12 = new Function1() { // from class: uq1.w
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C76238x.m238846f((PointerInputChange) obj2);
                }
            };
        }
        Function1 function13 = function12;
        return m238843c(interfaceC45853e0, z14, z15, function1, function6, function13, continuation);
    }

    /* renamed from: e */
    public static final Unit m238845e(PointerInputChange it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m238846f(PointerInputChange it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }
}

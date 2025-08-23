package am2;

import androidx.compose.foundation.gestures.C1900a0;
import com.expedia.bookingservicing.common.tracking.TrackingConstantsKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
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
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0006\u001aè\u0001\u0010\u0016\u001a\u00020\u0006*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00012\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0091\u0001\u0010\u0014\u001a\u008c\u0001\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0010\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0011\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00050\u0012¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u00060\b2\u0014\b\u0002\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0086@¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lm1/e0;", "", "panZoomLock", "consume", "Lkotlin/Function1;", "Lm1/x;", "", "onGestureStart", "Lkotlin/Function6;", "Ld1/g;", "Lkotlin/ParameterName;", "name", "centroid", "pan", "", "zoom", "rotation", "mainPointer", "", "changes", "onGesture", "onGestureEnd", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lm1/e0;ZZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function6;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "product_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: am2.c */
/* loaded from: classes2.dex */
public final class C1371c {

    /* compiled from: ZoomTransformGesture.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lm1/c;", "", "<anonymous>", "(Lm1/c;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.product.common.zoom.ZoomTransformGestureKt$detectTransformGestures$4", m123675f = "ZoomTransformGesture.kt", m123676l = {TrackingConstantsKt.BOOKING_SERVICING_CANCEL_SCREEN_CONFIRM_FUNNEL_LOC_FLIGHT, 78}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: am2.c$a */
    public static final class a extends RestrictedSuspendLambda implements Function2<InterfaceC45848c, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public Object f6847d;

        /* renamed from: e */
        public Object f6848e;

        /* renamed from: f */
        public float f6849f;

        /* renamed from: g */
        public float f6850g;

        /* renamed from: h */
        public float f6851h;

        /* renamed from: i */
        public long f6852i;

        /* renamed from: j */
        public int f6853j;

        /* renamed from: k */
        public int f6854k;

        /* renamed from: l */
        public int f6855l;

        /* renamed from: m */
        public /* synthetic */ Object f6856m;

        /* renamed from: n */
        public final /* synthetic */ Function1<PointerInputChange, Unit> f6857n;

        /* renamed from: o */
        public final /* synthetic */ boolean f6858o;

        /* renamed from: p */
        public final /* synthetic */ Function6<C21061g, C21061g, Float, Float, PointerInputChange, List<PointerInputChange>, Unit> f6859p;

        /* renamed from: q */
        public final /* synthetic */ boolean f6860q;

        /* renamed from: r */
        public final /* synthetic */ Function1<PointerInputChange, Unit> f6861r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Function1<? super PointerInputChange, Unit> function1, boolean z14, Function6<? super C21061g, ? super C21061g, ? super Float, ? super Float, ? super PointerInputChange, ? super List<PointerInputChange>, Unit> function6, boolean z15, Function1<? super PointerInputChange, Unit> function12, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f6857n = function1;
            this.f6858o = z14;
            this.f6859p = function6;
            this.f6860q = z15;
            this.f6861r = function12;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f6857n, this.f6858o, this.f6859p, this.f6860q, this.f6861r, continuation);
            aVar.f6856m = obj;
            return aVar;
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
            throw new UnsupportedOperationException("Method not decompiled: am2.C1371c.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC45848c interfaceC45848c, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC45848c, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: c */
    public static final Object m4364c(@NotNull InterfaceC45853e0 interfaceC45853e0, boolean z14, boolean z15, @NotNull Function1<? super PointerInputChange, Unit> function1, @NotNull Function6<? super C21061g, ? super C21061g, ? super Float, ? super Float, ? super PointerInputChange, ? super List<PointerInputChange>, Unit> function6, @NotNull Function1<? super PointerInputChange, Unit> function12, @NotNull Continuation<? super Unit> continuation) {
        Object objM6816d = C1900a0.m6816d(interfaceC45853e0, new a(function1, z14, function6, z15, function12, null), continuation);
        return objM6816d == C23268a.m68194g() ? objM6816d : Unit.f159932a;
    }

    /* renamed from: d */
    public static /* synthetic */ Object m4365d(InterfaceC45853e0 interfaceC45853e0, boolean z14, boolean z15, Function1 function1, Function6 function6, Function1 function12, Continuation continuation, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = false;
        }
        if ((i14 & 2) != 0) {
            z15 = true;
        }
        if ((i14 & 4) != 0) {
            function1 = new Function1() { // from class: am2.a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C1371c.m4366e((PointerInputChange) obj2);
                }
            };
        }
        if ((i14 & 16) != 0) {
            function12 = new Function1() { // from class: am2.b
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C1371c.m4367f((PointerInputChange) obj2);
                }
            };
        }
        Function1 function13 = function12;
        return m4364c(interfaceC45853e0, z14, z15, function1, function6, function13, continuation);
    }

    /* renamed from: e */
    public static final Unit m4366e(PointerInputChange it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m4367f(PointerInputChange it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }
}

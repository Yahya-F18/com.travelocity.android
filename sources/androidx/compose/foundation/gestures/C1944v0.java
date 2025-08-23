package androidx.compose.foundation.gestures;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p421m1.C45868m;
import p421m1.InterfaceC45848c;
import p421m1.InterfaceC45853e0;
import p421m1.PointerInputChange;

/* compiled from: TransformGestureDetector.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\u001a\u0080\u0001\u0010\u000e\u001a\u00020\f*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012`\u0010\r\u001a\\\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\b\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u0003H\u0086@¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0011\u0010\u0011\u001a\u00020\t*\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0016\u0010\u0013\u001a\u00020\t*\u00020\u0004H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0011\u0010\u0015\u001a\u00020\t*\u00020\u0010¢\u0006\u0004\b\u0015\u0010\u0012\u001a\u0011\u0010\u0016\u001a\u00020\u0004*\u00020\u0010¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u001b\u0010\u0019\u001a\u00020\t*\u00020\u00102\b\b\u0002\u0010\u0018\u001a\u00020\u0001¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u001b\u0010\u001b\u001a\u00020\u0004*\u00020\u00102\b\b\u0002\u0010\u0018\u001a\u00020\u0001¢\u0006\u0004\b\u001b\u0010\u001c\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001d"}, m122960d2 = {"Lm1/e0;", "", "panZoomLock", "Lkotlin/Function4;", "Ld1/g;", "Lkotlin/ParameterName;", "name", "centroid", "pan", "", "zoom", "rotation", "", "onGesture", "g", "(Lm1/e0;ZLkotlin/jvm/functions/Function4;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lm1/m;", "e", "(Lm1/m;)F", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)F", PhoneLaunchActivity.TAG, "d", "(Lm1/m;)J", "useCurrent", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lm1/m;Z)F", "b", "(Lm1/m;Z)J", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.gestures.v0 */
/* loaded from: classes.dex */
public final class C1944v0 {

    /* compiled from: TransformGestureDetector.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lm1/c;", "", "<anonymous>", "(Lm1/c;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.gestures.TransformGestureDetectorKt$detectTransformGestures$2", m123675f = "TransformGestureDetector.kt", m123676l = {59, Constants.ITIN_WEBVIEW_REFRESH_ON_EXIT_CODE}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.gestures.v0$a */
    public static final class a extends RestrictedSuspendLambda implements Function2<InterfaceC45848c, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public float f9780d;

        /* renamed from: e */
        public float f9781e;

        /* renamed from: f */
        public float f9782f;

        /* renamed from: g */
        public long f9783g;

        /* renamed from: h */
        public int f9784h;

        /* renamed from: i */
        public int f9785i;

        /* renamed from: j */
        public int f9786j;

        /* renamed from: k */
        public /* synthetic */ Object f9787k;

        /* renamed from: l */
        public final /* synthetic */ boolean f9788l;

        /* renamed from: m */
        public final /* synthetic */ Function4<C21061g, C21061g, Float, Float, Unit> f9789m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(boolean z14, Function4<? super C21061g, ? super C21061g, ? super Float, ? super Float, Unit> function4, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f9788l = z14;
            this.f9789m = function4;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            a aVar = new a(this.f9788l, this.f9789m, continuation);
            aVar.f9787k = obj;
            return aVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x0093, code lost:
        
            if (r15 == r6) goto L16;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:58:0x015f  */
        /* JADX WARN: Type inference failed for: r8v12 */
        /* JADX WARN: Type inference failed for: r8v3 */
        /* JADX WARN: Type inference failed for: r8v4, types: [int] */
        /* JADX WARN: Type inference failed for: r9v16 */
        /* JADX WARN: Type inference failed for: r9v3 */
        /* JADX WARN: Type inference failed for: r9v4, types: [int] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0093 -> B:17:0x0096). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r25) {
            /*
                Method dump skipped, instructions count: 426
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.C1944v0.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC45848c interfaceC45848c, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC45848c, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: a */
    public static final float m7102a(long j14) {
        if (C21061g.m61896m(j14) == 0.0f && C21061g.m61897n(j14) == 0.0f) {
            return 0.0f;
        }
        return ((-((float) Math.atan2(C21061g.m61896m(j14), C21061g.m61897n(j14)))) * 180.0f) / 3.1415927f;
    }

    /* renamed from: b */
    public static final long m7103b(@NotNull C45868m c45868m, boolean z14) {
        long jM61908c = C21061g.INSTANCE.m61908c();
        List<PointerInputChange> listM144477c = c45868m.m144477c();
        int size = listM144477c.size();
        int i14 = 0;
        for (int i15 = 0; i15 < size; i15++) {
            PointerInputChange pointerInputChange = listM144477c.get(i15);
            if (pointerInputChange.getPressed() && pointerInputChange.getPreviousPressed()) {
                jM61908c = C21061g.m61901r(jM61908c, z14 ? pointerInputChange.getPosition() : pointerInputChange.getPreviousPosition());
                i14++;
            }
        }
        return i14 == 0 ? C21061g.INSTANCE.m61907b() : C21061g.m61891h(jM61908c, i14);
    }

    /* renamed from: c */
    public static final float m7104c(@NotNull C45868m c45868m, boolean z14) {
        long jM7103b = m7103b(c45868m, z14);
        float fM61894k = 0.0f;
        if (C21061g.m61893j(jM7103b, C21061g.INSTANCE.m61907b())) {
            return 0.0f;
        }
        List<PointerInputChange> listM144477c = c45868m.m144477c();
        int size = listM144477c.size();
        int i14 = 0;
        for (int i15 = 0; i15 < size; i15++) {
            PointerInputChange pointerInputChange = listM144477c.get(i15);
            if (pointerInputChange.getPressed() && pointerInputChange.getPreviousPressed()) {
                fM61894k += C21061g.m61894k(C21061g.m61900q(z14 ? pointerInputChange.getPosition() : pointerInputChange.getPreviousPosition(), jM7103b));
                i14++;
            }
        }
        return fM61894k / i14;
    }

    /* renamed from: d */
    public static final long m7105d(@NotNull C45868m c45868m) {
        long jM7103b = m7103b(c45868m, true);
        C21061g.Companion companion = C21061g.INSTANCE;
        return C21061g.m61893j(jM7103b, companion.m61907b()) ? companion.m61908c() : C21061g.m61900q(jM7103b, m7103b(c45868m, false));
    }

    /* renamed from: e */
    public static final float m7106e(@NotNull C45868m c45868m) {
        List<PointerInputChange> listM144477c = c45868m.m144477c();
        int size = listM144477c.size();
        int i14 = 0;
        int i15 = 0;
        while (true) {
            int i16 = 1;
            if (i14 >= size) {
                break;
            }
            PointerInputChange pointerInputChange = listM144477c.get(i14);
            if (!pointerInputChange.getPreviousPressed() || !pointerInputChange.getPressed()) {
                i16 = 0;
            }
            i15 += i16;
            i14++;
        }
        if (i15 < 2) {
            return 0.0f;
        }
        long jM7103b = m7103b(c45868m, true);
        long jM7103b2 = m7103b(c45868m, false);
        List<PointerInputChange> listM144477c2 = c45868m.m144477c();
        int size2 = listM144477c2.size();
        float f14 = 0.0f;
        float f15 = 0.0f;
        for (int i17 = 0; i17 < size2; i17++) {
            PointerInputChange pointerInputChange2 = listM144477c2.get(i17);
            if (pointerInputChange2.getPressed() && pointerInputChange2.getPreviousPressed()) {
                long position = pointerInputChange2.getPosition();
                long jM61900q = C21061g.m61900q(pointerInputChange2.getPreviousPosition(), jM7103b2);
                long jM61900q2 = C21061g.m61900q(position, jM7103b);
                float fM7102a = m7102a(jM61900q2) - m7102a(jM61900q);
                float fM61894k = C21061g.m61894k(C21061g.m61901r(jM61900q2, jM61900q)) / 2.0f;
                if (fM7102a > 180.0f) {
                    fM7102a -= 360.0f;
                } else if (fM7102a < -180.0f) {
                    fM7102a += 360.0f;
                }
                f15 += fM7102a * fM61894k;
                f14 += fM61894k;
            }
        }
        if (f14 == 0.0f) {
            return 0.0f;
        }
        return f15 / f14;
    }

    /* renamed from: f */
    public static final float m7107f(@NotNull C45868m c45868m) {
        float fM7104c = m7104c(c45868m, true);
        float fM7104c2 = m7104c(c45868m, false);
        if (fM7104c == 0.0f || fM7104c2 == 0.0f) {
            return 1.0f;
        }
        return fM7104c / fM7104c2;
    }

    /* renamed from: g */
    public static final Object m7108g(@NotNull InterfaceC45853e0 interfaceC45853e0, boolean z14, @NotNull Function4<? super C21061g, ? super C21061g, ? super Float, ? super Float, Unit> function4, @NotNull Continuation<? super Unit> continuation) {
        Object objM6816d = C1900a0.m6816d(interfaceC45853e0, new a(z14, function4, null), continuation);
        return objM6816d == C23268a.m68194g() ? objM6816d : Unit.f159932a;
    }

    /* renamed from: h */
    public static /* synthetic */ Object m7109h(InterfaceC45853e0 interfaceC45853e0, boolean z14, Function4 function4, Continuation continuation, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = false;
        }
        return m7108g(interfaceC45853e0, z14, function4, continuation);
    }
}

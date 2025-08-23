package androidx.compose.material;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import kotlin.C76878a;
import kotlin.C76885b2;
import kotlin.C76926m;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import p002a0.C0007c;
import p002a0.C0010f;
import p002a0.InterfaceC0013i;
import p002a0.InterfaceC0018n;
import p396l2.C42759h;

/* compiled from: FloatingActionButton.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ3\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0086@ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0086@¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0013\u001a\u00020\u0002*\u0004\u0018\u00010\fH\u0002ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\tH\u0082@¢\u0006\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0004\u001a\u00020\u00028\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u000e\u0010\u0018R\u001c\u0010\u0005\u001a\u00020\u00028\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0011\u0010\u0018R\u001c\u0010\u0006\u001a\u00020\u00028\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0013\u0010\u0018R \u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u001a0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u001bR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u001dR\u0018\u0010 \u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u001d\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006!"}, m122960d2 = {"Landroidx/compose/material/n1;", "", "Ll2/h;", "defaultElevation", "pressedElevation", "hoveredElevation", "focusedElevation", "<init>", "(FFFFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", PhoneLaunchActivity.TAG, "(FFFFLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "La0/i;", UrlParamsAndKeys.destinationKey, "b", "(La0/i;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ln0/d3;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ln0/d3;", "d", "(La0/i;)F", "e", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "F", "Lv/a;", "Lv/m;", "Lv/a;", "animatable", "La0/i;", "lastTargetInteraction", "g", "targetInteraction", "material_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.material.n1 */
/* loaded from: classes.dex */
public final class C2782n1 {

    /* renamed from: a, reason: from kotlin metadata */
    public float defaultElevation;

    /* renamed from: b, reason: from kotlin metadata */
    public float pressedElevation;

    /* renamed from: c, reason: from kotlin metadata */
    public float hoveredElevation;

    /* renamed from: d, reason: from kotlin metadata */
    public float focusedElevation;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final C76878a<C42759h, C76926m> animatable;

    /* renamed from: f, reason: from kotlin metadata */
    public InterfaceC0013i lastTargetInteraction;

    /* renamed from: g, reason: from kotlin metadata */
    public InterfaceC0013i targetInteraction;

    /* compiled from: FloatingActionButton.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.compose.material.FloatingActionButtonElevationAnimatable", m123675f = "FloatingActionButton.kt", m123676l = {397}, m123677m = "animateElevation")
    /* renamed from: androidx.compose.material.n1$a */
    public static final class a extends ContinuationImpl {

        /* renamed from: d */
        public Object f15112d;

        /* renamed from: e */
        public Object f15113e;

        /* renamed from: f */
        public /* synthetic */ Object f15114f;

        /* renamed from: h */
        public int f15116h;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f15114f = obj;
            this.f15116h |= Integer.MIN_VALUE;
            return C2782n1.this.m11024b(null, this);
        }
    }

    /* compiled from: FloatingActionButton.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.compose.material.FloatingActionButtonElevationAnimatable", m123675f = "FloatingActionButton.kt", m123676l = {383}, m123677m = "snapElevation")
    /* renamed from: androidx.compose.material.n1$b */
    public static final class b extends ContinuationImpl {

        /* renamed from: d */
        public Object f15117d;

        /* renamed from: e */
        public /* synthetic */ Object f15118e;

        /* renamed from: g */
        public int f15120g;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f15118e = obj;
            this.f15120g |= Integer.MIN_VALUE;
            return C2782n1.this.m11027e(this);
        }
    }

    public /* synthetic */ C2782n1(float f14, float f15, float f16, float f17, DefaultConstructorMarker defaultConstructorMarker) {
        this(f14, f15, f16, f17);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.lang.Object, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m11024b(p002a0.InterfaceC0013i r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof androidx.compose.material.C2782n1.a
            if (r0 == 0) goto L13
            r0 = r7
            androidx.compose.material.n1$a r0 = (androidx.compose.material.C2782n1.a) r0
            int r1 = r0.f15116h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f15116h = r1
            goto L18
        L13:
            androidx.compose.material.n1$a r0 = new androidx.compose.material.n1$a
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f15114f
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f15116h
            r3 = 1
            if (r2 == 0) goto L3c
            if (r2 != r3) goto L34
            java.lang.Object r5 = r0.f15113e
            r6 = r5
            a0.i r6 = (p002a0.InterfaceC0013i) r6
            java.lang.Object r5 = r0.f15112d
            androidx.compose.material.n1 r5 = (androidx.compose.material.C2782n1) r5
            kotlin.ResultKt.m122984b(r7)     // Catch: java.lang.Throwable -> L32
            goto L68
        L32:
            r7 = move-exception
            goto L6d
        L34:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L3c:
            kotlin.ResultKt.m122984b(r7)
            float r7 = r5.m11026d(r6)
            r5.targetInteraction = r6
            v.a<l2.h, v.m> r2 = r5.animatable     // Catch: java.lang.Throwable -> L32
            java.lang.Object r2 = r2.m240820l()     // Catch: java.lang.Throwable -> L32
            l2.h r2 = (p396l2.C42759h) r2     // Catch: java.lang.Throwable -> L32
            float r2 = r2.m134769v()     // Catch: java.lang.Throwable -> L32
            boolean r2 = p396l2.C42759h.m134764r(r2, r7)     // Catch: java.lang.Throwable -> L32
            if (r2 != 0) goto L68
            v.a<l2.h, v.m> r2 = r5.animatable     // Catch: java.lang.Throwable -> L32
            a0.i r4 = r5.lastTargetInteraction     // Catch: java.lang.Throwable -> L32
            r0.f15112d = r5     // Catch: java.lang.Throwable -> L32
            r0.f15113e = r6     // Catch: java.lang.Throwable -> L32
            r0.f15116h = r3     // Catch: java.lang.Throwable -> L32
            java.lang.Object r7 = androidx.compose.material.C2726d1.m10755d(r2, r7, r4, r6, r0)     // Catch: java.lang.Throwable -> L32
            if (r7 != r1) goto L68
            return r1
        L68:
            r5.lastTargetInteraction = r6
            kotlin.Unit r5 = kotlin.Unit.f159932a
            return r5
        L6d:
            r5.lastTargetInteraction = r6
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.C2782n1.m11024b(a0.i, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @NotNull
    /* renamed from: c */
    public final InterfaceC53426d3<C42759h> m11025c() {
        return this.animatable.m240816h();
    }

    /* renamed from: d */
    public final float m11026d(InterfaceC0013i interfaceC0013i) {
        return interfaceC0013i instanceof InterfaceC0018n.b ? this.pressedElevation : interfaceC0013i instanceof C0010f ? this.hoveredElevation : interfaceC0013i instanceof C0007c ? this.focusedElevation : this.defaultElevation;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m11027e(kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof androidx.compose.material.C2782n1.b
            if (r0 == 0) goto L13
            r0 = r5
            androidx.compose.material.n1$b r0 = (androidx.compose.material.C2782n1.b) r0
            int r1 = r0.f15120g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f15120g = r1
            goto L18
        L13:
            androidx.compose.material.n1$b r0 = new androidx.compose.material.n1$b
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.f15118e
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f15120g
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r4 = r0.f15117d
            androidx.compose.material.n1 r4 = (androidx.compose.material.C2782n1) r4
            kotlin.ResultKt.m122984b(r5)     // Catch: java.lang.Throwable -> L2d
            goto L63
        L2d:
            r5 = move-exception
            goto L68
        L2f:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L37:
            kotlin.ResultKt.m122984b(r5)
            a0.i r5 = r4.targetInteraction
            float r5 = r4.m11026d(r5)
            v.a<l2.h, v.m> r2 = r4.animatable
            java.lang.Object r2 = r2.m240820l()
            l2.h r2 = (p396l2.C42759h) r2
            float r2 = r2.m134769v()
            boolean r2 = p396l2.C42759h.m134764r(r2, r5)
            if (r2 != 0) goto L6d
            v.a<l2.h, v.m> r2 = r4.animatable     // Catch: java.lang.Throwable -> L2d
            l2.h r5 = p396l2.C42759h.m134760k(r5)     // Catch: java.lang.Throwable -> L2d
            r0.f15117d = r4     // Catch: java.lang.Throwable -> L2d
            r0.f15120g = r3     // Catch: java.lang.Throwable -> L2d
            java.lang.Object r5 = r2.m240829u(r5, r0)     // Catch: java.lang.Throwable -> L2d
            if (r5 != r1) goto L63
            return r1
        L63:
            a0.i r5 = r4.targetInteraction
            r4.lastTargetInteraction = r5
            goto L6d
        L68:
            a0.i r0 = r4.targetInteraction
            r4.lastTargetInteraction = r0
            throw r5
        L6d:
            kotlin.Unit r4 = kotlin.Unit.f159932a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.C2782n1.m11027e(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: f */
    public final Object m11028f(float f14, float f15, float f16, float f17, @NotNull Continuation<? super Unit> continuation) {
        this.defaultElevation = f14;
        this.pressedElevation = f15;
        this.hoveredElevation = f16;
        this.focusedElevation = f17;
        Object objM11027e = m11027e(continuation);
        return objM11027e == C23268a.m68194g() ? objM11027e : Unit.f159932a;
    }

    public C2782n1(float f14, float f15, float f16, float f17) {
        this.defaultElevation = f14;
        this.pressedElevation = f15;
        this.hoveredElevation = f16;
        this.focusedElevation = f17;
        this.animatable = new C76878a<>(C42759h.m134760k(this.defaultElevation), C76885b2.m240864g(C42759h.INSTANCE), null, null, 12, null);
    }
}

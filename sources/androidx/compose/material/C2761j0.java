package androidx.compose.material;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import kotlin.C53493s2;
import kotlin.C76878a;
import kotlin.C76885b2;
import kotlin.C76926m;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p002a0.C0007c;
import p002a0.C0008d;
import p002a0.C0010f;
import p002a0.C0011g;
import p002a0.InterfaceC0013i;
import p002a0.InterfaceC0014j;
import p002a0.InterfaceC0018n;
import p396l2.C42759h;
import p760y0.SnapshotStateList;
import xv3.InterfaceC84103o0;

/* compiled from: Button.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0003\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ%\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0017¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0012\u0010\u0011R\u001a\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0014\u0010\u0011R\u001a\u0010\u0007\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0015\u0010\u0011\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0016"}, m122960d2 = {"Landroidx/compose/material/j0;", "Landroidx/compose/material/q;", "Ll2/h;", "defaultElevation", "pressedElevation", "disabledElevation", "hoveredElevation", "focusedElevation", "<init>", "(FFFFFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "enabled", "La0/j;", "interactionSource", "Ln0/d3;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ZLa0/j;Landroidx/compose/runtime/a;I)Ln0/d3;", "F", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", "material_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.material.j0 */
/* loaded from: classes.dex */
public final class C2761j0 implements InterfaceC2795q {

    /* renamed from: a, reason: from kotlin metadata */
    public final float defaultElevation;

    /* renamed from: b, reason: from kotlin metadata */
    public final float pressedElevation;

    /* renamed from: c, reason: from kotlin metadata */
    public final float disabledElevation;

    /* renamed from: d, reason: from kotlin metadata */
    public final float hoveredElevation;

    /* renamed from: e, reason: from kotlin metadata */
    public final float focusedElevation;

    /* compiled from: Button.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.material.DefaultButtonElevation$elevation$1$1", m123675f = "Button.kt", m123676l = {510}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.material.j0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f14788d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0014j f14789e;

        /* renamed from: f */
        public final /* synthetic */ SnapshotStateList<InterfaceC0013i> f14790f;

        /* compiled from: Button.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"La0/i;", "interaction", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(La0/i;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.material.j0$a$a, reason: collision with other inner class name */
        public static final class C89174a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ SnapshotStateList<InterfaceC0013i> f14791d;

            public C89174a(SnapshotStateList<InterfaceC0013i> snapshotStateList) {
                this.f14791d = snapshotStateList;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(@NotNull InterfaceC0013i interfaceC0013i, @NotNull Continuation<? super Unit> continuation) {
                if (interfaceC0013i instanceof C0010f) {
                    this.f14791d.add(interfaceC0013i);
                } else if (interfaceC0013i instanceof C0011g) {
                    this.f14791d.remove(((C0011g) interfaceC0013i).getEnter());
                } else if (interfaceC0013i instanceof C0007c) {
                    this.f14791d.add(interfaceC0013i);
                } else if (interfaceC0013i instanceof C0008d) {
                    this.f14791d.remove(((C0008d) interfaceC0013i).getFocus());
                } else if (interfaceC0013i instanceof InterfaceC0018n.b) {
                    this.f14791d.add(interfaceC0013i);
                } else if (interfaceC0013i instanceof InterfaceC0018n.c) {
                    this.f14791d.remove(((InterfaceC0018n.c) interfaceC0013i).getPress());
                } else if (interfaceC0013i instanceof InterfaceC0018n.a) {
                    this.f14791d.remove(((InterfaceC0018n.a) interfaceC0013i).getPress());
                }
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC0014j interfaceC0014j, SnapshotStateList<InterfaceC0013i> snapshotStateList, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f14789e = interfaceC0014j;
            this.f14790f = snapshotStateList;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new a(this.f14789e, this.f14790f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f14788d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5604i<InterfaceC0013i> interfaceC5604iMo15c = this.f14789e.mo15c();
                C89174a c89174a = new C89174a(this.f14790f);
                this.f14788d = 1;
                if (interfaceC5604iMo15c.collect(c89174a, this) == objM68194g) {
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
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: Button.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.material.DefaultButtonElevation$elevation$2$1", m123675f = "Button.kt", m123676l = {556, 564}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.material.j0$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f14792d;

        /* renamed from: e */
        public final /* synthetic */ C76878a<C42759h, C76926m> f14793e;

        /* renamed from: f */
        public final /* synthetic */ float f14794f;

        /* renamed from: g */
        public final /* synthetic */ boolean f14795g;

        /* renamed from: h */
        public final /* synthetic */ C2761j0 f14796h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC0013i f14797i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C76878a<C42759h, C76926m> c76878a, float f14, boolean z14, C2761j0 c2761j0, InterfaceC0013i interfaceC0013i, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f14793e = c76878a;
            this.f14794f = f14;
            this.f14795g = z14;
            this.f14796h = c2761j0;
            this.f14797i = interfaceC0013i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new b(this.f14793e, this.f14794f, this.f14795g, this.f14796h, this.f14797i, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x0045, code lost:
        
            if (r7.m240829u(r1, r6) == r0) goto L28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x009d, code lost:
        
            if (androidx.compose.material.C2726d1.m10755d(r7, r1, r3, r4, r6) == r0) goto L28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x009f, code lost:
        
            return r0;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r6.f14792d
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1c
                if (r1 == r3) goto L17
                if (r1 != r2) goto Lf
                goto L17
            Lf:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L17:
                kotlin.ResultKt.m122984b(r7)
                goto La0
            L1c:
                kotlin.ResultKt.m122984b(r7)
                v.a<l2.h, v.m> r7 = r6.f14793e
                java.lang.Object r7 = r7.m240820l()
                l2.h r7 = (p396l2.C42759h) r7
                float r7 = r7.m134769v()
                float r1 = r6.f14794f
                boolean r7 = p396l2.C42759h.m134764r(r7, r1)
                if (r7 != 0) goto La0
                boolean r7 = r6.f14795g
                if (r7 != 0) goto L48
                v.a<l2.h, v.m> r7 = r6.f14793e
                float r1 = r6.f14794f
                l2.h r1 = p396l2.C42759h.m134760k(r1)
                r6.f14792d = r3
                java.lang.Object r6 = r7.m240829u(r1, r6)
                if (r6 != r0) goto La0
                goto L9f
            L48:
                v.a<l2.h, v.m> r7 = r6.f14793e
                java.lang.Object r7 = r7.m240820l()
                l2.h r7 = (p396l2.C42759h) r7
                float r7 = r7.m134769v()
                androidx.compose.material.j0 r1 = r6.f14796h
                float r1 = androidx.compose.material.C2761j0.m10889d(r1)
                boolean r1 = p396l2.C42759h.m134764r(r7, r1)
                r3 = 0
                if (r1 == 0) goto L6e
                a0.n$b r7 = new a0.n$b
                d1.g$a r1 = p165d1.C21061g.INSTANCE
                long r4 = r1.m61908c()
                r7.<init>(r4, r3)
                r3 = r7
                goto L91
            L6e:
                androidx.compose.material.j0 r1 = r6.f14796h
                float r1 = androidx.compose.material.C2761j0.m10888c(r1)
                boolean r1 = p396l2.C42759h.m134764r(r7, r1)
                if (r1 == 0) goto L80
                a0.f r3 = new a0.f
                r3.<init>()
                goto L91
            L80:
                androidx.compose.material.j0 r1 = r6.f14796h
                float r1 = androidx.compose.material.C2761j0.m10887b(r1)
                boolean r7 = p396l2.C42759h.m134764r(r7, r1)
                if (r7 == 0) goto L91
                a0.c r3 = new a0.c
                r3.<init>()
            L91:
                v.a<l2.h, v.m> r7 = r6.f14793e
                float r1 = r6.f14794f
                a0.i r4 = r6.f14797i
                r6.f14792d = r2
                java.lang.Object r6 = androidx.compose.material.C2726d1.m10755d(r7, r1, r3, r4, r6)
                if (r6 != r0) goto La0
            L9f:
                return r0
            La0:
                kotlin.Unit r6 = kotlin.Unit.f159932a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.C2761j0.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public /* synthetic */ C2761j0(float f14, float f15, float f16, float f17, float f18, DefaultConstructorMarker defaultConstructorMarker) {
        this(f14, f15, f16, f17, f18);
    }

    @Override // androidx.compose.material.InterfaceC2795q
    @NotNull
    /* renamed from: a */
    public InterfaceC53426d3<C42759h> mo10890a(boolean z14, @NotNull InterfaceC0014j interfaceC0014j, InterfaceC3048a interfaceC3048a, int i14) {
        C76878a c76878a;
        interfaceC3048a.mo12271u(-1588756907);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1588756907, i14, -1, "androidx.compose.material.DefaultButtonElevation.elevation (Button.kt:506)");
        }
        Object objMo12199O = interfaceC3048a.mo12199O();
        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
        if (objMo12199O == companion.m12453a()) {
            objMo12199O = C53493s2.m167619f();
            interfaceC3048a.mo12187I(objMo12199O);
        }
        SnapshotStateList snapshotStateList = (SnapshotStateList) objMo12199O;
        boolean z15 = true;
        boolean z16 = (((i14 & 112) ^ 48) > 32 && interfaceC3048a.mo12268t(interfaceC0014j)) || (i14 & 48) == 32;
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (z16 || objMo12199O2 == companion.m12453a()) {
            objMo12199O2 = new a(interfaceC0014j, snapshotStateList, null);
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        C90423g0.m167427g(interfaceC0014j, (Function2) objMo12199O2, interfaceC3048a, (i14 >> 3) & 14);
        InterfaceC0013i interfaceC0013i = (InterfaceC0013i) CollectionsKt.m123306I0(snapshotStateList);
        float f14 = !z14 ? this.disabledElevation : interfaceC0013i instanceof InterfaceC0018n.b ? this.pressedElevation : interfaceC0013i instanceof C0010f ? this.hoveredElevation : interfaceC0013i instanceof C0007c ? this.focusedElevation : this.defaultElevation;
        Object objMo12199O3 = interfaceC3048a.mo12199O();
        if (objMo12199O3 == companion.m12453a()) {
            Object c76878a2 = new C76878a(C42759h.m134760k(f14), C76885b2.m240864g(C42759h.INSTANCE), null, null, 12, null);
            interfaceC3048a.mo12187I(c76878a2);
            objMo12199O3 = c76878a2;
        }
        C76878a c76878a3 = (C76878a) objMo12199O3;
        C42759h c42759hM134760k = C42759h.m134760k(f14);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(c76878a3) | interfaceC3048a.mo12277w(f14) | ((((i14 & 14) ^ 6) > 4 && interfaceC3048a.mo12274v(z14)) || (i14 & 6) == 4);
        if ((((i14 & 896) ^ 384) <= 256 || !interfaceC3048a.mo12268t(this)) && (i14 & 384) != 256) {
            z15 = false;
        }
        boolean zMo12203Q2 = zMo12203Q | z15 | interfaceC3048a.mo12203Q(interfaceC0013i);
        Object objMo12199O4 = interfaceC3048a.mo12199O();
        if (zMo12203Q2 || objMo12199O4 == companion.m12453a()) {
            c76878a = c76878a3;
            Object bVar = new b(c76878a, f14, z14, this, interfaceC0013i, null);
            interfaceC3048a.mo12187I(bVar);
            objMo12199O4 = bVar;
        } else {
            c76878a = c76878a3;
        }
        C90423g0.m167427g(c42759hM134760k, (Function2) objMo12199O4, interfaceC3048a, 0);
        InterfaceC53426d3<C42759h> interfaceC53426d3M240816h = c76878a.m240816h();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC53426d3M240816h;
    }

    public C2761j0(float f14, float f15, float f16, float f17, float f18) {
        this.defaultElevation = f14;
        this.pressedElevation = f15;
        this.disabledElevation = f16;
        this.hoveredElevation = f17;
        this.focusedElevation = f18;
    }
}

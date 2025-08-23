package p305i0;

import androidx.collection.C1768n0;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.graphics.InterfaceC3202n0;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p002a0.InterfaceC0014j;
import p002a0.InterfaceC0018n;
import p226f1.InterfaceC26244f;
import p501p1.C59292p;
import xv3.InterfaceC84103o0;

/* compiled from: CommonRipple.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\r\u0010\u000eJ*\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0013\u0010\u001b\u001a\u00020\u0015*\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001d\u0010\u001eR \u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020 0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006$"}, m122960d2 = {"Li0/c;", "Li0/o;", "La0/j;", "interactionSource", "", "bounded", "Ll2/h;", "radius", "Landroidx/compose/ui/graphics/n0;", "color", "Lkotlin/Function0;", "Li0/g;", "rippleAlpha", "<init>", "(La0/j;ZFLandroidx/compose/ui/graphics/n0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "La0/n$b;", "interaction", "Ld1/m;", "size", "", "targetRadius", "", "M1", "(La0/n$b;JF)V", "T1", "(La0/n$b;)V", "Lf1/f;", "N1", "(Lf1/f;)V", "onDetach", "()V", "Landroidx/collection/n0;", "Li0/h;", "o", "Landroidx/collection/n0;", "ripples", "material-ripple_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: i0.c */
/* loaded from: classes.dex */
public final class C33422c extends AbstractC33434o {

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final C1768n0<InterfaceC0018n.b, C33427h> ripples;

    /* compiled from: CommonRipple.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.material.ripple.CommonRippleNode$addRipple$2", m123675f = "CommonRipple.kt", m123676l = {88}, m123677m = "invokeSuspend")
    /* renamed from: i0.c$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f126085d;

        /* renamed from: e */
        public final /* synthetic */ C33427h f126086e;

        /* renamed from: f */
        public final /* synthetic */ C33422c f126087f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC0018n.b f126088g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C33427h c33427h, C33422c c33422c, InterfaceC0018n.b bVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f126086e = c33427h;
            this.f126087f = c33422c;
            this.f126088g = bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new a(this.f126086e, this.f126087f, this.f126088g, continuation);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.Object, kotlin.Unit] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f126085d;
            try {
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    C33427h c33427h = this.f126086e;
                    this.f126085d = 1;
                    if (c33427h.m99056d(this) == objM68194g) {
                        return objM68194g;
                    }
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                }
                this.f126087f.ripples.m6174p(this.f126088g);
                C59292p.m185386a(this.f126087f);
                this = Unit.f159932a;
                return this;
            } catch (Throwable th4) {
                this.f126087f.ripples.m6174p(this.f126088g);
                C59292p.m185386a(this.f126087f);
                throw th4;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public /* synthetic */ C33422c(InterfaceC0014j interfaceC0014j, boolean z14, float f14, InterfaceC3202n0 interfaceC3202n0, Function0 function0, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC0014j, z14, f14, interfaceC3202n0, function0);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004c  */
    @Override // p305i0.AbstractC33434o
    /* renamed from: M1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void mo99041M1(@org.jetbrains.annotations.NotNull p002a0.InterfaceC0018n.b r18, long r19, float r21) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            androidx.collection.n0<a0.n$b, i0.h> r2 = r0.ripples
            java.lang.Object[] r3 = r2.com.salesforce.marketingcloud.storage.db.i.a.n java.lang.String
            java.lang.Object[] r4 = r2.values
            long[] r2 = r2.metadata
            int r5 = r2.length
            int r5 = r5 + (-2)
            if (r5 < 0) goto L51
            r6 = 0
            r7 = r6
        L13:
            r8 = r2[r7]
            long r10 = ~r8
            r12 = 7
            long r10 = r10 << r12
            long r10 = r10 & r8
            r12 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r10 = r10 & r12
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 == 0) goto L4c
            int r10 = r7 - r5
            int r10 = ~r10
            int r10 = r10 >>> 31
            r11 = 8
            int r10 = 8 - r10
            r12 = r6
        L2d:
            if (r12 >= r10) goto L4a
            r13 = 255(0xff, double:1.26E-321)
            long r13 = r13 & r8
            r15 = 128(0x80, double:6.32E-322)
            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r13 >= 0) goto L46
            int r13 = r7 << 3
            int r13 = r13 + r12
            r14 = r3[r13]
            r13 = r4[r13]
            i0.h r13 = (p305i0.C33427h) r13
            a0.n$b r14 = (p002a0.InterfaceC0018n.b) r14
            r13.m99060h()
        L46:
            long r8 = r8 >> r11
            int r12 = r12 + 1
            goto L2d
        L4a:
            if (r10 != r11) goto L51
        L4c:
            if (r7 == r5) goto L51
            int r7 = r7 + 1
            goto L13
        L51:
            boolean r2 = r0.getBounded()
            r3 = 0
            if (r2 == 0) goto L61
            long r4 = r1.getPressPosition()
            d1.g r2 = p165d1.C21061g.m61887d(r4)
            goto L62
        L61:
            r2 = r3
        L62:
            i0.h r4 = new i0.h
            boolean r5 = r0.getBounded()
            r6 = r21
            r4.<init>(r2, r6, r5, r3)
            androidx.collection.n0<a0.n$b, i0.h> r2 = r0.ripples
            r2.m6177s(r1, r4)
            xv3.o0 r5 = r0.getCoroutineScope()
            i0.c$a r8 = new i0.c$a
            r8.<init>(r4, r0, r1, r3)
            r9 = 3
            r10 = 0
            r6 = 0
            r7 = 0
            xv3.C84078i.m264603d(r5, r6, r7, r8, r9, r10)
            p501p1.C59292p.m185386a(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p305i0.C33422c.mo99041M1(a0.n$b, long, float):void");
    }

    @Override // p305i0.AbstractC33434o
    /* renamed from: N1 */
    public void mo99042N1(@NotNull InterfaceC26244f interfaceC26244f) {
        float f14;
        int i14;
        int i15;
        int i16;
        float f15;
        float pressedAlpha = m99086P1().invoke().getPressedAlpha();
        if (pressedAlpha == 0.0f) {
            return;
        }
        C1768n0<InterfaceC0018n.b, C33427h> c1768n0 = this.ripples;
        Object[] objArr = c1768n0.com.salesforce.marketingcloud.storage.db.i.a.n java.lang.String;
        Object[] objArr2 = c1768n0.values;
        long[] jArr = c1768n0.metadata;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i17 = 0;
        while (true) {
            long j14 = jArr[i17];
            if ((((~j14) << 7) & j14 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i18 = 8;
                int i19 = 8 - ((~(i17 - length)) >>> 31);
                long j15 = j14;
                int i24 = 0;
                while (i24 < i19) {
                    if ((j15 & 255) < 128) {
                        int i25 = (i17 << 3) + i24;
                        i14 = i24;
                        i15 = i19;
                        i16 = i18;
                        f15 = pressedAlpha;
                        ((C33427h) objArr2[i25]).m99057e(interfaceC26244f, Color.m13120n(m99087Q1(), pressedAlpha, 0.0f, 0.0f, 0.0f, 14, null));
                    } else {
                        i14 = i24;
                        i15 = i19;
                        i16 = i18;
                        f15 = pressedAlpha;
                    }
                    j15 >>= i16;
                    i24 = i14 + 1;
                    pressedAlpha = f15;
                    i19 = i15;
                    i18 = i16;
                }
                int i26 = i19;
                f14 = pressedAlpha;
                if (i26 != i18) {
                    return;
                }
            } else {
                f14 = pressedAlpha;
            }
            if (i17 == length) {
                return;
            }
            i17++;
            pressedAlpha = f14;
        }
    }

    @Override // p305i0.AbstractC33434o
    /* renamed from: T1 */
    public void mo99043T1(@NotNull InterfaceC0018n.b interaction) {
        C33427h c33427hM6268c = this.ripples.m6268c(interaction);
        if (c33427hM6268c != null) {
            c33427hM6268c.m99060h();
        }
    }

    @Override // androidx.compose.p019ui.Modifier.AbstractC3066a
    public void onDetach() {
        this.ripples.m6167i();
    }

    public C33422c(InterfaceC0014j interfaceC0014j, boolean z14, float f14, InterfaceC3202n0 interfaceC3202n0, Function0<RippleAlpha> function0) {
        super(interfaceC0014j, z14, f14, interfaceC3202n0, function0, null);
        this.ripples = new C1768n0<>(0, 1, null);
    }
}

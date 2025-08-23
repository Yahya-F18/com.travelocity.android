package androidx.compose.animation;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.InterfaceC3302e;
import androidx.compose.p019ui.layout.InterfaceC3308g;
import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3327m0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.modifier.AbstractC3361f;
import androidx.compose.p019ui.modifier.C3363h;
import androidx.compose.p019ui.modifier.InterfaceC3362g;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p165d1.C21063i;
import p165d1.C21064j;
import p165d1.C21068n;
import p226f1.InterfaceC26241c;
import p226f1.InterfaceC26244f;
import p257g1.C28691c;
import p257g1.C28693e;
import p396l2.C42753b;
import p396l2.C42769r;
import p396l2.C42770s;
import p501p1.C59269h;
import p501p1.InterfaceC59290o;

/* compiled from: SharedContentNode.kt */
@Metadata(m122959d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000bJ&\u0010\u0016\u001a\u00020\u0013*\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0016ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ&\u0010\u001d\u001a\u00020\u0013*\u00020\u001c2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ\u0013\u0010 \u001a\u00020\t*\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b#\u0010$J\u001b\u0010'\u001a\u00020\u0013*\u00020\u000e2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b'\u0010(J\u0013\u0010)\u001a\u00020\t*\u00020\"H\u0002¢\u0006\u0004\b)\u0010*R*\u0010\u0006\u001a\u00020\u00052\u0006\u0010+\u001a\u00020\u00058\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u0010\bR(\u00106\u001a\u0004\u0018\u0001012\b\u0010+\u001a\u0004\u0018\u0001018\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b2\u00103\"\u0004\b4\u00105R\u001a\u0010<\u001a\u0002078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R\u0014\u0010@\u001a\u00020=8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b>\u0010?R\u0014\u0010D\u001a\u00020A8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bB\u0010CR\u0014\u0010F\u001a\u00020\"8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bE\u0010$R\u0014\u0010H\u001a\u00020\"8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bG\u0010$\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006I"}, m122960d2 = {"Landroidx/compose/animation/h0;", "Landroidx/compose/ui/layout/e;", "Landroidx/compose/ui/Modifier$a;", "Lp1/o;", "Landroidx/compose/ui/modifier/g;", "Landroidx/compose/animation/k0;", "state", "<init>", "(Landroidx/compose/animation/k0;)V", "", "onAttach", "()V", "onDetach", "onReset", "Landroidx/compose/ui/layout/m0;", "Landroidx/compose/ui/layout/j0;", "measurable", "Ll2/b;", "constraints", "Landroidx/compose/ui/layout/l0;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/m0;Landroidx/compose/ui/layout/j0;J)Landroidx/compose/ui/layout/l0;", "measure", "Ll2/r;", "lookaheadSize", "", "Z0", "(J)Z", "Landroidx/compose/ui/layout/g;", "O", "(Landroidx/compose/ui/layout/g;Landroidx/compose/ui/layout/j0;J)Landroidx/compose/ui/layout/l0;", "Lf1/c;", "draw", "(Lf1/c;)V", "Landroidx/compose/ui/layout/w;", "T1", "()Landroidx/compose/ui/layout/w;", "Landroidx/compose/ui/layout/c1;", "placeable", "S1", "(Landroidx/compose/ui/layout/m0;Landroidx/compose/ui/layout/c1;)Landroidx/compose/ui/layout/l0;", "W1", "(Landroidx/compose/ui/layout/w;)V", "value", "d", "Landroidx/compose/animation/k0;", "R1", "()Landroidx/compose/animation/k0;", "V1", "Lg1/c;", "e", "Lg1/c;", "U1", "(Lg1/c;)V", "layer", "Landroidx/compose/ui/modifier/f;", PhoneLaunchActivity.TAG, "Landroidx/compose/ui/modifier/f;", "L", "()Landroidx/compose/ui/modifier/f;", "providedValues", "Landroidx/compose/animation/j;", "N1", "()Landroidx/compose/animation/j;", "boundsAnimation", "Landroidx/compose/animation/j0;", "Q1", "()Landroidx/compose/animation/j0;", "sharedElement", "O1", "rootCoords", "P1", "rootLookaheadCoords", "animation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.animation.h0 */
/* loaded from: classes.dex */
public final class C1816h0 extends Modifier.AbstractC3066a implements InterfaceC3302e, InterfaceC59290o, InterfaceC3362g {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public C1822k0 state;

    /* renamed from: e, reason: from kotlin metadata */
    public C28691c layer;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final AbstractC3361f providedValues;

    /* compiled from: SharedContentNode.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lf1/f;", "", "invoke", "(Lf1/f;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.animation.h0$a */
    public static final class a extends Lambda implements Function1<InterfaceC26244f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC26241c f8798d;

        /* renamed from: e */
        public final /* synthetic */ C1816h0 f8799e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC26241c interfaceC26241c, C1816h0 c1816h0) {
            super(1);
            this.f8798d = interfaceC26241c;
            this.f8799e = c1816h0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC26244f interfaceC26244f) {
            invoke2(interfaceC26244f);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC26244f interfaceC26244f) {
            this.f8798d.mo77875z0();
        }
    }

    /* compiled from: SharedContentNode.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.animation.h0$b */
    public static final class b extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC3298c1 f8800d;

        /* renamed from: e */
        public final /* synthetic */ C1816h0 f8801e;

        /* renamed from: f */
        public final /* synthetic */ long f8802f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(AbstractC3298c1 abstractC3298c1, C1816h0 c1816h0, long j14) {
            super(1);
            this.f8800d = abstractC3298c1;
            this.f8801e = c1816h0;
            this.f8802f = j14;
        }

        /* renamed from: a */
        public final void m6408a(@NotNull AbstractC3298c1.a aVar) {
            C21061g c21061gM61887d;
            InterfaceC3348w interfaceC3348wMo14014d = aVar.mo14014d();
            if (interfaceC3348wMo14014d != null) {
                C1816h0 c1816h0 = this.f8801e;
                long j14 = this.f8802f;
                long jMo14058s0 = c1816h0.m6401P1().mo14058s0(interfaceC3348wMo14014d, C21061g.INSTANCE.m61908c());
                if (c1816h0.m6396Q1().m6422a() == null) {
                    c1816h0.m6396Q1().m6430i(C21064j.m61944b(jMo14058s0, j14));
                }
                c21061gM61887d = C21061g.m61887d(jMo14058s0);
            } else {
                c21061gM61887d = null;
            }
            AbstractC3298c1.a.m14004i(aVar, this.f8800d, 0, 0, 0.0f, 4, null);
            if (c21061gM61887d != null) {
                C1816h0 c1816h02 = this.f8801e;
                c1816h02.m6396Q1().m6429h(c1816h02.getState(), this.f8802f, c21061gM61887d.getPackedValue());
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
            m6408a(aVar);
            return Unit.f159932a;
        }
    }

    /* compiled from: SharedContentNode.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/ui/layout/w;", "g", "()Landroidx/compose/ui/layout/w;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.animation.h0$c */
    public static final class c extends Lambda implements Function0<InterfaceC3348w> {
        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final InterfaceC3348w invoke() {
            return C1816h0.this.m6404T1();
        }
    }

    /* compiled from: SharedContentNode.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0001\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "g", "()Ljava/lang/Void;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.animation.h0$d */
    public static final class d extends Lambda implements Function0 {

        /* renamed from: d */
        public static final d f8804d = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Void invoke() {
            return null;
        }
    }

    /* compiled from: SharedContentNode.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.animation.h0$e */
    public static final class e extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

        /* renamed from: e */
        public final /* synthetic */ AbstractC3298c1 f8806e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(AbstractC3298c1 abstractC3298c1) {
            super(1);
            this.f8806e = abstractC3298c1;
        }

        /* renamed from: a */
        public final void m6411a(@NotNull AbstractC3298c1.a aVar) {
            long jM61935t;
            InterfaceC3348w interfaceC3348wMo14014d;
            if (!C1816h0.this.m6396Q1().m6423b()) {
                InterfaceC3348w interfaceC3348wMo14014d2 = aVar.mo14014d();
                if (interfaceC3348wMo14014d2 != null) {
                    C1816h0.this.m6406W1(interfaceC3348wMo14014d2);
                }
                AbstractC3298c1.a.m14004i(aVar, this.f8806e, 0, 0, 0.0f, 4, null);
                return;
            }
            if (C1816h0.this.m6396Q1().m6426e() != null) {
                C1819j c1819jM6395N1 = C1816h0.this.m6395N1();
                C21063i c21063iM6422a = C1816h0.this.m6396Q1().m6422a();
                Intrinsics.m123812g(c21063iM6422a);
                C21063i c21063iM6426e = C1816h0.this.m6396Q1().m6426e();
                Intrinsics.m123812g(c21063iM6426e);
                c1819jM6395N1.m6419a(c21063iM6422a, c21063iM6426e);
            }
            C21063i c21063iM6421c = C1816h0.this.m6395N1().m6421c();
            InterfaceC3348w interfaceC3348wMo14014d3 = aVar.mo14014d();
            C21061g c21061gM61887d = interfaceC3348wMo14014d3 != null ? C21061g.m61887d(C1816h0.this.m6400O1().mo14058s0(interfaceC3348wMo14014d3, C21061g.INSTANCE.m61908c())) : null;
            if (c21063iM6421c != null) {
                if (C1816h0.this.m6395N1().m6420b()) {
                    C1816h0.this.m6396Q1().m6430i(c21063iM6421c);
                }
                jM61935t = c21063iM6421c.m61935t();
            } else {
                if (C1816h0.this.m6395N1().m6420b() && (interfaceC3348wMo14014d = aVar.mo14014d()) != null) {
                    C1816h0.this.m6406W1(interfaceC3348wMo14014d);
                }
                C21063i c21063iM6422a2 = C1816h0.this.m6396Q1().m6422a();
                Intrinsics.m123812g(c21063iM6422a2);
                jM61935t = c21063iM6422a2.m61935t();
            }
            long jM61900q = c21061gM61887d != null ? C21061g.m61900q(jM61935t, c21061gM61887d.getPackedValue()) : C21061g.INSTANCE.m61908c();
            AbstractC3298c1.a.m14004i(aVar, this.f8806e, Math.round(C21061g.m61896m(jM61900q)), Math.round(C21061g.m61897n(jM61900q)), 0.0f, 4, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
            m6411a(aVar);
            return Unit.f159932a;
        }
    }

    /* compiled from: SharedContentNode.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/ui/layout/w;", "g", "()Landroidx/compose/ui/layout/w;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.animation.h0$f */
    public static final class f extends Lambda implements Function0<InterfaceC3348w> {
        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final InterfaceC3348w invoke() {
            return C1816h0.this.m6404T1();
        }
    }

    public C1816h0(@NotNull C1822k0 c1822k0) {
        this.state = c1822k0;
        this.layer = c1822k0.m6438g();
        this.providedValues = C3363h.m14184b(TuplesKt.m122991a(C1818i0.m6417a(), c1822k0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: N1 */
    public final C1819j m6395N1() {
        return this.state.m6434c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Q1 */
    public final C1820j0 m6396Q1() {
        return this.state.m6445n();
    }

    /* renamed from: U1 */
    private final void m6397U1(C28691c c28691c) {
        if (c28691c == null) {
            C28691c c28691c2 = this.layer;
            if (c28691c2 != null) {
                C59269h.m185268j(this).mo12872b(c28691c2);
            }
        } else {
            this.state.m6451t(c28691c);
        }
        this.layer = c28691c;
    }

    @Override // androidx.compose.p019ui.modifier.InterfaceC3362g
    @NotNull
    /* renamed from: L, reason: from getter */
    public AbstractC3361f getProvidedValues() {
        return this.providedValues;
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3302e
    @NotNull
    /* renamed from: O */
    public InterfaceC3324l0 mo6399O(@NotNull InterfaceC3308g interfaceC3308g, @NotNull InterfaceC3318j0 interfaceC3318j0, long j14) {
        if (m6396Q1().m6423b()) {
            C21063i c21063iM6421c = m6395N1().m6421c();
            if (c21063iM6421c == null) {
                c21063iM6421c = m6396Q1().m6422a();
            }
            if (c21063iM6421c != null) {
                long jM134853c = C42770s.m134853c(c21063iM6421c.m61932q());
                int iM134846g = C42769r.m134846g(jM134853c);
                int iM134845f = C42769r.m134845f(jM134853c);
                if (iM134846g == Integer.MAX_VALUE || iM134845f == Integer.MAX_VALUE) {
                    throw new IllegalArgumentException(("Error: Infinite width/height is invalid. animated bounds: " + m6395N1().m6421c() + ", current bounds: " + m6396Q1().m6422a()).toString());
                }
                j14 = C42753b.INSTANCE.m134736c(C41123b.m123969g(iM134846g, 0), C41123b.m123969g(iM134845f, 0));
            }
        }
        return m6403S1(interfaceC3308g, interfaceC3318j0.mo14089Y0(j14));
    }

    /* renamed from: O1 */
    public final InterfaceC3348w m6400O1() {
        m6396Q1().m6425d();
        throw null;
    }

    /* renamed from: P1 */
    public final InterfaceC3348w m6401P1() {
        m6396Q1().m6425d();
        throw null;
    }

    @NotNull
    /* renamed from: R1, reason: from getter */
    public final C1822k0 getState() {
        return this.state;
    }

    /* renamed from: S1 */
    public final InterfaceC3324l0 m6403S1(InterfaceC3327m0 interfaceC3327m0, AbstractC3298c1 abstractC3298c1) {
        long jM6463a = this.state.m6442k().m6463a(m6404T1().mo14052b(), C42770s.m134851a(abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String()));
        return InterfaceC3327m0.m14130T0(interfaceC3327m0, C42769r.m134846g(jM6463a), C42769r.m134845f(jM6463a), null, new e(abstractC3298c1), 4, null);
    }

    /* renamed from: T1 */
    public final InterfaceC3348w m6404T1() {
        this.state.m6445n().m6425d();
        C59269h.m185269k(this);
        throw null;
    }

    /* renamed from: V1 */
    public final void m6405V1(@NotNull C1822k0 c1822k0) {
        if (Intrinsics.m123810e(c1822k0, this.state)) {
            return;
        }
        this.state = c1822k0;
        if (getIsAttached()) {
            m14182n1(C1818i0.m6417a(), c1822k0);
            this.state.m6453v((C1822k0) mo14181a(C1818i0.m6417a()));
            this.state.m6451t(this.layer);
            this.state.m6452u(new f());
        }
    }

    /* renamed from: W1 */
    public final void m6406W1(InterfaceC3348w interfaceC3348w) {
        m6396Q1().m6430i(C21064j.m61944b(m6400O1().mo14058s0(interfaceC3348w, C21061g.INSTANCE.m61908c()), C21068n.m61976a(C42769r.m134846g(interfaceC3348w.mo14052b()), C42769r.m134845f(interfaceC3348w.mo14052b()))));
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3302e
    /* renamed from: Z0 */
    public boolean mo6407Z0(long lookaheadSize) {
        if (!m6396Q1().m6423b()) {
            return false;
        }
        this.state.m6445n().m6425d();
        throw null;
    }

    @Override // p501p1.InterfaceC59290o
    public void draw(@NotNull InterfaceC26241c interfaceC26241c) {
        C1822k0 c1822k0 = this.state;
        InterfaceC1824l0 interfaceC1824l0M6440i = c1822k0.m6440i();
        C1828n0 c1828n0M6449r = this.state.m6449r();
        C21063i c21063iM6422a = m6396Q1().m6422a();
        Intrinsics.m123812g(c21063iM6422a);
        c1822k0.m6450s(interfaceC1824l0M6440i.mo6458a(c1828n0M6449r, c21063iM6422a, interfaceC26241c.getLayoutDirection(), C59269h.m185267i(this)));
        C28691c c28691cM6438g = this.state.m6438g();
        if (c28691cM6438g != null) {
            InterfaceC26244f.m77884U(interfaceC26241c, c28691cM6438g, 0L, new a(interfaceC26241c, this), 1, null);
            if (this.state.m6448q()) {
                C28693e.m85562a(interfaceC26241c, c28691cM6438g);
                return;
            }
            return;
        }
        throw new IllegalArgumentException(("Error: Layer is null when accessed for shared bounds/element : " + m6396Q1().getKey() + ",target: " + this.state.m6434c().m6420b() + ", is attached: " + getIsAttached()).toString());
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3302e, p501p1.InterfaceC59308x
    @NotNull
    /* renamed from: measure-3p2s80s, reason: not valid java name */
    public InterfaceC3324l0 mo279706measure3p2s80s(@NotNull InterfaceC3327m0 interfaceC3327m0, @NotNull InterfaceC3318j0 interfaceC3318j0, long j14) {
        AbstractC3298c1 abstractC3298c1Mo14089Y0 = interfaceC3318j0.mo14089Y0(j14);
        return InterfaceC3327m0.m14130T0(interfaceC3327m0, abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), null, new b(abstractC3298c1Mo14089Y0, this, C21068n.m61976a(abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String())), 4, null);
    }

    @Override // androidx.compose.p019ui.Modifier.AbstractC3066a
    public void onAttach() {
        super.onAttach();
        m14182n1(C1818i0.m6417a(), this.state);
        this.state.m6453v((C1822k0) mo14181a(C1818i0.m6417a()));
        m6397U1(C59269h.m185268j(this).mo12871a());
        this.state.m6452u(new c());
    }

    @Override // androidx.compose.p019ui.Modifier.AbstractC3066a
    public void onDetach() {
        super.onDetach();
        m6397U1(null);
        this.state.m6453v(null);
        this.state.m6452u(d.f8804d);
    }

    @Override // androidx.compose.p019ui.Modifier.AbstractC3066a
    public void onReset() {
        super.onReset();
        C28691c c28691c = this.layer;
        if (c28691c != null) {
            C59269h.m185268j(this).mo12872b(c28691c);
        }
        m6397U1(C59269h.m185268j(this).mo12871a());
    }
}

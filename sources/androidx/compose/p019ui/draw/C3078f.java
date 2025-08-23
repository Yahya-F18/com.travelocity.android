package androidx.compose.p019ui.draw;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.InterfaceC3241x0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p226f1.InterfaceC26241c;
import p396l2.C42770s;
import p396l2.EnumC42771t;
import p396l2.InterfaceC42755d;
import p461o1.C56809a;
import p501p1.C59269h;
import p501p1.C59292p;
import p501p1.C59293p0;
import p501p1.C59301t0;
import p501p1.InterfaceC59299s0;

/* compiled from: DrawModifier.kt */
@Metadata(m122959d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B(\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\b\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0011\u0010\u000fJ\u000f\u0010\u0012\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0012\u0010\u000fJ\u0013\u0010\u0014\u001a\u00020\r*\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001e\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0018\u0010\"\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!RL\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\b\t2\u0017\u0010#\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\b\t8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u0014\u0010-\u001a\u00020*8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,R\u0014\u00101\u001a\u00020.8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b/\u00100R\u001a\u00104\u001a\u0002028VX\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0019\u00103R\u0011\u00108\u001a\u0002058F¢\u0006\u0006\u001a\u0004\b6\u00107\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u00069"}, m122960d2 = {"Landroidx/compose/ui/draw/f;", "Landroidx/compose/ui/Modifier$a;", "Landroidx/compose/ui/draw/e;", "Lp1/s0;", "Landroidx/compose/ui/draw/d;", "Landroidx/compose/ui/draw/g;", "cacheDrawScope", "Lkotlin/Function1;", "Landroidx/compose/ui/draw/k;", "Lkotlin/ExtensionFunctionType;", "block", "<init>", "(Landroidx/compose/ui/draw/g;Lkotlin/jvm/functions/Function1;)V", "", "onDetach", "()V", "onMeasureResultChanged", "P0", "c1", "Lf1/c;", "draw", "(Lf1/c;)V", "contentDrawScope", "J1", "(Lf1/c;)Landroidx/compose/ui/draw/k;", "d", "Landroidx/compose/ui/draw/g;", "", "e", "Z", "isCacheValid", "Landroidx/compose/ui/draw/r;", PhoneLaunchActivity.TAG, "Landroidx/compose/ui/draw/r;", "cachedGraphicsContext", "value", "g", "Lkotlin/jvm/functions/Function1;", "H1", "()Lkotlin/jvm/functions/Function1;", "K1", "(Lkotlin/jvm/functions/Function1;)V", "Ll2/d;", "getDensity", "()Ll2/d;", "density", "Ll2/t;", "getLayoutDirection", "()Ll2/t;", "layoutDirection", "Ld1/m;", "()J", "size", "Landroidx/compose/ui/graphics/x0;", "I1", "()Landroidx/compose/ui/graphics/x0;", "graphicsContext", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.ui.draw.f */
/* loaded from: classes.dex */
public final class C3078f extends Modifier.AbstractC3066a implements InterfaceC3077e, InterfaceC59299s0, InterfaceC3076d {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C3079g cacheDrawScope;

    /* renamed from: e, reason: from kotlin metadata */
    public boolean isCacheValid;

    /* renamed from: f, reason: from kotlin metadata */
    public C3090r cachedGraphicsContext;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public Function1<? super C3079g, C3083k> block;

    /* compiled from: DrawModifier.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/ui/graphics/x0;", "g", "()Landroidx/compose/ui/graphics/x0;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.draw.f$a */
    public static final class a extends Lambda implements Function0<InterfaceC3241x0> {
        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final InterfaceC3241x0 invoke() {
            return C3078f.this.m12832I1();
        }
    }

    /* compiled from: DrawModifier.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.draw.f$b */
    public static final class b extends Lambda implements Function0<Unit> {

        /* renamed from: e */
        public final /* synthetic */ C3079g f17896e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C3079g c3079g) {
            super(0);
            this.f17896e = c3079g;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            C3078f.this.m12831H1().invoke(this.f17896e);
        }
    }

    public C3078f(@NotNull C3079g c3079g, @NotNull Function1<? super C3079g, C3083k> function1) {
        this.cacheDrawScope = c3079g;
        this.block = function1;
        c3079g.m12842v(this);
        c3079g.m12838M(new a());
    }

    @NotNull
    /* renamed from: H1 */
    public final Function1<C3079g, C3083k> m12831H1() {
        return this.block;
    }

    @NotNull
    /* renamed from: I1 */
    public final InterfaceC3241x0 m12832I1() {
        C3090r c3090r = this.cachedGraphicsContext;
        if (c3090r == null) {
            c3090r = new C3090r();
            this.cachedGraphicsContext = c3090r;
        }
        if (c3090r.getGraphicsContext() == null) {
            c3090r.m12875e(C59269h.m185268j(this));
        }
        return c3090r;
    }

    /* renamed from: J1 */
    public final C3083k m12833J1(InterfaceC26241c contentDrawScope) {
        if (!this.isCacheValid) {
            C3079g c3079g = this.cacheDrawScope;
            c3079g.m12837L(null);
            c3079g.m12836G(contentDrawScope);
            C59301t0.m185447a(this, new b(c3079g));
            if (c3079g.getDrawResult() == null) {
                C56809a.m177184c("DrawResult not defined, did you forget to call onDraw?");
                throw new KotlinNothingValueException();
            }
            this.isCacheValid = true;
        }
        C3083k drawResult = this.cacheDrawScope.getDrawResult();
        Intrinsics.m123812g(drawResult);
        return drawResult;
    }

    /* renamed from: K1 */
    public final void m12834K1(@NotNull Function1<? super C3079g, C3083k> function1) {
        this.block = function1;
        mo12830c1();
    }

    @Override // p501p1.InterfaceC59299s0
    /* renamed from: P0 */
    public void mo6781P0() {
        mo12830c1();
    }

    @Override // androidx.compose.p019ui.draw.InterfaceC3077e
    /* renamed from: c1 */
    public void mo12830c1() {
        C3090r c3090r = this.cachedGraphicsContext;
        if (c3090r != null) {
            c3090r.m12874d();
        }
        this.isCacheValid = false;
        this.cacheDrawScope.m12837L(null);
        C59292p.m185386a(this);
    }

    @Override // androidx.compose.p019ui.draw.InterfaceC3076d
    /* renamed from: d */
    public long mo12829d() {
        return C42770s.m134855e(C59269h.m185266h(this, C59293p0.m185387a(128)).mo14052b());
    }

    @Override // p501p1.InterfaceC59290o
    public void draw(@NotNull InterfaceC26241c interfaceC26241c) {
        m12833J1(interfaceC26241c).m12850a().invoke(interfaceC26241c);
    }

    @Override // androidx.compose.p019ui.draw.InterfaceC3076d
    @NotNull
    public InterfaceC42755d getDensity() {
        return C59269h.m185267i(this);
    }

    @Override // androidx.compose.p019ui.draw.InterfaceC3076d
    @NotNull
    public EnumC42771t getLayoutDirection() {
        return C59269h.m185270l(this);
    }

    @Override // androidx.compose.p019ui.Modifier.AbstractC3066a
    public void onDetach() {
        super.onDetach();
        C3090r c3090r = this.cachedGraphicsContext;
        if (c3090r != null) {
            c3090r.m12874d();
        }
    }

    @Override // p501p1.InterfaceC59290o
    public void onMeasureResultChanged() {
        mo12830c1();
    }
}

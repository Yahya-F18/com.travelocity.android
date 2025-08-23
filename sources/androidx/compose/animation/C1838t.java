package androidx.compose.animation;

import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.graphics.InterfaceC3247z0;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3327m0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C76930n;
import kotlin.C76960v1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC76931n0;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import p396l2.C42754c;
import p396l2.C42765n;
import p396l2.C42769r;
import p396l2.C42770s;
import p396l2.EnumC42771t;

/* compiled from: EnterExitTransition.kt */
@Metadata(m122959d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b8\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u0001B\u009b\u0001\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u001e\u0010\b\u001a\u001a\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005R\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u001e\u0010\n\u001a\u001a\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005R\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u001e\u0010\u000b\u001a\u001a\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005R\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J \u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0006ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ \u0010\u001e\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0006ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001aJ&\u0010'\u001a\u00020$*\u00020\u001f2\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"H\u0016ø\u0001\u0000¢\u0006\u0004\b%\u0010&J \u0010(\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0006ø\u0001\u0000¢\u0006\u0004\b(\u0010\u001aR(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R:\u0010\b\u001a\u001a\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005R\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R:\u0010\n\u001a\u001a\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005R\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u00100\u001a\u0004\b6\u00102\"\u0004\b7\u00104R:\u0010\u000b\u001a\u001a\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005R\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u00100\u001a\u0004\b9\u00102\"\u0004\b:\u00104R\"\u0010\r\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\"\u0010\u000f\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR(\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\b\u0012\u0010I\"\u0004\bJ\u0010KR\"\u0010\u0014\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\u0016\u0010T\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\u001c\u0010W\u001a\u00020\u00068\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\bU\u0010VR*\u0010\\\u001a\u00020\"2\u0006\u0010X\u001a\u00020\"8\u0002@BX\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bY\u0010V\"\u0004\bZ\u0010[R$\u0010d\u001a\u0004\u0018\u00010]8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b^\u0010_\u001a\u0004\b`\u0010a\"\u0004\bb\u0010cR4\u0010m\u001a\u001f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060g0e¢\u0006\u0002\bh8\u0006¢\u0006\f\n\u0004\bi\u0010j\u001a\u0004\bk\u0010lR4\u0010p\u001a\u001f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0g0e¢\u0006\u0002\bh8\u0006¢\u0006\f\n\u0004\bn\u0010j\u001a\u0004\bo\u0010lR\u0013\u0010r\u001a\u0004\u0018\u00010]8F¢\u0006\u0006\u001a\u0004\bq\u0010a\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006s"}, m122960d2 = {"Landroidx/compose/animation/t;", "Landroidx/compose/animation/c0;", "Lv/v1;", "Landroidx/compose/animation/p;", "transition", "Lv/v1$a;", "Ll2/r;", "Lv/n;", "sizeAnimation", "Ll2/n;", "offsetAnimation", "slideAnimation", "Landroidx/compose/animation/u;", "enter", "Landroidx/compose/animation/w;", "exit", "Lkotlin/Function0;", "", "isEnabled", "Landroidx/compose/animation/b0;", "graphicsLayerBlock", "<init>", "(Lv/v1;Lv/v1$a;Lv/v1$a;Lv/v1$a;Landroidx/compose/animation/u;Landroidx/compose/animation/w;Lkotlin/jvm/functions/Function0;Landroidx/compose/animation/b0;)V", "targetState", "fullSize", "T1", "(Landroidx/compose/animation/p;J)J", "", "onAttach", "()V", "V1", "Landroidx/compose/ui/layout/m0;", "Landroidx/compose/ui/layout/j0;", "measurable", "Ll2/b;", "constraints", "Landroidx/compose/ui/layout/l0;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/m0;Landroidx/compose/ui/layout/j0;J)Landroidx/compose/ui/layout/l0;", "measure", "U1", "d", "Lv/v1;", "getTransition", "()Lv/v1;", "S1", "(Lv/v1;)V", "e", "Lv/v1$a;", "getSizeAnimation", "()Lv/v1$a;", "Q1", "(Lv/v1$a;)V", PhoneLaunchActivity.TAG, "getOffsetAnimation", "P1", "g", "getSlideAnimation", "R1", "h", "Landroidx/compose/animation/u;", "I1", "()Landroidx/compose/animation/u;", "L1", "(Landroidx/compose/animation/u;)V", "i", "Landroidx/compose/animation/w;", "J1", "()Landroidx/compose/animation/w;", "M1", "(Landroidx/compose/animation/w;)V", "j", "Lkotlin/jvm/functions/Function0;", "()Lkotlin/jvm/functions/Function0;", "K1", "(Lkotlin/jvm/functions/Function0;)V", "k", "Landroidx/compose/animation/b0;", "getGraphicsLayerBlock", "()Landroidx/compose/animation/b0;", "N1", "(Landroidx/compose/animation/b0;)V", "l", "Z", "lookaheadConstraintsAvailable", "m", "J", "lookaheadSize", "value", "n", "O1", "(J)V", "lookaheadConstraints", "Landroidx/compose/ui/c;", "o", "Landroidx/compose/ui/c;", "getCurrentAlignment", "()Landroidx/compose/ui/c;", "setCurrentAlignment", "(Landroidx/compose/ui/c;)V", "currentAlignment", "Lkotlin/Function1;", "Lv/v1$b;", "Lv/n0;", "Lkotlin/ExtensionFunctionType;", "p", "Lkotlin/jvm/functions/Function1;", "getSizeTransitionSpec", "()Lkotlin/jvm/functions/Function1;", "sizeTransitionSpec", "q", "getSlideSpec", "slideSpec", "H1", "alignment", "animation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.animation.t */
/* loaded from: classes.dex */
public final class C1838t extends AbstractC1805c0 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public C76960v1<EnumC1831p> transition;

    /* renamed from: e, reason: from kotlin metadata */
    public C76960v1<EnumC1831p>.a<C42769r, C76930n> sizeAnimation;

    /* renamed from: f, reason: from kotlin metadata */
    public C76960v1<EnumC1831p>.a<C42765n, C76930n> offsetAnimation;

    /* renamed from: g, reason: from kotlin metadata */
    public C76960v1<EnumC1831p>.a<C42765n, C76930n> slideAnimation;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public AbstractC1840u enter;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public AbstractC1844w exit;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public Function0<Boolean> isEnabled;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public InterfaceC1803b0 graphicsLayerBlock;

    /* renamed from: l, reason: from kotlin metadata */
    public boolean lookaheadConstraintsAvailable;

    /* renamed from: o, reason: from kotlin metadata */
    public InterfaceC3070c currentAlignment;

    /* renamed from: m, reason: from kotlin metadata */
    public long lookaheadSize = C1817i.m6415c();

    /* renamed from: n, reason: from kotlin metadata */
    public long lookaheadConstraints = C42754c.m134740b(0, 0, 0, 0, 15, null);

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final Function1<C76960v1.b<EnumC1831p>, InterfaceC76931n0<C42769r>> sizeTransitionSpec = new i();

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final Function1<C76960v1.b<EnumC1831p>, InterfaceC76931n0<C42765n>> slideSpec = new j();

    /* compiled from: EnterExitTransition.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.animation.t$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f8970a;

        static {
            int[] iArr = new int[EnumC1831p.values().length];
            try {
                iArr[EnumC1831p.Visible.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC1831p.PreEnter.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC1831p.PostExit.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f8970a = iArr;
        }
    }

    /* compiled from: EnterExitTransition.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.animation.t$b */
    public static final class b extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC3298c1 f8971d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(AbstractC3298c1 abstractC3298c1) {
            super(1);
            this.f8971d = abstractC3298c1;
        }

        /* renamed from: a */
        public final void m6592a(@NotNull AbstractC3298c1.a aVar) {
            AbstractC3298c1.a.m14004i(aVar, this.f8971d, 0, 0, 0.0f, 4, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
            m6592a(aVar);
            return Unit.f159932a;
        }
    }

    /* compiled from: EnterExitTransition.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.animation.t$c */
    public static final class c extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC3298c1 f8972d;

        /* renamed from: e */
        public final /* synthetic */ long f8973e;

        /* renamed from: f */
        public final /* synthetic */ long f8974f;

        /* renamed from: g */
        public final /* synthetic */ Function1<InterfaceC3247z0, Unit> f8975g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(AbstractC3298c1 abstractC3298c1, long j14, long j15, Function1<? super InterfaceC3247z0, Unit> function1) {
            super(1);
            this.f8972d = abstractC3298c1;
            this.f8973e = j14;
            this.f8974f = j15;
            this.f8975g = function1;
        }

        /* renamed from: a */
        public final void m6593a(@NotNull AbstractC3298c1.a aVar) {
            aVar.m14025v(this.f8972d, C42765n.m134810j(this.f8974f) + C42765n.m134810j(this.f8973e), C42765n.m134811k(this.f8974f) + C42765n.m134811k(this.f8973e), 0.0f, this.f8975g);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
            m6593a(aVar);
            return Unit.f159932a;
        }
    }

    /* compiled from: EnterExitTransition.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.animation.t$d */
    public static final class d extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC3298c1 f8976d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(AbstractC3298c1 abstractC3298c1) {
            super(1);
            this.f8976d = abstractC3298c1;
        }

        /* renamed from: a */
        public final void m6594a(@NotNull AbstractC3298c1.a aVar) {
            AbstractC3298c1.a.m14004i(aVar, this.f8976d, 0, 0, 0.0f, 4, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
            m6594a(aVar);
            return Unit.f159932a;
        }
    }

    /* compiled from: EnterExitTransition.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/animation/p;", "it", "Ll2/r;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/animation/p;)J"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.animation.t$e */
    public static final class e extends Lambda implements Function1<EnumC1831p, C42769r> {

        /* renamed from: e */
        public final /* synthetic */ long f8978e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(long j14) {
            super(1);
            this.f8978e = j14;
        }

        /* renamed from: a */
        public final long m6595a(@NotNull EnumC1831p enumC1831p) {
            return C1838t.this.m6589T1(enumC1831p, this.f8978e);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ C42769r invoke(EnumC1831p enumC1831p) {
            return C42769r.m134841b(m6595a(enumC1831p));
        }
    }

    /* compiled from: EnterExitTransition.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lv/v1$b;", "Landroidx/compose/animation/p;", "Lv/n0;", "Ll2/n;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lv/v1$b;)Lv/n0;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.animation.t$f */
    public static final class f extends Lambda implements Function1<C76960v1.b<EnumC1831p>, InterfaceC76931n0<C42765n>> {

        /* renamed from: d */
        public static final f f8979d = new f();

        public f() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC76931n0<C42765n> invoke(@NotNull C76960v1.b<EnumC1831p> bVar) {
            return C1836s.f8894c;
        }
    }

    /* compiled from: EnterExitTransition.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/animation/p;", "it", "Ll2/n;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/animation/p;)J"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.animation.t$g */
    public static final class g extends Lambda implements Function1<EnumC1831p, C42765n> {

        /* renamed from: e */
        public final /* synthetic */ long f8981e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(long j14) {
            super(1);
            this.f8981e = j14;
        }

        /* renamed from: a */
        public final long m6597a(@NotNull EnumC1831p enumC1831p) {
            return C1838t.this.m6591V1(enumC1831p, this.f8981e);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ C42765n invoke(EnumC1831p enumC1831p) {
            return C42765n.m134802b(m6597a(enumC1831p));
        }
    }

    /* compiled from: EnterExitTransition.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/animation/p;", "it", "Ll2/n;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/animation/p;)J"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.animation.t$h */
    public static final class h extends Lambda implements Function1<EnumC1831p, C42765n> {

        /* renamed from: e */
        public final /* synthetic */ long f8983e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(long j14) {
            super(1);
            this.f8983e = j14;
        }

        /* renamed from: a */
        public final long m6598a(@NotNull EnumC1831p enumC1831p) {
            return C1838t.this.m6590U1(enumC1831p, this.f8983e);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ C42765n invoke(EnumC1831p enumC1831p) {
            return C42765n.m134802b(m6598a(enumC1831p));
        }
    }

    /* compiled from: EnterExitTransition.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lv/v1$b;", "Landroidx/compose/animation/p;", "Lv/n0;", "Ll2/r;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lv/v1$b;)Lv/n0;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.animation.t$i */
    public static final class i extends Lambda implements Function1<C76960v1.b<EnumC1831p>, InterfaceC76931n0<C42769r>> {
        public i() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC76931n0<C42769r> invoke(@NotNull C76960v1.b<EnumC1831p> bVar) {
            EnumC1831p enumC1831p = EnumC1831p.PreEnter;
            EnumC1831p enumC1831p2 = EnumC1831p.Visible;
            InterfaceC76931n0<C42769r> interfaceC76931n0M6455b = null;
            if (bVar.m241227a(enumC1831p, enumC1831p2)) {
                ChangeSize changeSize = C1838t.this.getEnter().getData().getChangeSize();
                if (changeSize != null) {
                    interfaceC76931n0M6455b = changeSize.m6455b();
                }
            } else if (bVar.m241227a(enumC1831p2, EnumC1831p.PostExit)) {
                ChangeSize changeSize2 = C1838t.this.getExit().getData().getChangeSize();
                if (changeSize2 != null) {
                    interfaceC76931n0M6455b = changeSize2.m6455b();
                }
            } else {
                interfaceC76931n0M6455b = C1836s.f8895d;
            }
            return interfaceC76931n0M6455b == null ? C1836s.f8895d : interfaceC76931n0M6455b;
        }
    }

    /* compiled from: EnterExitTransition.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lv/v1$b;", "Landroidx/compose/animation/p;", "Lv/n0;", "Ll2/n;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lv/v1$b;)Lv/n0;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.animation.t$j */
    public static final class j extends Lambda implements Function1<C76960v1.b<EnumC1831p>, InterfaceC76931n0<C42765n>> {
        public j() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC76931n0<C42765n> invoke(@NotNull C76960v1.b<EnumC1831p> bVar) {
            InterfaceC76931n0<C42765n> interfaceC76931n0M6617a;
            InterfaceC76931n0<C42765n> interfaceC76931n0M6617a2;
            EnumC1831p enumC1831p = EnumC1831p.PreEnter;
            EnumC1831p enumC1831p2 = EnumC1831p.Visible;
            if (bVar.m241227a(enumC1831p, enumC1831p2)) {
                Slide slide = C1838t.this.getEnter().getData().getSlide();
                return (slide == null || (interfaceC76931n0M6617a2 = slide.m6617a()) == null) ? C1836s.f8894c : interfaceC76931n0M6617a2;
            }
            if (!bVar.m241227a(enumC1831p2, EnumC1831p.PostExit)) {
                return C1836s.f8894c;
            }
            Slide slide2 = C1838t.this.getExit().getData().getSlide();
            return (slide2 == null || (interfaceC76931n0M6617a = slide2.m6617a()) == null) ? C1836s.f8894c : interfaceC76931n0M6617a;
        }
    }

    public C1838t(@NotNull C76960v1<EnumC1831p> c76960v1, C76960v1<EnumC1831p>.a<C42769r, C76930n> aVar, C76960v1<EnumC1831p>.a<C42765n, C76930n> aVar2, C76960v1<EnumC1831p>.a<C42765n, C76930n> aVar3, @NotNull AbstractC1840u abstractC1840u, @NotNull AbstractC1844w abstractC1844w, @NotNull Function0<Boolean> function0, @NotNull InterfaceC1803b0 interfaceC1803b0) {
        this.transition = c76960v1;
        this.sizeAnimation = aVar;
        this.offsetAnimation = aVar2;
        this.slideAnimation = aVar3;
        this.enter = abstractC1840u;
        this.exit = abstractC1844w;
        this.isEnabled = function0;
        this.graphicsLayerBlock = interfaceC1803b0;
    }

    /* renamed from: H1 */
    public final InterfaceC3070c m6577H1() {
        InterfaceC3070c alignment;
        InterfaceC3070c alignment2;
        if (this.transition.m241203m().m241227a(EnumC1831p.PreEnter, EnumC1831p.Visible)) {
            ChangeSize changeSize = this.enter.getData().getChangeSize();
            if (changeSize != null && (alignment2 = changeSize.getAlignment()) != null) {
                return alignment2;
            }
            ChangeSize changeSize2 = this.exit.getData().getChangeSize();
            if (changeSize2 != null) {
                return changeSize2.getAlignment();
            }
            return null;
        }
        ChangeSize changeSize3 = this.exit.getData().getChangeSize();
        if (changeSize3 != null && (alignment = changeSize3.getAlignment()) != null) {
            return alignment;
        }
        ChangeSize changeSize4 = this.enter.getData().getChangeSize();
        if (changeSize4 != null) {
            return changeSize4.getAlignment();
        }
        return null;
    }

    @NotNull
    /* renamed from: I1, reason: from getter */
    public final AbstractC1840u getEnter() {
        return this.enter;
    }

    @NotNull
    /* renamed from: J1, reason: from getter */
    public final AbstractC1844w getExit() {
        return this.exit;
    }

    /* renamed from: K1 */
    public final void m6580K1(@NotNull Function0<Boolean> function0) {
        this.isEnabled = function0;
    }

    /* renamed from: L1 */
    public final void m6581L1(@NotNull AbstractC1840u abstractC1840u) {
        this.enter = abstractC1840u;
    }

    /* renamed from: M1 */
    public final void m6582M1(@NotNull AbstractC1844w abstractC1844w) {
        this.exit = abstractC1844w;
    }

    /* renamed from: N1 */
    public final void m6583N1(@NotNull InterfaceC1803b0 interfaceC1803b0) {
        this.graphicsLayerBlock = interfaceC1803b0;
    }

    /* renamed from: O1 */
    public final void m6584O1(long j14) {
        this.lookaheadConstraintsAvailable = true;
        this.lookaheadConstraints = j14;
    }

    /* renamed from: P1 */
    public final void m6585P1(C76960v1<EnumC1831p>.a<C42765n, C76930n> aVar) {
        this.offsetAnimation = aVar;
    }

    /* renamed from: Q1 */
    public final void m6586Q1(C76960v1<EnumC1831p>.a<C42769r, C76930n> aVar) {
        this.sizeAnimation = aVar;
    }

    /* renamed from: R1 */
    public final void m6587R1(C76960v1<EnumC1831p>.a<C42765n, C76930n> aVar) {
        this.slideAnimation = aVar;
    }

    /* renamed from: S1 */
    public final void m6588S1(@NotNull C76960v1<EnumC1831p> c76960v1) {
        this.transition = c76960v1;
    }

    /* renamed from: T1 */
    public final long m6589T1(@NotNull EnumC1831p targetState, long fullSize) {
        Function1<C42769r, C42769r> function1M6457d;
        Function1<C42769r, C42769r> function1M6457d2;
        int i14 = a.f8970a[targetState.ordinal()];
        if (i14 != 1) {
            if (i14 == 2) {
                ChangeSize changeSize = this.enter.getData().getChangeSize();
                if (changeSize != null && (function1M6457d = changeSize.m6457d()) != null) {
                    return function1M6457d.invoke(C42769r.m134841b(fullSize)).getPackedValue();
                }
            } else {
                if (i14 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                ChangeSize changeSize2 = this.exit.getData().getChangeSize();
                if (changeSize2 != null && (function1M6457d2 = changeSize2.m6457d()) != null) {
                    return function1M6457d2.invoke(C42769r.m134841b(fullSize)).getPackedValue();
                }
            }
        }
        return fullSize;
    }

    /* renamed from: U1 */
    public final long m6590U1(@NotNull EnumC1831p targetState, long fullSize) {
        Function1<C42769r, C42765n> function1M6618b;
        Function1<C42769r, C42765n> function1M6618b2;
        Slide slide = this.enter.getData().getSlide();
        long jM134818a = (slide == null || (function1M6618b2 = slide.m6618b()) == null) ? C42765n.INSTANCE.m134818a() : function1M6618b2.invoke(C42769r.m134841b(fullSize)).getPackedValue();
        Slide slide2 = this.exit.getData().getSlide();
        long jM134818a2 = (slide2 == null || (function1M6618b = slide2.m6618b()) == null) ? C42765n.INSTANCE.m134818a() : function1M6618b.invoke(C42769r.m134841b(fullSize)).getPackedValue();
        int i14 = a.f8970a[targetState.ordinal()];
        if (i14 == 1) {
            return C42765n.INSTANCE.m134818a();
        }
        if (i14 == 2) {
            return jM134818a;
        }
        if (i14 == 3) {
            return jM134818a2;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: V1 */
    public final long m6591V1(@NotNull EnumC1831p targetState, long fullSize) {
        if (this.currentAlignment == null) {
            return C42765n.INSTANCE.m134818a();
        }
        if (m6577H1() == null) {
            return C42765n.INSTANCE.m134818a();
        }
        if (Intrinsics.m123810e(this.currentAlignment, m6577H1())) {
            return C42765n.INSTANCE.m134818a();
        }
        int i14 = a.f8970a[targetState.ordinal()];
        if (i14 == 1) {
            return C42765n.INSTANCE.m134818a();
        }
        if (i14 == 2) {
            return C42765n.INSTANCE.m134818a();
        }
        if (i14 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        ChangeSize changeSize = this.exit.getData().getChangeSize();
        if (changeSize == null) {
            return C42765n.INSTANCE.m134818a();
        }
        long packedValue = changeSize.m6457d().invoke(C42769r.m134841b(fullSize)).getPackedValue();
        InterfaceC3070c interfaceC3070cM6577H1 = m6577H1();
        Intrinsics.m123812g(interfaceC3070cM6577H1);
        EnumC42771t enumC42771t = EnumC42771t.Ltr;
        long jMo12797a = interfaceC3070cM6577H1.mo12797a(fullSize, packedValue, enumC42771t);
        InterfaceC3070c interfaceC3070c = this.currentAlignment;
        Intrinsics.m123812g(interfaceC3070c);
        return C42765n.m134813m(jMo12797a, interfaceC3070c.mo12797a(fullSize, packedValue, enumC42771t));
    }

    @Override // p501p1.InterfaceC59308x
    @NotNull
    /* renamed from: measure-3p2s80s */
    public InterfaceC3324l0 mo279706measure3p2s80s(@NotNull InterfaceC3327m0 interfaceC3327m0, @NotNull InterfaceC3318j0 interfaceC3318j0, long j14) {
        InterfaceC53426d3<C42765n> interfaceC53426d3M241217a;
        InterfaceC53426d3<C42765n> interfaceC53426d3M241217a2;
        if (this.transition.m241198h() == this.transition.m241205o()) {
            this.currentAlignment = null;
        } else if (this.currentAlignment == null) {
            InterfaceC3070c interfaceC3070cM6577H1 = m6577H1();
            if (interfaceC3070cM6577H1 == null) {
                interfaceC3070cM6577H1 = InterfaceC3070c.INSTANCE.m12812o();
            }
            this.currentAlignment = interfaceC3070cM6577H1;
        }
        if (interfaceC3327m0.mo8220N0()) {
            AbstractC3298c1 abstractC3298c1Mo14089Y0 = interfaceC3318j0.mo14089Y0(j14);
            long jM134851a = C42770s.m134851a(abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String());
            this.lookaheadSize = jM134851a;
            m6584O1(j14);
            return InterfaceC3327m0.m14130T0(interfaceC3327m0, C42769r.m134846g(jM134851a), C42769r.m134845f(jM134851a), null, new b(abstractC3298c1Mo14089Y0), 4, null);
        }
        if (!this.isEnabled.invoke().booleanValue()) {
            AbstractC3298c1 abstractC3298c1Mo14089Y02 = interfaceC3318j0.mo14089Y0(j14);
            return InterfaceC3327m0.m14130T0(interfaceC3327m0, abstractC3298c1Mo14089Y02.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), abstractC3298c1Mo14089Y02.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), null, new d(abstractC3298c1Mo14089Y02), 4, null);
        }
        Function1<InterfaceC3247z0, Unit> function1Init = this.graphicsLayerBlock.init();
        AbstractC3298c1 abstractC3298c1Mo14089Y03 = interfaceC3318j0.mo14089Y0(j14);
        long jM134851a2 = C42770s.m134851a(abstractC3298c1Mo14089Y03.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), abstractC3298c1Mo14089Y03.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String());
        long j15 = C1817i.m6416d(this.lookaheadSize) ? this.lookaheadSize : jM134851a2;
        C76960v1<EnumC1831p>.a<C42769r, C76930n> aVar = this.sizeAnimation;
        InterfaceC53426d3<C42769r> interfaceC53426d3M241217a3 = aVar != null ? aVar.m241217a(this.sizeTransitionSpec, new e(j15)) : null;
        if (interfaceC53426d3M241217a3 != null) {
            jM134851a2 = interfaceC53426d3M241217a3.getValue().getPackedValue();
        }
        long jM134744f = C42754c.m134744f(j14, jM134851a2);
        C76960v1<EnumC1831p>.a<C42765n, C76930n> aVar2 = this.offsetAnimation;
        long jM134818a = (aVar2 == null || (interfaceC53426d3M241217a2 = aVar2.m241217a(f.f8979d, new g(j15))) == null) ? C42765n.INSTANCE.m134818a() : interfaceC53426d3M241217a2.getValue().getPackedValue();
        C76960v1<EnumC1831p>.a<C42765n, C76930n> aVar3 = this.slideAnimation;
        long jM134818a2 = (aVar3 == null || (interfaceC53426d3M241217a = aVar3.m241217a(this.slideSpec, new h(j15))) == null) ? C42765n.INSTANCE.m134818a() : interfaceC53426d3M241217a.getValue().getPackedValue();
        InterfaceC3070c interfaceC3070c = this.currentAlignment;
        return InterfaceC3327m0.m14130T0(interfaceC3327m0, C42769r.m134846g(jM134744f), C42769r.m134845f(jM134744f), null, new c(abstractC3298c1Mo14089Y03, C42765n.m134814n(interfaceC3070c != null ? interfaceC3070c.mo12797a(j15, jM134744f, EnumC42771t.Ltr) : C42765n.INSTANCE.m134818a(), jM134818a2), jM134818a, function1Init), 4, null);
    }

    @Override // androidx.compose.p019ui.Modifier.AbstractC3066a
    public void onAttach() {
        super.onAttach();
        this.lookaheadConstraintsAvailable = false;
        this.lookaheadSize = C1817i.m6415c();
    }
}

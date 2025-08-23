package androidx.compose.animation;

import androidx.collection.C1768n0;
import androidx.collection.C1788x0;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3327m0;
import androidx.compose.p019ui.layout.ParentDataModifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C53493s2;
import kotlin.C53513x2;
import kotlin.C76885b2;
import kotlin.C76914j;
import kotlin.C76930n;
import kotlin.C76960v1;
import kotlin.C76963w1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC76931n0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42769r;
import p396l2.C42770s;
import p396l2.EnumC42771t;
import p396l2.InterfaceC42755d;

/* compiled from: AnimatedContent.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0002<=B'\b\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001e\u0010\u000e\u001a\u00020\u000b*\u00020\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0096\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000bH\u0001¢\u0006\u0004\b\u0012\u0010\u0013R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\"\u0010\u0006\u001a\u00020\u00058\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010\b\u001a\u00020\u00078\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R1\u0010+\u001a\u00020#2\u0006\u0010$\u001a\u00020#8@@@X\u0080\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R,\u00101\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0-0,8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0012\u0010.\u001a\u0004\b/\u00100R*\u00108\u001a\n\u0012\u0004\u0012\u00020#\u0018\u00010-8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u0014\u0010:\u001a\u00028\u00008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b%\u00109R\u0014\u0010;\u001a\u00028\u00008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u00109\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006@²\u0006\u0014\u0010?\u001a\u00020>\"\u0004\b\u0000\u0010\u00018\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/animation/AnimatedContentTransitionScopeImpl;", "S", "Landroidx/compose/animation/e;", "Lv/v1;", "transition", "Landroidx/compose/ui/c;", "contentAlignment", "Ll2/t;", "layoutDirection", "<init>", "(Lv/v1;Landroidx/compose/ui/c;Ll2/t;)V", "Landroidx/compose/animation/n;", "Landroidx/compose/animation/t0;", "sizeTransform", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/animation/n;Landroidx/compose/animation/t0;)Landroidx/compose/animation/n;", "contentTransform", "Landroidx/compose/ui/Modifier;", "e", "(Landroidx/compose/animation/n;Landroidx/compose/runtime/a;I)Landroidx/compose/ui/Modifier;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lv/v1;", "getTransition$animation_release", "()Lv/v1;", "b", "Landroidx/compose/ui/c;", "h", "()Landroidx/compose/ui/c;", "k", "(Landroidx/compose/ui/c;)V", "Ll2/t;", "getLayoutDirection$animation_release", "()Ll2/t;", "l", "(Ll2/t;)V", "Ll2/r;", "<set-?>", "d", "Ln0/i1;", "getMeasuredSize-YbymL2g$animation_release", "()J", "m", "(J)V", "measuredSize", "Landroidx/collection/n0;", "Ln0/d3;", "Landroidx/collection/n0;", "i", "()Landroidx/collection/n0;", "targetSizeMap", PhoneLaunchActivity.TAG, "Ln0/d3;", "getAnimatedSize$animation_release", "()Ln0/d3;", "j", "(Ln0/d3;)V", "animatedSize", "()Ljava/lang/Object;", "initialState", "targetState", "ChildData", "SizeModifier", "", "shouldAnimateSize", "animation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes.dex */
public final class AnimatedContentTransitionScopeImpl<S> implements InterfaceC1809e<S> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C76960v1<S> transition;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public InterfaceC3070c contentAlignment;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public EnumC42771t layoutDirection;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 measuredSize = C53513x2.m167685f(C42769r.m134841b(C42769r.INSTANCE.m134850a()), null, 2, null);

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final C1768n0<S, InterfaceC53426d3<C42769r>> targetSizeMap = C1788x0.m6277d();

    /* renamed from: f, reason: from kotlin metadata */
    public InterfaceC53426d3<C42769r> animatedSize;

    /* compiled from: AnimatedContent.kt */
    @Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0082\u0004\u0018\u00002\u00020\u0001B5\u0012\u001c\u0010\u0006\u001a\u0018\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002R\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u000e\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\u0014\u001a\u00020\u0011*\u00020\f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013R-\u0010\u0006\u001a\u0018\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002R\b\u0012\u0004\u0012\u00028\u00000\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00078\u0006¢\u0006\f\n\u0004\b\t\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001b"}, m122960d2 = {"Landroidx/compose/animation/AnimatedContentTransitionScopeImpl$SizeModifier;", "Landroidx/compose/animation/LayoutModifierWithPassThroughIntrinsics;", "Lv/v1$a;", "Ll2/r;", "Lv/n;", "Lv/v1;", "sizeAnimation", "Ln0/d3;", "Landroidx/compose/animation/t0;", "sizeTransform", "<init>", "(Landroidx/compose/animation/AnimatedContentTransitionScopeImpl;Lv/v1$a;Ln0/d3;)V", "Landroidx/compose/ui/layout/m0;", "Landroidx/compose/ui/layout/j0;", "measurable", "Ll2/b;", "constraints", "Landroidx/compose/ui/layout/l0;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/m0;Landroidx/compose/ui/layout/j0;J)Landroidx/compose/ui/layout/l0;", "measure", "Lv/v1$a;", "getSizeAnimation", "()Lv/v1$a;", "Ln0/d3;", "getSizeTransform", "()Ln0/d3;", "animation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    public final class SizeModifier extends LayoutModifierWithPassThroughIntrinsics {

        @NotNull
        private final C76960v1<S>.a<C42769r, C76930n> sizeAnimation;

        @NotNull
        private final InterfaceC53426d3<InterfaceC1839t0> sizeTransform;

        /* compiled from: AnimatedContent.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"S", "Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.animation.AnimatedContentTransitionScopeImpl$SizeModifier$a */
        public static final class C1794a extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

            /* renamed from: d */
            public final /* synthetic */ AnimatedContentTransitionScopeImpl<S> f8648d;

            /* renamed from: e */
            public final /* synthetic */ AbstractC3298c1 f8649e;

            /* renamed from: f */
            public final /* synthetic */ long f8650f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1794a(AnimatedContentTransitionScopeImpl<S> animatedContentTransitionScopeImpl, AbstractC3298c1 abstractC3298c1, long j14) {
                super(1);
                this.f8648d = animatedContentTransitionScopeImpl;
                this.f8649e = abstractC3298c1;
                this.f8650f = j14;
            }

            /* renamed from: a */
            public final void m6324a(@NotNull AbstractC3298c1.a aVar) {
                AbstractC3298c1.a.m14005k(aVar, this.f8649e, this.f8648d.getContentAlignment().mo12797a(C42770s.m134851a(this.f8649e.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), this.f8649e.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String()), this.f8650f, EnumC42771t.Ltr), 0.0f, 2, null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
                m6324a(aVar);
                return Unit.f159932a;
            }
        }

        /* compiled from: AnimatedContent.kt */
        @Metadata(m122959d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"S", "Lv/v1$b;", "Lv/n0;", "Ll2/r;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lv/v1$b;)Lv/n0;"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.animation.AnimatedContentTransitionScopeImpl$SizeModifier$b */
        public static final class C1795b extends Lambda implements Function1<C76960v1.b<S>, InterfaceC76931n0<C42769r>> {

            /* renamed from: d */
            public final /* synthetic */ AnimatedContentTransitionScopeImpl<S> f8651d;

            /* renamed from: e */
            public final /* synthetic */ AnimatedContentTransitionScopeImpl<S>.SizeModifier f8652e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1795b(AnimatedContentTransitionScopeImpl<S> animatedContentTransitionScopeImpl, AnimatedContentTransitionScopeImpl<S>.SizeModifier sizeModifier) {
                super(1);
                this.f8651d = animatedContentTransitionScopeImpl;
                this.f8652e = sizeModifier;
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final InterfaceC76931n0<C42769r> invoke(@NotNull C76960v1.b<S> bVar) {
                InterfaceC76931n0<C42769r> interfaceC76931n0Mo6602b;
                InterfaceC53426d3<C42769r> interfaceC53426d3M6268c = this.f8651d.m6319i().m6268c(bVar.mo6316d());
                long packedValue = interfaceC53426d3M6268c != null ? interfaceC53426d3M6268c.getValue().getPackedValue() : C42769r.INSTANCE.m134850a();
                InterfaceC53426d3<C42769r> interfaceC53426d3M6268c2 = this.f8651d.m6319i().m6268c(bVar.mo6314b());
                long packedValue2 = interfaceC53426d3M6268c2 != null ? interfaceC53426d3M6268c2.getValue().getPackedValue() : C42769r.INSTANCE.m134850a();
                InterfaceC1839t0 value = this.f8652e.getSizeTransform().getValue();
                return (value == null || (interfaceC76931n0Mo6602b = value.mo6602b(packedValue, packedValue2)) == null) ? C76914j.m240972l(0.0f, 0.0f, null, 7, null) : interfaceC76931n0Mo6602b;
            }
        }

        /* compiled from: AnimatedContent.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"S", "it", "Ll2/r;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Object;)J"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.animation.AnimatedContentTransitionScopeImpl$SizeModifier$c */
        public static final class C1796c extends Lambda implements Function1<S, C42769r> {

            /* renamed from: d */
            public final /* synthetic */ AnimatedContentTransitionScopeImpl<S> f8653d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1796c(AnimatedContentTransitionScopeImpl<S> animatedContentTransitionScopeImpl) {
                super(1);
                this.f8653d = animatedContentTransitionScopeImpl;
            }

            /* renamed from: a */
            public final long m6326a(S s14) {
                InterfaceC53426d3<C42769r> interfaceC53426d3M6268c = this.f8653d.m6319i().m6268c(s14);
                return interfaceC53426d3M6268c != null ? interfaceC53426d3M6268c.getValue().getPackedValue() : C42769r.INSTANCE.m134850a();
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ C42769r invoke(Object obj) {
                return C42769r.m134841b(m6326a(obj));
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public SizeModifier(@NotNull C76960v1<S>.a<C42769r, C76930n> aVar, @NotNull InterfaceC53426d3<? extends InterfaceC1839t0> interfaceC53426d3) {
            this.sizeAnimation = aVar;
            this.sizeTransform = interfaceC53426d3;
        }

        @NotNull
        public final C76960v1<S>.a<C42769r, C76930n> getSizeAnimation() {
            return this.sizeAnimation;
        }

        @NotNull
        public final InterfaceC53426d3<InterfaceC1839t0> getSizeTransform() {
            return this.sizeTransform;
        }

        @Override // androidx.compose.p019ui.layout.LayoutModifier
        @NotNull
        /* renamed from: measure-3p2s80s, reason: not valid java name */
        public InterfaceC3324l0 mo279705measure3p2s80s(@NotNull InterfaceC3327m0 interfaceC3327m0, @NotNull InterfaceC3318j0 interfaceC3318j0, long j14) {
            AbstractC3298c1 abstractC3298c1Mo14089Y0 = interfaceC3318j0.mo14089Y0(j14);
            InterfaceC53426d3<C42769r> interfaceC53426d3M241217a = this.sizeAnimation.m241217a(new C1795b(AnimatedContentTransitionScopeImpl.this, this), new C1796c(AnimatedContentTransitionScopeImpl.this));
            AnimatedContentTransitionScopeImpl.this.m6320j(interfaceC53426d3M241217a);
            long jM134851a = interfaceC3327m0.mo8220N0() ? C42770s.m134851a(abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String()) : interfaceC53426d3M241217a.getValue().getPackedValue();
            return InterfaceC3327m0.m14130T0(interfaceC3327m0, C42769r.m134846g(jM134851a), C42769r.m134845f(jM134851a), null, new C1794a(AnimatedContentTransitionScopeImpl.this, abstractC3298c1Mo14089Y0, jM134851a), 4, null);
        }

        @Override // androidx.compose.animation.LayoutModifierWithPassThroughIntrinsics, androidx.compose.p019ui.layout.LayoutModifier, androidx.compose.ui.Modifier.Element, androidx.compose.p019ui.Modifier
        @NotNull
        public /* bridge */ /* synthetic */ Modifier then(@NotNull Modifier modifier) {
            return super.then(modifier);
        }
    }

    public AnimatedContentTransitionScopeImpl(@NotNull C76960v1<S> c76960v1, @NotNull InterfaceC3070c interfaceC3070c, @NotNull EnumC42771t enumC42771t) {
        this.transition = c76960v1;
        this.contentAlignment = interfaceC3070c;
        this.layoutDirection = enumC42771t;
    }

    /* renamed from: f */
    public static final boolean m6312f(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: g */
    public static final void m6313g(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    @Override // kotlin.C76960v1.b
    /* renamed from: b */
    public S mo6314b() {
        return this.transition.m241203m().mo6314b();
    }

    @Override // androidx.compose.animation.InterfaceC1809e
    @NotNull
    /* renamed from: c */
    public C1827n mo6315c(@NotNull C1827n c1827n, InterfaceC1839t0 interfaceC1839t0) {
        c1827n.m6468e(interfaceC1839t0);
        return c1827n;
    }

    @Override // kotlin.C76960v1.b
    /* renamed from: d */
    public S mo6316d() {
        return this.transition.m241203m().mo6316d();
    }

    @NotNull
    /* renamed from: e */
    public final Modifier m6317e(@NotNull C1827n c1827n, InterfaceC3048a interfaceC3048a, int i14) {
        Modifier modifier;
        if (C3049b.m12463J()) {
            C3049b.m12472S(93755870, i14, -1, "androidx.compose.animation.AnimatedContentTransitionScopeImpl.createSizeAnimationModifier (AnimatedContent.kt:573)");
        }
        boolean zMo12268t = interfaceC3048a.mo12268t(this);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
        InterfaceC53426d3 interfaceC53426d3M167631r = C53493s2.m167631r(c1827n.getSizeTransform(), interfaceC3048a, 0);
        if (Intrinsics.m123810e(this.transition.m241198h(), this.transition.m241205o())) {
            m6313g(interfaceC53449i1, false);
        } else if (interfaceC53426d3M167631r.getValue() != null) {
            m6313g(interfaceC53449i1, true);
        }
        if (m6312f(interfaceC53449i1)) {
            interfaceC3048a.mo12271u(249037309);
            C76960v1.a aVarM241258c = C76963w1.m241258c(this.transition, C76885b2.m240867j(C42769r.INSTANCE), null, interfaceC3048a, 0, 2);
            boolean zMo12268t2 = interfaceC3048a.mo12268t(aVarM241258c);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                InterfaceC1839t0 interfaceC1839t0 = (InterfaceC1839t0) interfaceC53426d3M167631r.getValue();
                objMo12199O2 = ((interfaceC1839t0 == null || interfaceC1839t0.getClip()) ? C3080h.m12844b(Modifier.INSTANCE) : Modifier.INSTANCE).then(new SizeModifier(aVarM241258c, interfaceC53426d3M167631r));
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            modifier = (Modifier) objMo12199O2;
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(249353726);
            interfaceC3048a.mo12262r();
            this.animatedSize = null;
            modifier = Modifier.INSTANCE;
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return modifier;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public InterfaceC3070c getContentAlignment() {
        return this.contentAlignment;
    }

    @NotNull
    /* renamed from: i */
    public final C1768n0<S, InterfaceC53426d3<C42769r>> m6319i() {
        return this.targetSizeMap;
    }

    /* renamed from: j */
    public final void m6320j(InterfaceC53426d3<C42769r> interfaceC53426d3) {
        this.animatedSize = interfaceC53426d3;
    }

    /* renamed from: k */
    public void m6321k(@NotNull InterfaceC3070c interfaceC3070c) {
        this.contentAlignment = interfaceC3070c;
    }

    /* renamed from: l */
    public final void m6322l(@NotNull EnumC42771t enumC42771t) {
        this.layoutDirection = enumC42771t;
    }

    /* renamed from: m */
    public final void m6323m(long j14) {
        this.measuredSize.setValue(C42769r.m134841b(j14));
    }

    /* compiled from: AnimatedContent.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\u00020\u0007*\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\t\u0010\nR+\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00028F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u0003\u0010\u000e\"\u0004\b\u000f\u0010\u0005¨\u0006\u0010"}, m122960d2 = {"Landroidx/compose/animation/AnimatedContentTransitionScopeImpl$ChildData;", "Landroidx/compose/ui/layout/ParentDataModifier;", "", "isTarget", "<init>", "(Z)V", "Ll2/d;", "", "parentData", "modifyParentData", "(Ll2/d;Ljava/lang/Object;)Ljava/lang/Object;", "<set-?>", "isTarget$delegate", "Ln0/i1;", "()Z", "setTarget", "animation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    public static final class ChildData implements ParentDataModifier {
        public static final int $stable = 0;

        /* renamed from: isTarget$delegate, reason: from kotlin metadata */
        @NotNull
        private final InterfaceC53449i1 isTarget;

        public ChildData(boolean z14) {
            this.isTarget = C53513x2.m167685f(Boolean.valueOf(z14), null, 2, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final boolean isTarget() {
            return ((Boolean) this.isTarget.getValue()).booleanValue();
        }

        public final void setTarget(boolean z14) {
            this.isTarget.setValue(Boolean.valueOf(z14));
        }

        @Override // androidx.compose.p019ui.layout.ParentDataModifier, androidx.compose.ui.Modifier.Element, androidx.compose.p019ui.Modifier
        @NotNull
        public /* bridge */ /* synthetic */ Modifier then(@NotNull Modifier modifier) {
            return super.then(modifier);
        }

        @Override // androidx.compose.p019ui.layout.ParentDataModifier
        @NotNull
        public Object modifyParentData(@NotNull InterfaceC42755d interfaceC42755d, Object obj) {
            return this;
        }
    }
}

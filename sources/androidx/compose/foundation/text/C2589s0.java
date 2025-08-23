package androidx.compose.foundation.text;

import androidx.compose.foundation.EnumC2657v0;
import androidx.compose.foundation.gestures.C1922k0;
import androidx.compose.foundation.gestures.C1930o0;
import androidx.compose.foundation.gestures.EnumC1906c0;
import androidx.compose.foundation.gestures.InterfaceC1916h0;
import androidx.compose.foundation.gestures.InterfaceC1928n0;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.C3513p1;
import androidx.compose.p019ui.platform.C3523r1;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C53493s2;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p002a0.InterfaceC0016l;
import p165d1.C21063i;
import p166d2.InterfaceC21142b1;
import p166d2.TextFieldValue;
import p166d2.TransformedText;
import p396l2.EnumC42771t;
import p396l2.InterfaceC42755d;
import p724x1.TextLayoutResult;

/* compiled from: TextFieldScroll.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a1\u0010\u0007\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a;\u0010\u0010\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u000e\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\rH\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a=\u0010\u001c\u001a\u00020\u001b*\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "Landroidx/compose/foundation/text/t0;", "scrollerPosition", "La0/l;", "interactionSource", "", "enabled", "d", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/text/t0;La0/l;Z)Landroidx/compose/ui/Modifier;", "Ld2/q0;", "textFieldValue", "Ld2/b1;", "visualTransformation", "Lkotlin/Function0;", "Landroidx/compose/foundation/text/x0;", "textLayoutResultProvider", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/text/t0;Ld2/q0;Ld2/b1;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/Modifier;", "Ll2/d;", "", "cursorOffset", "Ld2/z0;", "transformedText", "Lx1/o0;", "textLayoutResult", "rtl", "textFieldWidth", "Ld1/i;", "b", "(Ll2/d;ILd2/z0;Lx1/o0;ZI)Ld1/i;", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.text.s0 */
/* loaded from: classes.dex */
public final class C2589s0 {

    /* compiled from: TextFieldScroll.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.s0$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f13257a;

        static {
            int[] iArr = new int[EnumC1906c0.values().length];
            try {
                iArr[EnumC1906c0.Vertical.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC1906c0.Horizontal.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f13257a = iArr;
        }
    }

    /* compiled from: InspectableValue.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/platform/r1;", "", "invoke", "(Landroidx/compose/ui/platform/r1;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.text.s0$b */
    public static final class b extends Lambda implements Function1<C3523r1, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C2641t0 f13258d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0016l f13259e;

        /* renamed from: f */
        public final /* synthetic */ boolean f13260f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C2641t0 c2641t0, InterfaceC0016l interfaceC0016l, boolean z14) {
            super(1);
            this.f13258d = c2641t0;
            this.f13259e = interfaceC0016l;
            this.f13260f = z14;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3523r1 c3523r1) {
            invoke2(c3523r1);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull C3523r1 c3523r1) {
            c3523r1.m15214d("textFieldScrollable");
            c3523r1.getProperties().m15356c("scrollerPosition", this.f13258d);
            c3523r1.getProperties().m15356c("interactionSource", this.f13259e);
            c3523r1.getProperties().m15356c("enabled", Boolean.valueOf(this.f13260f));
        }
    }

    /* compiled from: TextFieldScroll.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)Landroidx/compose/ui/Modifier;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.text.s0$c */
    public static final class c extends Lambda implements Function3<Modifier, InterfaceC3048a, Integer, Modifier> {

        /* renamed from: d */
        public final /* synthetic */ C2641t0 f13261d;

        /* renamed from: e */
        public final /* synthetic */ boolean f13262e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC0016l f13263f;

        /* compiled from: TextFieldScroll.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0007\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"", "delta", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(F)Ljava/lang/Float;"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.foundation.text.s0$c$a */
        public static final class a extends Lambda implements Function1<Float, Float> {

            /* renamed from: d */
            public final /* synthetic */ C2641t0 f13264d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C2641t0 c2641t0) {
                super(1);
                this.f13264d = c2641t0;
            }

            @NotNull
            /* renamed from: a */
            public final Float m9915a(float f14) {
                float fM10407d = this.f13264d.m10407d() + f14;
                if (fM10407d > this.f13264d.m10406c()) {
                    f14 = this.f13264d.m10406c() - this.f13264d.m10407d();
                } else if (fM10407d < 0.0f) {
                    f14 = -this.f13264d.m10407d();
                }
                C2641t0 c2641t0 = this.f13264d;
                c2641t0.m10411h(c2641t0.m10407d() + f14);
                return Float.valueOf(f14);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Float invoke(Float f14) {
                return m9915a(f14.floatValue());
            }
        }

        /* compiled from: TextFieldScroll.kt */
        @Metadata(m122959d1 = {"\u0000;\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0096\u0001¢\u0006\u0004\b\u0004\u0010\u0005JC\u0010\u000f\u001a\u00020\u000b2\b\b\u0002\u0010\u0007\u001a\u00020\u00062'\u0010\u000e\u001a#\b\u0001\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\b¢\u0006\u0002\b\rH\u0096A¢\u0006\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0016\u001a\u00020\u00118VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001b\u0010\u0019\u001a\u00020\u00118VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0018\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u00118\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0015¨\u0006\u001b"}, m122960d2 = {"androidx/compose/foundation/text/s0$c$b", "Landroidx/compose/foundation/gestures/n0;", "", "delta", "dispatchRawDelta", "(F)F", "Landroidx/compose/foundation/v0;", "scrollPriority", "Lkotlin/Function2;", "Landroidx/compose/foundation/gestures/h0;", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "block", "scroll", "(Landroidx/compose/foundation/v0;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "b", "Ln0/d3;", "getCanScrollForward", "()Z", "canScrollForward", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getCanScrollBackward", "canScrollBackward", "isScrollInProgress", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: androidx.compose.foundation.text.s0$c$b */
        public static final class b implements InterfaceC1928n0 {

            /* renamed from: a */
            public final /* synthetic */ InterfaceC1928n0 f13265a;

            /* renamed from: b, reason: from kotlin metadata */
            @NotNull
            public final InterfaceC53426d3 canScrollForward;

            /* renamed from: c, reason: from kotlin metadata */
            @NotNull
            public final InterfaceC53426d3 canScrollBackward;

            /* compiled from: TextFieldScroll.kt */
            @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
            /* renamed from: androidx.compose.foundation.text.s0$c$b$a */
            public static final class a extends Lambda implements Function0<Boolean> {

                /* renamed from: d */
                public final /* synthetic */ C2641t0 f13268d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(C2641t0 c2641t0) {
                    super(0);
                    this.f13268d = c2641t0;
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final Boolean invoke() {
                    return Boolean.valueOf(this.f13268d.m10407d() > 0.0f);
                }
            }

            /* compiled from: TextFieldScroll.kt */
            @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
            /* renamed from: androidx.compose.foundation.text.s0$c$b$b, reason: collision with other inner class name */
            public static final class C89139b extends Lambda implements Function0<Boolean> {

                /* renamed from: d */
                public final /* synthetic */ C2641t0 f13269d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C89139b(C2641t0 c2641t0) {
                    super(0);
                    this.f13269d = c2641t0;
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final Boolean invoke() {
                    return Boolean.valueOf(this.f13269d.m10407d() < this.f13269d.m10406c());
                }
            }

            public b(InterfaceC1928n0 interfaceC1928n0, C2641t0 c2641t0) {
                this.f13265a = interfaceC1928n0;
                this.canScrollForward = C53493s2.m167617d(new C89139b(c2641t0));
                this.canScrollBackward = C53493s2.m167617d(new a(c2641t0));
            }

            @Override // androidx.compose.foundation.gestures.InterfaceC1928n0
            public float dispatchRawDelta(float delta) {
                return this.f13265a.dispatchRawDelta(delta);
            }

            @Override // androidx.compose.foundation.gestures.InterfaceC1928n0
            public boolean getCanScrollBackward() {
                return ((Boolean) this.canScrollBackward.getValue()).booleanValue();
            }

            @Override // androidx.compose.foundation.gestures.InterfaceC1928n0
            public boolean getCanScrollForward() {
                return ((Boolean) this.canScrollForward.getValue()).booleanValue();
            }

            @Override // androidx.compose.foundation.gestures.InterfaceC1928n0
            public boolean isScrollInProgress() {
                return this.f13265a.isScrollInProgress();
            }

            @Override // androidx.compose.foundation.gestures.InterfaceC1928n0
            public Object scroll(@NotNull EnumC2657v0 enumC2657v0, @NotNull Function2<? super InterfaceC1916h0, ? super Continuation<? super Unit>, ? extends Object> function2, @NotNull Continuation<? super Unit> continuation) {
                return this.f13265a.scroll(enumC2657v0, function2, continuation);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C2641t0 c2641t0, boolean z14, InterfaceC0016l interfaceC0016l) {
            super(3);
            this.f13261d = c2641t0;
            this.f13262e = z14;
            this.f13263f = interfaceC0016l;
        }

        @NotNull
        /* renamed from: a */
        public final Modifier m9914a(@NotNull Modifier modifier, InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(805428266);
            if (C3049b.m12463J()) {
                C3049b.m12472S(805428266, i14, -1, "androidx.compose.foundation.text.textFieldScrollable.<anonymous> (TextFieldScroll.kt:68)");
            }
            boolean z14 = this.f13261d.m10409f() == EnumC1906c0.Vertical || !(interfaceC3048a.mo12231e(C3448c1.m14932m()) == EnumC42771t.Rtl);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f13261d);
            C2641t0 c2641t0 = this.f13261d;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new a(c2641t0);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            InterfaceC1928n0 interfaceC1928n0M6977b = C1930o0.m6977b((Function1) objMo12199O, interfaceC3048a, 0);
            boolean zMo12268t2 = interfaceC3048a.mo12268t(interfaceC1928n0M6977b) | interfaceC3048a.mo12268t(this.f13261d);
            C2641t0 c2641t02 = this.f13261d;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new b(interfaceC1928n0M6977b, c2641t02);
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            Modifier modifierM6937i = C1922k0.m6937i(Modifier.INSTANCE, (b) objMo12199O2, this.f13261d.m10409f(), this.f13262e && this.f13261d.m10406c() != 0.0f, z14, null, this.f13263f, 16, null);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return modifierM6937i;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            return m9914a(modifier, interfaceC3048a, num.intValue());
        }
    }

    /* renamed from: b */
    public static final C21063i m9911b(InterfaceC42755d interfaceC42755d, int i14, TransformedText transformedText, TextLayoutResult textLayoutResult, boolean z14, int i15) {
        C21063i c21063iM61942a;
        if (textLayoutResult == null || (c21063iM61942a = textLayoutResult.m257694e(transformedText.getOffsetMapping().mo9798b(i14))) == null) {
            c21063iM61942a = C21063i.INSTANCE.m61942a();
        }
        C21063i c21063i = c21063iM61942a;
        int iMo6757S0 = interfaceC42755d.mo6757S0(C2567j0.m9794b());
        return C21063i.m61915h(c21063i, z14 ? (i15 - c21063i.m61930o()) - iMo6757S0 : c21063i.m61930o(), 0.0f, z14 ? i15 - c21063i.m61930o() : iMo6757S0 + c21063i.m61930o(), 0.0f, 10, null);
    }

    @NotNull
    /* renamed from: c */
    public static final Modifier m9912c(@NotNull Modifier modifier, @NotNull C2641t0 c2641t0, @NotNull TextFieldValue textFieldValue, @NotNull InterfaceC21142b1 interfaceC21142b1, @NotNull Function0<C2649x0> function0) {
        Modifier verticalScrollLayoutModifier;
        EnumC1906c0 enumC1906c0M10409f = c2641t0.m10409f();
        int iM10408e = c2641t0.m10408e(textFieldValue.getSelection());
        c2641t0.m10412i(textFieldValue.getSelection());
        TransformedText transformedTextM9815c = C2571k1.m9815c(interfaceC21142b1, textFieldValue.getText());
        int i14 = a.f13257a[enumC1906c0M10409f.ordinal()];
        if (i14 == 1) {
            verticalScrollLayoutModifier = new VerticalScrollLayoutModifier(c2641t0, iM10408e, transformedTextM9815c, function0);
        } else {
            if (i14 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            verticalScrollLayoutModifier = new HorizontalScrollLayoutModifier(c2641t0, iM10408e, transformedTextM9815c, function0);
        }
        return C3080h.m12844b(modifier).then(verticalScrollLayoutModifier);
    }

    @NotNull
    /* renamed from: d */
    public static final Modifier m9913d(@NotNull Modifier modifier, @NotNull C2641t0 c2641t0, InterfaceC0016l interfaceC0016l, boolean z14) {
        return C3093f.m12879b(modifier, C3513p1.m15203b() ? new b(c2641t0, interfaceC0016l, z14) : C3513p1.m15202a(), new c(c2641t0, z14, interfaceC0016l));
    }
}

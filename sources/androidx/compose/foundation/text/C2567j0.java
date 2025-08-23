package androidx.compose.foundation.text;

import androidx.compose.foundation.text.input.internal.CursorAnimationState;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3082j;
import androidx.compose.p019ui.graphics.AbstractC3154b0;
import androidx.compose.p019ui.graphics.SolidColor;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.InterfaceC3485j3;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.room.AbstractC4758x;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.hotels.searchresults.helpers.TripsIconAnimationConstants;
import du3.C23268a;
import kotlin.C76914j;
import kotlin.C76971z0;
import kotlin.C90423g0;
import kotlin.InterfaceC76910i;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;
import p165d1.C21062h;
import p165d1.C21063i;
import p165d1.C21067m;
import p166d2.InterfaceC21154h0;
import p166d2.TextFieldValue;
import p226f1.InterfaceC26241c;
import p226f1.InterfaceC26244f;
import p396l2.C42759h;
import p724x1.C81400d;
import p724x1.C81433t0;
import p724x1.TextLayoutResult;
import xv3.InterfaceC84103o0;

/* compiled from: TextFieldCursor.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a;\u0010\u000b\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\u000b\u0010\f\"\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u000f\"\u001a\u0010\u0015\u001a\u00020\u00118\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0016"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "Landroidx/compose/foundation/text/LegacyTextFieldState;", "state", "Ld2/q0;", "value", "Ld2/h0;", "offsetMapping", "Landroidx/compose/ui/graphics/b0;", "cursorBrush", "", "enabled", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/text/LegacyTextFieldState;Ld2/q0;Ld2/h0;Landroidx/compose/ui/graphics/b0;Z)Landroidx/compose/ui/Modifier;", "Lv/i;", "", "Lv/i;", "cursorAnimationSpec", "Ll2/h;", "b", "F", "()F", "DefaultCursorThickness", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.text.j0 */
/* loaded from: classes.dex */
public final class C2567j0 {

    /* renamed from: a */
    @NotNull
    public static final InterfaceC76910i<Float> f13072a = C76914j.m240965e(C76914j.m240966f(b.f13085d), null, 0, 6, null);

    /* renamed from: b */
    public static final float f13073b = C42759h.m134762p(2);

    /* compiled from: TextFieldCursor.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)Landroidx/compose/ui/Modifier;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.text.j0$a */
    public static final class a extends Lambda implements Function3<Modifier, InterfaceC3048a, Integer, Modifier> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC3154b0 f13074d;

        /* renamed from: e */
        public final /* synthetic */ LegacyTextFieldState f13075e;

        /* renamed from: f */
        public final /* synthetic */ TextFieldValue f13076f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC21154h0 f13077g;

        /* compiled from: TextFieldCursor.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        @DebugMetadata(m123674c = "androidx.compose.foundation.text.TextFieldCursorKt$cursor$1$1$1", m123675f = "TextFieldCursor.kt", m123676l = {55}, m123677m = "invokeSuspend")
        /* renamed from: androidx.compose.foundation.text.j0$a$a, reason: collision with other inner class name */
        public static final class C89129a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f13078d;

            /* renamed from: e */
            public final /* synthetic */ CursorAnimationState f13079e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C89129a(CursorAnimationState cursorAnimationState, Continuation<? super C89129a> continuation) {
                super(2, continuation);
                this.f13079e = cursorAnimationState;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                return new C89129a(this.f13079e, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f13078d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    CursorAnimationState cursorAnimationState = this.f13079e;
                    this.f13078d = 1;
                    if (cursorAnimationState.m9107f(this) == objM68194g) {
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
                return ((C89129a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* compiled from: TextFieldCursor.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lf1/c;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lf1/c;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.foundation.text.j0$a$b */
        public static final class b extends Lambda implements Function1<InterfaceC26241c, Unit> {

            /* renamed from: d */
            public final /* synthetic */ CursorAnimationState f13080d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC21154h0 f13081e;

            /* renamed from: f */
            public final /* synthetic */ TextFieldValue f13082f;

            /* renamed from: g */
            public final /* synthetic */ LegacyTextFieldState f13083g;

            /* renamed from: h */
            public final /* synthetic */ AbstractC3154b0 f13084h;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(CursorAnimationState cursorAnimationState, InterfaceC21154h0 interfaceC21154h0, TextFieldValue textFieldValue, LegacyTextFieldState legacyTextFieldState, AbstractC3154b0 abstractC3154b0) {
                super(1);
                this.f13080d = cursorAnimationState;
                this.f13081e = interfaceC21154h0;
                this.f13082f = textFieldValue;
                this.f13083g = legacyTextFieldState;
                this.f13084h = abstractC3154b0;
            }

            /* renamed from: a */
            public final void m9796a(@NotNull InterfaceC26241c interfaceC26241c) {
                C21063i c21063i;
                TextLayoutResult value;
                interfaceC26241c.mo77875z0();
                float fM9105d = this.f13080d.m9105d();
                if (fM9105d == 0.0f) {
                    return;
                }
                int iMo9798b = this.f13081e.mo9798b(C81433t0.m257767n(this.f13082f.getSelection()));
                C2649x0 c2649x0M8825j = this.f13083g.m8825j();
                if (c2649x0M8825j == null || (value = c2649x0M8825j.getValue()) == null || (c21063i = value.m257694e(iMo9798b)) == null) {
                    c21063i = new C21063i(0.0f, 0.0f, 0.0f, 0.0f);
                }
                float fMo6765w1 = interfaceC26241c.mo6765w1(C2567j0.m9794b());
                float f14 = fMo6765w1 / 2;
                float fM123968f = C41123b.m123968f(C41123b.m123973k(c21063i.m61930o() + f14, C21067m.m61968i(interfaceC26241c.mo77893d()) - f14), f14);
                InterfaceC26244f.m77883R(interfaceC26241c, this.f13084h, C21062h.m61909a(fM123968f, c21063i.m61933r()), C21062h.m61909a(fM123968f, c21063i.m61924i()), fMo6765w1, 0, null, fM9105d, null, 0, 432, null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC26241c interfaceC26241c) {
                m9796a(interfaceC26241c);
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC3154b0 abstractC3154b0, LegacyTextFieldState legacyTextFieldState, TextFieldValue textFieldValue, InterfaceC21154h0 interfaceC21154h0) {
            super(3);
            this.f13074d = abstractC3154b0;
            this.f13075e = legacyTextFieldState;
            this.f13076f = textFieldValue;
            this.f13077g = interfaceC21154h0;
        }

        @NotNull
        /* renamed from: a */
        public final Modifier m9795a(@NotNull Modifier modifier, InterfaceC3048a interfaceC3048a, int i14) {
            Modifier modifierM12849d;
            interfaceC3048a.mo12271u(-84507373);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-84507373, i14, -1, "androidx.compose.foundation.text.cursor.<anonymous> (TextFieldCursor.kt:45)");
            }
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new CursorAnimationState();
                interfaceC3048a.mo12187I(objMo12199O);
            }
            CursorAnimationState cursorAnimationState = (CursorAnimationState) objMo12199O;
            AbstractC3154b0 abstractC3154b0 = this.f13074d;
            boolean z14 = ((abstractC3154b0 instanceof SolidColor) && ((SolidColor) abstractC3154b0).getValue() == 16) ? false : true;
            if (((InterfaceC3485j3) interfaceC3048a.mo12231e(C3448c1.m14940u())).mo15097a() && this.f13075e.m8820e() && C81433t0.m257761h(this.f13076f.getSelection()) && z14) {
                interfaceC3048a.mo12271u(808320157);
                C81400d text = this.f13076f.getText();
                C81433t0 c81433t0M257755b = C81433t0.m257755b(this.f13076f.getSelection());
                boolean zMo12203Q = interfaceC3048a.mo12203Q(cursorAnimationState);
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                    objMo12199O2 = new C89129a(cursorAnimationState, null);
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                C90423g0.m167426f(text, c81433t0M257755b, (Function2) objMo12199O2, interfaceC3048a, 0);
                boolean zMo12203Q2 = interfaceC3048a.mo12203Q(cursorAnimationState) | interfaceC3048a.mo12203Q(this.f13077g) | interfaceC3048a.mo12268t(this.f13076f) | interfaceC3048a.mo12203Q(this.f13075e) | interfaceC3048a.mo12268t(this.f13074d);
                InterfaceC21154h0 interfaceC21154h0 = this.f13077g;
                TextFieldValue textFieldValue = this.f13076f;
                LegacyTextFieldState legacyTextFieldState = this.f13075e;
                AbstractC3154b0 abstractC3154b02 = this.f13074d;
                Object objMo12199O3 = interfaceC3048a.mo12199O();
                if (zMo12203Q2 || objMo12199O3 == companion.m12453a()) {
                    Object bVar = new b(cursorAnimationState, interfaceC21154h0, textFieldValue, legacyTextFieldState, abstractC3154b02);
                    interfaceC3048a.mo12187I(bVar);
                    objMo12199O3 = bVar;
                }
                modifierM12849d = C3082j.m12849d(modifier, (Function1) objMo12199O3);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(809534830);
                interfaceC3048a.mo12262r();
                modifierM12849d = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return modifierM12849d;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            return m9795a(modifier, interfaceC3048a, num.intValue());
        }
    }

    /* compiled from: TextFieldCursor.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lv/z0$b;", "", "", "invoke", "(Lv/z0$b;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.j0$b */
    public static final class b extends Lambda implements Function1<C76971z0.b<Float>, Unit> {

        /* renamed from: d */
        public static final b f13085d = new b();

        public b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C76971z0.b<Float> bVar) {
            invoke2(bVar);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull C76971z0.b<Float> bVar) {
            bVar.m240837d(1000);
            Float fValueOf = Float.valueOf(1.0f);
            bVar.m241283f(fValueOf, 0);
            bVar.m241283f(fValueOf, 499);
            Float fValueOf2 = Float.valueOf(0.0f);
            bVar.m241283f(fValueOf2, TripsIconAnimationConstants.RingAnimation.ANIMATION_SCALE_DELAY);
            bVar.m241283f(fValueOf2, AbstractC4758x.MAX_BIND_PARAMETER_CNT);
        }
    }

    @NotNull
    /* renamed from: a */
    public static final Modifier m9793a(@NotNull Modifier modifier, @NotNull LegacyTextFieldState legacyTextFieldState, @NotNull TextFieldValue textFieldValue, @NotNull InterfaceC21154h0 interfaceC21154h0, @NotNull AbstractC3154b0 abstractC3154b0, boolean z14) {
        return z14 ? C3093f.m12880c(modifier, null, new a(abstractC3154b0, legacyTextFieldState, textFieldValue, interfaceC21154h0), 1, null) : modifier;
    }

    /* renamed from: b */
    public static final float m9794b() {
        return f13073b;
    }
}

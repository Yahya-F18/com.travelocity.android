package y43;

import androidx.compose.foundation.text.C2644v;
import androidx.compose.foundation.text.InterfaceC2642u;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.C3107c;
import androidx.compose.p019ui.focus.C3143y;
import androidx.compose.p019ui.focus.C3144z;
import androidx.compose.p019ui.focus.InterfaceC3114f0;
import androidx.compose.p019ui.focus.InterfaceC3127m;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.p019ui.platform.InterfaceC3552y2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import i33.InterfaceC33578d;
import i33.InterfaceC33609s0;
import j23.AbstractC36073o;
import kotlin.C53513x2;
import kotlin.C75356c;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p166d2.C21173r;
import p658v0.C76975c;
import p723x0.C81225c;
import sb3.EGDSTextInputViewModel;
import sb3.EnumC68191p;
import vt3.C78332b;
import xs3.InterfaceC83962c;
import y43.C84838f;
import zs3.InterfaceC88517g;

/* compiled from: EGTripsTextInputViewCompatHolder.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\r\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0019¨\u0006\u001f²\u0006\u000e\u0010\u001b\u001a\u00020\u000f8\n@\nX\u008a\u008e\u0002²\u0006\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u000f8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u001e\u001a\u00020\u001d8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Ly43/f;", "Lj23/o;", "Li33/s0;", "Landroidx/compose/ui/platform/ComposeView;", "composeView", "Li33/d;", "validation", "<init>", "(Landroidx/compose/ui/platform/ComposeView;Li33/d;)V", "", "onViewRecycled", "()V", "viewModel", "e", "(Li33/s0;)V", "", "input", PhoneLaunchActivity.TAG, "(Ljava/lang/String;Li33/s0;)Ljava/lang/String;", "d", "Landroidx/compose/ui/platform/ComposeView;", "Li33/d;", "getValidation", "()Li33/d;", "Lxs3/c;", "Lxs3/c;", "disposable", "errorMessage", "fieldValue", "", "isInitialized", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: y43.f */
/* loaded from: classes3.dex */
public final class C84838f extends AbstractC36073o<InterfaceC33609s0> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final ComposeView composeView;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC33578d validation;

    /* renamed from: f, reason: from kotlin metadata */
    public InterfaceC83962c disposable;

    /* compiled from: EGTripsTextInputViewCompatHolder.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: y43.f$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC33609s0 f349382d;

        /* renamed from: e */
        public final /* synthetic */ C84838f f349383e;

        /* compiled from: EGTripsTextInputViewCompatHolder.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: y43.f$a$a, reason: collision with other inner class name */
        public static final class C90322a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ EGDSTextInputViewModel f349384d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC3127m f349385e;

            /* renamed from: f */
            public final /* synthetic */ C3143y f349386f;

            /* renamed from: g */
            public final /* synthetic */ C84838f f349387g;

            /* renamed from: h */
            public final /* synthetic */ InterfaceC33609s0 f349388h;

            /* compiled from: EGTripsTextInputViewCompatHolder.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            /* renamed from: y43.f$a$a$a, reason: collision with other inner class name */
            public static final class C90323a<T> implements InterfaceC88517g {

                /* renamed from: d */
                public final /* synthetic */ InterfaceC33609s0 f349389d;

                /* renamed from: e */
                public final /* synthetic */ C3143y f349390e;

                /* renamed from: f */
                public final /* synthetic */ InterfaceC53449i1<String> f349391f;

                public C90323a(InterfaceC33609s0 interfaceC33609s0, C3143y c3143y, InterfaceC53449i1<String> interfaceC53449i1) {
                    this.f349389d = interfaceC33609s0;
                    this.f349390e = c3143y;
                    this.f349391f = interfaceC53449i1;
                }

                @Override // zs3.InterfaceC88517g
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public final void accept(String str) {
                    C90322a.m266987D(this.f349391f, str);
                    this.f349389d.onError();
                    this.f349390e.m13095g();
                }
            }

            public C90322a(EGDSTextInputViewModel eGDSTextInputViewModel, InterfaceC3127m interfaceC3127m, C3143y c3143y, C84838f c84838f, InterfaceC33609s0 interfaceC33609s0) {
                this.f349384d = eGDSTextInputViewModel;
                this.f349385e = interfaceC3127m;
                this.f349386f = c3143y;
                this.f349387g = c84838f;
                this.f349388h = interfaceC33609s0;
            }

            /* renamed from: C */
            public static final String m266986C(InterfaceC53449i1<String> interfaceC53449i1) {
                return interfaceC53449i1.getValue();
            }

            /* renamed from: D */
            public static final void m266987D(InterfaceC53449i1<String> interfaceC53449i1, String str) {
                interfaceC53449i1.setValue(str);
            }

            /* renamed from: E */
            public static final InterfaceC53449i1 m266988E(EGDSTextInputViewModel eGDSTextInputViewModel) {
                return C53513x2.m167685f(eGDSTextInputViewModel.getValue(), null, 2, null);
            }

            /* renamed from: F */
            public static final String m266989F(InterfaceC53449i1<String> interfaceC53449i1) {
                return interfaceC53449i1.getValue();
            }

            /* renamed from: G */
            public static final void m266990G(InterfaceC53449i1<String> interfaceC53449i1, String str) {
                interfaceC53449i1.setValue(str);
            }

            /* renamed from: H */
            public static final boolean m266991H(InterfaceC53449i1<Boolean> interfaceC53449i1) {
                return interfaceC53449i1.getValue().booleanValue();
            }

            /* renamed from: r */
            public static final InterfaceC53449i1 m266998r(EGDSTextInputViewModel eGDSTextInputViewModel) {
                return C53513x2.m167685f(eGDSTextInputViewModel.getErrorMessage(), null, 2, null);
            }

            /* renamed from: v */
            public static final void m266999v(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
                interfaceC53449i1.setValue(Boolean.valueOf(z14));
            }

            /* renamed from: w */
            public static final Unit m267000w(InterfaceC3127m interfaceC3127m, InterfaceC2642u KeyboardActions) {
                Intrinsics.checkNotNullParameter(KeyboardActions, "$this$KeyboardActions");
                InterfaceC3127m.m13023e(interfaceC3127m, false, 1, null);
                return Unit.f159932a;
            }

            /* renamed from: x */
            public static final Unit m267001x(C84838f c84838f, InterfaceC33609s0 interfaceC33609s0, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, InterfaceC53449i1 interfaceC53449i13, InterfaceC3114f0 state) {
                Intrinsics.checkNotNullParameter(state, "state");
                if (!state.mo12972a()) {
                    if (m266991H(interfaceC53449i1)) {
                        String strM266989F = m266989F(interfaceC53449i12);
                        if (strM266989F == null) {
                            strM266989F = "";
                        }
                        m266987D(interfaceC53449i13, c84838f.m266984f(strM266989F, interfaceC33609s0));
                    } else {
                        m266999v(interfaceC53449i1, true);
                    }
                }
                return Unit.f159932a;
            }

            /* renamed from: y */
            public static final Unit m267002y(InterfaceC33609s0 interfaceC33609s0, InterfaceC53449i1 interfaceC53449i1, String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                m266990G(interfaceC53449i1, it);
                interfaceC33609s0.onTextChanged(it);
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m267003n(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            /* renamed from: n */
            public final void m267003n(InterfaceC3048a interfaceC3048a, int i14) {
                Modifier modifier;
                final InterfaceC53449i1 interfaceC53449i1;
                InterfaceC83962c interfaceC83962cSubscribe;
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(2019168084, i14, -1, "com.egcomponents.trips.EGTripsTextInputViewCompatHolder.bindViewModel.<anonymous>.<anonymous> (EGTripsTextInputViewCompatHolder.kt:49)");
                }
                Object[] objArr = new Object[0];
                interfaceC3048a.mo12271u(795492215);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f349384d);
                final EGDSTextInputViewModel eGDSTextInputViewModel = this.f349384d;
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: y43.a
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C84838f.a.C90322a.m266998r(eGDSTextInputViewModel);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) C81225c.m256795d(objArr, null, null, (Function0) objMo12199O, interfaceC3048a, 0, 6);
                Object[] objArr2 = new Object[0];
                interfaceC3048a.mo12271u(795495504);
                boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this.f349384d);
                final EGDSTextInputViewModel eGDSTextInputViewModel2 = this.f349384d;
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: y43.b
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C84838f.a.C90322a.m266988E(eGDSTextInputViewModel2);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                interfaceC3048a.mo12262r();
                final InterfaceC53449i1 interfaceC53449i13 = (InterfaceC53449i1) C81225c.m256795d(objArr2, null, null, (Function0) objMo12199O2, interfaceC3048a, 0, 6);
                interfaceC3048a.mo12271u(795498118);
                Object objMo12199O3 = interfaceC3048a.mo12199O();
                InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
                if (objMo12199O3 == companion.m12453a()) {
                    objMo12199O3 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                    interfaceC3048a.mo12187I(objMo12199O3);
                }
                final InterfaceC53449i1 interfaceC53449i14 = (InterfaceC53449i1) objMo12199O3;
                interfaceC3048a.mo12262r();
                String label = this.f349384d.getLabel();
                String strM266989F = m266989F(interfaceC53449i13);
                EnumC68191p textInputType = this.f349384d.getTextInputType();
                String placeholder = this.f349384d.getPlaceholder();
                String strM266986C = m266986C(interfaceC53449i12);
                int iM62153b = C21173r.INSTANCE.m62153b();
                boolean isRequiredField = this.f349384d.getIsRequiredField();
                interfaceC3048a.mo12271u(795515053);
                boolean zMo12203Q3 = interfaceC3048a.mo12203Q(this.f349385e);
                final InterfaceC3127m interfaceC3127m = this.f349385e;
                Object objMo12199O4 = interfaceC3048a.mo12199O();
                if (zMo12203Q3 || objMo12199O4 == companion.m12453a()) {
                    objMo12199O4 = new Function1() { // from class: y43.c
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C84838f.a.C90322a.m267000w(interfaceC3127m, (InterfaceC2642u) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O4);
                }
                interfaceC3048a.mo12262r();
                C2644v c2644v = new C2644v((Function1) objMo12199O4, null, null, null, null, null, 62, null);
                boolean z14 = !this.f349384d.getIsEditable();
                Modifier modifierM13102a = C3144z.m13102a(Modifier.INSTANCE, this.f349386f);
                interfaceC3048a.mo12271u(795527571);
                boolean zMo12268t = interfaceC3048a.mo12268t(interfaceC53449i12) | interfaceC3048a.mo12203Q(this.f349387g) | interfaceC3048a.mo12268t(interfaceC53449i13) | interfaceC3048a.mo12203Q(this.f349388h);
                final C84838f c84838f = this.f349387g;
                final InterfaceC33609s0 interfaceC33609s0 = this.f349388h;
                Object objMo12199O5 = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O5 == companion.m12453a()) {
                    modifier = modifierM13102a;
                    interfaceC53449i1 = interfaceC53449i12;
                    Object obj = new Function1() { // from class: y43.d
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return C84838f.a.C90322a.m267001x(c84838f, interfaceC33609s0, interfaceC53449i14, interfaceC53449i13, interfaceC53449i1, (InterfaceC3114f0) obj2);
                        }
                    };
                    interfaceC3048a.mo12187I(obj);
                    objMo12199O5 = obj;
                } else {
                    interfaceC53449i1 = interfaceC53449i12;
                    modifier = modifierM13102a;
                }
                interfaceC3048a.mo12262r();
                Modifier modifierM12936a = C3107c.m12936a(modifier, (Function1) objMo12199O5);
                interfaceC3048a.mo12271u(795520695);
                boolean zMo12268t2 = interfaceC3048a.mo12268t(interfaceC53449i13) | interfaceC3048a.mo12203Q(this.f349388h);
                final InterfaceC33609s0 interfaceC33609s02 = this.f349388h;
                Object objMo12199O6 = interfaceC3048a.mo12199O();
                if (zMo12268t2 || objMo12199O6 == companion.m12453a()) {
                    objMo12199O6 = new Function1() { // from class: y43.e
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return C84838f.a.C90322a.m267002y(interfaceC33609s02, interfaceC53449i13, (String) obj2);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O6);
                }
                interfaceC3048a.mo12262r();
                InterfaceC53449i1 interfaceC53449i15 = interfaceC53449i1;
                C75356c.m236281d(label, modifierM12936a, textInputType, strM266989F, placeholder, strM266986C, null, null, null, false, isRequiredField, z14, iM62153b, c2644v, null, null, null, (Function1) objMo12199O6, interfaceC3048a, 0, 384, 115648);
                C84838f c84838f2 = this.f349387g;
                C78332b<String> actionErrorListener = this.f349388h.getActionErrorListener();
                if (actionErrorListener == null) {
                    interfaceC83962cSubscribe = null;
                } else {
                    interfaceC3048a.mo12271u(795545911);
                    boolean zMo12268t3 = interfaceC3048a.mo12268t(interfaceC53449i15) | interfaceC3048a.mo12203Q(this.f349388h);
                    InterfaceC33609s0 interfaceC33609s03 = this.f349388h;
                    C3143y c3143y = this.f349386f;
                    Object objMo12199O7 = interfaceC3048a.mo12199O();
                    if (zMo12268t3 || objMo12199O7 == companion.m12453a()) {
                        objMo12199O7 = new C90323a(interfaceC33609s03, c3143y, interfaceC53449i15);
                        interfaceC3048a.mo12187I(objMo12199O7);
                    }
                    interfaceC3048a.mo12262r();
                    interfaceC83962cSubscribe = actionErrorListener.subscribe((InterfaceC88517g<? super String>) objMo12199O7);
                }
                c84838f2.disposable = interfaceC83962cSubscribe;
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }

        public a(InterfaceC33609s0 interfaceC33609s0, C84838f c84838f) {
            this.f349382d = interfaceC33609s0;
            this.f349383e = c84838f;
        }

        /* renamed from: a */
        public final void m266985a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-526953367, i14, -1, "com.egcomponents.trips.EGTripsTextInputViewCompatHolder.bindViewModel.<anonymous> (EGTripsTextInputViewCompatHolder.kt:44)");
            }
            EGDSTextInputViewModel egdsTextInputViewModel = this.f349382d.getEgdsTextInputViewModel();
            InterfaceC3127m interfaceC3127m = (InterfaceC3127m) interfaceC3048a.mo12231e(C3448c1.m14927h());
            interfaceC3048a.mo12271u(-69017726);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new C3143y();
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            kotlin.Function0.m31514c(C76975c.m241308e(2019168084, true, new C90322a(egdsTextInputViewModel, interfaceC3127m, (C3143y) objMo12199O, this.f349383e, this.f349382d), interfaceC3048a, 54), interfaceC3048a, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m266985a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C84838f(@NotNull ComposeView composeView, @NotNull InterfaceC33578d validation) {
        super(composeView);
        Intrinsics.checkNotNullParameter(composeView, "composeView");
        Intrinsics.checkNotNullParameter(validation, "validation");
        this.composeView = composeView;
        this.validation = validation;
        composeView.setViewCompositionStrategy(InterfaceC3552y2.d.f19893b);
    }

    @Override // j23.AbstractC36073o
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public void mo616b(@NotNull InterfaceC33609s0 viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.composeView.setContent(C76975c.m241306c(-526953367, true, new a(viewModel, this)));
    }

    /* renamed from: f */
    public final String m266984f(String input, InterfaceC33609s0 viewModel) {
        String strMo99712a = this.validation.mo99712a(input, viewModel.getEgdsValidations());
        if (strMo99712a.length() > 0) {
            viewModel.onError();
        }
        return strMo99712a;
    }

    @Override // j23.AbstractC36073o
    public void onViewRecycled() {
        super.onViewRecycled();
        InterfaceC83962c interfaceC83962c = this.disposable;
        if (interfaceC83962c != null) {
            interfaceC83962c.dispose();
        }
        this.composeView.disposeComposition();
    }
}

package i33;

import android.view.View;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.C3107c;
import androidx.compose.p019ui.focus.InterfaceC3114f0;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.p019ui.platform.InterfaceC3552y2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4088e0;
import androidx.view.C4117m;
import androidx.view.InterfaceC4106k0;
import androidx.view.InterfaceC4149x;
import i33.C33615v0;
import j23.AbstractC36073o;
import kotlin.C53513x2;
import kotlin.C75356c;
import kotlin.Function;
import kotlin.Function0;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import sb3.EGDSTextInputViewModel;
import sb3.EnumC68191p;

/* compiled from: TypeaheadViewHolder.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\r¨\u0006\u0011²\u0006\f\u0010\u000f\u001a\u00020\u000e8\nX\u008a\u0084\u0002²\u0006\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u000e8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Li33/v0;", "Lj23/o;", "Li33/x0;", "Landroidx/compose/ui/platform/ComposeView;", "composeView", "<init>", "(Landroidx/compose/ui/platform/ComposeView;)V", "viewModel", "", "d", "(Li33/x0;)V", "onViewRecycled", "()V", "Landroidx/compose/ui/platform/ComposeView;", "", "errorMessage", "fieldValue", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: i33.v0 */
/* loaded from: classes3.dex */
public final class C33615v0 extends AbstractC36073o<InterfaceC33619x0> {

    /* renamed from: e */
    public static final int f126878e = ComposeView.f19384f;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final ComposeView composeView;

    /* compiled from: TypeaheadViewHolder.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: i33.v0$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC33619x0 f126880d;

        /* renamed from: e */
        public final /* synthetic */ C33615v0 f126881e;

        /* compiled from: TypeaheadViewHolder.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: i33.v0$a$a, reason: collision with other inner class name */
        public static final class C89782a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ EGDSTextInputViewModel f126882d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC33619x0 f126883e;

            /* renamed from: f */
            public final /* synthetic */ C33615v0 f126884f;

            public C89782a(EGDSTextInputViewModel eGDSTextInputViewModel, InterfaceC33619x0 interfaceC33619x0, C33615v0 c33615v0) {
                this.f126882d = eGDSTextInputViewModel;
                this.f126883e = interfaceC33619x0;
                this.f126884f = c33615v0;
            }

            /* renamed from: i */
            private static final String m99773i(InterfaceC53449i1<String> interfaceC53449i1) {
                return interfaceC53449i1.getValue();
            }

            /* renamed from: k */
            public static final String m99774k(InterfaceC53449i1<String> interfaceC53449i1) {
                return interfaceC53449i1.getValue();
            }

            /* renamed from: m */
            public static final void m99775m(InterfaceC53449i1<String> interfaceC53449i1, String str) {
                interfaceC53449i1.setValue(str);
            }

            /* renamed from: n */
            public static final Unit m99776n(InterfaceC33619x0 interfaceC33619x0, C33615v0 c33615v0, InterfaceC3114f0 state) {
                View.OnClickListener clickListener;
                Intrinsics.checkNotNullParameter(state, "state");
                if (state.mo12972a() && (clickListener = interfaceC33619x0.getEgdsTextInputViewModel().getClickListener()) != null) {
                    clickListener.onClick(c33615v0.composeView);
                }
                return Unit.f159932a;
            }

            /* renamed from: r */
            public static final Unit m99777r(InterfaceC53449i1 interfaceC53449i1, String str) {
                m99775m(interfaceC53449i1, str);
                return Unit.f159932a;
            }

            /* renamed from: h */
            public final void m99778h(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-1493513648, i14, -1, "com.egcomponents.formfield.TypeaheadViewHolder.bindViewModel.<anonymous>.<anonymous> (TypeaheadViewHolder.kt:31)");
                }
                interfaceC3048a.mo12271u(1070045546);
                EGDSTextInputViewModel eGDSTextInputViewModel = this.f126882d;
                Object objMo12199O = interfaceC3048a.mo12199O();
                InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
                if (objMo12199O == companion.m12453a()) {
                    objMo12199O = C53513x2.m167685f(eGDSTextInputViewModel.getErrorMessage(), null, 2, null);
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12271u(1070048579);
                EGDSTextInputViewModel eGDSTextInputViewModel2 = this.f126882d;
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (objMo12199O2 == companion.m12453a()) {
                    objMo12199O2 = C53513x2.m167685f(eGDSTextInputViewModel2.getValue(), null, 2, null);
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                final InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O2;
                interfaceC3048a.mo12262r();
                String label = this.f126882d.getLabel();
                String strM99774k = m99774k(interfaceC53449i12);
                EnumC68191p textInputType = this.f126882d.getTextInputType();
                String placeholder = this.f126882d.getPlaceholder();
                String strM99773i = m99773i(interfaceC53449i1);
                Modifier.Companion companion2 = Modifier.INSTANCE;
                interfaceC3048a.mo12271u(1070062296);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f126883e) | interfaceC3048a.mo12203Q(this.f126884f);
                final InterfaceC33619x0 interfaceC33619x0 = this.f126883e;
                final C33615v0 c33615v0 = this.f126884f;
                Object objMo12199O3 = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O3 == companion.m12453a()) {
                    objMo12199O3 = new Function1() { // from class: i33.t0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C33615v0.a.C89782a.m99776n(interfaceC33619x0, c33615v0, (InterfaceC3114f0) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O3);
                }
                interfaceC3048a.mo12262r();
                C75356c.m236281d(label, C3107c.m12936a(companion2, (Function1) objMo12199O3), textInputType, strM99774k, placeholder, strM99773i, null, null, null, false, false, false, 0, null, null, null, null, null, interfaceC3048a, 0, 0, 262080);
                Object context = this.f126884f.composeView.getContext();
                InterfaceC4149x interfaceC4149x = context instanceof InterfaceC4149x ? (InterfaceC4149x) context : null;
                if (interfaceC4149x != null) {
                    AbstractC4088e0 abstractC4088e0M18719c = C4117m.m18719c(this.f126883e.getTypeAheadFlow(), null, 0L, 3, null);
                    interfaceC3048a.mo12271u(1355127628);
                    Object objMo12199O4 = interfaceC3048a.mo12199O();
                    if (objMo12199O4 == companion.m12453a()) {
                        b bVar = new b(new Function1() { // from class: i33.u0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C33615v0.a.C89782a.m99777r(interfaceC53449i12, (String) obj);
                            }
                        });
                        interfaceC3048a.mo12187I(bVar);
                        objMo12199O4 = bVar;
                    }
                    interfaceC3048a.mo12262r();
                    abstractC4088e0M18719c.m18669j(interfaceC4149x, (InterfaceC4106k0) objMo12199O4);
                }
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m99778h(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        public a(InterfaceC33619x0 interfaceC33619x0, C33615v0 c33615v0) {
            this.f126880d = interfaceC33619x0;
            this.f126881e = c33615v0;
        }

        /* renamed from: a */
        public final void m99770a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2031022811, i14, -1, "com.egcomponents.formfield.TypeaheadViewHolder.bindViewModel.<anonymous> (TypeaheadViewHolder.kt:28)");
            }
            Function0.m31514c(C76975c.m241308e(-1493513648, true, new C89782a(this.f126880d.getEgdsTextInputViewModel(), this.f126880d, this.f126881e), interfaceC3048a, 54), interfaceC3048a, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m99770a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TypeaheadViewHolder.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: i33.v0$b */
    public static final class b implements InterfaceC4106k0, FunctionAdapter {

        /* renamed from: d */
        public final /* synthetic */ Function1 f126885d;

        public b(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.f126885d = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof InterfaceC4106k0) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.m123810e(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        @NotNull
        public final Function<?> getFunctionDelegate() {
            return this.f126885d;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.view.InterfaceC4106k0
        public final /* synthetic */ void onChanged(Object obj) {
            this.f126885d.invoke(obj);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C33615v0(@NotNull ComposeView composeView) {
        super(composeView);
        Intrinsics.checkNotNullParameter(composeView, "composeView");
        this.composeView = composeView;
        composeView.setViewCompositionStrategy(InterfaceC3552y2.d.f19893b);
    }

    @Override // j23.AbstractC36073o
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public void mo616b(@NotNull InterfaceC33619x0 viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.composeView.setContent(C76975c.m241306c(-2031022811, true, new a(viewModel, this)));
    }

    @Override // j23.AbstractC36073o
    public void onViewRecycled() {
        super.onViewRecycled();
        this.composeView.disposeComposition();
    }
}

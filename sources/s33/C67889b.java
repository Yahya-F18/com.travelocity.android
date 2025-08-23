package s33;

import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.p019ui.platform.InterfaceC3552y2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import j23.AbstractC36073o;
import kotlin.C53512x1;
import kotlin.Function0;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: EGLinkViewHolder.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\n\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\t\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Ls33/b;", "Lj23/o;", "Ls33/d;", "Landroidx/compose/ui/platform/ComposeView;", "composeView", "<init>", "(Landroidx/compose/ui/platform/ComposeView;)V", "viewModel", "", "d", "(Ls33/d;)V", "e", "(Ls33/d;Landroidx/compose/runtime/a;I)V", "onViewRecycled", "()V", "Landroidx/compose/ui/platform/ComposeView;", "getComposeView", "()Landroidx/compose/ui/platform/ComposeView;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: s33.b */
/* loaded from: classes3.dex */
public final class C67889b extends AbstractC36073o<InterfaceC67891d> {

    /* renamed from: e */
    public static final int f271434e = ComposeView.f19384f;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final ComposeView composeView;

    /* compiled from: EGLinkViewHolder.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s33.b$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: e */
        public final /* synthetic */ InterfaceC67891d f271437e;

        public a(InterfaceC67891d interfaceC67891d) {
            this.f271437e = interfaceC67891d;
        }

        /* renamed from: a */
        public final void m213160a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1323225228, i14, -1, "com.egcomponents.link.EGLinkViewHolder.bindViewModel.<anonymous> (EGLinkViewHolder.kt:23)");
            }
            C67889b.this.m213159e(this.f271437e, interfaceC3048a, ComposeView.f19384f << 3);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m213160a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: EGLinkViewHolder.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s33.b$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC67891d f271438d;

        public b(InterfaceC67891d interfaceC67891d) {
            this.f271438d = interfaceC67891d;
        }

        /* renamed from: a */
        public final void m213161a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(942709347, i14, -1, "com.egcomponents.link.EGLinkViewHolder.setView.<anonymous> (EGLinkViewHolder.kt:30)");
            }
            C67894g.m213165c(this.f271438d, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m213161a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C67889b(@NotNull ComposeView composeView) {
        super(composeView);
        Intrinsics.checkNotNullParameter(composeView, "composeView");
        this.composeView = composeView;
        composeView.setViewCompositionStrategy(InterfaceC3552y2.d.f19893b);
    }

    /* renamed from: f */
    public static final Unit m213157f(C67889b c67889b, InterfaceC67891d interfaceC67891d, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        c67889b.m213159e(interfaceC67891d, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    @Override // j23.AbstractC36073o
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public void mo616b(@NotNull InterfaceC67891d viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.composeView.setContent(C76975c.m241306c(-1323225228, true, new a(viewModel)));
    }

    /* renamed from: e */
    public final void m213159e(@NotNull final InterfaceC67891d viewModel, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1479017784);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(viewModel) : interfaceC3048aMo12172C.mo12203Q(viewModel) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1479017784, i15, -1, "com.egcomponents.link.EGLinkViewHolder.setView (EGLinkViewHolder.kt:28)");
            }
            Function0.m31514c(C76975c.m241308e(942709347, true, new b(viewModel), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: s33.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C67889b.m213157f(this.f271431d, viewModel, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @Override // j23.AbstractC36073o
    public void onViewRecycled() {
        super.onViewRecycled();
        this.composeView.disposeComposition();
    }
}

package d53;

import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.p019ui.platform.InterfaceC3552y2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.C90394k1;
import com.expedia.bookings.data.DrawableResource;
import d53.C21275b;
import j23.AbstractC36073o;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p93.C59783b;
import s93.AbstractC68098a;
import x43.InterfaceViewOnClickListenerC81563b;
import xb3.AbstractC82436f;
import xb3.AbstractC82441k;
import xb3.EnumC82438h;

/* compiled from: EGViewHeadingViewHolder.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\r¨\u0006\u000e"}, m122960d2 = {"Ld53/b;", "Lj23/o;", "Ld53/d;", "Landroidx/compose/ui/platform/ComposeView;", "composeView", "<init>", "(Landroidx/compose/ui/platform/ComposeView;)V", "viewModel", "", "d", "(Ld53/d;)V", "onViewRecycled", "()V", "Landroidx/compose/ui/platform/ComposeView;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: d53.b */
/* loaded from: classes3.dex */
public final class C21275b extends AbstractC36073o<InterfaceC21277d> {

    /* renamed from: e */
    public static final int f73330e = ComposeView.f19384f;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final ComposeView composeView;

    /* compiled from: EGViewHeadingViewHolder.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: d53.b$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC21277d f73332d;

        /* renamed from: e */
        public final /* synthetic */ C21275b f73333e;

        /* compiled from: EGViewHeadingViewHolder.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: d53.b$a$a, reason: collision with other inner class name */
        public static final class C89624a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC21277d f73334d;

            /* renamed from: e */
            public final /* synthetic */ C21275b f73335e;

            public C89624a(InterfaceC21277d interfaceC21277d, C21275b c21275b) {
                this.f73334d = interfaceC21277d;
                this.f73335e = c21275b;
            }

            /* renamed from: h */
            public static final Unit m62478h(InterfaceViewOnClickListenerC81563b interfaceViewOnClickListenerC81563b, C21275b c21275b) {
                interfaceViewOnClickListenerC81563b.onClick(c21275b.composeView);
                return Unit.f159932a;
            }

            /* renamed from: g */
            public final void m62479g(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-585544645, i14, -1, "com.egcomponents.viewheading.EGViewHeadingViewHolder.bindViewModel.<anonymous>.<anonymous> (EGViewHeadingViewHolder.kt:28)");
                }
                String title = this.f73334d.getTitle();
                String subTitle = this.f73334d.getSubTitle();
                AbstractC68098a aVar = null;
                String subTitle2 = (subTitle == null || subTitle.length() == 0) ? null : this.f73334d.getSubTitle();
                final InterfaceViewOnClickListenerC81563b rightActionItem = this.f73334d.getRightActionItem();
                interfaceC3048a.mo12271u(1677509761);
                if (rightActionItem != null) {
                    final C21275b c21275b = this.f73335e;
                    String text = rightActionItem.getText();
                    AbstractC82441k.Secondary secondary = new AbstractC82441k.Secondary(EnumC82438h.f340253g);
                    DrawableResource.ResIdHolder icon = rightActionItem.getIcon();
                    AbstractC82436f leading = icon != null ? new AbstractC82436f.Leading(icon.getId(), null, 2, null) : AbstractC82436f.d.f340245d;
                    interfaceC3048a.mo12271u(1709748299);
                    boolean zMo12203Q = interfaceC3048a.mo12203Q(rightActionItem) | interfaceC3048a.mo12203Q(c21275b);
                    Object objMo12199O = interfaceC3048a.mo12199O();
                    if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function0() { // from class: d53.a
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C21275b.a.C89624a.m62478h(rightActionItem, c21275b);
                            }
                        };
                        interfaceC3048a.mo12187I(objMo12199O);
                    }
                    interfaceC3048a.mo12262r();
                    aVar = new AbstractC68098a.a(secondary, text, null, leading, false, false, false, null, (Function0) objMo12199O, 244, null);
                }
                interfaceC3048a.mo12262r();
                if (aVar == null) {
                    aVar = AbstractC68098a.b.f272388c;
                }
                C59783b.m186914c(title, false, null, subTitle2, aVar, null, 0.0f, null, interfaceC3048a, (AbstractC68098a.f272373b << 12) | 48, 228);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m62479g(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        public a(InterfaceC21277d interfaceC21277d, C21275b c21275b) {
            this.f73332d = interfaceC21277d;
            this.f73333e = c21275b;
        }

        /* renamed from: a */
        public final void m62476a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-343706032, i14, -1, "com.egcomponents.viewheading.EGViewHeadingViewHolder.bindViewModel.<anonymous> (EGViewHeadingViewHolder.kt:27)");
            }
            kotlin.Function0.m31514c(C76975c.m241308e(-585544645, true, new C89624a(this.f73332d, this.f73333e), interfaceC3048a, 54), interfaceC3048a, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m62476a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21275b(@NotNull ComposeView composeView) {
        super(composeView);
        Intrinsics.checkNotNullParameter(composeView, "composeView");
        this.composeView = composeView;
        composeView.setViewCompositionStrategy(InterfaceC3552y2.b.f19884b);
        C90394k1.m18713b(composeView, C90394k1.m18712a(composeView));
    }

    @Override // j23.AbstractC36073o
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public void mo616b(@NotNull InterfaceC21277d viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.composeView.setContent(C76975c.m241306c(-343706032, true, new a(viewModel, this)));
    }

    @Override // j23.AbstractC36073o
    public void onViewRecycled() {
        super.onViewRecycled();
        this.composeView.disposeComposition();
    }
}

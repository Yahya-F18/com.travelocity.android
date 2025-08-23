package u23;

import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.p019ui.platform.InterfaceC3552y2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.C90394k1;
import com.expedia.bookings.data.DrawableResource;
import du2.C23253c;
import j23.AbstractC36073o;
import kotlin.Function0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import u23.C74726b;
import wt2.InterfaceC80868c;

/* compiled from: EGContextualCardViewHolder.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lu23/b;", "Lj23/o;", "Lu23/d;", "Landroidx/compose/ui/platform/ComposeView;", "composeView", "<init>", "(Landroidx/compose/ui/platform/ComposeView;)V", "viewModel", "", "d", "(Lu23/d;)V", "onViewRecycled", "()V", "Landroidx/compose/ui/platform/ComposeView;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: u23.b */
/* loaded from: classes3.dex */
public final class C74726b extends AbstractC36073o<InterfaceC74728d> {

    /* renamed from: e */
    public static final int f302162e = ComposeView.f19384f;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final ComposeView composeView;

    /* compiled from: EGContextualCardViewHolder.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: u23.b$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC74728d f302164d;

        /* renamed from: e */
        public final /* synthetic */ C74726b f302165e;

        /* compiled from: EGContextualCardViewHolder.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: u23.b$a$a, reason: collision with other inner class name */
        public static final class C90167a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC74728d f302166d;

            /* renamed from: e */
            public final /* synthetic */ C74726b f302167e;

            public C90167a(InterfaceC74728d interfaceC74728d, C74726b c74726b) {
                this.f302166d = interfaceC74728d;
                this.f302167e = c74726b;
            }

            /* renamed from: h */
            public static final Unit m235008h(InterfaceC74728d interfaceC74728d, C74726b c74726b, InterfaceC80868c action) {
                Intrinsics.checkNotNullParameter(action, "action");
                interfaceC74728d.onClick(c74726b.composeView, action);
                return Unit.f159932a;
            }

            /* renamed from: g */
            public final void m235009g(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-490500468, i14, -1, "com.egcomponents.contextualcard.EGContextualCardViewHolder.bindViewModel.<anonymous>.<anonymous> (EGContextualCardViewHolder.kt:24)");
                }
                String tripItemId = this.f302166d.getTripItemId();
                if (tripItemId != null) {
                    final InterfaceC74728d interfaceC74728d = this.f302166d;
                    final C74726b c74726b = this.f302167e;
                    AbstractC46506w0.Present presentM146518b = AbstractC46506w0.INSTANCE.m146518b(interfaceC74728d.getTripViewId());
                    DrawableResource.UrlHolder placeHolder = interfaceC74728d.getPlaceHolder();
                    String url = placeHolder != null ? placeHolder.getUrl() : null;
                    if (url == null) {
                        url = "";
                    }
                    String str = url;
                    interfaceC3048a.mo12271u(1870200918);
                    boolean zMo12203Q = interfaceC3048a.mo12203Q(interfaceC74728d) | interfaceC3048a.mo12203Q(c74726b);
                    Object objMo12199O = interfaceC3048a.mo12199O();
                    if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function1() { // from class: u23.a
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C74726b.a.C90167a.m235008h(interfaceC74728d, c74726b, (InterfaceC80868c) obj);
                            }
                        };
                        interfaceC3048a.mo12187I(objMo12199O);
                    }
                    interfaceC3048a.mo12262r();
                    C23253c.m68151b(null, tripItemId, presentM146518b, null, null, null, null, false, null, null, null, str, (Function1) objMo12199O, interfaceC3048a, 0, 0, 2041);
                }
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m235009g(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        public a(InterfaceC74728d interfaceC74728d, C74726b c74726b) {
            this.f302164d = interfaceC74728d;
            this.f302165e = c74726b;
        }

        /* renamed from: a */
        public final void m235006a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1810772710, i14, -1, "com.egcomponents.contextualcard.EGContextualCardViewHolder.bindViewModel.<anonymous> (EGContextualCardViewHolder.kt:23)");
            }
            Function0.m31516e(C76975c.m241308e(-490500468, true, new C90167a(this.f302164d, this.f302165e), interfaceC3048a, 54), interfaceC3048a, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m235006a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C74726b(@NotNull ComposeView composeView) {
        super(composeView);
        Intrinsics.checkNotNullParameter(composeView, "composeView");
        this.composeView = composeView;
        composeView.setViewCompositionStrategy(InterfaceC3552y2.b.f19884b);
        C90394k1.m18713b(composeView, C90394k1.m18712a(composeView));
    }

    @Override // j23.AbstractC36073o
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public void mo616b(@NotNull InterfaceC74728d viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.composeView.setContent(C76975c.m241306c(1810772710, true, new a(viewModel, this)));
    }

    @Override // j23.AbstractC36073o
    public void onViewRecycled() {
        super.onViewRecycled();
        this.composeView.disposeComposition();
    }
}

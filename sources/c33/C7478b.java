package c33;

import android.content.Context;
import android.view.View;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.p019ui.platform.InterfaceC3552y2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.C90394k1;
import c33.C7478b;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import fu2.Action;
import fu2.C28021a0;
import j23.AbstractC36073o;
import kotlin.Function0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.EventsRecommendationRequestInput;
import md0.kt0;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: EGEventRecommendationViewHolder.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lc33/b;", "Lj23/o;", "Lc33/d;", "Landroidx/compose/ui/platform/ComposeView;", "composeView", "<init>", "(Landroidx/compose/ui/platform/ComposeView;)V", "viewModel", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lc33/d;)V", "onViewRecycled", "()V", "d", "Landroidx/compose/ui/platform/ComposeView;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: c33.b */
/* loaded from: classes3.dex */
public final class C7478b extends AbstractC36073o<InterfaceC7480d> {

    /* renamed from: e */
    public static final int f38621e = ComposeView.f19384f;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final ComposeView composeView;

    /* compiled from: EGEventRecommendationViewHolder.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: c33.b$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC7480d f38623d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC46506w0<String> f38624e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC46506w0<kt0> f38625f;

        /* compiled from: EGEventRecommendationViewHolder.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: c33.b$a$a, reason: collision with other inner class name */
        public static final class C89343a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC7480d f38626d;

            /* renamed from: e */
            public final /* synthetic */ AbstractC46506w0<String> f38627e;

            /* renamed from: f */
            public final /* synthetic */ AbstractC46506w0<kt0> f38628f;

            /* JADX WARN: Multi-variable type inference failed */
            public C89343a(InterfaceC7480d interfaceC7480d, AbstractC46506w0<String> abstractC46506w0, AbstractC46506w0<? extends kt0> abstractC46506w02) {
                this.f38626d = interfaceC7480d;
                this.f38627e = abstractC46506w0;
                this.f38628f = abstractC46506w02;
            }

            /* renamed from: h */
            public static final Unit m31358h(InterfaceC7480d interfaceC7480d, View view, Context ctx, Action action) {
                Intrinsics.checkNotNullParameter(ctx, "ctx");
                Intrinsics.checkNotNullParameter(action, "action");
                interfaceC7480d.getOpenUrl().invoke(ctx, action, view);
                return Unit.f159932a;
            }

            /* renamed from: g */
            public final void m31359g(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(847631050, i14, -1, "com.egcomponents.eventrecommendation.EGEventRecommendationViewHolder.bindViewModel.<anonymous>.<anonymous> (EGEventRecommendationViewHolder.kt:32)");
                }
                final View view = (View) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14824k());
                String tripViewId = this.f38626d.getTripViewId();
                if (tripViewId != null) {
                    AbstractC46506w0<String> abstractC46506w0 = this.f38627e;
                    AbstractC46506w0<kt0> abstractC46506w02 = this.f38628f;
                    final InterfaceC7480d interfaceC7480d = this.f38626d;
                    EventsRecommendationRequestInput eventsRecommendationRequestInput = new EventsRecommendationRequestInput(tripViewId, kt0.f194547g, abstractC46506w0, abstractC46506w02);
                    Modifier.Companion companion = Modifier.INSTANCE;
                    interfaceC3048a.mo12271u(533188287);
                    boolean zMo12203Q = interfaceC3048a.mo12203Q(interfaceC7480d) | interfaceC3048a.mo12203Q(view);
                    Object objMo12199O = interfaceC3048a.mo12199O();
                    if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function2() { // from class: c33.a
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return C7478b.a.C89343a.m31358h(interfaceC7480d, view, (Context) obj, (Action) obj2);
                            }
                        };
                        interfaceC3048a.mo12187I(objMo12199O);
                    }
                    interfaceC3048a.mo12262r();
                    C28021a0.m83437b(null, eventsRecommendationRequestInput, null, null, null, false, null, null, null, companion, (Function2) objMo12199O, interfaceC3048a, 805306368, 0, 509);
                }
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m31359g(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC7480d interfaceC7480d, AbstractC46506w0<String> abstractC46506w0, AbstractC46506w0<? extends kt0> abstractC46506w02) {
            this.f38623d = interfaceC7480d;
            this.f38624e = abstractC46506w0;
            this.f38625f = abstractC46506w02;
        }

        /* renamed from: a */
        public final void m31356a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-306395612, i14, -1, "com.egcomponents.eventrecommendation.EGEventRecommendationViewHolder.bindViewModel.<anonymous> (EGEventRecommendationViewHolder.kt:31)");
            }
            Function0.m31516e(C76975c.m241308e(847631050, true, new C89343a(this.f38623d, this.f38624e, this.f38625f), interfaceC3048a, 54), interfaceC3048a, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m31356a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7478b(@NotNull ComposeView composeView) {
        super(composeView);
        Intrinsics.checkNotNullParameter(composeView, "composeView");
        this.composeView = composeView;
        composeView.setViewCompositionStrategy(InterfaceC3552y2.b.f19884b);
        C90394k1.m18713b(composeView, C90394k1.m18712a(composeView));
    }

    @Override // j23.AbstractC36073o
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public void mo616b(@NotNull InterfaceC7480d viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.composeView.setContent(C76975c.m241306c(-306395612, true, new a(viewModel, viewModel.getTripItemId() != null ? new AbstractC46506w0.Present(viewModel.getTripItemId()) : AbstractC46506w0.a.f186573b, viewModel.getTripItemId() != null ? new AbstractC46506w0.Present(kt0.f194548h) : AbstractC46506w0.a.f186573b)));
    }

    @Override // j23.AbstractC36073o
    public void onViewRecycled() {
        super.onViewRecycled();
        this.composeView.disposeComposition();
    }
}

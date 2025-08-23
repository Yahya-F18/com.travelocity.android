package i43;

import android.content.Context;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.p019ui.platform.InterfaceC3552y2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import co2.C8472x;
import com.expediagroup.egds.components.core.composables.C18449p0;
import com.expediagroup.egds.tokens.C18518c;
import d00.TripsReviewCollectionQuery;
import dd3.AbstractC21638a;
import dd3.EnumC21639b;
import dd3.EnumC21643f;
import hz2.C33416e;
import i43.C33651c;
import j23.AbstractC36073o;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53493s2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import uz2.AbstractC76863d;

/* compiled from: EGReviewCarouselViewHolder.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u001e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Li43/c;", "Lj23/o;", "Li43/e;", "Landroidx/compose/ui/platform/ComposeView;", "composeView", "<init>", "(Landroidx/compose/ui/platform/ComposeView;)V", "viewModel", "", "e", "(Li43/e;)V", "onViewRecycled", "()V", "d", "Landroidx/compose/ui/platform/ComposeView;", "Lkotlin/Function0;", "Lkotlin/jvm/functions/Function0;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: i43.c */
/* loaded from: classes3.dex */
public final class C33651c extends AbstractC36073o<InterfaceC33653e> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final ComposeView composeView;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public Function0<? extends InterfaceC33653e> viewModel;

    /* compiled from: EGReviewCarouselViewHolder.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: i43.c$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC33653e f126999d;

        /* renamed from: e */
        public final /* synthetic */ C33651c f127000e;

        /* compiled from: EGReviewCarouselViewHolder.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: i43.c$a$a, reason: collision with other inner class name */
        public static final class C89784a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC33653e f127001d;

            /* renamed from: e */
            public final /* synthetic */ C33651c f127002e;

            /* compiled from: EGReviewCarouselViewHolder.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: i43.c$a$a$a, reason: collision with other inner class name */
            public static final class C89785a implements Function2<InterfaceC3048a, Integer, Unit> {

                /* renamed from: d */
                public final /* synthetic */ InterfaceC33653e f127003d;

                /* renamed from: e */
                public final /* synthetic */ C33651c f127004e;

                public C89785a(InterfaceC33653e interfaceC33653e, C33651c c33651c) {
                    this.f127003d = interfaceC33653e;
                    this.f127004e = c33651c;
                }

                /* renamed from: h */
                public static final Unit m99834h(InterfaceC33653e interfaceC33653e, Context context, C33651c c33651c, String it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    interfaceC33653e.getOpenUrl().invoke(context, it, c33651c.composeView);
                    return Unit.f159932a;
                }

                /* renamed from: g */
                public final void m99835g(InterfaceC3048a interfaceC3048a, int i14) {
                    if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                        interfaceC3048a.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(25577622, i14, -1, "com.egcomponents.reviews.EGReviewCarouselViewHolder.bindViewModel.<anonymous>.<anonymous>.<anonymous> (EGReviewCarouselViewHolder.kt:36)");
                    }
                    final Context context = (Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
                    AbstractC76863d abstractC76863d = (AbstractC76863d) C53493s2.m167615b(this.f127003d.getReviewCarouselFlow(), null, interfaceC3048a, 0, 1).getValue();
                    if (abstractC76863d instanceof AbstractC76863d.Error) {
                        interfaceC3048a.mo12271u(-1127051966);
                        interfaceC3048a.mo12262r();
                    } else if (abstractC76863d instanceof AbstractC76863d.Loading) {
                        interfaceC3048a.mo12271u(-1126983270);
                        Modifier modifierM7574i = C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48207M4(interfaceC3048a, C18518c.f60318b));
                        InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
                        int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                        InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                        Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7574i);
                        InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
                        Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
                        if (interfaceC3048a.mo12178E() == null) {
                            C53447i.m167447c();
                        }
                        interfaceC3048a.mo12250n();
                        if (interfaceC3048a.mo12169B()) {
                            interfaceC3048a.mo12213V(function0M14357a);
                        } else {
                            interfaceC3048a.mo12241j();
                        }
                        InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
                        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
                        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
                        Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
                        if (interfaceC3048aM167455a.mo12169B() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                            interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                            interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                        }
                        C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
                        C2044s c2044s = C2044s.f10280a;
                        C18449p0.m46231a(EnumC21643f.f74848f, EnumC21639b.f74831e, new AbstractC21638a.FillMaximumSize(0.0f, 1, null), interfaceC3048a, (AbstractC21638a.FillMaximumSize.f74825b << 6) | 54, 0);
                        interfaceC3048a.mo12244l();
                        interfaceC3048a.mo12262r();
                    } else {
                        if (!(abstractC76863d instanceof AbstractC76863d.Success)) {
                            interfaceC3048a.mo12271u(-1006190490);
                            interfaceC3048a.mo12262r();
                            throw new NoWhenBranchMatchedException();
                        }
                        interfaceC3048a.mo12271u(-1126361193);
                        TripsReviewCollectionQuery.ReviewsCarousel reviewsCarousel = (TripsReviewCollectionQuery.ReviewsCarousel) ((AbstractC76863d.Success) abstractC76863d).mo240752a();
                        interfaceC3048a.mo12271u(-1006160560);
                        boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f127003d) | interfaceC3048a.mo12203Q(context) | interfaceC3048a.mo12203Q(this.f127004e);
                        final InterfaceC33653e interfaceC33653e = this.f127003d;
                        final C33651c c33651c = this.f127004e;
                        Object objMo12199O = interfaceC3048a.mo12199O();
                        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O = new Function1() { // from class: i43.b
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return C33651c.a.C89784a.C89785a.m99834h(interfaceC33653e, context, c33651c, (String) obj);
                                }
                            };
                            interfaceC3048a.mo12187I(objMo12199O);
                        }
                        interfaceC3048a.mo12262r();
                        C8472x.m34453p(reviewsCarousel, null, (Function1) objMo12199O, interfaceC3048a, 0, 2);
                        interfaceC3048a.mo12262r();
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                    m99835g(interfaceC3048a, num.intValue());
                    return Unit.f159932a;
                }
            }

            public C89784a(InterfaceC33653e interfaceC33653e, C33651c c33651c) {
                this.f127001d = interfaceC33653e;
                this.f127002e = c33651c;
            }

            /* renamed from: a */
            public final void m99832a(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(162116833, i14, -1, "com.egcomponents.reviews.EGReviewCarouselViewHolder.bindViewModel.<anonymous>.<anonymous> (EGReviewCarouselViewHolder.kt:35)");
                }
                kotlin.Function0.m31514c(C76975c.m241308e(25577622, true, new C89785a(this.f127001d, this.f127002e), interfaceC3048a, 54), interfaceC3048a, 6);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m99832a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        public a(InterfaceC33653e interfaceC33653e, C33651c c33651c) {
            this.f126999d = interfaceC33653e;
            this.f127000e = c33651c;
        }

        /* renamed from: a */
        public final void m99831a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1395604599, i14, -1, "com.egcomponents.reviews.EGReviewCarouselViewHolder.bindViewModel.<anonymous> (EGReviewCarouselViewHolder.kt:34)");
            }
            C33416e.f126056a.m99020b(C76975c.m241308e(162116833, true, new C89784a(this.f126999d, this.f127000e), interfaceC3048a, 54), interfaceC3048a, (C33416e.f126058c << 3) | 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m99831a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: EGReviewCarouselViewHolder.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: i43.c$b */
    public static final class b implements Function0 {

        /* renamed from: d */
        public static final b f127005d = new b();

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void invoke() {
            return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C33651c(@NotNull ComposeView composeView) {
        super(composeView);
        Intrinsics.checkNotNullParameter(composeView, "composeView");
        this.composeView = composeView;
        this.viewModel = b.f127005d;
        composeView.setViewCompositionStrategy(InterfaceC3552y2.d.f19893b);
    }

    @Override // j23.AbstractC36073o
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public void mo616b(@NotNull final InterfaceC33653e viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.viewModel = new Function0() { // from class: i43.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C33651c.m99829f(viewModel);
            }
        };
        this.composeView.setContent(C76975c.m241306c(-1395604599, true, new a(viewModel, this)));
    }

    @Override // j23.AbstractC36073o
    public void onViewRecycled() {
        super.onViewRecycled();
        this.composeView.disposeComposition();
    }

    /* renamed from: f */
    public static final InterfaceC33653e m99829f(InterfaceC33653e interfaceC33653e) {
        return interfaceC33653e;
    }
}

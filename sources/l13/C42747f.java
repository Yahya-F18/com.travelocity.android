package l13;

import android.content.res.Resources;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import b23.AbstractC5920q0;
import b23.C5910l0;
import c23.C7437d;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import f23.InterfaceC26302c;
import g23.MigrationParams;
import j03.IdentityLayoutQuery;
import j03.InterfaceC35906e;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import o03.ClickstreamAnalyticsData;
import o03.Layout;
import org.jetbrains.annotations.NotNull;
import r03.C63530c;
import t03.AbstractC71317s;
import t03.C71306h;
import v03.InterfaceC77001g;
import v03.InterfaceC77010p;
import xv3.InterfaceC84103o0;

/* compiled from: LoadData.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0015\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0017\u0010\b\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\b\u0010\u0007\u001a%\u0010\f\u001a\u00020\u00022\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e²\u0006\u0012\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\nX\u008a\u0084\u0002"}, m122960d2 = {"Lf23/c;", "viewModel", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lf23/c;Landroidx/compose/runtime/a;I)V", "", PhoneLaunchActivity.TAG, "(Lf23/c;)Z", "d", "Lt03/s;", "Lj03/c$b;", "viewState", "e", "(Lt03/s;Lf23/c;Landroidx/compose/runtime/a;I)V", "ui_release"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: l13.f */
/* loaded from: classes3.dex */
public final class C42747f {

    /* compiled from: LoadData.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lb23/q0;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lb23/q0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: l13.f$a */
    public static final class a extends Lambda implements Function1<AbstractC5920q0, Unit> {

        /* renamed from: d */
        public static final a f170404d = new a();

        public a() {
            super(1);
        }

        /* renamed from: a */
        public final void m134707a(@NotNull AbstractC5920q0 it) {
            Intrinsics.checkNotNullParameter(it, "it");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC5920q0 abstractC5920q0) {
            m134707a(abstractC5920q0);
            return Unit.f159932a;
        }
    }

    /* compiled from: LoadData.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @DebugMetadata(m123674c = "com.eg.universal_login.ui.common.component.composition.LoadDataKt$LoadData$2", m123675f = "LoadData.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: l13.f$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f170405d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC26302c f170406e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC26302c interfaceC26302c, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f170406e = interfaceC26302c;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new b(this.f170406e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            C23268a.m68194g();
            if (this.f170405d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f170406e.mo78080k1();
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: LoadData.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lb23/q0;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lb23/q0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: l13.f$c */
    public static final class c extends Lambda implements Function1<AbstractC5920q0, Unit> {

        /* renamed from: d */
        public static final c f170407d = new c();

        public c() {
            super(1);
        }

        /* renamed from: a */
        public final void m134708a(@NotNull AbstractC5920q0 it) {
            Intrinsics.checkNotNullParameter(it, "it");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC5920q0 abstractC5920q0) {
            m134708a(abstractC5920q0);
            return Unit.f159932a;
        }
    }

    /* compiled from: LoadData.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: l13.f$d */
    public static final class d extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC26302c f170408d;

        /* renamed from: e */
        public final /* synthetic */ int f170409e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(InterfaceC26302c interfaceC26302c, int i14) {
            super(2);
            this.f170408d = interfaceC26302c;
            this.f170409e = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            C42747f.m134701a(this.f170408d, interfaceC3048a, C53512x1.m167679a(this.f170409e | 1));
        }
    }

    /* compiled from: LoadData.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: l13.f$e */
    public static final class e extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC71317s<IdentityLayoutQuery.Data> f170410d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC26302c f170411e;

        /* renamed from: f */
        public final /* synthetic */ int f170412f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(AbstractC71317s<IdentityLayoutQuery.Data> abstractC71317s, InterfaceC26302c interfaceC26302c, int i14) {
            super(2);
            this.f170410d = abstractC71317s;
            this.f170411e = interfaceC26302c;
            this.f170412f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C42747f.m134705e(this.f170410d, this.f170411e, interfaceC3048a, C53512x1.m167679a(this.f170412f | 1));
        }
    }

    /* renamed from: a */
    public static final void m134701a(@NotNull InterfaceC26302c viewModel, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
        int i15;
        Function1<AbstractC5920q0, Unit> function1M31249q3;
        IdentityLayoutQuery.IdentityLayout identityLayout;
        Function1<AbstractC5920q0, Unit> function1M31249q32;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2075035918);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(viewModel) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 11) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2075035918, i15, -1, "com.eg.universal_login.ui.common.component.composition.LoadData (LoadData.kt:18)");
            }
            if (m134706f(viewModel)) {
                interfaceC3048aMo12172C.mo12197N(2098980786);
                Layout layout = viewModel.getLayout();
                Intrinsics.m123812g(layout);
                C7437d navigationViewModel = viewModel.getNavigationViewModel();
                if (navigationViewModel == null || (function1M31249q32 = navigationViewModel.m31249q3()) == null) {
                    function1M31249q32 = a.f170404d;
                }
                C42742a.m134681a(layout, viewModel, function1M31249q32, interfaceC3048aMo12172C, ((i15 << 3) & 112) | 8);
                interfaceC3048aMo12172C.mo12221Z();
            } else if (viewModel.getScreenContext() != null) {
                interfaceC3048aMo12172C.mo12197N(2098981047);
                Unit unit = null;
                InterfaceC53426d3 interfaceC53426d3M167615b = C53493s2.m167615b(viewModel.getViewState(), null, interfaceC3048aMo12172C, 8, 1);
                C90423g0.m167427g(Boolean.TRUE, new b(viewModel, null), interfaceC3048aMo12172C, 70);
                AbstractC71317s<IdentityLayoutQuery.Data> abstractC71317sM134702b = m134702b(interfaceC53426d3M167615b);
                if (abstractC71317sM134702b instanceof AbstractC71317s.Loading) {
                    interfaceC3048aMo12172C.mo12197N(2098981279);
                    C42749h.m134710a(interfaceC3048aMo12172C, 0);
                    interfaceC3048aMo12172C.mo12221Z();
                } else if (abstractC71317sM134702b instanceof AbstractC71317s.Error) {
                    interfaceC3048aMo12172C.mo12197N(2098981333);
                    C42748g.m134709a(viewModel, interfaceC3048aMo12172C, i15 & 14);
                    interfaceC3048aMo12172C.mo12221Z();
                } else if (abstractC71317sM134702b instanceof AbstractC71317s.Success) {
                    interfaceC3048aMo12172C.mo12197N(2098981408);
                    IdentityLayoutQuery.Data dataMo223021a = m134702b(interfaceC53426d3M167615b).mo223021a();
                    Layout layoutM197842n = (dataMo223021a == null || (identityLayout = dataMo223021a.getIdentityLayout()) == null) ? null : C63530c.m197842n(identityLayout);
                    interfaceC3048aMo12172C.mo12197N(2098981525);
                    if (layoutM197842n != null) {
                        C7437d navigationViewModel2 = viewModel.getNavigationViewModel();
                        if (navigationViewModel2 == null || (function1M31249q3 = navigationViewModel2.m31249q3()) == null) {
                            function1M31249q3 = c.f170407d;
                        }
                        int i16 = 8 | ((i15 << 3) & 112);
                        C42742a.m134681a(layoutM197842n, viewModel, function1M31249q3, interfaceC3048aMo12172C, i16);
                        m134705e(m134702b(interfaceC53426d3M167615b), viewModel, interfaceC3048aMo12172C, i16);
                        unit = Unit.f159932a;
                    }
                    interfaceC3048aMo12172C.mo12221Z();
                    if (unit == null) {
                        C42748g.m134709a(viewModel, interfaceC3048aMo12172C, i15 & 14);
                    }
                    interfaceC3048aMo12172C.mo12221Z();
                } else {
                    interfaceC3048aMo12172C.mo12197N(2098981958);
                    interfaceC3048aMo12172C.mo12221Z();
                }
                interfaceC3048aMo12172C.mo12221Z();
            } else {
                interfaceC3048aMo12172C.mo12197N(2098981986);
                viewModel.mo78087s1(new C5910l0());
                C42748g.m134709a(viewModel, interfaceC3048aMo12172C, i15 & 14);
                interfaceC3048aMo12172C.mo12221Z();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new d(viewModel, i14));
        }
    }

    /* renamed from: b */
    public static final AbstractC71317s<IdentityLayoutQuery.Data> m134702b(InterfaceC53426d3<? extends AbstractC71317s<IdentityLayoutQuery.Data>> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: d */
    public static final boolean m134704d(InterfaceC26302c interfaceC26302c) {
        MigrationParams migrationParams = interfaceC26302c.getMigrationParams();
        String migrationContext = migrationParams != null ? migrationParams.getMigrationContext() : null;
        if (migrationContext != null && migrationContext.length() != 0) {
            return false;
        }
        MigrationParams migrationParams2 = interfaceC26302c.getMigrationParams();
        String migrationStepIdentifier = migrationParams2 != null ? migrationParams2.getMigrationStepIdentifier() : null;
        return migrationStepIdentifier == null || migrationStepIdentifier.length() == 0;
    }

    /* renamed from: e */
    public static final void m134705e(AbstractC71317s<IdentityLayoutQuery.Data> abstractC71317s, InterfaceC26302c interfaceC26302c, InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1476876837);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1476876837, i14, -1, "com.eg.universal_login.ui.common.component.composition.trackClickSteamLoadEventForInitialScreen (LoadData.kt:81)");
        }
        IdentityLayoutQuery.Data dataMo223021a = abstractC71317s.mo223021a();
        ClickstreamAnalyticsData clickstreamAnalyticsDataM197829a = C63530c.m197829a(dataMo223021a != null ? dataMo223021a.getIdentityLayout() : null);
        if (clickstreamAnalyticsDataM197829a != null) {
            interfaceC26302c.mo78087s1(new C71306h(clickstreamAnalyticsDataM197829a));
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new e(abstractC71317s, interfaceC26302c, i14));
        }
    }

    /* renamed from: f */
    public static final boolean m134706f(@NotNull InterfaceC26302c viewModel) {
        InterfaceC35906e networkingModule;
        InterfaceC77010p pageLocationProvider;
        InterfaceC35906e networkingModule2;
        InterfaceC77001g contextInputProvider;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        C7437d navigationViewModel = viewModel.getNavigationViewModel();
        boolean zMo241380a = (navigationViewModel == null || (networkingModule2 = navigationViewModel.getNetworkingModule()) == null || (contextInputProvider = networkingModule2.getContextInputProvider()) == null) ? false : contextInputProvider.mo241380a();
        C7437d navigationViewModel2 = viewModel.getNavigationViewModel();
        return viewModel.getLayout() != null && (!(zMo241380a || ((navigationViewModel2 == null || (networkingModule = navigationViewModel2.getNetworkingModule()) == null || (pageLocationProvider = networkingModule.getPageLocationProvider()) == null) ? false : pageLocationProvider.mo241397c())) || viewModel.getScreenContext() == null) && m134704d(viewModel);
    }
}

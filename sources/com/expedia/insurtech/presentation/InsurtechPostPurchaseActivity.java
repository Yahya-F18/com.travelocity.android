package com.expedia.insurtech.presentation;

import android.content.Context;
import android.os.Bundle;
import androidx.compose.foundation.C2654u;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.material.C2740g;
import androidx.compose.material.C2774l3;
import androidx.compose.material.C2821u2;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC1524s;
import androidx.view.C4092f1;
import androidx.view.C4095g1;
import androidx.view.C4098h1;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.utils.theme.AppThemeKt;
import com.expedia.insurtech.presentation.composables.InsurtechToolbarKt;
import com.expedia.insurtech.presentation.composables.viewModel.InsurtechPostPurchaseActivityViewModel;
import com.expedia.insurtech.utils.InsurtechNavigator;
import com.expedia.insurtech.utils.InsurtechNavigatorKt;
import com.expedia.insurtech.utils.InsurtechTestTagsKt;
import com.expediagroup.egds.tokens.C18518c;
import db3.C21571b;
import db3.C21574e;
import db3.C21584o;
import db3.EGDSColorTheme;
import eb3.C24469a;
import hz2.C33416e;
import kotlin.AbstractC33737j0;
import kotlin.C33721b0;
import kotlin.C53482q;
import kotlin.C53504v1;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p163d.C21021e;
import p338j7.C36208j;
import p658v0.C76975c;
import p658v0.InterfaceC76973a;
import p692w4.AbstractC78835a;
import vj0.InterfaceC77835d;

/* compiled from: InsurtechPostPurchaseActivity.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 72\u00020\u0001:\u00017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0003¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0014\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0012\u0010\u0013R\"\u0010\u0016\u001a\u00020\u00158\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010\u001d\u001a\u00020\u001c8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010$\u001a\u00020#8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001b\u0010/\u001a\u00020*8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\"\u00101\u001a\u0002008\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106¨\u00068²\u0006\u000e\u0010\u0005\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002²\u0006\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u00068\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lcom/expedia/insurtech/presentation/InsurtechPostPurchaseActivity;", "Lcom/expedia/bookings/androidcommon/ui/AbstractAppCompatActivity;", "<init>", "()V", "", "hideBackButton", "", "toolbarTitle", "", "PostPurchaseToolbar", "(ZLjava/lang/String;Landroidx/compose/runtime/a;I)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "tripId", "lob", "source", "PostPurchaseContent$insurtech_release", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "PostPurchaseContent", "Lcom/expedia/insurtech/utils/InsurtechNavigator;", "insurtechNavigator", "Lcom/expedia/insurtech/utils/InsurtechNavigator;", "getInsurtechNavigator", "()Lcom/expedia/insurtech/utils/InsurtechNavigator;", "setInsurtechNavigator", "(Lcom/expedia/insurtech/utils/InsurtechNavigator;)V", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "endPointProvider", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "getEndPointProvider", "()Lcom/expedia/bookings/server/EndpointProviderInterface;", "setEndPointProvider", "(Lcom/expedia/bookings/server/EndpointProviderInterface;)V", "Li7/b0;", "navController", "Li7/b0;", "getNavController", "()Li7/b0;", "setNavController", "(Li7/b0;)V", "Lcom/expedia/insurtech/presentation/composables/viewModel/InsurtechPostPurchaseActivityViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/expedia/insurtech/presentation/composables/viewModel/InsurtechPostPurchaseActivityViewModel;", "viewModel", "Lvj0/d;", "signalProvider", "Lvj0/d;", "getSignalProvider", "()Lvj0/d;", "setSignalProvider", "(Lvj0/d;)V", "Companion", "insurtech_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class InsurtechPostPurchaseActivity extends Hilt_InsurtechPostPurchaseActivity {

    @NotNull
    public static final String LOB = "lob";

    @NotNull
    public static final String SOURCE = "source";

    @NotNull
    public static final String TRIP_ID = "tripId";
    public EndpointProviderInterface endPointProvider;
    public InsurtechNavigator insurtechNavigator;
    public C33721b0 navController;
    public InterfaceC77835d signalProvider;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel;
    public static final int $stable = 8;

    public InsurtechPostPurchaseActivity() {
        final Function0 function0 = null;
        this.viewModel = new C4092f1(Reflection.m123839c(InsurtechPostPurchaseActivityViewModel.class), new Function0<C4098h1>() { // from class: com.expedia.insurtech.presentation.InsurtechPostPurchaseActivity$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C4098h1 invoke() {
                return this.getViewModelStore();
            }
        }, new Function0<C4095g1.c>() { // from class: com.expedia.insurtech.presentation.InsurtechPostPurchaseActivity$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C4095g1.c invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new Function0<AbstractC78835a>() { // from class: com.expedia.insurtech.presentation.InsurtechPostPurchaseActivity$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final AbstractC78835a invoke() {
                AbstractC78835a abstractC78835a;
                Function0 function02 = function0;
                return (function02 == null || (abstractC78835a = (AbstractC78835a) function02.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : abstractC78835a;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean PostPurchaseContent$lambda$1(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void PostPurchaseContent$lambda$2(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String PostPurchaseContent$lambda$4(InterfaceC53449i1<String> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PostPurchaseContent$lambda$7(InsurtechPostPurchaseActivity insurtechPostPurchaseActivity, String str, String str2, String str3, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        insurtechPostPurchaseActivity.PostPurchaseContent$insurtech_release(str, str2, str3, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void PostPurchaseToolbar(final boolean z14, final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(373321981);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(this) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(373321981, i15, -1, "com.expedia.insurtech.presentation.InsurtechPostPurchaseActivity.PostPurchaseToolbar (InsurtechPostPurchaseActivity.kt:157)");
            }
            if (z14) {
                interfaceC3048aMo12172C.mo12271u(-872127591);
                Function2<InterfaceC3048a, Integer, Unit> function2M280012getLambda1$insurtech_release = ComposableSingletons$InsurtechPostPurchaseActivityKt.INSTANCE.m280012getLambda1$insurtech_release();
                C21574e c21574e = C21574e.f74567a;
                int i16 = C21574e.f74568b;
                C2740g.m10823d(function2M280012getLambda1$insurtech_release, null, null, null, c21574e.m63399a(interfaceC3048aMo12172C, i16).m11288n(), c21574e.m63399a(interfaceC3048aMo12172C, i16).m11283i(), C18518c.f60317a.m48380i4(interfaceC3048aMo12172C, C18518c.f60318b), interfaceC3048aMo12172C, 390, 10);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-872117770);
                interfaceC3048aMo12172C.mo12271u(-872116561);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(this);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: com.expedia.insurtech.presentation.b
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return InsurtechPostPurchaseActivity.PostPurchaseToolbar$lambda$9$lambda$8(this.f53101d);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                InsurtechToolbarKt.InsurtechToolbar(null, null, str, (Function0) objMo12199O, interfaceC3048aMo12172C, (i15 << 3) & 896, 3);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.insurtech.presentation.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return InsurtechPostPurchaseActivity.PostPurchaseToolbar$lambda$10(this.f53102d, z14, str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PostPurchaseToolbar$lambda$10(InsurtechPostPurchaseActivity insurtechPostPurchaseActivity, boolean z14, String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        insurtechPostPurchaseActivity.PostPurchaseToolbar(z14, str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PostPurchaseToolbar$lambda$9$lambda$8(InsurtechPostPurchaseActivity insurtechPostPurchaseActivity) {
        if (!insurtechPostPurchaseActivity.getNavController().m100283f0()) {
            insurtechPostPurchaseActivity.getOnBackPressedDispatcher().m4808l();
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InsurtechPostPurchaseActivityViewModel getViewModel() {
        return (InsurtechPostPurchaseActivityViewModel) this.viewModel.getValue();
    }

    public final void PostPurchaseContent$insurtech_release(@NotNull final String tripId, @NotNull final String lob, @NotNull final String source, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        Intrinsics.checkNotNullParameter(lob, "lob");
        Intrinsics.checkNotNullParameter(source, "source");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1756247227);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(tripId) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(lob) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(source) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(this) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1756247227, i15, -1, "com.expedia.insurtech.presentation.InsurtechPostPurchaseActivity.PostPurchaseContent (InsurtechPostPurchaseActivity.kt:99)");
            }
            setNavController(C36208j.m108295e(new AbstractC33737j0[0], interfaceC3048aMo12172C, 0));
            final Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            interfaceC3048aMo12172C.mo12271u(-865573283);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-865571259);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53513x2.m167685f(null, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            final InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            Unit unit = Unit.f159932a;
            interfaceC3048aMo12172C.mo12271u(-865568737);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(this);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new InsurtechPostPurchaseActivity$PostPurchaseContent$1$1(this, interfaceC53449i12, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(unit, (Function2) objMo12199O3, interfaceC3048aMo12172C, 6);
            AppThemeKt.AppTheme(C76975c.m241308e(164711654, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.insurtech.presentation.InsurtechPostPurchaseActivity$PostPurchaseContent$2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                    invoke(interfaceC3048a2, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC3048a interfaceC3048a2, int i16) {
                    EGDSColorTheme eGDSColorThemeM63419a;
                    if ((i16 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                        interfaceC3048a2.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(164711654, i16, -1, "com.expedia.insurtech.presentation.InsurtechPostPurchaseActivity.PostPurchaseContent.<anonymous> (InsurtechPostPurchaseActivity.kt:113)");
                    }
                    if (C2654u.m10476a(interfaceC3048a2, 0)) {
                        interfaceC3048a2.mo12271u(-1384160373);
                        eGDSColorThemeM63419a = C21571b.m63344a(interfaceC3048a2, 0);
                    } else {
                        interfaceC3048a2.mo12271u(-1384159636);
                        eGDSColorThemeM63419a = C21584o.m63419a(interfaceC3048a2, 0);
                    }
                    interfaceC3048a2.mo12262r();
                    EGDSColorTheme eGDSColorTheme = eGDSColorThemeM63419a;
                    final InsurtechPostPurchaseActivity insurtechPostPurchaseActivity = this.this$0;
                    final InterfaceC53449i1<String> interfaceC53449i13 = interfaceC53449i12;
                    final InterfaceC53449i1<Boolean> interfaceC53449i14 = interfaceC53449i1;
                    final String str = tripId;
                    final String str2 = lob;
                    final String str3 = source;
                    final Context context2 = context;
                    C24469a.m72288b(eGDSColorTheme, null, false, C76975c.m241308e(-1843758515, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.insurtech.presentation.InsurtechPostPurchaseActivity$PostPurchaseContent$2.1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a3, Integer num) {
                            invoke(interfaceC3048a3, num.intValue());
                            return Unit.f159932a;
                        }

                        public final void invoke(InterfaceC3048a interfaceC3048a3, int i17) {
                            if ((i17 & 3) == 2 && interfaceC3048a3.mo12229d()) {
                                interfaceC3048a3.mo12256p();
                                return;
                            }
                            if (C3049b.m12463J()) {
                                C3049b.m12472S(-1843758515, i17, -1, "com.expedia.insurtech.presentation.InsurtechPostPurchaseActivity.PostPurchaseContent.<anonymous>.<anonymous> (InsurtechPostPurchaseActivity.kt:115)");
                            }
                            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null), InsurtechTestTagsKt.INSURTECH_ROOT);
                            final InsurtechPostPurchaseActivity insurtechPostPurchaseActivity2 = insurtechPostPurchaseActivity;
                            final InterfaceC53449i1<String> interfaceC53449i15 = interfaceC53449i13;
                            final InterfaceC53449i1<Boolean> interfaceC53449i16 = interfaceC53449i14;
                            InterfaceC76973a interfaceC76973aM241308e = C76975c.m241308e(1432402664, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.insurtech.presentation.InsurtechPostPurchaseActivity.PostPurchaseContent.2.1.1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a4, Integer num) {
                                    invoke(interfaceC3048a4, num.intValue());
                                    return Unit.f159932a;
                                }

                                public final void invoke(InterfaceC3048a interfaceC3048a4, int i18) {
                                    if ((i18 & 3) == 2 && interfaceC3048a4.mo12229d()) {
                                        interfaceC3048a4.mo12256p();
                                        return;
                                    }
                                    if (C3049b.m12463J()) {
                                        C3049b.m12472S(1432402664, i18, -1, "com.expedia.insurtech.presentation.InsurtechPostPurchaseActivity.PostPurchaseContent.<anonymous>.<anonymous>.<anonymous> (InsurtechPostPurchaseActivity.kt:118)");
                                    }
                                    String strPostPurchaseContent$lambda$4 = InsurtechPostPurchaseActivity.PostPurchaseContent$lambda$4(interfaceC53449i15);
                                    insurtechPostPurchaseActivity2.PostPurchaseToolbar(InsurtechPostPurchaseActivity.PostPurchaseContent$lambda$1(interfaceC53449i16), strPostPurchaseContent$lambda$4, interfaceC3048a4, 0);
                                    if (C3049b.m12463J()) {
                                        C3049b.m12471R();
                                    }
                                }
                            }, interfaceC3048a3, 54);
                            final InsurtechPostPurchaseActivity insurtechPostPurchaseActivity3 = insurtechPostPurchaseActivity;
                            final String str4 = str;
                            final String str5 = str2;
                            final String str6 = str3;
                            final Context context3 = context2;
                            final InterfaceC53449i1<Boolean> interfaceC53449i17 = interfaceC53449i14;
                            C2821u2.m11207a(modifierM15206a, null, interfaceC76973aM241308e, null, null, null, 0, false, null, false, null, 0.0f, 0L, 0L, 0L, 0L, 0L, C76975c.m241308e(-1668532785, true, new Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.insurtech.presentation.InsurtechPostPurchaseActivity.PostPurchaseContent.2.1.2
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a4, Integer num) {
                                    invoke(interfaceC2006f1, interfaceC3048a4, num.intValue());
                                    return Unit.f159932a;
                                }

                                public final void invoke(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a4, int i18) {
                                    Intrinsics.checkNotNullParameter(it, "it");
                                    if ((i18 & 6) == 0) {
                                        i18 |= interfaceC3048a4.mo12268t(it) ? 4 : 2;
                                    }
                                    if ((i18 & 19) == 18 && interfaceC3048a4.mo12229d()) {
                                        interfaceC3048a4.mo12256p();
                                        return;
                                    }
                                    if (C3049b.m12463J()) {
                                        C3049b.m12472S(-1668532785, i18, -1, "com.expedia.insurtech.presentation.InsurtechPostPurchaseActivity.PostPurchaseContent.<anonymous>.<anonymous>.<anonymous> (InsurtechPostPurchaseActivity.kt:120)");
                                    }
                                    Modifier modifierM15206a2 = C3519q2.m15206a(C1998d1.m7347j(Modifier.INSTANCE, it), InsurtechTestTagsKt.INSURTECH_SURFACE);
                                    final InsurtechPostPurchaseActivity insurtechPostPurchaseActivity4 = insurtechPostPurchaseActivity3;
                                    final String str7 = str4;
                                    final String str8 = str5;
                                    final String str9 = str6;
                                    final Context context4 = context3;
                                    final InterfaceC53449i1<Boolean> interfaceC53449i18 = interfaceC53449i17;
                                    C2774l3.m10993a(modifierM15206a2, null, 0L, 0L, null, 0.0f, C76975c.m241308e(1878294035, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.insurtech.presentation.InsurtechPostPurchaseActivity.PostPurchaseContent.2.1.2.1
                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a5, Integer num) {
                                            invoke(interfaceC3048a5, num.intValue());
                                            return Unit.f159932a;
                                        }

                                        public final void invoke(InterfaceC3048a interfaceC3048a5, int i19) {
                                            if ((i19 & 3) == 2 && interfaceC3048a5.mo12229d()) {
                                                interfaceC3048a5.mo12256p();
                                                return;
                                            }
                                            if (C3049b.m12463J()) {
                                                C3049b.m12472S(1878294035, i19, -1, "com.expedia.insurtech.presentation.InsurtechPostPurchaseActivity.PostPurchaseContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (InsurtechPostPurchaseActivity.kt:123)");
                                            }
                                            C33416e c33416e = C33416e.f126056a;
                                            final InsurtechPostPurchaseActivity insurtechPostPurchaseActivity5 = insurtechPostPurchaseActivity4;
                                            final String str10 = str7;
                                            final String str11 = str8;
                                            final String str12 = str9;
                                            final Context context5 = context4;
                                            final InterfaceC53449i1<Boolean> interfaceC53449i19 = interfaceC53449i18;
                                            c33416e.m99020b(C76975c.m241308e(-1830018197, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.insurtech.presentation.InsurtechPostPurchaseActivity.PostPurchaseContent.2.1.2.1.1

                                                /* compiled from: InsurtechPostPurchaseActivity.kt */
                                                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                                                @SourceDebugExtension
                                                /* renamed from: com.expedia.insurtech.presentation.InsurtechPostPurchaseActivity$PostPurchaseContent$2$1$2$1$1$1, reason: invalid class name and collision with other inner class name */
                                                public static final class C895101 implements Function2<InterfaceC3048a, Integer, Unit> {
                                                    final /* synthetic */ Context $context;
                                                    final /* synthetic */ InterfaceC53449i1<Boolean> $hideBackButton$delegate;
                                                    final /* synthetic */ String $lob;
                                                    final /* synthetic */ String $source;
                                                    final /* synthetic */ String $tripId;
                                                    final /* synthetic */ InsurtechPostPurchaseActivity this$0;

                                                    public C895101(String str, String str2, String str3, InsurtechPostPurchaseActivity insurtechPostPurchaseActivity, Context context, InterfaceC53449i1<Boolean> interfaceC53449i1) {
                                                        this.$tripId = str;
                                                        this.$lob = str2;
                                                        this.$source = str3;
                                                        this.this$0 = insurtechPostPurchaseActivity;
                                                        this.$context = context;
                                                        this.$hideBackButton$delegate = interfaceC53449i1;
                                                    }

                                                    /* JADX INFO: Access modifiers changed from: private */
                                                    public static final Unit invoke$lambda$1$lambda$0(InsurtechPostPurchaseActivity insurtechPostPurchaseActivity, Context context, String url) {
                                                        Intrinsics.checkNotNullParameter(url, "url");
                                                        insurtechPostPurchaseActivity.getInsurtechNavigator().navigateToTripsDeeplink$insurtech_release(url, context);
                                                        return Unit.f159932a;
                                                    }

                                                    /* JADX INFO: Access modifiers changed from: private */
                                                    public static final Unit invoke$lambda$3$lambda$2(InsurtechPostPurchaseActivity insurtechPostPurchaseActivity, Context context, String webViewUrl) {
                                                        Intrinsics.checkNotNullParameter(webViewUrl, "webViewUrl");
                                                        insurtechPostPurchaseActivity.getInsurtechNavigator().redirectToPostPurchaseWebView$insurtech_release(context, webViewUrl);
                                                        insurtechPostPurchaseActivity.finish();
                                                        return Unit.f159932a;
                                                    }

                                                    /* JADX INFO: Access modifiers changed from: private */
                                                    public static final Unit invoke$lambda$5$lambda$4(InsurtechPostPurchaseActivity insurtechPostPurchaseActivity) {
                                                        insurtechPostPurchaseActivity.getViewModel().stopInsurtechPostPurchasePerformanceTracker$insurtech_release();
                                                        return Unit.f159932a;
                                                    }

                                                    /* JADX INFO: Access modifiers changed from: private */
                                                    public static final Unit invoke$lambda$7$lambda$6(InterfaceC53449i1 interfaceC53449i1) {
                                                        InsurtechPostPurchaseActivity.PostPurchaseContent$lambda$2(interfaceC53449i1, true);
                                                        return Unit.f159932a;
                                                    }

                                                    @Override // kotlin.jvm.functions.Function2
                                                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                                                        invoke(interfaceC3048a, num.intValue());
                                                        return Unit.f159932a;
                                                    }

                                                    public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                                                        if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                                                            interfaceC3048a.mo12256p();
                                                            return;
                                                        }
                                                        if (C3049b.m12463J()) {
                                                            C3049b.m12472S(2024220715, i14, -1, "com.expedia.insurtech.presentation.InsurtechPostPurchaseActivity.PostPurchaseContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (InsurtechPostPurchaseActivity.kt:127)");
                                                        }
                                                        String str = this.$tripId;
                                                        String str2 = this.$lob;
                                                        String str3 = this.$source;
                                                        String strPaymentModuleUrl$insurtech_release = this.this$0.getViewModel().paymentModuleUrl$insurtech_release(this.$tripId, this.$lob);
                                                        C33721b0 navController = this.this$0.getNavController();
                                                        interfaceC3048a.mo12271u(71933188);
                                                        boolean zMo12203Q = interfaceC3048a.mo12203Q(this.this$0) | interfaceC3048a.mo12203Q(this.$context);
                                                        final InsurtechPostPurchaseActivity insurtechPostPurchaseActivity = this.this$0;
                                                        final Context context = this.$context;
                                                        Object objMo12199O = interfaceC3048a.mo12199O();
                                                        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                                                            objMo12199O = 
                                                            /*  JADX ERROR: Method code generation error
                                                                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0062: CONSTRUCTOR (r10v1 'objMo12199O' java.lang.Object) = 
                                                                  (r7v2 'insurtechPostPurchaseActivity' com.expedia.insurtech.presentation.InsurtechPostPurchaseActivity A[DONT_INLINE])
                                                                  (r8v0 'context' android.content.Context A[DONT_INLINE])
                                                                 A[MD:(com.expedia.insurtech.presentation.InsurtechPostPurchaseActivity, android.content.Context):void (m)] (LINE:13) call: com.expedia.insurtech.presentation.e.<init>(com.expedia.insurtech.presentation.InsurtechPostPurchaseActivity, android.content.Context):void type: CONSTRUCTOR in method: com.expedia.insurtech.presentation.InsurtechPostPurchaseActivity.PostPurchaseContent.2.1.2.1.1.1.invoke(androidx.compose.runtime.a, int):void, file: classes5.dex
                                                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                                                	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                                                	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                                                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:298)
                                                                	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:277)
                                                                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:410)
                                                                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
                                                                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
                                                                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                                                                	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                                                                	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                                                	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                                                                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.expedia.insurtech.presentation.e, state: NOT_LOADED
                                                                	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:304)
                                                                	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                                                	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                                                	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                                                	... 25 more
                                                                */
                                                            /*
                                                                Method dump skipped, instructions count: 255
                                                                To view this dump add '--comments-level debug' option
                                                            */
                                                            throw new UnsupportedOperationException("Method not decompiled: com.expedia.insurtech.presentation.InsurtechPostPurchaseActivity$PostPurchaseContent$2.C158701.AnonymousClass2.AnonymousClass1.C895091.C895101.invoke(androidx.compose.runtime.a, int):void");
                                                        }
                                                    }

                                                    @Override // kotlin.jvm.functions.Function2
                                                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a6, Integer num) {
                                                        invoke(interfaceC3048a6, num.intValue());
                                                        return Unit.f159932a;
                                                    }

                                                    public final void invoke(InterfaceC3048a interfaceC3048a6, int i24) {
                                                        if ((i24 & 3) == 2 && interfaceC3048a6.mo12229d()) {
                                                            interfaceC3048a6.mo12256p();
                                                            return;
                                                        }
                                                        if (C3049b.m12463J()) {
                                                            C3049b.m12472S(-1830018197, i24, -1, "com.expedia.insurtech.presentation.InsurtechPostPurchaseActivity.PostPurchaseContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (InsurtechPostPurchaseActivity.kt:124)");
                                                        }
                                                        C53482q.m167585a(InsurtechNavigatorKt.getLocalInsurtechNavigator().m167645d(insurtechPostPurchaseActivity5.getInsurtechNavigator()), C76975c.m241308e(2024220715, true, new C895101(str10, str11, str12, insurtechPostPurchaseActivity5, context5, interfaceC53449i19), interfaceC3048a6, 54), interfaceC3048a6, C53504v1.f214261i | 48);
                                                        if (C3049b.m12463J()) {
                                                            C3049b.m12471R();
                                                        }
                                                    }
                                                }, interfaceC3048a5, 54), interfaceC3048a5, (C33416e.f126058c << 3) | 6);
                                                if (C3049b.m12463J()) {
                                                    C3049b.m12471R();
                                                }
                                            }
                                        }, interfaceC3048a4, 54), interfaceC3048a4, 1572864, 62);
                                        if (C3049b.m12463J()) {
                                            C3049b.m12471R();
                                        }
                                    }
                                }, interfaceC3048a3, 54), interfaceC3048a3, 390, 12582912, 131066);
                                if (C3049b.m12463J()) {
                                    C3049b.m12471R();
                                }
                            }
                        }, interfaceC3048a2, 54), interfaceC3048a2, 3072, 6);
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                }, interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 6);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
            InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
            if (interfaceC53450i2Mo12181F != null) {
                interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.insurtech.presentation.a
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return InsurtechPostPurchaseActivity.PostPurchaseContent$lambda$7(this.f53096d, tripId, lob, source, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }

        @NotNull
        public final EndpointProviderInterface getEndPointProvider() {
            EndpointProviderInterface endpointProviderInterface = this.endPointProvider;
            if (endpointProviderInterface != null) {
                return endpointProviderInterface;
            }
            Intrinsics.m123828w("endPointProvider");
            return null;
        }

        @NotNull
        public final InsurtechNavigator getInsurtechNavigator() {
            InsurtechNavigator insurtechNavigator = this.insurtechNavigator;
            if (insurtechNavigator != null) {
                return insurtechNavigator;
            }
            Intrinsics.m123828w("insurtechNavigator");
            return null;
        }

        @NotNull
        public final C33721b0 getNavController() {
            C33721b0 c33721b0 = this.navController;
            if (c33721b0 != null) {
                return c33721b0;
            }
            Intrinsics.m123828w("navController");
            return null;
        }

        @NotNull
        public final InterfaceC77835d getSignalProvider() {
            InterfaceC77835d interfaceC77835d = this.signalProvider;
            if (interfaceC77835d != null) {
                return interfaceC77835d;
            }
            Intrinsics.m123828w("signalProvider");
            return null;
        }

        @Override // com.expedia.insurtech.presentation.Hilt_InsurtechPostPurchaseActivity, com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
        public void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            final String stringExtra = getIntent().getStringExtra("tripId");
            if (stringExtra == null) {
                stringExtra = "";
            }
            final String stringExtra2 = getIntent().getStringExtra("lob");
            if (stringExtra2 == null) {
                stringExtra2 = "";
            }
            String stringExtra3 = getIntent().getStringExtra("source");
            final String str = stringExtra3 != null ? stringExtra3 : "";
            getOnBackPressedDispatcher().m4804h(new AbstractC1524s() { // from class: com.expedia.insurtech.presentation.InsurtechPostPurchaseActivity$onCreate$onBackPressedCallback$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(true);
                }

                @Override // androidx.view.AbstractC1524s
                public void handleOnBackPressed() {
                    if (this.this$0.getNavController().m100281d0()) {
                        return;
                    }
                    if (this.this$0.isTaskRoot()) {
                        this.this$0.getInsurtechNavigator().navigateToTripsDeeplink$insurtech_release(this.this$0.getViewModel().tripDetailsUrl$insurtech_release(stringExtra), this.this$0);
                    } else {
                        this.this$0.finish();
                    }
                }
            });
            C21021e.m61612b(this, null, C76975c.m241306c(-268891310, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.insurtech.presentation.InsurtechPostPurchaseActivity.onCreate.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                    invoke(interfaceC3048a, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                    if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                        interfaceC3048a.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(-268891310, i14, -1, "com.expedia.insurtech.presentation.InsurtechPostPurchaseActivity.onCreate.<anonymous> (InsurtechPostPurchaseActivity.kt:93)");
                    }
                    InsurtechPostPurchaseActivity.this.PostPurchaseContent$insurtech_release(stringExtra, stringExtra2, str, interfaceC3048a, 0);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }), 1, null);
        }

        public final void setEndPointProvider(@NotNull EndpointProviderInterface endpointProviderInterface) {
            Intrinsics.checkNotNullParameter(endpointProviderInterface, "<set-?>");
            this.endPointProvider = endpointProviderInterface;
        }

        public final void setInsurtechNavigator(@NotNull InsurtechNavigator insurtechNavigator) {
            Intrinsics.checkNotNullParameter(insurtechNavigator, "<set-?>");
            this.insurtechNavigator = insurtechNavigator;
        }

        public final void setNavController(@NotNull C33721b0 c33721b0) {
            Intrinsics.checkNotNullParameter(c33721b0, "<set-?>");
            this.navController = c33721b0;
        }

        public final void setSignalProvider(@NotNull InterfaceC77835d interfaceC77835d) {
            Intrinsics.checkNotNullParameter(interfaceC77835d, "<set-?>");
            this.signalProvider = interfaceC77835d;
        }
    }

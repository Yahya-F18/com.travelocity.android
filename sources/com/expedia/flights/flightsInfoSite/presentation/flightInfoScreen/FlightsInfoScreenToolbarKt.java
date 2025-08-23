package com.expedia.flights.flightsInfoSite.presentation.flightInfoScreen;

import android.content.res.Resources;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.androidcommon.socialshare.NewGrowthViewModel;
import com.expedia.bookings.utils.Constants;
import com.expedia.flights.flightsInfoSite.data.FlightsInfoSiteToolbarData;
import com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModel;
import com.expediagroup.egds.components.core.composables.C18452r;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TabElement;
import k42.FlightInfoSiteDetailsStepInputParams;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.FlightsDetailCriteriaInput;
import md0.mc1;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import w42.C78853h;

/* compiled from: FlightsInfoScreenToolbar.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\u001aI\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0007¢\u0006\u0004\b\r\u0010\u000e\u001aA\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001a[\u0010\u001c\u001a\u00020\u000b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0018\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u000e\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0019H\u0001¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006 ²\u0006\u000e\u0010\u001f\u001a\u00020\u001e8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lmd0/mc1;", "currentStep", "Lcom/expedia/flights/flightsInfoSite/presentation/FlightsInfoSiteViewModel;", "flightsInfoSiteViewModel", "Lcom/expedia/bookings/androidcommon/socialshare/NewGrowthViewModel;", "growthViewModel", "Lcom/expedia/flights/flightsInfoSite/data/FlightsInfoSiteToolbarData;", "toolbarData", "", TabElement.JSON_PROPERTY_DISPLAY_NAME, "Lkotlin/Function0;", "", "onBackAction", "FlightsInfoSiteToolbar", "(Lmd0/mc1;Lcom/expedia/flights/flightsInfoSite/presentation/FlightsInfoSiteViewModel;Lcom/expedia/bookings/androidcommon/socialshare/NewGrowthViewModel;Lcom/expedia/flights/flightsInfoSite/data/FlightsInfoSiteToolbarData;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "toolbarSubTitle", "Landroidx/compose/ui/Modifier;", "modifier", "toolbarTitle", "FlightsInfoScreenToolbar", "(Ljava/lang/String;Lcom/expedia/bookings/androidcommon/socialshare/NewGrowthViewModel;Landroidx/compose/ui/Modifier;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Lmd0/x21;", "flightsDetailCriteria", "updatedStep", "tripType", "Law3/s0;", "Lk42/f;", "refreshStepperFlow", "FlightsInfoSiteTopBarLayout", "(Lmd0/x21;Lcom/expedia/bookings/androidcommon/socialshare/NewGrowthViewModel;Lcom/expedia/flights/flightsInfoSite/data/FlightsInfoSiteToolbarData;Lmd0/mc1;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Law3/s0;Landroidx/compose/runtime/a;I)V", "", "isShareButtonPressed", "flights_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class FlightsInfoScreenToolbarKt {
    /* JADX WARN: Removed duplicated region for block: B:100:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:106:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01e8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void FlightsInfoScreenToolbar(@org.jetbrains.annotations.NotNull final java.lang.String r34, @org.jetbrains.annotations.NotNull final com.expedia.bookings.androidcommon.socialshare.NewGrowthViewModel r35, androidx.compose.p019ui.Modifier r36, java.lang.String r37, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r38, androidx.compose.runtime.InterfaceC3048a r39, final int r40, final int r41) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 541
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.flights.flightsInfoSite.presentation.flightInfoScreen.FlightsInfoScreenToolbarKt.FlightsInfoScreenToolbar(java.lang.String, com.expedia.bookings.androidcommon.socialshare.NewGrowthViewModel, androidx.compose.ui.Modifier, java.lang.String, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FlightsInfoScreenToolbar$lambda$10$lambda$9(InterfaceC53449i1 interfaceC53449i1) {
        FlightsInfoScreenToolbar$lambda$6(interfaceC53449i1, true);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FlightsInfoScreenToolbar$lambda$11(String str, NewGrowthViewModel newGrowthViewModel, Modifier modifier, String str2, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        FlightsInfoScreenToolbar(str, newGrowthViewModel, modifier, str2, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    private static final boolean FlightsInfoScreenToolbar$lambda$5(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    private static final void FlightsInfoScreenToolbar$lambda$6(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FlightsInfoScreenToolbar$lambda$8$lambda$7(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    public static final void FlightsInfoSiteToolbar(@NotNull final mc1 currentStep, @NotNull final FlightsInfoSiteViewModel flightsInfoSiteViewModel, @NotNull final NewGrowthViewModel growthViewModel, final FlightsInfoSiteToolbarData flightsInfoSiteToolbarData, final String str, @NotNull final Function0<Unit> onBackAction, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        String str2;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(currentStep, "currentStep");
        Intrinsics.checkNotNullParameter(flightsInfoSiteViewModel, "flightsInfoSiteViewModel");
        Intrinsics.checkNotNullParameter(growthViewModel, "growthViewModel");
        Intrinsics.checkNotNullParameter(onBackAction, "onBackAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1718914493);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(currentStep) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(flightsInfoSiteViewModel) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(growthViewModel) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(flightsInfoSiteToolbarData) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            str2 = str;
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 16384 : Segment.SIZE;
        } else {
            str2 = str;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onBackAction) ? 131072 : 65536;
        }
        int i16 = i15;
        if ((74899 & i16) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1718914493, i16, -1, "com.expedia.flights.flightsInfoSite.presentation.flightInfoScreen.FlightsInfoSiteToolbar (FlightsInfoScreenToolbar.kt:46)");
            }
            FlightsDetailCriteriaInput flightsDetailCriteriaInputM146515a = flightsInfoSiteViewModel.getFlightsDetailsQueryInputs().getFlightsDetailCriteria().m146515a();
            Unit unit = Unit.f159932a;
            interfaceC3048aMo12172C.mo12271u(2116200912);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(flightsDetailCriteriaInputM146515a) | interfaceC3048aMo12172C.mo12203Q(growthViewModel) | ((i16 & 112) == 32) | ((57344 & i16) == 16384);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                Object flightsInfoScreenToolbarKt$FlightsInfoSiteToolbar$1$1 = new FlightsInfoScreenToolbarKt$FlightsInfoSiteToolbar$1$1(flightsDetailCriteriaInputM146515a, growthViewModel, flightsInfoSiteViewModel, str2, null);
                interfaceC3048aMo12172C.mo12187I(flightsInfoScreenToolbarKt$FlightsInfoSiteToolbar$1$1);
                objMo12199O = flightsInfoScreenToolbarKt$FlightsInfoSiteToolbar$1$1;
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(unit, (Function2) objMo12199O, interfaceC3048aMo12172C, 6);
            String tripType = flightsInfoSiteViewModel.getTripType();
            InterfaceC5625s0<FlightInfoSiteDetailsStepInputParams> refreshPageContent = flightsInfoSiteViewModel.getRefreshPageContent();
            interfaceC3048aMo12172C.mo12271u(2116212360);
            boolean z14 = (458752 & i16) == 131072;
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: com.expedia.flights.flightsInfoSite.presentation.flightInfoScreen.a
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FlightsInfoScreenToolbarKt.FlightsInfoSiteToolbar$lambda$2$lambda$1(onBackAction);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            FlightsInfoSiteTopBarLayout(flightsDetailCriteriaInputM146515a, growthViewModel, flightsInfoSiteToolbarData, currentStep, tripType, (Function0) objMo12199O2, refreshPageContent, interfaceC3048a2, ((i16 >> 3) & 1008) | ((i16 << 9) & 7168));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.flights.flightsInfoSite.presentation.flightInfoScreen.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FlightsInfoScreenToolbarKt.FlightsInfoSiteToolbar$lambda$3(currentStep, flightsInfoSiteViewModel, growthViewModel, flightsInfoSiteToolbarData, str, onBackAction, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FlightsInfoSiteToolbar$lambda$2$lambda$1(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FlightsInfoSiteToolbar$lambda$3(mc1 mc1Var, FlightsInfoSiteViewModel flightsInfoSiteViewModel, NewGrowthViewModel newGrowthViewModel, FlightsInfoSiteToolbarData flightsInfoSiteToolbarData, String str, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        FlightsInfoSiteToolbar(mc1Var, flightsInfoSiteViewModel, newGrowthViewModel, flightsInfoSiteToolbarData, str, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    public static final void FlightsInfoSiteTopBarLayout(final FlightsDetailCriteriaInput flightsDetailCriteriaInput, @NotNull final NewGrowthViewModel growthViewModel, final FlightsInfoSiteToolbarData flightsInfoSiteToolbarData, final mc1 mc1Var, @NotNull final String tripType, @NotNull final Function0<Unit> onBackAction, @NotNull final InterfaceC5625s0<FlightInfoSiteDetailsStepInputParams> refreshStepperFlow, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        Object obj;
        float f14;
        int i16;
        int i17;
        Intrinsics.checkNotNullParameter(growthViewModel, "growthViewModel");
        Intrinsics.checkNotNullParameter(tripType, "tripType");
        Intrinsics.checkNotNullParameter(onBackAction, "onBackAction");
        Intrinsics.checkNotNullParameter(refreshStepperFlow, "refreshStepperFlow");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2008812288);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(flightsDetailCriteriaInput) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(growthViewModel) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(flightsInfoSiteToolbarData) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(mc1Var) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(tripType) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onBackAction) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(refreshStepperFlow) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        int i18 = i15;
        if ((599187 & i18) == 599186 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2008812288, i18, -1, "com.expedia.flights.flightsInfoSite.presentation.flightInfoScreen.FlightsInfoSiteTopBarLayout (FlightsInfoScreenToolbar.kt:124)");
            }
            C2008g.m mVarM7427h = C2008g.f10113a.m7427h();
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 6);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048aMo12172C.mo12271u(708867971);
            if (flightsInfoSiteToolbarData == null) {
                obj = null;
                f14 = 0.0f;
                i16 = 1;
            } else {
                String title = flightsInfoSiteToolbarData.getTitle();
                String subtitle = flightsInfoSiteToolbarData.getSubtitle();
                interfaceC3048aMo12172C.mo12271u(-1119231901);
                boolean z14 = (458752 & i18) == 131072;
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: com.expedia.flights.flightsInfoSite.presentation.flightInfoScreen.f
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FlightsInfoScreenToolbarKt.m43161x7a8ee0ee(onBackAction);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                obj = null;
                f14 = 0.0f;
                i16 = 1;
                FlightsInfoScreenToolbar(subtitle, growthViewModel, companion, title, (Function0) objMo12199O, interfaceC3048aMo12172C, (i18 & 112) | 384, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(708879475);
            if (flightsDetailCriteriaInput != null) {
                Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(companion, f14, i16, obj), "FlightInfoSiteStepperWrapper");
                i17 = 6;
                int i19 = i18 >> 3;
                C78853h.m247576g(modifierM15206a, flightsDetailCriteriaInput, mc1Var, tripType, refreshStepperFlow, interfaceC3048aMo12172C, ((i18 << 3) & 112) | 6 | (i19 & 896) | (i19 & 7168) | (57344 & (i18 >> 6)), 0);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            } else {
                i17 = 6;
            }
            interfaceC3048aMo12172C.mo12262r();
            C18452r.m46347a(C2043r1.m7573h(companion, f14, i16, obj), interfaceC3048aMo12172C, i17);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.flights.flightsInfoSite.presentation.flightInfoScreen.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return FlightsInfoScreenToolbarKt.FlightsInfoSiteTopBarLayout$lambda$16(flightsDetailCriteriaInput, growthViewModel, flightsInfoSiteToolbarData, mc1Var, tripType, onBackAction, refreshStepperFlow, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: FlightsInfoSiteTopBarLayout$lambda$15$lambda$14$lambda$13$lambda$12 */
    public static final Unit m43161x7a8ee0ee(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FlightsInfoSiteTopBarLayout$lambda$16(FlightsDetailCriteriaInput flightsDetailCriteriaInput, NewGrowthViewModel newGrowthViewModel, FlightsInfoSiteToolbarData flightsInfoSiteToolbarData, mc1 mc1Var, String str, Function0 function0, InterfaceC5625s0 interfaceC5625s0, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        FlightsInfoSiteTopBarLayout(flightsDetailCriteriaInput, newGrowthViewModel, flightsInfoSiteToolbarData, mc1Var, str, function0, interfaceC5625s0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}

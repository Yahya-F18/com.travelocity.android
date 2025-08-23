package com.expedia.trips.template.error;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.material.C2821u2;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.fragment.app.FragmentActivity;
import androidx.view.AbstractC4086d1;
import androidx.view.C1525t;
import androidx.view.C4095g1;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import com.expedia.bookings.androidcommon.navigation.TripsViewArgs;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.trips.common.navigation.TripsViewArgsExtensionsKt;
import com.expedia.trips.provider.TripsTemplateBlockInputProvider;
import com.expedia.trips.provider.TripsTemplateBlockInputProviderKt;
import com.expedia.trips.provider.TripsTemplateTnLProvider;
import com.expedia.trips.provider.TripsTemplateTnLProviderKt;
import com.expedia.trips.template.error.TripsTemplateErrorViewKt;
import com.expedia.trips.template.error.TripsTemplateErrorViewModel;
import com.expediagroup.egds.tokens.C18518c;
import gb3.C29279h;
import java.util.Iterator;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import nd3.AbstractC54976y;
import nd3.EnumC54971t;
import nd3.EnumC54973v;
import nv2.C56295h0;
import okhttp3.internal.p482ws.WebSocketProtocol;
import p595s4.C67895a;
import p658v0.C76975c;
import p692w4.AbstractC78835a;
import p727x4.C81550a;
import p727x4.C81552c;
import vq1.C78237t;

/* compiled from: TripsTemplateErrorView.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a)\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a%\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0003¢\u0006\u0004\b\u0007\u0010\b\u001a%\u0010\t\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0003¢\u0006\u0004\b\t\u0010\b\u001a\u001d\u0010\n\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0003¢\u0006\u0004\b\n\u0010\u000b¨\u0006\u000e²\u0006\u000e\u0010\r\u001a\u00020\f8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lcom/expedia/trips/template/error/TripsTemplateErrorViewModel;", "viewModel", "Lkotlin/Function0;", "", "forceRefresh", "TripsTemplateErrorView", "(Lcom/expedia/trips/template/error/TripsTemplateErrorViewModel;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "TripsListTemplateErrorView", "(Lcom/expedia/trips/template/error/TripsTemplateErrorViewModel;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "TripsTemplateDefaultErrorView", "TripsRideShareErrorView", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "", "showRequestToJoin", "trips_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class TripsTemplateErrorViewKt {

    /* compiled from: TripsTemplateErrorView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.trips.template.error.TripsTemplateErrorViewKt$TripsRideShareErrorView$1 */
    public static final class C182741 implements Function2<InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ Context $localContext;

        public C182741(Context context) {
            this.$localContext = context;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(Context context) {
            C1525t onBackPressedDispatcher;
            FragmentActivity fragmentActivityM245747a = C78237t.m245747a(context);
            if (fragmentActivityM245747a != null && (onBackPressedDispatcher = fragmentActivityM245747a.getOnBackPressedDispatcher()) != null) {
                onBackPressedDispatcher.m4808l();
            }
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
                C3049b.m12472S(1445079831, i14, -1, "com.expedia.trips.template.error.TripsRideShareErrorView.<anonymous> (TripsTemplateErrorView.kt:124)");
            }
            EnumC54971t enumC54971t = EnumC54971t.f217475e;
            AbstractC54976y.a aVar = new AbstractC54976y.a(EnumC54973v.f217488e);
            interfaceC3048a.mo12271u(846854673);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.$localContext);
            final Context context = this.$localContext;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: com.expedia.trips.template.error.k
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TripsTemplateErrorViewKt.C182741.invoke$lambda$1$lambda$0(context);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C29279h.m87161b(aVar, enumC54971t, (Function0) objMo12199O, null, null, null, null, false, null, null, null, null, null, interfaceC3048a, AbstractC54976y.a.f217507d | 48, 0, 8184);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: TripsTemplateErrorView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TripsTemplateErrorViewModel.ViewType.values().length];
            try {
                iArr[TripsTemplateErrorViewModel.ViewType.TRIP_LIST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TripsTemplateErrorViewModel.ViewType.DEFAULT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TripsTemplateErrorViewModel.ViewType.RIDE_SHARE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @SuppressLint({"UnusedMaterialScaffoldPaddingParameter"})
    private static final void TripsListTemplateErrorView(final TripsTemplateErrorViewModel tripsTemplateErrorViewModel, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1920737845);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripsTemplateErrorViewModel) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1920737845, i15, -1, "com.expedia.trips.template.error.TripsListTemplateErrorView (TripsTemplateErrorView.kt:63)");
            }
            InterfaceC53426d3 interfaceC53426d3M167615b = C53493s2.m167615b(tripsTemplateErrorViewModel.isOnline(), null, interfaceC3048aMo12172C, 0, 1);
            final String onlineErrorDescription = ((Boolean) interfaceC53426d3M167615b.getValue()).booleanValue() ? tripsTemplateErrorViewModel.getOnlineErrorDescription() : tripsTemplateErrorViewModel.getOfflineErrorMessage();
            final String refreshButton = tripsTemplateErrorViewModel.getRefreshButton();
            if (!((Boolean) interfaceC53426d3M167615b.getValue()).booleanValue()) {
                refreshButton = null;
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C2821u2.m11207a(C3519q2.m15206a(C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null), "TripsTemplateErrorView"), null, null, null, null, null, 0, false, null, false, null, 0.0f, 0L, 0L, 0L, 0L, 0L, C76975c.m241308e(-2108913165, true, new Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.trips.template.error.TripsTemplateErrorViewKt.TripsListTemplateErrorView.1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a3, Integer num) {
                    invoke(interfaceC2006f1, interfaceC3048a3, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a3, int i16) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    if ((i16 & 17) == 16 && interfaceC3048a3.mo12229d()) {
                        interfaceC3048a3.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(-2108913165, i16, -1, "com.expedia.trips.template.error.TripsListTemplateErrorView.<anonymous> (TripsTemplateErrorView.kt:73)");
                    }
                    Modifier modifierM7571f = C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null);
                    C18518c c18518c = C18518c.f60317a;
                    int i17 = C18518c.f60318b;
                    TripsErrorViewKt.TripListErrorView(C1998d1.m7352o(C1998d1.m7350m(modifierM7571f, c18518c.m48144E5(interfaceC3048a3, i17), 0.0f, 2, null), 0.0f, 0.0f, 0.0f, c18518c.m48509y5(interfaceC3048a3, i17), 7, null), new TripsErrorViewData(tripsTemplateErrorViewModel.getErrorPageTitle(), tripsTemplateErrorViewModel.getOnlineErrorHeading(), onlineErrorDescription, refreshButton), function0, interfaceC3048a3, 0, 0);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048aMo12172C, 54), interfaceC3048a2, 6, 12582912, 131070);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.trips.template.error.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TripsTemplateErrorViewKt.TripsListTemplateErrorView$lambda$9(tripsTemplateErrorViewModel, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TripsListTemplateErrorView$lambda$9(TripsTemplateErrorViewModel tripsTemplateErrorViewModel, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        TripsListTemplateErrorView(tripsTemplateErrorViewModel, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    @SuppressLint({"UnusedMaterialScaffoldPaddingParameter"})
    private static final void TripsRideShareErrorView(final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(338540988);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(function0) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(338540988, i15, -1, "com.expedia.trips.template.error.TripsRideShareErrorView (TripsTemplateErrorView.kt:120)");
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C2821u2.m11207a(C3519q2.m15206a(C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null), "TripsTemplateErrorView"), null, C76975c.m241308e(1445079831, true, new C182741((Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g())), interfaceC3048aMo12172C, 54), null, null, null, 0, false, null, false, null, 0.0f, 0L, 0L, 0L, 0L, 0L, C76975c.m241308e(-1122315842, true, new Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.trips.template.error.TripsTemplateErrorViewKt.TripsRideShareErrorView.2
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a3, Integer num) {
                    invoke(interfaceC2006f1, interfaceC3048a3, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a3, int i16) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    if ((i16 & 17) == 16 && interfaceC3048a3.mo12229d()) {
                        interfaceC3048a3.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(-1122315842, i16, -1, "com.expedia.trips.template.error.TripsRideShareErrorView.<anonymous> (TripsTemplateErrorView.kt:138)");
                    }
                    C56295h0.m175424e(null, true, function0, interfaceC3048a3, 48, 1);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048aMo12172C, 54), interfaceC3048a2, 390, 12582912, 131066);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.trips.template.error.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TripsTemplateErrorViewKt.TripsRideShareErrorView$lambda$11(function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TripsRideShareErrorView$lambda$11(Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        TripsRideShareErrorView(function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    @SuppressLint({"UnusedMaterialScaffoldPaddingParameter"})
    private static final void TripsTemplateDefaultErrorView(final TripsTemplateErrorViewModel tripsTemplateErrorViewModel, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(551086116);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripsTemplateErrorViewModel) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(551086116, i15, -1, "com.expedia.trips.template.error.TripsTemplateDefaultErrorView (TripsTemplateErrorView.kt:94)");
            }
            final String onlineErrorMessage = ((Boolean) C53493s2.m167615b(tripsTemplateErrorViewModel.isOnline(), null, interfaceC3048aMo12172C, 0, 1).getValue()).booleanValue() ? tripsTemplateErrorViewModel.getOnlineErrorMessage() : tripsTemplateErrorViewModel.getOfflineErrorMessage();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C2821u2.m11207a(C3519q2.m15206a(C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null), "TripsTemplateErrorView"), null, null, null, null, null, 0, false, null, false, null, 0.0f, 0L, 0L, 0L, 0L, 0L, C76975c.m241308e(1848737702, true, new Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.trips.template.error.TripsTemplateErrorViewKt.TripsTemplateDefaultErrorView.1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a3, Integer num) {
                    invoke(interfaceC2006f1, interfaceC3048a3, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a3, int i16) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    if ((i16 & 17) == 16 && interfaceC3048a3.mo12229d()) {
                        interfaceC3048a3.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(1848737702, i16, -1, "com.expedia.trips.template.error.TripsTemplateDefaultErrorView.<anonymous> (TripsTemplateErrorView.kt:103)");
                    }
                    Modifier.Companion companion = Modifier.INSTANCE;
                    C18518c c18518c = C18518c.f60317a;
                    int i17 = C18518c.f60318b;
                    TripsErrorViewKt.TripsErrorView(C1998d1.m7352o(companion, c18518c.m48493w5(interfaceC3048a3, i17), c18518c.m48493w5(interfaceC3048a3, i17), c18518c.m48493w5(interfaceC3048a3, i17), 0.0f, 8, null), onlineErrorMessage, tripsTemplateErrorViewModel.getErrorButton(), function0, interfaceC3048a3, 0, 0);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048aMo12172C, 54), interfaceC3048a2, 6, 12582912, 131070);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.trips.template.error.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TripsTemplateErrorViewKt.TripsTemplateDefaultErrorView$lambda$10(tripsTemplateErrorViewModel, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TripsTemplateDefaultErrorView$lambda$10(TripsTemplateErrorViewModel tripsTemplateErrorViewModel, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        TripsTemplateDefaultErrorView(tripsTemplateErrorViewModel, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    public static final void TripsTemplateErrorView(final TripsTemplateErrorViewModel tripsTemplateErrorViewModel, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Object next;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1517116791);
        if ((i14 & 6) == 0) {
            i16 = (((i15 & 1) == 0 && interfaceC3048aMo12172C.mo12203Q(tripsTemplateErrorViewModel)) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            interfaceC3048aMo12172C.mo12207S();
            if ((i14 & 1) == 0 || interfaceC3048aMo12172C.mo12259q()) {
                if ((i15 & 1) != 0) {
                    interfaceC3048aMo12172C.mo12197N(1890788296);
                    InterfaceC4101i1 interfaceC4101i1M258235a = C81550a.f337110a.m258235a(interfaceC3048aMo12172C, C81550a.f337112c);
                    if (interfaceC4101i1M258235a == null) {
                        throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    }
                    C4095g1.c cVarM213168a = C67895a.m213168a(interfaceC4101i1M258235a, interfaceC3048aMo12172C, 8);
                    interfaceC3048aMo12172C.mo12197N(1729797275);
                    AbstractC4086d1 abstractC4086d1M258241d = C81552c.m258241d(TripsTemplateErrorViewModel.class, interfaceC4101i1M258235a, null, cVarM213168a, interfaceC4101i1M258235a instanceof InterfaceC4121o ? ((InterfaceC4121o) interfaceC4101i1M258235a).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b, interfaceC3048aMo12172C, 36936, 0);
                    interfaceC3048aMo12172C.mo12221Z();
                    interfaceC3048aMo12172C.mo12221Z();
                    tripsTemplateErrorViewModel = (TripsTemplateErrorViewModel) abstractC4086d1M258241d;
                    i16 &= -15;
                }
                if (i17 != 0) {
                    interfaceC3048aMo12172C.mo12271u(593859770);
                    Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                    if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function0() { // from class: com.expedia.trips.template.error.h
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.f159932a;
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O);
                    }
                    function0 = (Function0) objMo12199O;
                    interfaceC3048aMo12172C.mo12262r();
                }
            } else {
                interfaceC3048aMo12172C.mo12256p();
                if ((i15 & 1) != 0) {
                    i16 &= -15;
                }
            }
            interfaceC3048aMo12172C.mo12189J();
            if (C3049b.m12463J()) {
                C3049b.m12472S(1517116791, i16, -1, "com.expedia.trips.template.error.TripsTemplateErrorView (TripsTemplateErrorView.kt:33)");
            }
            interfaceC3048aMo12172C.mo12271u(1725836851);
            Iterator<T> it = ((TripsTemplateBlockInputProvider) interfaceC3048aMo12172C.mo12231e(TripsTemplateBlockInputProviderKt.getLocalTripsTemplateBlockInputProvider())).getInputs().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (next instanceof TripsViewArgs) {
                        break;
                    }
                }
            }
            if (!(next instanceof TripsViewArgs)) {
                next = null;
            }
            TripsViewArgs tripsViewArgs = (TripsViewArgs) next;
            if (tripsViewArgs == null) {
                throw new IllegalArgumentException(("No input of type " + Reflection.m123839c(TripsViewArgs.class) + " found.").toString());
            }
            interfaceC3048aMo12172C.mo12262r();
            String tripId = TripsViewArgsExtensionsKt.getTripId(tripsViewArgs);
            boolean z14 = false;
            boolean zIsControl$default = TnLEvaluator.DefaultImpls.isControl$default(((TripsTemplateTnLProvider) interfaceC3048aMo12172C.mo12231e(TripsTemplateTnLProviderKt.getLocalTripsTemplateTnlProvider())).getEvaluator(), TnLMVTValue.TRIP_REQUEST_TO_JOIN_STOP_TRAFFIC_THROTTLE, false, 2, null);
            interfaceC3048aMo12172C.mo12271u(593869239);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O2 == companion.m12453a()) {
                if (zIsControl$default && tripId != null && (!StringsKt.m130339n0(tripId))) {
                    z14 = true;
                }
                objMo12199O2 = C53513x2.m167685f(Boolean.valueOf(z14), null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            if (TripsTemplateErrorView$lambda$3(interfaceC53449i1)) {
                interfaceC3048aMo12172C.mo12271u(1230198933);
                if (tripId == null) {
                    tripId = "";
                }
                interfaceC3048aMo12172C.mo12271u(593874709);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O3 == companion.m12453a()) {
                    objMo12199O3 = new Function0() { // from class: com.expedia.trips.template.error.i
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TripsTemplateErrorViewKt.TripsTemplateErrorView$lambda$6$lambda$5(interfaceC53449i1);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                RequestToJoinTripViewKt.RequestToJoinTripView(tripId, (Function0) objMo12199O3, interfaceC3048aMo12172C, 48);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(1230302349);
                int i18 = WhenMappings.$EnumSwitchMapping$0[tripsTemplateErrorViewModel.getTemplateErrorViewType(tripsViewArgs).ordinal()];
                if (i18 == 1) {
                    interfaceC3048aMo12172C.mo12271u(1230418103);
                    TripsListTemplateErrorView(tripsTemplateErrorViewModel, function0, interfaceC3048aMo12172C, i16 & WebSocketProtocol.PAYLOAD_SHORT);
                    interfaceC3048aMo12172C.mo12262r();
                } else if (i18 == 2) {
                    interfaceC3048aMo12172C.mo12271u(1230561044);
                    TripsTemplateDefaultErrorView(tripsTemplateErrorViewModel, function0, interfaceC3048aMo12172C, i16 & WebSocketProtocol.PAYLOAD_SHORT);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    if (i18 != 3) {
                        interfaceC3048aMo12172C.mo12271u(593876805);
                        interfaceC3048aMo12172C.mo12262r();
                        throw new NoWhenBranchMatchedException();
                    }
                    interfaceC3048aMo12172C.mo12271u(1230709317);
                    TripsRideShareErrorView(function0, interfaceC3048aMo12172C, (i16 >> 3) & 14);
                    interfaceC3048aMo12172C.mo12262r();
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.trips.template.error.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TripsTemplateErrorViewKt.TripsTemplateErrorView$lambda$7(tripsTemplateErrorViewModel, function0, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean TripsTemplateErrorView$lambda$3(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    private static final void TripsTemplateErrorView$lambda$4(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TripsTemplateErrorView$lambda$6$lambda$5(InterfaceC53449i1 interfaceC53449i1) {
        TripsTemplateErrorView$lambda$4(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TripsTemplateErrorView$lambda$7(TripsTemplateErrorViewModel tripsTemplateErrorViewModel, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        TripsTemplateErrorView(tripsTemplateErrorViewModel, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}

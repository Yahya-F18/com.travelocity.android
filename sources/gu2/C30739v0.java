package gu2;

import a03.C0083j;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3343t0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bu2.C7025a;
import cd3.AbstractC7990d;
import cd3.EnumC7989c;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.EGDSTypographyAttributes;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import ge.EgdsGraphicText;
import java.util.ArrayList;
import java.util.List;
import k50.TripsUIClickstreamAnalytics;
import ke.UiLinkAction;
import ke.UisPrimeClientSideAnalytics;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53473n2;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C75354a;
import kotlin.InterfaceC53434f1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import md0.ContextInput;
import md0.GraphQLPairInput;
import md3.AbstractC52077e;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p396l2.C42769r;
import p60.TripUICloseDialogButton;
import p60.TripsUIExternalProductItemPrimer;
import p60.TripsUIExternalRecommendationItemAddToItineraryButton;
import p60.TripsUIExternalRecommendationItemAddToItineraryButtonDialog;
import p60.TripsUIExternalRecommendationItemSaveButton;
import p60.TripsUIOption;
import p60.TripsUISelect;
import p658v0.C76975c;
import pt2.C60976f;
import qq1.C62928j;
import qr1.C62963h;
import rt2.C65974h;
import rz2.C66903q;
import s72.C68042r;
import sb3.IconData;
import sb3.Option;
import t50.TripsUIButton;
import t50.TripsUIPrimaryButton;
import t50.TripsUISecondaryButton;
import t50.TripsUITertiaryButton;
import t50.TripsUIToast;
import tv2.C74247k0;
import tv2.C74268v;
import tv2.TripsToastSignalPayload;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import vj0.InterfaceC77835d;
import vq1.C78233p;
import vq1.ComposableSize;
import xb3.AbstractC82436f;
import xb3.EnumC82433c;
import xb3.EnumC82438h;
import xv2.C84037a;
import za3.C87005e;

/* compiled from: TripsUIExternalRecommendationItemAddToItinerary.kt */
@Metadata(m122959d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\u001a3\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\t\u0010\n\u001a\u001f\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001a5\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0012H\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001aE\u0010\u001d\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u00162\u001e\u0010\u001b\u001a\u001a\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\b0\u00182\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\b0\u0012H\u0001¢\u0006\u0004\b\u001d\u0010\u001e\u001aE\u0010 \u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u00162\u001e\u0010\u001b\u001a\u001a\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\b0\u00182\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\b0\u0012H\u0001¢\u0006\u0004\b \u0010\u001e\u001a%\u0010\"\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020!2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0012H\u0003¢\u0006\u0004\b\"\u0010#\u001a%\u0010$\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u001a2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0012H\u0003¢\u0006\u0004\b$\u0010%\u001a\u0017\u0010(\u001a\u00020\b2\u0006\u0010'\u001a\u00020&H\u0003¢\u0006\u0004\b(\u0010)\u001a-\u0010-\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020*2\u0014\u0010,\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0019\u0012\u0004\u0012\u00020\b0+H\u0003¢\u0006\u0004\b-\u0010.\u001a-\u00100\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020*2\u0014\u0010/\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0019\u0012\u0004\u0012\u00020\b0+H\u0003¢\u0006\u0004\b0\u0010.\u001a\u001f\u00105\u001a\u00020\b2\u0006\u00102\u001a\u0002012\u0006\u00104\u001a\u000203H\u0002¢\u0006\u0004\b5\u00106\u001a\u001f\u00107\u001a\u00020\b2\u0006\u00102\u001a\u0002012\u0006\u00104\u001a\u000203H\u0002¢\u0006\u0004\b7\u00106\u001a\u001f\u00108\u001a\u00020\b2\u0006\u00102\u001a\u0002012\u0006\u00104\u001a\u000203H\u0002¢\u0006\u0004\b8\u00106\u001a\u001f\u00109\u001a\u00020\b2\u0006\u00102\u001a\u0002012\u0006\u00104\u001a\u000203H\u0002¢\u0006\u0004\b9\u00106¨\u0006=²\u0006\u000e\u0010;\u001a\u00020:8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010<\u001a\u00020:8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lp60/c1;", "button", "La03/j;", "viewModel", "Lxb3/h;", "buttonSize", "", "Z", "(Landroidx/compose/ui/Modifier;Lp60/c1;La03/j;Lxb3/h;Landroidx/compose/runtime/a;II)V", "Lt50/r4;", "tripToast", "Lvj0/d;", "egSignalProvider", "p0", "(Lt50/r4;Lvj0/d;)V", "Lp60/c1$b;", "Lkotlin/Function0;", "onClick", "B", "(Landroidx/compose/ui/Modifier;Lp60/c1$b;Lxb3/h;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Lp60/d1;", "data", "Lkotlin/Function3;", "Lp60/o2;", "Lp60/p1;", "onAdd", "onDismiss", "g0", "(Lp60/d1;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "onCancel", "G", "Lp60/a;", "L", "(Lp60/a;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "T", "(Lp60/p1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "", "heading", "R", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "Lp60/a3;", "Lkotlin/Function1;", "onDateChanged", "O", "(Lp60/a3;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "onTimeChanged", "W", "Ltz2/v;", "tracking", "Lk50/c;", "clickstreamAnalytics", "s0", "(Ltz2/v;Lk50/c;)V", "t0", "r0", "q0", "", OTUXParamsKeys.OT_UX_WIDTH, OTUXParamsKeys.OT_UX_HEIGHT, "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: gu2.v0 */
/* loaded from: classes2.dex */
public final class C30739v0 {

    /* compiled from: TripsUIExternalRecommendationItemAddToItinerary.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gu2.v0$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TripsUIExternalRecommendationItemAddToItineraryButtonDialog f114922d;

        /* renamed from: e */
        public final /* synthetic */ Function3<TripsUIOption, TripsUIOption, TripsUIExternalRecommendationItemSaveButton, Unit> f114923e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f114924f;

        /* JADX WARN: Multi-variable type inference failed */
        public a(TripsUIExternalRecommendationItemAddToItineraryButtonDialog tripsUIExternalRecommendationItemAddToItineraryButtonDialog, Function3<? super TripsUIOption, ? super TripsUIOption, ? super TripsUIExternalRecommendationItemSaveButton, Unit> function3, Function0<Unit> function0) {
            this.f114922d = tripsUIExternalRecommendationItemAddToItineraryButtonDialog;
            this.f114923e = function3;
            this.f114924f = function0;
        }

        /* renamed from: a */
        public final void m91780a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1123897621, i14, -1, "com.eg.shareduicomponents.trips.externalRecommendation.TripsUIExternalRecommendationItemAddToItineraryButtonDialog.<anonymous> (TripsUIExternalRecommendationItemAddToItinerary.kt:206)");
            }
            C30739v0.m91714G(this.f114922d, this.f114923e, this.f114924f, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m91780a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: B */
    public static final void m91709B(final Modifier modifier, final TripsUIExternalRecommendationItemAddToItineraryButton.Button button, final EnumC82438h enumC82438h, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Icon icon;
        Icon icon2;
        Icon icon3;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1108845434);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(button) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(enumC82438h) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1108845434, i15, -1, "com.eg.shareduicomponents.trips.externalRecommendation.AddToItineraryButton (TripsUIExternalRecommendationItemAddToItinerary.kt:132)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            if (button.getTripsUIPrimaryButton() != null) {
                interfaceC3048aMo12172C.mo12271u(1554990403);
                TripsUIButton.Icon icon4 = button.getTripsUIPrimaryButton().getTripsUIButton().getIcon();
                String token = (icon4 == null || (icon3 = icon4.getIcon()) == null) ? null : icon3.getToken();
                interfaceC3048aMo12172C.mo12271u(-1750951878);
                Integer numM195972m = token == null ? null : C62963h.m195972m(token, "icon__", interfaceC3048aMo12172C, 48, 0);
                interfaceC3048aMo12172C.mo12262r();
                TripsUIPrimaryButton tripsUIPrimaryButton = button.getTripsUIPrimaryButton();
                Integer num = numM195972m;
                Modifier modifierM15206a = C3519q2.m15206a(modifier, "Add To Itinerary Button");
                AbstractC82436f leading = num != null ? new AbstractC82436f.Leading(num.intValue(), null, 2, null) : AbstractC82436f.d.f340245d;
                interfaceC3048aMo12172C.mo12271u(-1750938675);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(button) | interfaceC3048aMo12172C.mo12203Q(tracking) | ((i15 & 7168) == 2048);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: gu2.p0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C30739v0.m91710C(button, function0, tracking, (UisPrimeClientSideAnalytics) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C65974h.m207026i(tripsUIPrimaryButton, modifierM15206a, enumC82438h, leading, (Function1) objMo12199O, interfaceC3048aMo12172C, i15 & 896, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else if (button.getTripsUISecondaryButton() != null) {
                interfaceC3048aMo12172C.mo12271u(1555918109);
                TripsUIButton.Icon icon5 = button.getTripsUISecondaryButton().getTripsUIButton().getIcon();
                String token2 = (icon5 == null || (icon2 = icon5.getIcon()) == null) ? null : icon2.getToken();
                interfaceC3048aMo12172C.mo12271u(-1750921894);
                Integer numM195972m2 = token2 == null ? null : C62963h.m195972m(token2, "icon__", interfaceC3048aMo12172C, 48, 0);
                interfaceC3048aMo12172C.mo12262r();
                TripsUISecondaryButton tripsUISecondaryButton = button.getTripsUISecondaryButton();
                Integer num2 = numM195972m2;
                Modifier modifierM15206a2 = C3519q2.m15206a(modifier, "Add To Itinerary Button");
                AbstractC82436f leading2 = num2 != null ? new AbstractC82436f.Leading(num2.intValue(), null, 2, null) : AbstractC82436f.d.f340245d;
                interfaceC3048aMo12172C.mo12271u(-1750908625);
                boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(button) | interfaceC3048aMo12172C.mo12203Q(tracking) | ((i15 & 7168) == 2048);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: gu2.q0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C30739v0.m91711D(button, function0, tracking, (UisPrimeClientSideAnalytics) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                C65974h.m207027j(tripsUISecondaryButton, modifierM15206a2, enumC82438h, leading2, (Function1) objMo12199O2, interfaceC3048aMo12172C, i15 & 896, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else if (button.getTripsUITertiaryButton() != null) {
                interfaceC3048aMo12172C.mo12271u(1556852697);
                TripsUIButton.Icon icon6 = button.getTripsUITertiaryButton().getTripsUIButton().getIcon();
                String token3 = (icon6 == null || (icon = icon6.getIcon()) == null) ? null : icon.getToken();
                interfaceC3048aMo12172C.mo12271u(-1750891846);
                Integer numM195972m3 = token3 == null ? null : C62963h.m195972m(token3, "icon__", interfaceC3048aMo12172C, 48, 0);
                interfaceC3048aMo12172C.mo12262r();
                TripsUITertiaryButton tripsUITertiaryButton = button.getTripsUITertiaryButton();
                Modifier modifierM15206a3 = C3519q2.m15206a(modifier, "Add To Itinerary Button");
                AbstractC82436f leading3 = numM195972m3 != null ? new AbstractC82436f.Leading(numM195972m3.intValue(), null, 2, null) : AbstractC82436f.d.f340245d;
                EnumC82433c enumC82433c = EnumC82433c.f340224f;
                interfaceC3048aMo12172C.mo12271u(-1750876338);
                boolean zMo12203Q3 = interfaceC3048aMo12172C.mo12203Q(button) | interfaceC3048aMo12172C.mo12203Q(tracking) | ((i15 & 7168) == 2048);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O3 = new Function1() { // from class: gu2.r0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C30739v0.m91712E(button, function0, tracking, (UisPrimeClientSideAnalytics) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                C65974h.m207028k(tripsUITertiaryButton, modifierM15206a3, enumC82438h, enumC82433c, leading3, (Function1) objMo12199O3, interfaceC3048aMo12172C, (i15 & 896) | 3072, 0);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(1557779287);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: gu2.s0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C30739v0.m91713F(modifier, button, enumC82438h, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: C */
    public static final Unit m91710C(TripsUIExternalRecommendationItemAddToItineraryButton.Button button, Function0 function0, InterfaceC74590v interfaceC74590v, UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics) {
        TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics;
        TripsUIButton.ClickstreamAnalytics clickstreamAnalytics = button.getTripsUIPrimaryButton().getTripsUIButton().getClickstreamAnalytics();
        if (clickstreamAnalytics != null && (tripsUIClickstreamAnalytics = clickstreamAnalytics.getTripsUIClickstreamAnalytics()) != null) {
            m91767q0(interfaceC74590v, tripsUIClickstreamAnalytics);
        }
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m91711D(TripsUIExternalRecommendationItemAddToItineraryButton.Button button, Function0 function0, InterfaceC74590v interfaceC74590v, UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics) {
        TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics;
        TripsUIButton.ClickstreamAnalytics clickstreamAnalytics = button.getTripsUISecondaryButton().getTripsUIButton().getClickstreamAnalytics();
        if (clickstreamAnalytics != null && (tripsUIClickstreamAnalytics = clickstreamAnalytics.getTripsUIClickstreamAnalytics()) != null) {
            m91767q0(interfaceC74590v, tripsUIClickstreamAnalytics);
        }
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Unit m91712E(TripsUIExternalRecommendationItemAddToItineraryButton.Button button, Function0 function0, InterfaceC74590v interfaceC74590v, UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics) {
        TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics;
        TripsUIButton.ClickstreamAnalytics clickstreamAnalytics = button.getTripsUITertiaryButton().getTripsUIButton().getClickstreamAnalytics();
        if (clickstreamAnalytics != null && (tripsUIClickstreamAnalytics = clickstreamAnalytics.getTripsUIClickstreamAnalytics()) != null) {
            m91767q0(interfaceC74590v, tripsUIClickstreamAnalytics);
        }
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final Unit m91713F(Modifier modifier, TripsUIExternalRecommendationItemAddToItineraryButton.Button button, EnumC82438h enumC82438h, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m91709B(modifier, button, enumC82438h, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final void m91714G(@NotNull final TripsUIExternalRecommendationItemAddToItineraryButtonDialog data, @NotNull final Function3<? super TripsUIOption, ? super TripsUIOption, ? super TripsUIExternalRecommendationItemSaveButton, Unit> onAdd, @NotNull final Function0<Unit> onCancel, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(onAdd, "onAdd");
        Intrinsics.checkNotNullParameter(onCancel, "onCancel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-220872119);
        int i16 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onAdd) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onCancel) ? 256 : 128;
        }
        int i17 = i16;
        if ((i17 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-220872119, i17, -1, "com.eg.shareduicomponents.trips.externalRecommendation.AddToItineraryContent (TripsUIExternalRecommendationItemAddToItinerary.kt:246)");
            }
            interfaceC3048aMo12172C.mo12271u(1129963697);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(null, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1129966033);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53513x2.m167685f(null, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            final InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            C2008g.f fVarM7434o = C2008g.f10113a.m7434o(C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b));
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "Add To Itinerary Content");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7434o, InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
            String header = data.getHeader();
            interfaceC3048aMo12172C.mo12271u(701865318);
            if (header != null) {
                m91725R(header, interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            TripsUISelect tripsUISelect = data.getDateOptions().getTripsUISelect();
            interfaceC3048aMo12172C.mo12271u(701868316);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function1() { // from class: gu2.z
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C30739v0.m91715H(interfaceC53449i12, (TripsUIOption) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            m91722O(tripsUISelect, (Function1) objMo12199O3, interfaceC3048aMo12172C, 48);
            TripsUISelect tripsUISelect2 = data.getTimeOptions().getTripsUISelect();
            interfaceC3048aMo12172C.mo12271u(701871996);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new Function1() { // from class: gu2.a0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C30739v0.m91716I(interfaceC53449i1, (TripsUIOption) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12262r();
            m91730W(tripsUISelect2, (Function1) objMo12199O4, interfaceC3048aMo12172C, 48);
            TripsUIExternalRecommendationItemAddToItineraryButtonDialog.Disclaimer disclaimer = data.getDisclaimer();
            EgdsGraphicText egdsGraphicText = disclaimer != null ? disclaimer.getEgdsGraphicText() : null;
            interfaceC3048aMo12172C.mo12271u(701875328);
            if (egdsGraphicText == null) {
                i15 = 0;
            } else {
                i15 = 0;
                C62928j.m195884k(null, 0.0f, egdsGraphicText, null, null, interfaceC3048aMo12172C, 0, 27);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(701879686);
            for (final TripsUIExternalRecommendationItemAddToItineraryButtonDialog.FooterButton footerButton : data.m186142d()) {
                if (footerButton.getTripsUIExternalRecommendationItemDialogFooterButton().getTripsUIExternalRecommendationItemSaveButton() != null) {
                    interfaceC3048aMo12172C.mo12271u(1701529556);
                    TripsUIExternalRecommendationItemSaveButton tripsUIExternalRecommendationItemSaveButton = footerButton.getTripsUIExternalRecommendationItemDialogFooterButton().getTripsUIExternalRecommendationItemSaveButton();
                    interfaceC3048aMo12172C.mo12271u(-83652192);
                    int i18 = (interfaceC3048aMo12172C.mo12203Q(footerButton) ? 1 : 0) | ((i17 & 112) == 32 ? 1 : i15);
                    Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
                    if (i18 != 0 || objMo12199O5 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O5 = new Function0() { // from class: gu2.b0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C30739v0.m91717J(interfaceC53449i12, interfaceC53449i1, onAdd, footerButton);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O5);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    m91727T(tripsUIExternalRecommendationItemSaveButton, (Function0) objMo12199O5, interfaceC3048aMo12172C, i15);
                    interfaceC3048aMo12172C.mo12262r();
                } else if (footerButton.getTripsUIExternalRecommendationItemDialogFooterButton().getTripUICloseDialogButton() != null) {
                    interfaceC3048aMo12172C.mo12271u(1702481473);
                    m91719L(footerButton.getTripsUIExternalRecommendationItemDialogFooterButton().getTripUICloseDialogButton(), onCancel, interfaceC3048aMo12172C, (i17 >> 3) & 112);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    interfaceC3048aMo12172C.mo12271u(1702744260);
                    interfaceC3048aMo12172C.mo12262r();
                }
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: gu2.c0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C30739v0.m91718K(data, onAdd, onCancel, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: H */
    public static final Unit m91715H(InterfaceC53449i1 interfaceC53449i1, TripsUIOption tripsUIOption) {
        interfaceC53449i1.setValue(tripsUIOption);
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final Unit m91716I(InterfaceC53449i1 interfaceC53449i1, TripsUIOption tripsUIOption) {
        interfaceC53449i1.setValue(tripsUIOption);
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final Unit m91717J(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, Function3 function3, TripsUIExternalRecommendationItemAddToItineraryButtonDialog.FooterButton footerButton) {
        TripsUIOption tripsUIOption;
        TripsUIOption tripsUIOption2 = (TripsUIOption) interfaceC53449i1.getValue();
        if (tripsUIOption2 != null && (tripsUIOption = (TripsUIOption) interfaceC53449i12.getValue()) != null) {
            function3.invoke(tripsUIOption2, tripsUIOption, footerButton.getTripsUIExternalRecommendationItemDialogFooterButton().getTripsUIExternalRecommendationItemSaveButton());
        }
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final Unit m91718K(TripsUIExternalRecommendationItemAddToItineraryButtonDialog tripsUIExternalRecommendationItemAddToItineraryButtonDialog, Function3 function3, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m91714G(tripsUIExternalRecommendationItemAddToItineraryButtonDialog, function3, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final void m91719L(final TripUICloseDialogButton tripUICloseDialogButton, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(177098481);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripUICloseDialogButton) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(177098481, i15, -1, "com.eg.shareduicomponents.trips.externalRecommendation.CloseButton (TripsUIExternalRecommendationItemAddToItinerary.kt:304)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            TripsUITertiaryButton tripsUITertiaryButton = tripUICloseDialogButton.getButton().getTripsUITertiaryButton();
            if (tripsUITertiaryButton != null) {
                Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), "Close Button");
                EnumC82438h enumC82438h = EnumC82438h.f340254h;
                interfaceC3048aMo12172C.mo12271u(-1326097104);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tripUICloseDialogButton) | interfaceC3048aMo12172C.mo12203Q(tracking) | ((i15 & 112) == 32);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: gu2.l0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C30739v0.m91720M(tripUICloseDialogButton, function0, tracking, (UisPrimeClientSideAnalytics) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C65974h.m207028k(tripsUITertiaryButton, modifierM15206a, enumC82438h, null, null, (Function1) objMo12199O, interfaceC3048aMo12172C, 432, 12);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: gu2.m0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C30739v0.m91721N(tripUICloseDialogButton, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: M */
    public static final Unit m91720M(TripUICloseDialogButton tripUICloseDialogButton, Function0 function0, InterfaceC74590v interfaceC74590v, UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics) {
        TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics;
        TripsUIButton.ClickstreamAnalytics clickstreamAnalytics = tripUICloseDialogButton.getButton().getTripsUITertiaryButton().getTripsUIButton().getClickstreamAnalytics();
        if (clickstreamAnalytics != null && (tripsUIClickstreamAnalytics = clickstreamAnalytics.getTripsUIClickstreamAnalytics()) != null) {
            m91769r0(interfaceC74590v, tripsUIClickstreamAnalytics);
        }
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final Unit m91721N(TripUICloseDialogButton tripUICloseDialogButton, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m91719L(tripUICloseDialogButton, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: O */
    public static final void m91722O(final TripsUISelect tripsUISelect, final Function1<? super TripsUIOption, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        final InterfaceC53449i1 interfaceC53449i1;
        InterfaceC3048a interfaceC3048a2;
        Icon icon;
        Option option;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2119710570);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(tripsUISelect) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2119710570, i15, -1, "com.eg.shareduicomponents.trips.externalRecommendation.DateSelector (TripsUIExternalRecommendationItemAddToItinerary.kt:358)");
            }
            interfaceC3048aMo12172C.mo12271u(1277714169);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            List<TripsUISelect.Option> listM186087g = tripsUISelect.m186087g();
            ArrayList arrayList = new ArrayList(C41064g.m123540y(listM186087g, 10));
            int i16 = 0;
            for (Object obj : listM186087g) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    C41063f.m123537x();
                }
                arrayList.add(new Option(((TripsUISelect.Option) obj).getTripsUIOption().getLabel(), String.valueOf(i16)));
                i16 = i17;
            }
            interfaceC3048aMo12172C.mo12271u(1277720063);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O2 == companion.m12453a()) {
                if (arrayList.isEmpty()) {
                    function1.invoke(null);
                    option = null;
                } else {
                    function1.invoke(tripsUISelect.m186087g().get(0).getTripsUIOption());
                    option = (Option) arrayList.get(0);
                }
                objMo12199O2 = C53513x2.m167685f(option, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            final InterfaceC53449i1 interfaceC53449i13 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            TripsUISelect.Icon icon2 = tripsUISelect.getIcon();
            String token = (icon2 == null || (icon = icon2.getIcon()) == null) ? null : icon.getToken();
            interfaceC3048aMo12172C.mo12271u(1277731360);
            Integer numM195972m = token != null ? C62963h.m195972m(token, "icon__", interfaceC3048aMo12172C, 48, 0) : null;
            interfaceC3048aMo12172C.mo12262r();
            int iIntValue = numM195972m != null ? numM195972m.intValue() : C18515R.drawable.icon__today;
            String label = tripsUISelect.getLabel();
            IconData iconData = new IconData(iIntValue, null, null, 6, null);
            Option option2 = (Option) interfaceC53449i13.getValue();
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "Date Selector");
            interfaceC3048aMo12172C.mo12271u(1277740020);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tripsUISelect) | ((i15 & 112) == 32) | interfaceC3048aMo12172C.mo12203Q(tracking);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O3 == companion.m12453a()) {
                interfaceC53449i1 = interfaceC53449i12;
                Function1 function12 = new Function1() { // from class: gu2.j0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return C30739v0.m91723P(interfaceC53449i13, interfaceC53449i1, function1, tripsUISelect, tracking, (Option) obj2);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(function12);
                objMo12199O3 = function12;
            } else {
                interfaceC53449i1 = interfaceC53449i12;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C75354a.m236218b(arrayList, option2, (Function1) objMo12199O3, interfaceC53449i1, modifierM15206a, null, label, null, iconData, false, null, false, false, null, interfaceC3048a2, (IconData.f272847d << 24) | 27648, 0, 16032);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: gu2.k0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C30739v0.m91724Q(tripsUISelect, function1, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: P */
    public static final Unit m91723P(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, Function1 function1, TripsUISelect tripsUISelect, InterfaceC74590v interfaceC74590v, Option it) {
        TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics;
        Intrinsics.checkNotNullParameter(it, "it");
        interfaceC53449i1.setValue(it);
        interfaceC53449i12.setValue(Boolean.FALSE);
        List<TripsUISelect.Option> listM186087g = tripsUISelect.m186087g();
        Integer intOrNull = StringsKt.toIntOrNull(it.getIdentifier());
        function1.invoke(listM186087g.get(intOrNull != null ? intOrNull.intValue() : 0).getTripsUIOption());
        TripsUISelect.ClickstreamAnalytics clickstreamAnalytics = tripsUISelect.getClickstreamAnalytics();
        if (clickstreamAnalytics != null && (tripsUIClickstreamAnalytics = clickstreamAnalytics.getTripsUIClickstreamAnalytics()) != null) {
            m91771s0(interfaceC74590v, tripsUIClickstreamAnalytics);
        }
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final Unit m91724Q(TripsUISelect tripsUISelect, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m91722O(tripsUISelect, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: R */
    public static final void m91725R(final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-880793571);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-880793571, i15, -1, "com.eg.shareduicomponents.trips.externalRecommendation.Heading (TripsUIExternalRecommendationItemAddToItinerary.kt:343)");
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18400a1.m45685a(C3519q2.m15206a(Modifier.INSTANCE, "Heading"), new EGDSTypographyAttributes(str, null, false, null, null, C33519j.INSTANCE.m99528d(), 30, null), AbstractC52077e.g.f208213b, interfaceC3048a2, (EGDSTypographyAttributes.f58720g << 3) | 6 | (AbstractC52077e.g.f208222k << 6), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: gu2.i0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C30739v0.m91726S(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: S */
    public static final Unit m91726S(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m91725R(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: T */
    public static final void m91727T(final TripsUIExternalRecommendationItemSaveButton tripsUIExternalRecommendationItemSaveButton, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1323963711);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripsUIExternalRecommendationItemSaveButton) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1323963711, i15, -1, "com.eg.shareduicomponents.trips.externalRecommendation.SaveButton (TripsUIExternalRecommendationItemAddToItinerary.kt:325)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            TripsUIPrimaryButton tripsUIPrimaryButton = tripsUIExternalRecommendationItemSaveButton.getButton().getTripsUIPrimaryButton();
            if (tripsUIPrimaryButton != null) {
                Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), "Save Button");
                EnumC82438h enumC82438h = EnumC82438h.f340254h;
                interfaceC3048aMo12172C.mo12271u(581753200);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tripsUIExternalRecommendationItemSaveButton) | interfaceC3048aMo12172C.mo12203Q(tracking) | ((i15 & 112) == 32);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: gu2.g0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C30739v0.m91728U(tripsUIExternalRecommendationItemSaveButton, function0, tracking, (UisPrimeClientSideAnalytics) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C65974h.m207026i(tripsUIPrimaryButton, modifierM15206a, enumC82438h, null, (Function1) objMo12199O, interfaceC3048aMo12172C, 432, 4);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: gu2.h0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C30739v0.m91729V(tripsUIExternalRecommendationItemSaveButton, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: U */
    public static final Unit m91728U(TripsUIExternalRecommendationItemSaveButton tripsUIExternalRecommendationItemSaveButton, Function0 function0, InterfaceC74590v interfaceC74590v, UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics) {
        TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics;
        TripsUIButton.ClickstreamAnalytics clickstreamAnalytics = tripsUIExternalRecommendationItemSaveButton.getButton().getTripsUIPrimaryButton().getTripsUIButton().getClickstreamAnalytics();
        if (clickstreamAnalytics != null && (tripsUIClickstreamAnalytics = clickstreamAnalytics.getTripsUIClickstreamAnalytics()) != null) {
            m91767q0(interfaceC74590v, tripsUIClickstreamAnalytics);
        }
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: V */
    public static final Unit m91729V(TripsUIExternalRecommendationItemSaveButton tripsUIExternalRecommendationItemSaveButton, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m91727T(tripsUIExternalRecommendationItemSaveButton, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: W */
    public static final void m91730W(final TripsUISelect tripsUISelect, final Function1<? super TripsUIOption, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        final InterfaceC53449i1 interfaceC53449i1;
        Object obj;
        InterfaceC3048a interfaceC3048a2;
        Icon icon;
        Option option;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(789483189);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(tripsUISelect) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(789483189, i15, -1, "com.eg.shareduicomponents.trips.externalRecommendation.TimeSelector (TripsUIExternalRecommendationItemAddToItinerary.kt:400)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            interfaceC3048aMo12172C.mo12271u(-1472044488);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            List<TripsUISelect.Option> listM186087g = tripsUISelect.m186087g();
            ArrayList arrayList = new ArrayList(C41064g.m123540y(listM186087g, 10));
            int i16 = 0;
            for (Object obj2 : listM186087g) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    C41063f.m123537x();
                }
                arrayList.add(new Option(((TripsUISelect.Option) obj2).getTripsUIOption().getLabel(), String.valueOf(i16)));
                i16 = i17;
            }
            interfaceC3048aMo12172C.mo12271u(-1472038594);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O2 == companion.m12453a()) {
                if (arrayList.isEmpty()) {
                    function1.invoke(null);
                    option = null;
                } else {
                    function1.invoke(tripsUISelect.m186087g().get(0).getTripsUIOption());
                    option = (Option) arrayList.get(0);
                }
                objMo12199O2 = C53513x2.m167685f(option, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            final InterfaceC53449i1 interfaceC53449i13 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            TripsUISelect.Icon icon2 = tripsUISelect.getIcon();
            String token = (icon2 == null || (icon = icon2.getIcon()) == null) ? null : icon.getToken();
            interfaceC3048aMo12172C.mo12271u(-1472029089);
            Integer numM195972m = token != null ? C62963h.m195972m(token, "icon__", interfaceC3048aMo12172C, 48, 0) : null;
            interfaceC3048aMo12172C.mo12262r();
            int iIntValue = numM195972m != null ? numM195972m.intValue() : C18515R.drawable.icon__access_time;
            String label = tripsUISelect.getLabel();
            IconData iconData = new IconData(iIntValue, null, null, 6, null);
            Option option2 = (Option) interfaceC53449i13.getValue();
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "Time Selector");
            interfaceC3048aMo12172C.mo12271u(-1472020239);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tripsUISelect) | ((i15 & 112) == 32) | interfaceC3048aMo12172C.mo12203Q(tracking);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O3 == companion.m12453a()) {
                interfaceC53449i1 = interfaceC53449i12;
                obj = new Function1() { // from class: gu2.d0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return C30739v0.m91731X(interfaceC53449i13, interfaceC53449i1, function1, tripsUISelect, tracking, (Option) obj3);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(obj);
            } else {
                interfaceC53449i1 = interfaceC53449i12;
                obj = objMo12199O3;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C75354a.m236218b(arrayList, option2, (Function1) obj, interfaceC53449i1, modifierM15206a, null, label, null, iconData, false, null, false, false, null, interfaceC3048a2, (IconData.f272847d << 24) | 27648, 0, 16032);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: gu2.e0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    return C30739v0.m91732Y(tripsUISelect, function1, i14, (InterfaceC3048a) obj3, ((Integer) obj4).intValue());
                }
            });
        }
    }

    /* renamed from: X */
    public static final Unit m91731X(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, Function1 function1, TripsUISelect tripsUISelect, InterfaceC74590v interfaceC74590v, Option it) {
        TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics;
        Intrinsics.checkNotNullParameter(it, "it");
        interfaceC53449i1.setValue(it);
        interfaceC53449i12.setValue(Boolean.FALSE);
        List<TripsUISelect.Option> listM186087g = tripsUISelect.m186087g();
        Integer intOrNull = StringsKt.toIntOrNull(it.getIdentifier());
        function1.invoke(listM186087g.get(intOrNull != null ? intOrNull.intValue() : 0).getTripsUIOption());
        TripsUISelect.ClickstreamAnalytics clickstreamAnalytics = tripsUISelect.getClickstreamAnalytics();
        if (clickstreamAnalytics != null && (tripsUIClickstreamAnalytics = clickstreamAnalytics.getTripsUIClickstreamAnalytics()) != null) {
            m91773t0(interfaceC74590v, tripsUIClickstreamAnalytics);
        }
        return Unit.f159932a;
    }

    /* renamed from: Y */
    public static final Unit m91732Y(TripsUISelect tripsUISelect, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m91730W(tripsUISelect, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:99:? A[RETURN, SYNTHETIC] */
    /* renamed from: Z */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m91733Z(androidx.compose.p019ui.Modifier r18, @org.jetbrains.annotations.NotNull final p60.TripsUIExternalRecommendationItemAddToItineraryButton r19, @org.jetbrains.annotations.NotNull final a03.C0083j r20, xb3.EnumC82438h r21, androidx.compose.runtime.InterfaceC3048a r22, final int r23, final int r24) {
        /*
            Method dump skipped, instructions count: 463
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gu2.C30739v0.m91733Z(androidx.compose.ui.Modifier, p60.c1, a03.j, xb3.h, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: a0 */
    public static final Unit m91735a0(InterfaceC53449i1 interfaceC53449i1) {
        interfaceC53449i1.setValue(Boolean.FALSE);
        return Unit.f159932a;
    }

    /* renamed from: b0 */
    public static final Unit m91737b0(Modifier modifier, TripsUIExternalRecommendationItemAddToItineraryButton tripsUIExternalRecommendationItemAddToItineraryButton, C0083j c0083j, EnumC82438h enumC82438h, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m91733Z(modifier, tripsUIExternalRecommendationItemAddToItineraryButton, c0083j, enumC82438h, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: c0 */
    public static final Unit m91739c0(InterfaceC53449i1 interfaceC53449i1) {
        interfaceC53449i1.setValue(Boolean.TRUE);
        return Unit.f159932a;
    }

    /* renamed from: d0 */
    public static final Unit m91741d0(InterfaceC53449i1 interfaceC53449i1, List list, C0083j c0083j, ContextInput contextInput, final InterfaceC77835d interfaceC77835d, TripsUIOption date, TripsUIOption time, final TripsUIExternalRecommendationItemSaveButton saveButton) {
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(saveButton, "saveButton");
        interfaceC53449i1.setValue(Boolean.FALSE);
        list.add(new GraphQLPairInput("startTime", time.getValue()));
        list.add(new GraphQLPairInput("startDate", date.getValue()));
        List<TripsUIExternalProductItemPrimer.ItemDatum> listM186303a = saveButton.getPrimer().getTripsUIExternalProductItemPrimer().m186303a();
        if (listM186303a != null) {
            for (TripsUIExternalProductItemPrimer.ItemDatum itemDatum : listM186303a) {
                list.add(new GraphQLPairInput(itemDatum.getOnGraphQLPair().getKey(), itemDatum.getOnGraphQLPair().getValue()));
            }
        }
        C30704e.m91646b(saveButton.getPrimer().getTripsUIExternalProductItemPrimer().getTripId(), saveButton.getPrimer().getTripsUIExternalProductItemPrimer().getItemType(), list, c0083j, contextInput, new Function1() { // from class: gu2.t0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C30739v0.m91743e0(interfaceC77835d, (TripsUIToast) obj);
            }
        }, new Function0() { // from class: gu2.u0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C30739v0.m91745f0(saveButton, interfaceC77835d);
            }
        });
        return Unit.f159932a;
    }

    /* renamed from: e0 */
    public static final Unit m91743e0(InterfaceC77835d interfaceC77835d, TripsUIToast tripToast) {
        Intrinsics.checkNotNullParameter(tripToast, "tripToast");
        m91765p0(tripToast, interfaceC77835d);
        return Unit.f159932a;
    }

    /* renamed from: f0 */
    public static final Unit m91745f0(TripsUIExternalRecommendationItemSaveButton tripsUIExternalRecommendationItemSaveButton, InterfaceC77835d interfaceC77835d) {
        m91765p0(tripsUIExternalRecommendationItemSaveButton.getErrorToast().getTripsUIToast(), interfaceC77835d);
        return Unit.f159932a;
    }

    /* renamed from: g0 */
    public static final void m91747g0(@NotNull final TripsUIExternalRecommendationItemAddToItineraryButtonDialog data, @NotNull final Function3<? super TripsUIOption, ? super TripsUIOption, ? super TripsUIExternalRecommendationItemSaveButton, Unit> onAdd, @NotNull final Function0<Unit> onDismiss, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(onAdd, "onAdd");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-235116287);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onAdd) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onDismiss) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-235116287, i15, -1, "com.eg.shareduicomponents.trips.externalRecommendation.TripsUIExternalRecommendationItemAddToItineraryButtonDialog (TripsUIExternalRecommendationItemAddToItinerary.kt:200)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            interfaceC3048aMo12172C.mo12271u(-1059962119);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53473n2.m167575a(0);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53434f1 interfaceC53434f1 = (InterfaceC53434f1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1059960455);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53473n2.m167575a(0);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            final InterfaceC53434f1 interfaceC53434f12 = (InterfaceC53434f1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            AbstractC7990d.c cVar = new AbstractC7990d.c(false, C76975c.m241308e(-1123897621, true, new a(data, onAdd, onDismiss), interfaceC3048aMo12172C, 54), 1, null);
            EnumC7989c enumC7989c = EnumC7989c.f41017g;
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "Add To Itinerary Popup");
            interfaceC3048aMo12172C.mo12271u(-1059939000);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function1() { // from class: gu2.v
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C30739v0.m91757l0(interfaceC53434f12, interfaceC53434f1, (InterfaceC3348w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM14150a = C3343t0.m14150a(modifierM15206a, (Function1) objMo12199O3);
            String referrerId = data.getDialog().getTripsUIDialog().getAnalytics().getClientSideImpressionEventAnalytics().getReferrerId();
            ComposableSize composableSize = new ComposableSize(m91753j0(interfaceC53434f12), m91749h0(interfaceC53434f1));
            interfaceC3048aMo12172C.mo12271u(-1059923788);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(data);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new Function0() { // from class: gu2.w
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C30739v0.m91759m0(tracking, data);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM245735z = C78233p.m245735z(modifierM14150a, referrerId, composableSize, false, false, true, null, (Function0) objMo12199O4, 44, null);
            interfaceC3048aMo12172C.mo12271u(-1059951374);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(data) | ((i15 & 896) == 256);
            Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O5 == companion.m12453a()) {
                objMo12199O5 = new Function0() { // from class: gu2.x
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C30739v0.m91761n0(tracking, data, onDismiss);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O5);
            }
            interfaceC3048aMo12172C.mo12262r();
            C87005e.m273033a(cVar, modifierM245735z, true, enumC7989c, (Function0) objMo12199O5, interfaceC3048aMo12172C, AbstractC7990d.c.f41033d | 3456, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: gu2.y
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C30739v0.m91763o0(data, onAdd, onDismiss, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h0 */
    public static final int m91749h0(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: i0 */
    public static final void m91751i0(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }

    /* renamed from: j0 */
    public static final int m91753j0(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: k0 */
    public static final void m91755k0(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }

    /* renamed from: l0 */
    public static final Unit m91757l0(InterfaceC53434f1 interfaceC53434f1, InterfaceC53434f1 interfaceC53434f12, InterfaceC3348w layoutCoordinates) {
        Intrinsics.checkNotNullParameter(layoutCoordinates, "layoutCoordinates");
        m91755k0(interfaceC53434f1, C42769r.m134845f(layoutCoordinates.mo14052b()));
        m91751i0(interfaceC53434f12, C42769r.m134846g(layoutCoordinates.mo14052b()));
        return Unit.f159932a;
    }

    /* renamed from: m0 */
    public static final Unit m91759m0(InterfaceC74590v interfaceC74590v, TripsUIExternalRecommendationItemAddToItineraryButtonDialog tripsUIExternalRecommendationItemAddToItineraryButtonDialog) {
        C84037a.m264406c(interfaceC74590v, tripsUIExternalRecommendationItemAddToItineraryButtonDialog.getDialog().getTripsUIDialog().getAnalytics().getClientSideImpressionEventAnalytics(), null, 2, null);
        return Unit.f159932a;
    }

    /* renamed from: n0 */
    public static final Unit m91761n0(InterfaceC74590v interfaceC74590v, TripsUIExternalRecommendationItemAddToItineraryButtonDialog tripsUIExternalRecommendationItemAddToItineraryButtonDialog, Function0 function0) {
        C68042r.m213549l(interfaceC74590v, tripsUIExternalRecommendationItemAddToItineraryButtonDialog.getDialog().getTripsUIDialog().getCloseAnalytics().getClientSideAnalytics());
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: o0 */
    public static final Unit m91763o0(TripsUIExternalRecommendationItemAddToItineraryButtonDialog tripsUIExternalRecommendationItemAddToItineraryButtonDialog, Function3 function3, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m91747g0(tripsUIExternalRecommendationItemAddToItineraryButtonDialog, function3, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: p0 */
    public static final void m91765p0(TripsUIToast tripsUIToast, InterfaceC77835d interfaceC77835d) {
        UiLinkAction uiLinkAction;
        String text = tripsUIToast.getText();
        String actionText = tripsUIToast.getActionText();
        TripsUIToast.Action action = tripsUIToast.getAction();
        interfaceC77835d.publish(new C74247k0(new TripsToastSignalPayload(text, actionText, (action == null || (uiLinkAction = action.getUiLinkAction()) == null) ? null : C60976f.m190426a(uiLinkAction), null, null, C7025a.m30038a(tripsUIToast), false, null, 216, null)));
        interfaceC77835d.publish(new C74268v());
    }

    /* renamed from: q0 */
    public static final void m91767q0(InterfaceC74590v interfaceC74590v, TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics) {
        interfaceC74590v.track(C30706f.m91648a(tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent()), tripsUIClickstreamAnalytics.getPayload());
    }

    /* renamed from: r0 */
    public static final void m91769r0(InterfaceC74590v interfaceC74590v, TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics) {
        interfaceC74590v.track(C30706f.m91650c(tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent()), tripsUIClickstreamAnalytics.getPayload());
    }

    /* renamed from: s0 */
    public static final void m91771s0(InterfaceC74590v interfaceC74590v, TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics) {
        interfaceC74590v.track(C30706f.m91657j(tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent()), tripsUIClickstreamAnalytics.getPayload());
    }

    /* renamed from: t0 */
    public static final void m91773t0(InterfaceC74590v interfaceC74590v, TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics) {
        interfaceC74590v.track(C30706f.m91664q(tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent()), tripsUIClickstreamAnalytics.getPayload());
    }
}

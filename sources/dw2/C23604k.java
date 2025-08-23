package dw2;

import android.content.Context;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.p063eg.shareduicomponents.common.composable.C9068b;
import cu2.C20689a;
import db3.C21574e;
import dw2.C23604k;
import g60.TripsUICreateTripAndSaveItemSaveButton;
import g60.TripsUICreateTripPrimer;
import g60.TripsUISheetToolbarCreateTripButton;
import g60.TripsUITripPlanningPrimer;
import g60.TripsUITripPlanningSheet;
import g60.TripsUITripPlanningSheetToolbar;
import ge.EgdsTextInputFieldFragment;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import ke.UisPrimeClientSideAnalytics;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import ma.AbstractC46506w0;
import md0.TripsUITripItemContextInput;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import rz2.C66903q;
import s72.C68036l;
import s72.C68042r;
import t50.TripsUIButton;
import t50.TripsUIPrimaryButton;
import t50.TripsUITripItemContext;
import tv2.AbstractC74249l0;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import vu2.InterfaceC78415a;
import ww2.C81002c;
import xb3.AbstractC82436f;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;
import xv2.C84037a;

/* compiled from: TripsUIPlanningSheet.kt */
@Metadata(m122959d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\u001aZ\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042+\u0010\r\u001a'\u0012\u001d\u0012\u001b\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t0\b¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\u00050\u0007H\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a;\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0003¢\u0006\u0004\b\u0013\u0010\u0014\u001aL\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0003\u001a\u00020\u00022+\u0010\r\u001a'\u0012\u001d\u0012\u001b\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t0\b¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\u00050\u0007H\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001aD\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002+\u0010\r\u001a'\u0012\u001d\u0012\u001b\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t0\b¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\u00050\u0007H\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u001b\u0010\u001b\u001a\u00020\u0002*\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u001b\u0010\u001e\u001a\u00020\u001d*\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u0013\u0010\"\u001a\u00020!*\u00020 H\u0002¢\u0006\u0004\b\"\u0010#\"\u0018\u0010(\u001a\u00020%*\u00020$8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'\"\u0018\u0010+\u001a\u00020\u0002*\u00020$8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b)\u0010*\"\u0018\u0010.\u001a\u00020\u001d*\u00020$8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b,\u0010-\"\u001a\u00102\u001a\u0004\u0018\u00010/*\u00020%8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b0\u00101\"\u001a\u00105\u001a\u0004\u0018\u00010\u0002*\u00020%8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b3\u00104\"\u001a\u00109\u001a\u0004\u0018\u000106*\u00020%8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b7\u00108\"\u0018\u0010<\u001a\u00020\u0002*\u00020\u00158BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b:\u0010;\"\u001e\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00020\b*\u00020\u00158BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b=\u0010>\"\u0018\u0010C\u001a\u00020@*\u00020\u00158BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bA\u0010B\"\u001a\u0010E\u001a\u0004\u0018\u00010\u0002*\u00020\u00158BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bD\u0010;\"\u001a\u0010H\u001a\u0004\u0018\u000106*\u00020\u00158BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bF\u0010G\"\u001a\u0010L\u001a\u0004\u0018\u00010I*\u00020\u00158BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bJ\u0010K\"\u0018\u0010+\u001a\u00020\u0002*\u00020%8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bM\u00104\"\u0018\u0010.\u001a\u00020\u001d*\u00020%8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bN\u0010O\"\u0018\u0010S\u001a\u00020P*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bQ\u0010R\"\u0018\u0010V\u001a\u00020$*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bT\u0010U¨\u0006W"}, m122960d2 = {"Lg60/o3;", "sheet", "", "telemetryComponentName", "Lkotlin/Function0;", "", "onDismiss", "Lkotlin/Function1;", "", "Ltv2/l0;", "Lkotlin/ParameterName;", "name", "signals", "onResult", "u", "(Lg60/o3;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "", "showCreateTripButton", "createTripOnClick", "n", "(Lg60/o3;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Lg60/e3$a;", "action", "j", "(Lg60/e3$a;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "r", "(Lg60/o3;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "C", "(Lg60/o3;Z)Ljava/lang/String;", "Lke/l;", "D", "(Lg60/o3;Z)Lke/l;", "Lt50/f5;", "Lmd0/ln4;", "U", "(Lt50/f5;)Lmd0/ln4;", "Lg60/s3;", "Lg60/e3;", "J", "(Lg60/s3;)Lg60/e3;", "createTrip", "G", "(Lg60/s3;)Ljava/lang/String;", "closeAccessibility", "I", "(Lg60/s3;)Lke/l;", "closeAnalytics", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "M", "(Lg60/e3;)Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "T", "(Lg60/e3;)Ljava/lang/String;", TextNodeElement.JSON_PROPERTY_TEXT, "Lke/m4;", "E", "(Lg60/e3;)Lke/m4;", "analytics", "L", "(Lg60/e3$a;)Ljava/lang/String;", "heading", "Q", "(Lg60/e3$a;)Ljava/util/List;", "secondaries", "Lge/ca;", "N", "(Lg60/e3$a;)Lge/ca;", "input", "R", "submitButton", "S", "(Lg60/e3$a;)Lke/m4;", "submitButtonAnalytics", "Lg60/n;", "K", "(Lg60/e3$a;)Lg60/n;", "createTripPrimer", "F", "H", "(Lg60/e3;)Lke/l;", "Lg60/l3;", "P", "(Lg60/o3;)Lg60/l3;", "primer", "O", "(Lg60/o3;)Lg60/s3;", "planningToolbar", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: dw2.k */
/* loaded from: classes2.dex */
public final class C23604k {

    /* compiled from: TripsUIPlanningSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: dw2.k$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TripsUITripPlanningSheet f82611d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f82612e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f82613f;

        /* renamed from: g */
        public final /* synthetic */ Function1<List<? extends AbstractC74249l0<?>>, Unit> f82614g;

        /* renamed from: h */
        public final /* synthetic */ String f82615h;

        /* JADX WARN: Multi-variable type inference failed */
        public a(TripsUITripPlanningSheet tripsUITripPlanningSheet, InterfaceC53449i1<Boolean> interfaceC53449i1, Function0<Unit> function0, Function1<? super List<? extends AbstractC74249l0<?>>, Unit> function1, String str) {
            this.f82611d = tripsUITripPlanningSheet;
            this.f82612e = interfaceC53449i1;
            this.f82613f = function0;
            this.f82614g = function1;
            this.f82615h = str;
        }

        /* renamed from: h */
        public static final Unit m69401h(InterfaceC53449i1 interfaceC53449i1) {
            interfaceC53449i1.setValue(Boolean.TRUE);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m69402g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1133025079, i14, -1, "com.eg.shareduicomponents.trips.tripItems.common.UpdateTripFullScreenDialog.<anonymous> (TripsUIPlanningSheet.kt:56)");
            }
            Modifier modifierM7571f = C2043r1.m7571f(C1882e.m6778d(Modifier.INSTANCE, C21574e.f74567a.m63399a(interfaceC3048a, C21574e.f74568b).m11277c(), null, 2, null), 0.0f, 1, null);
            TripsUITripPlanningSheet tripsUITripPlanningSheet = this.f82611d;
            final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f82612e;
            Function0<Unit> function0 = this.f82613f;
            Function1<List<? extends AbstractC74249l0<?>>, Unit> function1 = this.f82614g;
            String str = this.f82615h;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7571f);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            boolean z14 = !interfaceC53449i1.getValue().booleanValue();
            interfaceC3048a.mo12271u(-176879258);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: dw2.j
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C23604k.a.m69401h(interfaceC53449i1);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C23604k.m69387n(tripsUITripPlanningSheet, z14, (Function0) objMo12199O, function0, interfaceC3048a, 384);
            if (interfaceC53449i1.getValue().booleanValue()) {
                interfaceC3048a.mo12271u(-1188117185);
                if (C23604k.m69368P(tripsUITripPlanningSheet).getTripsUITripItemContext() != null) {
                    C23604k.m69383j(C23604k.m69362J(C23604k.m69367O(tripsUITripPlanningSheet)).getAction(), str, function1, interfaceC3048a, 0);
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(-1187828792);
                C23604k.m69391r(tripsUITripPlanningSheet, function1, interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
            }
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m69402g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: C */
    public static final String m69355C(TripsUITripPlanningSheet tripsUITripPlanningSheet, boolean z14) {
        return z14 ? m69359G(m69367O(tripsUITripPlanningSheet)) : m69358F(m69362J(m69367O(tripsUITripPlanningSheet)));
    }

    /* renamed from: D */
    public static final ClientSideAnalytics m69356D(TripsUITripPlanningSheet tripsUITripPlanningSheet, boolean z14) {
        return z14 ? m69361I(m69367O(tripsUITripPlanningSheet)) : m69360H(m69362J(m69367O(tripsUITripPlanningSheet)));
    }

    /* renamed from: E */
    public static final UisPrimeClientSideAnalytics m69357E(TripsUISheetToolbarCreateTripButton tripsUISheetToolbarCreateTripButton) {
        TripsUIButton.ClickAnalytics clickAnalytics = tripsUISheetToolbarCreateTripButton.getButton().getTripsUITertiaryButton().getTripsUIButton().getClickAnalytics();
        if (clickAnalytics != null) {
            return clickAnalytics.getUisPrimeClientSideAnalytics();
        }
        return null;
    }

    /* renamed from: F */
    public static final String m69358F(TripsUISheetToolbarCreateTripButton tripsUISheetToolbarCreateTripButton) {
        return tripsUISheetToolbarCreateTripButton.getAction().getTripsUISheetToolbarCreateTripButtonAction().getSheet().getTripsUICreateTripFormSheet().getToolbar().getTripsUISheetToolbar().getCloseAccessibility();
    }

    /* renamed from: G */
    public static final String m69359G(TripsUITripPlanningSheetToolbar tripsUITripPlanningSheetToolbar) {
        return tripsUITripPlanningSheetToolbar.getToolbar().getTripsUISheetToolbar().getCloseAccessibility();
    }

    /* renamed from: H */
    public static final ClientSideAnalytics m69360H(TripsUISheetToolbarCreateTripButton tripsUISheetToolbarCreateTripButton) {
        return tripsUISheetToolbarCreateTripButton.getAction().getTripsUISheetToolbarCreateTripButtonAction().getSheet().getTripsUICreateTripFormSheet().getToolbar().getTripsUISheetToolbar().getCloseAnalytics().getClientSideAnalytics();
    }

    /* renamed from: I */
    public static final ClientSideAnalytics m69361I(TripsUITripPlanningSheetToolbar tripsUITripPlanningSheetToolbar) {
        return tripsUITripPlanningSheetToolbar.getToolbar().getTripsUISheetToolbar().getCloseAnalytics().getClientSideAnalytics();
    }

    /* renamed from: J */
    public static final TripsUISheetToolbarCreateTripButton m69362J(TripsUITripPlanningSheetToolbar tripsUITripPlanningSheetToolbar) {
        return tripsUITripPlanningSheetToolbar.getCreateTripButton().getTripsUISheetToolbarCreateTripButton();
    }

    /* renamed from: K */
    public static final TripsUICreateTripPrimer m69363K(TripsUISheetToolbarCreateTripButton.Action action) {
        TripsUICreateTripAndSaveItemSaveButton.CreateTripPrimer createTripPrimer;
        TripsUICreateTripAndSaveItemSaveButton tripsUICreateTripAndSaveItemSaveButton = action.getTripsUISheetToolbarCreateTripButtonAction().getSheet().getTripsUICreateTripFormSheet().getSubmitButton().getTripsUICreateTripFormSheetSaveButton().getTripsUICreateTripAndSaveItemSaveButton();
        if (tripsUICreateTripAndSaveItemSaveButton == null || (createTripPrimer = tripsUICreateTripAndSaveItemSaveButton.getCreateTripPrimer()) == null) {
            return null;
        }
        return createTripPrimer.getTripsUICreateTripPrimer();
    }

    /* renamed from: L */
    public static final String m69364L(TripsUISheetToolbarCreateTripButton.Action action) {
        return action.getTripsUISheetToolbarCreateTripButtonAction().getSheet().getTripsUICreateTripFormSheet().getPrimary();
    }

    /* renamed from: M */
    public static final Icon m69365M(TripsUISheetToolbarCreateTripButton tripsUISheetToolbarCreateTripButton) {
        TripsUIButton.Icon icon = tripsUISheetToolbarCreateTripButton.getButton().getTripsUITertiaryButton().getTripsUIButton().getIcon();
        if (icon != null) {
            return icon.getIcon();
        }
        return null;
    }

    /* renamed from: N */
    public static final EgdsTextInputFieldFragment m69366N(TripsUISheetToolbarCreateTripButton.Action action) {
        return action.getTripsUISheetToolbarCreateTripButtonAction().getSheet().getTripsUICreateTripFormSheet().getTripNameInput().getEgdsTextInputFieldFragment();
    }

    /* renamed from: O */
    public static final TripsUITripPlanningSheetToolbar m69367O(TripsUITripPlanningSheet tripsUITripPlanningSheet) {
        return tripsUITripPlanningSheet.getToolbar().getTripsUITripPlanningSheetToolbar();
    }

    /* renamed from: P */
    public static final TripsUITripPlanningPrimer m69368P(TripsUITripPlanningSheet tripsUITripPlanningSheet) {
        return tripsUITripPlanningSheet.getTripPlanningPrimer().getTripsUITripPlanningPrimer();
    }

    /* renamed from: Q */
    public static final List<String> m69369Q(TripsUISheetToolbarCreateTripButton.Action action) {
        List<String> listM86185b = action.getTripsUISheetToolbarCreateTripButtonAction().getSheet().getTripsUICreateTripFormSheet().m86185b();
        return listM86185b == null ? C41063f.m123527n() : listM86185b;
    }

    /* renamed from: R */
    public static final String m69370R(TripsUISheetToolbarCreateTripButton.Action action) {
        TripsUICreateTripAndSaveItemSaveButton.Button button;
        TripsUIPrimaryButton tripsUIPrimaryButton;
        TripsUIButton tripsUIButton;
        TripsUICreateTripAndSaveItemSaveButton tripsUICreateTripAndSaveItemSaveButton = action.getTripsUISheetToolbarCreateTripButtonAction().getSheet().getTripsUICreateTripFormSheet().getSubmitButton().getTripsUICreateTripFormSheetSaveButton().getTripsUICreateTripAndSaveItemSaveButton();
        if (tripsUICreateTripAndSaveItemSaveButton == null || (button = tripsUICreateTripAndSaveItemSaveButton.getButton()) == null || (tripsUIPrimaryButton = button.getTripsUIPrimaryButton()) == null || (tripsUIButton = tripsUIPrimaryButton.getTripsUIButton()) == null) {
            return null;
        }
        return tripsUIButton.getPrimary();
    }

    /* renamed from: S */
    public static final UisPrimeClientSideAnalytics m69371S(TripsUISheetToolbarCreateTripButton.Action action) {
        TripsUICreateTripAndSaveItemSaveButton.Button button;
        TripsUIPrimaryButton tripsUIPrimaryButton;
        TripsUIButton tripsUIButton;
        TripsUIButton.ClickAnalytics clickAnalytics;
        TripsUICreateTripAndSaveItemSaveButton tripsUICreateTripAndSaveItemSaveButton = action.getTripsUISheetToolbarCreateTripButtonAction().getSheet().getTripsUICreateTripFormSheet().getSubmitButton().getTripsUICreateTripFormSheetSaveButton().getTripsUICreateTripAndSaveItemSaveButton();
        if (tripsUICreateTripAndSaveItemSaveButton == null || (button = tripsUICreateTripAndSaveItemSaveButton.getButton()) == null || (tripsUIPrimaryButton = button.getTripsUIPrimaryButton()) == null || (tripsUIButton = tripsUIPrimaryButton.getTripsUIButton()) == null || (clickAnalytics = tripsUIButton.getClickAnalytics()) == null) {
            return null;
        }
        return clickAnalytics.getUisPrimeClientSideAnalytics();
    }

    /* renamed from: T */
    public static final String m69372T(TripsUISheetToolbarCreateTripButton tripsUISheetToolbarCreateTripButton) {
        return tripsUISheetToolbarCreateTripButton.getButton().getTripsUITertiaryButton().getTripsUIButton().getPrimary();
    }

    /* renamed from: U */
    public static final TripsUITripItemContextInput m69373U(TripsUITripItemContext tripsUITripItemContext) {
        return new TripsUITripItemContextInput(tripsUITripItemContext.getItemId(), tripsUITripItemContext.getOperationType(), tripsUITripItemContext.getTripId());
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x04ce  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x04da  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x04de  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x050b  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0534  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0537  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0566  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0594  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m69383j(final g60.TripsUISheetToolbarCreateTripButton.Action r37, final java.lang.String r38, final kotlin.jvm.functions.Function1<? super java.util.List<? extends tv2.AbstractC74249l0<?>>, kotlin.Unit> r39, androidx.compose.runtime.InterfaceC3048a r40, final int r41) {
        /*
            Method dump skipped, instructions count: 1448
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: dw2.C23604k.m69383j(g60.e3$a, java.lang.String, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int):void");
    }

    /* renamed from: k */
    public static final Unit m69384k(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, TripsUISheetToolbarCreateTripButton.Action action, InterfaceC53449i1 interfaceC53449i13, String input) {
        Object next;
        Intrinsics.checkNotNullParameter(input, "input");
        interfaceC53449i1.setValue(input);
        List<EgdsTextInputFieldFragment.Validation> listM87447k = m69366N(action).m87447k();
        if (listM87447k == null) {
            listM87447k = C41063f.m123527n();
        }
        List<EgdsTextInputFieldFragment.Validation> list = listM87447k;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(C20689a.m60623c((EgdsTextInputFieldFragment.Validation) it.next(), input));
        }
        Iterator it4 = arrayList.iterator();
        while (true) {
            if (!it4.hasNext()) {
                next = null;
                break;
            }
            next = it4.next();
            if (!StringsKt.m130339n0((String) next)) {
                break;
            }
        }
        String str = (String) next;
        if (str == null) {
            str = "";
        }
        interfaceC53449i12.setValue(str);
        interfaceC53449i13.setValue(Boolean.valueOf(!StringsKt.m130339n0((CharSequence) interfaceC53449i1.getValue()) && StringsKt.m130339n0((CharSequence) interfaceC53449i12.getValue())));
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m69385l(InterfaceC53449i1 interfaceC53449i1, InterfaceC78415a interfaceC78415a, InterfaceC74590v interfaceC74590v, TripsUISheetToolbarCreateTripButton.Action action) {
        if (((Boolean) interfaceC53449i1.getValue()).booleanValue()) {
            interfaceC78415a.execute();
        }
        C84037a.m264407d(interfaceC74590v, m69371S(action), null, null, 6, null);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m69386m(TripsUISheetToolbarCreateTripButton.Action action, String str, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m69383j(action, str, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final void m69387n(final TripsUITripPlanningSheet tripsUITripPlanningSheet, final boolean z14, final Function0<Unit> function0, final Function0<Unit> function02, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1575334646);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripsUITripPlanningSheet) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function02) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1575334646, i15, -1, "com.eg.shareduicomponents.trips.tripItems.common.Toolbar (TripsUIPlanningSheet.kt:90)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(modifierM7573h, 0.0f, c18518c.m48112A5(interfaceC3048aMo12172C, i16), 0.0f, c18518c.m48112A5(interfaceC3048aMo12172C, i16), 5, null);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7424e(), InterfaceC3070c.INSTANCE.m12806i(), interfaceC3048aMo12172C, 54);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            Modifier modifierM15206a = C3519q2.m15206a(companion, "TripsMenuItemUpdateTrip_CloseButton");
            EnumC82438h enumC82438h = EnumC82438h.f340253g;
            AbstractC82441k.Tertiary tertiary = new AbstractC82441k.Tertiary(enumC82438h, null, 2, null);
            AbstractC82436f.IconOnly iconOnly = new AbstractC82436f.IconOnly(C18376R.drawable.icon__close, m69355C(tripsUITripPlanningSheet, z14));
            interfaceC3048aMo12172C.mo12271u(-633892698);
            boolean zMo12203Q = ((i15 & 112) == 32) | ((i15 & 7168) == 2048) | interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(tripsUITripPlanningSheet);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: dw2.g
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C23604k.m69388o(function02, tracking, tripsUITripPlanningSheet, z14);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            int i17 = i15;
            EGDSButtonKt.m45618g(tertiary, (Function0) objMo12199O, modifierM15206a, iconOnly, null, null, false, false, false, null, interfaceC3048aMo12172C, 390, 1008);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            interfaceC3048aMo12172C.mo12271u(-633887335);
            if (z14) {
                AbstractC82441k.Tertiary tertiary2 = new AbstractC82441k.Tertiary(enumC82438h, null, 2, null);
                Icon iconM69365M = m69365M(m69362J(m69367O(tripsUITripPlanningSheet)));
                interfaceC3048aMo12172C.mo12271u(-633878120);
                AbstractC82436f leading = iconM69365M == null ? null : new AbstractC82436f.Leading(C68036l.m213517a((Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g()), iconM69365M.getToken()), null, 2, null);
                interfaceC3048aMo12172C.mo12262r();
                if (leading == null) {
                    leading = AbstractC82436f.d.f340245d;
                }
                EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(tertiary2, leading, m69372T(m69362J(m69367O(tripsUITripPlanningSheet))), false, false, false, null, Constants.SWIPE_MIN_DISTANCE, null);
                interfaceC3048aMo12172C.mo12271u(-633864140);
                boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(tracking) | ((i17 & 896) == 256) | interfaceC3048aMo12172C.mo12203Q(tripsUITripPlanningSheet);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: dw2.h
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C23604k.m69389p(function0, tracking, tripsUITripPlanningSheet);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O2, null, null, interfaceC3048aMo12172C, 0, 12);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: dw2.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C23604k.m69390q(tripsUITripPlanningSheet, z14, function0, function02, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: o */
    public static final Unit m69388o(Function0 function0, InterfaceC74590v interfaceC74590v, TripsUITripPlanningSheet tripsUITripPlanningSheet, boolean z14) {
        function0.invoke();
        C68042r.m213549l(interfaceC74590v, m69356D(tripsUITripPlanningSheet, z14));
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m69389p(Function0 function0, InterfaceC74590v interfaceC74590v, TripsUITripPlanningSheet tripsUITripPlanningSheet) {
        function0.invoke();
        C84037a.m264407d(interfaceC74590v, m69357E(m69362J(m69367O(tripsUITripPlanningSheet))), null, null, 6, null);
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m69390q(TripsUITripPlanningSheet tripsUITripPlanningSheet, boolean z14, Function0 function0, Function0 function02, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m69387n(tripsUITripPlanningSheet, z14, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final void m69391r(final TripsUITripPlanningSheet tripsUITripPlanningSheet, final Function1<? super List<? extends AbstractC74249l0<?>>, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        TripsUITripItemContext tripsUITripItemContext;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(209080640);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripsUITripPlanningSheet) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(209080640, i15, -1, "com.eg.shareduicomponents.trips.tripItems.common.UpdateTrip (TripsUIPlanningSheet.kt:217)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "TripsMenuItemUpdateTrip_TripPlanningView");
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            AbstractC46506w0.Companion companion2 = AbstractC46506w0.INSTANCE;
            TripsUITripPlanningPrimer.TripsUITripItemContext tripsUITripItemContext2 = m69368P(tripsUITripPlanningSheet).getTripsUITripItemContext();
            AbstractC46506w0 abstractC46506w0M146519c = companion2.m146519c((tripsUITripItemContext2 == null || (tripsUITripItemContext = tripsUITripItemContext2.getTripsUITripItemContext()) == null) ? null : m69373U(tripsUITripItemContext));
            interfaceC3048aMo12172C.mo12271u(664814890);
            boolean z14 = (i15 & 112) == 32;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: dw2.e
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C23604k.m69392s(function1);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C81002c.m256212b(null, abstractC46506w0M146519c, null, null, null, false, null, null, null, (Function0) objMo12199O, interfaceC3048aMo12172C, 0, 509);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: dw2.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C23604k.m69393t(tripsUITripPlanningSheet, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: s */
    public static final Unit m69392s(Function1 function1) {
        function1.invoke(C41063f.m123527n());
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m69393t(TripsUITripPlanningSheet tripsUITripPlanningSheet, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m69391r(tripsUITripPlanningSheet, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final void m69394u(@NotNull final TripsUITripPlanningSheet sheet, @NotNull final String telemetryComponentName, @NotNull final Function0<Unit> onDismiss, @NotNull final Function1<? super List<? extends AbstractC74249l0<?>>, Unit> onResult, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(sheet, "sheet");
        Intrinsics.checkNotNullParameter(telemetryComponentName, "telemetryComponentName");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1550412510);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(sheet) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(telemetryComponentName) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onDismiss) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onResult) ? 2048 : 1024;
        }
        int i16 = i15;
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1550412510, i16, -1, "com.eg.shareduicomponents.trips.tripItems.common.UpdateTripFullScreenDialog (TripsUIPlanningSheet.kt:50)");
            }
            interfaceC3048aMo12172C.mo12271u(-872618013);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C9068b.m35798d(true, false, onDismiss, C76975c.m241308e(-1133025079, true, new a(sheet, (InterfaceC53449i1) objMo12199O, onDismiss, onResult, telemetryComponentName), interfaceC3048aMo12172C, 54), interfaceC3048a2, (i16 & 896) | 3078, 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: dw2.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C23604k.m69395v(sheet, telemetryComponentName, onDismiss, onResult, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: v */
    public static final Unit m69395v(TripsUITripPlanningSheet tripsUITripPlanningSheet, String str, Function0 function0, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m69394u(tripsUITripPlanningSheet, str, function0, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}

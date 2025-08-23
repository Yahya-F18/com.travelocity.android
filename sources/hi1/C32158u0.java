package hi1;

import ad3.EGDSRadioButtonAttributes;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2039q;
import androidx.compose.foundation.lazy.C2080b;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.p019ui.C3067R;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd3.AbstractC7990d;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18443m0;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.components.core.composables.EGDSTypographyAttributes;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import ge.EgdsButton;
import hi1.C32158u0;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52077e;
import org.jetbrains.annotations.NotNull;
import p607t1.C71330i;
import p658v0.C76975c;
import rz2.C66903q;
import s72.C68042r;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import za3.C87006f;

/* compiled from: OfferRadioGroupDialog.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\u001a9\u0010\b\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\u000b²\u0006\u000e\u0010\n\u001a\u00020\u00068\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lhi1/b;", "data", "Lkotlin/Function0;", "", "onDismiss", "Lkotlin/Function1;", "", "onUpdate", "d", "(Lhi1/b;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "activities_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: hi1.u0 */
/* loaded from: classes18.dex */
public final class C32158u0 {

    /* compiled from: OfferRadioGroupDialog.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: hi1.u0$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ActivityRadioGroupDialogData f120913d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f120914e;

        /* renamed from: f */
        public final /* synthetic */ Function1<Integer, Unit> f120915f;

        /* compiled from: OfferRadioGroupDialog.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: hi1.u0$a$a, reason: collision with other inner class name */
        public static final class C89757a implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ ActivityRadioGroupDialogData f120916d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC53449i1<Integer> f120917e;

            public C89757a(ActivityRadioGroupDialogData activityRadioGroupDialogData, InterfaceC53449i1<Integer> interfaceC53449i1) {
                this.f120916d = activityRadioGroupDialogData;
                this.f120917e = interfaceC53449i1;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* renamed from: h */
            public static final Unit m95223h(InterfaceC53449i1 interfaceC53449i1, int i14) {
                a.m95218n(interfaceC53449i1, i14);
                return Unit.f159932a;
            }

            /* renamed from: g */
            public final void m95224g(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(item, "$this$item");
                if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-614712284, i14, -1, "com.eg.shareduicomponents.activities.lx.pdp.offers.OfferRadioGroupDialog.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (OfferRadioGroupDialog.kt:53)");
                }
                Modifier modifierM7352o = C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48128C5(interfaceC3048a, C18518c.f60318b), 0.0f, 0.0f, 13, null);
                List<EGDSRadioButtonAttributes> listM95153b = this.f120916d.getRadioGroupData().m95153b();
                interfaceC3048a.mo12271u(-1000551743);
                InterfaceC53449i1<Integer> interfaceC53449i1 = this.f120917e;
                Object objMo12199O = interfaceC3048a.mo12199O();
                InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
                if (objMo12199O == companion.m12453a()) {
                    objMo12199O = C53513x2.m167685f(Integer.valueOf(a.m95217m(interfaceC53449i1)), null, 2, null);
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O;
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12271u(-1000555543);
                final InterfaceC53449i1<Integer> interfaceC53449i13 = this.f120917e;
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (objMo12199O2 == companion.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: hi1.t0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C32158u0.a.C89757a.m95223h(interfaceC53449i13, ((Integer) obj).intValue());
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                interfaceC3048a.mo12262r();
                C18443m0.m46090d(listM95153b, modifierM7352o, (Function1) objMo12199O2, null, interfaceC53449i12, interfaceC3048a, 24960, 8);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
                m95224g(interfaceC2082c, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(ActivityRadioGroupDialogData activityRadioGroupDialogData, InterfaceC74590v interfaceC74590v, Function1<? super Integer, Unit> function1) {
            this.f120913d = activityRadioGroupDialogData;
            this.f120914e = interfaceC74590v;
            this.f120915f = function1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: m */
        public static final int m95217m(InterfaceC53449i1<Integer> interfaceC53449i1) {
            return interfaceC53449i1.getValue().intValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: n */
        public static final void m95218n(InterfaceC53449i1<Integer> interfaceC53449i1, int i14) {
            interfaceC53449i1.setValue(Integer.valueOf(i14));
        }

        /* renamed from: r */
        public static final Unit m95219r(ActivityRadioGroupDialogData activityRadioGroupDialogData, InterfaceC53449i1 interfaceC53449i1, InterfaceC2252x LazyColumn) {
            Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
            InterfaceC2252x.m8447f(LazyColumn, null, null, C76975c.m241306c(-614712284, true, new C89757a(activityRadioGroupDialogData, interfaceC53449i1)), 3, null);
            return Unit.f159932a;
        }

        /* renamed from: v */
        public static final Unit m95220v(InterfaceC74590v interfaceC74590v, ActivityRadioGroupDialogData activityRadioGroupDialogData, Function1 function1, InterfaceC53449i1 interfaceC53449i1) {
            EgdsButton.Analytics analytics;
            EgdsButton doneButton = activityRadioGroupDialogData.getDoneButton();
            C68042r.m213549l(interfaceC74590v, (doneButton == null || (analytics = doneButton.getAnalytics()) == null) ? null : analytics.getClientSideAnalytics());
            function1.invoke(Integer.valueOf(m95217m(interfaceC53449i1)));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m95221k(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        /* renamed from: k */
        public final void m95221k(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1823020262, i14, -1, "com.eg.shareduicomponents.activities.lx.pdp.offers.OfferRadioGroupDialog.<anonymous> (OfferRadioGroupDialog.kt:43)");
            }
            interfaceC3048a.mo12271u(481475265);
            ActivityRadioGroupDialogData activityRadioGroupDialogData = this.f120913d;
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Integer.valueOf(activityRadioGroupDialogData.getRadioGroupData().getSelectedIndex()), null, 2, null);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048a.mo12262r();
            final ActivityRadioGroupDialogData activityRadioGroupDialogData2 = this.f120913d;
            final InterfaceC74590v interfaceC74590v = this.f120914e;
            final Function1<Integer, Unit> function1 = this.f120915f;
            Modifier.Companion companion2 = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, companion2);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            String radioHeading = activityRadioGroupDialogData2.getRadioGroupData().getRadioHeading();
            if (radioHeading == null) {
                radioHeading = "";
            }
            C18400a1.m45685a(null, new EGDSTypographyAttributes(radioHeading, null, false, null, null, 0, 62, null), AbstractC52077e.h.f208223b, interfaceC3048a, (EGDSTypographyAttributes.f58720g << 3) | (AbstractC52077e.h.f208232k << 6), 1);
            Modifier modifierM7546b = InterfaceC2039q.m7546b(c2044s, companion2, 1.0f, false, 2, null);
            interfaceC3048a.mo12271u(1596097038);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(activityRadioGroupDialogData2);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: hi1.r0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C32158u0.a.m95219r(activityRadioGroupDialogData2, interfaceC53449i1, (InterfaceC2252x) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            C2080b.m7739a(modifierM7546b, null, null, false, null, null, null, false, (Function1) objMo12199O2, interfaceC3048a, 0, 254);
            AbstractC82441k.d dVar = AbstractC82441k.d.f340283b;
            EgdsButton doneButton = activityRadioGroupDialogData2.getDoneButton();
            EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(dVar, null, doneButton != null ? doneButton.getPrimary() : null, false, false, false, null, 122, null);
            interfaceC3048a.mo12271u(1596120921);
            boolean zMo12203Q2 = interfaceC3048a.mo12203Q(interfaceC74590v) | interfaceC3048a.mo12203Q(activityRadioGroupDialogData2) | interfaceC3048a.mo12268t(function1);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (zMo12203Q2 || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function0() { // from class: hi1.s0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C32158u0.a.m95220v(interfaceC74590v, activityRadioGroupDialogData2, function1, interfaceC53449i1);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            interfaceC3048a.mo12262r();
            EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O3, null, null, interfaceC3048a, 0, 12);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* renamed from: d */
    public static final void m95209d(@NotNull final ActivityRadioGroupDialogData data, @NotNull final Function0<Unit> onDismiss, @NotNull final Function1<? super Integer, Unit> onUpdate, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Intrinsics.checkNotNullParameter(onUpdate, "onUpdate");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-206564406);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onDismiss) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onUpdate) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-206564406, i15, -1, "com.eg.shareduicomponents.activities.lx.pdp.offers.OfferRadioGroupDialog (OfferRadioGroupDialog.kt:31)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            interfaceC3048aMo12172C.mo12271u(699789619);
            int i16 = i15 & 112;
            boolean z14 = i16 == 32;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: hi1.o0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C32158u0.m95210e(onDismiss);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            Function0 function0 = (Function0) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            String toolBarHeading = data.getToolBarHeading();
            if (toolBarHeading == null) {
                toolBarHeading = "";
            }
            String str = toolBarHeading;
            String strM223057b = C71330i.m223057b(C3067R.string.close_sheet, interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12271u(699797059);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(data) | (i16 == 32);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: hi1.p0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C32158u0.m95211f(tracking, data, onDismiss);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C87006f.m273043a(null, null, function0, new AbstractC7990d.e(str, (Function0) objMo12199O2, strM223057b, null, null, null, false, C76975c.m241308e(-1823020262, true, new a(data, tracking, onUpdate), interfaceC3048aMo12172C, 54), Constants.SWIPE_MIN_DISTANCE, null), false, interfaceC3048aMo12172C, (AbstractC7990d.e.f41035o << 9) | 24576, 3);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hi1.q0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C32158u0.m95212g(data, onDismiss, onUpdate, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final Unit m95210e(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m95211f(InterfaceC74590v interfaceC74590v, ActivityRadioGroupDialogData activityRadioGroupDialogData, Function0 function0) {
        C68042r.m213549l(interfaceC74590v, activityRadioGroupDialogData.getCloseAnalytics());
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m95212g(ActivityRadioGroupDialogData activityRadioGroupDialogData, Function0 function0, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m95209d(activityRadioGroupDialogData, function0, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}

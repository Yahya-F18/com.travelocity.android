package z32;

import androidx.compose.foundation.C2654u;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import er.FlightSelectableBaggageAncillaryOptionFragment;
import io.ably.lib.transport.Defaults;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.EnumC46789an;
import mp.FlightSelectableBaggageCardFragment;
import mp.FlightsBaggageCheckboxFragment;
import mp.FlightsBaggagePerTravelerFragment;
import mp.FlightsBaggageRadioButtonGroupFragment;
import org.jetbrains.annotations.NotNull;
import p275h1.AbstractC31158c;
import p607t1.C71326e;
import p689w1.EnumC78664a;
import pc3.EnumC59867a;
import qr1.C62963h;
import re.IconFragment;
import s72.C68031g;
import tz2.InterfaceC74590v;
import w32.AbstractC78815g;
import w32.AbstractC78820l;
import w32.BaggageCardInfo;
import w32.C78811c;
import w32.EnumC78819k;
import w32.EnumC78823o;
import w32.WeightSelectionData;
import x32.C81546d;
import z32.C86746q;

/* compiled from: BagSteppedAncillaryDetails.kt */
@Metadata(m122959d1 = {"\u0000\u0090\u0001\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a{\u0010\u0014\u001a\u00020\u00122\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\t2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\f0\t2\u0006\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u0010H\u0001¢\u0006\u0004\b\u0014\u0010\u0015\u001a}\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\u001b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\f0\u001b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u0010H\u0003¢\u0006\u0004\b\u001c\u0010\u001d\u001a]\u0010#\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u0010H\u0003¢\u0006\u0004\b#\u0010$\u001a=\u0010)\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010&\u001a\u0004\u0018\u00010%2\u0006\u0010'\u001a\u00020\u00052\b\u0010(\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b)\u0010*\u001ak\u00102\u001a\u00020\u00122\u0006\u0010,\u001a\u00020+2\u0006\u0010!\u001a\u00020 2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010.\u001a\u0004\u0018\u00010-2\b\u00100\u001a\u0004\u0018\u00010/2\b\u00101\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0016\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00072\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u0010H\u0003¢\u0006\u0004\b2\u00103\u001a+\u00104\u001a\u00020\u00122\u0006\u0010'\u001a\u00020\u00052\b\u0010(\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b4\u00105\u001a\u0019\u00106\u001a\u00020\u00122\b\u0010&\u001a\u0004\u0018\u00010%H\u0003¢\u0006\u0004\b6\u00107\u001a!\u00108\u001a\u00020\u00122\u0006\u0010,\u001a\u00020+2\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b8\u00109\u001a!\u0010;\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020:2\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b;\u0010<\u001a=\u0010=\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\t2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\tH\u0002¢\u0006\u0004\b=\u0010>\u001a=\u0010?\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\f0\t2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\f0\tH\u0002¢\u0006\u0004\b?\u0010>\u001a\u0013\u0010@\u001a\u00020\n*\u00020\u000eH\u0000¢\u0006\u0004\b@\u0010A\u001a\u0013\u0010C\u001a\u00020B*\u00020\u000eH\u0000¢\u0006\u0004\bC\u0010D\u001aO\u0010F\u001a\u00020\u00112\u0006\u0010E\u001a\u00020\u00112\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\u001b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\f0\u001b2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\bF\u0010G¨\u0006H"}, m122960d2 = {"", "Lmp/j3$b;", "ancillaryOptions", "", "selectedPillIndex", "", "tripType", "Landroidx/compose/ui/Modifier;", "modifier", "", "Lw32/k;", "ancillaryCheckBoxState", "Lw32/q;", "ancillaryRadioButtonState", "", "shouldApplyBagDisableLogic", "Lkotlin/Function1;", "Lw32/g;", "", "onBaggageSteppedAncillaryAction", "z", "(Ljava/util/List;ILjava/lang/String;Landroidx/compose/ui/Modifier;Ljava/util/Map;Ljava/util/Map;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "ancillaryContentIndex", "Lw32/l;", "bagCardContent", "Lmd0/an;", "baggageType", "", "B", "(ILw32/l;Lmd0/an;Ljava/util/Map;Ljava/util/Map;ZLjava/lang/String;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lmp/k0$f;", "selectableAncillary", "Lw32/f;", "baggageInfo", "checkBoxState", "m", "(Lmp/k0$f;Lw32/f;Lw32/k;ILmd0/an;Ljava/lang/String;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lmp/k0$d;", "baggageIcon", "baggageLabel", "baggageSubLabel", "p", "(Lmp/k0$f;Lmp/k0$d;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Lmp/k0$a;", "ancillaryApplicability", "Lmp/k0$b;", "bagsSteppedExpandoLink", "Lmp/y3;", "baggageRadioButtonGroup", "radioButtonState", "k", "(Lmp/k0$a;Lw32/f;Ljava/lang/String;Lmp/k0$b;Lmp/y3;Lw32/q;ILandroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "x", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", Defaults.ABLY_VERSION_PARAM, "(Lmp/k0$d;Landroidx/compose/runtime/a;I)V", "r", "(Lmp/k0$a;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Lmp/m2;", "t", "(Lmp/m2;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "H", "(Ljava/util/List;Ljava/util/Map;)Ljava/util/Map;", "I", "K", "(Z)Lw32/k;", "Lw32/o;", "L", "(Z)Lw32/o;", "action", "J", "(Lw32/g;Ljava/util/Map;Ljava/util/Map;Lmd0/an;Z)Lw32/g;", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: z32.q */
/* loaded from: classes19.dex */
public final class C86746q {

    /* compiled from: BagSteppedAncillaryDetails.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: z32.q$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ BaggageCardInfo f358043d;

        /* renamed from: e */
        public final /* synthetic */ FlightSelectableBaggageCardFragment.SelectableBaggageAncillary f358044e;

        public a(BaggageCardInfo baggageCardInfo, FlightSelectableBaggageCardFragment.SelectableBaggageAncillary selectableBaggageAncillary) {
            this.f358043d = baggageCardInfo;
            this.f358044e = selectableBaggageAncillary;
        }

        /* renamed from: a */
        public final void m272293a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-567847492, i14, -1, "com.eg.shareduicomponents.flights.flightInfoSite.ancillaries.bags.presentation.BagSteppedSelectableBaggageCard.<anonymous> (BagSteppedAncillaryDetails.kt:218)");
            }
            Modifier modifierM7573h = C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null);
            C86746q.m272282p(this.f358044e, this.f358043d.getBaggageIcon(), this.f358043d.getBaggageLabel(), this.f358043d.getBaggageSubLabel(), modifierM7573h, interfaceC3048a, 24576, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m272293a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: BagSteppedAncillaryDetails.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: z32.q$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC78820l f358045d;

        /* renamed from: e */
        public final /* synthetic */ Map<Integer, EnumC78819k> f358046e;

        /* renamed from: f */
        public final /* synthetic */ int f358047f;

        /* renamed from: g */
        public final /* synthetic */ EnumC46789an f358048g;

        /* renamed from: h */
        public final /* synthetic */ String f358049h;

        /* renamed from: i */
        public final /* synthetic */ Function1<AbstractC78815g, Unit> f358050i;

        /* renamed from: j */
        public final /* synthetic */ Map<Integer, WeightSelectionData> f358051j;

        /* renamed from: k */
        public final /* synthetic */ boolean f358052k;

        /* JADX WARN: Multi-variable type inference failed */
        public b(AbstractC78820l abstractC78820l, Map<Integer, EnumC78819k> map, int i14, EnumC46789an enumC46789an, String str, Function1<? super AbstractC78815g, Unit> function1, Map<Integer, WeightSelectionData> map2, boolean z14) {
            this.f358045d = abstractC78820l;
            this.f358046e = map;
            this.f358047f = i14;
            this.f358048g = enumC46789an;
            this.f358049h = str;
            this.f358050i = function1;
            this.f358051j = map2;
            this.f358052k = z14;
        }

        /* renamed from: i */
        public static final Unit m272296i(Function1 function1, Map map, Map map2, EnumC46789an enumC46789an, boolean z14, AbstractC78815g onSteppedSelectableAction) {
            Intrinsics.checkNotNullParameter(onSteppedSelectableAction, "onSteppedSelectableAction");
            function1.invoke(C86746q.m272264J(onSteppedSelectableAction, map, map2, enumC46789an, z14));
            return Unit.f159932a;
        }

        /* renamed from: k */
        public static final Unit m272297k(Function1 function1, Map map, Map map2, EnumC46789an enumC46789an, boolean z14, AbstractC78815g ancillaryAction) {
            Intrinsics.checkNotNullParameter(ancillaryAction, "ancillaryAction");
            function1.invoke(C86746q.m272264J(ancillaryAction, map, map2, enumC46789an, z14));
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m272298h(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1525227009, i14, -1, "com.eg.shareduicomponents.flights.flightInfoSite.ancillaries.bags.presentation.BagsSteppedCard.<anonymous> (BagSteppedAncillaryDetails.kt:123)");
            }
            AbstractC78820l abstractC78820l = this.f358045d;
            if (abstractC78820l instanceof AbstractC78820l.SelectableAncillaryContent) {
                interfaceC3048a.mo12271u(1949678229);
                Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "Baggage Selectable Ancillary Checkbox");
                FlightSelectableBaggageCardFragment.SelectableBaggageAncillary selectableAncillary = ((AbstractC78820l.SelectableAncillaryContent) this.f358045d).getSelectableAncillary();
                BaggageCardInfo baggageInfo = ((AbstractC78820l.SelectableAncillaryContent) this.f358045d).getBaggageInfo();
                EnumC78819k enumC78819k = this.f358046e.get(Integer.valueOf(this.f358047f));
                if (enumC78819k == null) {
                    enumC78819k = EnumC78819k.f323453d;
                }
                int i15 = this.f358047f;
                EnumC78819k enumC78819k2 = enumC78819k;
                EnumC46789an enumC46789an = this.f358048g;
                String str = this.f358049h;
                interfaceC3048a.mo12271u(-1045472850);
                boolean zMo12268t = interfaceC3048a.mo12268t(this.f358050i) | interfaceC3048a.mo12203Q(this.f358046e) | interfaceC3048a.mo12203Q(this.f358051j) | interfaceC3048a.mo12268t(this.f358048g) | interfaceC3048a.mo12274v(this.f358052k);
                final Function1<AbstractC78815g, Unit> function1 = this.f358050i;
                final Map<Integer, EnumC78819k> map = this.f358046e;
                final Map<Integer, WeightSelectionData> map2 = this.f358051j;
                final EnumC46789an enumC46789an2 = this.f358048g;
                final boolean z14 = this.f358052k;
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    Function1 function12 = new Function1() { // from class: z32.r
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C86746q.b.m272296i(function1, map, map2, enumC46789an2, z14, (AbstractC78815g) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(function12);
                    objMo12199O = function12;
                }
                interfaceC3048a.mo12262r();
                C86746q.m272279m(selectableAncillary, baggageInfo, enumC78819k2, i15, enumC46789an, str, modifierM15206a, (Function1) objMo12199O, interfaceC3048a, 1572864, 0);
                interfaceC3048a.mo12262r();
            } else if (abstractC78820l instanceof AbstractC78820l.AncillaryApplicabilityContent) {
                interfaceC3048a.mo12271u(1951195803);
                FlightSelectableBaggageCardFragment.AncillaryApplicability ancillaryApplicability = ((AbstractC78820l.AncillaryApplicabilityContent) this.f358045d).getAncillaryApplicability();
                BaggageCardInfo baggageInfo2 = ((AbstractC78820l.AncillaryApplicabilityContent) this.f358045d).getBaggageInfo();
                FlightSelectableBaggageCardFragment.BagSelectionExpando bagsSteppedExpandoLink = ((AbstractC78820l.AncillaryApplicabilityContent) this.f358045d).getBagsSteppedExpandoLink();
                FlightSelectableBaggageCardFragment.WeightSelectionRadioGroup weightSelectionRadioGroup = ((AbstractC78820l.AncillaryApplicabilityContent) this.f358045d).getWeightSelectionRadioGroup();
                FlightsBaggageRadioButtonGroupFragment flightsBaggageRadioButtonGroupFragment = weightSelectionRadioGroup != null ? weightSelectionRadioGroup.getFlightsBaggageRadioButtonGroupFragment() : null;
                Modifier modifierM7348k = C1998d1.m7348k(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), C18518c.f60317a.m48120B5(interfaceC3048a, C18518c.f60318b));
                WeightSelectionData weightSelectionData = this.f358051j.get(Integer.valueOf(this.f358047f));
                String str2 = this.f358049h;
                int i16 = this.f358047f;
                interfaceC3048a.mo12271u(-1045414113);
                boolean zMo12268t2 = interfaceC3048a.mo12268t(this.f358050i) | interfaceC3048a.mo12203Q(this.f358046e) | interfaceC3048a.mo12203Q(this.f358051j) | interfaceC3048a.mo12268t(this.f358048g) | interfaceC3048a.mo12274v(this.f358052k);
                final Function1<AbstractC78815g, Unit> function13 = this.f358050i;
                final Map<Integer, EnumC78819k> map3 = this.f358046e;
                final Map<Integer, WeightSelectionData> map4 = this.f358051j;
                final EnumC46789an enumC46789an3 = this.f358048g;
                final boolean z15 = this.f358052k;
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: z32.s
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C86746q.b.m272297k(function13, map3, map4, enumC46789an3, z15, (AbstractC78815g) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                interfaceC3048a.mo12262r();
                C86746q.m272277k(ancillaryApplicability, baggageInfo2, str2, bagsSteppedExpandoLink, flightsBaggageRadioButtonGroupFragment, weightSelectionData, i16, modifierM7348k, (Function1) objMo12199O2, interfaceC3048a, 0, 0);
                interfaceC3048a.mo12262r();
            } else {
                if (!Intrinsics.m123810e(abstractC78820l, AbstractC78820l.b.f323462a)) {
                    interfaceC3048a.mo12271u(-1045487472);
                    interfaceC3048a.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048a.mo12271u(1952941506);
                interfaceC3048a.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m272298h(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: BagSteppedAncillaryDetails.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: z32.q$c */
    public /* synthetic */ class c {

        /* renamed from: a */
        public static final /* synthetic */ int[] f358053a;

        static {
            int[] iArr = new int[EnumC78819k.values().length];
            try {
                iArr[EnumC78819k.f323454e.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC78819k.f323455f.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f358053a = iArr;
        }
    }

    /* renamed from: A */
    public static final Unit m272255A(List list, int i14, String str, Modifier modifier, Map map, Map map2, boolean z14, Function1 function1, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m272292z(list, i14, str, modifier, map, map2, z14, function1, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:115:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x010c  */
    /* renamed from: B */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m272256B(final int r23, final w32.AbstractC78820l r24, final md0.EnumC46789an r25, final java.util.Map<java.lang.Integer, w32.EnumC78819k> r26, final java.util.Map<java.lang.Integer, w32.WeightSelectionData> r27, final boolean r28, final java.lang.String r29, androidx.compose.p019ui.Modifier r30, final kotlin.jvm.functions.Function1<? super w32.AbstractC78815g, kotlin.Unit> r31, androidx.compose.runtime.InterfaceC3048a r32, final int r33, final int r34) {
        /*
            Method dump skipped, instructions count: 415
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: z32.C86746q.m272256B(int, w32.l, md0.an, java.util.Map, java.util.Map, boolean, java.lang.String, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: C */
    public static final Unit m272257C(int i14, AbstractC78820l abstractC78820l, EnumC46789an enumC46789an, Map map, Map map2, boolean z14, String str, Modifier modifier, Function1 function1, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m272256B(i14, abstractC78820l, enumC46789an, map, map2, z14, str, modifier, function1, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final Map<Integer, EnumC78819k> m272262H(List<FlightsBaggagePerTravelerFragment.AncillaryOption> list, Map<Integer, ? extends EnumC78819k> map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (!map.isEmpty()) {
            linkedHashMap.putAll(map);
            return linkedHashMap;
        }
        int i14 = 0;
        for (Object obj : list) {
            int i15 = i14 + 1;
            if (i14 < 0) {
                C41063f.m123537x();
            }
            AbstractC78820l abstractC78820lM258231j = C81546d.m258231j(((FlightsBaggagePerTravelerFragment.AncillaryOption) obj).getFlightSelectableBaggageCardFragment());
            linkedHashMap.put(Integer.valueOf(i14), abstractC78820lM258231j instanceof AbstractC78820l.SelectableAncillaryContent ? m272265K(((AbstractC78820l.SelectableAncillaryContent) abstractC78820lM258231j).getSelectableAncillary().getFlightsBaggageCheckboxFragment().getCheckbox().getBagsEGDSCheckBoxFragment().getEnabled()) : EnumC78819k.f323453d);
            i14 = i15;
        }
        return linkedHashMap;
    }

    /* renamed from: I */
    public static final Map<Integer, WeightSelectionData> m272263I(List<FlightsBaggagePerTravelerFragment.AncillaryOption> list, Map<Integer, WeightSelectionData> map) {
        WeightSelectionData weightSelectionData;
        int i14;
        FlightsBaggageRadioButtonGroupFragment flightsBaggageRadioButtonGroupFragment;
        List<FlightsBaggageRadioButtonGroupFragment.BaggageRadioButton> listM166261a;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (!map.isEmpty()) {
            linkedHashMap.putAll(map);
            return linkedHashMap;
        }
        int i15 = 0;
        for (Object obj : list) {
            int i16 = i15 + 1;
            if (i15 < 0) {
                C41063f.m123537x();
            }
            FlightsBaggagePerTravelerFragment.AncillaryOption ancillaryOption = (FlightsBaggagePerTravelerFragment.AncillaryOption) obj;
            AbstractC78820l abstractC78820lM258231j = C81546d.m258231j(ancillaryOption.getFlightSelectableBaggageCardFragment());
            if (abstractC78820lM258231j instanceof AbstractC78820l.AncillaryApplicabilityContent) {
                FlightSelectableBaggageCardFragment.WeightSelectionRadioGroup weightSelectionRadioGroup = ((AbstractC78820l.AncillaryApplicabilityContent) abstractC78820lM258231j).getWeightSelectionRadioGroup();
                if (weightSelectionRadioGroup == null || (flightsBaggageRadioButtonGroupFragment = weightSelectionRadioGroup.getFlightsBaggageRadioButtonGroupFragment()) == null || (listM166261a = flightsBaggageRadioButtonGroupFragment.m166261a()) == null) {
                    i14 = 0;
                } else {
                    Iterator<FlightsBaggageRadioButtonGroupFragment.BaggageRadioButton> it = listM166261a.iterator();
                    i14 = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            i14 = -1;
                            break;
                        }
                        FlightSelectableBaggageAncillaryOptionFragment flightSelectableBaggageAncillaryOptionFragment = it.next().getFlightsBaggageRadioButtonFragment().getRadioButton().getFlightSelectableBaggageAncillaryOptionFragment();
                        if (flightSelectableBaggageAncillaryOptionFragment != null && flightSelectableBaggageAncillaryOptionFragment.getSelected()) {
                            break;
                        }
                        i14++;
                    }
                }
                weightSelectionData = new WeightSelectionData(i14, m272266L(ancillaryOption.getFlightSelectableBaggageCardFragment().getEnabled()));
            } else {
                weightSelectionData = new WeightSelectionData(0, EnumC78823o.f323475d);
            }
            linkedHashMap.put(Integer.valueOf(i15), weightSelectionData);
            i15 = i16;
        }
        return linkedHashMap;
    }

    /* renamed from: J */
    public static final AbstractC78815g m272264J(AbstractC78815g abstractC78815g, Map<Integer, EnumC78819k> map, Map<Integer, WeightSelectionData> map2, EnumC46789an enumC46789an, boolean z14) {
        WeightSelectionData weightSelectionData;
        if (abstractC78815g instanceof AbstractC78815g.OnAncillaryCheckedChanged) {
            AbstractC78815g.OnAncillaryCheckedChanged onAncillaryCheckedChanged = (AbstractC78815g.OnAncillaryCheckedChanged) abstractC78815g;
            if (map.containsKey(Integer.valueOf(onAncillaryCheckedChanged.getCurrentSelectedIndex() + 1)) && z14 && enumC46789an == EnumC46789an.f187954h) {
                if (onAncillaryCheckedChanged.getIsSelected()) {
                    map.put(Integer.valueOf(onAncillaryCheckedChanged.getCurrentSelectedIndex() + 1), EnumC78819k.f323454e);
                } else {
                    map.put(Integer.valueOf(onAncillaryCheckedChanged.getCurrentSelectedIndex() + 1), EnumC78819k.f323453d);
                }
            }
            if (onAncillaryCheckedChanged.getIsSelected()) {
                map.put(Integer.valueOf(onAncillaryCheckedChanged.getCurrentSelectedIndex()), EnumC78819k.f323455f);
            } else {
                map.put(Integer.valueOf(onAncillaryCheckedChanged.getCurrentSelectedIndex()), EnumC78819k.f323454e);
            }
            return AbstractC78815g.OnAncillaryCheckedChanged.m247490b(onAncillaryCheckedChanged, false, 0, null, map, null, 23, null);
        }
        if (!(abstractC78815g instanceof AbstractC78815g.OnBaggageWeightSelectionChanged)) {
            throw new NoWhenBranchMatchedException();
        }
        AbstractC78815g.OnBaggageWeightSelectionChanged onBaggageWeightSelectionChanged = (AbstractC78815g.OnBaggageWeightSelectionChanged) abstractC78815g;
        Integer numValueOf = Integer.valueOf(onBaggageWeightSelectionChanged.getCurrentSelectedAncillaryIndex());
        int currentSelectedIndex = onBaggageWeightSelectionChanged.getCurrentSelectedIndex();
        EnumC78823o enumC78823o = EnumC78823o.f323476e;
        map2.put(numValueOf, new WeightSelectionData(currentSelectedIndex, enumC78823o));
        if (map2.containsKey(Integer.valueOf(onBaggageWeightSelectionChanged.getCurrentSelectedAncillaryIndex() + 1)) && z14 && enumC46789an == EnumC46789an.f187954h) {
            if (onBaggageWeightSelectionChanged.getIsSelected()) {
                Integer numValueOf2 = Integer.valueOf(onBaggageWeightSelectionChanged.getCurrentSelectedAncillaryIndex() + 1);
                WeightSelectionData weightSelectionData2 = map2.get(Integer.valueOf(onBaggageWeightSelectionChanged.getCurrentSelectedAncillaryIndex() + 1));
                if (weightSelectionData2 == null || (weightSelectionData = WeightSelectionData.m247543b(weightSelectionData2, 0, enumC78823o, 1, null)) == null) {
                    weightSelectionData = new WeightSelectionData(onBaggageWeightSelectionChanged.getCurrentSelectedIndex(), enumC78823o);
                }
                map2.put(numValueOf2, weightSelectionData);
            } else {
                map2.put(Integer.valueOf(onBaggageWeightSelectionChanged.getCurrentSelectedAncillaryIndex() + 1), new WeightSelectionData(0, EnumC78823o.f323475d));
            }
        }
        return AbstractC78815g.OnBaggageWeightSelectionChanged.m247496b(onBaggageWeightSelectionChanged, false, 0, 0, map2, null, null, 55, null);
    }

    @NotNull
    /* renamed from: K */
    public static final EnumC78819k m272265K(boolean z14) {
        return z14 ? EnumC78819k.f323454e : EnumC78819k.f323453d;
    }

    @NotNull
    /* renamed from: L */
    public static final EnumC78823o m272266L(boolean z14) {
        return z14 ? EnumC78823o.f323476e : EnumC78823o.f323475d;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x034b  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0356  */
    /* JADX WARN: Removed duplicated region for block: B:178:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0108  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m272277k(final mp.FlightSelectableBaggageCardFragment.AncillaryApplicability r32, w32.BaggageCardInfo r33, final java.lang.String r34, final mp.FlightSelectableBaggageCardFragment.BagSelectionExpando r35, final mp.FlightsBaggageRadioButtonGroupFragment r36, final w32.WeightSelectionData r37, final int r38, androidx.compose.p019ui.Modifier r39, final kotlin.jvm.functions.Function1<? super w32.AbstractC78815g, kotlin.Unit> r40, androidx.compose.runtime.InterfaceC3048a r41, final int r42, final int r43) {
        /*
            Method dump skipped, instructions count: 880
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: z32.C86746q.m272277k(mp.k0$a, w32.f, java.lang.String, mp.k0$b, mp.y3, w32.q, int, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: l */
    public static final Unit m272278l(FlightSelectableBaggageCardFragment.AncillaryApplicability ancillaryApplicability, BaggageCardInfo baggageCardInfo, String str, FlightSelectableBaggageCardFragment.BagSelectionExpando bagSelectionExpando, FlightsBaggageRadioButtonGroupFragment flightsBaggageRadioButtonGroupFragment, WeightSelectionData weightSelectionData, int i14, Modifier modifier, Function1 function1, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m272277k(ancillaryApplicability, baggageCardInfo, str, bagSelectionExpando, flightsBaggageRadioButtonGroupFragment, weightSelectionData, i14, modifier, function1, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:160:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x010c  */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m272279m(final mp.FlightSelectableBaggageCardFragment.SelectableBaggageAncillary r28, final w32.BaggageCardInfo r29, final w32.EnumC78819k r30, final int r31, final md0.EnumC46789an r32, final java.lang.String r33, androidx.compose.p019ui.Modifier r34, final kotlin.jvm.functions.Function1<? super w32.AbstractC78815g, kotlin.Unit> r35, androidx.compose.runtime.InterfaceC3048a r36, final int r37, final int r38) {
        /*
            Method dump skipped, instructions count: 621
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: z32.C86746q.m272279m(mp.k0$f, w32.f, w32.k, int, md0.an, java.lang.String, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: n */
    public static final Unit m272280n(InterfaceC53449i1 interfaceC53449i1, Function1 function1, FlightSelectableBaggageCardFragment.SelectableBaggageAncillary selectableBaggageAncillary, int i14, EnumC46789an enumC46789an, InterfaceC74590v interfaceC74590v, String str, EnumC78664a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        interfaceC53449i1.setValue(Boolean.valueOf(!((Boolean) interfaceC53449i1.getValue()).booleanValue()));
        boolean zBooleanValue = ((Boolean) interfaceC53449i1.getValue()).booleanValue();
        String value = selectableBaggageAncillary.getFlightsBaggageCheckboxFragment().getCheckbox().getBagsEGDSCheckBoxFragment().getValue();
        if (value == null) {
            value = "";
        }
        function1.invoke(new AbstractC78815g.OnAncillaryCheckedChanged(zBooleanValue, i14, value, null, enumC46789an, 8, null));
        if (((Boolean) interfaceC53449i1.getValue()).booleanValue()) {
            Iterator<T> it4 = selectableBaggageAncillary.getFlightsBaggageCheckboxFragment().m165954d().iterator();
            while (it4.hasNext()) {
                C78811c.m247482g(interfaceC74590v, ((FlightsBaggageCheckboxFragment.SelectAnalytic) it4.next()).getFlightsClickStreamAnalyticsFragment(), str);
            }
        } else {
            Iterator<T> it5 = selectableBaggageAncillary.getFlightsBaggageCheckboxFragment().m165952b().iterator();
            while (it5.hasNext()) {
                C78811c.m247482g(interfaceC74590v, ((FlightsBaggageCheckboxFragment.DeselectAnalytic) it5.next()).getFlightsClickStreamAnalyticsFragment(), str);
            }
        }
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m272281o(FlightSelectableBaggageCardFragment.SelectableBaggageAncillary selectableBaggageAncillary, BaggageCardInfo baggageCardInfo, EnumC78819k enumC78819k, int i14, EnumC46789an enumC46789an, String str, Modifier modifier, Function1 function1, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m272279m(selectableBaggageAncillary, baggageCardInfo, enumC78819k, i14, enumC46789an, str, modifier, function1, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:86:? A[RETURN, SYNTHETIC] */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m272282p(mp.FlightSelectableBaggageCardFragment.SelectableBaggageAncillary r28, final mp.FlightSelectableBaggageCardFragment.Icon r29, final java.lang.String r30, final java.lang.String r31, androidx.compose.p019ui.Modifier r32, androidx.compose.runtime.InterfaceC3048a r33, final int r34, final int r35) {
        /*
            Method dump skipped, instructions count: 420
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: z32.C86746q.m272282p(mp.k0$f, mp.k0$d, java.lang.String, java.lang.String, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: q */
    public static final Unit m272283q(FlightSelectableBaggageCardFragment.SelectableBaggageAncillary selectableBaggageAncillary, FlightSelectableBaggageCardFragment.Icon icon, String str, String str2, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m272282p(selectableBaggageAncillary, icon, str, str2, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:80:? A[RETURN, SYNTHETIC] */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m272284r(final mp.FlightSelectableBaggageCardFragment.AncillaryApplicability r25, androidx.compose.p019ui.Modifier r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28, final int r29) {
        /*
            Method dump skipped, instructions count: 478
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: z32.C86746q.m272284r(mp.k0$a, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: s */
    public static final Unit m272285s(FlightSelectableBaggageCardFragment.AncillaryApplicability ancillaryApplicability, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m272284r(ancillaryApplicability, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:63:? A[RETURN, SYNTHETIC] */
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m272286t(final mp.FlightsBaggageCheckboxFragment r21, androidx.compose.p019ui.Modifier r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24, final int r25) {
        /*
            Method dump skipped, instructions count: 398
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: z32.C86746q.m272286t(mp.m2, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: u */
    public static final Unit m272287u(FlightsBaggageCheckboxFragment flightsBaggageCheckboxFragment, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m272286t(flightsBaggageCheckboxFragment, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final void m272288v(final FlightSelectableBaggageCardFragment.Icon icon, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        long jM47115Og;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-464309392);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(icon) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-464309392, i15, -1, "com.eg.shareduicomponents.flights.flightInfoSite.ancillaries.bags.presentation.BaggageIcon (BagSteppedAncillaryDetails.kt:364)");
            }
            IconFragment iconFragment = icon != null ? icon.getIconFragment() : null;
            if (iconFragment != null) {
                Integer numM195972m = C62963h.m195972m(iconFragment.getToken(), null, interfaceC3048aMo12172C, 0, 1);
                interfaceC3048aMo12172C.mo12271u(217455235);
                if (numM195972m != null) {
                    AbstractC31158c abstractC31158cM223049c = C71326e.m223049c(numM195972m.intValue(), interfaceC3048aMo12172C, 0);
                    EnumC59867a enumC59867aM213507b = C68031g.m213507b(iconFragment.getSize());
                    if (C2654u.m10476a(interfaceC3048aMo12172C, 0)) {
                        interfaceC3048aMo12172C.mo12271u(910807963);
                        jM47115Og = C18516a.f60310a.m47051M4(interfaceC3048aMo12172C, C18516a.f60311b);
                    } else {
                        interfaceC3048aMo12172C.mo12271u(910808956);
                        jM47115Og = C18516a.f60310a.m47115Og(interfaceC3048aMo12172C, C18516a.f60311b);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C18470y.m46502c(abstractC31158cM223049c, enumC59867aM213507b, jM47115Og, null, null, interfaceC3048aMo12172C, 0, 24);
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: z32.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C86746q.m272289w(icon, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: w */
    public static final Unit m272289w(FlightSelectableBaggageCardFragment.Icon icon, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m272288v(icon, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:70:? A[RETURN, SYNTHETIC] */
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m272290x(final java.lang.String r20, final java.lang.String r21, androidx.compose.p019ui.Modifier r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24, final int r25) {
        /*
            Method dump skipped, instructions count: 393
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: z32.C86746q.m272290x(java.lang.String, java.lang.String, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: y */
    public static final Unit m272291y(String str, String str2, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m272290x(str, str2, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:149:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x011d  */
    /* renamed from: z */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m272292z(@org.jetbrains.annotations.NotNull final java.util.List<mp.FlightsBaggagePerTravelerFragment.AncillaryOption> r23, final int r24, @org.jetbrains.annotations.NotNull final java.lang.String r25, androidx.compose.p019ui.Modifier r26, @org.jetbrains.annotations.NotNull final java.util.Map<java.lang.Integer, ? extends w32.EnumC78819k> r27, @org.jetbrains.annotations.NotNull final java.util.Map<java.lang.Integer, w32.WeightSelectionData> r28, final boolean r29, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super w32.AbstractC78815g, kotlin.Unit> r30, androidx.compose.runtime.InterfaceC3048a r31, final int r32, final int r33) {
        /*
            Method dump skipped, instructions count: 747
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: z32.C86746q.m272292z(java.util.List, int, java.lang.String, androidx.compose.ui.Modifier, java.util.Map, java.util.Map, boolean, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }
}

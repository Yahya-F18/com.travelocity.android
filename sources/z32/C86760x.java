package z32;

import androidx.compose.foundation.layout.C1998d1;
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
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.flights.fdo.presentation.FlightDetailSideSheetViewModelImpl;
import com.expediagroup.egds.tokens.C18518c;
import er.FlightSelectableBaggageAncillaryOptionFragment;
import ge.EgdsExpandoLinkFragment;
import ge.EgdsSpannableText;
import java.util.Iterator;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mp.FlightsBaggageRadioButtonFragment;
import mp.FlightsBaggageRadioButtonGroupFragment;
import p658v0.C76975c;
import tz2.InterfaceC74590v;
import ud3.C75493a;
import w32.AbstractC78815g;
import w32.C78811c;
import w32.EnumC78823o;
import w32.WeightSelectionData;
import yd3.RadioButtonAttributes;
import z32.C86760x;

/* compiled from: BagsAncillaryExpandoContainer.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\u001aW\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fH\u0001¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0015\u0010\u0014\u001a\u00020\u0013*\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015\u001a3\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u00062\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\u001a\u0010\u001b\u001a#\u0010\u001f\u001a\u00020\b*\b\u0012\u0004\u0012\u00020\u001d0\u001c2\b\u0010\u001e\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u001f\u0010 \u001a!\u0010!\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u001d0\u001c2\u0006\u0010\u001e\u001a\u00020\bH\u0002¢\u0006\u0004\b!\u0010\"¨\u0006$²\u0006\u000e\u0010#\u001a\u00020\u00138\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lge/e3;", "bagsSteppedExpandoLink", "Lmp/y3;", "baggageRadioButton", "Lw32/q;", "radioButtonState", "", "tripType", "", "ancillaryContentIndex", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function1;", "Lw32/g$b;", "", "onBaggageSteppedAncillaryAction", PhoneLaunchActivity.TAG, "(Lge/e3;Lmp/y3;Lw32/q;Ljava/lang/String;ILandroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lw32/o;", "", "n", "(Lw32/o;)Z", "weightLabel", "weightSubLabel", "radioButtonLabel", "radioButtonSubLabel", "d", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "", "Lmp/y3$a;", FlightDetailSideSheetViewModelImpl.FLIGHT_DETAIL_SELECTED_INDEX, "l", "(Ljava/util/List;Ljava/lang/Integer;)I", "m", "(Ljava/util/List;I)Ljava/lang/String;", "isBaggageSteppedExpanded", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: z32.x */
/* loaded from: classes19.dex */
public final class C86760x {

    /* compiled from: BagsAncillaryExpandoContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: z32.x$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ FlightsBaggageRadioButtonGroupFragment f358114d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f358115e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<Integer> f358116f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC74590v f358117g;

        /* renamed from: h */
        public final /* synthetic */ String f358118h;

        /* renamed from: i */
        public final /* synthetic */ Function1<AbstractC78815g.OnBaggageWeightSelectionChanged, Unit> f358119i;

        /* renamed from: j */
        public final /* synthetic */ int f358120j;

        /* renamed from: k */
        public final /* synthetic */ String f358121k;

        /* compiled from: BagsAncillaryExpandoContainer.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: z32.x$a$a, reason: collision with other inner class name */
        public static final class C90354a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ FlightsBaggageRadioButtonFragment f358122d;

            public C90354a(FlightsBaggageRadioButtonFragment flightsBaggageRadioButtonFragment) {
                this.f358122d = flightsBaggageRadioButtonFragment;
            }

            /* renamed from: a */
            public final void m272316a(InterfaceC3048a interfaceC3048a, int i14) {
                EgdsSpannableText egdsSpannableText;
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(734252126, i14, -1, "com.eg.shareduicomponents.flights.flightInfoSite.ancillaries.bags.presentation.BagsAncillaryExpandoContainer.<anonymous>.<anonymous>.<anonymous>.<anonymous> (BagsAncillaryExpandoContainer.kt:90)");
                }
                String text = this.f358122d.getWeightLabel().getEgdsSpannableText().getText();
                FlightsBaggageRadioButtonFragment.WeightSubLabel weightSubLabel = this.f358122d.getWeightSubLabel();
                C86760x.m272302d(text, (weightSubLabel == null || (egdsSpannableText = weightSubLabel.getEgdsSpannableText()) == null) ? null : egdsSpannableText.getText(), this.f358122d.getLabel().getEgdsSpannableText().getText(), this.f358122d.getSubLabel().getEgdsSpannableText().getText(), interfaceC3048a, 0, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m272316a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(FlightsBaggageRadioButtonGroupFragment flightsBaggageRadioButtonGroupFragment, InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC53449i1<Integer> interfaceC53449i12, InterfaceC74590v interfaceC74590v, String str, Function1<? super AbstractC78815g.OnBaggageWeightSelectionChanged, Unit> function1, int i14, String str2) {
            this.f358114d = flightsBaggageRadioButtonGroupFragment;
            this.f358115e = interfaceC53449i1;
            this.f358116f = interfaceC53449i12;
            this.f358117g = interfaceC74590v;
            this.f358118h = str;
            this.f358119i = function1;
            this.f358120j = i14;
            this.f358121k = str2;
        }

        /* renamed from: h */
        public static final Unit m272314h(FlightsBaggageRadioButtonGroupFragment.BaggageRadioButton baggageRadioButton, InterfaceC53449i1 interfaceC53449i1, Function1 function1, int i14, String str, FlightsBaggageRadioButtonFragment flightsBaggageRadioButtonFragment, InterfaceC74590v interfaceC74590v, String str2, int i15) {
            Iterator<T> it = baggageRadioButton.getFlightsBaggageRadioButtonFragment().m166057a().iterator();
            while (it.hasNext()) {
                C78811c.m247482g(interfaceC74590v, ((FlightsBaggageRadioButtonFragment.EgcsOnClickAnalytic) it.next()).getFlightsClickStreamAnalyticsFragment(), str2);
            }
            interfaceC53449i1.setValue(Integer.valueOf(i15));
            boolean z14 = ((Number) interfaceC53449i1.getValue()).intValue() > 0;
            int iIntValue = ((Number) interfaceC53449i1.getValue()).intValue();
            FlightSelectableBaggageAncillaryOptionFragment flightSelectableBaggageAncillaryOptionFragment = flightsBaggageRadioButtonFragment.getRadioButton().getFlightSelectableBaggageAncillaryOptionFragment();
            String selectableAncillaryToken = flightSelectableBaggageAncillaryOptionFragment != null ? flightSelectableBaggageAncillaryOptionFragment.getSelectableAncillaryToken() : null;
            if (selectableAncillaryToken == null) {
                selectableAncillaryToken = "";
            }
            function1.invoke(new AbstractC78815g.OnBaggageWeightSelectionChanged(z14, i14, iIntValue, null, str, selectableAncillaryToken, 8, null));
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m272315g(InterfaceC3048a interfaceC3048a, int i14) {
            Object obj;
            final String str;
            final InterfaceC74590v interfaceC74590v;
            final String str2;
            final int i15;
            FlightsBaggageRadioButtonFragment flightsBaggageRadioButtonFragment;
            InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
            if ((i14 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                interfaceC3048a2.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(318184157, i14, -1, "com.eg.shareduicomponents.flights.flightInfoSite.ancillaries.bags.presentation.BagsAncillaryExpandoContainer.<anonymous> (BagsAncillaryExpandoContainer.kt:62)");
            }
            Modifier modifierM7573h = C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null);
            FlightsBaggageRadioButtonGroupFragment flightsBaggageRadioButtonGroupFragment = this.f358114d;
            InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f358115e;
            final InterfaceC53449i1<Integer> interfaceC53449i12 = this.f358116f;
            InterfaceC74590v interfaceC74590v2 = this.f358117g;
            String str3 = this.f358118h;
            final Function1<AbstractC78815g.OnBaggageWeightSelectionChanged, Unit> function1 = this.f358119i;
            int i16 = this.f358120j;
            String str4 = this.f358121k;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a2, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a2, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a2.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a2, modifierM7573h);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            if (interfaceC3048a2.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a2.mo12250n();
            if (interfaceC3048a2.getInserting()) {
                interfaceC3048a2.mo12213V(function0M14357a);
            } else {
                interfaceC3048a2.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a2);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048a2.mo12271u(357021678);
            Iterator it = flightsBaggageRadioButtonGroupFragment.m166261a().iterator();
            int i17 = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i18 = i17 + 1;
                if (i17 < 0) {
                    C41063f.m123537x();
                }
                final FlightsBaggageRadioButtonGroupFragment.BaggageRadioButton baggageRadioButton = (FlightsBaggageRadioButtonGroupFragment.BaggageRadioButton) next;
                final FlightsBaggageRadioButtonFragment flightsBaggageRadioButtonFragment2 = baggageRadioButton.getFlightsBaggageRadioButtonFragment();
                int i19 = i17;
                Iterator it4 = it;
                RadioButtonAttributes radioButtonAttributes = new RadioButtonAttributes(null, interfaceC53449i1.getValue().booleanValue(), C1998d1.m7350m(C3519q2.m15206a(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), "Baggage Selectable Weight Selection Radio Button"), 0.0f, C18518c.f60317a.m48120B5(interfaceC3048a2, C18518c.f60318b), 1, null), null, 9, null);
                int iIntValue = interfaceC53449i12.getValue().intValue();
                interfaceC3048a2.mo12271u(1476359548);
                boolean zMo12203Q = interfaceC3048a2.mo12203Q(baggageRadioButton) | interfaceC3048a2.mo12203Q(interfaceC74590v2) | interfaceC3048a2.mo12268t(str3) | interfaceC3048a2.mo12268t(interfaceC53449i12) | interfaceC3048a2.mo12268t(function1) | interfaceC3048a2.mo12283y(i16) | interfaceC3048a2.mo12268t(str4) | interfaceC3048a2.mo12203Q(flightsBaggageRadioButtonFragment2);
                Object objMo12199O = interfaceC3048a2.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    str = str4;
                    interfaceC74590v = interfaceC74590v2;
                    str2 = str3;
                    i15 = i16;
                    obj = new Function1() { // from class: z32.w
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return C86760x.a.m272314h(baggageRadioButton, interfaceC53449i12, function1, i15, str, flightsBaggageRadioButtonFragment2, interfaceC74590v, str2, ((Integer) obj2).intValue());
                        }
                    };
                    flightsBaggageRadioButtonFragment = flightsBaggageRadioButtonFragment2;
                    interfaceC3048a2.mo12187I(obj);
                } else {
                    obj = objMo12199O;
                    str = str4;
                    flightsBaggageRadioButtonFragment = flightsBaggageRadioButtonFragment2;
                    interfaceC74590v = interfaceC74590v2;
                    str2 = str3;
                    i15 = i16;
                }
                interfaceC3048a2.mo12262r();
                C75493a.m236679a(radioButtonAttributes, i19, iIntValue, (Function1) obj, C76975c.m241308e(734252126, true, new C90354a(flightsBaggageRadioButtonFragment), interfaceC3048a2, 54), interfaceC3048a2, RadioButtonAttributes.f351961e | 24576, 0);
                interfaceC3048a2 = interfaceC3048a;
                it = it4;
                i17 = i18;
                i16 = i15;
                str4 = str;
                interfaceC74590v2 = interfaceC74590v;
                str3 = str2;
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m272315g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: BagsAncillaryExpandoContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: z32.x$b */
    public /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f358123a;

        static {
            int[] iArr = new int[EnumC78823o.values().length];
            try {
                iArr[EnumC78823o.f323476e.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC78823o.f323475d.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f358123a = iArr;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:105:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x026e  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m272302d(final java.lang.String r29, java.lang.String r30, final java.lang.String r31, final java.lang.String r32, androidx.compose.runtime.InterfaceC3048a r33, final int r34, final int r35) {
        /*
            Method dump skipped, instructions count: 756
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: z32.C86760x.m272302d(java.lang.String, java.lang.String, java.lang.String, java.lang.String, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: e */
    public static final Unit m272303e(String str, String str2, String str3, String str4, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m272302d(str, str2, str3, str4, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:131:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x013f  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m272304f(@org.jetbrains.annotations.NotNull final ge.EgdsExpandoLinkFragment r23, @org.jetbrains.annotations.NotNull final mp.FlightsBaggageRadioButtonGroupFragment r24, final w32.WeightSelectionData r25, @org.jetbrains.annotations.NotNull final java.lang.String r26, final int r27, androidx.compose.p019ui.Modifier r28, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super w32.AbstractC78815g.OnBaggageWeightSelectionChanged, kotlin.Unit> r29, androidx.compose.runtime.InterfaceC3048a r30, final int r31, final int r32) {
        /*
            Method dump skipped, instructions count: 607
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: z32.C86760x.m272304f(ge.e3, mp.y3, w32.q, java.lang.String, int, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: g */
    public static final boolean m272305g(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: h */
    public static final void m272306h(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: i */
    public static final Unit m272307i(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, boolean z14) {
        if (((Boolean) interfaceC53449i1.getValue()).booleanValue()) {
            m272306h(interfaceC53449i12, z14);
        }
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m272308j(EgdsExpandoLinkFragment egdsExpandoLinkFragment, FlightsBaggageRadioButtonGroupFragment flightsBaggageRadioButtonGroupFragment, WeightSelectionData weightSelectionData, String str, int i14, Modifier modifier, Function1 function1, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m272304f(egdsExpandoLinkFragment, flightsBaggageRadioButtonGroupFragment, weightSelectionData, str, i14, modifier, function1, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final int m272310l(List<FlightsBaggageRadioButtonGroupFragment.BaggageRadioButton> list, Integer num) {
        if (num != null) {
            return num.intValue();
        }
        Iterator<FlightsBaggageRadioButtonGroupFragment.BaggageRadioButton> it = list.iterator();
        int i14 = 0;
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
        Integer numValueOf = Integer.valueOf(i14);
        if (numValueOf.intValue() == -1) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    /* renamed from: m */
    public static final String m272311m(List<FlightsBaggageRadioButtonGroupFragment.BaggageRadioButton> list, int i14) {
        FlightsBaggageRadioButtonFragment flightsBaggageRadioButtonFragment;
        FlightsBaggageRadioButtonFragment.RadioButton radioButton;
        FlightSelectableBaggageAncillaryOptionFragment flightSelectableBaggageAncillaryOptionFragment;
        FlightsBaggageRadioButtonGroupFragment.BaggageRadioButton baggageRadioButton = (FlightsBaggageRadioButtonGroupFragment.BaggageRadioButton) CollectionsKt.m123365x0(list, i14);
        String selectableAncillaryToken = (baggageRadioButton == null || (flightsBaggageRadioButtonFragment = baggageRadioButton.getFlightsBaggageRadioButtonFragment()) == null || (radioButton = flightsBaggageRadioButtonFragment.getRadioButton()) == null || (flightSelectableBaggageAncillaryOptionFragment = radioButton.getFlightSelectableBaggageAncillaryOptionFragment()) == null) ? null : flightSelectableBaggageAncillaryOptionFragment.getSelectableAncillaryToken();
        return selectableAncillaryToken == null ? "" : selectableAncillaryToken;
    }

    /* renamed from: n */
    public static final boolean m272312n(EnumC78823o enumC78823o) {
        int i14 = enumC78823o == null ? -1 : b.f358123a[enumC78823o.ordinal()];
        return i14 == 1 || i14 != 2;
    }
}

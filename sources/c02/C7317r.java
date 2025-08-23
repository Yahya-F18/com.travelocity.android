package c02;

import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3343t0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import c02.AbstractC7318s;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import jo.DiscoveryFooter;
import jo.DiscoveryFooterSection;
import jo.DiscoverySlimCard;
import jo.DiscoveryStandardLink;
import k02.C38579j;
import ke.ClientSideAnalytics;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42769r;
import p658v0.C76975c;
import p659v1.C77024i;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import sb3.EGDSCardAttributes;
import sb3.EGDSCardContent;
import sb3.EnumC68178c;
import sb3.EnumC68180e;
import vq1.C78233p;
import vq1.ComposableSize;

/* compiled from: DiscoveryFooter.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u001a=\u0010\n\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\b\b\u0002\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a=\u0010\u000e\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0003¢\u0006\u0004\b\u000e\u0010\u000f\u001a+\u0010\u0010\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0014²\u0006\u000e\u0010\u0012\u001a\u00020\u00028\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0013\u001a\u00020\u00028\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Ljo/p4;", "discoveryFooter", "", "singleItemsGroupIdentifier", "Lkotlin/Function1;", "Lc02/s;", "", "interaction", "Landroidx/compose/ui/Modifier;", "modifier", PhoneLaunchActivity.TAG, "(Ljo/p4;ILkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Ljo/e8;", "discoverySlimCard", "h", "(Landroidx/compose/ui/Modifier;Ljo/e8;ILkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "r", "(Ljo/e8;Lkotlin/jvm/functions/Function1;)V", OTUXParamsKeys.OT_UX_HEIGHT, OTUXParamsKeys.OT_UX_WIDTH, "discovery_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: c02.r */
/* loaded from: classes19.dex */
public final class C7317r {

    /* compiled from: DiscoveryFooter.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: c02.r$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ DiscoverySlimCard f37961d;

        /* renamed from: e */
        public final /* synthetic */ Function1<AbstractC7318s, Unit> f37962e;

        /* JADX WARN: Multi-variable type inference failed */
        public a(DiscoverySlimCard discoverySlimCard, Function1<? super AbstractC7318s, Unit> function1) {
            this.f37961d = discoverySlimCard;
            this.f37962e = function1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: i */
        public static final Unit m30842i(InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241654o0(semantics, C77024i.INSTANCE.m241445a());
            return Unit.f159932a;
        }

        /* renamed from: k */
        public static final Unit m30843k(DiscoverySlimCard discoverySlimCard, Function1 function1) {
            C7317r.m30839r(discoverySlimCard, function1);
            return Unit.f159932a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:67:0x0225  */
        /* JADX WARN: Type inference failed for: r0v43 */
        /* JADX WARN: Type inference failed for: r0v44 */
        /* JADX WARN: Type inference failed for: r0v45, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r0v46 */
        /* JADX WARN: Type inference failed for: r0v67 */
        /* renamed from: h */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void m30844h(androidx.compose.runtime.InterfaceC3048a r40, int r41) {
            /*
                Method dump skipped, instructions count: 1119
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: c02.C7317r.a.m30844h(androidx.compose.runtime.a, int):void");
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m30844h(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: f */
    public static final void m30827f(@NotNull final DiscoveryFooter discoveryFooter, int i14, @NotNull Function1<? super AbstractC7318s, Unit> interaction, Modifier modifier, InterfaceC3048a interfaceC3048a, final int i15, final int i16) {
        int i17;
        final Function1<? super AbstractC7318s, Unit> function1;
        final int i18;
        DiscoveryFooterSection discoveryFooterSection;
        DiscoveryFooterSection.Action action;
        DiscoveryFooterSection.OnEGDSStandardLink onEGDSStandardLink;
        final Modifier modifier2;
        Intrinsics.checkNotNullParameter(discoveryFooter, "discoveryFooter");
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1017254355);
        if ((i16 & 1) != 0) {
            i17 = i15 | 6;
        } else if ((i15 & 6) == 0) {
            i17 = (interfaceC3048aMo12172C.mo12203Q(discoveryFooter) ? 4 : 2) | i15;
        } else {
            i17 = i15;
        }
        if ((i16 & 2) != 0) {
            i17 |= 48;
        } else if ((i15 & 48) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12283y(i14) ? 32 : 16;
        }
        if ((i16 & 4) != 0) {
            i17 |= 384;
        } else if ((i15 & 384) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(interaction) ? 256 : 128;
        }
        int i19 = i16 & 8;
        if (i19 != 0) {
            i17 |= 3072;
        } else if ((i15 & 3072) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 2048 : 1024;
        }
        if ((i17 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier2 = modifier;
            function1 = interaction;
            i18 = i14;
        } else {
            if (i19 != 0) {
                modifier = Modifier.INSTANCE;
            }
            Modifier modifier3 = modifier;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1017254355, i17, -1, "com.eg.shareduicomponents.discovery.common.DiscoveryFooter (DiscoveryFooter.kt:54)");
            }
            DiscoveryStandardLink discoveryStandardLink = null;
            discoveryStandardLink = null;
            discoveryStandardLink = null;
            discoveryStandardLink = null;
            if (discoveryFooter.getOnDiscoverySlimCard() != null) {
                interfaceC3048aMo12172C.mo12271u(-719136795);
                DiscoveryFooter.OnDiscoverySlimCard onDiscoverySlimCard = discoveryFooter.getOnDiscoverySlimCard();
                DiscoverySlimCard discoverySlimCard = onDiscoverySlimCard != null ? onDiscoverySlimCard.getDiscoverySlimCard() : null;
                if (discoverySlimCard != null) {
                    int i24 = (i17 >> 9) & 14;
                    int i25 = i17 << 3;
                    m30829h(modifier3, discoverySlimCard, i14, interaction, interfaceC3048aMo12172C, i24 | (i25 & 896) | (i25 & 7168), 0);
                    i18 = i14;
                    function1 = interaction;
                } else {
                    function1 = interaction;
                    i18 = i14;
                }
                interfaceC3048aMo12172C.mo12262r();
            } else {
                function1 = interaction;
                i18 = i14;
                if (discoveryFooter.getOnDiscoveryFooterSection() != null) {
                    interfaceC3048aMo12172C.mo12271u(-719121462);
                    DiscoveryFooter.OnDiscoveryFooterSection onDiscoveryFooterSection = discoveryFooter.getOnDiscoveryFooterSection();
                    if (onDiscoveryFooterSection != null && (discoveryFooterSection = onDiscoveryFooterSection.getDiscoveryFooterSection()) != null && (action = discoveryFooterSection.getAction()) != null && (onEGDSStandardLink = action.getOnEGDSStandardLink()) != null) {
                        discoveryStandardLink = onEGDSStandardLink.getDiscoveryStandardLink();
                    }
                    if (discoveryStandardLink != null) {
                        C38579j.m115410j(discoveryStandardLink, i18, function1, modifier3, interfaceC3048aMo12172C, i17 & 8176, 0);
                        modifier3 = modifier3;
                    }
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    interfaceC3048aMo12172C.mo12271u(-817427012);
                    interfaceC3048aMo12172C.mo12262r();
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier2 = modifier3;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: c02.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C7317r.m30828g(discoveryFooter, i18, function1, modifier2, i15, i16, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g */
    public static final Unit m30828g(DiscoveryFooter discoveryFooter, int i14, Function1 function1, Modifier modifier, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m30827f(discoveryFooter, i14, function1, modifier, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final void m30829h(Modifier modifier, final DiscoverySlimCard discoverySlimCard, final int i14, final Function1<? super AbstractC7318s, Unit> function1, InterfaceC3048a interfaceC3048a, final int i15, final int i16) {
        Modifier modifier2;
        int i17;
        final Modifier modifier3;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1815897451);
        int i18 = i16 & 1;
        if (i18 != 0) {
            i17 = i15 | 6;
            modifier2 = modifier;
        } else if ((i15 & 6) == 0) {
            modifier2 = modifier;
            i17 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i15;
        } else {
            modifier2 = modifier;
            i17 = i15;
        }
        if ((i16 & 2) != 0) {
            i17 |= 48;
        } else if ((i15 & 48) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(discoverySlimCard) ? 32 : 16;
        }
        if ((i16 & 4) != 0) {
            i17 |= 384;
        } else if ((i15 & 384) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12283y(i14) ? 256 : 128;
        }
        if ((i16 & 8) != 0) {
            i17 |= 3072;
        } else if ((i15 & 3072) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 2048 : 1024;
        }
        if ((i17 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            Modifier modifier4 = i18 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(1815897451, i17, -1, "com.eg.shareduicomponents.discovery.common.DiscoverySlimCard (DiscoveryFooter.kt:91)");
            }
            interfaceC3048aMo12172C.mo12271u(-1594964938);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(0, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1594963402);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53513x2.m167685f(0, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            final InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            DiscoverySlimCard.ImpressionTracking impressionTracking = discoverySlimCard.getImpressionTracking();
            final ClientSideAnalytics clientSideAnalytics = impressionTracking != null ? impressionTracking.getClientSideAnalytics() : null;
            Modifier modifierM7573h = C2043r1.m7573h(C3519q2.m15206a(modifier4, "Discovery Footer Slim Card " + i14), 0.0f, 1, null);
            interfaceC3048aMo12172C.mo12271u(-1594952664);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function1() { // from class: c02.l
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C7317r.m30830i(interfaceC53449i1, interfaceC53449i12, (InterfaceC3348w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM245708A = C78233p.m245708A(C3343t0.m14150a(modifierM7573h, (Function1) objMo12199O3));
            String referrerId = clientSideAnalytics != null ? clientSideAnalytics.getReferrerId() : null;
            if (referrerId == null) {
                referrerId = "";
            }
            String str = referrerId;
            ComposableSize composableSize = new ComposableSize(m30834m(interfaceC53449i1), m30836o(interfaceC53449i12));
            interfaceC3048aMo12172C.mo12271u(-1594939456);
            int i19 = i17 & 7168;
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(clientSideAnalytics) | (i19 == 2048);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new Function0() { // from class: c02.m
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C7317r.m30831j(clientSideAnalytics, function1);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM245735z = C78233p.m245735z(modifierM245708A, str, composableSize, false, false, false, null, (Function0) objMo12199O4, 60, null);
            EGDSCardAttributes eGDSCardAttributes = new EGDSCardAttributes(new EGDSCardContent(true, EnumC68180e.f272738d, C76975c.m241308e(690292730, true, new a(discoverySlimCard, function1), interfaceC3048aMo12172C, 54)), null, null, null, EnumC68178c.f272728e, false, false, 110, null);
            interfaceC3048aMo12172C.mo12271u(-1594787992);
            boolean zMo12203Q2 = (i19 == 2048) | interfaceC3048aMo12172C.mo12203Q(discoverySlimCard);
            Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O5 == companion.m12453a()) {
                objMo12199O5 = new Function0() { // from class: c02.n
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C7317r.m30832k(discoverySlimCard, function1);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O5);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18436j.m46018h(eGDSCardAttributes, modifierM245735z, (Function0) objMo12199O5, interfaceC3048aMo12172C, EGDSCardAttributes.f272704i, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier3 = modifier4;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: c02.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C7317r.m30833l(modifier3, discoverySlimCard, i14, function1, i15, i16, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i */
    public static final Unit m30830i(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, InterfaceC3348w layoutCoordinates) {
        Intrinsics.checkNotNullParameter(layoutCoordinates, "layoutCoordinates");
        m30835n(interfaceC53449i1, C42769r.m134845f(layoutCoordinates.mo14052b()));
        m30837p(interfaceC53449i12, C42769r.m134846g(layoutCoordinates.mo14052b()));
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m30831j(ClientSideAnalytics clientSideAnalytics, Function1 function1) {
        if (clientSideAnalytics != null) {
            function1.invoke(new AbstractC7318s.o(clientSideAnalytics));
        }
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m30832k(DiscoverySlimCard discoverySlimCard, Function1 function1) {
        m30839r(discoverySlimCard, function1);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m30833l(Modifier modifier, DiscoverySlimCard discoverySlimCard, int i14, Function1 function1, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m30829h(modifier, discoverySlimCard, i14, function1, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final int m30834m(InterfaceC53449i1<Integer> interfaceC53449i1) {
        return interfaceC53449i1.getValue().intValue();
    }

    /* renamed from: n */
    public static final void m30835n(InterfaceC53449i1<Integer> interfaceC53449i1, int i14) {
        interfaceC53449i1.setValue(Integer.valueOf(i14));
    }

    /* renamed from: o */
    public static final int m30836o(InterfaceC53449i1<Integer> interfaceC53449i1) {
        return interfaceC53449i1.getValue().intValue();
    }

    /* renamed from: p */
    public static final void m30837p(InterfaceC53449i1<Integer> interfaceC53449i1, int i14) {
        interfaceC53449i1.setValue(Integer.valueOf(i14));
    }

    /* renamed from: r */
    public static final void m30839r(DiscoverySlimCard discoverySlimCard, Function1<? super AbstractC7318s, Unit> function1) {
        DiscoverySlimCard.Action action = discoverySlimCard.getAction();
        if (action != null) {
            function1.invoke(new AbstractC7318s.n(action));
        }
    }
}

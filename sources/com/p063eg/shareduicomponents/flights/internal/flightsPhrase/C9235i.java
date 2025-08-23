package com.p063eg.shareduicomponents.flights.internal.flightsPhrase;

import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import d52.C21272c;
import g52.C28897b;
import g52.C28902g;
import g52.ChangeFlightDialogData;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.l81;
import md3.EnumC52075c;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p415lq.ChangeFlightDialog;
import p415lq.FlightsAction;
import p415lq.FlightsDialogPresentation;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p714wr.FlightsPhraseDialogNode;
import qr1.C62963h;
import rz2.C66903q;
import s72.C68031g;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;

/* compiled from: FlightsPhraseDialogNode.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aS\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0014\u0010\t\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00070\u00062\u0014\u0010\r\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020\f0\nH\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a;\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u00122\u0014\u0010\t\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00070\u0006H\u0003¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"", TextNodeElement.JSON_PROPERTY_TEXT, "Lwr/ub;", "data", "", "isLast", "", "Lkotlin/Function0;", "", "dialogActions", "Lkotlin/Pair;", "", "Lmd3/c;", "style", "m", "(Ljava/lang/String;Lwr/ub;ZLjava/util/List;Lkotlin/Pair;Landroidx/compose/runtime/a;I)V", "Llq/h5;", "dialogPresentation", "Ln0/i1;", "visible", "h", "(Llq/h5;Ln0/i1;Ljava/util/List;Landroidx/compose/runtime/a;I)V", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: com.eg.shareduicomponents.flights.internal.flightsPhrase.i */
/* loaded from: classes19.dex */
public final class C9235i {
    /* renamed from: h */
    public static final void m36291h(final FlightsDialogPresentation flightsDialogPresentation, final InterfaceC53449i1<Boolean> interfaceC53449i1, final List<? extends Function0<Unit>> list, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(856427282);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(flightsDialogPresentation) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(interfaceC53449i1) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(list) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(856427282, i15, -1, "com.eg.shareduicomponents.flights.internal.flightsPhrase.FlightsDialogPresentationSelector (FlightsPhraseDialogNode.kt:71)");
            }
            if (flightsDialogPresentation.getChangeFlightDialog() != null) {
                Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "ChangeFlightDialogSelector");
                boolean zBooleanValue = interfaceC53449i1.getValue().booleanValue();
                ChangeFlightDialog changeFlightDialog = flightsDialogPresentation.getChangeFlightDialog();
                Intrinsics.m123812g(changeFlightDialog);
                ChangeFlightDialogData changeFlightDialogDataM86052a = C28897b.m86052a(changeFlightDialog);
                interfaceC3048aMo12172C.mo12271u(-696719487);
                int i16 = i15 & 112;
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(list) | (i16 == 32);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: com.eg.shareduicomponents.flights.internal.flightsPhrase.e
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C9235i.m36295l(list, interfaceC53449i1, (FlightsAction) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                Function1 function1 = (Function1) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(-696713539);
                boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(list) | (i16 == 32);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: com.eg.shareduicomponents.flights.internal.flightsPhrase.f
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C9235i.m36292i(list, interfaceC53449i1, (FlightsAction) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                Function1 function12 = (Function1) objMo12199O2;
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(-696708502);
                boolean z14 = i16 == 32;
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (z14 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O3 = new Function0() { // from class: com.eg.shareduicomponents.flights.internal.flightsPhrase.g
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C9235i.m36293j(interfaceC53449i1);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                C28902g.m86057e(modifierM15206a, zBooleanValue, changeFlightDialogDataM86052a, false, function1, function12, (Function0) objMo12199O3, interfaceC3048aMo12172C, 6, 8);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.eg.shareduicomponents.flights.internal.flightsPhrase.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C9235i.m36294k(flightsDialogPresentation, interfaceC53449i1, list, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i */
    public static final Unit m36292i(List list, InterfaceC53449i1 interfaceC53449i1, FlightsAction it) {
        Function0 function0;
        Intrinsics.checkNotNullParameter(it, "it");
        if (list.size() > 1 && (function0 = (Function0) list.get(1)) != null) {
            function0.invoke();
        }
        interfaceC53449i1.setValue(Boolean.valueOf(!((Boolean) interfaceC53449i1.getValue()).booleanValue()));
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m36293j(InterfaceC53449i1 interfaceC53449i1) {
        interfaceC53449i1.setValue(Boolean.valueOf(!((Boolean) interfaceC53449i1.getValue()).booleanValue()));
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m36294k(FlightsDialogPresentation flightsDialogPresentation, InterfaceC53449i1 interfaceC53449i1, List list, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m36291h(flightsDialogPresentation, interfaceC53449i1, list, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m36295l(List list, InterfaceC53449i1 interfaceC53449i1, FlightsAction it) {
        Function0 function0;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!list.isEmpty() && (function0 = (Function0) list.get(0)) != null) {
            function0.invoke();
        }
        interfaceC53449i1.setValue(Boolean.valueOf(!((Boolean) interfaceC53449i1.getValue()).booleanValue()));
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final void m36296m(@NotNull final String text, @NotNull final FlightsPhraseDialogNode data, final boolean z14, @NotNull final List<? extends Function0<Unit>> dialogActions, @NotNull final Pair<Integer, ? extends EnumC52075c> style, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        int i16;
        FlightsDialogPresentation flightsDialogPresentation;
        Icon icon;
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(dialogActions, "dialogActions");
        Intrinsics.checkNotNullParameter(style, "style");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1347196513);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(text) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(data) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(dialogActions) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(style) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        int i17 = i15;
        if ((i17 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1347196513, i17, -1, "com.eg.shareduicomponents.flights.internal.flightsPhrase.FlightsPhraseDialogNode (FlightsPhraseDialogNode.kt:37)");
            }
            FlightsDialogPresentation flightsDialogPresentation2 = data.getDialog().getFlightsDialogPresentation();
            Object objMo12231e = interfaceC3048aMo12172C.mo12231e(C66903q.m209722U());
            if (objMo12231e == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) objMo12231e).getTracking();
            interfaceC3048aMo12172C.mo12271u(-568680336);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            interfaceC3048aMo12172C.mo12271u(-568677272);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(data);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: com.eg.shareduicomponents.flights.internal.flightsPhrase.b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C9235i.m36297n(data, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(companion2, false, (Function1) objMo12199O2, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12806i(), interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM241498f);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            C9251y.m36323b(text, (l81) CollectionsKt.firstOrNull(data.m255277e()), style.m122971f(), style.m122970e(), interfaceC3048aMo12172C, i17 & 14);
            interfaceC3048aMo12172C.mo12271u(195921940);
            if (z14) {
                FlightsPhraseDialogNode.ActionableIcon actionableIcon = data.getActionableIcon();
                String token = (actionableIcon == null || (icon = actionableIcon.getIcon()) == null) ? null : icon.getToken();
                interfaceC3048aMo12172C.mo12271u(195923131);
                Integer numM195972m = token == null ? null : C62963h.m195972m(token, null, interfaceC3048aMo12172C, 0, 1);
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(195924187);
                if (numM195972m == null) {
                    i16 = i17;
                    flightsDialogPresentation = flightsDialogPresentation2;
                } else {
                    int iIntValue = numM195972m.intValue();
                    C2049t1.m7612a(C2043r1.m7557A(companion2, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
                    Modifier modifierM15206a = C3519q2.m15206a(companion2, "ActionableIcon");
                    interfaceC3048aMo12172C.mo12271u(998892192);
                    boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(data);
                    Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q2 || objMo12199O3 == companion.m12453a()) {
                        objMo12199O3 = new Function0() { // from class: com.eg.shareduicomponents.flights.internal.flightsPhrase.c
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C9235i.m36298o(tracking, data, interfaceC53449i1);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    Modifier modifierM8471d = C2258n.m8471d(modifierM15206a, false, null, null, (Function0) objMo12199O3, 7, null);
                    FlightsPhraseDialogNode.ActionableIcon actionableIcon2 = data.getActionableIcon();
                    Intrinsics.m123812g(actionableIcon2);
                    i16 = i17;
                    flightsDialogPresentation = flightsDialogPresentation2;
                    C18470y.m46500a(iIntValue, C68031g.m213507b(actionableIcon2.getIcon().getSize()), modifierM8471d, null, null, interfaceC3048aMo12172C, 0, 24);
                }
                interfaceC3048aMo12172C.mo12262r();
                m36291h(flightsDialogPresentation, interfaceC53449i1, dialogActions, interfaceC3048aMo12172C, ((i16 >> 3) & 896) | 48);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.eg.shareduicomponents.flights.internal.flightsPhrase.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C9235i.m36299p(text, data, z14, dialogActions, style, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: n */
    public static final Unit m36297n(FlightsPhraseDialogNode flightsPhraseDialogNode, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String accessibility = flightsPhraseDialogNode.getAccessibility();
        if (accessibility == null) {
            accessibility = "";
        }
        C77035t.m241632d0(semantics, accessibility);
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m36298o(InterfaceC74590v interfaceC74590v, FlightsPhraseDialogNode flightsPhraseDialogNode, InterfaceC53449i1 interfaceC53449i1) {
        C21272c.m62466e(interfaceC74590v, flightsPhraseDialogNode.getAnalytics().getFlightsAnalytics());
        interfaceC53449i1.setValue(Boolean.valueOf(!((Boolean) interfaceC53449i1.getValue()).booleanValue()));
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m36299p(String str, FlightsPhraseDialogNode flightsPhraseDialogNode, boolean z14, List list, Pair pair, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m36296m(str, flightsPhraseDialogNode, z14, list, pair, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}

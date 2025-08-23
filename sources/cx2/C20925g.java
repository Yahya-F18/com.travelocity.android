package cx2;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18450q;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import ec0.TripsUIDeleteTripDialog;
import ec0.TripsUIDeleteTripDialogCloseButton;
import ec0.TripsUIDeleteTripDialogSubmitButton;
import ec0.TripsUITopNavMenuItemDeleteTrip;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mc3.EGDSDialogButtonAttributes;
import mc3.EnumC46643c;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import re.IconFragment;
import re.UiGraphicFragment;
import rz2.C66903q;
import s72.C68042r;
import tv2.AbstractC74249l0;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import vt2.C78328g;
import vu2.InterfaceC78415a;
import wt2.InterfaceC80868c;
import x50.TripsUIMenuItem;
import yu2.C86124b;

/* compiled from: DeleteTripMenuItem.kt */
@Metadata(m122959d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\u001af\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022+\u0010\u000b\u001a'\u0012\u001d\u0012\u001b\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u00030\u00052\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00030\u0005H\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001ae\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00102\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00030\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u001c\u0010\u000b\u001a\u0018\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006\u0012\u0004\u0012\u00020\u00030\u0005H\u0003¢\u0006\u0004\b\u0013\u0010\u0014\u001a!\u0010\u0018\u001a\u00020\u0017*\u00020\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0002¢\u0006\u0004\b\u0018\u0010\u0019\u001a!\u0010\u001b\u001a\u00020\u0017*\u00020\u001a2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0002¢\u0006\u0004\b\u001b\u0010\u001c\"\u001a\u0010 \u001a\u0004\u0018\u00010\u0015*\u00020\u001d8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f\"\u001a\u0010#\u001a\u0004\u0018\u00010\u001a*\u00020\u001d8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"\"\u0018\u0010'\u001a\u00020$*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&\"\u001a\u0010+\u001a\u0004\u0018\u00010(*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b)\u0010*\"\u0018\u0010/\u001a\u00020,*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b-\u0010.\"\u0018\u00101\u001a\u00020,*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b0\u0010.¨\u00064²\u0006\u000e\u00103\u001a\u0002028\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lec0/r1;", "item", "Lkotlin/Function0;", "", "onDismiss", "Lkotlin/Function1;", "", "Ltv2/l0;", "Lkotlin/ParameterName;", "name", "signals", "onResult", "Lwt2/c;", "navAction", "j", "(Lec0/r1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lec0/s;", "deleteTripDialog", "onMutationStart", "g", "(Lec0/s;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lec0/b0;", "onClick", "Lmc3/b;", "x", "(Lec0/b0;Lkotlin/jvm/functions/Function0;)Lmc3/b;", "Lec0/t;", "w", "(Lec0/t;Lkotlin/jvm/functions/Function0;)Lmc3/b;", "Lec0/s$b;", "u", "(Lec0/s$b;)Lec0/b0;", "submitButton", "s", "(Lec0/s$b;)Lec0/t;", OTUXParamsKeys.OT_UX_CLOSE_BUTTON, "Lke/l;", "r", "(Lec0/r1;)Lke/l;", "clickAnalytics", "Lre/kx;", "t", "(Lec0/r1;)Lre/kx;", IconElement.JSON_PROPERTY_ICON, "", Defaults.ABLY_VERSION_PARAM, "(Lec0/r1;)Ljava/lang/String;", "title", "q", "a11yText", "", "showDialog", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: cx2.g */
/* loaded from: classes2.dex */
public final class C20925g {
    /* renamed from: g */
    public static final void m61223g(final TripsUIDeleteTripDialog tripsUIDeleteTripDialog, final Function1<? super InterfaceC80868c, Unit> function1, final Function0<Unit> function0, final Function0<Unit> function02, final Function1<? super List<? extends AbstractC74249l0<?>>, Unit> function12, InterfaceC3048a interfaceC3048a, final int i14) {
        EGDSDialogButtonAttributes eGDSDialogButtonAttributesM61240x;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1405519510);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(tripsUIDeleteTripDialog) ? 4 : 2) | i14 : i14;
        Function1<? super InterfaceC80868c, Unit> function13 = function1;
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function13) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function02) ? 2048 : 1024;
        }
        Function1<? super List<? extends AbstractC74249l0<?>>, Unit> function14 = function12;
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function14) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1405519510, i15, -1, "com.eg.shareduicomponents.trips.tripsPageHeader.toolbar.overview.DeleteTripDialog (DeleteTripMenuItem.kt:67)");
            }
            List<TripsUIDeleteTripDialog.FooterButton> listM72526c = tripsUIDeleteTripDialog.m72526c();
            ArrayList arrayList = new ArrayList();
            for (TripsUIDeleteTripDialog.FooterButton footerButton : listM72526c) {
                if (m61235s(footerButton) != null) {
                    TripsUIDeleteTripDialogCloseButton tripsUIDeleteTripDialogCloseButtonM61235s = m61235s(footerButton);
                    Intrinsics.m123812g(tripsUIDeleteTripDialogCloseButtonM61235s);
                    eGDSDialogButtonAttributesM61240x = m61239w(tripsUIDeleteTripDialogCloseButtonM61235s, function0);
                } else if (m61237u(footerButton) != null) {
                    TripsUIDeleteTripDialogSubmitButton tripsUIDeleteTripDialogSubmitButtonM61237u = m61237u(footerButton);
                    Intrinsics.m123812g(tripsUIDeleteTripDialogSubmitButtonM61237u);
                    String tripId = tripsUIDeleteTripDialogSubmitButtonM61237u.getPrimer().getTripsUIDeleteTripPrimer().getTripId();
                    TripsUIDeleteTripDialogSubmitButton tripsUIDeleteTripDialogSubmitButtonM61237u2 = m61237u(footerButton);
                    Intrinsics.m123812g(tripsUIDeleteTripDialogSubmitButtonM61237u2);
                    final InterfaceC78415a interfaceC78415aM270393a = C86124b.m270393a(tripId, "DeleteTripMenuItem", tripsUIDeleteTripDialogSubmitButtonM61237u2.getErrorToast().getTripsUIToast(), function13, function14, interfaceC3048aMo12172C, ((i15 << 6) & 7168) | 48 | (i15 & 57344));
                    interfaceC3048aMo12172C.mo12271u(-2138341602);
                    boolean zMo12203Q = ((i15 & 7168) == 2048) | interfaceC3048aMo12172C.mo12203Q(interfaceC78415aM270393a);
                    Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function0() { // from class: cx2.e
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C20925g.m61224h(function02, interfaceC78415aM270393a);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    TripsUIDeleteTripDialogSubmitButton tripsUIDeleteTripDialogSubmitButtonM61237u3 = m61237u(footerButton);
                    Intrinsics.m123812g(tripsUIDeleteTripDialogSubmitButtonM61237u3);
                    eGDSDialogButtonAttributesM61240x = m61240x(tripsUIDeleteTripDialogSubmitButtonM61237u3, (Function0) objMo12199O);
                } else {
                    eGDSDialogButtonAttributesM61240x = null;
                }
                if (eGDSDialogButtonAttributesM61240x != null) {
                    arrayList.add(eGDSDialogButtonAttributesM61240x);
                }
                function13 = function1;
                function14 = function12;
            }
            EGDSDialogButtonAttributes[] eGDSDialogButtonAttributesArr = (EGDSDialogButtonAttributes[]) arrayList.toArray(new EGDSDialogButtonAttributes[0]);
            String str = (String) CollectionsKt.firstOrNull(tripsUIDeleteTripDialog.m72524a());
            if (str == null) {
                str = "";
            }
            C18450q.m46268e(str, EnumC46643c.f187444e, (EGDSDialogButtonAttributes[]) Arrays.copyOf(eGDSDialogButtonAttributesArr, eGDSDialogButtonAttributesArr.length), function0, interfaceC3048aMo12172C, (EGDSDialogButtonAttributes.f187439d << 6) | 48 | ((i15 << 3) & 7168));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: cx2.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C20925g.m61225i(tripsUIDeleteTripDialog, function1, function0, function02, function12, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m61224h(Function0 function0, InterfaceC78415a interfaceC78415a) {
        function0.invoke();
        interfaceC78415a.execute();
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m61225i(TripsUIDeleteTripDialog tripsUIDeleteTripDialog, Function1 function1, Function0 function0, Function0 function02, Function1 function12, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m61223g(tripsUIDeleteTripDialog, function1, function0, function02, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final void m61226j(@NotNull final TripsUITopNavMenuItemDeleteTrip item, @NotNull final Function0<Unit> onDismiss, @NotNull final Function1<? super List<? extends AbstractC74249l0<?>>, Unit> onResult, @NotNull final Function1<? super InterfaceC80868c, Unit> navAction, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        Intrinsics.checkNotNullParameter(navAction, "navAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-970355424);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(item) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onDismiss) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onResult) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(navAction) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-970355424, i15, -1, "com.eg.shareduicomponents.trips.tripsPageHeader.toolbar.overview.DeleteTripMenuItem (DeleteTripMenuItem.kt:33)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            interfaceC3048aMo12172C.mo12271u(1813217506);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            String strM61238v = m61238v(item);
            String strM61233q = m61233q(item);
            IconFragment iconFragmentM61236t = m61236t(item);
            interfaceC3048aMo12172C.mo12271u(1813222733);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(item);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function0() { // from class: cx2.a
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C20925g.m61229m(tracking, item, interfaceC53449i1);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C78328g.m246038d(strM61238v, strM61233q, iconFragmentM61236t, (Function0) objMo12199O2, interfaceC3048aMo12172C, 0, 0);
            if (m61227k(interfaceC53449i1)) {
                TripsUIDeleteTripDialog tripsUIDeleteTripDialog = item.getDialog().getTripsUIDeleteTripDialog();
                interfaceC3048aMo12172C.mo12271u(1813231506);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O3 == companion.m12453a()) {
                    objMo12199O3 = new Function0() { // from class: cx2.b
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C20925g.m61230n(interfaceC53449i1);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                Function0 function0 = (Function0) objMo12199O3;
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(1813233916);
                boolean z14 = (i15 & 896) == 256;
                Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                if (z14 || objMo12199O4 == companion.m12453a()) {
                    objMo12199O4 = new Function1() { // from class: cx2.c
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C20925g.m61231o(onResult, (List) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                }
                interfaceC3048aMo12172C.mo12262r();
                m61223g(tripsUIDeleteTripDialog, navAction, onDismiss, function0, (Function1) objMo12199O4, interfaceC3048aMo12172C, ((i15 << 3) & 896) | ((i15 >> 6) & 112) | 3072);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: cx2.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C20925g.m61232p(item, onDismiss, onResult, navAction, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final boolean m61227k(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: l */
    public static final void m61228l(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: m */
    public static final Unit m61229m(InterfaceC74590v interfaceC74590v, TripsUITopNavMenuItemDeleteTrip tripsUITopNavMenuItemDeleteTrip, InterfaceC53449i1 interfaceC53449i1) {
        C68042r.m213549l(interfaceC74590v, m61234r(tripsUITopNavMenuItemDeleteTrip));
        m61228l(interfaceC53449i1, true);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m61230n(InterfaceC53449i1 interfaceC53449i1) {
        m61228l(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m61231o(Function1 function1, List signals) {
        Intrinsics.checkNotNullParameter(signals, "signals");
        function1.invoke(signals);
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m61232p(TripsUITopNavMenuItemDeleteTrip tripsUITopNavMenuItemDeleteTrip, Function0 function0, Function1 function1, Function1 function12, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m61226j(tripsUITopNavMenuItemDeleteTrip, function0, function1, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final String m61233q(TripsUITopNavMenuItemDeleteTrip tripsUITopNavMenuItemDeleteTrip) {
        String accessibility = tripsUITopNavMenuItemDeleteTrip.getItem().getTripsUIMenuItem().getAccessibility();
        return accessibility == null ? "" : accessibility;
    }

    /* renamed from: r */
    public static final ClientSideAnalytics m61234r(TripsUITopNavMenuItemDeleteTrip tripsUITopNavMenuItemDeleteTrip) {
        return tripsUITopNavMenuItemDeleteTrip.getAnalytics().getClientSideAnalytics();
    }

    /* renamed from: s */
    public static final TripsUIDeleteTripDialogCloseButton m61235s(TripsUIDeleteTripDialog.FooterButton footerButton) {
        return footerButton.getTripsUIDeleteTripDialogFooterButton().getTripsUIDeleteTripDialogCloseButton();
    }

    /* renamed from: t */
    public static final IconFragment m61236t(TripsUITopNavMenuItemDeleteTrip tripsUITopNavMenuItemDeleteTrip) {
        UiGraphicFragment uiGraphicFragment;
        UiGraphicFragment.OnIcon onIcon;
        TripsUIMenuItem.Graphic graphic = tripsUITopNavMenuItemDeleteTrip.getItem().getTripsUIMenuItem().getGraphic();
        if (graphic == null || (uiGraphicFragment = graphic.getUiGraphicFragment()) == null || (onIcon = uiGraphicFragment.getOnIcon()) == null) {
            return null;
        }
        return onIcon.getIconFragment();
    }

    /* renamed from: u */
    public static final TripsUIDeleteTripDialogSubmitButton m61237u(TripsUIDeleteTripDialog.FooterButton footerButton) {
        return footerButton.getTripsUIDeleteTripDialogFooterButton().getTripsUIDeleteTripDialogSubmitButton();
    }

    /* renamed from: v */
    public static final String m61238v(TripsUITopNavMenuItemDeleteTrip tripsUITopNavMenuItemDeleteTrip) {
        return tripsUITopNavMenuItemDeleteTrip.getItem().getTripsUIMenuItem().getTitle();
    }

    /* renamed from: w */
    public static final EGDSDialogButtonAttributes m61239w(TripsUIDeleteTripDialogCloseButton tripsUIDeleteTripDialogCloseButton, Function0<Unit> function0) {
        String primary = tripsUIDeleteTripDialogCloseButton.getButton().getTripsUITertiaryButton().getTripsUIButton().getPrimary();
        if (primary == null) {
            primary = "";
        }
        return new EGDSDialogButtonAttributes(primary, false, function0);
    }

    /* renamed from: x */
    public static final EGDSDialogButtonAttributes m61240x(TripsUIDeleteTripDialogSubmitButton tripsUIDeleteTripDialogSubmitButton, Function0<Unit> function0) {
        String primary = tripsUIDeleteTripDialogSubmitButton.getButton().getTripsUIPrimaryButton().getTripsUIButton().getPrimary();
        if (primary == null) {
            primary = "";
        }
        return new EGDSDialogButtonAttributes(primary, true, function0);
    }
}

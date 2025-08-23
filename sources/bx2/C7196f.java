package bx2;

import android.content.Context;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bx2.C7196f;
import cc0.SharedUIAndroid_TripsPageToolbarQuery;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import ec0.TripsUIPageToolbarResponse;
import ec0.TripsUITopNavActionContent;
import ec0.TripsUITopNavMenu;
import ec0.TripsUITopNavToolbar;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.C20475j;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import nd3.EGDSToolBarActionItem;
import p658v0.C76975c;
import r93.AbstractC63904f;
import r93.EnumC63903e;
import rz2.C66903q;
import s72.C68036l;
import s72.C68042r;
import t50.TripsUIButton;
import t50.TripsUITertiaryButton;
import t50.TripsUIToolbar;
import t50.TripsUIToolbarNavigationButton;
import tv2.AbstractC74249l0;
import tv2.C74273y;
import tv2.InterfaceC74271w0;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import vj0.InterfaceC77835d;
import vt2.C78330i;
import wt2.InterfaceC80868c;
import x50.TripsUIGraphicTrigger;
import x50.TripsUIMenu;
import x50.TripsUIMenuTrigger;

/* compiled from: TripsTopNavToolbar.kt */
@Metadata(m122959d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\b\u001a7\u0010\b\u001a\u00020\u00062\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0001¢\u0006\u0004\b\b\u0010\t\u001a[\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00060\u00042\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u001c\u0010\u000e\u001a\u0018\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r0\n\u0012\u0004\u0012\u00020\u00060\u0004H\u0003¢\u0006\u0004\b\u0010\u0010\u0011\u001a'\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000f0\n*\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0013\u001a\u00020\u0012H\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u001d\u0010\u0017\u001a\u0004\u0018\u00010\u000f*\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u0012H\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u001f\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0013\u001a\u00020\u0012H\u0003¢\u0006\u0004\b\u001b\u0010\u001c\u001a-\u0010\u001f\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u001e\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u001d*\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001f\u0010 \u001a\u001b\u0010$\u001a\u00020#*\u00020\u00022\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b$\u0010%\"\u0018\u0010)\u001a\u00020\u0019*\u00020&8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(\"\u001a\u0010,\u001a\u0004\u0018\u00010\u001e*\u00020\u00198BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b*\u0010+\"\u0018\u0010.\u001a\u00020\u001e*\u00020\u00198BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b-\u0010+\"\u001a\u00102\u001a\u0004\u0018\u00010/*\u00020\u00198BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b0\u00101\"\u001c\u00106\u001a\u0004\u0018\u000103*\u0004\u0018\u00010\u00198BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b4\u00105\"\u001a\u00109\u001a\u0004\u0018\u00010&*\u00020\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b7\u00108\" \u0010<\u001a\b\u0012\u0004\u0012\u00020\u001e0\n*\u0004\u0018\u00010\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b:\u0010;\"\u001c\u0010,\u001a\u0004\u0018\u00010\u001e*\u0004\u0018\u00010\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b=\u0010>\" \u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n*\u0004\u0018\u00010\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b?\u0010;\"\u001c\u0010C\u001a\u0004\u0018\u000103*\u0004\u0018\u00010@8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bA\u0010B\"\u001a\u0010F\u001a\u0004\u0018\u00010@*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bD\u0010E¨\u0006H²\u0006\u000e\u0010G\u001a\u00020\u00128\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lcc0/b$b;", "data", "Lbx2/a;", "toolbarMode", "Lkotlin/Function1;", "Lwt2/c;", "", "navAction", "e", "(Lcc0/b$b;Lbx2/a;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "", "Lec0/h2$a;", "actionContent", "Ltv2/l0;", "onResult", "Lnd3/e;", "A", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)Lkotlin/jvm/functions/Function1;", "", "enabled", "w", "(Ljava/util/List;ZLandroidx/compose/runtime/a;I)Ljava/util/List;", "Lec0/k1;", "x", "(Lec0/k1;ZLandroidx/compose/runtime/a;I)Lnd3/e;", "Lx50/f;", "menu", "z", "(Lx50/f;ZLandroidx/compose/runtime/a;I)Lnd3/e;", "Lkotlin/Pair;", "", "y", "(Lcc0/b$b;Lbx2/a;)Lkotlin/Pair;", "Lr93/e;", "marginType", "Lr93/f;", Defaults.ABLY_VERSION_PARAM, "(Lbx2/a;Lr93/e;)Lr93/f;", "Lec0/m1;", "t", "(Lec0/m1;)Lx50/f;", "tripsUIMenu", "r", "(Lx50/f;)Ljava/lang/String;", "primary", "k", Constants.HOTEL_FILTER_ACCESSIBILITY, "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "o", "(Lx50/f;)Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "Lke/l;", "m", "(Lx50/f;)Lke/l;", "clickAnalytics", "u", "(Lec0/h2$a;)Lec0/m1;", "tripsUITopNavMenu", "s", "(Lcc0/b$b;)Ljava/util/List;", "secondaries", "q", "(Lcc0/b$b;)Ljava/lang/String;", "l", "Lt50/z4;", "n", "(Lt50/z4;)Lke/l;", "clientSideAnalytics", "p", "(Lcc0/b$b;)Lt50/z4;", "navigation", "displayLoader", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: bx2.f */
/* loaded from: classes2.dex */
public final class C7196f {

    /* compiled from: TripsTopNavToolbar.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bx2.f$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f37453a;

        static {
            int[] iArr = new int[EnumC7191a.values().length];
            try {
                iArr[EnumC7191a.f37434h.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC7191a.f37430d.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC7191a.f37431e.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC7191a.f37433g.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC7191a.f37432f.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f37453a = iArr;
        }
    }

    /* compiled from: TripsTopNavToolbar.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: bx2.f$b */
    public static final class b implements Function3<C20475j, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<TripsUITopNavMenu.Item> f37454d;

        /* renamed from: e */
        public final /* synthetic */ Function1<InterfaceC80868c, Unit> f37455e;

        /* renamed from: f */
        public final /* synthetic */ Function1<List<? extends AbstractC74249l0<?>>, Unit> f37456f;

        /* JADX WARN: Multi-variable type inference failed */
        public b(List<TripsUITopNavMenu.Item> list, Function1<? super InterfaceC80868c, Unit> function1, Function1<? super List<? extends AbstractC74249l0<?>>, Unit> function12) {
            this.f37454d = list;
            this.f37455e = function1;
            this.f37456f = function12;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: i */
        public static final Unit m30469i(C20475j c20475j) {
            c20475j.m59708g();
            return Unit.f159932a;
        }

        /* renamed from: k */
        public static final Unit m30470k(C20475j c20475j, Function1 function1, List signals) {
            Intrinsics.checkNotNullParameter(signals, "signals");
            c20475j.m59708g();
            function1.invoke(signals);
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m30471h(final C20475j bottomSheetHelper, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(bottomSheetHelper, "bottomSheetHelper");
            if ((i14 & 6) == 0) {
                i14 |= (i14 & 8) == 0 ? interfaceC3048a.mo12268t(bottomSheetHelper) : interfaceC3048a.mo12203Q(bottomSheetHelper) ? 4 : 2;
            }
            if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(375087677, i14, -1, "com.eg.shareduicomponents.trips.tripsPageHeader.toolbar.tripsUIToolbarActions.<anonymous>.<anonymous>.<anonymous> (TripsTopNavToolbar.kt:128)");
            }
            List<TripsUITopNavMenu.Item> list = this.f37454d;
            if (list != null) {
                Function1<InterfaceC80868c, Unit> function1 = this.f37455e;
                interfaceC3048a.mo12271u(-1325578294);
                int i15 = i14 & 14;
                boolean z14 = true;
                boolean z15 = i15 == 4 || ((i14 & 8) != 0 && interfaceC3048a.mo12203Q(bottomSheetHelper));
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (z15 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: bx2.g
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C7196f.b.m30469i(bottomSheetHelper);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                Function0 function0 = (Function0) objMo12199O;
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12271u(-1325575729);
                if (i15 != 4 && ((i14 & 8) == 0 || !interfaceC3048a.mo12203Q(bottomSheetHelper))) {
                    z14 = false;
                }
                boolean zMo12268t = interfaceC3048a.mo12268t(this.f37456f) | z14;
                final Function1<List<? extends AbstractC74249l0<?>>, Unit> function12 = this.f37456f;
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: bx2.h
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C7196f.b.m30470k(bottomSheetHelper, function12, (List) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                interfaceC3048a.mo12262r();
                C7199i.m30472a(list, function1, function0, (Function1) objMo12199O2, interfaceC3048a, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(C20475j c20475j, InterfaceC3048a interfaceC3048a, Integer num) {
            m30471h(c20475j, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final Function1<EGDSToolBarActionItem, Unit> m30439A(List<TripsUITopNavToolbar.ActionContent> list, final Function1<? super InterfaceC80868c, Unit> function1, final Function1<? super List<? extends AbstractC74249l0<?>>, Unit> function12, InterfaceC3048a interfaceC3048a, int i14) {
        Object next;
        interfaceC3048a.mo12271u(-1638085515);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1638085515, i14, -1, "com.eg.shareduicomponents.trips.tripsPageHeader.toolbar.tripsUIToolbarActions (TripsTopNavToolbar.kt:115)");
        }
        final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048a.mo12231e(C66903q.m209722U())).getTracking();
        interfaceC3048a.mo12271u(1462804831);
        final C20475j c20475j = new C20475j();
        c20475j.m59707d(interfaceC3048a, C20475j.f70343e);
        interfaceC3048a.mo12262r();
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (m30461u((TripsUITopNavToolbar.ActionContent) next) != null) {
                break;
            }
        }
        TripsUITopNavToolbar.ActionContent actionContent = (TripsUITopNavToolbar.ActionContent) next;
        TripsUITopNavMenu tripsUITopNavMenuM30461u = actionContent != null ? m30461u(actionContent) : null;
        final TripsUIMenu tripsUIMenuM30460t = tripsUITopNavMenuM30461u != null ? m30460t(tripsUITopNavMenuM30461u) : null;
        final List<TripsUITopNavMenu.Item> listM72476a = tripsUITopNavMenuM30461u != null ? tripsUITopNavMenuM30461u.m72476a() : null;
        interfaceC3048a.mo12271u(1462811333);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(tracking) | interfaceC3048a.mo12203Q(tripsUIMenuM30460t) | interfaceC3048a.mo12203Q(c20475j) | interfaceC3048a.mo12203Q(listM72476a) | ((((i14 & 112) ^ 48) > 32 && interfaceC3048a.mo12268t(function1)) || (i14 & 48) == 32) | ((((i14 & 896) ^ 384) > 256 && interfaceC3048a.mo12268t(function12)) || (i14 & 384) == 256);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            Object obj = new Function1() { // from class: bx2.e
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C7196f.m30440B(tracking, tripsUIMenuM30460t, c20475j, listM72476a, function1, function12, (EGDSToolBarActionItem) obj2);
                }
            };
            interfaceC3048a.mo12187I(obj);
            objMo12199O = obj;
        }
        Function1<EGDSToolBarActionItem, Unit> function13 = (Function1) objMo12199O;
        interfaceC3048a.mo12262r();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return function13;
    }

    /* renamed from: B */
    public static final Unit m30440B(InterfaceC74590v interfaceC74590v, TripsUIMenu tripsUIMenu, C20475j c20475j, List list, Function1 function1, Function1 function12, EGDSToolBarActionItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C68042r.m213549l(interfaceC74590v, m30453m(tripsUIMenu));
        C78330i.m246043b(c20475j, C76975c.m241306c(375087677, true, new b(list, function1, function12)));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:104:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0182  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m30445e(final cc0.SharedUIAndroid_TripsPageToolbarQuery.Data r22, bx2.EnumC7191a r23, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super wt2.InterfaceC80868c, kotlin.Unit> r24, androidx.compose.runtime.InterfaceC3048a r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 557
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: bx2.C7196f.m30445e(cc0.b$b, bx2.a, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: f */
    public static final boolean m30446f(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: g */
    public static final void m30447g(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: h */
    public static final Unit m30448h(InterfaceC77835d interfaceC77835d, InterfaceC53449i1 interfaceC53449i1, List signals) {
        Intrinsics.checkNotNullParameter(signals, "signals");
        Iterator it = signals.iterator();
        while (it.hasNext()) {
            AbstractC74249l0 abstractC74249l0 = (AbstractC74249l0) it.next();
            if (abstractC74249l0 instanceof C74273y) {
                m30447g(interfaceC53449i1, ((C74273y) abstractC74249l0).getPayload() instanceof InterfaceC74271w0.c);
            } else {
                interfaceC77835d.publish(abstractC74249l0);
            }
        }
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m30449i(SharedUIAndroid_TripsPageToolbarQuery.Data data, Function1 function1, InterfaceC74590v interfaceC74590v) {
        ClientSideAnalytics clientSideAnalyticsM30454n = m30454n(data != null ? m30456p(data) : null);
        if (clientSideAnalyticsM30454n != null) {
            C68042r.m213549l(interfaceC74590v, clientSideAnalyticsM30454n);
        }
        function1.invoke(InterfaceC80868c.a.f334069a);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m30450j(SharedUIAndroid_TripsPageToolbarQuery.Data data, EnumC7191a enumC7191a, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m30445e(data, enumC7191a, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final String m30451k(TripsUIMenu tripsUIMenu) {
        TripsUIButton tripsUIButton;
        TripsUITertiaryButton tripsUITertiaryButton = tripsUIMenu.getTrigger().getTripsUIMenuTrigger().getTripsUITertiaryButton();
        String accessibility = (tripsUITertiaryButton == null || (tripsUIButton = tripsUITertiaryButton.getTripsUIButton()) == null) ? null : tripsUIButton.getAccessibility();
        return accessibility == null ? "" : accessibility;
    }

    /* renamed from: l */
    public static final List<TripsUITopNavToolbar.ActionContent> m30452l(SharedUIAndroid_TripsPageToolbarQuery.Data data) {
        SharedUIAndroid_TripsPageToolbarQuery.TripsPageHeader tripsPageHeader;
        TripsUIPageToolbarResponse tripsUIPageToolbarResponse;
        TripsUIPageToolbarResponse.NavToolbar navToolbar;
        TripsUITopNavToolbar tripsUITopNavToolbar;
        List<TripsUITopNavToolbar.ActionContent> listM72410a = (data == null || (tripsPageHeader = data.getTripsPageHeader()) == null || (tripsUIPageToolbarResponse = tripsPageHeader.getTripsUIPageToolbarResponse()) == null || (navToolbar = tripsUIPageToolbarResponse.getNavToolbar()) == null || (tripsUITopNavToolbar = navToolbar.getTripsUITopNavToolbar()) == null) ? null : tripsUITopNavToolbar.m72410a();
        return listM72410a == null ? C41063f.m123527n() : listM72410a;
    }

    /* renamed from: m */
    public static final ClientSideAnalytics m30453m(TripsUIMenu tripsUIMenu) {
        TripsUIMenu.Trigger trigger;
        TripsUIMenuTrigger tripsUIMenuTrigger;
        TripsUIGraphicTrigger tripsUIGraphicTrigger;
        TripsUIGraphicTrigger.Analytics analytics;
        if (tripsUIMenu == null || (trigger = tripsUIMenu.getTrigger()) == null || (tripsUIMenuTrigger = trigger.getTripsUIMenuTrigger()) == null || (tripsUIGraphicTrigger = tripsUIMenuTrigger.getTripsUIGraphicTrigger()) == null || (analytics = tripsUIGraphicTrigger.getAnalytics()) == null) {
            return null;
        }
        return analytics.getClientSideAnalytics();
    }

    /* renamed from: n */
    public static final ClientSideAnalytics m30454n(TripsUIToolbarNavigationButton tripsUIToolbarNavigationButton) {
        TripsUIToolbarNavigationButton.Analytics analytics;
        if (tripsUIToolbarNavigationButton == null || (analytics = tripsUIToolbarNavigationButton.getAnalytics()) == null) {
            return null;
        }
        return analytics.getClientSideAnalytics();
    }

    /* renamed from: o */
    public static final Icon m30455o(TripsUIMenu tripsUIMenu) {
        TripsUIButton tripsUIButton;
        TripsUIButton.Icon icon;
        TripsUITertiaryButton tripsUITertiaryButton = tripsUIMenu.getTrigger().getTripsUIMenuTrigger().getTripsUITertiaryButton();
        if (tripsUITertiaryButton == null || (tripsUIButton = tripsUITertiaryButton.getTripsUIButton()) == null || (icon = tripsUIButton.getIcon()) == null) {
            return null;
        }
        return icon.getIcon();
    }

    /* renamed from: p */
    public static final TripsUIToolbarNavigationButton m30456p(SharedUIAndroid_TripsPageToolbarQuery.Data data) {
        TripsUIToolbar.NavigationButton navigationButton = data.getTripsPageHeader().getTripsUIPageToolbarResponse().getNavToolbar().getTripsUITopNavToolbar().getToolbar().getTripsUIToolbar().getNavigationButton();
        if (navigationButton != null) {
            return navigationButton.getTripsUIToolbarNavigationButton();
        }
        return null;
    }

    /* renamed from: q */
    public static final String m30457q(SharedUIAndroid_TripsPageToolbarQuery.Data data) {
        if (data != null) {
            return data.getTripsPageHeader().getTripsUIPageToolbarResponse().getHeader().getTripsUIPageHeader().getPrimary();
        }
        return null;
    }

    /* renamed from: r */
    public static final String m30458r(TripsUIMenu tripsUIMenu) {
        TripsUIButton tripsUIButton;
        TripsUITertiaryButton tripsUITertiaryButton = tripsUIMenu.getTrigger().getTripsUIMenuTrigger().getTripsUITertiaryButton();
        if (tripsUITertiaryButton == null || (tripsUIButton = tripsUITertiaryButton.getTripsUIButton()) == null) {
            return null;
        }
        return tripsUIButton.getPrimary();
    }

    /* renamed from: s */
    public static final List<String> m30459s(SharedUIAndroid_TripsPageToolbarQuery.Data data) {
        List<String> listM72591b;
        return (data == null || (listM72591b = data.getTripsPageHeader().getTripsUIPageToolbarResponse().getHeader().getTripsUIPageHeader().m72591b()) == null) ? C41063f.m123527n() : listM72591b;
    }

    /* renamed from: t */
    public static final TripsUIMenu m30460t(TripsUITopNavMenu tripsUITopNavMenu) {
        return tripsUITopNavMenu.getMenu().getTripsUIMenu();
    }

    /* renamed from: u */
    public static final TripsUITopNavMenu m30461u(TripsUITopNavToolbar.ActionContent actionContent) {
        return actionContent.getTripsUITopNavActionContent().getTripsUITopNavMenu();
    }

    /* renamed from: v */
    public static final AbstractC63904f m30462v(EnumC7191a enumC7191a, EnumC63903e enumC63903e) {
        int i14 = a.f37453a[enumC7191a.ordinal()];
        if (i14 == 1 || i14 == 2) {
            return new AbstractC63904f.a(enumC63903e);
        }
        if (i14 == 3) {
            return new AbstractC63904f.c(enumC63903e);
        }
        if (i14 == 4 || i14 == 5) {
            return new AbstractC63904f.b(enumC63903e);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: w */
    public static final List<EGDSToolBarActionItem> m30463w(List<TripsUITopNavToolbar.ActionContent> list, boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1999840734);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1999840734, i14, -1, "com.eg.shareduicomponents.trips.tripsPageHeader.toolbar.toEGDSToolBarActionItem (TripsTopNavToolbar.kt:145)");
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            EGDSToolBarActionItem eGDSToolBarActionItemM30464x = m30464x(((TripsUITopNavToolbar.ActionContent) it.next()).getTripsUITopNavActionContent(), z14, interfaceC3048a, i14 & 112);
            if (eGDSToolBarActionItemM30464x != null) {
                arrayList.add(eGDSToolBarActionItemM30464x);
            }
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return arrayList;
    }

    /* renamed from: x */
    public static final EGDSToolBarActionItem m30464x(TripsUITopNavActionContent tripsUITopNavActionContent, boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1147540806);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1147540806, i14, -1, "com.eg.shareduicomponents.trips.tripsPageHeader.toolbar.toEGDSToolBarActionItem (TripsTopNavToolbar.kt:154)");
        }
        TripsUITopNavMenu tripsUITopNavMenu = tripsUITopNavActionContent.getTripsUITopNavMenu();
        EGDSToolBarActionItem eGDSToolBarActionItemM30466z = tripsUITopNavMenu == null ? null : m30466z(m30460t(tripsUITopNavMenu), z14, interfaceC3048a, i14 & 112);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return eGDSToolBarActionItemM30466z;
    }

    /* renamed from: y */
    public static final Pair<String, String> m30465y(SharedUIAndroid_TripsPageToolbarQuery.Data data, EnumC7191a enumC7191a) {
        if (enumC7191a != EnumC7191a.f37433g && enumC7191a != EnumC7191a.f37434h) {
            enumC7191a = null;
        }
        return enumC7191a != null ? new Pair<>(m30457q(data), CollectionsKt.firstOrNull(m30459s(data))) : new Pair<>(null, null);
    }

    /* renamed from: z */
    public static final EGDSToolBarActionItem m30466z(TripsUIMenu tripsUIMenu, boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-859368668);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-859368668, i14, -1, "com.eg.shareduicomponents.trips.tripsPageHeader.toolbar.tripsTopNavToolbarMenu (TripsTopNavToolbar.kt:159)");
        }
        Icon iconM30455o = m30455o(tripsUIMenu);
        EGDSToolBarActionItem eGDSToolBarActionItem = new EGDSToolBarActionItem(Reflection.m123839c(tripsUIMenu.getClass()).mo123794y(), iconM30455o == null ? null : Integer.valueOf(C68036l.m213517a((Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g()), iconM30455o.getToken())), m30458r(tripsUIMenu), m30451k(tripsUIMenu), null, z14, null, 80, null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return eGDSToolBarActionItem;
    }
}

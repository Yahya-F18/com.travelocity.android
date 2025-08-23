package bz1;

import androidx.compose.foundation.layout.C1997d0;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2022k0;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.material.C2733e2;
import androidx.compose.material.C2738f2;
import androidx.compose.material.EnumC2743g2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import az1.C5742b0;
import az1.C5776s;
import bz1.C7273t;
import cd3.AbstractC7990d;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18434i;
import com.expediagroup.egds.components.core.composables.EGDSTypographyAttributes;
import com.expediagroup.egds.tokens.C18518c;
import cz1.C21008b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.BottomSheetDialogData;
import kotlin.C20475j;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52077e;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import rz2.C66903q;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import xb3.AbstractC82441k;
import xb3.EnumC82438h;
import xv3.InterfaceC84103o0;
import yb3.EGDSButtonToggleAttributes;
import za3.C87004d;

/* compiled from: TCECalendarSheetComponent.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0007\u001aC\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0014\u0010\b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\t\u0010\n\u001aA\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0014\u0010\b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\u000b\u0010\n\u001aG\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0014\u0010\b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a7\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u00042\u0014\u0010\u0015\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001aE\u0010\u001c\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00040\u00182\b\u0010\u001a\u001a\u0004\u0018\u00010\u00042\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001f²\u0006\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u00048\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lbz1/e;", "data", "Lbz1/a0;", "month", "Lkotlin/Function1;", "", "onMonthSelected", "n", "(Landroidx/compose/ui/Modifier;Lbz1/e;Lbz1/a0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "p", "Landroidx/compose/material/f2;", "bottomSheetState", "Lxv3/o0;", "coroutineScope", "u", "(Lbz1/e;Lbz1/a0;Landroidx/compose/material/f2;Lxv3/o0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lbz1/f;", "contentData", "initialMonth", "onConfirm", "y", "(Lbz1/f;Lbz1/a0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "", "monthList", "selectedMonth", "onMonthTapped", "E", "(Landroidx/compose/ui/Modifier;Ljava/util/List;Lbz1/a0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "currentMonth", "destination_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: bz1.t */
/* loaded from: classes18.dex */
public final class C7273t {

    /* compiled from: TCECalendarSheetComponent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bz1.t$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TCECalendarComponentData f37779d;

        /* renamed from: e */
        public final /* synthetic */ TCEMonth f37780e;

        /* renamed from: f */
        public final /* synthetic */ C2738f2 f37781f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC84103o0 f37782g;

        /* renamed from: h */
        public final /* synthetic */ Function1<TCEMonth, Unit> f37783h;

        /* JADX WARN: Multi-variable type inference failed */
        public a(TCECalendarComponentData tCECalendarComponentData, TCEMonth tCEMonth, C2738f2 c2738f2, InterfaceC84103o0 interfaceC84103o0, Function1<? super TCEMonth, Unit> function1) {
            this.f37779d = tCECalendarComponentData;
            this.f37780e = tCEMonth;
            this.f37781f = c2738f2;
            this.f37782g = interfaceC84103o0;
            this.f37783h = function1;
        }

        /* renamed from: a */
        public final void m30661a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(2007907830, i14, -1, "com.eg.shareduicomponents.destination.tripcost.calendar.TCECalendarContainer.<anonymous> (TCECalendarSheetComponent.kt:91)");
            }
            C7273t.m30655u(this.f37779d, this.f37780e, this.f37781f, this.f37782g, this.f37783h, interfaceC3048a, C2738f2.f14586e << 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m30661a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TCECalendarSheetComponent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: bz1.t$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TCECalendarComponentData f37784d;

        /* renamed from: e */
        public final /* synthetic */ TCEMonth f37785e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC84103o0 f37786f;

        /* renamed from: g */
        public final /* synthetic */ C2738f2 f37787g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC74590v f37788h;

        /* renamed from: i */
        public final /* synthetic */ Function1<TCEMonth, Unit> f37789i;

        /* JADX WARN: Multi-variable type inference failed */
        public b(TCECalendarComponentData tCECalendarComponentData, TCEMonth tCEMonth, InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2, InterfaceC74590v interfaceC74590v, Function1<? super TCEMonth, Unit> function1) {
            this.f37784d = tCECalendarComponentData;
            this.f37785e = tCEMonth;
            this.f37786f = interfaceC84103o0;
            this.f37787g = c2738f2;
            this.f37788h = interfaceC74590v;
            this.f37789i = function1;
        }

        /* renamed from: i */
        public static final Unit m30664i(InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2, final InterfaceC74590v interfaceC74590v, final TCECalendarComponentData tCECalendarComponentData, final Function1 function1, final TCEMonth tCEMonth) {
            C5742b0.m26075s(interfaceC84103o0, c2738f2, new Function0() { // from class: bz1.u
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C7273t.b.m30665k(interfaceC74590v, tCECalendarComponentData, function1, tCEMonth);
                }
            });
            return Unit.f159932a;
        }

        /* renamed from: k */
        public static final Unit m30665k(InterfaceC74590v interfaceC74590v, TCECalendarComponentData tCECalendarComponentData, Function1 function1, TCEMonth tCEMonth) {
            C21008b.m61561g(interfaceC74590v, tCECalendarComponentData.getCloseAnalytics());
            function1.invoke(tCEMonth);
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m30666h(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(282197846, i14, -1, "com.eg.shareduicomponents.destination.tripcost.calendar.TCECalendarSheet.<anonymous> (TCECalendarSheetComponent.kt:129)");
            }
            TCECalendarContentData contentData = this.f37784d.getContentData();
            if (contentData != null) {
                TCEMonth tCEMonth = this.f37785e;
                final InterfaceC84103o0 interfaceC84103o0 = this.f37786f;
                final C2738f2 c2738f2 = this.f37787g;
                final InterfaceC74590v interfaceC74590v = this.f37788h;
                final TCECalendarComponentData tCECalendarComponentData = this.f37784d;
                final Function1<TCEMonth, Unit> function1 = this.f37789i;
                interfaceC3048a.mo12271u(603496252);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(interfaceC84103o0) | interfaceC3048a.mo12203Q(c2738f2) | interfaceC3048a.mo12203Q(interfaceC74590v) | interfaceC3048a.mo12203Q(tCECalendarComponentData) | interfaceC3048a.mo12268t(function1);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: bz1.v
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C7273t.b.m30664i(interfaceC84103o0, c2738f2, interfaceC74590v, tCECalendarComponentData, function1, (TCEMonth) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C7273t.m30659y(contentData, tCEMonth, (Function1) objMo12199O, interfaceC3048a, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m30666h(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TCECalendarSheetComponent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: bz1.t$c */
    public static final class c implements Function3<InterfaceC2022k0, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<EGDSButtonToggleAttributes> f37790d;

        public c(List<EGDSButtonToggleAttributes> list) {
            this.f37790d = list;
        }

        /* renamed from: a */
        public final void m30667a(InterfaceC2022k0 FlowRow, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(FlowRow, "$this$FlowRow");
            InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
            int i15 = (i14 & 6) == 0 ? i14 | (interfaceC3048a2.mo12268t(FlowRow) ? 4 : 2) : i14;
            if ((i15 & 19) == 18 && interfaceC3048a2.mo12229d()) {
                interfaceC3048a2.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1698495057, i15, -1, "com.eg.shareduicomponents.destination.tripcost.calendar.TCEMonthSelectorComponent.<anonymous> (TCECalendarSheetComponent.kt:224)");
            }
            for (EGDSButtonToggleAttributes eGDSButtonToggleAttributes : this.f37790d) {
                C18434i.m45982c(eGDSButtonToggleAttributes.getLabel(), eGDSButtonToggleAttributes.getStacked(), eGDSButtonToggleAttributes.getSelected(), InterfaceC2035o1.m7538e(FlowRow, eGDSButtonToggleAttributes.getModifier(), 1.0f, false, 2, null), null, null, null, true, eGDSButtonToggleAttributes.m267810c(), interfaceC3048a2, 12582912, 112);
                interfaceC3048a2 = interfaceC3048a;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2022k0 interfaceC2022k0, InterfaceC3048a interfaceC3048a, Integer num) {
            m30667a(interfaceC2022k0, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final void m30628A(InterfaceC53449i1<TCEMonth> interfaceC53449i1, TCEMonth tCEMonth) {
        interfaceC53449i1.setValue(tCEMonth);
    }

    /* renamed from: B */
    public static final Unit m30629B(InterfaceC53449i1 interfaceC53449i1, TCEMonth tappedMonth) {
        Intrinsics.checkNotNullParameter(tappedMonth, "tappedMonth");
        if (Intrinsics.m123810e(tappedMonth, m30660z(interfaceC53449i1))) {
            tappedMonth = null;
        }
        m30628A(interfaceC53449i1, tappedMonth);
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m30630C(Function1 function1, InterfaceC53449i1 interfaceC53449i1) {
        function1.invoke(m30660z(interfaceC53449i1));
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m30631D(TCECalendarContentData tCECalendarContentData, TCEMonth tCEMonth, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m30659y(tCECalendarContentData, tCEMonth, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final void m30632E(Modifier modifier, @NotNull final List<TCEMonth> monthList, final TCEMonth tCEMonth, @NotNull final Function1<? super TCEMonth, Unit> onMonthTapped, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        Intrinsics.checkNotNullParameter(monthList, "monthList");
        Intrinsics.checkNotNullParameter(onMonthTapped, "onMonthTapped");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-610724500);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(monthList) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(tCEMonth) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onMonthTapped) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier2 = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-610724500, i16, -1, "com.eg.shareduicomponents.destination.tripcost.calendar.TCEMonthSelectorComponent (TCECalendarSheetComponent.kt:202)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            interfaceC3048aMo12172C.mo12271u(-1859643112);
            List<TCEMonth> list = monthList;
            ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                final TCEMonth tCEMonth2 = (TCEMonth) it.next();
                Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, tCEMonth2.getLabel());
                String shortLabel = tCEMonth2.getShortLabel();
                boolean zM123810e = Intrinsics.m123810e(tCEMonth2.getId(), tCEMonth != null ? tCEMonth.getId() : null);
                interfaceC3048aMo12172C.mo12271u(657251102);
                boolean zMo12203Q = ((i16 & 7168) == 2048) | interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12268t(tCEMonth2);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function2() { // from class: bz1.m
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C7273t.m30633F(tracking, tCEMonth2, onMonthTapped, ((Boolean) obj).booleanValue(), (String) obj2);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                arrayList.add(new EGDSButtonToggleAttributes(shortLabel, false, zM123810e, null, modifierM15206a, null, null, false, (Function2) objMo12199O, 232, null));
            }
            interfaceC3048aMo12172C.mo12262r();
            C2008g c2008g = C2008g.f10113a;
            C18518c c18518c = C18518c.f60317a;
            int i18 = C18518c.f60318b;
            C1997d0.m7318a(modifier2, c2008g.m7434o(c18518c.m48112A5(interfaceC3048aMo12172C, i18)), c2008g.m7434o(c18518c.m48112A5(interfaceC3048aMo12172C, i18)), 4, 0, null, C76975c.m241308e(1698495057, true, new c(arrayList), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, (i16 & 14) | 1575936, 48);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final Modifier modifier3 = modifier2;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: bz1.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C7273t.m30634G(modifier3, monthList, tCEMonth, onMonthTapped, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: F */
    public static final Unit m30633F(InterfaceC74590v interfaceC74590v, TCEMonth tCEMonth, Function1 function1, boolean z14, String str) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        C21008b.m61563i(interfaceC74590v, tCEMonth.getSelectedAnalytics());
        function1.invoke(tCEMonth);
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final Unit m30634G(Modifier modifier, List list, TCEMonth tCEMonth, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m30632E(modifier, list, tCEMonth, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final void m30648n(Modifier modifier, final TCECalendarComponentData tCECalendarComponentData, final TCEMonth tCEMonth, @NotNull final Function1<? super TCEMonth, Unit> onMonthSelected, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Modifier modifier2;
        final Modifier modifier3;
        Intrinsics.checkNotNullParameter(onMonthSelected, "onMonthSelected");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-510475758);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(tCECalendarComponentData) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(tCEMonth) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onMonthSelected) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier;
        } else {
            Modifier modifier4 = i17 != 0 ? Modifier.INSTANCE : modifier;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-510475758, i16, -1, "com.eg.shareduicomponents.destination.tripcost.calendar.TCECalendarComponent (TCECalendarSheetComponent.kt:53)");
            }
            if (tCECalendarComponentData == null) {
                modifier2 = modifier4;
            } else {
                modifier2 = modifier4;
                m30650p(modifier2, tCECalendarComponentData, tCEMonth, onMonthSelected, interfaceC3048aMo12172C, i16 & 8190, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier3 = modifier2;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: bz1.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C7273t.m30649o(modifier3, tCECalendarComponentData, tCEMonth, onMonthSelected, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: o */
    public static final Unit m30649o(Modifier modifier, TCECalendarComponentData tCECalendarComponentData, TCEMonth tCEMonth, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m30648n(modifier, tCECalendarComponentData, tCEMonth, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final void m30650p(Modifier modifier, @NotNull final TCECalendarComponentData data, final TCEMonth tCEMonth, @NotNull final Function1<? super TCEMonth, Unit> onMonthSelected, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        final Modifier modifier3;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(onMonthSelected, "onMonthSelected");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-355244650);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(data) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(tCEMonth) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onMonthSelected) ? 2048 : 1024;
        }
        int i18 = i16;
        if ((i18 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            Modifier modifier4 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-355244650, i18, -1, "com.eg.shareduicomponents.destination.tripcost.calendar.TCECalendarContainer (TCECalendarSheetComponent.kt:71)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            final C2738f2 c2738f2M10779j = C2733e2.m10779j(EnumC2743g2.Hidden, null, null, false, interfaceC3048aMo12172C, 6, 14);
            interfaceC3048aMo12172C.mo12271u(-337276621);
            C20475j c20475j = new C20475j();
            c20475j.m59707d(interfaceC3048aMo12172C, C20475j.f70343e);
            interfaceC3048aMo12172C.mo12262r();
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                C53498u c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                interfaceC3048aMo12172C.mo12187I(c53498u);
                objMo12199O = c53498u;
            }
            final InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O).getCoroutineScope();
            TCETextInputFieldData textInputSection = data.getTextInputSection();
            TCETextInputData textInput = textInputSection != null ? textInputSection.getTextInput() : null;
            String label = tCEMonth != null ? tCEMonth.getLabel() : null;
            if (label == null) {
                label = "";
            }
            interfaceC3048aMo12172C.mo12271u(-337269551);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(coroutineScope) | interfaceC3048aMo12172C.mo12203Q(c2738f2M10779j) | interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(data);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function0() { // from class: bz1.p
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C7273t.m30651q(coroutineScope, c2738f2M10779j, tracking, data);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifier5 = modifier4;
            C5776s.m26188H(modifier5, false, textInput, label, false, (Function0) objMo12199O2, interfaceC3048aMo12172C, i18 & 14, 18);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            if (c2738f2M10779j.m10812l()) {
                interfaceC3048aMo12172C.mo12271u(-337247412);
                boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(coroutineScope) | interfaceC3048aMo12172C.mo12203Q(c2738f2M10779j);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q2 || objMo12199O3 == companion.m12453a()) {
                    objMo12199O3 = new Function0() { // from class: bz1.q
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C7273t.m30653s(coroutineScope, c2738f2M10779j);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                C20475j.m59705i(c20475j, new BottomSheetDialogData((Function0) objMo12199O3, C76975c.m241308e(2007907830, true, new a(data, tCEMonth, c2738f2M10779j, coroutineScope, onMonthSelected), interfaceC3048aMo12172C, 54), 0, 4, null), false, false, 6, null);
            } else {
                c20475j.m59708g();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier3 = modifier5;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: bz1.r
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C7273t.m30654t(modifier3, data, tCEMonth, onMonthSelected, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: q */
    public static final Unit m30651q(InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2, final InterfaceC74590v interfaceC74590v, final TCECalendarComponentData tCECalendarComponentData) {
        C5742b0.m26075s(interfaceC84103o0, c2738f2, new Function0() { // from class: bz1.s
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C7273t.m30652r(interfaceC74590v, tCECalendarComponentData);
            }
        });
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m30652r(InterfaceC74590v interfaceC74590v, TCECalendarComponentData tCECalendarComponentData) {
        TCETextInputFieldData textInputSection = tCECalendarComponentData.getTextInputSection();
        C21008b.m61562h(interfaceC74590v, textInputSection != null ? textInputSection.getAnalytics() : null);
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m30653s(InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2) {
        C5742b0.m26076t(interfaceC84103o0, c2738f2, null, 4, null);
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m30654t(Modifier modifier, TCECalendarComponentData tCECalendarComponentData, TCEMonth tCEMonth, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m30650p(modifier, tCECalendarComponentData, tCEMonth, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final void m30655u(@NotNull final TCECalendarComponentData data, final TCEMonth tCEMonth, @NotNull final C2738f2 bottomSheetState, @NotNull final InterfaceC84103o0 coroutineScope, @NotNull final Function1<? super TCEMonth, Unit> onMonthSelected, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        TCEMonth tCEMonth2;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(bottomSheetState, "bottomSheetState");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(onMonthSelected, "onMonthSelected");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-213517029);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            tCEMonth2 = tCEMonth;
            i15 |= interfaceC3048aMo12172C.mo12268t(tCEMonth2) ? 32 : 16;
        } else {
            tCEMonth2 = tCEMonth;
        }
        if ((i14 & 384) == 0) {
            i15 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(bottomSheetState) : interfaceC3048aMo12172C.mo12203Q(bottomSheetState) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(coroutineScope) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onMonthSelected) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-213517029, i15, -1, "com.eg.shareduicomponents.destination.tripcost.calendar.TCECalendarSheet (TCECalendarSheetComponent.kt:117)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "tce_calendar_sheet_container");
            String toolbarTitle = data.getToolbarTitle();
            interfaceC3048aMo12172C.mo12271u(-578355844);
            int i16 = i15 & 896;
            boolean zMo12203Q = (i16 == 256 || ((i15 & 512) != 0 && interfaceC3048aMo12172C.mo12203Q(bottomSheetState))) | interfaceC3048aMo12172C.mo12203Q(coroutineScope) | interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(data);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: bz1.h
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C7273t.m30656v(coroutineScope, bottomSheetState, tracking, data);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C87004d.m273024e(new AbstractC7990d.f(toolbarTitle, (Function0) objMo12199O, null, null, null, null, false, C76975c.m241308e(282197846, true, new b(data, tCEMonth2, coroutineScope, bottomSheetState, tracking, onMonthSelected), interfaceC3048aMo12172C, 54), 124, null), modifierM15206a, bottomSheetState, false, false, false, null, interfaceC3048aMo12172C, i16 | 196656 | AbstractC7990d.f.f41048q | (C2738f2.f14586e << 6), 88);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: bz1.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C7273t.m30658x(data, tCEMonth, bottomSheetState, coroutineScope, onMonthSelected, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: v */
    public static final Unit m30656v(InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2, final InterfaceC74590v interfaceC74590v, final TCECalendarComponentData tCECalendarComponentData) {
        C5742b0.m26075s(interfaceC84103o0, c2738f2, new Function0() { // from class: bz1.j
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C7273t.m30657w(interfaceC74590v, tCECalendarComponentData);
            }
        });
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m30657w(InterfaceC74590v interfaceC74590v, TCECalendarComponentData tCECalendarComponentData) {
        C21008b.m61561g(interfaceC74590v, tCECalendarComponentData.getCloseAnalytics());
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m30658x(TCECalendarComponentData tCECalendarComponentData, TCEMonth tCEMonth, C2738f2 c2738f2, InterfaceC84103o0 interfaceC84103o0, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m30655u(tCECalendarComponentData, tCEMonth, c2738f2, interfaceC84103o0, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final void m30659y(@NotNull final TCECalendarContentData contentData, final TCEMonth tCEMonth, @NotNull final Function1<? super TCEMonth, Unit> onConfirm, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(contentData, "contentData");
        Intrinsics.checkNotNullParameter(onConfirm, "onConfirm");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-488189006);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(contentData) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(tCEMonth) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onConfirm) ? 256 : 128;
        }
        int i16 = i15;
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-488189006, i16, -1, "com.eg.shareduicomponents.destination.tripcost.calendar.TCECalendarSheetContent (TCECalendarSheetComponent.kt:152)");
            }
            interfaceC3048aMo12172C.mo12271u(-1084381565);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(tCEMonth, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            InterfaceC3070c.b bVarM12804g = InterfaceC3070c.INSTANCE.m12804g();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), bVarM12804g, interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion2);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            Modifier modifierM15206a = C3519q2.m15206a(companion2, "tce_calendar_month_title");
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            C18400a1.m45685a(C1998d1.m7352o(modifierM15206a, 0.0f, 0.0f, 0.0f, c18518c.m48128C5(interfaceC3048aMo12172C, i17), 7, null), new EGDSTypographyAttributes(contentData.getMonthPickerTitle(), null, true, null, null, 0, 58, null), AbstractC52077e.i.f208233b, interfaceC3048aMo12172C, (EGDSTypographyAttributes.f58720g << 3) | (AbstractC52077e.i.f208242k << 6), 0);
            Modifier modifierM7352o = C1998d1.m7352o(C3519q2.m15206a(companion2, "tce_calendar_month_PICKER"), 0.0f, 0.0f, 0.0f, c18518c.m48128C5(interfaceC3048aMo12172C, i17), 7, null);
            List<TCEMonth> listM30599b = contentData.m30599b();
            TCEMonth tCEMonthM30660z = m30660z(interfaceC53449i1);
            interfaceC3048aMo12172C.mo12271u(2075960161);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: bz1.g
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C7273t.m30629B(interfaceC53449i1, (TCEMonth) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            m30632E(modifierM7352o, listM30599b, tCEMonthM30660z, (Function1) objMo12199O2, interfaceC3048aMo12172C, 3072, 0);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            TCEButton actionButtonSection = contentData.getActionButtonSection();
            interfaceC3048aMo12172C.mo12271u(2075965242);
            if (actionButtonSection != null) {
                Modifier modifierM7573h = C2043r1.m7573h(C1998d1.m7350m(C3519q2.m15206a(companion2, "tce_calendar_action_button"), 0.0f, c18518c.m48128C5(interfaceC3048aMo12172C, i17), 1, null), 0.0f, 1, null);
                AbstractC82441k.Primary primary = new AbstractC82441k.Primary(EnumC82438h.f340254h);
                boolean z14 = m30660z(interfaceC53449i1) != null;
                interfaceC3048aMo12172C.mo12271u(25689615);
                boolean z15 = (i16 & 896) == 256;
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (z15 || objMo12199O3 == companion.m12453a()) {
                    objMo12199O3 = new Function0() { // from class: bz1.k
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C7273t.m30630C(onConfirm, interfaceC53449i1);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                C5776s.m26215r(modifierM7573h, primary, actionButtonSection, z14, (Function0) objMo12199O3, interfaceC3048aMo12172C, 48, 0);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: bz1.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C7273t.m30631D(contentData, tCEMonth, onConfirm, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: z */
    public static final TCEMonth m30660z(InterfaceC53449i1<TCEMonth> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }
}

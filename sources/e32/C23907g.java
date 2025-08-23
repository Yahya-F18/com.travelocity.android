package e32;

import android.content.res.Resources;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import ge.EgdsExpandoLinkFragment;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p714wr.FlightsCategorizedList;
import p714wr.FlightsCategorizedListSection;
import p714wr.FlightsExpandableCategorizedListSection;
import s72.C68042r;
import tz2.InterfaceC74590v;

/* compiled from: FlightsCategorizedList.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aC\u0010\n\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a7\u0010\r\u001a\u00020\t2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\f2\b\b\u0002\u0010\u0006\u001a\u00020\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0010²\u0006\u000e\u0010\u000f\u001a\u00020\u00078\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lwr/p4;", "data", "Landroidx/compose/ui/Modifier;", "modifier", "", "footNoteTopPadding", Element.JSON_PROPERTY_KEY, "", "indentCategorizedListItems", "", "e", "(Lwr/p4;Landroidx/compose/ui/Modifier;Ljava/lang/Integer;ILjava/lang/Boolean;Landroidx/compose/runtime/a;II)V", "Lwr/b7;", "g", "(Landroidx/compose/ui/Modifier;Lwr/b7;ILjava/lang/Boolean;Landroidx/compose/runtime/a;II)V", "isExpanded", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: e32.g */
/* loaded from: classes19.dex */
public final class C23907g {

    /* compiled from: FlightsCategorizedList.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: e32.g$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ FlightsCategorizedListSection f83895d;

        /* renamed from: e */
        public final /* synthetic */ Boolean f83896e;

        public a(FlightsCategorizedListSection flightsCategorizedListSection, Boolean bool) {
            this.f83895d = flightsCategorizedListSection;
            this.f83896e = bool;
        }

        /* renamed from: a */
        public final void m70321a(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1022630815, i14, -1, "com.eg.shareduicomponents.flights.common.categorizedList.FlightsCategorizedListExpandableSection.<anonymous> (FlightsCategorizedList.kt:92)");
            }
            C23917q.m70339r(this.f83895d, null, false, null, this.f83896e, interfaceC3048a, 0, 14);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m70321a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:108:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0175 A[LOOP:0: B:92:0x016f->B:94:0x0175, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01b0  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m70313e(@org.jetbrains.annotations.NotNull final p714wr.FlightsCategorizedList r16, androidx.compose.p019ui.Modifier r17, java.lang.Integer r18, int r19, java.lang.Boolean r20, androidx.compose.runtime.InterfaceC3048a r21, final int r22, final int r23) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 479
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: e32.C23907g.m70313e(wr.p4, androidx.compose.ui.Modifier, java.lang.Integer, int, java.lang.Boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: f */
    public static final Unit m70314f(FlightsCategorizedList flightsCategorizedList, Modifier modifier, Integer num, int i14, Boolean bool, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) throws Resources.NotFoundException {
        m70313e(flightsCategorizedList, modifier, num, i14, bool, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:93:? A[RETURN, SYNTHETIC] */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m70315g(androidx.compose.p019ui.Modifier r18, final p714wr.FlightsExpandableCategorizedListSection r19, int r20, java.lang.Boolean r21, androidx.compose.runtime.InterfaceC3048a r22, final int r23, final int r24) {
        /*
            Method dump skipped, instructions count: 421
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: e32.C23907g.m70315g(androidx.compose.ui.Modifier, wr.b7, int, java.lang.Boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: h */
    public static final Unit m70316h(InterfaceC74590v interfaceC74590v, EgdsExpandoLinkFragment egdsExpandoLinkFragment, InterfaceC53449i1 interfaceC53449i1, boolean z14) {
        if (m70318j(interfaceC53449i1)) {
            EgdsExpandoLinkFragment.CollapseAnalytics collapseAnalytics = egdsExpandoLinkFragment.getCollapseAnalytics();
            C68042r.m213549l(interfaceC74590v, collapseAnalytics != null ? collapseAnalytics.getClientSideAnalytics() : null);
        } else {
            EgdsExpandoLinkFragment.ExpandAnalytics expandAnalytics = egdsExpandoLinkFragment.getExpandAnalytics();
            C68042r.m213549l(interfaceC74590v, expandAnalytics != null ? expandAnalytics.getClientSideAnalytics() : null);
        }
        m70319k(interfaceC53449i1, !m70318j(interfaceC53449i1));
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m70317i(Modifier modifier, FlightsExpandableCategorizedListSection flightsExpandableCategorizedListSection, int i14, Boolean bool, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m70315g(modifier, flightsExpandableCategorizedListSection, i14, bool, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final boolean m70318j(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: k */
    public static final void m70319k(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: l */
    public static final Unit m70320l(EgdsExpandoLinkFragment egdsExpandoLinkFragment, InterfaceC53449i1 interfaceC53449i1, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String expandedAccessibilityText = m70318j(interfaceC53449i1) ? egdsExpandoLinkFragment.getExpandedAccessibilityText() : egdsExpandoLinkFragment.getCollapsedAccessibilityText();
        if (expandedAccessibilityText == null) {
            expandedAccessibilityText = "";
        }
        C77035t.m241632d0(semantics, expandedAccessibilityText);
        return Unit.f159932a;
    }
}

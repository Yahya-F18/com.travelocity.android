package x22;

import android.content.res.Resources;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3297c0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.constraintlayout.compose.C3660f;
import androidx.constraintlayout.compose.C3662g;
import androidx.constraintlayout.compose.C3673l0;
import androidx.constraintlayout.compose.C3679o0;
import androidx.constraintlayout.compose.ConstraintLayoutKt;
import androidx.constraintlayout.compose.ConstraintLayoutScope;
import androidx.constraintlayout.compose.InterfaceC3661f0;
import androidx.constraintlayout.compose.InterfaceC3681p0;
import androidx.constraintlayout.compose.InterfaceC3691y;
import as.EGDSPriceInfoSummaryFragment;
import as.FlightsSeatCellFragment;
import as.FlightsSeatInfoFragment;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18518c;
import java.util.ArrayList;
import java.util.Iterator;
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
import kotlin.collections.C41064g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import o22.C56863n;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.p482ws.WebSocketProtocol;
import okio.Segment;
import oq1.C58214b;
import org.jetbrains.annotations.NotNull;
import p415lq.ClientActionFragment;
import p415lq.FlightsActionButtonFragment;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import rz2.C66903q;
import s72.C68042r;
import sb3.EGDSCardAttributes;
import sb3.EGDSCardContent;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import w22.SelectedSeatState;
import xb3.EGDSButtonAttributes;
import z22.C86674o0;
import z22.SeatInfo;
import z22.SeatMapCell;

/* compiled from: SeatsJourneyFooterPreSelection.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aK\u0010\t\u001a\u00020\u00032\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\t\u0010\n\u001a=\u0010\u000b\u001a\u00020\u00032\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a!\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a!\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u0011\u0010\u0010¨\u0006\u0012"}, m122960d2 = {"Lw22/o1;", "selectedSeat", "Lkotlin/Function0;", "", "closeButtonClick", "selectedButtonClick", "unselectedButtonClick", "Landroidx/compose/ui/Modifier;", "modifier", "m", "(Lw22/o1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "o", "(Lw22/o1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "Lz22/i0;", "seatInfo", "g", "(Lz22/i0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "i", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: x22.h */
/* loaded from: classes19.dex */
public final class C81483h {

    /* compiled from: SeatsJourneyFooterPreSelection.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: x22.h$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ SeatInfo f336814d;

        /* renamed from: e */
        public final /* synthetic */ SelectedSeatState f336815e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f336816f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f336817g;

        /* renamed from: h */
        public final /* synthetic */ Function0<Unit> f336818h;

        /* renamed from: i */
        public final /* synthetic */ Function0<Unit> f336819i;

        /* compiled from: SeatsJourneyFooterPreSelection.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: x22.h$a$a, reason: collision with other inner class name */
        public static final class C90298a implements Function1<C3660f, Unit> {

            /* renamed from: d */
            public static final C90298a f336820d = new C90298a();

            /* renamed from: a */
            public final void m258033a(C3660f constrainAs) {
                Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
                InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
                InterfaceC3681p0.a.m15753a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
                m258033a(c3660f);
                return Unit.f159932a;
            }
        }

        /* compiled from: SeatsJourneyFooterPreSelection.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: x22.h$a$b */
        public static final class b implements Function1<C3660f, Unit> {

            /* renamed from: d */
            public static final b f336821d = new b();

            /* renamed from: a */
            public final void m258034a(C3660f constrainAs) {
                Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
                InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
                InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
                m258034a(c3660f);
                return Unit.f159932a;
            }
        }

        /* compiled from: SeatsJourneyFooterPreSelection.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: x22.h$a$c */
        public static final class c implements Function1<InterfaceC77038w, Unit> {

            /* renamed from: d */
            public final /* synthetic */ FlightsActionButtonFragment f336822d;

            public c(FlightsActionButtonFragment flightsActionButtonFragment) {
                this.f336822d = flightsActionButtonFragment;
            }

            /* renamed from: a */
            public final void m258035a(InterfaceC77038w semantics) {
                Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                String accessibility = this.f336822d.getAccessibility();
                if (accessibility == null) {
                    accessibility = "";
                }
                C77035t.m241632d0(semantics, accessibility);
                C77035t.m241591A(semantics, this.f336822d.getClientAction().getClientActionFragment().getAccessibility(), null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
                m258035a(interfaceC77038w);
                return Unit.f159932a;
            }
        }

        /* compiled from: SeatsJourneyFooterPreSelection.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: x22.h$a$d */
        public static final class d implements Function0<Unit> {

            /* renamed from: d */
            public final /* synthetic */ FlightsActionButtonFragment f336823d;

            /* renamed from: e */
            public final /* synthetic */ Function0<Unit> f336824e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC74590v f336825f;

            public d(FlightsActionButtonFragment flightsActionButtonFragment, Function0<Unit> function0, InterfaceC74590v interfaceC74590v) {
                this.f336823d = flightsActionButtonFragment;
                this.f336824e = function0;
                this.f336825f = interfaceC74590v;
            }

            /* renamed from: a */
            public final void m258036a() {
                List<ClientActionFragment.AnalyticsList> listM140951b = this.f336823d.getClientAction().getClientActionFragment().m140951b();
                InterfaceC74590v interfaceC74590v = this.f336825f;
                ArrayList arrayList = new ArrayList(C41064g.m123540y(listM140951b, 10));
                Iterator<T> it = listM140951b.iterator();
                while (it.hasNext()) {
                    C68042r.m213549l(interfaceC74590v, ((ClientActionFragment.AnalyticsList) it.next()).getClientSideAnalytics());
                    arrayList.add(Unit.f159932a);
                }
                this.f336824e.invoke();
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                m258036a();
                return Unit.f159932a;
            }
        }

        /* compiled from: SeatsJourneyFooterPreSelection.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: x22.h$a$e */
        public static final class e implements Function0<Unit> {

            /* renamed from: d */
            public final /* synthetic */ FlightsActionButtonFragment f336826d;

            /* renamed from: e */
            public final /* synthetic */ Function0<Unit> f336827e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC74590v f336828f;

            public e(FlightsActionButtonFragment flightsActionButtonFragment, Function0<Unit> function0, InterfaceC74590v interfaceC74590v) {
                this.f336826d = flightsActionButtonFragment;
                this.f336827e = function0;
                this.f336828f = interfaceC74590v;
            }

            /* renamed from: a */
            public final void m258037a() {
                List<ClientActionFragment.AnalyticsList> listM140951b = this.f336826d.getClientAction().getClientActionFragment().m140951b();
                InterfaceC74590v interfaceC74590v = this.f336828f;
                ArrayList arrayList = new ArrayList(C41064g.m123540y(listM140951b, 10));
                Iterator<T> it = listM140951b.iterator();
                while (it.hasNext()) {
                    C68042r.m213549l(interfaceC74590v, ((ClientActionFragment.AnalyticsList) it.next()).getClientSideAnalytics());
                    arrayList.add(Unit.f159932a);
                }
                this.f336827e.invoke();
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                m258037a();
                return Unit.f159932a;
            }
        }

        /* compiled from: SeatsJourneyFooterPreSelection.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: x22.h$a$f */
        public static final class f implements Function1<InterfaceC77038w, Unit> {

            /* renamed from: d */
            public final /* synthetic */ FlightsActionButtonFragment f336829d;

            public f(FlightsActionButtonFragment flightsActionButtonFragment) {
                this.f336829d = flightsActionButtonFragment;
            }

            /* renamed from: a */
            public final void m258038a(InterfaceC77038w semantics) {
                Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                String accessibility = this.f336829d.getAccessibility();
                if (accessibility == null) {
                    accessibility = "";
                }
                C77035t.m241632d0(semantics, accessibility);
                C77035t.m241591A(semantics, this.f336829d.getClientAction().getClientActionFragment().getAccessibility(), null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
                m258038a(interfaceC77038w);
                return Unit.f159932a;
            }
        }

        /* compiled from: SeatsJourneyFooterPreSelection.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: x22.h$a$g */
        public static final class g implements Function0<Unit> {

            /* renamed from: d */
            public final /* synthetic */ FlightsActionButtonFragment f336830d;

            /* renamed from: e */
            public final /* synthetic */ Function0<Unit> f336831e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC74590v f336832f;

            public g(FlightsActionButtonFragment flightsActionButtonFragment, Function0<Unit> function0, InterfaceC74590v interfaceC74590v) {
                this.f336830d = flightsActionButtonFragment;
                this.f336831e = function0;
                this.f336832f = interfaceC74590v;
            }

            /* renamed from: a */
            public final void m258039a() {
                List<ClientActionFragment.AnalyticsList> listM140951b = this.f336830d.getClientAction().getClientActionFragment().m140951b();
                InterfaceC74590v interfaceC74590v = this.f336832f;
                ArrayList arrayList = new ArrayList(C41064g.m123540y(listM140951b, 10));
                Iterator<T> it = listM140951b.iterator();
                while (it.hasNext()) {
                    C68042r.m213549l(interfaceC74590v, ((ClientActionFragment.AnalyticsList) it.next()).getClientSideAnalytics());
                    arrayList.add(Unit.f159932a);
                }
                this.f336831e.invoke();
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                m258039a();
                return Unit.f159932a;
            }
        }

        /* compiled from: SeatsJourneyFooterPreSelection.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: x22.h$a$h */
        public static final class h implements Function1<InterfaceC77038w, Unit> {

            /* renamed from: d */
            public final /* synthetic */ FlightsActionButtonFragment f336833d;

            public h(FlightsActionButtonFragment flightsActionButtonFragment) {
                this.f336833d = flightsActionButtonFragment;
            }

            /* renamed from: a */
            public final void m258040a(InterfaceC77038w semantics) {
                Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                String accessibility = this.f336833d.getAccessibility();
                if (accessibility == null) {
                    accessibility = "";
                }
                C77035t.m241632d0(semantics, accessibility);
                C77035t.m241591A(semantics, this.f336833d.getClientAction().getClientActionFragment().getAccessibility(), null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
                m258040a(interfaceC77038w);
                return Unit.f159932a;
            }
        }

        /* compiled from: SeatsJourneyFooterPreSelection.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: x22.h$a$i */
        public static final class i implements Function1<C3660f, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C3662g f336834d;

            /* renamed from: e */
            public final /* synthetic */ C3662g f336835e;

            public i(C3662g c3662g, C3662g c3662g2) {
                this.f336834d = c3662g;
                this.f336835e = c3662g2;
            }

            /* renamed from: a */
            public final void m258041a(C3660f constrainAs) {
                Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
                InterfaceC3661f0.a.m15662a(constrainAs.getTop(), this.f336834d.getBottom(), 0.0f, 0.0f, 6, null);
                InterfaceC3681p0.a.m15753a(constrainAs.getStart(), this.f336834d.getStart(), 0.0f, 0.0f, 6, null);
                InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), this.f336835e.getStart(), 0.0f, 0.0f, 6, null);
                constrainAs.m15655v(InterfaceC3691y.INSTANCE.m15785a());
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
                m258041a(c3660f);
                return Unit.f159932a;
            }
        }

        /* compiled from: SeatsJourneyFooterPreSelection.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: x22.h$a$j */
        public static final class j implements Function1<C3660f, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C3662g f336836d;

            public j(C3662g c3662g) {
                this.f336836d = c3662g;
            }

            /* renamed from: a */
            public final void m258042a(C3660f constrainAs) {
                Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
                InterfaceC3661f0.a.m15662a(constrainAs.getTop(), this.f336836d.getBottom(), 0.0f, 0.0f, 6, null);
                InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
                m258042a(c3660f);
                return Unit.f159932a;
            }
        }

        /* compiled from: ConstraintLayout.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: x22.h$a$k */
        public static final class k extends Lambda implements Function1<InterfaceC77038w, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C3673l0 f336837d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public k(C3673l0 c3673l0) {
                super(1);
                this.f336837d = c3673l0;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
                invoke2(interfaceC77038w);
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull InterfaceC77038w semantics) {
                Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                C3679o0.m15752a(semantics, this.f336837d);
            }
        }

        /* compiled from: ConstraintLayout.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: x22.h$a$l */
        public static final class l extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ int f336838d;

            /* renamed from: e */
            public final /* synthetic */ ConstraintLayoutScope f336839e;

            /* renamed from: f */
            public final /* synthetic */ Function0 f336840f;

            /* renamed from: g */
            public final /* synthetic */ SeatInfo f336841g;

            /* renamed from: h */
            public final /* synthetic */ SelectedSeatState f336842h;

            /* renamed from: i */
            public final /* synthetic */ InterfaceC74590v f336843i;

            /* renamed from: j */
            public final /* synthetic */ Function0 f336844j;

            /* renamed from: k */
            public final /* synthetic */ Function0 f336845k;

            /* renamed from: l */
            public final /* synthetic */ Function0 f336846l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public l(ConstraintLayoutScope constraintLayoutScope, int i14, Function0 function0, SeatInfo seatInfo, SelectedSeatState selectedSeatState, InterfaceC74590v interfaceC74590v, Function0 function02, Function0 function03, Function0 function04) {
                super(2);
                this.f336839e = constraintLayoutScope;
                this.f336840f = function0;
                this.f336841g = seatInfo;
                this.f336842h = selectedSeatState;
                this.f336843i = interfaceC74590v;
                this.f336844j = function02;
                this.f336845k = function03;
                this.f336846l = function04;
                this.f336838d = i14;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
                invoke(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            /* JADX WARN: Removed duplicated region for block: B:109:0x0366  */
            /* JADX WARN: Removed duplicated region for block: B:112:0x03a1  */
            /* JADX WARN: Removed duplicated region for block: B:115:0x03ad  */
            /* JADX WARN: Removed duplicated region for block: B:116:0x03b1  */
            /* JADX WARN: Removed duplicated region for block: B:121:0x03de  */
            /* JADX WARN: Removed duplicated region for block: B:125:0x0400  */
            /* JADX WARN: Removed duplicated region for block: B:128:0x0427  */
            /* JADX WARN: Removed duplicated region for block: B:130:? A[RETURN, SYNTHETIC] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void invoke(androidx.compose.runtime.InterfaceC3048a r35, int r36) throws android.content.res.Resources.NotFoundException {
                /*
                    Method dump skipped, instructions count: 1069
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: x22.C81483h.a.l.invoke(androidx.compose.runtime.a, int):void");
            }
        }

        public a(SeatInfo seatInfo, SelectedSeatState selectedSeatState, InterfaceC74590v interfaceC74590v, Function0<Unit> function0, Function0<Unit> function02, Function0<Unit> function03) {
            this.f336814d = seatInfo;
            this.f336815e = selectedSeatState;
            this.f336816f = interfaceC74590v;
            this.f336817g = function0;
            this.f336818h = function02;
            this.f336819i = function03;
        }

        /* renamed from: a */
        public final void m258032a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(766214369, i14, -1, "com.eg.shareduicomponents.flights.ancillary.seats.journeyfooter.SeatsJourneyFooterPreSelection.<anonymous> (SeatsJourneyFooterPreSelection.kt:58)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM7573h = C2043r1.m7573h(C1998d1.m7351n(companion, c18518c.m48144E5(interfaceC3048a, i15), c18518c.m48128C5(interfaceC3048a, i15), c18518c.m48128C5(interfaceC3048a, i15), c18518c.m48144E5(interfaceC3048a, i15)), 0.0f, 1, null);
            SeatInfo seatInfo = this.f336814d;
            SelectedSeatState selectedSeatState = this.f336815e;
            InterfaceC74590v interfaceC74590v = this.f336816f;
            Function0<Unit> function0 = this.f336817g;
            Function0<Unit> function02 = this.f336818h;
            Function0<Unit> function03 = this.f336819i;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7573h);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            Modifier modifierM7573h2 = C2043r1.m7573h(companion, 0.0f, 1, null);
            interfaceC3048a.mo12197N(-270267587);
            interfaceC3048a.mo12197N(-3687241);
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion3 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion3.m12453a()) {
                objMo12199O = new C3673l0();
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12221Z();
            C3673l0 c3673l0 = (C3673l0) objMo12199O;
            interfaceC3048a.mo12197N(-3687241);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (objMo12199O2 == companion3.m12453a()) {
                objMo12199O2 = new ConstraintLayoutScope();
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12221Z();
            ConstraintLayoutScope constraintLayoutScope = (ConstraintLayoutScope) objMo12199O2;
            interfaceC3048a.mo12197N(-3687241);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (objMo12199O3 == companion3.m12453a()) {
                objMo12199O3 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            interfaceC3048a.mo12221Z();
            Pair<InterfaceC3321k0, Function0<Unit>> pairM15574j = ConstraintLayoutKt.m15574j(257, constraintLayoutScope, (InterfaceC53449i1) objMo12199O3, c3673l0, interfaceC3048a, 4544);
            C3297c0.m13978a(C77028m.m241498f(modifierM7573h2, false, new k(c3673l0), 1, null), C76975c.m241305b(interfaceC3048a, -819894182, true, new l(constraintLayoutScope, 6, pairM15574j.m122968b(), seatInfo, selectedSeatState, interfaceC74590v, function0, function02, function03)), pairM15574j.m122967a(), interfaceC3048a, 48, 0);
            interfaceC3048a.mo12221Z();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m258032a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: SeatsJourneyFooterPreSelection.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: x22.h$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ SeatInfo f336847d;

        /* renamed from: e */
        public final /* synthetic */ SelectedSeatState f336848e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f336849f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f336850g;

        /* renamed from: h */
        public final /* synthetic */ Function0<Unit> f336851h;

        /* compiled from: SeatsJourneyFooterPreSelection.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: x22.h$b$a */
        public static final class a implements Function1<C3660f, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C3662g f336852d;

            public a(C3662g c3662g) {
                this.f336852d = c3662g;
            }

            /* renamed from: a */
            public final void m258044a(C3660f constrainAs) {
                Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
                InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
                InterfaceC3681p0.a.m15753a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
                InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), this.f336852d.getStart(), 0.0f, 0.0f, 6, null);
                constrainAs.m15655v(InterfaceC3691y.INSTANCE.m15785a());
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
                m258044a(c3660f);
                return Unit.f159932a;
            }
        }

        /* compiled from: SeatsJourneyFooterPreSelection.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: x22.h$b$b, reason: collision with other inner class name */
        public static final class C90299b implements Function0<Unit> {

            /* renamed from: d */
            public final /* synthetic */ FlightsActionButtonFragment f336853d;

            /* renamed from: e */
            public final /* synthetic */ Function0<Unit> f336854e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC74590v f336855f;

            public C90299b(FlightsActionButtonFragment flightsActionButtonFragment, Function0<Unit> function0, InterfaceC74590v interfaceC74590v) {
                this.f336853d = flightsActionButtonFragment;
                this.f336854e = function0;
                this.f336855f = interfaceC74590v;
            }

            /* renamed from: a */
            public final void m258045a() {
                List<ClientActionFragment.AnalyticsList> listM140951b = this.f336853d.getClientAction().getClientActionFragment().m140951b();
                InterfaceC74590v interfaceC74590v = this.f336855f;
                ArrayList arrayList = new ArrayList(C41064g.m123540y(listM140951b, 10));
                Iterator<T> it = listM140951b.iterator();
                while (it.hasNext()) {
                    C68042r.m213549l(interfaceC74590v, ((ClientActionFragment.AnalyticsList) it.next()).getClientSideAnalytics());
                    arrayList.add(Unit.f159932a);
                }
                this.f336854e.invoke();
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                m258045a();
                return Unit.f159932a;
            }
        }

        /* compiled from: SeatsJourneyFooterPreSelection.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: x22.h$b$c */
        public static final class c implements Function1<InterfaceC77038w, Unit> {

            /* renamed from: d */
            public final /* synthetic */ FlightsActionButtonFragment f336856d;

            public c(FlightsActionButtonFragment flightsActionButtonFragment) {
                this.f336856d = flightsActionButtonFragment;
            }

            /* renamed from: a */
            public final void m258046a(InterfaceC77038w semantics) {
                Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                String accessibility = this.f336856d.getAccessibility();
                if (accessibility == null) {
                    accessibility = "";
                }
                C77035t.m241632d0(semantics, accessibility);
                C77035t.m241591A(semantics, this.f336856d.getClientAction().getClientActionFragment().getAccessibility(), null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
                m258046a(interfaceC77038w);
                return Unit.f159932a;
            }
        }

        /* compiled from: SeatsJourneyFooterPreSelection.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: x22.h$b$d */
        public static final class d implements Function0<Unit> {

            /* renamed from: d */
            public final /* synthetic */ FlightsActionButtonFragment f336857d;

            /* renamed from: e */
            public final /* synthetic */ Function0<Unit> f336858e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC74590v f336859f;

            public d(FlightsActionButtonFragment flightsActionButtonFragment, Function0<Unit> function0, InterfaceC74590v interfaceC74590v) {
                this.f336857d = flightsActionButtonFragment;
                this.f336858e = function0;
                this.f336859f = interfaceC74590v;
            }

            /* renamed from: a */
            public final void m258047a() {
                List<ClientActionFragment.AnalyticsList> listM140951b = this.f336857d.getClientAction().getClientActionFragment().m140951b();
                InterfaceC74590v interfaceC74590v = this.f336859f;
                ArrayList arrayList = new ArrayList(C41064g.m123540y(listM140951b, 10));
                Iterator<T> it = listM140951b.iterator();
                while (it.hasNext()) {
                    C68042r.m213549l(interfaceC74590v, ((ClientActionFragment.AnalyticsList) it.next()).getClientSideAnalytics());
                    arrayList.add(Unit.f159932a);
                }
                this.f336858e.invoke();
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                m258047a();
                return Unit.f159932a;
            }
        }

        /* compiled from: SeatsJourneyFooterPreSelection.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: x22.h$b$e */
        public static final class e implements Function1<InterfaceC77038w, Unit> {

            /* renamed from: d */
            public final /* synthetic */ FlightsActionButtonFragment f336860d;

            public e(FlightsActionButtonFragment flightsActionButtonFragment) {
                this.f336860d = flightsActionButtonFragment;
            }

            /* renamed from: a */
            public final void m258048a(InterfaceC77038w semantics) {
                Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                String accessibility = this.f336860d.getAccessibility();
                if (accessibility == null) {
                    accessibility = "";
                }
                C77035t.m241632d0(semantics, accessibility);
                C77035t.m241591A(semantics, this.f336860d.getClientAction().getClientActionFragment().getAccessibility(), null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
                m258048a(interfaceC77038w);
                return Unit.f159932a;
            }
        }

        /* compiled from: SeatsJourneyFooterPreSelection.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: x22.h$b$f */
        public static final class f implements Function1<C3660f, Unit> {

            /* renamed from: d */
            public static final f f336861d = new f();

            /* renamed from: a */
            public final void m258049a(C3660f constrainAs) {
                Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
                InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
                InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
                m258049a(c3660f);
                return Unit.f159932a;
            }
        }

        /* compiled from: ConstraintLayout.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: x22.h$b$g */
        public static final class g extends Lambda implements Function1<InterfaceC77038w, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C3673l0 f336862d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public g(C3673l0 c3673l0) {
                super(1);
                this.f336862d = c3673l0;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
                invoke2(interfaceC77038w);
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull InterfaceC77038w semantics) {
                Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                C3679o0.m15752a(semantics, this.f336862d);
            }
        }

        /* compiled from: ConstraintLayout.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: x22.h$b$h */
        public static final class h extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ int f336863d;

            /* renamed from: e */
            public final /* synthetic */ ConstraintLayoutScope f336864e;

            /* renamed from: f */
            public final /* synthetic */ Function0 f336865f;

            /* renamed from: g */
            public final /* synthetic */ SeatInfo f336866g;

            /* renamed from: h */
            public final /* synthetic */ SelectedSeatState f336867h;

            /* renamed from: i */
            public final /* synthetic */ InterfaceC74590v f336868i;

            /* renamed from: j */
            public final /* synthetic */ Function0 f336869j;

            /* renamed from: k */
            public final /* synthetic */ Function0 f336870k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public h(ConstraintLayoutScope constraintLayoutScope, int i14, Function0 function0, SeatInfo seatInfo, SelectedSeatState selectedSeatState, InterfaceC74590v interfaceC74590v, Function0 function02, Function0 function03) {
                super(2);
                this.f336864e = constraintLayoutScope;
                this.f336865f = function0;
                this.f336866g = seatInfo;
                this.f336867h = selectedSeatState;
                this.f336868i = interfaceC74590v;
                this.f336869j = function02;
                this.f336870k = function03;
                this.f336863d = i14;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                FlightsSeatInfoFragment.SelectSeat selectSeatButton;
                FlightsSeatInfoFragment.UnselectSeat unSelectSeatButton;
                if (((i14 & 11) ^ 2) == 0 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                int helpersHashCode = this.f336864e.getHelpersHashCode();
                this.f336864e.mo15579m();
                ConstraintLayoutScope constraintLayoutScope = this.f336864e;
                interfaceC3048a.mo12271u(539829268);
                ConstraintLayoutScope.C3648a c3648aM15582q = constraintLayoutScope.m15582q();
                C3662g c3662gM15583a = c3648aM15582q.m15583a();
                C3662g c3662gM15584b = c3648aM15582q.m15584b();
                interfaceC3048a.mo12271u(-259682839);
                SeatInfo seatInfo = this.f336866g;
                if (seatInfo != null) {
                    Modifier.Companion companion = Modifier.INSTANCE;
                    interfaceC3048a.mo12271u(-1412952224);
                    boolean zMo12268t = interfaceC3048a.mo12268t(c3662gM15584b);
                    Object objMo12199O = interfaceC3048a.mo12199O();
                    if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new a(c3662gM15584b);
                        interfaceC3048a.mo12187I(objMo12199O);
                    }
                    interfaceC3048a.mo12262r();
                    C81483h.m258024i(seatInfo, constraintLayoutScope.m15580o(companion, c3662gM15583a, (Function1) objMo12199O), interfaceC3048a, 0, 0);
                }
                interfaceC3048a.mo12262r();
                Modifier.Companion companion2 = Modifier.INSTANCE;
                interfaceC3048a.mo12271u(-259661302);
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                InterfaceC3048a.Companion companion3 = InterfaceC3048a.INSTANCE;
                if (objMo12199O2 == companion3.m12453a()) {
                    objMo12199O2 = f.f336861d;
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                interfaceC3048a.mo12262r();
                Modifier modifierM7352o = C1998d1.m7352o(constraintLayoutScope.m15580o(companion2, c3662gM15584b, (Function1) objMo12199O2), 0.0f, C18518c.f60317a.m48112A5(interfaceC3048a, C18518c.f60318b), 0.0f, 0.0f, 13, null);
                SelectedSeatState selectedSeatState = this.f336867h;
                if (selectedSeatState == null || !selectedSeatState.getConfirmed()) {
                    interfaceC3048a.mo12271u(542806445);
                    SeatInfo seatInfo2 = this.f336866g;
                    FlightsActionButtonFragment flightsActionButtonFragment = (seatInfo2 == null || (selectSeatButton = seatInfo2.getSelectSeatButton()) == null) ? null : selectSeatButton.getFlightsActionButtonFragment();
                    if (flightsActionButtonFragment != null) {
                        EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(C56863n.m177315x(flightsActionButtonFragment.getFlightsButtonStyle()), null, flightsActionButtonFragment.getPrimary(), false, !flightsActionButtonFragment.getDisabled(), false, null, 106, null);
                        interfaceC3048a.mo12271u(-1412842359);
                        boolean zMo12203Q = interfaceC3048a.mo12203Q(flightsActionButtonFragment) | interfaceC3048a.mo12203Q(this.f336868i) | interfaceC3048a.mo12268t(this.f336870k);
                        Object objMo12199O3 = interfaceC3048a.mo12199O();
                        if (zMo12203Q || objMo12199O3 == companion3.m12453a()) {
                            objMo12199O3 = new d(flightsActionButtonFragment, this.f336870k, this.f336868i);
                            interfaceC3048a.mo12187I(objMo12199O3);
                        }
                        Function0 function0 = (Function0) objMo12199O3;
                        interfaceC3048a.mo12262r();
                        Modifier modifierM15206a = C3519q2.m15206a(modifierM7352o, "Select Seat Button");
                        interfaceC3048a.mo12271u(-1412816917);
                        boolean zMo12203Q2 = interfaceC3048a.mo12203Q(flightsActionButtonFragment);
                        Object objMo12199O4 = interfaceC3048a.mo12199O();
                        if (zMo12203Q2 || objMo12199O4 == companion3.m12453a()) {
                            objMo12199O4 = new e(flightsActionButtonFragment);
                            interfaceC3048a.mo12187I(objMo12199O4);
                        }
                        interfaceC3048a.mo12262r();
                        EGDSButtonKt.m45617f(eGDSButtonAttributes, function0, C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O4, 1, null), null, interfaceC3048a, 0, 8);
                        Unit unit = Unit.f159932a;
                    }
                    interfaceC3048a.mo12262r();
                } else {
                    interfaceC3048a.mo12271u(540784935);
                    SeatInfo seatInfo3 = this.f336866g;
                    FlightsActionButtonFragment flightsActionButtonFragment2 = (seatInfo3 == null || (unSelectSeatButton = seatInfo3.getUnSelectSeatButton()) == null) ? null : unSelectSeatButton.getFlightsActionButtonFragment();
                    if (flightsActionButtonFragment2 != null) {
                        EGDSButtonAttributes eGDSButtonAttributes2 = new EGDSButtonAttributes(C56863n.m177315x(flightsActionButtonFragment2.getFlightsButtonStyle()), null, flightsActionButtonFragment2.getPrimary(), false, !flightsActionButtonFragment2.getDisabled(), false, null, 106, null);
                        interfaceC3048a.mo12271u(-1412907509);
                        boolean zMo12203Q3 = interfaceC3048a.mo12203Q(flightsActionButtonFragment2) | interfaceC3048a.mo12203Q(this.f336868i) | interfaceC3048a.mo12268t(this.f336869j);
                        Object objMo12199O5 = interfaceC3048a.mo12199O();
                        if (zMo12203Q3 || objMo12199O5 == companion3.m12453a()) {
                            objMo12199O5 = new C90299b(flightsActionButtonFragment2, this.f336869j, this.f336868i);
                            interfaceC3048a.mo12187I(objMo12199O5);
                        }
                        Function0 function02 = (Function0) objMo12199O5;
                        interfaceC3048a.mo12262r();
                        Modifier modifierM15206a2 = C3519q2.m15206a(modifierM7352o, "Un-Select Seat Button");
                        interfaceC3048a.mo12271u(-1412881941);
                        boolean zMo12203Q4 = interfaceC3048a.mo12203Q(flightsActionButtonFragment2);
                        Object objMo12199O6 = interfaceC3048a.mo12199O();
                        if (zMo12203Q4 || objMo12199O6 == companion3.m12453a()) {
                            objMo12199O6 = new c(flightsActionButtonFragment2);
                            interfaceC3048a.mo12187I(objMo12199O6);
                        }
                        interfaceC3048a.mo12262r();
                        EGDSButtonKt.m45617f(eGDSButtonAttributes2, function02, C77028m.m241498f(modifierM15206a2, false, (Function1) objMo12199O6, 1, null), null, interfaceC3048a, 0, 8);
                        Unit unit2 = Unit.f159932a;
                    }
                    interfaceC3048a.mo12262r();
                }
                interfaceC3048a.mo12262r();
                if (this.f336864e.getHelpersHashCode() != helpersHashCode) {
                    this.f336865f.invoke();
                }
            }
        }

        public b(SeatInfo seatInfo, SelectedSeatState selectedSeatState, InterfaceC74590v interfaceC74590v, Function0<Unit> function0, Function0<Unit> function02) {
            this.f336847d = seatInfo;
            this.f336848e = selectedSeatState;
            this.f336849f = interfaceC74590v;
            this.f336850g = function0;
            this.f336851h = function02;
        }

        /* renamed from: a */
        public final void m258043a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(413744306, i14, -1, "com.eg.shareduicomponents.flights.ancillary.seats.journeyfooter.SeatsJourneyFooterPreSelectionUpdated.<anonymous> (SeatsJourneyFooterPreSelection.kt:230)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM7573h = C2043r1.m7573h(C1998d1.m7351n(companion, c18518c.m48144E5(interfaceC3048a, i15), c18518c.m48128C5(interfaceC3048a, i15), c18518c.m48128C5(interfaceC3048a, i15), c18518c.m48144E5(interfaceC3048a, i15)), 0.0f, 1, null);
            SeatInfo seatInfo = this.f336847d;
            SelectedSeatState selectedSeatState = this.f336848e;
            InterfaceC74590v interfaceC74590v = this.f336849f;
            Function0<Unit> function0 = this.f336850g;
            Function0<Unit> function02 = this.f336851h;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7573h);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            Modifier modifierM7573h2 = C2043r1.m7573h(companion, 0.0f, 1, null);
            interfaceC3048a.mo12197N(-270267587);
            interfaceC3048a.mo12197N(-3687241);
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion3 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion3.m12453a()) {
                objMo12199O = new C3673l0();
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12221Z();
            C3673l0 c3673l0 = (C3673l0) objMo12199O;
            interfaceC3048a.mo12197N(-3687241);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (objMo12199O2 == companion3.m12453a()) {
                objMo12199O2 = new ConstraintLayoutScope();
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12221Z();
            ConstraintLayoutScope constraintLayoutScope = (ConstraintLayoutScope) objMo12199O2;
            interfaceC3048a.mo12197N(-3687241);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (objMo12199O3 == companion3.m12453a()) {
                objMo12199O3 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            interfaceC3048a.mo12221Z();
            Pair<InterfaceC3321k0, Function0<Unit>> pairM15574j = ConstraintLayoutKt.m15574j(257, constraintLayoutScope, (InterfaceC53449i1) objMo12199O3, c3673l0, interfaceC3048a, 4544);
            C3297c0.m13978a(C77028m.m241498f(modifierM7573h2, false, new g(c3673l0), 1, null), C76975c.m241305b(interfaceC3048a, -819894182, true, new h(constraintLayoutScope, 6, pairM15574j.m122968b(), seatInfo, selectedSeatState, interfaceC74590v, function0, function02)), pairM15574j.m122967a(), interfaceC3048a, 48, 0);
            interfaceC3048a.mo12221Z();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m258043a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: g */
    public static final void m258022g(@NotNull final SeatInfo seatInfo, final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14, final int i15) throws Resources.NotFoundException {
        int i16;
        Intrinsics.checkNotNullParameter(seatInfo, "seatInfo");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(305816513);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(seatInfo) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            Modifier modifier2 = modifier;
            if (C3049b.m12463J()) {
                C3049b.m12472S(305816513, i16, -1, "com.eg.shareduicomponents.flights.ancillary.seats.journeyfooter.FooterAmenityList (SeatsJourneyFooterPreSelection.kt:334)");
            }
            FlightsSeatInfoFragment.Amenities amenities = seatInfo.getAmenities();
            if (amenities != null) {
                C58214b.m182112b(C1998d1.m7352o(modifier2, 0.0f, 0.0f, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 11, null), C81476a.m258013a(amenities), interfaceC3048aMo12172C, 0, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier = modifier2;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: x22.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C81483h.m258023h(seatInfo, modifier, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m258023h(SeatInfo seatInfo, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m258022g(seatInfo, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:92:? A[RETURN, SYNTHETIC] */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m258024i(@org.jetbrains.annotations.NotNull final z22.SeatInfo r23, androidx.compose.p019ui.Modifier r24, androidx.compose.runtime.InterfaceC3048a r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 526
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: x22.C81483h.m258024i(z22.i0, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: j */
    public static final Unit m258025j(SeatInfo seatInfo, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m258024i(seatInfo, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m258026k(EGDSPriceInfoSummaryFragment eGDSPriceInfoSummaryFragment, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, eGDSPriceInfoSummaryFragment.getAccessibilityInfo());
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m258027l(EGDSPriceInfoSummaryFragment eGDSPriceInfoSummaryFragment, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, eGDSPriceInfoSummaryFragment.getAccessibilityInfo());
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final void m258028m(final SelectedSeatState selectedSeatState, @NotNull final Function0<Unit> closeButtonClick, @NotNull final Function0<Unit> selectedButtonClick, @NotNull final Function0<Unit> unselectedButtonClick, @NotNull final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        FlightsSeatCellFragment selectedSeatInfo;
        SeatMapCell seatMapCellM272093q;
        Intrinsics.checkNotNullParameter(closeButtonClick, "closeButtonClick");
        Intrinsics.checkNotNullParameter(selectedButtonClick, "selectedButtonClick");
        Intrinsics.checkNotNullParameter(unselectedButtonClick, "unselectedButtonClick");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1165544355);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(selectedSeatState) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(closeButtonClick) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(selectedButtonClick) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(unselectedButtonClick) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1165544355, i15, -1, "com.eg.shareduicomponents.flights.ancillary.seats.journeyfooter.SeatsJourneyFooterPreSelection (SeatsJourneyFooterPreSelection.kt:50)");
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18436j.m46018h(new EGDSCardAttributes(new EGDSCardContent(false, null, C76975c.m241308e(766214369, true, new a((selectedSeatState == null || (selectedSeatInfo = selectedSeatState.getSelectedSeatInfo()) == null || (seatMapCellM272093q = C86674o0.m272093q(selectedSeatInfo)) == null) ? null : seatMapCellM272093q.getInfo(), selectedSeatState, ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking(), closeButtonClick, unselectedButtonClick, selectedButtonClick), interfaceC3048aMo12172C, 54), 2, null), null, null, null, null, false, false, WebSocketProtocol.PAYLOAD_SHORT, null), C2043r1.m7573h(modifier, 0.0f, 1, null), null, interfaceC3048a2, EGDSCardAttributes.f272704i, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: x22.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C81483h.m258029n(selectedSeatState, closeButtonClick, selectedButtonClick, unselectedButtonClick, modifier, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: n */
    public static final Unit m258029n(SelectedSeatState selectedSeatState, Function0 function0, Function0 function02, Function0 function03, Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m258028m(selectedSeatState, function0, function02, function03, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final void m258030o(final SelectedSeatState selectedSeatState, @NotNull final Function0<Unit> selectedButtonClick, @NotNull final Function0<Unit> unselectedButtonClick, @NotNull final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        FlightsSeatCellFragment selectedSeatInfo;
        SeatMapCell seatMapCellM272093q;
        Intrinsics.checkNotNullParameter(selectedButtonClick, "selectedButtonClick");
        Intrinsics.checkNotNullParameter(unselectedButtonClick, "unselectedButtonClick");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(48929462);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(selectedSeatState) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(selectedButtonClick) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(unselectedButtonClick) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(48929462, i15, -1, "com.eg.shareduicomponents.flights.ancillary.seats.journeyfooter.SeatsJourneyFooterPreSelectionUpdated (SeatsJourneyFooterPreSelection.kt:222)");
            }
            C18436j.m46018h(new EGDSCardAttributes(new EGDSCardContent(false, null, C76975c.m241308e(413744306, true, new b((selectedSeatState == null || (selectedSeatInfo = selectedSeatState.getSelectedSeatInfo()) == null || (seatMapCellM272093q = C86674o0.m272093q(selectedSeatInfo)) == null) ? null : seatMapCellM272093q.getInfo(), selectedSeatState, ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking(), unselectedButtonClick, selectedButtonClick), interfaceC3048aMo12172C, 54), 2, null), null, null, null, null, false, false, WebSocketProtocol.PAYLOAD_SHORT, null), C2043r1.m7573h(modifier, 0.0f, 1, null), null, interfaceC3048aMo12172C, EGDSCardAttributes.f272704i, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: x22.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C81483h.m258031p(selectedSeatState, selectedButtonClick, unselectedButtonClick, modifier, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: p */
    public static final Unit m258031p(SelectedSeatState selectedSeatState, Function0 function0, Function0 function02, Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m258030o(selectedSeatState, function0, function02, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}

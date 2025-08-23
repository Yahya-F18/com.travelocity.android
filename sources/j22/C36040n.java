package j22;

import a03.InterfaceC0078e;
import android.content.res.Resources;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.material.C2733e2;
import androidx.compose.material.C2738f2;
import androidx.compose.material.EnumC2743g2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.p019ui.window.AndroidDialog_androidKt;
import androidx.compose.p019ui.window.C3632f;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import cd3.AbstractC7990d;
import cd3.EnumC7989c;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expediagroup.egds.components.core.composables.C18422e0;
import com.expediagroup.egds.components.core.composables.C18432h;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import com.p063eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.AbstractC9070a;
import com.p063eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.C9098x;
import du3.C23268a;
import ge.EgdsSpannableList;
import ge.EgdsSpannableText;
import j22.C36040n;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.UiBanner;
import kotlin.BottomSheetDialogData;
import kotlin.C20490o;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md3.AbstractC52073a;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p699wb.FlightDelayBenefitClaimOneKeyCashMutation;
import p699wb.FlightDelayBenefitPageQuery;
import qr1.C62963h;
import re.LoyaltyButton;
import rz2.C66892f0;
import rz2.C66903q;
import sb3.AbstractC68185j;
import tz2.InterfaceC74589u;
import uz2.AbstractC76863d;
import uz2.EGError;
import wb3.EnumC79141d;
import xv3.InterfaceC84103o0;
import za3.C87004d;
import za3.C87005e;

/* compiled from: FlightDelayBenefitRedeemOneKeyCash.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aK\u0010\n\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\b0\u0007H\u0001¢\u0006\u0004\b\n\u0010\u000b\u001a3\u0010\u0010\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H\u0003¢\u0006\u0004\b\u0010\u0010\u0011\u001aI\u0010\u0018\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u00122\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\b0\u00142\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\b0\u00142\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\b0\u0014H\u0007¢\u0006\u0004\b\u0018\u0010\u0019\u001aC\u0010\u001f\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001a2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\b0\u00142\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\b0\u0014H\u0001¢\u0006\u0004\b\u001f\u0010 \u001aC\u0010!\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001a2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\b0\u00142\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\b0\u0014H\u0003¢\u0006\u0004\b!\u0010 \u001a%\u0010#\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\"2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\b0\u0014H\u0001¢\u0006\u0004\b#\u0010$\u001a%\u0010%\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\"2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\b0\u0014H\u0001¢\u0006\u0004\b%\u0010$¨\u0006&²\u0006\u000e\u0010\u0013\u001a\u00020\u00128\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lwb/h0$w;", "data", "", "flightRegistrationId", "orderId", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function1;", "", "openLink", "y", "(Lwb/h0$w;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lre/a00;", "button", "Lwb/h0$x;", "redeemSheet", "q", "(Lre/a00;Lwb/h0$x;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "Lj22/s0;", "uiState", "Lkotlin/Function0;", "dismissRedeemSheet", "dismissSuccessSheet", "redeemOKC", "D", "(Lwb/h0$x;Lj22/s0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "", "withError", "withLoading", "onDismiss", "onRedeem", "m", "(Lwb/h0$x;ZZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "B", "Lwb/h0$z;", "o", "(Lwb/h0$z;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "F", "loyalty_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: j22.n */
/* loaded from: classes19.dex */
public final class C36040n {

    /* compiled from: FlightDelayBenefitRedeemOneKeyCash.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: j22.n$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function0<Unit> f138078d;

        /* renamed from: e */
        public final /* synthetic */ C2738f2 f138079e;

        /* renamed from: f */
        public final /* synthetic */ FlightDelayBenefitPageQuery.Sheet f138080f;

        /* renamed from: g */
        public final /* synthetic */ boolean f138081g;

        /* renamed from: h */
        public final /* synthetic */ boolean f138082h;

        /* renamed from: i */
        public final /* synthetic */ Function0<Unit> f138083i;

        /* compiled from: FlightDelayBenefitRedeemOneKeyCash.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: j22.n$a$a, reason: collision with other inner class name */
        public static final class C89827a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C2738f2 f138084d;

            /* renamed from: e */
            public final /* synthetic */ FlightDelayBenefitPageQuery.Sheet f138085e;

            /* renamed from: f */
            public final /* synthetic */ boolean f138086f;

            /* renamed from: g */
            public final /* synthetic */ boolean f138087g;

            /* renamed from: h */
            public final /* synthetic */ Function0<Unit> f138088h;

            /* renamed from: i */
            public final /* synthetic */ Function0<Unit> f138089i;

            /* compiled from: FlightDelayBenefitRedeemOneKeyCash.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            /* renamed from: j22.n$a$a$a, reason: collision with other inner class name */
            public static final class C89828a implements Function2<InterfaceC3048a, Integer, Unit> {

                /* renamed from: d */
                public final /* synthetic */ FlightDelayBenefitPageQuery.Sheet f138090d;

                /* renamed from: e */
                public final /* synthetic */ boolean f138091e;

                /* renamed from: f */
                public final /* synthetic */ boolean f138092f;

                /* renamed from: g */
                public final /* synthetic */ Function0<Unit> f138093g;

                /* renamed from: h */
                public final /* synthetic */ Function0<Unit> f138094h;

                public C89828a(FlightDelayBenefitPageQuery.Sheet sheet, boolean z14, boolean z15, Function0<Unit> function0, Function0<Unit> function02) {
                    this.f138090d = sheet;
                    this.f138091e = z14;
                    this.f138092f = z15;
                    this.f138093g = function0;
                    this.f138094h = function02;
                }

                /* renamed from: a */
                public final void m107832a(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
                    if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                        interfaceC3048a.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(-1139329063, i14, -1, "com.eg.shareduicomponents.fdb.FDBRedeemSheet.<anonymous>.<anonymous>.<anonymous> (FlightDelayBenefitRedeemOneKeyCash.kt:219)");
                    }
                    C36040n.m107795B(this.f138090d, this.f138091e, this.f138092f, this.f138093g, this.f138094h, interfaceC3048a, 0);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
                    m107832a(interfaceC3048a, num.intValue());
                    return Unit.f159932a;
                }
            }

            public C89827a(C2738f2 c2738f2, FlightDelayBenefitPageQuery.Sheet sheet, boolean z14, boolean z15, Function0<Unit> function0, Function0<Unit> function02) {
                this.f138084d = c2738f2;
                this.f138085e = sheet;
                this.f138086f = z14;
                this.f138087g = z15;
                this.f138088h = function0;
                this.f138089i = function02;
            }

            /* renamed from: a */
            public final void m107831a(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1123476207, i14, -1, "com.eg.shareduicomponents.fdb.FDBRedeemSheet.<anonymous>.<anonymous> (FlightDelayBenefitRedeemOneKeyCash.kt:216)");
                }
                C87004d.m273024e(new AbstractC7990d.c(true, C76975c.m241308e(-1139329063, true, new C89828a(this.f138085e, this.f138086f, this.f138087g, this.f138088h, this.f138089i), interfaceC3048a, 54)), C3519q2.m15206a(Modifier.INSTANCE, "FDB_Claim_OCK_Sheet"), this.f138084d, true, false, false, null, interfaceC3048a, AbstractC7990d.c.f41033d | 27696 | (C2738f2.f14586e << 6), 96);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m107831a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        public a(Function0<Unit> function0, C2738f2 c2738f2, FlightDelayBenefitPageQuery.Sheet sheet, boolean z14, boolean z15, Function0<Unit> function02) {
            this.f138078d = function0;
            this.f138079e = c2738f2;
            this.f138080f = sheet;
            this.f138081g = z14;
            this.f138082h = z15;
            this.f138083i = function02;
        }

        /* renamed from: a */
        public final void m107830a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(864454885, i14, -1, "com.eg.shareduicomponents.fdb.FDBRedeemSheet.<anonymous> (FlightDelayBenefitRedeemOneKeyCash.kt:212)");
            }
            Function0<Unit> function0 = this.f138078d;
            C20490o.m59771e(new BottomSheetDialogData(function0, C76975c.m241308e(1123476207, true, new C89827a(this.f138079e, this.f138080f, this.f138081g, this.f138082h, function0, this.f138083i), interfaceC3048a, 54), 0, 4, null), interfaceC3048a, BottomSheetDialogData.f70302d);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m107830a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: FlightDelayBenefitRedeemOneKeyCash.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: j22.n$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ FlightDelayBenefitPageQuery.SuccessSheet f138095d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f138096e;

        public b(FlightDelayBenefitPageQuery.SuccessSheet successSheet, Function0<Unit> function0) {
            this.f138095d = successSheet;
            this.f138096e = function0;
        }

        /* renamed from: a */
        public final void m107833a(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-141745028, i14, -1, "com.eg.shareduicomponents.fdb.FDBSuccessSheet.<anonymous> (FlightDelayBenefitRedeemOneKeyCash.kt:311)");
            }
            C36040n.m107799F(this.f138095d, this.f138096e, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m107833a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: FlightDelayBenefitRedeemOneKeyCash.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.fdb.FlightDelayBenefitRedeemOneKeyCashKt$RedeemOneKeyCashButton$1$1", m123675f = "FlightDelayBenefitRedeemOneKeyCash.kt", m123676l = {OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_NEW_GROUP_ADDED}, m123677m = "invokeSuspend")
    /* renamed from: j22.n$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f138097d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0078e<FlightDelayBenefitClaimOneKeyCashMutation.Data> f138098e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74589u f138099f;

        /* renamed from: g */
        public final /* synthetic */ String f138100g;

        /* renamed from: h */
        public final /* synthetic */ String f138101h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC53449i1<RedeemSheetUiState> f138102i;

        /* compiled from: FlightDelayBenefitRedeemOneKeyCash.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: j22.n$c$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC74589u f138103d;

            /* renamed from: e */
            public final /* synthetic */ String f138104e;

            /* renamed from: f */
            public final /* synthetic */ String f138105f;

            /* renamed from: g */
            public final /* synthetic */ InterfaceC53449i1<RedeemSheetUiState> f138106g;

            public a(InterfaceC74589u interfaceC74589u, String str, String str2, InterfaceC53449i1<RedeemSheetUiState> interfaceC53449i1) {
                this.f138103d = interfaceC74589u;
                this.f138104e = str;
                this.f138105f = str2;
                this.f138106g = interfaceC53449i1;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC76863d<FlightDelayBenefitClaimOneKeyCashMutation.Data> abstractC76863d, Continuation<? super Unit> continuation) {
                RedeemSheetUiState redeemSheetUiStateM107856b;
                FlightDelayBenefitClaimOneKeyCashMutation.FlightDelayBenefitClaimOneKeyCash flightDelayBenefitClaimOneKeyCash;
                ArrayList arrayList;
                if (abstractC76863d instanceof AbstractC76863d.Error) {
                    InterfaceC53449i1<RedeemSheetUiState> interfaceC53449i1 = this.f138106g;
                    C36040n.m107827x(interfaceC53449i1, RedeemSheetUiState.m107856b(C36040n.m107826w(interfaceC53449i1), false, true, false, false, 9, null));
                    InterfaceC74589u interfaceC74589u = this.f138103d;
                    String str = this.f138104e;
                    String str2 = this.f138105f;
                    AbstractC76863d.Error error = (AbstractC76863d.Error) abstractC76863d;
                    List<EGError> listM240754c = error.m240754c();
                    if (listM240754c != null) {
                        List<EGError> list = listM240754c;
                        arrayList = new ArrayList(C41064g.m123540y(list, 10));
                        Iterator<T> it = list.iterator();
                        while (it.hasNext()) {
                            arrayList.add(((EGError) it.next()).getMessage());
                        }
                    } else {
                        arrayList = null;
                    }
                    C36048r.m107849g(interfaceC74589u, str, str2, arrayList, error.getThrowable());
                } else if (!(abstractC76863d instanceof AbstractC76863d.Loading)) {
                    if (!(abstractC76863d instanceof AbstractC76863d.Success)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    InterfaceC53449i1<RedeemSheetUiState> interfaceC53449i12 = this.f138106g;
                    FlightDelayBenefitClaimOneKeyCashMutation.Data dataMo240752a = abstractC76863d.mo240752a();
                    if (dataMo240752a == null || (flightDelayBenefitClaimOneKeyCash = dataMo240752a.getFlightDelayBenefitClaimOneKeyCash()) == null || !flightDelayBenefitClaimOneKeyCash.getSuccess()) {
                        C36048r.m107850h(this.f138103d, this.f138104e, this.f138105f);
                        redeemSheetUiStateM107856b = RedeemSheetUiState.m107856b(C36040n.m107826w(this.f138106g), false, true, false, false, 9, null);
                    } else {
                        C36048r.m107851i(this.f138103d, this.f138104e, this.f138105f);
                        redeemSheetUiStateM107856b = RedeemSheetUiState.m107856b(C36040n.m107826w(this.f138106g), false, false, false, true, 6, null);
                    }
                    C36040n.m107827x(interfaceC53449i12, redeemSheetUiStateM107856b);
                }
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InterfaceC0078e<FlightDelayBenefitClaimOneKeyCashMutation.Data> interfaceC0078e, InterfaceC74589u interfaceC74589u, String str, String str2, InterfaceC53449i1<RedeemSheetUiState> interfaceC53449i1, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f138098e = interfaceC0078e;
            this.f138099f = interfaceC74589u;
            this.f138100g = str;
            this.f138101h = str2;
            this.f138102i = interfaceC53449i1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f138098e, this.f138099f, this.f138100g, this.f138101h, this.f138102i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f138097d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5605i0 state = this.f138098e.getState();
                a aVar = new a(this.f138099f, this.f138100g, this.f138101h, this.f138102i);
                this.f138097d = 1;
                if (state.collect(aVar, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: FlightDelayBenefitRedeemOneKeyCash.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: j22.n$d */
    public static final class d implements Function3<Float, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EgdsSpannableList.Item f138107d;

        /* renamed from: e */
        public final /* synthetic */ Function1<String, Unit> f138108e;

        /* JADX WARN: Multi-variable type inference failed */
        public d(EgdsSpannableList.Item item, Function1<? super String, Unit> function1) {
            this.f138107d = item;
            this.f138108e = function1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m107836h(Function1 function1, AbstractC9070a it) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (it instanceof AbstractC9070a.a) {
                function1.invoke(((AbstractC9070a.a) it).getLink().getResource().getUri().getValue());
            }
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m107837g(float f14, InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(150458532, i14, -1, "com.eg.shareduicomponents.fdb.RedeemOneKeyCashSection.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FlightDelayBenefitRedeemOneKeyCash.kt:77)");
            }
            EgdsSpannableText egdsSpannableText = this.f138107d.getEgdsSpannableListItem().getText().getEgdsSpannableText();
            interfaceC3048a.mo12271u(102705322);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f138108e);
            final Function1<String, Unit> function1 = this.f138108e;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: j22.o
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C36040n.d.m107836h(function1, (AbstractC9070a) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C9098x.m35887w(egdsSpannableText, null, null, null, null, null, (Function1) objMo12199O, interfaceC3048a, 0, 62);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Float f14, InterfaceC3048a interfaceC3048a, Integer num) {
            m107837g(f14.floatValue(), interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final Unit m107794A(FlightDelayBenefitPageQuery.RedeemOneKeyCash redeemOneKeyCash, String str, String str2, Modifier modifier, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m107828y(redeemOneKeyCash, str, str2, modifier, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final void m107795B(final FlightDelayBenefitPageQuery.Sheet sheet, final boolean z14, final boolean z15, final Function0<Unit> function0, final Function0<Unit> function02, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        FlightDelayBenefitPageQuery.Sheet sheet2;
        int i15;
        Function0<Unit> function03;
        int i16;
        Object obj;
        int i17;
        Object obj2;
        Integer numM195972m;
        Icon icon;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1702921683);
        if ((i14 & 6) == 0) {
            sheet2 = sheet;
            i15 = (interfaceC3048aMo12172C.mo12203Q(sheet2) ? 4 : 2) | i14;
        } else {
            sheet2 = sheet;
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z15) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            function03 = function0;
            i15 |= interfaceC3048aMo12172C.mo12203Q(function03) ? 2048 : 1024;
        } else {
            function03 = function0;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function02) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1702921683, i15, -1, "com.eg.shareduicomponents.fdb.RedeemSheetContent (FlightDelayBenefitRedeemOneKeyCash.kt:242)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2024l c2024l = C2024l.f10204a;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, companion);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a2);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048aMo12172C.mo12271u(638034428);
            if (z14) {
                UiBanner uiBanner = sheet2.getErrorBanner().getUiBanner();
                String heading = uiBanner.getHeading();
                String message = uiBanner.getMessage();
                UiBanner.Icon icon2 = uiBanner.getIcon();
                String token = (icon2 == null || (icon = icon2.getIcon()) == null) ? null : icon.getToken();
                interfaceC3048aMo12172C.mo12271u(638041516);
                if (token == null) {
                    numM195972m = null;
                    i17 = 1;
                    obj2 = null;
                } else {
                    i17 = 1;
                    obj2 = null;
                    numM195972m = C62963h.m195972m(token, null, interfaceC3048aMo12172C, 0, 1);
                }
                interfaceC3048aMo12172C.mo12262r();
                i16 = i17;
                obj = obj2;
                C18432h.m45947j(C3519q2.m15206a(C1998d1.m7352o(companion, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b), 7, null), "FDB_Claim_OCK_Error_Banner"), null, heading, message, numM195972m, null, EnumC79141d.f325973f, interfaceC3048aMo12172C, 1572864, 34);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            } else {
                i16 = 1;
                obj = null;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(638053589);
            Iterator<T> it = sheet.m248552f().iterator();
            while (it.hasNext()) {
                InterfaceC3048a interfaceC3048a2 = interfaceC3048aMo12172C;
                C18465v0.m46468a((String) it.next(), new AbstractC52073a.d(null, null, 0, null, 15, null), C3519q2.m15206a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b), 7, null), "FDB_Claim_OCK_Text"), 0, 0, null, interfaceC3048a2, AbstractC52073a.d.f208128f << 3, 56);
                interfaceC3048aMo12172C = interfaceC3048a2;
            }
            interfaceC3048aMo12172C.mo12262r();
            LoyaltyButton loyaltyButton = sheet.getClaimButton().getLoyaltyButton();
            Modifier.Companion companion4 = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i18 = C18518c.f60318b;
            C36045p0.m107840c(loyaltyButton, C3519q2.m15206a(C2043r1.m7573h(C1998d1.m7352o(companion4, 0.0f, c18518c.m48112A5(interfaceC3048aMo12172C, i18), 0.0f, 0.0f, 13, null), 0.0f, i16, obj), "FDB_Claim_OCK_Claim_Button"), function02, interfaceC3048aMo12172C, (i15 >> 6) & 896, 0);
            C36045p0.m107840c(sheet.getDismissButton().getLoyaltyButton(), C3519q2.m15206a(C2043r1.m7573h(C1998d1.m7352o(companion4, 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i18), 0.0f, 0.0f, 13, null), 0.0f, i16, obj), "FDB_Claim_OCK_Dismiss_Button"), function03, interfaceC3048aMo12172C, (i15 >> 3) & 896, 0);
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12271u(1933227432);
            if (z15) {
                C18422e0.m45866b(AbstractC68185j.b.f272771i, C3519q2.m15206a(c2024l.mo7508d(companion4, InterfaceC3070c.INSTANCE.m12802e()), "FDB_Claim_OCK_Loading"), null, interfaceC3048aMo12172C, AbstractC68185j.b.f272776n, 4);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: j22.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    return C36040n.m107796C(sheet, z14, z15, function0, function02, i14, (InterfaceC3048a) obj3, ((Integer) obj4).intValue());
                }
            });
        }
    }

    /* renamed from: C */
    public static final Unit m107796C(FlightDelayBenefitPageQuery.Sheet sheet, boolean z14, boolean z15, Function0 function0, Function0 function02, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m107795B(sheet, z14, z15, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final void m107797D(@NotNull final FlightDelayBenefitPageQuery.Sheet redeemSheet, @NotNull final RedeemSheetUiState uiState, @NotNull final Function0<Unit> dismissRedeemSheet, @NotNull final Function0<Unit> dismissSuccessSheet, @NotNull final Function0<Unit> redeemOKC, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(redeemSheet, "redeemSheet");
        Intrinsics.checkNotNullParameter(uiState, "uiState");
        Intrinsics.checkNotNullParameter(dismissRedeemSheet, "dismissRedeemSheet");
        Intrinsics.checkNotNullParameter(dismissSuccessSheet, "dismissSuccessSheet");
        Intrinsics.checkNotNullParameter(redeemOKC, "redeemOKC");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1400890267);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(redeemSheet) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(uiState) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(dismissRedeemSheet) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(dismissSuccessSheet) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(redeemOKC) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        int i16 = i15;
        if ((i16 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1400890267, i16, -1, "com.eg.shareduicomponents.fdb.RedeemSheetDialogs (FlightDelayBenefitRedeemOneKeyCash.kt:174)");
            }
            interfaceC3048aMo12172C.mo12271u(1216639693);
            if (uiState.getIsRedeemSheetVisible()) {
                m107816m(redeemSheet, uiState.getIsErrorVisible(), uiState.getIsLoadingVisible(), dismissRedeemSheet, redeemOKC, interfaceC3048aMo12172C, (i16 & 14) | ((i16 << 3) & 7168) | (57344 & i16));
            }
            interfaceC3048aMo12172C.mo12262r();
            if (uiState.getIsSuccessSheetVisible()) {
                m107818o(redeemSheet.getSuccessSheet(), dismissSuccessSheet, interfaceC3048aMo12172C, (i16 >> 6) & 112);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: j22.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C36040n.m107798E(redeemSheet, uiState, dismissRedeemSheet, dismissSuccessSheet, redeemOKC, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: E */
    public static final Unit m107798E(FlightDelayBenefitPageQuery.Sheet sheet, RedeemSheetUiState redeemSheetUiState, Function0 function0, Function0 function02, Function0 function03, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m107797D(sheet, redeemSheetUiState, function0, function02, function03, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final void m107799F(@NotNull final FlightDelayBenefitPageQuery.SuccessSheet data, @NotNull final Function0<Unit> onDismiss, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1992589143);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onDismiss) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1992589143, i15, -1, "com.eg.shareduicomponents.fdb.SuccessSheetContent (FlightDelayBenefitRedeemOneKeyCash.kt:326)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048aMo12172C.mo12271u(-1876840070);
            Iterator<T> it = data.m248557c().iterator();
            while (it.hasNext()) {
                C18465v0.m46468a((String) it.next(), new AbstractC52073a.c(null, null, 0, null, 15, null), C3519q2.m15206a(Modifier.INSTANCE, "FDB_Claim_OCK_Success_Text"), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.c.f208127f << 3) | 384, 56);
            }
            interfaceC3048aMo12172C.mo12262r();
            C36045p0.m107840c(data.getButton().getLoyaltyButton(), C3519q2.m15206a(C2043r1.m7573h(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), 0.0f, 1, null), "FDB_Claim_OCK_Success_Button"), onDismiss, interfaceC3048aMo12172C, (i15 << 3) & 896, 0);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: j22.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C36040n.m107800G(data, onDismiss, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: G */
    public static final Unit m107800G(FlightDelayBenefitPageQuery.SuccessSheet successSheet, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m107799F(successSheet, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final void m107816m(@NotNull final FlightDelayBenefitPageQuery.Sheet data, final boolean z14, final boolean z15, @NotNull final Function0<Unit> onDismiss, @NotNull final Function0<Unit> onRedeem, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        boolean z16;
        boolean z17;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Intrinsics.checkNotNullParameter(onRedeem, "onRedeem");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(604962460);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            z16 = z14;
            i15 |= interfaceC3048aMo12172C.mo12274v(z16) ? 32 : 16;
        } else {
            z16 = z14;
        }
        if ((i14 & 384) == 0) {
            z17 = z15;
            i15 |= interfaceC3048aMo12172C.mo12274v(z17) ? 256 : 128;
        } else {
            z17 = z15;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onDismiss) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onRedeem) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        int i16 = i15;
        if ((i16 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(604962460, i16, -1, "com.eg.shareduicomponents.fdb.FDBRedeemSheet (FlightDelayBenefitRedeemOneKeyCash.kt:197)");
            }
            EnumC2743g2 enumC2743g2 = EnumC2743g2.Expanded;
            C2738f2 c2738f2M10779j = C2733e2.m10779j(enumC2743g2, null, null, false, interfaceC3048aMo12172C, 6, 14);
            if (c2738f2M10779j.m10805e() != enumC2743g2) {
                onDismiss.invoke();
            }
            AndroidDialog_androidKt.m15483a(onDismiss, new C3632f(false, false, false, 2, (DefaultConstructorMarker) null), C76975c.m241308e(864454885, true, new a(onDismiss, c2738f2M10779j, data, z16, z17, onRedeem), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, ((i16 >> 9) & 14) | 432, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: j22.m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C36040n.m107817n(data, z14, z15, onDismiss, onRedeem, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: n */
    public static final Unit m107817n(FlightDelayBenefitPageQuery.Sheet sheet, boolean z14, boolean z15, Function0 function0, Function0 function02, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m107816m(sheet, z14, z15, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final void m107818o(@NotNull final FlightDelayBenefitPageQuery.SuccessSheet data, @NotNull Function0<Unit> onDismiss, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final Function0<Unit> function0;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-867730394);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onDismiss) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function0 = onDismiss;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-867730394, i15, -1, "com.eg.shareduicomponents.fdb.FDBSuccessSheet (FlightDelayBenefitRedeemOneKeyCash.kt:307)");
            }
            function0 = onDismiss;
            C87005e.m273033a(new AbstractC7990d.c(false, C76975c.m241308e(-141745028, true, new b(data, onDismiss), interfaceC3048aMo12172C, 54), 1, null), C3519q2.m15206a(Modifier.INSTANCE, "FDB_Claim_OCK_Success_Sheet"), true, EnumC7989c.f41016f, function0, interfaceC3048aMo12172C, AbstractC7990d.c.f41033d | 3504 | ((i15 << 9) & 57344), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: j22.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C36040n.m107819p(data, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: p */
    public static final Unit m107819p(FlightDelayBenefitPageQuery.SuccessSheet successSheet, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m107818o(successSheet, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final void m107820q(final LoyaltyButton loyaltyButton, final FlightDelayBenefitPageQuery.Sheet sheet, final String str, final String str2, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        LoyaltyButton loyaltyButton2;
        int i15;
        FlightDelayBenefitPageQuery.Sheet sheet2;
        String str3;
        Object obj;
        InterfaceC0078e interfaceC0078e;
        final InterfaceC53449i1 interfaceC53449i1;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1384644627);
        if ((i14 & 6) == 0) {
            loyaltyButton2 = loyaltyButton;
            i15 = (interfaceC3048aMo12172C.mo12203Q(loyaltyButton2) ? 4 : 2) | i14;
        } else {
            loyaltyButton2 = loyaltyButton;
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            sheet2 = sheet;
            i15 |= interfaceC3048aMo12172C.mo12203Q(sheet2) ? 32 : 16;
        } else {
            sheet2 = sheet;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            str3 = str2;
            i15 |= interfaceC3048aMo12172C.mo12268t(str3) ? 2048 : 1024;
        } else {
            str3 = str2;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1384644627, i15, -1, "com.eg.shareduicomponents.fdb.RedeemOneKeyCashButton (FlightDelayBenefitRedeemOneKeyCash.kt:103)");
            }
            InterfaceC74589u interfaceC74589u = (InterfaceC74589u) interfaceC3048aMo12172C.mo12231e(C66903q.m209721T());
            final ContextInput contextInputM209675E = C66892f0.m209675E(interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12271u(-1399813131);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(new RedeemSheetUiState(false, false, false, false, 15, null), null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            InterfaceC0078e interfaceC0078eM209693r = C66892f0.m209693r(interfaceC3048aMo12172C, 0);
            InterfaceC5625s0 state = interfaceC0078eM209693r.getState();
            interfaceC3048aMo12172C.mo12271u(-1399805994);
            int i16 = i15 & 896;
            int i17 = i15 & 7168;
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC0078eM209693r) | interfaceC3048aMo12172C.mo12203Q(interfaceC74589u) | (i16 == 256) | (i17 == 2048);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                obj = null;
                c cVar = new c(interfaceC0078eM209693r, interfaceC74589u, str, str3, interfaceC53449i12, null);
                interfaceC0078e = interfaceC0078eM209693r;
                interfaceC53449i1 = interfaceC53449i12;
                interfaceC3048aMo12172C.mo12187I(cVar);
                objMo12199O2 = cVar;
            } else {
                interfaceC0078e = interfaceC0078eM209693r;
                interfaceC53449i1 = interfaceC53449i12;
                obj = null;
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(state, (Function2) objMo12199O2, interfaceC3048aMo12172C, 0);
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, obj), "FDB_Claim_OCK_Button");
            interfaceC3048aMo12172C.mo12271u(-1399760849);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function0() { // from class: j22.f
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C36040n.m107821r(interfaceC53449i1);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            LoyaltyButton loyaltyButton3 = loyaltyButton2;
            boolean z14 = true;
            C36045p0.m107840c(loyaltyButton3, modifierM15206a, (Function0) objMo12199O3, interfaceC3048aMo12172C, (i15 & 14) | 432, 0);
            RedeemSheetUiState redeemSheetUiStateM107826w = m107826w(interfaceC53449i1);
            interfaceC3048aMo12172C.mo12271u(-1399755440);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new Function0() { // from class: j22.g
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C36040n.m107822s(interfaceC53449i1);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            Function0 function0 = (Function0) objMo12199O4;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1399751983);
            Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O5 == companion.m12453a()) {
                objMo12199O5 = new Function0() { // from class: j22.h
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C36040n.m107823t(interfaceC53449i1);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O5);
            }
            Function0 function02 = (Function0) objMo12199O5;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1399748548);
            boolean zMo12203Q2 = (i16 == 256) | interfaceC3048aMo12172C.mo12203Q(contextInputM209675E);
            if (i17 != 2048) {
                z14 = false;
            }
            boolean zMo12203Q3 = zMo12203Q2 | z14 | interfaceC3048aMo12172C.mo12203Q(interfaceC0078e);
            Object objMo12199O6 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q3 || objMo12199O6 == companion.m12453a()) {
                final InterfaceC53449i1 interfaceC53449i13 = interfaceC53449i1;
                final InterfaceC0078e interfaceC0078e2 = interfaceC0078e;
                Function0 function03 = new Function0() { // from class: j22.i
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C36040n.m107824u(contextInputM209675E, str, str2, interfaceC0078e2, interfaceC53449i13);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(function03);
                objMo12199O6 = function03;
            }
            interfaceC3048aMo12172C.mo12262r();
            m107797D(sheet2, redeemSheetUiStateM107826w, function0, function02, (Function0) objMo12199O6, interfaceC3048aMo12172C, ((i15 >> 3) & 14) | 3456);
            interfaceC3048a2 = interfaceC3048aMo12172C;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: j22.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C36040n.m107825v(loyaltyButton, sheet, str, str2, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: r */
    public static final Unit m107821r(InterfaceC53449i1 interfaceC53449i1) {
        m107827x(interfaceC53449i1, RedeemSheetUiState.m107856b(m107826w(interfaceC53449i1), true, false, false, false, 14, null));
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m107822s(InterfaceC53449i1 interfaceC53449i1) {
        m107827x(interfaceC53449i1, RedeemSheetUiState.m107856b(m107826w(interfaceC53449i1), false, false, false, false, 14, null));
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m107823t(InterfaceC53449i1 interfaceC53449i1) {
        m107827x(interfaceC53449i1, RedeemSheetUiState.m107856b(m107826w(interfaceC53449i1), false, false, false, false, 7, null));
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m107824u(ContextInput contextInput, String str, String str2, InterfaceC0078e interfaceC0078e, InterfaceC53449i1 interfaceC53449i1) {
        m107827x(interfaceC53449i1, RedeemSheetUiState.m107856b(m107826w(interfaceC53449i1), false, false, true, false, 11, null));
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        InterfaceC0078e.a.m223b(interfaceC0078e, new FlightDelayBenefitClaimOneKeyCashMutation(contextInput, companion.m146519c(str), companion.m146519c(str2)), null, null, 2, null);
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m107825v(LoyaltyButton loyaltyButton, FlightDelayBenefitPageQuery.Sheet sheet, String str, String str2, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m107820q(loyaltyButton, sheet, str, str2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final RedeemSheetUiState m107826w(InterfaceC53449i1<RedeemSheetUiState> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: x */
    public static final void m107827x(InterfaceC53449i1<RedeemSheetUiState> interfaceC53449i1, RedeemSheetUiState redeemSheetUiState) {
        interfaceC53449i1.setValue(redeemSheetUiState);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:111:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x019a  */
    /* renamed from: y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m107828y(@org.jetbrains.annotations.NotNull final p699wb.FlightDelayBenefitPageQuery.RedeemOneKeyCash r18, final java.lang.String r19, final java.lang.String r20, androidx.compose.p019ui.Modifier r21, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24, final int r25) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 618
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j22.C36040n.m107828y(wb.h0$w, java.lang.String, java.lang.String, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: z */
    public static final Unit m107829z(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }
}

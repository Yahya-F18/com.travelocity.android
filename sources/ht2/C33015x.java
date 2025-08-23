package ht2;

import android.content.Context;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.material.C2738f2;
import androidx.compose.material.EnumC2743g2;
import androidx.compose.p019ui.C3067R;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.C3143y;
import androidx.compose.p019ui.focus.C3144z;
import androidx.compose.p019ui.layout.C3343t0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18430g0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import db3.C21585p;
import db3.EGDSColorTheme;
import du3.C23268a;
import ht2.C33015x;
import java.util.List;
import ke.ClientSideAnalytics;
import ke.HttpURI;
import ke.Mark;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p275h1.AbstractC31158c;
import p307i2.C33519j;
import p40.TripsAttachSavingsSheetQuery;
import p415lq.UIGraphicFragment;
import p607t1.C71326e;
import p607t1.C71330i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import pc3.EnumC59867a;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qc3.EGDSImageRoundCorner;
import qc3.EnumC62199a;
import qc3.EnumC62201c;
import qc3.EnumC62203e;
import qr1.C62963h;
import rz2.C66903q;
import s72.C68031g;
import s72.C68032h;
import s72.C68042r;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import wt2.C80866a;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: TripSavingsBottomSheetComponent.kt */
@Metadata(m122959d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\u001as\u0010\u0010\u001a\u00020\n2\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b2\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\n0\b2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001ao\u0010\u0015\u001a\u00020\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00022\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u00132\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\n0\b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\u000eH\u0003¢\u0006\u0004\b\u0015\u0010\u0016\u001ac\u0010\u001c\u001a\u00020\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b2\u0006\u0010\u001a\u001a\u00020\u00192\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\u000e2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\n0\u000eH\u0003¢\u0006\u0004\b\u001c\u0010\u001d\u001aS\u0010%\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u001e2\u0006\u0010!\u001a\u00020\f2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u00172\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0003¢\u0006\u0004\b%\u0010&\u001a'\u0010+\u001a\u00020\n2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020(0'2\b\b\u0002\u0010*\u001a\u00020)H\u0001¢\u0006\u0004\b+\u0010,\u001a-\u0010-\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u001e2\u0006\u0010\u001a\u001a\u00020\u00192\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\n0\u000eH\u0003¢\u0006\u0004\b-\u0010.\u001a3\u0010/\u001a\u00020\n2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u00172\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0001¢\u0006\u0004\b/\u00100\u001a\u0017\u00103\u001a\u00020\n2\u0006\u00102\u001a\u000201H\u0001¢\u0006\u0004\b3\u00104\u001a\u0017\u00105\u001a\u00020\n2\u0006\u00102\u001a\u000201H\u0001¢\u0006\u0004\b5\u00104\u001a\u0017\u00106\u001a\u00020\n2\u0006\u00102\u001a\u000201H\u0001¢\u0006\u0004\b6\u00104¨\u00068²\u0006\u000e\u00107\u001a\u00020\t8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Lp40/b$c;", "state", "", "displayDelay", "Lwt2/a;", "intentLauncher", "Lkotlin/Function1;", "", "", "closeSheet", "Lke/l;", "setSheetCloseAnalytics", "Lkotlin/Function0;", "flexibleContent", "L", "(Ln0/d3;JLwt2/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "data", "Ln0/i1;", "loadingStartTime", "P", "(Lp40/b$c;Ln0/i1;JLwt2/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "Landroidx/compose/material/f2;", "modalBottomSheetState", "Landroidx/compose/ui/focus/y;", "focusRequester", "onGloballyPositioned", "V", "(Lp40/b$c;Landroidx/compose/material/f2;Lwt2/a;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/focus/y;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "", MJExtensionShareKt.SHARE_TRIP_BUTTON_TEXT, "buttonLink", "buttonClickAnalytics", "Lxv3/o0;", "coroutineScope", "bottomSheetDialogState", "t", "(Ljava/lang/String;Ljava/lang/String;Lke/l;Lxv3/o0;Landroidx/compose/material/f2;Lwt2/a;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "", "Lr40/d;", "Landroidx/compose/ui/graphics/Color;", "stylizedTextColor", "A", "(Ljava/util/List;JLandroidx/compose/runtime/a;II)V", "w", "(Ljava/lang/String;Landroidx/compose/ui/focus/y;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "C", "(Lxv3/o0;Landroidx/compose/material/f2;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Llq/fi;", "uiGraphic", "J", "(Llq/fi;Landroidx/compose/runtime/a;I)V", "H", "F", "isFocusRequesterUsed", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ht2.x */
/* loaded from: classes2.dex */
public final class C33015x {

    /* compiled from: TripSavingsBottomSheetComponent.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.bottomsheet.TripSavingsBottomSheetComponentKt$Button$1$1$1", m123675f = "TripSavingsBottomSheetComponent.kt", m123676l = {276}, m123677m = "invokeSuspend")
    /* renamed from: ht2.x$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f124475d;

        /* renamed from: e */
        public final /* synthetic */ C2738f2 f124476e;

        /* renamed from: f */
        public final /* synthetic */ Function1<Boolean, Unit> f124477f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(C2738f2 c2738f2, Function1<? super Boolean, Unit> function1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f124476e = c2738f2;
            this.f124477f = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f124476e, this.f124477f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f124475d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C2738f2 c2738f2 = this.f124476e;
                this.f124475d = 1;
                if (c2738f2.m10810j(this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            this.f124477f.invoke(Boxing.m123669a(true));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TripSavingsBottomSheetComponent.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.bottomsheet.TripSavingsBottomSheetComponentKt$PriceInsightsBottomSheetHeader$1$1$1$1", m123675f = "TripSavingsBottomSheetComponent.kt", m123676l = {388}, m123677m = "invokeSuspend")
    /* renamed from: ht2.x$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f124478d;

        /* renamed from: e */
        public final /* synthetic */ C2738f2 f124479e;

        /* renamed from: f */
        public final /* synthetic */ Function1<Boolean, Unit> f124480f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(C2738f2 c2738f2, Function1<? super Boolean, Unit> function1, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f124479e = c2738f2;
            this.f124480f = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f124479e, this.f124480f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f124478d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C2738f2 c2738f2 = this.f124479e;
                this.f124478d = 1;
                if (c2738f2.m10810j(this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            this.f124480f.invoke(Boxing.m123669a(true));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TripSavingsBottomSheetComponent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ht2.x$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TripsAttachSavingsSheetQuery.Data f124481d;

        /* renamed from: e */
        public final /* synthetic */ C2738f2 f124482e;

        /* renamed from: f */
        public final /* synthetic */ Function1<Boolean, Unit> f124483f;

        /* renamed from: g */
        public final /* synthetic */ C3143y f124484g;

        /* renamed from: h */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f124485h;

        /* renamed from: i */
        public final /* synthetic */ C80866a f124486i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f124487j;

        /* JADX WARN: Multi-variable type inference failed */
        public c(TripsAttachSavingsSheetQuery.Data data, C2738f2 c2738f2, Function1<? super Boolean, Unit> function1, C3143y c3143y, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, C80866a c80866a, InterfaceC53449i1<Boolean> interfaceC53449i1) {
            this.f124481d = data;
            this.f124482e = c2738f2;
            this.f124483f = function1;
            this.f124484g = c3143y;
            this.f124485h = function2;
            this.f124486i = c80866a;
            this.f124487j = interfaceC53449i1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: i */
        public static final Unit m97935i(InterfaceC53449i1 interfaceC53449i1) {
            C33015x.m97896Q(interfaceC53449i1, true);
            return Unit.f159932a;
        }

        /* renamed from: k */
        public static final Unit m97936k(InterfaceC53449i1 interfaceC53449i1) {
            C33015x.m97896Q(interfaceC53449i1, true);
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m97937h(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(400795674, i14, -1, "com.eg.shareduicomponents.trips.bottomsheet.TripsAttachSavingSheet.<anonymous> (TripSavingsBottomSheetComponent.kt:144)");
            }
            if (C32981a0.m97841k(this.f124481d)) {
                interfaceC3048a.mo12271u(-146970198);
                TripsAttachSavingsSheetQuery.Data data = this.f124481d;
                C2738f2 c2738f2 = this.f124482e;
                Function1<Boolean, Unit> function1 = this.f124483f;
                C3143y c3143y = this.f124484g;
                Function2<InterfaceC3048a, Integer, Unit> function2 = this.f124485h;
                interfaceC3048a.mo12271u(-1944395210);
                final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f124487j;
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: ht2.y
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C33015x.c.m97935i(interfaceC53449i1);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C33003l0.m97875x(data, c2738f2, function1, c3143y, function2, (Function0) objMo12199O, interfaceC3048a, (C2738f2.f14586e << 3) | 199680);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(-146601174);
                TripsAttachSavingsSheetQuery.Data data2 = this.f124481d;
                C2738f2 c2738f22 = this.f124482e;
                C80866a c80866a = this.f124486i;
                Function1<Boolean, Unit> function12 = this.f124483f;
                C3143y c3143y2 = this.f124484g;
                Function2<InterfaceC3048a, Integer, Unit> function22 = this.f124485h;
                interfaceC3048a.mo12271u(-1944382314);
                final InterfaceC53449i1<Boolean> interfaceC53449i12 = this.f124487j;
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: ht2.z
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C33015x.c.m97936k(interfaceC53449i12);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                interfaceC3048a.mo12262r();
                C33015x.m97901V(data2, c2738f22, c80866a, function12, c3143y2, function22, (Function0) objMo12199O2, interfaceC3048a, (C2738f2.f14586e << 3) | 1597440, 0);
                interfaceC3048a.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m97937h(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TripSavingsBottomSheetComponent.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.bottomsheet.TripSavingsBottomSheetComponentKt$TripsAttachSavingSheet$3$1", m123675f = "TripSavingsBottomSheetComponent.kt", m123676l = {177, 180}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: ht2.x$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f124488d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Long> f124489e;

        /* renamed from: f */
        public final /* synthetic */ long f124490f;

        /* renamed from: g */
        public final /* synthetic */ TripsAttachSavingsSheetQuery.Data f124491g;

        /* renamed from: h */
        public final /* synthetic */ Function1<Boolean, Unit> f124492h;

        /* renamed from: i */
        public final /* synthetic */ C2738f2 f124493i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC74590v f124494j;

        /* renamed from: k */
        public final /* synthetic */ C3143y f124495k;

        /* renamed from: l */
        public final /* synthetic */ Function1<ClientSideAnalytics, Unit> f124496l;

        /* renamed from: m */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f124497m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(InterfaceC53449i1<Long> interfaceC53449i1, long j14, TripsAttachSavingsSheetQuery.Data data, Function1<? super Boolean, Unit> function1, C2738f2 c2738f2, InterfaceC74590v interfaceC74590v, C3143y c3143y, Function1<? super ClientSideAnalytics, Unit> function12, InterfaceC53449i1<Boolean> interfaceC53449i12, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f124489e = interfaceC53449i1;
            this.f124490f = j14;
            this.f124491g = data;
            this.f124492h = function1;
            this.f124493i = c2738f2;
            this.f124494j = interfaceC74590v;
            this.f124495k = c3143y;
            this.f124496l = function12;
            this.f124497m = interfaceC53449i12;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f124489e, this.f124490f, this.f124491g, this.f124492h, this.f124493i, this.f124494j, this.f124495k, this.f124496l, this.f124497m, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x005f, code lost:
        
            if (r9.m10814n(r8) == r0) goto L20;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                r8 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r8.f124488d
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.m122984b(r9)
                goto L62
            L12:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L1a:
                kotlin.ResultKt.m122984b(r9)
                goto L3e
            L1e:
                kotlin.ResultKt.m122984b(r9)
                long r4 = java.lang.System.currentTimeMillis()
                n0.i1<java.lang.Long> r9 = r8.f124489e
                java.lang.Object r9 = r9.getValue()
                java.lang.Number r9 = (java.lang.Number) r9
                long r6 = r9.longValue()
                long r4 = r4 - r6
                long r6 = r8.f124490f
                long r6 = r6 - r4
                r8.f124488d = r3
                java.lang.Object r9 = xv3.C84143y0.m264760b(r6, r8)
                if (r9 != r0) goto L3e
                goto L61
            L3e:
                p40.b$c r9 = r8.f124491g
                if (r9 == 0) goto L4d
                ke.l r9 = ht2.C32981a0.m97833c(r9)
                if (r9 == 0) goto L4d
                kotlin.jvm.functions.Function1<ke.l, kotlin.Unit> r1 = r8.f124496l
                r1.invoke(r9)
            L4d:
                kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> r9 = r8.f124492h
                r1 = 0
                java.lang.Boolean r1 = kotlin.coroutines.jvm.internal.Boxing.m123669a(r1)
                r9.invoke(r1)
                androidx.compose.material.f2 r9 = r8.f124493i
                r8.f124488d = r2
                java.lang.Object r9 = r9.m10814n(r8)
                if (r9 != r0) goto L62
            L61:
                return r0
            L62:
                tz2.v r9 = r8.f124494j
                p40.b$c r0 = r8.f124491g
                if (r0 == 0) goto L6d
                ke.l r0 = ht2.C32981a0.m97840j(r0)
                goto L6e
            L6d:
                r0 = 0
            L6e:
                s72.C68042r.m213549l(r9, r0)
                n0.i1<java.lang.Boolean> r9 = r8.f124497m
                boolean r9 = ht2.C33015x.m97905Z(r9)
                if (r9 == 0) goto L7e
                androidx.compose.ui.focus.y r8 = r8.f124495k
                r8.m13095g()
            L7e:
                kotlin.Unit r8 = kotlin.Unit.f159932a
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: ht2.C33015x.d.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0252  */
    /* renamed from: A */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m97880A(@org.jetbrains.annotations.NotNull final java.util.List<r40.TripsUIAttachSavingsMessages> r29, long r30, androidx.compose.runtime.InterfaceC3048a r32, final int r33, final int r34) {
        /*
            Method dump skipped, instructions count: 617
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ht2.C33015x.m97880A(java.util.List, long, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: B */
    public static final Unit m97881B(List list, long j14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m97880A(list, j14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final void m97882C(@NotNull final InterfaceC84103o0 coroutineScope, @NotNull final C2738f2 bottomSheetDialogState, @NotNull final Function1<? super Boolean, Unit> closeSheet, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(bottomSheetDialogState, "bottomSheetDialogState");
        Intrinsics.checkNotNullParameter(closeSheet, "closeSheet");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2119640247);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(coroutineScope) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(bottomSheetDialogState) : interfaceC3048aMo12172C.mo12203Q(bottomSheetDialogState) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(closeSheet) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2119640247, i15, -1, "com.eg.shareduicomponents.trips.bottomsheet.PriceInsightsBottomSheetHeader (TripSavingsBottomSheetComponent.kt:364)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(modifierM7573h, 0.0f, c18518c.m48516z4(interfaceC3048aMo12172C, i16), c18518c.m48516z4(interfaceC3048aMo12172C, i16), c18518c.m48469t5(interfaceC3048aMo12172C, i16), 1, null);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7422c(), InterfaceC3070c.INSTANCE.m12806i(), interfaceC3048aMo12172C, 54);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            int i17 = C18515R.drawable.icon__close;
            long outline = ((EGDSColorTheme) interfaceC3048aMo12172C.mo12231e(C21585p.m63423d())).getOutline();
            String strM223057b = C71330i.m223057b(C3067R.string.close_sheet, interfaceC3048aMo12172C, 0);
            EnumC59867a enumC59867a = EnumC59867a.f237976g;
            Modifier modifierM15206a = C3519q2.m15206a(FocusableKt.m6657c(companion, false, null, 3, null), "sheetCloseButton");
            interfaceC3048aMo12172C.mo12271u(-2026090166);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(coroutineScope) | ((i15 & 112) == 32 || ((i15 & 64) != 0 && interfaceC3048aMo12172C.mo12203Q(bottomSheetDialogState))) | ((i15 & 896) == 256);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: ht2.g
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C33015x.m97883D(coroutineScope, bottomSheetDialogState, closeSheet);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18470y.m46503d(i17, enumC59867a, C1998d1.m7348k(C2258n.m8471d(modifierM15206a, false, null, null, (Function0) objMo12199O, 7, null), c18518c.m48120B5(interfaceC3048aMo12172C, i16)), strM223057b, outline, interfaceC3048aMo12172C, 48, 0);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ht2.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C33015x.m97884E(coroutineScope, bottomSheetDialogState, closeSheet, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: D */
    public static final Unit m97883D(InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2, Function1 function1) {
        C84086k.m264625d(interfaceC84103o0, null, null, new b(c2738f2, function1, null), 3, null);
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Unit m97884E(InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m97882C(interfaceC84103o0, c2738f2, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final void m97885F(@NotNull final UIGraphicFragment uiGraphic, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        String description;
        Intrinsics.checkNotNullParameter(uiGraphic, "uiGraphic");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-474310769);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(uiGraphic) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-474310769, i15, -1, "com.eg.shareduicomponents.trips.bottomsheet.SheetGraphicAsIcon (TripSavingsBottomSheetComponent.kt:434)");
            }
            Icon iconM97837g = C32981a0.m97837g(uiGraphic);
            String token = iconM97837g != null ? iconM97837g.getToken() : null;
            interfaceC3048aMo12172C.mo12271u(2076078087);
            Integer numM195972m = token == null ? null : C62963h.m195972m(token, "icon__", interfaceC3048aMo12172C, 48, 0);
            interfaceC3048aMo12172C.mo12262r();
            if (numM195972m != null) {
                int iIntValue = numM195972m.intValue();
                Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null), "IconGraphic");
                AbstractC31158c abstractC31158cM223049c = C71326e.m223049c(iIntValue, interfaceC3048aMo12172C, 0);
                Icon iconM97837g2 = C32981a0.m97837g(uiGraphic);
                EnumC59867a enumC59867aM213507b = C68031g.m213507b(iconM97837g2 != null ? iconM97837g2.getSize() : null);
                Icon iconM97837g3 = C32981a0.m97837g(uiGraphic);
                if (iconM97837g3 == null || (description = iconM97837g3.getDescription()) == null) {
                    description = "";
                }
                String str = description;
                Icon iconM97837g4 = C32981a0.m97837g(uiGraphic);
                C18470y.m46501b(abstractC31158cM223049c, enumC59867aM213507b, modifierM15206a, str, C68032h.m213511b(iconM97837g4 != null ? iconM97837g4.getTheme() : null), interfaceC3048aMo12172C, 384, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ht2.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C33015x.m97886G(uiGraphic, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: G */
    public static final Unit m97886G(UIGraphicFragment uIGraphicFragment, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m97885F(uIGraphicFragment, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final void m97887H(@NotNull final UIGraphicFragment uiGraphic, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(uiGraphic, "uiGraphic");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2142555432);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(uiGraphic) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2142555432, i15, -1, "com.eg.shareduicomponents.trips.bottomsheet.SheetGraphicAsIllustration (TripSavingsBottomSheetComponent.kt:420)");
            }
            UIGraphicFragment.OnIllustration onIllustration = uiGraphic.getOnIllustration();
            if (onIllustration == null) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C18399a0.m45666b(new AbstractC62206h.Remote(onIllustration.getLink(), false, null, false, 12, null), C3519q2.m15206a(Modifier.INSTANCE, "IllustrationGraphic"), null, new AbstractC62205g.FillMaxHeight(0.0f, 1, null), EnumC62199a.f247568e, new EGDSImageRoundCorner(EnumC62203e.f247604e, null, 2, null), EnumC62201c.f247586d, 0, false, null, null, null, null, interfaceC3048a2, 1794096, 0, 8068);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ht2.p
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C33015x.m97888I(uiGraphic, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: I */
    public static final Unit m97888I(UIGraphicFragment uIGraphicFragment, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m97887H(uIGraphicFragment, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final void m97889J(@NotNull final UIGraphicFragment uiGraphic, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        Mark mark;
        Mark.Url url;
        HttpURI httpURI;
        Mark mark2;
        Mark mark3;
        Intrinsics.checkNotNullParameter(uiGraphic, "uiGraphic");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1117866683);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(uiGraphic) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1117866683, i15, -1, "com.eg.shareduicomponents.trips.bottomsheet.SheetGraphicAsMark (TripSavingsBottomSheetComponent.kt:397)");
            }
            UIGraphicFragment.OnMark onMark = uiGraphic.getOnMark();
            String value = null;
            String token = (onMark == null || (mark3 = onMark.getMark()) == null) ? null : mark3.getToken();
            if (token == null || token.length() == 0) {
                interfaceC3048aMo12172C.mo12271u(-866568761);
                UIGraphicFragment.OnMark onMark2 = uiGraphic.getOnMark();
                if (onMark2 != null && (mark = onMark2.getMark()) != null && (url = mark.getUrl()) != null && (httpURI = url.getHttpURI()) != null) {
                    value = httpURI.getValue();
                }
                String str = value;
                if (str == null) {
                    interfaceC3048a2 = interfaceC3048aMo12172C;
                } else {
                    interfaceC3048a2 = interfaceC3048aMo12172C;
                    C18399a0.m45666b(new AbstractC62206h.Remote(str, false, null, false, 14, null), C3519q2.m15206a(Modifier.INSTANCE, "Mark"), null, null, null, null, EnumC62201c.f247586d, 0, false, null, null, null, null, interfaceC3048a2, 1572912, 0, 8124);
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048a2.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-866896741);
                Integer numM97838h = C32981a0.m97838h(uiGraphic, interfaceC3048aMo12172C, i15 & 14);
                if (numM97838h != null) {
                    int iIntValue = numM97838h.intValue();
                    Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null), "Mark");
                    UIGraphicFragment.OnMark onMark3 = uiGraphic.getOnMark();
                    if (onMark3 != null && (mark2 = onMark3.getMark()) != null) {
                        value = mark2.getDescription();
                    }
                    C18430g0.m45932a(iIntValue, modifierM15206a, value, interfaceC3048aMo12172C, 48, 0);
                    Unit unit2 = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048a2 = interfaceC3048aMo12172C;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ht2.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C33015x.m97890K(uiGraphic, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: K */
    public static final Unit m97890K(UIGraphicFragment uIGraphicFragment, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m97889J(uIGraphicFragment, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:120:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x016c  */
    /* renamed from: L */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m97891L(@org.jetbrains.annotations.NotNull final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<p40.TripsAttachSavingsSheetQuery.Data>> r20, long r21, wt2.C80866a r23, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r24, kotlin.jvm.functions.Function1<? super ke.ClientSideAnalytics, kotlin.Unit> r25, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28, final int r29) {
        /*
            Method dump skipped, instructions count: 495
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ht2.C33015x.m97891L(n0.d3, long, wt2.a, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: M */
    public static final Unit m97892M(boolean z14) {
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final Unit m97893N(ClientSideAnalytics it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: O */
    public static final Unit m97894O(InterfaceC53426d3 interfaceC53426d3, long j14, C80866a c80866a, Function1 function1, Function1 function12, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m97891L(interfaceC53426d3, j14, c80866a, function1, function12, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:131:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01ac  */
    /* renamed from: P */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m97895P(final p40.TripsAttachSavingsSheetQuery.Data r24, final kotlin.InterfaceC53449i1<java.lang.Long> r25, final long r26, wt2.C80866a r28, final kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r29, final kotlin.jvm.functions.Function1<? super ke.ClientSideAnalytics, kotlin.Unit> r30, final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r31, androidx.compose.runtime.InterfaceC3048a r32, final int r33, final int r34) {
        /*
            Method dump skipped, instructions count: 649
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ht2.C33015x.m97895P(p40.b$c, n0.i1, long, wt2.a, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: Q */
    public static final void m97896Q(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: R */
    public static final boolean m97897R(EnumC2743g2 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return false;
    }

    /* renamed from: S */
    public static final Unit m97898S(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241645k(semantics);
        return Unit.f159932a;
    }

    /* renamed from: T */
    public static final Unit m97899T(TripsAttachSavingsSheetQuery.Data data, InterfaceC53449i1 interfaceC53449i1, long j14, C80866a c80866a, Function1 function1, Function1 function12, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m97895P(data, interfaceC53449i1, j14, c80866a, function1, function12, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: U */
    public static final boolean m97900U(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0301  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x030b  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x032f  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0377  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0382  */
    /* JADX WARN: Removed duplicated region for block: B:184:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0108  */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v6, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* renamed from: V */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m97901V(final p40.TripsAttachSavingsSheetQuery.Data r31, final androidx.compose.material.C2738f2 r32, wt2.C80866a r33, final kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r34, final androidx.compose.p019ui.focus.C3143y r35, final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r36, final kotlin.jvm.functions.Function0<kotlin.Unit> r37, androidx.compose.runtime.InterfaceC3048a r38, final int r39, final int r40) {
        /*
            Method dump skipped, instructions count: 920
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ht2.C33015x.m97901V(p40.b$c, androidx.compose.material.f2, wt2.a, kotlin.jvm.functions.Function1, androidx.compose.ui.focus.y, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: W */
    public static final Unit m97902W(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        return Unit.f159932a;
    }

    /* renamed from: X */
    public static final Unit m97903X(TripsAttachSavingsSheetQuery.Data data, C2738f2 c2738f2, C80866a c80866a, Function1 function1, C3143y c3143y, Function2 function2, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m97901V(data, c2738f2, c80866a, function1, c3143y, function2, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final void m97926t(final String str, final String str2, final ClientSideAnalytics clientSideAnalytics, final InterfaceC84103o0 interfaceC84103o0, final C2738f2 c2738f2, final C80866a c80866a, final Function1<? super Boolean, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final C80866a c80866a2;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1418482078);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(clientSideAnalytics) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC84103o0) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= (i14 & 32768) == 0 ? interfaceC3048aMo12172C.mo12268t(c2738f2) : interfaceC3048aMo12172C.mo12203Q(c2738f2) ? 16384 : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            c80866a2 = c80866a;
            i15 |= interfaceC3048aMo12172C.mo12268t(c80866a2) ? 131072 : 65536;
        } else {
            c80866a2 = c80866a;
        }
        if ((1572864 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((599187 & i15) == 599186 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1418482078, i15, -1, "com.eg.shareduicomponents.trips.bottomsheet.Button (TripSavingsBottomSheetComponent.kt:260)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            final Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Primary(EnumC82438h.f340254h), null, str, false, false, false, null, 122, null);
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b), 7, null), 0.0f, 1, null), "TripSavingButton");
            interfaceC3048aMo12172C.mo12271u(-1451898374);
            boolean zMo12203Q = ((57344 & i15) == 16384 || ((i15 & 32768) != 0 && interfaceC3048aMo12172C.mo12203Q(c2738f2))) | interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(clientSideAnalytics) | interfaceC3048aMo12172C.mo12203Q(interfaceC84103o0) | ((3670016 & i15) == 1048576) | ((458752 & i15) == 131072) | interfaceC3048aMo12172C.mo12203Q(context) | ((i15 & 112) == 32);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                Function0 function0 = new Function0() { // from class: ht2.i
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C33015x.m97927u(tracking, clientSideAnalytics, interfaceC84103o0, c80866a2, context, str2, c2738f2, function1);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(function0);
                objMo12199O = function0;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O, modifierM15206a, null, interfaceC3048a2, 0, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ht2.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C33015x.m97928v(str, str2, clientSideAnalytics, interfaceC84103o0, c2738f2, c80866a, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: u */
    public static final Unit m97927u(InterfaceC74590v interfaceC74590v, ClientSideAnalytics clientSideAnalytics, InterfaceC84103o0 interfaceC84103o0, C80866a c80866a, Context context, String str, C2738f2 c2738f2, Function1 function1) {
        C68042r.m213549l(interfaceC74590v, clientSideAnalytics);
        C84086k.m264625d(interfaceC84103o0, null, null, new a(c2738f2, function1, null), 3, null);
        C80866a.m255859d(c80866a, context, str, true, false, false, false, 32, null);
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m97928v(String str, String str2, ClientSideAnalytics clientSideAnalytics, InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2, C80866a c80866a, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m97926t(str, str2, clientSideAnalytics, interfaceC84103o0, c2738f2, c80866a, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final void m97929w(final String str, final C3143y c3143y, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1785083606);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(c3143y) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1785083606, i15, -1, "com.eg.shareduicomponents.trips.bottomsheet.Heading (TripSavingsBottomSheetComponent.kt:336)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(companion, c18518c.m48112A5(interfaceC3048aMo12172C, i16), 0.0f, c18518c.m48112A5(interfaceC3048aMo12172C, i16), c18518c.m48143E4(interfaceC3048aMo12172C, i16), 2, null);
            interfaceC3048aMo12172C.mo12271u(2003830965);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion2.m12453a()) {
                objMo12199O = new Function1() { // from class: ht2.l
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C33015x.m97930x((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM13102a = C3144z.m13102a(C77028m.m241498f(modifierM7352o, false, (Function1) objMo12199O, 1, null), c3143y);
            interfaceC3048aMo12172C.mo12271u(2003833922);
            boolean z14 = (i15 & 896) == 256;
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O2 == companion2.m12453a()) {
                objMo12199O2 = new Function1() { // from class: ht2.m
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C33015x.m97931y(function0, (InterfaceC3348w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18465v0.m46468a(str, new AbstractC52073a.g(EnumC52076d.f208149f, EnumC52075c.f208135f, C33519j.INSTANCE.m99525a(), null, 8, null), C3519q2.m15206a(FocusableKt.m6657c(C3343t0.m14150a(modifierM13102a, (Function1) objMo12199O2), false, null, 3, null), "TripSavingHeading"), 0, 0, null, interfaceC3048aMo12172C, (i15 & 14) | (AbstractC52073a.g.f208131f << 3), 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ht2.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C33015x.m97932z(str, c3143y, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: x */
    public static final Unit m97930x(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241667v(semantics);
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m97931y(Function0 function0, InterfaceC3348w it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m97932z(String str, C3143y c3143y, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m97929w(str, c3143y, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}

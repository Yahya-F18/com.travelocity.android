package zg2;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2066z0;
import androidx.compose.material.C2749h3;
import androidx.compose.material.EnumC2754i3;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bh2.C6543a;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.composables.C18467w0;
import com.expediagroup.egds.tokens.C18518c;
import du3.C23268a;
import java.util.List;
import jc2.C36490a;
import kotlin.C53423d0;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.DateRangeInput;
import md0.PropertySearchCriteriaInput;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.p482ws.WebSocketProtocol;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import rz2.C66892f0;
import rz2.C66903q;
import sb3.EnumC68193r;
import tz2.AbstractC74583o;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import zg2.AbstractC87321w;

/* compiled from: PropertyPriceSummaryWrapper.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u001a\u009d\u0001\u0010\u0016\u001a\u00020\u000e2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u00032\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u000e0\u00122\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001a9\u0010\u0018\u001a\u00020\u000e2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0003¢\u0006\u0004\b\u0018\u0010\u0019\u001aK\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u00032\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rH\u0003¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Ln0/d3;", "Lzg2/r;", "state", "", "propertyId", "Lma/w0;", "Lmd0/w23;", "searchCriteria", "Ln0/i1;", "", "showAvailabilityError", GrowthMobileProviderImpl.MESSAGE, "actionName", "Lkotlin/Function0;", "", "onToastDismissed", "onDismissSheet", "toastActionHandler", "Lkotlin/Function1;", "Lzg2/w$a;", "onNewCalendarDateChanged", "priceSummaryComponent", "h", "(Ln0/d3;Ljava/lang/String;Lma/w0;Ln0/i1;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "m", "(Ln0/d3;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "o", "(Ljava/lang/String;Ljava/lang/String;Ln0/i1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: zg2.m2 */
/* loaded from: classes19.dex */
public final class C87286m2 {

    /* compiled from: PropertyPriceSummaryWrapper.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertydetails.propertypricesummary.PropertyPriceSummaryWrapperKt$SnackbarErrorMessage$1$1$1", m123675f = "PropertyPriceSummaryWrapper.kt", m123676l = {150}, m123677m = "invokeSuspend")
    /* renamed from: zg2.m2$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f361317d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f361318e;

        /* renamed from: f */
        public final /* synthetic */ C2749h3 f361319f;

        /* renamed from: g */
        public final /* synthetic */ String f361320g;

        /* renamed from: h */
        public final /* synthetic */ String f361321h;

        /* renamed from: i */
        public final /* synthetic */ Function0<Unit> f361322i;

        /* renamed from: j */
        public final /* synthetic */ Function0<Unit> f361323j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC53449i1<Boolean> interfaceC53449i1, C2749h3 c2749h3, String str, String str2, Function0<Unit> function0, Function0<Unit> function02, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f361318e = interfaceC53449i1;
            this.f361319f = c2749h3;
            this.f361320g = str;
            this.f361321h = str2;
            this.f361322i = function0;
            this.f361323j = function02;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f361318e, this.f361319f, this.f361320g, this.f361321h, this.f361322i, this.f361323j, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            a aVar;
            EnumC2754i3 enumC2754i3;
            Function0<Unit> function0;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f361317d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                if (!this.f361318e.getValue().booleanValue()) {
                    aVar = this;
                    enumC2754i3 = null;
                    aVar.f361322i.invoke();
                    if (enumC2754i3 == EnumC2754i3.ActionPerformed && (function0 = aVar.f361323j) != null) {
                        function0.invoke();
                    }
                    return Unit.f159932a;
                }
                C2749h3 c2749h3 = this.f361319f;
                String str = this.f361320g;
                String str2 = this.f361321h;
                this.f361317d = 1;
                aVar = this;
                obj = C2749h3.m10859e(c2749h3, str, str2, null, aVar, 4, null);
                if (obj == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                aVar = this;
            }
            enumC2754i3 = (EnumC2754i3) obj;
            aVar.f361322i.invoke();
            if (enumC2754i3 == EnumC2754i3.ActionPerformed) {
                function0.invoke();
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: Effects.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"zg2/m2$b", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: zg2.m2$b */
    public static final class b implements InterfaceC53418c0 {

        /* renamed from: a */
        public final /* synthetic */ Function0 f361324a;

        public b(Function0 function0) {
            this.f361324a = function0;
        }

        @Override // kotlin.InterfaceC53418c0
        public void dispose() {
            this.f361324a.invoke();
        }
    }

    /* renamed from: h */
    public static final void m274140h(@NotNull final InterfaceC53426d3<PriceSummaryBottomSheetState> state, @NotNull final String propertyId, @NotNull final AbstractC46506w0<PropertySearchCriteriaInput> searchCriteria, @NotNull final InterfaceC53449i1<Boolean> showAvailabilityError, @NotNull final String message, @NotNull final String actionName, @NotNull final Function0<Unit> onToastDismissed, @NotNull final Function0<Unit> onDismissSheet, @NotNull final Function0<Unit> toastActionHandler, @NotNull final Function1<? super AbstractC87321w.DatesChanged, Unit> onNewCalendarDateChanged, @NotNull final Function2<? super InterfaceC3048a, ? super Integer, Unit> priceSummaryComponent, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        int i17;
        float fM48112A5;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(propertyId, "propertyId");
        Intrinsics.checkNotNullParameter(searchCriteria, "searchCriteria");
        Intrinsics.checkNotNullParameter(showAvailabilityError, "showAvailabilityError");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        Intrinsics.checkNotNullParameter(onToastDismissed, "onToastDismissed");
        Intrinsics.checkNotNullParameter(onDismissSheet, "onDismissSheet");
        Intrinsics.checkNotNullParameter(toastActionHandler, "toastActionHandler");
        Intrinsics.checkNotNullParameter(onNewCalendarDateChanged, "onNewCalendarDateChanged");
        Intrinsics.checkNotNullParameter(priceSummaryComponent, "priceSummaryComponent");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1032695612);
        if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(state) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(propertyId) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(searchCriteria) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(showAvailabilityError) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(message) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(actionName) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onToastDismissed) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((12582912 & i14) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onDismissSheet) ? 8388608 : 4194304;
        }
        if ((100663296 & i14) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(toastActionHandler) ? 67108864 : 33554432;
        }
        if ((805306368 & i14) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onNewCalendarDateChanged) ? 536870912 : 268435456;
        }
        if ((i15 & 6) == 0) {
            i17 = i15 | (interfaceC3048aMo12172C.mo12203Q(priceSummaryComponent) ? 4 : 2);
        } else {
            i17 = i15;
        }
        if ((i16 & 306783379) == 306783378 && (i17 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1032695612, i16, i17, "com.eg.shareduicomponents.lodging.propertydetails.propertypricesummary.PropertyPriceSummaryWrapper (PropertyPriceSummaryWrapper.kt:48)");
            }
            boolean zM109007d = C36490a.m109007d((AbstractC74583o) interfaceC3048aMo12172C.mo12231e(C66903q.m209714M()));
            int i18 = i16 >> 12;
            int i19 = i17;
            m274147o(message, actionName, showAvailabilityError, onToastDismissed, toastActionHandler, interfaceC3048aMo12172C, (i18 & WebSocketProtocol.PAYLOAD_SHORT) | ((i16 >> 3) & 896) | ((i16 >> 9) & 7168) | (i18 & 57344));
            if (C87310s2.m274286j(interfaceC3048aMo12172C, 0)) {
                interfaceC3048aMo12172C.mo12271u(1661350699);
                ContextInput contextInputM209675E = C66892f0.m209675E(interfaceC3048aMo12172C, 0);
                PropertySearchCriteriaInput propertySearchCriteriaInputM146515a = searchCriteria.m146515a();
                boolean z14 = true;
                PropertyPriceSummaryDateSelectorConfig propertyPriceSummaryDateSelectorConfig = new PropertyPriceSummaryDateSelectorConfig(state.getValue().getLodgingTemplate(), false);
                interfaceC3048aMo12172C.mo12271u(1161987038);
                boolean z15 = (i16 & 7168) == 2048;
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (z15 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: zg2.f2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C87286m2.m274141i(showAvailabilityError);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                Function0 function0 = (Function0) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(1161989378);
                if ((1879048192 & i16) != 536870912) {
                    z14 = false;
                }
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (z14 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: zg2.g2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C87286m2.m274142j(onNewCalendarDateChanged, (DateRangeInput) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                int i24 = i16;
                C87288n0.m274159h(contextInputM209675E, propertyId, propertySearchCriteriaInputM146515a, propertyPriceSummaryDateSelectorConfig, function0, (Function1) objMo12199O2, interfaceC3048aMo12172C, i16 & 112, 0);
                PropertySearchCriteriaInput propertySearchCriteriaInputM146515a2 = searchCriteria.m146515a();
                PropertyPriceSummaryTravelerSelectorConfig propertyPriceSummaryTravelerSelectorConfig = new PropertyPriceSummaryTravelerSelectorConfig(false);
                interfaceC3048aMo12172C.mo12271u(1162018790);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O3 = new Function3() { // from class: zg2.h2
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return C87286m2.m274143k(((Integer) obj).intValue(), (List) obj2, ((Boolean) obj3).booleanValue());
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                C87246c2.m274087l(null, propertySearchCriteriaInputM146515a2, propertyPriceSummaryTravelerSelectorConfig, (Function3) objMo12199O3, interfaceC3048aMo12172C, 3078, 0);
                m274145m(state, onDismissSheet, priceSummaryComponent, interfaceC3048aMo12172C, (i24 & 14) | ((i24 >> 18) & 112) | ((i19 << 6) & 896));
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(1663088466);
                Modifier.Companion companion = Modifier.INSTANCE;
                if (zM109007d) {
                    interfaceC3048aMo12172C.mo12271u(1663206173);
                    fM48112A5 = C6543a.m28548a(interfaceC3048aMo12172C, 0);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    interfaceC3048aMo12172C.mo12271u(1162033409);
                    fM48112A5 = C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b);
                    interfaceC3048aMo12172C.mo12262r();
                }
                Modifier modifierM7573h = C2043r1.m7573h(C1998d1.m7350m(companion, fM48112A5, 0.0f, 2, null), 0.0f, 1, null);
                InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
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
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion2.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
                C2024l c2024l = C2024l.f10204a;
                priceSummaryComponent.invoke(interfaceC3048aMo12172C, Integer.valueOf(i19 & 14));
                interfaceC3048aMo12172C.mo12244l();
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zg2.i2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C87286m2.m274144l(state, propertyId, searchCriteria, showAvailabilityError, message, actionName, onToastDismissed, onDismissSheet, toastActionHandler, onNewCalendarDateChanged, priceSummaryComponent, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i */
    public static final Unit m274141i(InterfaceC53449i1 interfaceC53449i1) {
        interfaceC53449i1.setValue(Boolean.TRUE);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m274142j(Function1 function1, DateRangeInput dateRangeInput) {
        function1.invoke(new AbstractC87321w.DatesChanged(dateRangeInput));
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m274143k(int i14, List list, boolean z14) {
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m274144l(InterfaceC53426d3 interfaceC53426d3, String str, AbstractC46506w0 abstractC46506w0, InterfaceC53449i1 interfaceC53449i1, String str2, String str3, Function0 function0, Function0 function02, Function0 function03, Function1 function1, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m274140h(interfaceC53426d3, str, abstractC46506w0, interfaceC53449i1, str2, str3, function0, function02, function03, function1, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15));
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final void m274145m(final InterfaceC53426d3<PriceSummaryBottomSheetState> interfaceC53426d3, final Function0<Unit> function0, final Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2063559721);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(interfaceC53426d3) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function2) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2063559721, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertypricesummary.RedesignPriceSummarySheet (PropertyPriceSummaryWrapper.kt:120)");
            }
            C87240b0.m274058h(interfaceC53426d3, function0, function2, interfaceC3048aMo12172C, i15 & 1022);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zg2.l2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C87286m2.m274146n(interfaceC53426d3, function0, function2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: n */
    public static final Unit m274146n(InterfaceC53426d3 interfaceC53426d3, Function0 function0, Function2 function2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m274145m(interfaceC53426d3, function0, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final void m274147o(final String str, final String str2, final InterfaceC53449i1<Boolean> interfaceC53449i1, final Function0<Unit> function0, final Function0<Unit> function02, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        String str3;
        InterfaceC53449i1<Boolean> interfaceC53449i12;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-98321991);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            str3 = str2;
            i15 |= interfaceC3048aMo12172C.mo12268t(str3) ? 32 : 16;
        } else {
            str3 = str2;
        }
        if ((i14 & 384) == 0) {
            interfaceC53449i12 = interfaceC53449i1;
            i15 |= interfaceC3048aMo12172C.mo12268t(interfaceC53449i12) ? 256 : 128;
        } else {
            interfaceC53449i12 = interfaceC53449i1;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function02) ? 16384 : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-98321991, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertypricesummary.SnackbarErrorMessage (PropertyPriceSummaryWrapper.kt:135)");
            }
            interfaceC3048aMo12172C.mo12271u(151899885);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new C2749h3();
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final C2749h3 c2749h3 = (C2749h3) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                C53498u c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                interfaceC3048aMo12172C.mo12187I(c53498u);
                objMo12199O2 = c53498u;
            }
            final InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O2).getCoroutineScope();
            C18467w0.m46480b(C3519q2.m15206a(C2066z0.m7644e(Modifier.INSTANCE, 0.0f, C42759h.m134762p(-C18518c.f60317a.m48144E5(interfaceC3048aMo12172C, C18518c.f60318b)), 1, null), "PropertyPriceSummaryToast"), c2749h3, EnumC68193r.f272842d, interfaceC3048aMo12172C, 432, 0);
            Boolean value = interfaceC53449i12.getValue();
            interfaceC3048aMo12172C.mo12271u(151912443);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(coroutineScope) | ((i15 & 896) == 256) | ((i15 & 14) == 4) | ((i15 & 112) == 32) | ((i15 & 7168) == 2048) | ((i15 & 57344) == 16384);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O3 == companion.m12453a()) {
                final String str4 = str3;
                final InterfaceC53449i1<Boolean> interfaceC53449i13 = interfaceC53449i12;
                Function1 function1 = new Function1() { // from class: zg2.j2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C87286m2.m274148p(coroutineScope, interfaceC53449i13, c2749h3, str, str4, function0, function02, (C53423d0) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(function1);
                objMo12199O3 = function1;
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167423c(value, (Function1) objMo12199O3, interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zg2.k2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C87286m2.m274149q(str, str2, interfaceC53449i1, function0, function02, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: p */
    public static final InterfaceC53418c0 m274148p(InterfaceC84103o0 interfaceC84103o0, InterfaceC53449i1 interfaceC53449i1, C2749h3 c2749h3, String str, String str2, Function0 function0, Function0 function02, C53423d0 DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        C84086k.m264625d(interfaceC84103o0, null, null, new a(interfaceC53449i1, c2749h3, str, str2, function0, function02, null), 3, null);
        return new b(function0);
    }

    /* renamed from: q */
    public static final Unit m274149q(String str, String str2, InterfaceC53449i1 interfaceC53449i1, Function0 function0, Function0 function02, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m274147o(str, str2, interfaceC53449i1, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}

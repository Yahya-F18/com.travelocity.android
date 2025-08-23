package ah2;

import a03.InterfaceC0087n;
import android.content.res.Resources;
import android.view.View;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.flights.shared.FlightsConstants;
import du3.C23268a;
import fg2.InterfaceC27251x;
import jr3.C37921a;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.PropertySearchCriteriaInput;
import md0.ShoppingContextInput;
import org.jetbrains.annotations.NotNull;
import p302hy.PropertyMapQuery;
import p662v4.C77246a;
import rf2.AbstractC65356c0;
import rz2.C66892f0;
import rz2.C66903q;
import tz2.AbstractC74583o;
import uz2.AbstractC76863d;
import w12.EnumC78671a;
import xv3.InterfaceC84103o0;

/* compiled from: LocationSummary.kt */
@Metadata(m122959d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0090\u0001\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u000e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00052\u0006\u0010\t\u001a\u00020\b2\u0016\b\u0002\u0010\r\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0018\u00010\n2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u00052#\b\u0002\u0010\u0014\u001a\u001d\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u00150\u0010H\u0001¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u008e\u0001\u0010\u0018\u001a\u00020\u00152\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u000e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00052\u0014\u0010\r\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\b2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u00052#\b\u0002\u0010\u0014\u001a\u001d\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u00150\u0010H\u0003¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0080\u0001\u0010#\u001a\u00020\u00152\u0006\u0010\u0004\u001a\u00020\u00022\u000e\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u000b2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\b\u0002\u0010\u001f\u001a\u00020\u001e2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00150 2!\u0010\u0014\u001a\u001d\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u00150\u00102\u0010\b\u0002\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010 H\u0007¢\u0006\u0004\b#\u0010$\u001a\u008a\u0001\u0010%\u001a\u00020\u00152\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u000e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00052\u000e\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u00052\u0006\u0010\t\u001a\u00020\b2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00150 2!\u0010\u0014\u001a\u001d\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u00150\u00102\u0010\b\u0002\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010 H\u0007¢\u0006\u0004\b%\u0010&\u001aZ\u0010)\u001a\u00020\u00152\u0006\u0010(\u001a\u00020'2!\u0010\u0014\u001a\u001d\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u00150\u00102\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00150 2\u0010\b\u0002\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010 H\u0000¢\u0006\u0004\b)\u0010*\u001aO\u0010-\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u000b0\n2\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010,\u001a\u00020+2\u000e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00052\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u0005H\u0007¢\u0006\u0004\b-\u0010.\u001a\u000f\u0010/\u001a\u00020\u001eH\u0003¢\u0006\u0004\b/\u00100¨\u00061"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "propertyId", "propertyName", "Lma/w0;", "Lmd0/w23;", "searchCriteria", "Lah2/r0;", "propertySummaryConfigData", "Ln0/d3;", "Luz2/d;", "Lnk/b$b;", "productState", "Lmd0/db3;", FlightsConstants.SHOPPING_CONTEXT, "Lkotlin/Function1;", "Lrf2/c0;", "Lkotlin/ParameterName;", "name", "propertyInteraction", "", "u", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/String;Lma/w0;Lah2/r0;Ln0/d3;Lma/w0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "x", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/String;Lma/w0;Ln0/d3;Lah2/r0;Lma/w0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lhy/a$c;", "mapData", "Lah2/k0;", "mapConfigData", "", "hideActions", "Lkotlin/Function0;", "onCloseClicked", "onPropertyDetailsClicked", "r", "(Ljava/lang/String;Luz2/d;Lah2/k0;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "n", "(Ljava/lang/String;Ljava/lang/String;Lma/w0;Lma/w0;Lah2/r0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Lfg2/x;", "interaction", "F", "(Lfg2/x;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "Lmd0/u40;", "context", "E", "(Ljava/lang/String;Lmd0/u40;Lma/w0;Lma/w0;Landroidx/compose/runtime/a;II)Ln0/d3;", "G", "(Landroidx/compose/runtime/a;I)Z", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ah2.j0 */
/* loaded from: classes19.dex */
public final class C0925j0 {

    /* compiled from: LocationSummary.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ah2.j0$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f4523d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<PropertyMapQuery.Data>> f4524e;

        /* renamed from: f */
        public final /* synthetic */ LodgingPropertySummaryConfigData f4525f;

        /* renamed from: g */
        public final /* synthetic */ boolean f4526g;

        /* renamed from: h */
        public final /* synthetic */ Function0<Unit> f4527h;

        /* renamed from: i */
        public final /* synthetic */ Function1<AbstractC65356c0, Unit> f4528i;

        /* renamed from: j */
        public final /* synthetic */ Function0<Unit> f4529j;

        /* JADX WARN: Multi-variable type inference failed */
        public a(String str, InterfaceC53426d3<? extends AbstractC76863d<PropertyMapQuery.Data>> interfaceC53426d3, LodgingPropertySummaryConfigData lodgingPropertySummaryConfigData, boolean z14, Function0<Unit> function0, Function1<? super AbstractC65356c0, Unit> function1, Function0<Unit> function02) {
            this.f4523d = str;
            this.f4524e = interfaceC53426d3;
            this.f4525f = lodgingPropertySummaryConfigData;
            this.f4526g = z14;
            this.f4527h = function0;
            this.f4528i = function1;
            this.f4529j = function02;
        }

        /* renamed from: a */
        public final void m2879a(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1253275426, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertysummary.LaunchMapsOverlay.<anonymous> (LocationSummary.kt:213)");
            }
            C0925j0.m2870r(this.f4523d, this.f4524e.getValue(), this.f4525f.getMapConfigData(), this.f4526g, this.f4527h, this.f4528i, this.f4529j, interfaceC3048a, AbstractC76863d.f311893d << 3, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m2879a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LocationSummary.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertydetails.propertysummary.LocationSummaryKt$LocationMapDialogContent$1$1", m123675f = "LocationSummary.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: ah2.j0$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f4530d;

        /* renamed from: e */
        public final /* synthetic */ View f4531e;

        /* renamed from: f */
        public final /* synthetic */ String f4532f;

        /* renamed from: g */
        public final /* synthetic */ String f4533g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(View view, String str, String str2, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f4531e = view;
            this.f4532f = str;
            this.f4533g = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f4531e, this.f4532f, this.f4533g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f4530d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f4531e.announceForAccessibility(C37921a.m113653e(this.f4532f).m113662l("property", this.f4533g).m113657b());
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: LocationSummary.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertydetails.propertysummary.LocationSummaryKt$getMapState$1$1", m123675f = "LocationSummary.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: ah2.j0$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f4534d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<PropertyMapQuery.Data> f4535e;

        /* renamed from: f */
        public final /* synthetic */ PropertyMapQuery f4536f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InterfaceC0087n<PropertyMapQuery.Data> interfaceC0087n, PropertyMapQuery c33281a, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f4535e = interfaceC0087n;
            this.f4536f = c33281a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f4535e, this.f4536f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f4534d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC0087n.a.m243a(this.f4535e, this.f4536f, null, null, false, 14, null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: A */
    public static final Unit m2846A(InterfaceC53449i1 interfaceC53449i1) {
        interfaceC53449i1.setValue(Boolean.FALSE);
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final Unit m2847B(Modifier modifier, String str, String str2, AbstractC46506w0 abstractC46506w0, InterfaceC53426d3 interfaceC53426d3, LodgingPropertySummaryConfigData lodgingPropertySummaryConfigData, AbstractC46506w0 abstractC46506w02, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m2876x(modifier, str, str2, abstractC46506w0, interfaceC53426d3, lodgingPropertySummaryConfigData, abstractC46506w02, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m2848C(AbstractC65356c0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m2849D(InterfaceC53449i1 interfaceC53449i1) {
        interfaceC53449i1.setValue(Boolean.TRUE);
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: E */
    public static final InterfaceC53426d3<AbstractC76863d<PropertyMapQuery.Data>> m2850E(@NotNull String propertyId, ContextInput contextInput, @NotNull AbstractC46506w0<PropertySearchCriteriaInput> searchCriteria, AbstractC46506w0<ShoppingContextInput> abstractC46506w0, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Intrinsics.checkNotNullParameter(propertyId, "propertyId");
        Intrinsics.checkNotNullParameter(searchCriteria, "searchCriteria");
        interfaceC3048a.mo12271u(1932414921);
        if ((i15 & 2) != 0) {
            contextInput = C66892f0.m209675E(interfaceC3048a, 0);
        }
        if ((i15 & 8) != 0) {
            abstractC46506w0 = AbstractC46506w0.a.f186573b;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(1932414921, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertysummary.getMapState (LocationSummary.kt:260)");
        }
        interfaceC3048a.mo12271u(-2085250127);
        boolean zMo12268t = ((((i14 & 14) ^ 6) > 4 && interfaceC3048a.mo12268t(propertyId)) || (i14 & 6) == 4) | interfaceC3048a.mo12268t(searchCriteria) | interfaceC3048a.mo12268t(contextInput);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new PropertyMapQuery(contextInput, propertyId, searchCriteria, abstractC46506w0);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        PropertyMapQuery c33281a = (PropertyMapQuery) objMo12199O;
        interfaceC3048a.mo12262r();
        InterfaceC0087n interfaceC0087nM209701z = C66892f0.m209701z(null, false, false, c33281a.toString(), interfaceC3048a, 0, 7);
        interfaceC3048a.mo12271u(-2085236857);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(interfaceC0087nM209701z) | interfaceC3048a.mo12203Q(c33281a);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O2 = new c(interfaceC0087nM209701z, c33281a, null);
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        interfaceC3048a.mo12262r();
        C90423g0.m167427g(c33281a, (Function2) objMo12199O2, interfaceC3048a, 0);
        InterfaceC53426d3<AbstractC76863d<PropertyMapQuery.Data>> interfaceC53426d3M242495c = C77246a.m242495c(interfaceC0087nM209701z.getState(), null, null, null, interfaceC3048a, 0, 7);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC53426d3M242495c;
    }

    /* renamed from: F */
    public static final void m2851F(@NotNull InterfaceC27251x interaction, @NotNull Function1<? super AbstractC65356c0, Unit> propertyInteraction, @NotNull Function0<Unit> onCloseClicked, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        Intrinsics.checkNotNullParameter(propertyInteraction, "propertyInteraction");
        Intrinsics.checkNotNullParameter(onCloseClicked, "onCloseClicked");
        if (interaction instanceof InterfaceC27251x.e) {
            propertyInteraction.invoke(AbstractC65356c0.c.f261884a);
            return;
        }
        if (interaction instanceof InterfaceC27251x.c) {
            onCloseClicked.invoke();
            return;
        }
        if (interaction instanceof InterfaceC27251x.LodgingCardLinkClicked) {
            propertyInteraction.invoke(new AbstractC65356c0.PropertyMapLinkClicked(((InterfaceC27251x.LodgingCardLinkClicked) interaction).getUrl()));
            return;
        }
        if (interaction instanceof InterfaceC27251x.a) {
            onCloseClicked.invoke();
        } else {
            if (!(interaction instanceof InterfaceC27251x.d)) {
                throw new NoWhenBranchMatchedException();
            }
            if (function0 != null) {
                function0.invoke();
            }
        }
    }

    /* renamed from: G */
    public static final boolean m2852G(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1218055997);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1218055997, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertysummary.isProximityEnabled (LocationSummary.kt:285)");
        }
        boolean zIsVariant1 = ((AbstractC74583o) interfaceC3048a.mo12231e(C66903q.m209714M())).resolveExperiment(EnumC78671a.f322568s3.getId()).isVariant1();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return zIsVariant1;
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:155:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0142  */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m2866n(@org.jetbrains.annotations.NotNull final java.lang.String r27, @org.jetbrains.annotations.NotNull final java.lang.String r28, @org.jetbrains.annotations.NotNull final ma.AbstractC46506w0<md0.PropertySearchCriteriaInput> r29, @org.jetbrains.annotations.NotNull final ma.AbstractC46506w0<md0.ShoppingContextInput> r30, @org.jetbrains.annotations.NotNull final ah2.LodgingPropertySummaryConfigData r31, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r32, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super rf2.AbstractC65356c0, kotlin.Unit> r33, kotlin.jvm.functions.Function0<kotlin.Unit> r34, androidx.compose.runtime.InterfaceC3048a r35, final int r36, final int r37) {
        /*
            Method dump skipped, instructions count: 708
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ah2.C0925j0.m2866n(java.lang.String, java.lang.String, ma.w0, ma.w0, ah2.r0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: o */
    public static final Unit m2867o(Function1 function1) {
        function1.invoke(AbstractC65356c0.d.f261885a);
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m2868p(Function1 function1, Function0 function0, Function0 function02) {
        m2851F(InterfaceC27251x.a.f99741a, function1, function0, function02);
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m2869q(String str, String str2, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, LodgingPropertySummaryConfigData lodgingPropertySummaryConfigData, Function0 function0, Function1 function1, Function0 function02, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m2866n(str, str2, abstractC46506w0, abstractC46506w02, lodgingPropertySummaryConfigData, function0, function1, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:150:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x010c  */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m2870r(@org.jetbrains.annotations.NotNull final java.lang.String r19, @org.jetbrains.annotations.NotNull final uz2.AbstractC76863d<p302hy.PropertyMapQuery.Data> r20, ah2.LodgingMapConfigData r21, boolean r22, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r23, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super rf2.AbstractC65356c0, kotlin.Unit> r24, kotlin.jvm.functions.Function0<kotlin.Unit> r25, androidx.compose.runtime.InterfaceC3048a r26, final int r27, final int r28) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 643
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ah2.C0925j0.m2870r(java.lang.String, uz2.d, ah2.k0, boolean, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: s */
    public static final Unit m2871s(Function1 function1, Function0 function0, Function0 function02, InterfaceC27251x it) {
        Intrinsics.checkNotNullParameter(it, "it");
        m2851F(it, function1, function0, function02);
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m2872t(String str, AbstractC76863d abstractC76863d, LodgingMapConfigData lodgingMapConfigData, boolean z14, Function0 function0, Function1 function1, Function0 function02, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m2870r(str, abstractC76863d, lodgingMapConfigData, z14, function0, function1, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:124:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0111  */
    /* renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m2873u(androidx.compose.p019ui.Modifier r17, @org.jetbrains.annotations.NotNull final java.lang.String r18, @org.jetbrains.annotations.NotNull final java.lang.String r19, @org.jetbrains.annotations.NotNull final ma.AbstractC46506w0<md0.PropertySearchCriteriaInput> r20, @org.jetbrains.annotations.NotNull final ah2.LodgingPropertySummaryConfigData r21, kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<p449nk.ProductLocationQuery.Data>> r22, ma.AbstractC46506w0<md0.ShoppingContextInput> r23, kotlin.jvm.functions.Function1<? super rf2.AbstractC65356c0, kotlin.Unit> r24, androidx.compose.runtime.InterfaceC3048a r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 445
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ah2.C0925j0.m2873u(androidx.compose.ui.Modifier, java.lang.String, java.lang.String, ma.w0, ah2.r0, n0.d3, ma.w0, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: v */
    public static final Unit m2874v(AbstractC65356c0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m2875w(Modifier modifier, String str, String str2, AbstractC46506w0 abstractC46506w0, LodgingPropertySummaryConfigData lodgingPropertySummaryConfigData, InterfaceC53426d3 interfaceC53426d3, AbstractC46506w0 abstractC46506w02, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m2873u(modifier, str, str2, abstractC46506w0, lodgingPropertySummaryConfigData, interfaceC53426d3, abstractC46506w02, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:152:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x010c  */
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m2876x(androidx.compose.p019ui.Modifier r31, final java.lang.String r32, final java.lang.String r33, final ma.AbstractC46506w0<md0.PropertySearchCriteriaInput> r34, final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<p449nk.ProductLocationQuery.Data>> r35, final ah2.LodgingPropertySummaryConfigData r36, ma.AbstractC46506w0<md0.ShoppingContextInput> r37, kotlin.jvm.functions.Function1<? super rf2.AbstractC65356c0, kotlin.Unit> r38, androidx.compose.runtime.InterfaceC3048a r39, final int r40, final int r41) {
        /*
            Method dump skipped, instructions count: 734
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ah2.C0925j0.m2876x(androidx.compose.ui.Modifier, java.lang.String, java.lang.String, ma.w0, n0.d3, ah2.r0, ma.w0, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: y */
    public static final Unit m2877y() {
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m2878z(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }
}

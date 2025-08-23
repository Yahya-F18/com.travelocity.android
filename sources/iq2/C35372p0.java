package iq2;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.C3143y;
import androidx.compose.p019ui.focus.InterfaceC3127m;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18439k0;
import com.expediagroup.egds.components.core.composables.C18448p;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.FilterValue;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.SuggestionV4;
import com.p063eg.shareduicomponents.searchtools.forms.lodging.p066v2.state.LodgingFocusTriggerRequester;
import du3.C23268a;
import ep2.C25398c;
import hq2.InterfaceC32733l;
import hq2.LodgingDateSelectorState;
import hq2.LodgingLocationState;
import hq2.LodgingSearchFormUIState;
import hq2.LodgingTravelerSelectorState;
import hq2.SoftPackagesState;
import hq2.ValuePropsState;
import io.ably.lib.transport.Defaults;
import iq2.C35372p0;
import j10.EgdsSearchFormDatePickerField;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C73824t;
import kotlin.C85836m1;
import kotlin.C90407h;
import kotlin.C90423g0;
import kotlin.C90449p;
import kotlin.C90450v;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import md0.kl0;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import n10.EgdsSearchFormLocationField;
import org.jetbrains.annotations.NotNull;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p689w1.C78665b;
import p689w1.EnumC78664a;
import q10.EGDSBasicCheckBoxFragment;
import q10.EgdsSearchFormTravelersField;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qc3.EnumC62201c;
import uo2.C76118a;
import xv3.C84143y0;
import xv3.InterfaceC84103o0;
import yp2.C85878g;
import yp2.C85881j;
import z10.SearchFormMessagingFragment;
import zc3.AbstractC87105b;

/* compiled from: LodgingSearchFormContent.kt */
@Metadata(m122959d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\u001a+\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001a+\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0003¢\u0006\u0004\b\n\u0010\u000b\u001a+\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0003¢\u0006\u0004\b\u000e\u0010\u000f\u001a+\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00102\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0003¢\u0006\u0004\b\u0012\u0010\u0013\u001a'\u0010\u0018\u001a\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u0016H\u0003¢\u0006\u0004\b\u0018\u0010\u0019\u001a'\u0010 \u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0003¢\u0006\u0004\b \u0010!\u001a=\u0010(\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\"2\u0006\u0010%\u001a\u00020$2\b\b\u0002\u0010'\u001a\u00020&2\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0003¢\u0006\u0004\b(\u0010)\u001a;\u0010,\u001a\u00020\u00042\u0006\u0010+\u001a\u00020*2\u0006\u0010\u0001\u001a\u00020\"2\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010'\u001a\u00020&H\u0003¢\u0006\u0004\b,\u0010-\u001a3\u0010/\u001a\u00020\u00042\u0006\u0010.\u001a\u00020*2\u0006\u0010\u0001\u001a\u00020\"2\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0003¢\u0006\u0004\b/\u00100¨\u00061"}, m122960d2 = {"Lhq2/p;", "state", "Lkotlin/Function1;", "Lhq2/l;", "", "internalAction", "D", "(Lhq2/p;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lhq2/t;", "travelerState", "Q", "(Lhq2/t;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lhq2/a;", "dateSelectorState", "s", "(Lhq2/a;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lhq2/h;", "locationState", "A", "(Lhq2/h;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/FilterValue;", "filter", "Lkotlin/Function0;", "clearFilter", "I", "(Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/FilterValue;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "", "header", "Landroidx/compose/foundation/layout/f1;", "paddingValues", "Lcom/eg/shareduicomponents/searchtools/forms/lodging/v2/state/LodgingFocusTriggerRequester;", "focusTriggerRequester", "y", "(Ljava/lang/String;Landroidx/compose/foundation/layout/f1;Lcom/eg/shareduicomponents/searchtools/forms/lodging/v2/state/LodgingFocusTriggerRequester;Landroidx/compose/runtime/a;I)V", "Lhq2/v;", "softPackagesState", "Lhq2/w;", "valuePropsState", "Ll2/h;", "verticalPadding", "G", "(Lhq2/v;Lhq2/w;FLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "", "shouldDisplayLocationField", "L", "(ZLhq2/v;Lkotlin/jvm/functions/Function1;FLandroidx/compose/runtime/a;I)V", "shouldDisplay", Defaults.ABLY_VERSION_PARAM, "(ZLhq2/v;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "search-tools_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: iq2.p0 */
/* loaded from: classes2.dex */
public final class C35372p0 {

    /* compiled from: LodgingSearchFormContent.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.searchtools.forms.lodging.v2.ui.LodgingSearchFormContentKt$DatePickerFiledInternal$1$1", m123675f = "LodgingSearchFormContent.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: iq2.p0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f135126d;

        /* renamed from: e */
        public final /* synthetic */ Function1<InterfaceC32733l, Unit> f135127e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Function1<? super InterfaceC32733l, Unit> function1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f135127e = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f135127e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f135126d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f135127e.invoke(new InterfaceC32733l.h());
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: LodgingSearchFormContent.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.searchtools.forms.lodging.v2.ui.LodgingSearchFormContentKt$ErrorSummaryFiledInternal$1$1", m123675f = "LodgingSearchFormContent.kt", m123676l = {OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SHOW_PC_CALLED}, m123677m = "invokeSuspend")
    /* renamed from: iq2.p0$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f135128d;

        /* renamed from: e */
        public final /* synthetic */ LodgingFocusTriggerRequester f135129e;

        /* renamed from: f */
        public final /* synthetic */ String f135130f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC3127m f135131g;

        /* renamed from: h */
        public final /* synthetic */ C3143y f135132h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(LodgingFocusTriggerRequester lodgingFocusTriggerRequester, String str, InterfaceC3127m interfaceC3127m, C3143y c3143y, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f135129e = lodgingFocusTriggerRequester;
            this.f135130f = str;
            this.f135131g = interfaceC3127m;
            this.f135132h = c3143y;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f135129e, this.f135130f, this.f135131g, this.f135132h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f135128d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                if (this.f135129e.getShouldFocus() && this.f135130f.length() > 0) {
                    InterfaceC3127m.m13023e(this.f135131g, false, 1, null);
                    this.f135128d = 1;
                    if (C84143y0.m264760b(500L, this) == objM68194g) {
                        return objM68194g;
                    }
                }
                return Unit.f159932a;
            }
            if (i14 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C73824t.m232878j(this.f135132h);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: LodgingSearchFormContent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: iq2.p0$c */
    public static final class c implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f135133d;

        /* renamed from: e */
        public final /* synthetic */ String f135134e;

        /* renamed from: f */
        public final /* synthetic */ ValuePropsState f135135f;

        /* renamed from: g */
        public final /* synthetic */ Function1<InterfaceC32733l, Unit> f135136g;

        /* renamed from: h */
        public final /* synthetic */ SoftPackagesState f135137h;

        /* renamed from: i */
        public final /* synthetic */ float f135138i;

        /* JADX WARN: Multi-variable type inference failed */
        public c(String str, String str2, ValuePropsState valuePropsState, Function1<? super InterfaceC32733l, Unit> function1, SoftPackagesState softPackagesState, float f14) {
            this.f135133d = str;
            this.f135134e = str2;
            this.f135135f = valuePropsState;
            this.f135136g = function1;
            this.f135137h = softPackagesState;
            this.f135138i = f14;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m105718h(String str, InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241632d0(semantics, str);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m105719g(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) {
            float f14;
            Modifier.Companion companion;
            ValuePropsState valuePropsState;
            Function1<InterfaceC32733l, Unit> function1;
            SoftPackagesState softPackagesState;
            Function1<InterfaceC32733l, Unit> function12;
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2080925748, i14, -1, "com.eg.shareduicomponents.searchtools.forms.lodging.v2.ui.PackageValuePropsComponent.<anonymous>.<anonymous> (LodgingSearchFormContent.kt:238)");
            }
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3070c.c cVarM12806i = companion2.m12806i();
            Modifier.Companion companion3 = Modifier.INSTANCE;
            Modifier modifierM7574i = C2043r1.m7574i(C2043r1.m7573h(companion3, 0.0f, 1, null), C85881j.m269684f(interfaceC3048a, 0));
            String str = this.f135133d;
            String str2 = this.f135134e;
            ValuePropsState valuePropsState2 = this.f135135f;
            Function1<InterfaceC32733l, Unit> function13 = this.f135136g;
            SoftPackagesState softPackagesState2 = this.f135137h;
            float f15 = this.f135138i;
            C2008g c2008g = C2008g.f10113a;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), cVarM12806i, interfaceC3048a, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7574i);
            InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion4.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion4.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion4.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            interfaceC3048a.mo12271u(-2014680602);
            if (str == null || StringsKt.m130339n0(str)) {
                f14 = f15;
                companion = companion3;
                valuePropsState = valuePropsState2;
                function1 = function13;
                softPackagesState = softPackagesState2;
            } else {
                Modifier modifierM15206a = C3519q2.m15206a(companion3, "PackageValuePropsIllustration");
                AbstractC62206h.Remote remote = new AbstractC62206h.Remote(str, false, null, false, 6, null);
                C18518c c18518c = C18518c.f60317a;
                int i15 = C18518c.f60318b;
                valuePropsState = valuePropsState2;
                softPackagesState = softPackagesState2;
                f14 = f15;
                companion = companion3;
                function1 = function13;
                C18399a0.m45666b(remote, modifierM15206a, str2, new AbstractC62205g.SizeValue(c18518c.m48354f2(interfaceC3048a, i15), c18518c.m48354f2(interfaceC3048a, i15), null), null, null, EnumC62201c.f247586d, 0, false, null, null, null, null, interfaceC3048a, 1572912, 0, 8112);
            }
            interfaceC3048a.mo12262r();
            Modifier.Companion companion5 = companion;
            C2049t1.m7612a(C2043r1.m7557A(companion5, C18518c.f60317a.m48120B5(interfaceC3048a, C18518c.f60318b)), interfaceC3048a, 0);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7421b(), companion2.m12808k(), interfaceC3048a, 6);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, companion5);
            Function0<InterfaceC3377c> function0M14357a2 = companion4.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a2);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion4.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion4.m14362f());
            C2044s c2044s = C2044s.f10280a;
            SearchFormMessagingFragment valuePropsMessage = valuePropsState.getValuePropsMessage();
            final String primary = valuePropsMessage != null ? valuePropsMessage.getPrimary() : null;
            if (primary != null) {
                interfaceC3048a.mo12271u(-1567873338);
                interfaceC3048a.mo12271u(-743309560);
                boolean zMo12268t = interfaceC3048a.mo12268t(primary);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: iq2.q0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C35372p0.c.m105718h(primary, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C18465v0.m46468a(primary, new AbstractC52073a.c(EnumC52076d.f208150g, null, 0, null, 14, null), C3519q2.m15206a(C77028m.m241498f(companion5, false, (Function1) objMo12199O, 1, null), "PackagesValuePropsHeadingText"), 0, 0, null, interfaceC3048a, AbstractC52073a.c.f208127f << 3, 56);
                interfaceC3048a.mo12262r();
                function12 = function1;
            } else if (valuePropsState.getValuePropsLegalTextState() != null) {
                interfaceC3048a.mo12271u(-1567385119);
                function12 = function1;
                C85836m1.m269426i(valuePropsState.getValuePropsLegalTextState(), C76118a.m238297j(interfaceC3048a, 0), function12, interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
            } else {
                function12 = function1;
                interfaceC3048a.mo12271u(-1567084326);
                interfaceC3048a.mo12262r();
            }
            C35372p0.m105682L(false, softPackagesState, function12, f14, interfaceC3048a, 6);
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m105719g(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final void m105671A(final LodgingLocationState lodgingLocationState, final Function1<? super InterfaceC32733l, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1465541874);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(lodgingLocationState) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1465541874, i15, -1, "com.eg.shareduicomponents.searchtools.forms.lodging.v2.ui.LocationFieldInternal (LodgingSearchFormContent.kt:160)");
            }
            EgdsSearchFormLocationField locationField = lodgingLocationState.getLocationField();
            final InterfaceC32733l interfaceC32733l = locationField != null ? Intrinsics.m123810e(C85878g.m269628k(locationField), Boolean.FALSE) : false ? InterfaceC32733l.y.f123152a : InterfaceC32733l.n.f123138a;
            interfaceC3048aMo12172C.mo12271u(1986605192);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC32733l) | ((i15 & 112) == 32);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: iq2.j0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C35372p0.m105672B(function1, interfaceC32733l);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            Function0 function0 = (Function0) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            C90407h.m82683d(function0, lodgingLocationState.getLocationField(), lodgingLocationState.getShowErrorMessage() ? lodgingLocationState.getErrorMessage() : "", C3519q2.m15206a(Modifier.INSTANCE, "SearchFormLocationField"), false, false, interfaceC3048aMo12172C, 3072, 48);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: iq2.k0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C35372p0.m105673C(lodgingLocationState, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: B */
    public static final Unit m105672B(Function1 function1, InterfaceC32733l interfaceC32733l) {
        function1.invoke(interfaceC32733l);
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m105673C(LodgingLocationState lodgingLocationState, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m105671A(lodgingLocationState, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final void m105674D(@NotNull final LodgingSearchFormUIState state, @NotNull final Function1<? super InterfaceC32733l, Unit> internalAction, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final Function1<? super InterfaceC32733l, Unit> function1;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(internalAction, "internalAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2085989144);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(state) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(internalAction) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function1 = internalAction;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2085989144, i15, -1, "com.eg.shareduicomponents.searchtools.forms.lodging.v2.ui.LodgingSearchFormContent (LodgingSearchFormContent.kt:76)");
            }
            String errorMessage = state.getErrorMessage();
            LodgingFocusTriggerRequester focusTriggerRequester = state.getFocusTriggerRequester();
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            m105715y(errorMessage, C1998d1.m7342e(0.0f, c18518c.m48461s5(interfaceC3048aMo12172C, i16), 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i16), 5, null), focusTriggerRequester, interfaceC3048aMo12172C, 0);
            int i17 = i15 & 112;
            m105671A(state.getLocation(), internalAction, interfaceC3048aMo12172C, i17);
            m105709s(state.getDateSelector(), internalAction, interfaceC3048aMo12172C, i17);
            m105687Q(state.getTravelerSelector(), internalAction, interfaceC3048aMo12172C, i17);
            interfaceC3048aMo12172C.mo12271u(-648545973);
            if (!state.getFormInput().getUsePlayback()) {
                SuggestionV4 suggestion = state.getLocation().getSuggestion();
                FilterValue filterValue = suggestion != null ? suggestion.getFilterValue() : null;
                interfaceC3048aMo12172C.mo12271u(-648542817);
                boolean z14 = i17 == 32;
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: iq2.x
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C35372p0.m105675E(internalAction);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                m105679I(filterValue, (Function0) objMo12199O, interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            if (state.getSoftPackages().getAddFlight() == null && state.getSoftPackages().getAddCar() == null && state.getSoftPackages().getAddHotel() == null) {
                function1 = internalAction;
            } else {
                float fM48120B5 = c18518c.m48120B5(interfaceC3048aMo12172C, i16);
                if (state.getValuePropsState().getValuePropsMessage() != null) {
                    interfaceC3048aMo12172C.mo12271u(1370385402);
                    m105677G(state.getSoftPackages(), state.getValuePropsState(), 0.0f, internalAction, interfaceC3048aMo12172C, (i15 << 6) & 7168, 4);
                    function1 = internalAction;
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    function1 = internalAction;
                    interfaceC3048aMo12172C.mo12271u(1370617747);
                    m105682L(true, state.getSoftPackages(), function1, fM48120B5, interfaceC3048aMo12172C, ((i15 << 3) & 896) | 6);
                    interfaceC3048aMo12172C.mo12262r();
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: iq2.g0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C35372p0.m105676F(state, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: E */
    public static final Unit m105675E(Function1 function1) {
        function1.invoke(InterfaceC32733l.a.f123118a);
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final Unit m105676F(LodgingSearchFormUIState lodgingSearchFormUIState, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m105674D(lodgingSearchFormUIState, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:99:? A[RETURN, SYNTHETIC] */
    /* renamed from: G */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m105677G(hq2.SoftPackagesState r23, final hq2.ValuePropsState r24, float r25, final kotlin.jvm.functions.Function1<? super hq2.InterfaceC32733l, kotlin.Unit> r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28, final int r29) {
        /*
            Method dump skipped, instructions count: 466
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: iq2.C35372p0.m105677G(hq2.v, hq2.w, float, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: H */
    public static final Unit m105678H(SoftPackagesState softPackagesState, ValuePropsState valuePropsState, float f14, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m105677G(softPackagesState, valuePropsState, f14, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final void m105679I(final FilterValue filterValue, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1930797050);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(filterValue) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1930797050, i15, -1, "com.eg.shareduicomponents.searchtools.forms.lodging.v2.ui.PopularFilterPill (LodgingSearchFormContent.kt:178)");
            }
            if (filterValue != null) {
                int i16 = i15;
                String displayName = filterValue.getDisplayName();
                AbstractC87105b.a aVar = AbstractC87105b.a.f360154b;
                Modifier.Companion companion = Modifier.INSTANCE;
                C18518c c18518c = C18518c.f60317a;
                int i17 = C18518c.f60318b;
                Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7351n(companion, c18518c.m48144E5(interfaceC3048aMo12172C, i17), c18518c.m48120B5(interfaceC3048aMo12172C, i17), c18518c.m48144E5(interfaceC3048aMo12172C, i17), c18518c.m48120B5(interfaceC3048aMo12172C, i17)), "SearchFormPopularFilter");
                interfaceC3048aMo12172C.mo12271u(1809817914);
                boolean z14 = (i16 & 112) == 32;
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: iq2.m0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C35372p0.m105680J(function0);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C18439k0.m46044c(displayName, true, modifierM15206a, null, aVar, false, null, false, null, (Function0) objMo12199O, interfaceC3048aMo12172C, 24624, 488);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: iq2.n0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C35372p0.m105681K(filterValue, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: J */
    public static final Unit m105680J(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final Unit m105681K(FilterValue filterValue, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m105679I(filterValue, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final void m105682L(final boolean z14, final SoftPackagesState softPackagesState, final Function1<? super InterfaceC32733l, Unit> function1, final float f14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        C2038p1 c2038p1;
        Modifier.Companion companion;
        boolean z15;
        SoftPackagesState softPackagesState2;
        final Function1<? super InterfaceC32733l, Unit> function12;
        boolean z16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(784136498);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(softPackagesState) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12277w(f14) ? 2048 : 1024;
        }
        int i16 = i15;
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            softPackagesState2 = softPackagesState;
            z16 = z14;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(784136498, i16, -1, "com.eg.shareduicomponents.searchtools.forms.lodging.v2.ui.SoftPackagesComponent (LodgingSearchFormContent.kt:299)");
            }
            if (softPackagesState.getAddFlight() == null && softPackagesState.getAddCar() == null) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: iq2.a0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C35372p0.m105683M(z14, softPackagesState, function1, f14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            Modifier.Companion companion2 = Modifier.INSTANCE;
            C2008g c2008g = C2008g.f10113a;
            C2008g.m mVarM7427h = c2008g.m7427h();
            InterfaceC3070c.Companion companion3 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion3.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion2);
            InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion4.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion4.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion4.m14362f());
            C2044s c2044s = C2044s.f10280a;
            Modifier modifierM7574i = C2043r1.m7574i(C1998d1.m7350m(C2043r1.m7573h(companion2, 0.0f, 1, null), 0.0f, f14, 1, null), C85881j.m269683e(interfaceC3048aMo12172C, 0));
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), companion3.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7574i);
            Function0<InterfaceC3377c> function0M14357a2 = companion4.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion4.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion4.m14362f());
            C2038p1 c2038p12 = C2038p1.f10238a;
            EGDSBasicCheckBoxFragment addFlight = softPackagesState.getAddFlight();
            interfaceC3048aMo12172C.mo12271u(1542257952);
            if (addFlight == null) {
                softPackagesState2 = softPackagesState;
                function12 = function1;
                c2038p1 = c2038p12;
                companion = companion2;
                z15 = false;
            } else {
                String text = addFlight.getLabel().getText();
                EnumC78664a enumC78664aM247018a = C78665b.m247018a(addFlight.getState() == kl0.f194392g);
                interfaceC3048aMo12172C.mo12271u(-305492365);
                boolean z17 = (i16 & 896) == 256;
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (z17 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: iq2.b0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C35372p0.m105684N(function1, (EnumC78664a) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                c2038p1 = c2038p12;
                companion = companion2;
                z15 = false;
                softPackagesState2 = softPackagesState;
                function12 = function1;
                C18448p.m46206h(text, enumC78664aM247018a, (Function1) objMo12199O, InterfaceC2035o1.m7538e(c2038p12, companion2, 1.0f, false, 2, null), addFlight.getEnabled(), false, null, null, addFlight.getErrorMessage(), addFlight.getDescription(), interfaceC3048aMo12172C, 0, 224);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSBasicCheckBoxFragment addCar = softPackagesState2.getAddCar();
            interfaceC3048aMo12172C.mo12271u(1542284925);
            if (addCar != null) {
                String text2 = addCar.getLabel().getText();
                EnumC78664a enumC78664aM247018a2 = C78665b.m247018a(addCar.getState() == kl0.f194392g ? true : z15);
                interfaceC3048aMo12172C.mo12271u(-305465392);
                if ((i16 & 896) == 256) {
                    z15 = true;
                }
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (z15 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: iq2.c0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C35372p0.m105685O(function12, (EnumC78664a) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                C18448p.m46206h(text2, enumC78664aM247018a2, (Function1) objMo12199O2, InterfaceC2035o1.m7538e(c2038p1, companion, 1.0f, false, 2, null), addCar.getEnabled(), false, null, null, addCar.getErrorMessage(), addCar.getDescription(), interfaceC3048aMo12172C, 0, 224);
                Unit unit2 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            z16 = z14;
            m105712v(z16, softPackagesState2, function12, interfaceC3048aMo12172C, i16 & 1022);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            final boolean z18 = z16;
            final SoftPackagesState softPackagesState3 = softPackagesState2;
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: iq2.d0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C35372p0.m105686P(z18, softPackagesState3, function1, f14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: M */
    public static final Unit m105683M(boolean z14, SoftPackagesState softPackagesState, Function1 function1, float f14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m105682L(z14, softPackagesState, function1, f14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final Unit m105684N(Function1 function1, EnumC78664a toggleableState) {
        Intrinsics.checkNotNullParameter(toggleableState, "toggleableState");
        function1.invoke(new InterfaceC32733l.c(toggleableState == EnumC78664a.On ? kl0.f194392g : kl0.f194394i));
        return Unit.f159932a;
    }

    /* renamed from: O */
    public static final Unit m105685O(Function1 function1, EnumC78664a toggleableState) {
        Intrinsics.checkNotNullParameter(toggleableState, "toggleableState");
        function1.invoke(new InterfaceC32733l.b(toggleableState == EnumC78664a.On ? kl0.f194392g : kl0.f194394i));
        return Unit.f159932a;
    }

    /* renamed from: P */
    public static final Unit m105686P(boolean z14, SoftPackagesState softPackagesState, Function1 function1, float f14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m105682L(z14, softPackagesState, function1, f14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final void m105687Q(final LodgingTravelerSelectorState lodgingTravelerSelectorState, final Function1<? super InterfaceC32733l, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1675183506);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(lodgingTravelerSelectorState) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1675183506, i15, -1, "com.eg.shareduicomponents.searchtools.forms.lodging.v2.ui.TravelerSelectorFieldInternal (LodgingSearchFormContent.kt:120)");
            }
            interfaceC3048aMo12172C.mo12271u(927346218);
            boolean z14 = (i15 & 112) == 32;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: iq2.y
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C35372p0.m105688R(function1);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            Function0 function0 = (Function0) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            EgdsSearchFormTravelersField travelerSelectorField = lodgingTravelerSelectorState.getTravelerSelectorField();
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            C90450v.m232880b(function0, travelerSelectorField, C3519q2.m15206a(C1998d1.m7352o(companion, 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i16), 0.0f, c18518c.m48461s5(interfaceC3048aMo12172C, i16), 5, null), "SearchFormTravelerSelectorField"), lodgingTravelerSelectorState.getShowErrorMessage() ? lodgingTravelerSelectorState.getErrorMessage() : "", interfaceC3048aMo12172C, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: iq2.z
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C35372p0.m105689S(lodgingTravelerSelectorState, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: R */
    public static final Unit m105688R(Function1 function1) {
        function1.invoke(InterfaceC32733l.e0.f123127a);
        return Unit.f159932a;
    }

    /* renamed from: S */
    public static final Unit m105689S(LodgingTravelerSelectorState lodgingTravelerSelectorState, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m105687Q(lodgingTravelerSelectorState, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final void m105709s(final LodgingDateSelectorState lodgingDateSelectorState, final Function1<? super InterfaceC32733l, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1853002737);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(lodgingDateSelectorState) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1853002737, i15, -1, "com.eg.shareduicomponents.searchtools.forms.lodging.v2.ui.DatePickerFiledInternal (LodgingSearchFormContent.kt:138)");
            }
            Unit unit = Unit.f159932a;
            interfaceC3048aMo12172C.mo12271u(-1108074521);
            int i16 = i15 & 112;
            boolean z14 = i16 == 32;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new a(function1, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(unit, (Function2) objMo12199O, interfaceC3048aMo12172C, 6);
            interfaceC3048aMo12172C.mo12271u(-1108070626);
            boolean z15 = i16 == 32;
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: iq2.h0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C35372p0.m105710t(function1);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            Function0 function0 = (Function0) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            EgdsSearchFormDatePickerField datePickerField = lodgingDateSelectorState.getDatePickerField();
            String errorMessage = lodgingDateSelectorState.getErrorMessage();
            boolean showErrorMessage = lodgingDateSelectorState.getShowErrorMessage();
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            C90449p.m232852g(function0, datePickerField, errorMessage, showErrorMessage, C3519q2.m15206a(C1998d1.m7352o(companion, 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i17), 0.0f, c18518c.m48461s5(interfaceC3048aMo12172C, i17), 5, null), "SearchFormDataPickerField"), null, null, null, null, false, interfaceC3048aMo12172C, 0, 992);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: iq2.i0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C35372p0.m105711u(lodgingDateSelectorState, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: t */
    public static final Unit m105710t(Function1 function1) {
        function1.invoke(InterfaceC32733l.i.f123132a);
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m105711u(LodgingDateSelectorState lodgingDateSelectorState, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m105709s(lodgingDateSelectorState, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final void m105712v(final boolean z14, final SoftPackagesState softPackagesState, final Function1<? super InterfaceC32733l, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        LodgingLocationState originState;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-416773470);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(softPackagesState) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-416773470, i15, -1, "com.eg.shareduicomponents.searchtools.forms.lodging.v2.ui.DisplaySoftPackagesLocationField (LodgingSearchFormContent.kt:354)");
            }
            if (!z14) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: iq2.e0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C35372p0.m105713w(z14, softPackagesState, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            EGDSBasicCheckBoxFragment addFlight = softPackagesState.getAddFlight();
            if ((addFlight != null ? addFlight.getState() : null) == kl0.f194392g && (originState = softPackagesState.getOriginState()) != null) {
                m105671A(originState, function1, interfaceC3048aMo12172C, (i15 >> 3) & 112);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: iq2.f0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C35372p0.m105714x(z14, softPackagesState, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: w */
    public static final Unit m105713w(boolean z14, SoftPackagesState softPackagesState, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m105712v(z14, softPackagesState, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m105714x(boolean z14, SoftPackagesState softPackagesState, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m105712v(z14, softPackagesState, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final void m105715y(String str, final InterfaceC2006f1 interfaceC2006f1, LodgingFocusTriggerRequester lodgingFocusTriggerRequester, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Object bVar;
        final LodgingFocusTriggerRequester lodgingFocusTriggerRequester2;
        final String str2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(766737618);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(interfaceC2006f1) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(lodgingFocusTriggerRequester) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            str2 = str;
            lodgingFocusTriggerRequester2 = lodgingFocusTriggerRequester;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(766737618, i15, -1, "com.eg.shareduicomponents.searchtools.forms.lodging.v2.ui.ErrorSummaryFiledInternal (LodgingSearchFormContent.kt:203)");
            }
            InterfaceC3127m interfaceC3127m = (InterfaceC3127m) interfaceC3048aMo12172C.mo12231e(C3448c1.m14927h());
            interfaceC3048aMo12172C.mo12271u(1789653808);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new C3143y();
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            C3143y c3143y = (C3143y) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1789656303);
            int i16 = i15 & 14;
            boolean zMo12203Q = ((i15 & 896) == 256) | (i16 == 4) | interfaceC3048aMo12172C.mo12203Q(interfaceC3127m);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                bVar = new b(lodgingFocusTriggerRequester, str, interfaceC3127m, c3143y, null);
                lodgingFocusTriggerRequester2 = lodgingFocusTriggerRequester;
                str2 = str;
                interfaceC3048aMo12172C.mo12187I(bVar);
            } else {
                bVar = objMo12199O2;
                str2 = str;
                lodgingFocusTriggerRequester2 = lodgingFocusTriggerRequester;
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(lodgingFocusTriggerRequester2, (Function2) bVar, interfaceC3048aMo12172C, (i15 >> 6) & 14);
            C25398c.m75321c(str2, C1998d1.m7347j(Modifier.INSTANCE, interfaceC2006f1), c3143y, interfaceC3048aMo12172C, i16 | 384, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: iq2.o0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C35372p0.m105716z(str2, interfaceC2006f1, lodgingFocusTriggerRequester2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: z */
    public static final Unit m105716z(String str, InterfaceC2006f1 interfaceC2006f1, LodgingFocusTriggerRequester lodgingFocusTriggerRequester, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m105715y(str, interfaceC2006f1, lodgingFocusTriggerRequester, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}

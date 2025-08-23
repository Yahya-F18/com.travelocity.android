package kotlin;

import android.text.TextPaint;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2027m;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.InterfaceC2030n;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import ap2.C5050e;
import bp2.MonthlyPriceInsights;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18439k0;
import com.expediagroup.egds.components.core.composables.C18448p;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.components.core.composables.EGDSTypographyAttributes;
import com.expediagroup.egds.components.core.composables.flexbox.EGDSFlexBoxKt;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.p063eg.shareduicomponents.searchtools.forms.internal.fields.dateselector.state.FlexibleDatesContentState;
import cp2.LegalTextState;
import ge.EgdsBasicCheckBox;
import ge.EgdsToggleButton;
import ge.EgdsToggleButtonGroup;
import h10.EGDSDatePickerFlexibilityDatesContentFragment;
import h10.EGDSDatePickerFlexibleNightsFragment;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C72522f;
import kotlin.C85838n0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52077e;
import p396l2.C42759h;
import p396l2.InterfaceC42755d;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p689w1.EnumC78664a;
import re.EgdsBasicPillFragment;
import sa3.EnumC68129b;
import sa3.EnumC68130c;
import sa3.EnumC68131d;
import sa3.InterfaceC68132e;
import uo2.C76118a;
import x10.SearchFormPriceInsightsQuery;
import xb3.AbstractC82441k;
import zc3.AbstractC87105b;
import zo2.InterfaceC88096c;

/* compiled from: FlexibleDatesContent.kt */
@Metadata(m122959d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0081\u0001\u0010\u0015\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\n0\b2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0015\u0010\u0016\u001a3\u0010\u001b\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00042\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0003¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0017\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u0012H\u0003¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u0017\u0010 \u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u0012H\u0003¢\u0006\u0004\b \u0010\u001f\u001a9\u0010$\u001a\u00020\n2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!2\u0006\u0010\u0019\u001a\u00020\u00042\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0003¢\u0006\u0004\b$\u0010%\u001a[\u0010+\u001a\u00020\n2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020&0!2\u000e\u0010)\u001a\n\u0012\u0004\u0012\u00020(\u0018\u00010!2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u00042\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b2\b\b\u0002\u0010*\u001a\u00020\u000eH\u0003¢\u0006\u0004\b+\u0010,\u001a3\u0010-\u001a\b\u0012\u0004\u0012\u00020(0!2\u000e\u0010)\u001a\n\u0012\u0004\u0012\u00020(\u0018\u00010!2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020&0!H\u0002¢\u0006\u0004\b-\u0010.\u001a\u0017\u00100\u001a\u00020\u00122\u0006\u0010/\u001a\u00020&H\u0002¢\u0006\u0004\b0\u00101\u001a\u0017\u00103\u001a\u00020\n2\u0006\u00102\u001a\u00020\u0012H\u0003¢\u0006\u0004\b3\u0010\u001f\u001a+\u00104\u001a\u00020\n2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0003¢\u0006\u0004\b4\u00105\u001a)\u0010;\u001a\u00020:2\u0006\u00107\u001a\u0002062\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u00109\u001a\u000208H\u0003¢\u0006\u0004\b;\u0010<\u001a\u001f\u0010=\u001a\b\u0012\u0004\u0012\u00020(0!*\b\u0012\u0004\u0012\u00020&0!H\u0002¢\u0006\u0004\b=\u0010>¨\u0006?"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lh10/k;", "content", "Lcom/eg/shareduicomponents/searchtools/forms/internal/fields/dateselector/state/FlexibleDatesContentState;", "flexibleDatesState", "Lcp2/h;", "legalTextState", "Lkotlin/Function1;", "Lzo2/c;", "", "flexibleDatesAction", "", "legalTextAction", "", "monthlyPriceInsightsEnabled", "Lbp2/f;", "monthlyPriceInsights", "", "submitButtonText", "isFullScreen", "m", "(Landroidx/compose/ui/Modifier;Lh10/k;Lcom/eg/shareduicomponents/searchtools/forms/internal/fields/dateselector/state/FlexibleDatesContentState;Lcp2/h;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZLbp2/f;Ljava/lang/String;ZLandroidx/compose/runtime/a;II)V", "Lge/u;", "checkbox", "state", "action", "p", "(Lge/u;Lcom/eg/shareduicomponents/searchtools/forms/internal/fields/dateselector/state/FlexibleDatesContentState;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", TextNodeElement.JSON_PROPERTY_TEXT, "w", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "t", "", "Lh10/r$b;", "nights", "B", "(Ljava/util/List;Lcom/eg/shareduicomponents/searchtools/forms/internal/fields/dateselector/state/FlexibleDatesContentState;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lge/xa$a;", "monthOptions", "Lx10/c$f;", "monthPriceInsightsOptions", "isPriceLoading", "r", "(Ljava/util/List;Ljava/util/List;ZLcom/eg/shareduicomponents/searchtools/forms/internal/fields/dateselector/state/FlexibleDatesContentState;Lkotlin/jvm/functions/Function1;ZLandroidx/compose/runtime/a;II)V", "N", "(Ljava/util/List;Ljava/util/List;)Ljava/util/List;", "monthOption", "L", "(Lge/xa$a;)Ljava/lang/String;", "heading", "z", "D", "(Lkotlin/jvm/functions/Function1;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "Ll2/d;", "localDensity", "", OTUXParamsKeys.OT_UX_WIDTH, "Ll2/h;", "M", "(Ll2/d;Lge/u;FLandroidx/compose/runtime/a;I)F", "O", "(Ljava/util/List;)Ljava/util/List;", "search-tools_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: yo2.n0 */
/* loaded from: classes2.dex */
public final class C85838n0 {

    /* compiled from: FlexibleDatesContent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yo2.n0$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<EGDSDatePickerFlexibleNightsFragment.Option> f353948d;

        /* renamed from: e */
        public final /* synthetic */ FlexibleDatesContentState f353949e;

        /* renamed from: f */
        public final /* synthetic */ Function1<InterfaceC88096c, Unit> f353950f;

        /* JADX WARN: Multi-variable type inference failed */
        public a(List<EGDSDatePickerFlexibleNightsFragment.Option> list, FlexibleDatesContentState flexibleDatesContentState, Function1<? super InterfaceC88096c, Unit> function1) {
            this.f353948d = list;
            this.f353949e = flexibleDatesContentState;
            this.f353950f = function1;
        }

        /* renamed from: a */
        public final void m269471a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-347966252, i14, -1, "com.eg.shareduicomponents.searchtools.forms.internal.fields.dateselector.FlexibleDatesContent.<anonymous>.<anonymous>.<anonymous> (FlexibleDatesContent.kt:127)");
            }
            C85838n0.m269431B(this.f353948d, this.f353949e, this.f353950f, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m269471a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: FlexibleDatesContent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yo2.n0$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<EgdsToggleButtonGroup.Option> f353951d;

        /* renamed from: e */
        public final /* synthetic */ List<SearchFormPriceInsightsQuery.Option> f353952e;

        /* renamed from: f */
        public final /* synthetic */ boolean f353953f;

        /* renamed from: g */
        public final /* synthetic */ FlexibleDatesContentState f353954g;

        /* renamed from: h */
        public final /* synthetic */ Function1<InterfaceC88096c, Unit> f353955h;

        /* renamed from: i */
        public final /* synthetic */ MonthlyPriceInsights f353956i;

        /* JADX WARN: Multi-variable type inference failed */
        public b(List<EgdsToggleButtonGroup.Option> list, List<SearchFormPriceInsightsQuery.Option> list2, boolean z14, FlexibleDatesContentState flexibleDatesContentState, Function1<? super InterfaceC88096c, Unit> function1, MonthlyPriceInsights monthlyPriceInsights) {
            this.f353951d = list;
            this.f353952e = list2;
            this.f353953f = z14;
            this.f353954g = flexibleDatesContentState;
            this.f353955h = function1;
            this.f353956i = monthlyPriceInsights;
        }

        /* renamed from: a */
        public final void m269472a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1414101364, i14, -1, "com.eg.shareduicomponents.searchtools.forms.internal.fields.dateselector.FlexibleDatesContent.<anonymous>.<anonymous>.<anonymous> (FlexibleDatesContent.kt:163)");
            }
            C85838n0.m269462r(this.f353951d, this.f353952e, this.f353953f, this.f353954g, this.f353955h, this.f353956i.getIsLoading(), interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m269472a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: FlexibleDatesContent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: yo2.n0$c */
    public static final class c implements Function3<InterfaceC2030n, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC42755d f353957d;

        /* renamed from: e */
        public final /* synthetic */ EgdsBasicCheckBox f353958e;

        /* renamed from: f */
        public final /* synthetic */ FlexibleDatesContentState f353959f;

        /* renamed from: g */
        public final /* synthetic */ Function1<InterfaceC88096c, Unit> f353960g;

        /* JADX WARN: Multi-variable type inference failed */
        public c(InterfaceC42755d interfaceC42755d, EgdsBasicCheckBox egdsBasicCheckBox, FlexibleDatesContentState flexibleDatesContentState, Function1<? super InterfaceC88096c, Unit> function1) {
            this.f353957d = interfaceC42755d;
            this.f353958e = egdsBasicCheckBox;
            this.f353959f = flexibleDatesContentState;
            this.f353960g = function1;
        }

        /* renamed from: h */
        public static final Unit m269474h(Function1 function1, EnumC78664a it) {
            Intrinsics.checkNotNullParameter(it, "it");
            function1.invoke(new InterfaceC88096c.OnMustIncludeWeekendChanged(it));
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m269475g(InterfaceC2030n BoxWithConstraints, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            float fM134762p;
            Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
            if ((i14 & 6) == 0) {
                i15 = i14 | (interfaceC3048a.mo12268t(BoxWithConstraints) ? 4 : 2);
            } else {
                i15 = i14;
            }
            if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1844919709, i15, -1, "com.eg.shareduicomponents.searchtools.forms.internal.fields.dateselector.IncludeWeekendCheckbox.<anonymous> (FlexibleDatesContent.kt:200)");
            }
            float fM269442M = C85838n0.m269442M((InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g()), this.f353958e, this.f353957d.mo6765w1(BoxWithConstraints.mo7530f()), interfaceC3048a, 0);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            if (C42759h.m134761m(C42759h.m134762p(fM269442M - c18518c.m48112A5(interfaceC3048a, i16)), c18518c.m48461s5(interfaceC3048a, i16)) < 0) {
                interfaceC3048a.mo12271u(1166523282);
                fM134762p = c18518c.m48461s5(interfaceC3048a, i16);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(1166573347);
                fM134762p = C42759h.m134762p(fM269442M - c18518c.m48112A5(interfaceC3048a, i16));
                interfaceC3048a.mo12262r();
            }
            float f14 = fM134762p;
            String text = this.f353958e.getCheckboxLabel().getText();
            boolean zM123810e = Intrinsics.m123810e(this.f353959f.getIncludeWeekendEnabled(), Boolean.TRUE);
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7565I(C1998d1.m7352o(Modifier.INSTANCE, fM269442M, 0.0f, f14, 0.0f, 10, null), null, false, 3, null), "FlexibleDatesIncludeWeekendCheckbox");
            EnumC78664a mustIncludeWeekendState = this.f353959f.getMustIncludeWeekendState();
            interfaceC3048a.mo12271u(868932703);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f353960g);
            final Function1<InterfaceC88096c, Unit> function1 = this.f353960g;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: yo2.o0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C85838n0.c.m269474h(function1, (EnumC78664a) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C18448p.m46206h(text, mustIncludeWeekendState, (Function1) objMo12199O, modifierM15206a, zM123810e, false, null, null, null, null, interfaceC3048a, 0, 992);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2030n interfaceC2030n, InterfaceC3048a interfaceC3048a, Integer num) {
            m269475g(interfaceC2030n, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: FlexibleDatesContent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: yo2.n0$d */
    public static final class d implements Function3<InterfaceC2030n, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f353961d;

        /* renamed from: e */
        public final /* synthetic */ List<SearchFormPriceInsightsQuery.Option> f353962e;

        /* renamed from: f */
        public final /* synthetic */ List<EgdsToggleButtonGroup.Option> f353963f;

        /* renamed from: g */
        public final /* synthetic */ FlexibleDatesContentState f353964g;

        /* renamed from: h */
        public final /* synthetic */ boolean f353965h;

        /* renamed from: i */
        public final /* synthetic */ Function1<InterfaceC88096c, Unit> f353966i;

        /* compiled from: FlexibleDatesContent.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: yo2.n0$d$a */
        public static final class a implements Function3<InterfaceC68132e, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ boolean f353967d;

            /* renamed from: e */
            public final /* synthetic */ List<SearchFormPriceInsightsQuery.Option> f353968e;

            /* renamed from: f */
            public final /* synthetic */ List<EgdsToggleButtonGroup.Option> f353969f;

            /* renamed from: g */
            public final /* synthetic */ float f353970g;

            /* renamed from: h */
            public final /* synthetic */ FlexibleDatesContentState f353971h;

            /* renamed from: i */
            public final /* synthetic */ boolean f353972i;

            /* renamed from: j */
            public final /* synthetic */ Function1<InterfaceC88096c, Unit> f353973j;

            /* JADX WARN: Multi-variable type inference failed */
            public a(boolean z14, List<SearchFormPriceInsightsQuery.Option> list, List<EgdsToggleButtonGroup.Option> list2, float f14, FlexibleDatesContentState flexibleDatesContentState, boolean z15, Function1<? super InterfaceC88096c, Unit> function1) {
                this.f353967d = z14;
                this.f353968e = list;
                this.f353969f = list2;
                this.f353970g = f14;
                this.f353971h = flexibleDatesContentState;
                this.f353972i = z15;
                this.f353973j = function1;
            }

            /* renamed from: i */
            public static final Unit m269479i(Function1 function1, int i14, boolean z14, String str) {
                Intrinsics.checkNotNullParameter(str, "<unused var>");
                function1.invoke(new InterfaceC88096c.OnSelectedMonthsChanged(i14, z14));
                return Unit.f159932a;
            }

            /* renamed from: k */
            public static final Unit m269480k(Function1 function1, int i14, boolean z14, String str) {
                Intrinsics.checkNotNullParameter(str, "<unused var>");
                function1.invoke(new InterfaceC88096c.OnSelectedMonthsChanged(i14, z14));
                return Unit.f159932a;
            }

            /* JADX WARN: Removed duplicated region for block: B:87:0x01cf  */
            /* renamed from: h */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void m269481h(sa3.InterfaceC68132e r25, androidx.compose.runtime.InterfaceC3048a r26, int r27) {
                /*
                    Method dump skipped, instructions count: 511
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlin.C85838n0.d.a.m269481h(sa3.e, androidx.compose.runtime.a, int):void");
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC68132e interfaceC68132e, InterfaceC3048a interfaceC3048a, Integer num) {
                m269481h(interfaceC68132e, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public d(boolean z14, List<SearchFormPriceInsightsQuery.Option> list, List<EgdsToggleButtonGroup.Option> list2, FlexibleDatesContentState flexibleDatesContentState, boolean z15, Function1<? super InterfaceC88096c, Unit> function1) {
            this.f353961d = z14;
            this.f353962e = list;
            this.f353963f = list2;
            this.f353964g = flexibleDatesContentState;
            this.f353965h = z15;
            this.f353966i = function1;
        }

        /* renamed from: a */
        public final void m269476a(InterfaceC2030n BoxWithConstraints, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
            if ((i14 & 6) == 0) {
                i15 = i14 | (interfaceC3048a.mo12268t(BoxWithConstraints) ? 4 : 2);
            } else {
                i15 = i14;
            }
            if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1806654440, i15, -1, "com.eg.shareduicomponents.searchtools.forms.internal.fields.dateselector.MonthsSelection.<anonymous> (FlexibleDatesContent.kt:316)");
            }
            int i16 = C76118a.m238295h(interfaceC3048a, 0) ? 6 : 3;
            float fMo7530f = BoxWithConstraints.mo7530f();
            EGDSFlexBoxKt.m45903a(null, EnumC68131d.f272525d, null, EnumC68130c.f272520i, 0.0f, null, C18518c.f60317a.m48112A5(interfaceC3048a, C18518c.f60318b), null, C76975c.m241308e(1424349611, true, new a(this.f353961d, this.f353962e, this.f353963f, C42759h.m134762p((int) C42759h.m134762p(C42759h.m134762p(fMo7530f - r3.m48128C5(interfaceC3048a, r4)) / i16)), this.f353964g, this.f353965h, this.f353966i), interfaceC3048a, 54), interfaceC3048a, 100666416, 181);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2030n interfaceC2030n, InterfaceC3048a interfaceC3048a, Integer num) {
            m269476a(interfaceC2030n, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: FlexibleDatesContent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: yo2.n0$e */
    public static final class e implements Function3<InterfaceC68132e, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<EGDSDatePickerFlexibleNightsFragment.Option> f353974d;

        /* renamed from: e */
        public final /* synthetic */ FlexibleDatesContentState f353975e;

        /* renamed from: f */
        public final /* synthetic */ Function1<InterfaceC88096c, Unit> f353976f;

        /* JADX WARN: Multi-variable type inference failed */
        public e(List<EGDSDatePickerFlexibleNightsFragment.Option> list, FlexibleDatesContentState flexibleDatesContentState, Function1<? super InterfaceC88096c, Unit> function1) {
            this.f353974d = list;
            this.f353975e = flexibleDatesContentState;
            this.f353976f = function1;
        }

        /* renamed from: h */
        public static final Unit m269483h(InterfaceC53449i1 interfaceC53449i1, Function1 function1, int i14, EgdsBasicPillFragment egdsBasicPillFragment, FlexibleDatesContentState flexibleDatesContentState) {
            interfaceC53449i1.setValue(Boolean.TRUE);
            function1.invoke(new InterfaceC88096c.OnSelectedNightChanged(Integer.valueOf(i14)));
            String value = egdsBasicPillFragment.getValue();
            if (value == null) {
                value = "";
            }
            boolean zM23905f = C5050e.m23905f(value);
            if (zM23905f && !flexibleDatesContentState.getIsIncludeWeekendForciblyPrevSelection()) {
                function1.invoke(new InterfaceC88096c.OnLastIncludeWeekendChanged(flexibleDatesContentState.getMustIncludeWeekendState()));
            }
            function1.invoke(new InterfaceC88096c.OnIncludeWeekendChanged(zM23905f ? EnumC78664a.On : flexibleDatesContentState.getIsIncludeWeekendForciblyPrevSelection() ? flexibleDatesContentState.getLastIncludeWeekendState() : flexibleDatesContentState.getMustIncludeWeekendState(), zM23905f, !zM23905f));
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m269484g(InterfaceC68132e EGDSFlexBox, InterfaceC3048a interfaceC3048a, int i14) {
            Function1<InterfaceC88096c, Unit> function1;
            FlexibleDatesContentState flexibleDatesContentState;
            InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
            Intrinsics.checkNotNullParameter(EGDSFlexBox, "$this$EGDSFlexBox");
            if ((i14 & 17) == 16 && interfaceC3048a2.mo12229d()) {
                interfaceC3048a2.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(758959647, i14, -1, "com.eg.shareduicomponents.searchtools.forms.internal.fields.dateselector.NightsSelection.<anonymous> (FlexibleDatesContent.kt:269)");
            }
            List<EGDSDatePickerFlexibleNightsFragment.Option> list = this.f353974d;
            final FlexibleDatesContentState flexibleDatesContentState2 = this.f353975e;
            final Function1<InterfaceC88096c, Unit> function12 = this.f353976f;
            final int i15 = 0;
            for (Object obj : list) {
                int i16 = i15 + 1;
                if (i15 < 0) {
                    C41063f.m123537x();
                }
                EGDSDatePickerFlexibleNightsFragment.Option option = (EGDSDatePickerFlexibleNightsFragment.Option) obj;
                Integer selectedNight = flexibleDatesContentState2.getSelectedNight();
                final InterfaceC53449i1 interfaceC53449i1M167685f = C53513x2.m167685f(Boolean.valueOf(selectedNight != null && selectedNight.intValue() == i15), null, 2, null);
                final EgdsBasicPillFragment egdsBasicPillFragment = option.getEgdsBasicPillFragment();
                String primary = egdsBasicPillFragment.getPrimary();
                if (primary == null) {
                    primary = "";
                }
                AbstractC87105b.b bVar = AbstractC87105b.b.f360155b;
                String accessibility = egdsBasicPillFragment.getAccessibility();
                interfaceC3048a2.mo12271u(1551148992);
                boolean zMo12268t = interfaceC3048a2.mo12268t(interfaceC53449i1M167685f) | interfaceC3048a2.mo12268t(function12) | interfaceC3048a2.mo12283y(i15) | interfaceC3048a2.mo12203Q(egdsBasicPillFragment) | interfaceC3048a2.mo12203Q(flexibleDatesContentState2);
                Object objMo12199O = interfaceC3048a2.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    Function0 function0 = new Function0() { // from class: yo2.r0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C85838n0.e.m269483h(interfaceC53449i1M167685f, function12, i15, egdsBasicPillFragment, flexibleDatesContentState2);
                        }
                    };
                    function1 = function12;
                    flexibleDatesContentState = flexibleDatesContentState2;
                    interfaceC3048a2.mo12187I(function0);
                    objMo12199O = function0;
                } else {
                    function1 = function12;
                    flexibleDatesContentState = flexibleDatesContentState2;
                }
                interfaceC3048a2.mo12262r();
                C18439k0.m46043b(primary, null, null, bVar, true, (Function0) objMo12199O, accessibility, false, interfaceC53449i1M167685f, null, interfaceC3048a2, 27648, 646);
                interfaceC3048a2 = interfaceC3048a;
                i15 = i16;
                flexibleDatesContentState2 = flexibleDatesContentState;
                function12 = function1;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC68132e interfaceC68132e, InterfaceC3048a interfaceC3048a, Integer num) {
            m269484g(interfaceC68132e, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final Unit m269430A(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m269470z(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final void m269431B(final List<EGDSDatePickerFlexibleNightsFragment.Option> list, final FlexibleDatesContentState flexibleDatesContentState, final Function1<? super InterfaceC88096c, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(230041106);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(flexibleDatesContentState) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(230041106, i15, -1, "com.eg.shareduicomponents.searchtools.forms.internal.fields.dateselector.NightsSelection (FlexibleDatesContent.kt:260)");
            }
            EnumC68131d enumC68131d = EnumC68131d.f272525d;
            EnumC68130c enumC68130c = EnumC68130c.f272516e;
            EnumC68129b enumC68129b = EnumC68129b.f272511d;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            EGDSFlexBoxKt.m45903a(null, enumC68131d, null, enumC68130c, c18518c.m48112A5(interfaceC3048aMo12172C, i16), enumC68129b, c18518c.m48112A5(interfaceC3048aMo12172C, i16), enumC68130c, C76975c.m241308e(758959647, true, new e(list, flexibleDatesContentState, function1), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 113445936, 5);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: yo2.h0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C85838n0.m269432C(list, flexibleDatesContentState, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: C */
    public static final Unit m269432C(List list, FlexibleDatesContentState flexibleDatesContentState, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m269431B(list, flexibleDatesContentState, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final void m269433D(final Function1<? super InterfaceC88096c, Unit> function1, final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1260806668);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(function1) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1260806668, i15, -1, "com.eg.shareduicomponents.searchtools.forms.internal.fields.dateselector.SubmitButton (FlexibleDatesContent.kt:419)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(C1998d1.m7350m(Modifier.INSTANCE, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 2, null), 0.0f, 1, null), "FlexibleDatesSubmitButton");
            AbstractC82441k.d dVar = AbstractC82441k.d.f340283b;
            interfaceC3048aMo12172C.mo12271u(1130593654);
            boolean z14 = (i15 & 14) == 4;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: yo2.c0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C85838n0.m269434E(function1);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSButtonKt.m45618g(dVar, (Function0) objMo12199O, modifierM15206a, null, str, null, false, false, false, null, interfaceC3048aMo12172C, ((i15 << 9) & 57344) | 6, 1000);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: yo2.d0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C85838n0.m269435F(function1, str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: E */
    public static final Unit m269434E(Function1 function1) {
        function1.invoke(InterfaceC88096c.a.f364504a);
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final Unit m269435F(Function1 function1, String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m269433D(function1, str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final String m269441L(EgdsToggleButtonGroup.Option option) {
        Icon icon;
        EgdsToggleButton.Icon icon2 = option.getEgdsToggleButton().getIcon();
        String token = (icon2 == null || (icon = icon2.getIcon()) == null) ? null : icon.getToken();
        return token == null ? "" : token;
    }

    /* renamed from: M */
    public static final float m269442M(InterfaceC42755d interfaceC42755d, EgdsBasicCheckBox egdsBasicCheckBox, float f14, InterfaceC3048a interfaceC3048a, int i14) {
        EgdsBasicCheckBox.CheckboxLabel checkboxLabel;
        interfaceC3048a.mo12271u(-877282683);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-877282683, i14, -1, "com.eg.shareduicomponents.searchtools.forms.internal.fields.dateselector.getIncludeWeekendCheckboxPadding (FlexibleDatesContent.kt:436)");
        }
        float fMo6758X0 = interfaceC42755d.mo6758X0(C72522f.f292892a.m228522t(interfaceC3048a, C72522f.f292893b).m257820l());
        C18518c c18518c = C18518c.f60317a;
        int i15 = C18518c.f60318b;
        float fMo6765w1 = interfaceC42755d.mo6765w1(c18518c.m48298Y0(interfaceC3048a, i15)) + interfaceC42755d.mo6765w1(c18518c.m48112A5(interfaceC3048a, i15));
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(fMo6758X0);
        String text = (egdsBasicCheckBox == null || (checkboxLabel = egdsBasicCheckBox.getCheckboxLabel()) == null) ? null : checkboxLabel.getText();
        if (text == null) {
            text = "";
        }
        float fMo6766x = interfaceC42755d.mo6766x(Float.max(((f14 - textPaint.measureText(text)) - fMo6765w1) / 2, 0.0f));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fMo6766x;
    }

    /* renamed from: N */
    public static final List<SearchFormPriceInsightsQuery.Option> m269443N(List<SearchFormPriceInsightsQuery.Option> list, List<EgdsToggleButtonGroup.Option> list2) {
        String text;
        List<SearchFormPriceInsightsQuery.Option> list3 = list;
        if (list3 == null || list3.isEmpty()) {
            return m269444O(list2);
        }
        List<SearchFormPriceInsightsQuery.Option> list4 = list;
        if (!(list4 instanceof Collection) || !list4.isEmpty()) {
            Iterator<T> it = list4.iterator();
            while (it.hasNext()) {
                SearchFormPriceInsightsQuery.Price price = ((SearchFormPriceInsightsQuery.Option) it.next()).getPrice();
                if (price != null && (text = price.getText()) != null && text.length() > 0) {
                    ArrayList arrayList = new ArrayList(C41064g.m123540y(list4, 10));
                    for (SearchFormPriceInsightsQuery.Option option : list4) {
                        SearchFormPriceInsightsQuery.Price price2 = option.getPrice();
                        String text2 = price2 != null ? price2.getText() : null;
                        if (text2 == null) {
                            text2 = "";
                        }
                        SearchFormPriceInsightsQuery.Price price3 = option.getPrice();
                        arrayList.add(SearchFormPriceInsightsQuery.Option.m257908b(option, null, new SearchFormPriceInsightsQuery.Price(text2, price3 != null ? price3.getTheme() : null), 1, null));
                    }
                    return arrayList;
                }
            }
        }
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(list4, 10));
        Iterator<T> it4 = list4.iterator();
        while (it4.hasNext()) {
            arrayList2.add(SearchFormPriceInsightsQuery.Option.m257908b((SearchFormPriceInsightsQuery.Option) it4.next(), null, null, 1, null));
        }
        return arrayList2;
    }

    /* renamed from: O */
    public static final List<SearchFormPriceInsightsQuery.Option> m269444O(List<EgdsToggleButtonGroup.Option> list) {
        List<EgdsToggleButtonGroup.Option> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(new SearchFormPriceInsightsQuery.Option(new SearchFormPriceInsightsQuery.Button("", ((EgdsToggleButtonGroup.Option) it.next()).getEgdsToggleButton()), null));
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0313  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x035b  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0360  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0363  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0376  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x037d  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0382  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0396  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x03b0  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x03c3  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x03c8  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x03cd  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x03e5  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x03fc  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0414  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0447  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x044c  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x044f  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0453  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0458  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x045b  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0482  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x04b8  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x04c4  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x04c8  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x04f5  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x050c  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0511  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0514  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x051c  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0521  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0524  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x053f  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0562  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0577  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0594  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x05ae  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x05c0  */
    /* JADX WARN: Removed duplicated region for block: B:277:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x011a  */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m269457m(androidx.compose.p019ui.Modifier r39, @org.jetbrains.annotations.NotNull final h10.EGDSDatePickerFlexibilityDatesContentFragment r40, com.p063eg.shareduicomponents.searchtools.forms.internal.fields.dateselector.state.FlexibleDatesContentState r41, cp2.LegalTextState r42, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super zo2.InterfaceC88096c, kotlin.Unit> r43, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<java.lang.Object, kotlin.Unit> r44, boolean r45, bp2.MonthlyPriceInsights r46, @org.jetbrains.annotations.NotNull final java.lang.String r47, final boolean r48, androidx.compose.runtime.InterfaceC3048a r49, final int r50, final int r51) {
        /*
            Method dump skipped, instructions count: 1494
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C85838n0.m269457m(androidx.compose.ui.Modifier, h10.k, com.eg.shareduicomponents.searchtools.forms.internal.fields.dateselector.state.FlexibleDatesContentState, cp2.h, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, boolean, bp2.f, java.lang.String, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: n */
    public static final Unit m269458n(String str, String str2, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241667v(clearAndSetSemantics);
        C77035t.m241632d0(clearAndSetSemantics, str + " " + str2);
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m269459o(Modifier modifier, EGDSDatePickerFlexibilityDatesContentFragment eGDSDatePickerFlexibilityDatesContentFragment, FlexibleDatesContentState flexibleDatesContentState, LegalTextState legalTextState, Function1 function1, Function1 function12, boolean z14, MonthlyPriceInsights monthlyPriceInsights, String str, boolean z15, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m269457m(modifier, eGDSDatePickerFlexibilityDatesContentFragment, flexibleDatesContentState, legalTextState, function1, function12, z14, monthlyPriceInsights, str, z15, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final void m269460p(final EgdsBasicCheckBox egdsBasicCheckBox, final FlexibleDatesContentState flexibleDatesContentState, final Function1<? super InterfaceC88096c, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2022681715);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(egdsBasicCheckBox) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(flexibleDatesContentState) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2022681715, i15, -1, "com.eg.shareduicomponents.searchtools.forms.internal.fields.dateselector.IncludeWeekendCheckbox (FlexibleDatesContent.kt:197)");
            }
            C2027m.m7517a(null, null, false, C76975c.m241308e(-1844919709, true, new c((InterfaceC42755d) interfaceC3048aMo12172C.mo12231e(C3448c1.m14926g()), egdsBasicCheckBox, flexibleDatesContentState, function1), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 3072, 7);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: yo2.j0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C85838n0.m269461q(egdsBasicCheckBox, flexibleDatesContentState, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: q */
    public static final Unit m269461q(EgdsBasicCheckBox egdsBasicCheckBox, FlexibleDatesContentState flexibleDatesContentState, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m269460p(egdsBasicCheckBox, flexibleDatesContentState, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:84:? A[RETURN, SYNTHETIC] */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m269462r(final java.util.List<ge.EgdsToggleButtonGroup.Option> r20, final java.util.List<x10.SearchFormPriceInsightsQuery.Option> r21, final boolean r22, final com.p063eg.shareduicomponents.searchtools.forms.internal.fields.dateselector.state.FlexibleDatesContentState r23, final kotlin.jvm.functions.Function1<? super zo2.InterfaceC88096c, kotlin.Unit> r24, boolean r25, androidx.compose.runtime.InterfaceC3048a r26, final int r27, final int r28) {
        /*
            Method dump skipped, instructions count: 284
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C85838n0.m269462r(java.util.List, java.util.List, boolean, com.eg.shareduicomponents.searchtools.forms.internal.fields.dateselector.state.FlexibleDatesContentState, kotlin.jvm.functions.Function1, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: s */
    public static final Unit m269463s(List list, List list2, boolean z14, FlexibleDatesContentState flexibleDatesContentState, Function1 function1, boolean z15, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m269462r(list, list2, z14, flexibleDatesContentState, function1, z15, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final void m269464t(final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(732583654);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(732583654, i15, -1, "com.eg.shareduicomponents.searchtools.forms.internal.fields.dateselector.MonthsSelectionHeading (FlexibleDatesContent.kt:241)");
            }
            AbstractC52077e.h hVar = AbstractC52077e.h.f208223b;
            EGDSTypographyAttributes eGDSTypographyAttributes = new EGDSTypographyAttributes(str, null, true, null, null, 0, 58, null);
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "FlexibleDatesMonthsSelectionHeading");
            interfaceC3048aMo12172C.mo12271u(511381505);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: yo2.l0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C85838n0.m269465u((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18400a1.m45685a(C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O, 1, null), eGDSTypographyAttributes, hVar, interfaceC3048a2, (EGDSTypographyAttributes.f58720g << 3) | (AbstractC52077e.h.f208232k << 6), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: yo2.m0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C85838n0.m269466v(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: u */
    public static final Unit m269465u(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241675z(semantics);
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m269466v(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m269464t(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final void m269467w(final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(988200412);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(988200412, i15, -1, "com.eg.shareduicomponents.searchtools.forms.internal.fields.dateselector.MonthsSelectionSubheading (FlexibleDatesContent.kt:227)");
            }
            AbstractC52077e.u uVar = AbstractC52077e.u.f208350b;
            EGDSTypographyAttributes eGDSTypographyAttributes = new EGDSTypographyAttributes(str, null, false, null, null, 0, 62, null);
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "FlexibleDatesMonthsSelectionSubHeading");
            interfaceC3048aMo12172C.mo12271u(593321837);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: yo2.f0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C85838n0.m269468x((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18400a1.m45685a(C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O, 1, null), eGDSTypographyAttributes, uVar, interfaceC3048a2, (EGDSTypographyAttributes.f58720g << 3) | (AbstractC52077e.u.f208359k << 6), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: yo2.g0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C85838n0.m269469y(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: x */
    public static final Unit m269468x(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241675z(semantics);
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m269469y(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m269467w(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final void m269470z(final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2023293816);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2023293816, i15, -1, "com.eg.shareduicomponents.searchtools.forms.internal.fields.dateselector.NightsHeading (FlexibleDatesContent.kt:403)");
            }
            AbstractC52077e.h hVar = AbstractC52077e.h.f208223b;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18400a1.m45685a(C3519q2.m15206a(Modifier.INSTANCE, "FlexibleDatesNightsHeading"), new EGDSTypographyAttributes(str, null, true, null, null, 0, 58, null), hVar, interfaceC3048a2, (EGDSTypographyAttributes.f58720g << 3) | 6 | (AbstractC52077e.h.f208232k << 6), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: yo2.i0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C85838n0.m269430A(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}

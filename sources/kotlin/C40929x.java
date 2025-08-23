package kotlin;

import android.content.res.Resources;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.lazy.C2079a0;
import androidx.compose.foundation.lazy.C2080b;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bh.RulesAndRestrictionsQuery;
import com.expedia.cars.utils.CarConstants;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18460t;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.p063eg.shareduicomponents.checkout.common.ModulePresentedEvent;
import ge.EgdsHeading;
import ge.EgdsPlainText;
import ge.EgdsStandardLink;
import iz2.InterfaceC35841c;
import java.util.ArrayList;
import java.util.List;
import jm1.C37256n;
import jm1.C37257n0;
import kotlin.C40929x;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;
import md0.um0;
import md0.xx1;
import md3.AbstractC52077e;
import nc3.EGDSExpandoListItem;
import oq1.C58214b;
import org.jetbrains.annotations.NotNull;
import p180dh.PolicyContentSection;
import p180dh.PolicyExpandoList;
import p180dh.PolicyHeaderSection;
import p658v0.C76975c;
import p658v0.InterfaceC76973a;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qq1.C62915c0;
import qq1.C62931l;
import qq1.C62942w;
import tz2.InterfaceC74589u;
import uz2.AbstractC76863d;
import vq1.C78226i;

/* compiled from: RulesAndRestrictionsDialog.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001ag\u0010\u0010\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0010\u0010\u0011\u001a+\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00122\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\u0001¢\u0006\u0004\b\u0014\u0010\u0015\u001a+\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00162\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\u0001¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0017\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u001aH\u0001¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0017\u0010 \u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u001eH\u0001¢\u0006\u0004\b \u0010!¨\u0006#²\u0006\u000e\u0010\"\u001a\u00020\u00068\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Luz2/d;", "Lbh/c$b;", "result", "Lkotlin/Function1;", "", "", "onLinkClick", "Lkotlin/Function0;", "onDismissClick", "Liz2/c;", "forceRefresh", "checkoutSessionId", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "r", "(Landroidx/compose/ui/Modifier;Luz2/d;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Liz2/c;Ljava/lang/String;Lmd0/xx1;Landroidx/compose/runtime/a;II)V", "Lbh/c$f;", "productPolicy", "p", "(Lbh/c$f;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Ldh/f0;", "policyContentSectionFragment", "h", "(Ldh/f0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Ldh/h0;", "policyExpandoList", "k", "(Ldh/h0;Landroidx/compose/runtime/a;I)V", "Ldh/m0;", "policyHeaderSection", "n", "(Ldh/m0;Landroidx/compose/runtime/a;I)V", "toolbarTitle", "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: kn1.x */
/* loaded from: classes18.dex */
public final class C40929x {

    /* compiled from: RulesAndRestrictionsDialog.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kn1.x$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ PolicyExpandoList.ExpandoSection f159423d;

        public a(PolicyExpandoList.ExpandoSection expandoSection) {
            this.f159423d = expandoSection;
        }

        /* renamed from: a */
        public final void m122733a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1564433736, i14, -1, "com.eg.shareduicomponents.checkout.legal.presentation.ui.common.PolicyExpandoList.<anonymous>.<anonymous> (RulesAndRestrictionsDialog.kt:206)");
            }
            C62931l.m195906b(null, new EgdsHeading(this.f159423d.getHeading().getEgdsExpando().getCollapsedLabel(), null), null, um0.f202305l, 0, interfaceC3048a, 3072, 21);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m122733a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: RulesAndRestrictionsDialog.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kn1.x$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ PolicyExpandoList.ExpandoSection f159424d;

        public b(PolicyExpandoList.ExpandoSection expandoSection) {
            this.f159424d = expandoSection;
        }

        /* renamed from: a */
        public final void m122734a(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            InterfaceC3048a interfaceC3048a2;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(857320023, i14, -1, "com.eg.shareduicomponents.checkout.legal.presentation.ui.common.PolicyExpandoList.<anonymous>.<anonymous> (RulesAndRestrictionsDialog.kt:216)");
            }
            PolicyExpandoList.Content content = (PolicyExpandoList.Content) CollectionsKt.firstOrNull(this.f159424d.m63957a());
            if (content != null) {
                if (content.getEgdsBulletedList() != null) {
                    interfaceC3048a.mo12271u(173164106);
                    C58214b.m182112b(null, content.getEgdsBulletedList(), interfaceC3048a, 0, 1);
                    interfaceC3048a.mo12262r();
                } else {
                    if (content.getEgdsPlainText() != null) {
                        interfaceC3048a.mo12271u(173168324);
                        interfaceC3048a2 = interfaceC3048a;
                        C62942w.m195928b(content.getEgdsPlainText(), null, 0, 0, null, interfaceC3048a2, 0, 30);
                    } else {
                        interfaceC3048a2 = interfaceC3048a;
                        interfaceC3048a2.mo12271u(1073287268);
                    }
                    interfaceC3048a2.mo12262r();
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m122734a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: RulesAndRestrictionsDialog.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: kn1.x$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC76863d<RulesAndRestrictionsQuery.Data> f159425d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f159426e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74589u f159427f;

        /* renamed from: g */
        public final /* synthetic */ String f159428g;

        /* renamed from: h */
        public final /* synthetic */ xx1 f159429h;

        /* renamed from: i */
        public final /* synthetic */ Function1<String, Unit> f159430i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC35841c f159431j;

        /* renamed from: k */
        public final /* synthetic */ Function0<Unit> f159432k;

        /* renamed from: l */
        public final /* synthetic */ InterfaceC53449i1<String> f159433l;

        /* compiled from: RulesAndRestrictionsDialog.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: kn1.x$c$a */
        public /* synthetic */ class a extends FunctionReferenceImpl implements Function0<Unit> {
            public a(Object obj) {
                super(0, obj, InterfaceC35841c.class, "invoke", "invoke()V", 0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                ((InterfaceC35841c) this.receiver).invoke();
            }
        }

        /* compiled from: LazyDsl.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"T", "it", "", "invoke", "(Ljava/lang/Object;)Ljava/lang/Void;", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
        /* renamed from: kn1.x$c$b */
        public static final class b extends Lambda implements Function1 {

            /* renamed from: d */
            public static final b f159434d = new b();

            public b() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke((RulesAndRestrictionsQuery.RnrProductPolicy) obj);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Void invoke(RulesAndRestrictionsQuery.RnrProductPolicy rnrProductPolicy) {
                return null;
            }
        }

        /* compiled from: LazyDsl.kt */
        @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "invoke", "(I)Ljava/lang/Object;", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
        /* renamed from: kn1.x$c$c, reason: collision with other inner class name */
        public static final class C89886c extends Lambda implements Function1<Integer, Object> {

            /* renamed from: d */
            public final /* synthetic */ Function1 f159435d;

            /* renamed from: e */
            public final /* synthetic */ List f159436e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C89886c(Function1 function1, List list) {
                super(1);
                this.f159435d = function1;
                this.f159436e = list;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i14) {
                return this.f159435d.invoke(this.f159436e.get(i14));
            }
        }

        /* compiled from: LazyDsl.kt */
        @Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u000b¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"T", "Landroidx/compose/foundation/lazy/c;", "", "it", "", "invoke", "(Landroidx/compose/foundation/lazy/c;ILandroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
        @SourceDebugExtension
        /* renamed from: kn1.x$c$d */
        public static final class d extends Lambda implements Function4<InterfaceC2082c, Integer, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ List f159437d;

            /* renamed from: e */
            public final /* synthetic */ Function1 f159438e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(List list, Function1 function1) {
                super(4);
                this.f159437d = list;
                this.f159438e = function1;
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) throws Resources.NotFoundException {
                invoke(interfaceC2082c, num.intValue(), interfaceC3048a, num2.intValue());
                return Unit.f159932a;
            }

            public final void invoke(@NotNull InterfaceC2082c interfaceC2082c, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
                int i16;
                if ((i15 & 6) == 0) {
                    i16 = (interfaceC3048a.mo12268t(interfaceC2082c) ? 4 : 2) | i15;
                } else {
                    i16 = i15;
                }
                if ((i15 & 48) == 0) {
                    i16 |= interfaceC3048a.mo12283y(i14) ? 32 : 16;
                }
                if ((i16 & 147) == 146 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-632812321, i16, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:152)");
                }
                RulesAndRestrictionsQuery.RnrProductPolicy rnrProductPolicy = (RulesAndRestrictionsQuery.RnrProductPolicy) this.f159437d.get(i14);
                interfaceC3048a.mo12271u(-1779435940);
                C40929x.m122726p(rnrProductPolicy, this.f159438e, interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public c(AbstractC76863d<RulesAndRestrictionsQuery.Data> abstractC76863d, Modifier modifier, InterfaceC74589u interfaceC74589u, String str, xx1 xx1Var, Function1<? super String, Unit> function1, InterfaceC35841c interfaceC35841c, Function0<Unit> function0, InterfaceC53449i1<String> interfaceC53449i1) {
            this.f159425d = abstractC76863d;
            this.f159426e = modifier;
            this.f159427f = interfaceC74589u;
            this.f159428g = str;
            this.f159429h = xx1Var;
            this.f159430i = function1;
            this.f159431j = interfaceC35841c;
            this.f159432k = function0;
            this.f159433l = interfaceC53449i1;
        }

        /* renamed from: i */
        public static final Unit m122737i(InterfaceC74589u interfaceC74589u, String str, xx1 xx1Var) {
            C37256n c37256n = C37256n.f143137a;
            if (str == null) {
                str = "";
            }
            c37256n.m111428d(interfaceC74589u, new ModulePresentedEvent("legal_rnr", null, null, str, null, xx1Var, 22, null));
            return Unit.f159932a;
        }

        /* renamed from: k */
        public static final Unit m122738k(RulesAndRestrictionsQuery.RnrContainer rnrContainer, Function1 function1, InterfaceC2252x LazyColumn) {
            Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
            List<RulesAndRestrictionsQuery.RnrProductPolicy> listM28421a = rnrContainer.m28421a();
            LazyColumn.mo7967j(listM28421a.size(), null, new C89886c(b.f159434d, listM28421a), C76975c.m241306c(-632812321, true, new d(listM28421a, function1)));
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m122739h(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1272665150, i14, -1, "com.eg.shareduicomponents.checkout.legal.presentation.ui.common.RulesAndRestrictionsDialog.<anonymous> (RulesAndRestrictionsDialog.kt:91)");
            }
            AbstractC76863d<RulesAndRestrictionsQuery.Data> abstractC76863d = this.f159425d;
            if (abstractC76863d instanceof AbstractC76863d.Success) {
                interfaceC3048a.mo12271u(-823292801);
                final RulesAndRestrictionsQuery.RnrContainer rnrContainer = ((RulesAndRestrictionsQuery.Data) ((AbstractC76863d.Success) this.f159425d).mo240752a()).getRulesAndRestrictions().getRnrContainer();
                C40929x.m122730t(this.f159433l, rnrContainer.getRnrToolbarTitle());
                C2008g.f fVarM7434o = C2008g.f10113a.m7434o(C18518c.f60317a.m48509y5(interfaceC3048a, C18518c.f60318b));
                Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(this.f159426e, 0.0f, 1, null), "RnrContainer");
                interfaceC3048a.mo12271u(-719273540);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f159427f) | interfaceC3048a.mo12268t(this.f159428g) | interfaceC3048a.mo12268t(this.f159429h);
                final InterfaceC74589u interfaceC74589u = this.f159427f;
                final String str = this.f159428g;
                final xx1 xx1Var = this.f159429h;
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: kn1.y
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C40929x.c.m122737i(interfaceC74589u, str, xx1Var);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                Modifier modifierM245677h = C78226i.m245677h(modifierM15206a, "legal_rnr", false, true, (Function0) objMo12199O, 2, null);
                LazyListState lazyListStateM7737c = C2079a0.m7737c(0, 0, interfaceC3048a, 0, 3);
                interfaceC3048a.mo12271u(-719251115);
                boolean zMo12203Q2 = interfaceC3048a.mo12203Q(rnrContainer) | interfaceC3048a.mo12268t(this.f159430i);
                final Function1<String, Unit> function1 = this.f159430i;
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: kn1.z
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C40929x.c.m122738k(rnrContainer, function1, (InterfaceC2252x) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                interfaceC3048a.mo12262r();
                C2080b.m7739a(modifierM245677h, lazyListStateM7737c, null, false, fVarM7434o, null, null, false, (Function1) objMo12199O2, interfaceC3048a, 0, 236);
                interfaceC3048a.mo12262r();
            } else if (abstractC76863d instanceof AbstractC76863d.Error) {
                interfaceC3048a.mo12271u(-719241644);
                Object obj = this.f159431j;
                interfaceC3048a.mo12271u(-719239582);
                boolean zMo12203Q3 = interfaceC3048a.mo12203Q(obj);
                Object objMo12199O3 = interfaceC3048a.mo12199O();
                if (zMo12203Q3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O3 = new a(obj);
                    interfaceC3048a.mo12187I(objMo12199O3);
                }
                interfaceC3048a.mo12262r();
                C90418c0.m122663e((Function0) ((KFunction) objMo12199O3), this.f159432k, C2043r1.m7573h(this.f159426e, 0.0f, 1, null), interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
            } else {
                if (!(abstractC76863d instanceof AbstractC76863d.Loading)) {
                    interfaceC3048a.mo12271u(-719295836);
                    interfaceC3048a.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048a.mo12271u(-719232893);
                C37257n0.m111430b(C2043r1.m7574i(C2043r1.m7573h(this.f159426e, 0.0f, 1, null), C18518c.f60317a.m48436p4(interfaceC3048a, C18518c.f60318b)), null, interfaceC3048a, 0, 2);
                interfaceC3048a.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m122739h(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: h */
    public static final void m122718h(@NotNull final PolicyContentSection policyContentSectionFragment, @NotNull final Function1<? super String, Unit> onLinkClick, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        Intrinsics.checkNotNullParameter(policyContentSectionFragment, "policyContentSectionFragment");
        Intrinsics.checkNotNullParameter(onLinkClick, "onLinkClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1183964885);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(policyContentSectionFragment) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onLinkClick) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1183964885, i15, -1, "com.eg.shareduicomponents.checkout.legal.presentation.ui.common.PolicyContent (RulesAndRestrictionsDialog.kt:173)");
            }
            if (policyContentSectionFragment.getEgdsBulletedList() != null) {
                interfaceC3048aMo12172C.mo12271u(453845769);
                C58214b.m182112b(C3519q2.m15206a(Modifier.INSTANCE, "PolicyContentBulletedList"), policyContentSectionFragment.getEgdsBulletedList(), interfaceC3048aMo12172C, 6, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else if (policyContentSectionFragment.getEgdsStandardLink() != null) {
                interfaceC3048aMo12172C.mo12271u(454091878);
                final String value = policyContentSectionFragment.getEgdsStandardLink().getLinkAction().getUiLinkAction().getResource().getUri().getValue();
                EgdsStandardLink egdsStandardLink = policyContentSectionFragment.getEgdsStandardLink();
                interfaceC3048aMo12172C.mo12271u(-1093723333);
                boolean zMo12268t = ((i15 & 112) == 32) | interfaceC3048aMo12172C.mo12268t(value);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: kn1.t
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C40929x.m122719i(onLinkClick, value);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C62915c0.m195844f(egdsStandardLink, (Function0) objMo12199O, C3519q2.m15206a(Modifier.INSTANCE, "PolicyContentStandardLink"), 0.0f, null, interfaceC3048aMo12172C, 384, 24);
                interfaceC3048aMo12172C.mo12262r();
            } else if (policyContentSectionFragment.getPolicyExpandoList() != null) {
                interfaceC3048aMo12172C.mo12271u(454488864);
                m122721k(policyContentSectionFragment.getPolicyExpandoList(), interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(454607067);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: kn1.u
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C40929x.m122720j(policyContentSectionFragment, onLinkClick, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i */
    public static final Unit m122719i(Function1 function1, String str) {
        function1.invoke(str);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m122720j(PolicyContentSection policyContentSection, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m122718h(policyContentSection, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final void m122721k(@NotNull final PolicyExpandoList policyExpandoList, InterfaceC3048a interfaceC3048a, final int i14) {
        Intrinsics.checkNotNullParameter(policyExpandoList, "policyExpandoList");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1020283609);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(policyExpandoList) ? 4 : 2) | i14 : i14;
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1020283609, i15, -1, "com.eg.shareduicomponents.checkout.legal.presentation.ui.common.PolicyExpandoList (RulesAndRestrictionsDialog.kt:196)");
            }
            interfaceC3048aMo12172C.mo12271u(817810679);
            List<PolicyExpandoList.ExpandoSection> listM63951a = policyExpandoList.m63951a();
            ArrayList arrayList = new ArrayList(C41064g.m123540y(listM63951a, 10));
            for (PolicyExpandoList.ExpandoSection expandoSection : listM63951a) {
                interfaceC3048aMo12172C.mo12271u(-1350104982);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
                if (objMo12199O == companion.m12453a()) {
                    objMo12199O = C53513x2.m167685f(Boolean.valueOf(expandoSection.getHeading().getEgdsExpando().getExpanded()), null, 2, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
                boolean zBooleanValue = ((Boolean) interfaceC53449i1.getValue()).booleanValue();
                InterfaceC76973a interfaceC76973aM241308e = C76975c.m241308e(-1564433736, true, new a(expandoSection), interfaceC3048aMo12172C, 54);
                InterfaceC76973a interfaceC76973aM241308e2 = C76975c.m241308e(857320023, true, new b(expandoSection), interfaceC3048aMo12172C, 54);
                interfaceC3048aMo12172C.mo12271u(-1350072654);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O2 == companion.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: kn1.v
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C40929x.m122722l(interfaceC53449i1, ((Boolean) obj).booleanValue());
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                arrayList.add(new EGDSExpandoListItem(interfaceC76973aM241308e, interfaceC76973aM241308e2, zBooleanValue, (Function1) objMo12199O2));
            }
            interfaceC3048aMo12172C.mo12262r();
            C18460t.m46397a(arrayList, C3519q2.m15206a(Modifier.INSTANCE, "PolicyContentExpandoList"), false, false, false, interfaceC3048aMo12172C, 48, 28);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: kn1.w
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C40929x.m122723m(policyExpandoList, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: l */
    public static final Unit m122722l(InterfaceC53449i1 interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(!((Boolean) interfaceC53449i1.getValue()).booleanValue()));
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m122723m(PolicyExpandoList policyExpandoList, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m122721k(policyExpandoList, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final void m122724n(@NotNull final PolicyHeaderSection policyHeaderSection, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        EgdsPlainText egdsPlainText;
        int i16;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(policyHeaderSection, "policyHeaderSection");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1943189018);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(policyHeaderSection) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1943189018, i15, -1, "com.eg.shareduicomponents.checkout.legal.presentation.ui.common.PolicyHeader (RulesAndRestrictionsDialog.kt:234)");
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
            C18400a1.m45686b(policyHeaderSection.getProductName(), AbstractC52077e.f.f208203b, C3519q2.m15206a(companion, "PolicyHeaderProductName"), null, false, null, null, 0, interfaceC3048aMo12172C, (AbstractC52077e.f.f208212k << 3) | 384, 248);
            InterfaceC3048a interfaceC3048a3 = interfaceC3048aMo12172C;
            interfaceC3048a3.mo12271u(1143527758);
            String productLogoUrl = policyHeaderSection.getProductLogoUrl();
            if (productLogoUrl == null || productLogoUrl.length() == 0) {
                egdsPlainText = null;
                i16 = 0;
            } else {
                C18518c c18518c = C18518c.f60317a;
                int i17 = C18518c.f60318b;
                C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48112A5(interfaceC3048a3, i17)), interfaceC3048a3, 0);
                egdsPlainText = null;
                i16 = 0;
                C18399a0.m45666b(new AbstractC62206h.Remote(policyHeaderSection.getProductLogoUrl(), false, null, false, 14, null), C3519q2.m15206a(companion, "PolicyHeaderProductLogo"), null, new AbstractC62205g.SizeValue(c18518c.m48354f2(interfaceC3048a3, i17), c18518c.m48354f2(interfaceC3048a3, i17), null), null, null, null, 0, false, null, null, null, null, interfaceC3048a3, 48, 0, 8180);
                interfaceC3048a3 = interfaceC3048a3;
            }
            interfaceC3048a3.mo12262r();
            interfaceC3048a3.mo12271u(1143544924);
            List<PolicyHeaderSection.ProductSummary> listM63991c = policyHeaderSection.m63991c();
            if (listM63991c != null && !listM63991c.isEmpty()) {
                PolicyHeaderSection.ProductSummary productSummary = (PolicyHeaderSection.ProductSummary) CollectionsKt.firstOrNull(policyHeaderSection.m63991c());
                if ((productSummary != null ? productSummary.getEgdsPlainText() : egdsPlainText) != null) {
                    C2049t1.m7612a(C2043r1.m7574i(companion, C18518c.f60317a.m48517z5(interfaceC3048a3, C18518c.f60318b)), interfaceC3048a3, i16);
                    C62942w.m195928b(productSummary.getEgdsPlainText(), C3519q2.m15206a(companion, "PolicyHeaderProductSummary"), 0, 0, null, interfaceC3048a3, 48, 28);
                }
            }
            interfaceC3048a2 = interfaceC3048a3;
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: kn1.s
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C40929x.m122725o(policyHeaderSection, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: o */
    public static final Unit m122725o(PolicyHeaderSection policyHeaderSection, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m122724n(policyHeaderSection, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final void m122726p(@NotNull final RulesAndRestrictionsQuery.RnrProductPolicy productPolicy, @NotNull final Function1<? super String, Unit> onLinkClick, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        Intrinsics.checkNotNullParameter(productPolicy, "productPolicy");
        Intrinsics.checkNotNullParameter(onLinkClick, "onLinkClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(982970408);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(productPolicy) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onLinkClick) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(982970408, i15, -1, "com.eg.shareduicomponents.checkout.legal.presentation.ui.common.ProductPolicy (RulesAndRestrictionsDialog.kt:149)");
            }
            PolicyHeaderSection policyHeaderSection = productPolicy.getPolicyHeaderSection().getPolicyHeaderSection();
            PolicyContentSection policyContentSection = productPolicy.getPolicyContentSection().getPolicyContentSection();
            C2008g.f fVarM7434o = C2008g.f10113a.m7434o(C18518c.f60317a.m48144E5(interfaceC3048aMo12172C, C18518c.f60318b));
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7434o, InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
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
            m122724n(policyHeaderSection, interfaceC3048aMo12172C, 0);
            m122718h(policyContentSection, onLinkClick, interfaceC3048aMo12172C, i15 & 112);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: kn1.r
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C40929x.m122727q(productPolicy, onLinkClick, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: q */
    public static final Unit m122727q(RulesAndRestrictionsQuery.RnrProductPolicy rnrProductPolicy, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m122726p(rnrProductPolicy, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:107:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0144  */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m122728r(androidx.compose.p019ui.Modifier r21, @org.jetbrains.annotations.NotNull final uz2.AbstractC76863d<bh.RulesAndRestrictionsQuery.Data> r22, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r23, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r24, iz2.InterfaceC35841c r25, java.lang.String r26, @org.jetbrains.annotations.NotNull final md0.xx1 r27, androidx.compose.runtime.InterfaceC3048a r28, final int r29, final int r30) {
        /*
            Method dump skipped, instructions count: 516
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C40929x.m122728r(androidx.compose.ui.Modifier, uz2.d, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, iz2.c, java.lang.String, md0.xx1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: s */
    public static final String m122729s(InterfaceC53449i1<String> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: t */
    public static final void m122730t(InterfaceC53449i1<String> interfaceC53449i1, String str) {
        interfaceC53449i1.setValue(str);
    }

    /* renamed from: u */
    public static final Unit m122731u(Modifier modifier, AbstractC76863d abstractC76863d, Function1 function1, Function0 function0, InterfaceC35841c interfaceC35841c, String str, xx1 xx1Var, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m122728r(modifier, abstractC76863d, function1, function0, interfaceC35841c, str, xx1Var, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}

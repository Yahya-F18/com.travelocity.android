package c92;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import c92.C7672e2;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import ge.EgdsPlainText;
import ge.EgdsStandardLink;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.HttpURI;
import kotlin.C20520z;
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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;
import l92.C43319j;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import nu.InsurtechClickstreamAnalyticsData;
import nu.InsurtechNudgeRejectedView;
import p390ku.InsurancePricePresentation;
import p390ku.InsurtechActionFragment;
import p390ku.InsurtechButtonFragment;
import p390ku.InsurtechDialog;
import p390ku.InsurtechNudgeRejectedCollapsedView;
import p390ku.InsurtechPrimaryButtonFragment;
import p390ku.InsurtechStandardLinkWrapper;
import p390ku.InsurtechUpdateOfferAction;
import p390ku.UpfunnelInsurtechSpannableText;
import p92.C59781c;
import qq1.C62915c0;
import qq1.C62942w;
import s72.C68042r;
import s92.C68096f;
import t21.InsuranceLinkSelected;
import tz2.InterfaceC74590v;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import y82.C85068u;

/* compiled from: InsurtechNudgeRejectedView.kt */
@Metadata(m122959d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aa\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\u001c\b\u0002\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\n\u0018\u00010\tj\n\u0012\u0004\u0012\u00020\n\u0018\u0001`\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001aI\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00062\u001c\b\u0002\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\n\u0018\u00010\tj\n\u0012\u0004\u0012\u00020\n\u0018\u0001`\u000bH\u0003¢\u0006\u0004\b\u0010\u0010\u0011\u001aE\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u001a\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\n\u0018\u00010\tj\n\u0012\u0004\u0012\u00020\n\u0018\u0001`\u000bH\u0003¢\u0006\u0004\b\u0016\u0010\u0017\u001a3\u0010\u0018\u001a\u00020\r2\u001a\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\n\u0018\u00010\tj\n\u0012\u0004\u0012\u00020\n\u0018\u0001`\u000b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0018\u0010\u0019\u001aQ\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u001c\b\u0002\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\n\u0018\u00010\tj\n\u0012\u0004\u0012\u00020\n\u0018\u0001`\u000b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0003¢\u0006\u0004\b\u001a\u0010\u001b\u001a3\u0010!\u001a\u00020\r2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010 \u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b!\u0010\"\u001a5\u0010*\u001a\u00020\r2\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020%2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\r0(H\u0003¢\u0006\u0004\b*\u0010+\u001a\u0017\u0010.\u001a\u00020\r2\u0006\u0010-\u001a\u00020,H\u0003¢\u0006\u0004\b.\u0010/¨\u00061²\u0006\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u00128\n@\nX\u008a\u008e\u0002²\u0006\u0010\u00100\u001a\u0004\u0018\u00010%8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lnu/m1;", "insurtechNudgeRejectedView", "Lku/j4;", "insurtechNudgeRejectedCollapsedView", "Lp92/c;", "insurtechUpdateProductSelectionViewModel", "Lku/h1;", "insurtechDialog", "residencyDialog", "Ljava/util/ArrayList;", "Lnu/r;", "Lkotlin/collections/ArrayList;", "clickStream", "", "y", "(Lnu/m1;Lku/j4;Lp92/c;Lku/h1;Lku/h1;Ljava/util/ArrayList;Landroidx/compose/runtime/a;II)V", "w", "(Lnu/m1;Lp92/c;Lku/h1;Ljava/util/ArrayList;Landroidx/compose/runtime/a;II)V", "", "isExpanded", "Ltz2/v;", "tracking", "p", "(Lnu/m1;Ljava/lang/Boolean;Ltz2/v;Ljava/util/ArrayList;Landroidx/compose/runtime/a;I)V", "I", "(Ljava/util/ArrayList;Ltz2/v;)V", "m", "(Lnu/m1;Lku/h1;Lp92/c;Ljava/util/ArrayList;Ltz2/v;Landroidx/compose/runtime/a;II)V", "Lku/kb;", "it", "Lku/y0;", "button", "viewmodel", "J", "(Lku/kb;Lku/y0;Ltz2/v;Lp92/c;)V", "Lxb3/k;", "buttonType", "", "testTag", "primaryText", "Lkotlin/Function0;", "onClick", "j", "(Lxb3/k;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Lku/e;", "insurtechPricePresentation", "C", "(Lku/e;Landroidx/compose/runtime/a;I)V", "webViewUrl", "insurtech_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: c92.e2 */
/* loaded from: classes19.dex */
public final class C7672e2 {

    /* compiled from: InsurtechNudgeRejectedView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: c92.e2$a */
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<String> f39428d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC53449i1<String> interfaceC53449i1) {
            super(0, Intrinsics.Kotlin.class, "closeWebView", "Footer$closeWebView(Landroidx/compose/runtime/MutableState;)V", 0);
            this.f39428d = interfaceC53449i1;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            C7672e2.m31858q(this.f39428d);
        }
    }

    /* compiled from: InsurtechNudgeRejectedView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: c92.e2$b */
    public static final class b implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InsurtechNudgeRejectedCollapsedView f39429d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f39430e;

        /* renamed from: f */
        public final /* synthetic */ C59781c f39431f;

        /* renamed from: g */
        public final /* synthetic */ InsurtechNudgeRejectedView f39432g;

        /* renamed from: h */
        public final /* synthetic */ InsurtechDialog f39433h;

        /* renamed from: i */
        public final /* synthetic */ ArrayList<InsurtechClickstreamAnalyticsData> f39434i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC74590v f39435j;

        public b(InsurtechNudgeRejectedCollapsedView insurtechNudgeRejectedCollapsedView, InterfaceC53449i1<Boolean> interfaceC53449i1, C59781c c59781c, InsurtechNudgeRejectedView insurtechNudgeRejectedView, InsurtechDialog insurtechDialog, ArrayList<InsurtechClickstreamAnalyticsData> arrayList, InterfaceC74590v interfaceC74590v) {
            this.f39429d = insurtechNudgeRejectedCollapsedView;
            this.f39430e = interfaceC53449i1;
            this.f39431f = c59781c;
            this.f39432g = insurtechNudgeRejectedView;
            this.f39433h = insurtechDialog;
            this.f39434i = arrayList;
            this.f39435j = interfaceC74590v;
        }

        /* renamed from: h */
        public static final Unit m31869h(C59781c c59781c, InterfaceC53449i1 interfaceC53449i1, InsurtechActionFragment it) {
            Intrinsics.checkNotNullParameter(it, "it");
            C7672e2.m31832A(interfaceC53449i1, Boolean.TRUE);
            if (c59781c != null) {
                c59781c.m186891G3(true);
            }
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m31870g(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            InsurtechNudgeRejectedView insurtechNudgeRejectedView;
            InsurtechDialog insurtechDialog;
            ArrayList<InsurtechClickstreamAnalyticsData> arrayList;
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1552695642, i14, -1, "com.eg.shareduicomponents.insurtech.checkout.ui.InsurtechNudgeRejectedView.<anonymous> (InsurtechNudgeRejectedView.kt:83)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(companion, "Checkout nudge no view");
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7565I = C2043r1.m7565I(C1998d1.m7349l(modifierM15206a, c18518c.m48120B5(interfaceC3048a, i16), c18518c.m48144E5(interfaceC3048a, i16)), null, false, 3, null);
            InsurtechNudgeRejectedCollapsedView insurtechNudgeRejectedCollapsedView = this.f39429d;
            final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f39430e;
            final C59781c c59781c = this.f39431f;
            InsurtechNudgeRejectedView insurtechNudgeRejectedView2 = this.f39432g;
            InsurtechDialog insurtechDialog2 = this.f39433h;
            ArrayList<InsurtechClickstreamAnalyticsData> arrayList2 = this.f39434i;
            InterfaceC74590v interfaceC74590v = this.f39435j;
            C2008g c2008g = C2008g.f10113a;
            C2008g.m mVarM7427h = c2008g.m7427h();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7565I);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            InsurtechNudgeRejectedCollapsedView.Heading heading = insurtechNudgeRejectedCollapsedView.getHeading();
            interfaceC3048a.mo12271u(1337761846);
            if (heading == null) {
                i15 = 0;
            } else {
                i15 = 0;
                C7696j1.m31899b(heading.getInsurtechModuleHeading(), null, interfaceC3048a, 0, 2);
            }
            interfaceC3048a.mo12262r();
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48120B5(interfaceC3048a, i16)), interfaceC3048a, i15);
            InsurtechNudgeRejectedCollapsedView.Action action = insurtechNudgeRejectedCollapsedView.getAction();
            interfaceC3048a.mo12271u(1337771439);
            if (action == null) {
                insurtechNudgeRejectedView = insurtechNudgeRejectedView2;
                insurtechDialog = insurtechDialog2;
                arrayList = arrayList2;
            } else {
                Boolean boolM31867z = C7672e2.m31867z(interfaceC53449i1);
                interfaceC3048a.mo12271u(1337772789);
                if (boolM31867z == null) {
                    insurtechNudgeRejectedView = insurtechNudgeRejectedView2;
                    insurtechDialog = insurtechDialog2;
                    arrayList = arrayList2;
                } else {
                    boolean zBooleanValue = boolM31867z.booleanValue();
                    interfaceC3048a.mo12271u(-1426376130);
                    if (zBooleanValue) {
                        insurtechNudgeRejectedView = insurtechNudgeRejectedView2;
                        insurtechDialog = insurtechDialog2;
                        arrayList = arrayList2;
                    } else {
                        InsurtechButtonFragment insurtechButtonFragment = action.getInsurtechButtonFragment();
                        insurtechNudgeRejectedView = insurtechNudgeRejectedView2;
                        insurtechDialog = insurtechDialog2;
                        arrayList = arrayList2;
                        Modifier modifierM7352o = C1998d1.m7352o(companion, c18518c.m48477u5(interfaceC3048a, i16), 0.0f, 0.0f, 0.0f, 14, null);
                        InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048a, 0);
                        int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
                        InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
                        Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, modifierM7352o);
                        Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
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
                        C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a2, companion3.m14361e());
                        C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
                        Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
                        if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                            interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                            interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                        }
                        C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
                        interfaceC3048a.mo12271u(-1045924860);
                        boolean zMo12203Q = interfaceC3048a.mo12203Q(c59781c);
                        Object objMo12199O = interfaceC3048a.mo12199O();
                        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O = new Function1() { // from class: c92.f2
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return C7672e2.b.m31869h(c59781c, interfaceC53449i1, (InsurtechActionFragment) obj);
                                }
                            };
                            interfaceC3048a.mo12187I(objMo12199O);
                        }
                        interfaceC3048a.mo12262r();
                        C85068u.m267484g(insurtechButtonFragment, null, false, false, (Function1) objMo12199O, interfaceC3048a, 0, 14);
                        interfaceC3048a.mo12244l();
                    }
                    interfaceC3048a.mo12262r();
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048a.mo12262r();
            }
            interfaceC3048a.mo12262r();
            Boolean boolM31867z2 = C7672e2.m31867z(interfaceC53449i1);
            interfaceC3048a.mo12271u(1337795177);
            if (boolM31867z2 != null) {
                boolean zBooleanValue2 = boolM31867z2.booleanValue();
                interfaceC3048a.mo12271u(1337795845);
                if (zBooleanValue2) {
                    C7672e2.m31854m(insurtechNudgeRejectedView, insurtechDialog, c59781c, arrayList, interfaceC74590v, interfaceC3048a, 0, 0);
                }
                interfaceC3048a.mo12262r();
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m31870g(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final void m31832A(InterfaceC53449i1<Boolean> interfaceC53449i1, Boolean bool) {
        interfaceC53449i1.setValue(bool);
    }

    /* renamed from: B */
    public static final Unit m31833B(InsurtechNudgeRejectedView insurtechNudgeRejectedView, InsurtechNudgeRejectedCollapsedView insurtechNudgeRejectedCollapsedView, C59781c c59781c, InsurtechDialog insurtechDialog, InsurtechDialog insurtechDialog2, ArrayList arrayList, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m31866y(insurtechNudgeRejectedView, insurtechNudgeRejectedCollapsedView, c59781c, insurtechDialog, insurtechDialog2, arrayList, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final void m31834C(final InsurancePricePresentation insurancePricePresentation, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(509113407);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(insurancePricePresentation) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(509113407, i15, -1, "com.eg.shareduicomponents.insurtech.checkout.ui.PriceDetailsSection (InsurtechNudgeRejectedView.kt:349)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(companion, "Checkout nudge no price view");
            C2008g.m mVarM7427h = C2008g.f10113a.m7427h();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
            C18465v0.m46468a(insurancePricePresentation.getText(), new AbstractC52073a.e(EnumC52076d.f208150g, null, 0, null, 14, null), C3519q2.m15206a(companion, "Checkout nudge no InsurtechPrice"), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.e.f208129f << 3) | 384, 56);
            C18465v0.m46468a(insurancePricePresentation.getSubstring(), new AbstractC52073a.b(null, null, 0, null, 15, null), C3519q2.m15206a(c2044s.mo7548c(companion, companion2.m12807j()), "Checkout nudge no InsurtechPriceMessage"), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.b.f208126f << 3, 56);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: c92.d2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C7672e2.m31835D(insurancePricePresentation, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: D */
    public static final Unit m31835D(InsurancePricePresentation insurancePricePresentation, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m31834C(insurancePricePresentation, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final void m31840I(ArrayList<InsurtechClickstreamAnalyticsData> arrayList, InterfaceC74590v interfaceC74590v) {
        if (arrayList != null) {
            for (InsurtechClickstreamAnalyticsData insurtechClickstreamAnalyticsData : arrayList) {
                if (Intrinsics.m123810e("TERMS_AND_CONDITION", insurtechClickstreamAnalyticsData.getReferenceId())) {
                    Pair<InsuranceLinkSelected, String> pairM136617a = C43319j.m136617a(insurtechClickstreamAnalyticsData, "Booking Form");
                    InsuranceLinkSelected insuranceLinkSelectedM122967a = pairM136617a.m122967a();
                    String strM122968b = pairM136617a.m122968b();
                    if (insuranceLinkSelectedM122967a != null && strM122968b != null) {
                        interfaceC74590v.track(insuranceLinkSelectedM122967a, strM122968b);
                    }
                }
            }
        }
    }

    /* renamed from: J */
    public static final void m31841J(InsurtechUpdateOfferAction insurtechUpdateOfferAction, InsurtechButtonFragment insurtechButtonFragment, InterfaceC74590v interfaceC74590v, C59781c c59781c) {
        List<InsurtechUpdateOfferAction.EgClickStreamAnalytic> listM132253b;
        if (insurtechUpdateOfferAction != null && (listM132253b = insurtechUpdateOfferAction.m132253b()) != null && !listM132253b.isEmpty()) {
            for (InsurtechUpdateOfferAction.EgClickStreamAnalytic egClickStreamAnalytic : listM132253b) {
                InsurtechPrimaryButtonFragment insurtechPrimaryButtonFragment = insurtechButtonFragment.getInsurtechPrimaryButtonFragment();
                if (insurtechPrimaryButtonFragment != null && Intrinsics.m123810e(insurtechPrimaryButtonFragment.getButton().getUiPrimaryButtonFragment().getEgdsElementId(), egClickStreamAnalytic.getInsurtechClickstreamAnalyticsData().getReferenceId())) {
                    Pair<InsuranceLinkSelected, String> pairM136617a = C43319j.m136617a(egClickStreamAnalytic.getInsurtechClickstreamAnalyticsData(), "Booking Form");
                    InsuranceLinkSelected insuranceLinkSelectedM122967a = pairM136617a.m122967a();
                    String strM122968b = pairM136617a.m122968b();
                    if (insuranceLinkSelectedM122967a != null && strM122968b != null) {
                        interfaceC74590v.track(insuranceLinkSelectedM122967a, strM122968b);
                    }
                }
            }
        }
        if (c59781c != null) {
            c59781c.m186892H3(insurtechUpdateOfferAction);
        }
    }

    /* renamed from: j */
    public static final void m31851j(final AbstractC82441k abstractC82441k, final String str, final String str2, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1783130691);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(abstractC82441k) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1783130691, i15, -1, "com.eg.shareduicomponents.insurtech.checkout.ui.Button (InsurtechNudgeRejectedView.kt:333)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, str);
            EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(abstractC82441k, null, str2, false, false, false, null, 122, null);
            interfaceC3048aMo12172C.mo12271u(392186386);
            boolean z14 = (i15 & 7168) == 2048;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: c92.b2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C7672e2.m31852k(function0);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O, modifierM15206a, null, interfaceC3048aMo12172C, 0, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: c92.c2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C7672e2.m31853l(abstractC82441k, str, str2, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final Unit m31852k(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m31853l(AbstractC82441k abstractC82441k, String str, String str2, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m31851j(abstractC82441k, str, str2, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:123:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01a5  */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m31854m(nu.InsurtechNudgeRejectedView r17, final p390ku.InsurtechDialog r18, final p92.C59781c r19, java.util.ArrayList<nu.InsurtechClickstreamAnalyticsData> r20, final tz2.InterfaceC74590v r21, androidx.compose.runtime.InterfaceC3048a r22, final int r23, final int r24) {
        /*
            Method dump skipped, instructions count: 625
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: c92.C7672e2.m31854m(nu.m1, ku.h1, p92.c, java.util.ArrayList, tz2.v, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: n */
    public static final Unit m31855n(C59781c c59781c, InsurtechButtonFragment insurtechButtonFragment, InterfaceC74590v interfaceC74590v) {
        InsurtechPrimaryButtonFragment.ButtonAction buttonAction;
        InsurtechActionFragment insurtechActionFragment;
        if (c59781c != null) {
            c59781c.m186890F3(true);
        }
        InsurtechPrimaryButtonFragment insurtechPrimaryButtonFragment = insurtechButtonFragment.getInsurtechPrimaryButtonFragment();
        m31841J((insurtechPrimaryButtonFragment == null || (buttonAction = insurtechPrimaryButtonFragment.getButtonAction()) == null || (insurtechActionFragment = buttonAction.getInsurtechActionFragment()) == null) ? null : insurtechActionFragment.getInsurtechUpdateOfferAction(), insurtechButtonFragment, interfaceC74590v, c59781c);
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m31856o(InsurtechNudgeRejectedView insurtechNudgeRejectedView, InsurtechDialog insurtechDialog, C59781c c59781c, ArrayList arrayList, InterfaceC74590v interfaceC74590v, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m31854m(insurtechNudgeRejectedView, insurtechDialog, c59781c, arrayList, interfaceC74590v, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final void m31857p(InsurtechNudgeRejectedView insurtechNudgeRejectedView, final Boolean bool, final InterfaceC74590v interfaceC74590v, final ArrayList<InsurtechClickstreamAnalyticsData> arrayList, InterfaceC3048a interfaceC3048a, final int i14) {
        final InsurtechNudgeRejectedView insurtechNudgeRejectedView2;
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1701100898);
        if ((i14 & 6) == 0) {
            insurtechNudgeRejectedView2 = insurtechNudgeRejectedView;
            i15 = (interfaceC3048aMo12172C.mo12203Q(insurtechNudgeRejectedView2) ? 4 : 2) | i14;
        } else {
            insurtechNudgeRejectedView2 = insurtechNudgeRejectedView;
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(bool) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(arrayList) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1701100898, i15, -1, "com.eg.shareduicomponents.insurtech.checkout.ui.Footer (InsurtechNudgeRejectedView.kt:153)");
            }
            interfaceC3048aMo12172C.mo12271u(1894730619);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C53513x2.m167685f(null, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1894733228);
            C20520z c20520z = new C20520z();
            c20520z.m59846d(interfaceC3048aMo12172C, C20520z.f70476c);
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1894740574);
            if (bool != null) {
                boolean zBooleanValue = bool.booleanValue();
                interfaceC3048aMo12172C.mo12271u(1894741002);
                if (zBooleanValue) {
                    Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "Checkout footer view");
                    C18518c c18518c = C18518c.f60317a;
                    int i16 = C18518c.f60318b;
                    Modifier modifierM7565I = C2043r1.m7565I(C1998d1.m7352o(modifierM15206a, 0.0f, c18518c.m48128C5(interfaceC3048aMo12172C, i16), c18518c.m48128C5(interfaceC3048aMo12172C, i16), c18518c.m48112A5(interfaceC3048aMo12172C, i16), 1, null), null, false, 3, null);
                    InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
                    int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                    InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                    Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7565I);
                    InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
                    Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
                    C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
                    C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
                    Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
                    if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                        interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                        interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                    }
                    C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
                    C2044s c2044s = C2044s.f10280a;
                    List<InsurtechNudgeRejectedView.Footer> listM175074d = insurtechNudgeRejectedView2.m175074d();
                    interfaceC3048aMo12172C.mo12271u(1202665129);
                    if (listM175074d != null) {
                        for (InsurtechNudgeRejectedView.Footer footer : listM175074d) {
                            UpfunnelInsurtechSpannableText upfunnelInsurtechSpannableText = footer.getInsurtechTextWrapperElement().getUpfunnelInsurtechSpannableText();
                            interfaceC3048aMo12172C.mo12271u(1202666810);
                            if (upfunnelInsurtechSpannableText != null) {
                                interfaceC3048aMo12172C.mo12271u(678133817);
                                Iterator<T> it = upfunnelInsurtechSpannableText.m132098a().iterator();
                                while (it.hasNext()) {
                                    EgdsPlainText egdsPlainText = ((UpfunnelInsurtechSpannableText.Content) it.next()).getEgdsPlainText();
                                    interfaceC3048aMo12172C.mo12271u(678136023);
                                    if (egdsPlainText != null) {
                                        C62942w.m195928b(egdsPlainText, C3519q2.m15206a(C1998d1.m7348k(Modifier.INSTANCE, C18518c.f60317a.m48469t5(interfaceC3048aMo12172C, C18518c.f60318b)), "upFunnelPlainText"), 0, 0, null, interfaceC3048aMo12172C, 0, 28);
                                    }
                                    interfaceC3048aMo12172C.mo12262r();
                                }
                                interfaceC3048aMo12172C.mo12262r();
                            }
                            interfaceC3048aMo12172C.mo12262r();
                            final InsurtechStandardLinkWrapper insurtechStandardLinkWrapper = footer.getInsurtechTextWrapperElement().getInsurtechStandardLinkWrapper();
                            interfaceC3048aMo12172C.mo12271u(1202687462);
                            if (insurtechStandardLinkWrapper != null) {
                                EgdsStandardLink egdsStandardLink = insurtechStandardLinkWrapper.getLink().getEgdsStandardLink();
                                interfaceC3048aMo12172C.mo12271u(-1674045734);
                                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(insurtechStandardLinkWrapper) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) | interfaceC3048aMo12172C.mo12203Q(arrayList);
                                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                                if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                                    objMo12199O2 = new Function0() { // from class: c92.w1
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return C7672e2.m31859r(insurtechStandardLinkWrapper, arrayList, interfaceC74590v, interfaceC53449i1);
                                        }
                                    };
                                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                                }
                                interfaceC3048aMo12172C.mo12262r();
                                C62915c0.m195844f(egdsStandardLink, (Function0) objMo12199O2, C3519q2.m15206a(C1998d1.m7348k(Modifier.INSTANCE, C18518c.f60317a.m48469t5(interfaceC3048aMo12172C, C18518c.f60318b)), "upFunnelStandardLink"), 0.0f, Integer.valueOf(C18515R.color.link__default__icon__fill_color), interfaceC3048aMo12172C, 0, 8);
                            }
                            interfaceC3048aMo12172C.mo12262r();
                        }
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    interfaceC3048aMo12172C.mo12244l();
                }
                interfaceC3048aMo12172C.mo12262r();
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            String strM31861t = m31861t(interfaceC53449i1);
            if (strM31861t != null) {
                interfaceC3048aMo12172C.mo12271u(-485612153);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O3 = new a(interfaceC53449i1);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                C68096f.m213731o(strM31861t, c20520z, (Function0) ((KFunction) objMo12199O3), interfaceC3048aMo12172C, (C20520z.f70476c << 3) | 384);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: c92.x1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C7672e2.m31860s(insurtechNudgeRejectedView2, bool, interfaceC74590v, arrayList, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: q */
    public static final void m31858q(InterfaceC53449i1<String> interfaceC53449i1) {
        m31862u(interfaceC53449i1, null);
    }

    /* renamed from: r */
    public static final Unit m31859r(InsurtechStandardLinkWrapper insurtechStandardLinkWrapper, ArrayList arrayList, InterfaceC74590v interfaceC74590v, InterfaceC53449i1 interfaceC53449i1) {
        HttpURI httpURI = insurtechStandardLinkWrapper.getLink().getEgdsStandardLink().getLinkAction().getUiLinkAction().getResource().getUri().getHttpURI();
        String value = httpURI != null ? httpURI.getValue() : null;
        if (value != null) {
            m31863v(interfaceC53449i1, value);
        }
        C68042r.m213549l(interfaceC74590v, insurtechStandardLinkWrapper.getLink().getEgdsStandardLink().getLinkAction().getUiLinkAction().getAnalytics().getClientSideAnalytics());
        m31840I(arrayList, interfaceC74590v);
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m31860s(InsurtechNudgeRejectedView insurtechNudgeRejectedView, Boolean bool, InterfaceC74590v interfaceC74590v, ArrayList arrayList, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m31857p(insurtechNudgeRejectedView, bool, interfaceC74590v, arrayList, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final String m31861t(InterfaceC53449i1<String> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: u */
    public static final void m31862u(InterfaceC53449i1<String> interfaceC53449i1, String str) {
        interfaceC53449i1.setValue(str);
    }

    /* renamed from: v */
    public static final void m31863v(InterfaceC53449i1<String> interfaceC53449i1, String str) {
        m31862u(interfaceC53449i1, str);
    }

    /* renamed from: w */
    public static final void m31864w(final InsurtechNudgeRejectedView insurtechNudgeRejectedView, C59781c c59781c, InsurtechDialog insurtechDialog, ArrayList<InsurtechClickstreamAnalyticsData> arrayList, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        final C59781c c59781c2;
        final InsurtechDialog insurtechDialog2;
        final ArrayList<InsurtechClickstreamAnalyticsData> arrayList2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-199510199);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(insurtechNudgeRejectedView) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(c59781c) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(insurtechDialog) ? 256 : 128;
        }
        int i17 = i15 & 8;
        if (i17 != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(arrayList) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            arrayList2 = arrayList;
            insurtechDialog2 = insurtechDialog;
            c59781c2 = c59781c;
        } else {
            ArrayList<InsurtechClickstreamAnalyticsData> arrayList3 = i17 != 0 ? null : arrayList;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-199510199, i16, -1, "com.eg.shareduicomponents.insurtech.checkout.ui.HeaderForAIG (InsurtechNudgeRejectedView.kt:136)");
            }
            if (insurtechNudgeRejectedView.getResidency() == null) {
                insurtechDialog2 = insurtechDialog;
                c59781c2 = c59781c;
            } else {
                InsurtechNudgeRejectedView.Residency residency = insurtechNudgeRejectedView.getResidency();
                C7724p.m31946g(residency != null ? residency.getInsurtechResidencyModuleFragment() : null, c59781c, insurtechDialog, false, arrayList3, interfaceC3048aMo12172C, (i16 & 1008) | ((i16 << 3) & 57344), 8);
                c59781c2 = c59781c;
                insurtechDialog2 = insurtechDialog;
                C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            arrayList2 = arrayList3;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: c92.y1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C7672e2.m31865x(insurtechNudgeRejectedView, c59781c2, insurtechDialog2, arrayList2, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: x */
    public static final Unit m31865x(InsurtechNudgeRejectedView insurtechNudgeRejectedView, C59781c c59781c, InsurtechDialog insurtechDialog, ArrayList arrayList, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m31864w(insurtechNudgeRejectedView, c59781c, insurtechDialog, arrayList, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:115:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0121  */
    /* renamed from: y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m31866y(@org.jetbrains.annotations.NotNull final nu.InsurtechNudgeRejectedView r26, @org.jetbrains.annotations.NotNull final p390ku.InsurtechNudgeRejectedCollapsedView r27, p92.C59781c r28, p390ku.InsurtechDialog r29, p390ku.InsurtechDialog r30, java.util.ArrayList<nu.InsurtechClickstreamAnalyticsData> r31, androidx.compose.runtime.InterfaceC3048a r32, final int r33, final int r34) {
        /*
            Method dump skipped, instructions count: 493
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: c92.C7672e2.m31866y(nu.m1, ku.j4, p92.c, ku.h1, ku.h1, java.util.ArrayList, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: z */
    public static final Boolean m31867z(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }
}

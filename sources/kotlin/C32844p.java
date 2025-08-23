package kotlin;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1997d0;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.C3107c;
import androidx.compose.p019ui.focus.InterfaceC3114f0;
import androidx.compose.p019ui.graphics.Shadow;
import androidx.compose.p019ui.layout.C3297c0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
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
import cb3.C7835a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.analytics.clickstream.ClickstreamConstants;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18517b;
import com.expediagroup.egds.tokens.C18518c;
import du3.C23268a;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C7423y;
import kotlin.C7424z;
import kotlin.C75355b;
import kotlin.C90423g0;
import kotlin.FontWeight;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import md0.vr0;
import md3.AbstractC52073a;
import md3.AbstractC52077e;
import md3.EnumC52076d;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p166d2.TextFieldValue;
import p197e2.LocaleList;
import p226f1.AbstractC26245g;
import p307i2.C33510a;
import p307i2.C33520k;
import p307i2.C33528s;
import p307i2.LineHeightStyle;
import p307i2.TextGeometricTransform;
import p307i2.TextIndent;
import p396l2.C42759h;
import p396l2.C42774w;
import p607t1.C71323b;
import p607t1.C71326e;
import p607t1.C71327f;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p724x1.C81433t0;
import p724x1.C81435u0;
import p724x1.TextStyle;
import p813zj.ShoppingSortAndFilterButtonTrigger;
import p813zj.UiFloatingActionButton;
import p813zj.UiToolbar;
import pc3.EnumC59867a;
import qr1.C62963h;
import rz2.C66903q;
import sb3.EGDSTextAreaValidation;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import xb3.AbstractC82436f;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;
import xv3.InterfaceC84103o0;

/* compiled from: AiVisualIdentityContent.kt */
@Metadata(m122959d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001ar\u0010\u0013\u001a\u00020\u00072\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002!\u0010\b\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u00070\u00022\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\u0006\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0013\u0010\u0014\u001ap\u0010\u0019\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\b\u0010\f\u001a\u0004\u0018\u00010\u00152!\u0010\u0016\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u00070\u00022\u0006\u0010\u0010\u001a\u00020\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0012\u001a\u00020\u0011H\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001aV\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u00032!\u0010\u0016\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u00070\u00022\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001e\u001a\u0004\u0018\u00010\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\u001f\u0010 \u001ar\u0010(\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010%\u001a\u00020$2\b\u0010\f\u001a\u0004\u0018\u00010\u00152\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00110!2!\u0010'\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u00070\u0002H\u0003¢\u0006\u0004\b(\u0010)\u001a\u0017\u0010*\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0011H\u0003¢\u0006\u0004\b*\u0010+\u001aB\u0010.\u001a\u00020\u00072\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2!\u0010-\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(,\u0012\u0004\u0012\u00020\u00070\u0002H\u0003¢\u0006\u0004\b.\u0010/\u001a\u0017\u00103\u001a\u0002022\u0006\u00101\u001a\u000200H\u0007¢\u0006\u0004\b3\u00104¨\u00065"}, m122960d2 = {"Lzj/fd;", "toolbar", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "filtersApplied", "", "onSheetClose", "Lzj/m8$n;", "textInput", "Lzj/m8$b;", "applyAction", "", "Lzj/m8$l;", "suggestions", "errorMessage", "", "showBetaMessaging", "o", "(Lzj/fd;Lkotlin/jvm/functions/Function1;Lzj/m8$n;Lzj/m8$b;Ljava/util/List;Ljava/lang/String;ZLandroidx/compose/runtime/a;II)V", "Lzj/ad;", "onDoneClick", "Lke/l;", "closeAnalytics", "z", "(Lzj/m8$n;Ljava/util/List;Lzj/ad;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Lke/l;ZLandroidx/compose/runtime/a;I)V", ClickstreamConstants.SEARCH_CATEGORY, "Ltz2/v;", "tracking", "searchAnalytics", "I", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Ltz2/v;Lke/l;Lke/l;)V", "Ln0/i1;", "Ld2/q0;", "selected", "Landroid/content/Context;", "context", "showButton", "onSearchAction", "x", "(Lzj/m8$n;Ln0/i1;Ljava/lang/String;Landroid/content/Context;Lzj/ad;Ln0/i1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "t", "(ZLandroidx/compose/runtime/a;I)V", "filterApplied", "onClick", "C", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lmd3/e;", "typographyStyle", "Lx1/v0;", "H", "(Lmd3/e;Landroidx/compose/runtime/a;I)Lx1/v0;", "sort-and-filter_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: hr2.p */
/* loaded from: classes2.dex */
public final class C32844p {

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hr2.p$a */
    public static final class a extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3673l0 f123690d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C3673l0 c3673l0) {
            super(1);
            this.f123690d = c3673l0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C3679o0.m15752a(semantics, this.f123690d);
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: hr2.p$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f123691d;

        /* renamed from: e */
        public final /* synthetic */ ConstraintLayoutScope f123692e;

        /* renamed from: f */
        public final /* synthetic */ Function0 f123693f;

        /* renamed from: g */
        public final /* synthetic */ String f123694g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53449i1 f123695h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC74590v f123696i;

        /* renamed from: j */
        public final /* synthetic */ ShoppingSortAndFilterButtonTrigger.TextInput f123697j;

        /* renamed from: k */
        public final /* synthetic */ UiFloatingActionButton f123698k;

        /* renamed from: l */
        public final /* synthetic */ InterfaceC53449i1 f123699l;

        /* renamed from: m */
        public final /* synthetic */ Context f123700m;

        /* renamed from: n */
        public final /* synthetic */ InterfaceC53449i1 f123701n;

        /* renamed from: o */
        public final /* synthetic */ Function1 f123702o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(ConstraintLayoutScope constraintLayoutScope, int i14, Function0 function0, String str, InterfaceC53449i1 interfaceC53449i1, InterfaceC74590v interfaceC74590v, ShoppingSortAndFilterButtonTrigger.TextInput textInput, UiFloatingActionButton uiFloatingActionButton, InterfaceC53449i1 interfaceC53449i12, Context context, InterfaceC53449i1 interfaceC53449i13, Function1 function1) {
            super(2);
            this.f123692e = constraintLayoutScope;
            this.f123693f = function0;
            this.f123694g = str;
            this.f123695h = interfaceC53449i1;
            this.f123696i = interfaceC74590v;
            this.f123697j = textInput;
            this.f123698k = uiFloatingActionButton;
            this.f123699l = interfaceC53449i12;
            this.f123700m = context;
            this.f123701n = interfaceC53449i13;
            this.f123702o = function1;
            this.f123691d = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            ConstraintLayoutScope constraintLayoutScope;
            C3662g c3662g;
            int i15;
            C3662g c3662g2;
            Icon icon;
            String token;
            Integer numM195971l;
            if (((i14 & 11) ^ 2) == 0 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            int helpersHashCode = this.f123692e.getHelpersHashCode();
            this.f123692e.mo15579m();
            ConstraintLayoutScope constraintLayoutScope2 = this.f123692e;
            interfaceC3048a.mo12271u(-392884927);
            ConstraintLayoutScope.C3648a c3648aM15582q = constraintLayoutScope2.m15582q();
            C3662g c3662gM15583a = c3648aM15582q.m15583a();
            C3662g c3662gM15584b = c3648aM15582q.m15584b();
            if (this.f123694g.length() > 0 && !((Boolean) this.f123695h.getValue()).booleanValue()) {
                InterfaceC74590v.a.m234672f(this.f123696i, "HOT.SR.AISearch.error", "No matches error occured", vr0.f205001h.getRawValue(), null, 8, null);
                this.f123695h.setValue(Boolean.TRUE);
            }
            interfaceC3048a.mo12271u(1511358483);
            ShoppingSortAndFilterButtonTrigger.TextInput textInput = this.f123697j;
            if (textInput == null) {
                i15 = helpersHashCode;
                constraintLayoutScope = constraintLayoutScope2;
                c3662g2 = c3662gM15584b;
                c3662g = c3662gM15583a;
            } else {
                Modifier.Companion companion = Modifier.INSTANCE;
                Modifier modifierM7572g = C2043r1.m7572g(companion, 0.87f);
                interfaceC3048a.mo12271u(470876061);
                Object objMo12199O = interfaceC3048a.mo12199O();
                InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
                if (objMo12199O == companion2.m12453a()) {
                    objMo12199O = c.f123703d;
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                Modifier modifierM15580o = constraintLayoutScope2.m15580o(modifierM7572g, c3662gM15583a, (Function1) objMo12199O);
                interfaceC3048a.mo12271u(470879702);
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (objMo12199O2 == companion2.m12453a()) {
                    objMo12199O2 = d.f123704d;
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                interfaceC3048a.mo12262r();
                Modifier modifierM8471d = C2258n.m8471d(modifierM15580o, false, null, null, (Function0) objMo12199O2, 7, null);
                interfaceC3048a.mo12271u(470881892);
                Object objMo12199O3 = interfaceC3048a.mo12199O();
                if (objMo12199O3 == companion2.m12453a()) {
                    objMo12199O3 = e.f123705d;
                    interfaceC3048a.mo12187I(objMo12199O3);
                }
                interfaceC3048a.mo12262r();
                Modifier modifierM241497e = C77028m.m241497e(modifierM8471d, false, (Function1) objMo12199O3);
                InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
                int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM241497e);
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
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
                C2024l c2024l = C2024l.f10204a;
                interfaceC3048a.mo12271u(771469217);
                boolean zMo12268t = interfaceC3048a.mo12268t(this.f123699l) | interfaceC3048a.mo12203Q(this.f123696i);
                Object objMo12199O4 = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O4 == companion2.m12453a()) {
                    objMo12199O4 = new f(this.f123699l, this.f123696i);
                    interfaceC3048a.mo12187I(objMo12199O4);
                }
                interfaceC3048a.mo12262r();
                Modifier modifierM12936a = C3107c.m12936a(companion, (Function1) objMo12199O4);
                String label = textInput.getLabel();
                TextFieldValue textFieldValue = (TextFieldValue) this.f123699l.getValue();
                EGDSTextAreaValidation eGDSTextAreaValidation = new EGDSTextAreaValidation(null, 100, null, null, null, 29, null);
                String str = this.f123694g;
                interfaceC3048a.mo12271u(771497191);
                boolean zMo12268t2 = interfaceC3048a.mo12268t(this.f123699l);
                Object objMo12199O5 = interfaceC3048a.mo12199O();
                if (zMo12268t2 || objMo12199O5 == companion2.m12453a()) {
                    objMo12199O5 = new g(this.f123699l);
                    interfaceC3048a.mo12187I(objMo12199O5);
                }
                interfaceC3048a.mo12262r();
                constraintLayoutScope = constraintLayoutScope2;
                c3662g = c3662gM15583a;
                i15 = helpersHashCode;
                c3662g2 = c3662gM15584b;
                C75355b.m236224c(label, textFieldValue, modifierM12936a, "Hotels with breakfast", str, eGDSTextAreaValidation, false, false, false, 2, 0, null, null, (Function1) objMo12199O5, interfaceC3048a, (EGDSTextAreaValidation.f272800f << 15) | 805309440, 0, 7616);
                interfaceC3048a.mo12244l();
                Unit unit = Unit.f159932a;
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(1511417905);
            UiFloatingActionButton uiFloatingActionButton = this.f123698k;
            if (uiFloatingActionButton != null) {
                AbstractC82441k.Primary primary = new AbstractC82441k.Primary(EnumC82438h.f340256j);
                UiFloatingActionButton.Icon icon2 = uiFloatingActionButton.getIcon();
                EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(primary, new AbstractC82436f.IconOnly((icon2 == null || (icon = icon2.getIcon()) == null || (token = icon.getToken()) == null || (numM195971l = C62963h.m195971l(token, this.f123700m, "icon__")) == null) ? C18515R.drawable.icon__search : numM195971l.intValue(), null, 2, null), null, false, !uiFloatingActionButton.getDisabled() && ((Boolean) this.f123701n.getValue()).booleanValue() && ((TextFieldValue) this.f123699l.getValue()).m62133h().length() <= 100, false, null, 108, null);
                Modifier.Companion companion4 = Modifier.INSTANCE;
                interfaceC3048a.mo12271u(470954009);
                C3662g c3662g3 = c3662g;
                boolean zMo12268t3 = interfaceC3048a.mo12268t(c3662g3);
                Object objMo12199O6 = interfaceC3048a.mo12199O();
                if (zMo12268t3 || objMo12199O6 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O6 = new h(c3662g3);
                    interfaceC3048a.mo12187I(objMo12199O6);
                }
                interfaceC3048a.mo12262r();
                Modifier modifierM15580o2 = constraintLayoutScope.m15580o(companion4, c3662g2, (Function1) objMo12199O6);
                interfaceC3048a.mo12271u(470960368);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(uiFloatingActionButton);
                Object objMo12199O7 = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O7 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O7 = new i(uiFloatingActionButton);
                    interfaceC3048a.mo12187I(objMo12199O7);
                }
                interfaceC3048a.mo12262r();
                Modifier modifierM241498f = C77028m.m241498f(modifierM15580o2, false, (Function1) objMo12199O7, 1, null);
                interfaceC3048a.mo12271u(470967162);
                boolean zMo12268t4 = interfaceC3048a.mo12268t(this.f123702o) | interfaceC3048a.mo12268t(this.f123699l);
                Object objMo12199O8 = interfaceC3048a.mo12199O();
                if (zMo12268t4 || objMo12199O8 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O8 = new j(this.f123702o, this.f123699l);
                    interfaceC3048a.mo12187I(objMo12199O8);
                }
                interfaceC3048a.mo12262r();
                EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O8, modifierM241498f, null, interfaceC3048a, 0, 8);
                Unit unit2 = Unit.f159932a;
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12262r();
            if (this.f123692e.getHelpersHashCode() != i15) {
                this.f123693f.invoke();
            }
        }
    }

    /* compiled from: AiVisualIdentityContent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hr2.p$c */
    public static final class c implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public static final c f123703d = new c();

        /* renamed from: a */
        public final void m97396a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            C3660f.m15635e(constrainAs, constrainAs.getParent(), 0.0f, 2, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m97396a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: AiVisualIdentityContent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hr2.p$e */
    public static final class e implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public static final e f123705d = new e();

        /* renamed from: a */
        public final void m97398a(InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241632d0(semantics, "Refine your search");
            C77035t.m241598D0(semantics, true);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            m97398a(interfaceC77038w);
            return Unit.f159932a;
        }
    }

    /* compiled from: AiVisualIdentityContent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hr2.p$f */
    public static final class f implements Function1<InterfaceC3114f0, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<TextFieldValue> f123706d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f123707e;

        public f(InterfaceC53449i1<TextFieldValue> interfaceC53449i1, InterfaceC74590v interfaceC74590v) {
            this.f123706d = interfaceC53449i1;
            this.f123707e = interfaceC74590v;
        }

        /* renamed from: a */
        public final void m97399a(InterfaceC3114f0 state) {
            Intrinsics.checkNotNullParameter(state, "state");
            if (state.mo12972a()) {
                String strM62133h = this.f123706d.getValue().m62133h();
                InterfaceC53449i1<TextFieldValue> interfaceC53449i1 = this.f123706d;
                interfaceC53449i1.setValue(TextFieldValue.m62127d(interfaceC53449i1.getValue(), null, C81435u0.m257777a(strM62133h.length()), null, 5, null));
                InterfaceC74590v.a.m234672f(this.f123707e, "HOT.SR.AISearch.Focused", "User started typing in AI search", vr0.f205000g.getRawValue(), null, 8, null);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3114f0 interfaceC3114f0) {
            m97399a(interfaceC3114f0);
            return Unit.f159932a;
        }
    }

    /* compiled from: AiVisualIdentityContent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hr2.p$g */
    public static final class g implements Function1<TextFieldValue, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<TextFieldValue> f123708d;

        public g(InterfaceC53449i1<TextFieldValue> interfaceC53449i1) {
            this.f123708d = interfaceC53449i1;
        }

        /* renamed from: a */
        public final void m97400a(TextFieldValue newValue) {
            Intrinsics.checkNotNullParameter(newValue, "newValue");
            this.f123708d.setValue(newValue);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TextFieldValue textFieldValue) {
            m97400a(textFieldValue);
            return Unit.f159932a;
        }
    }

    /* compiled from: AiVisualIdentityContent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: hr2.p$h */
    public static final class h implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3662g f123709d;

        public h(C3662g c3662g) {
            this.f123709d = c3662g;
        }

        /* renamed from: a */
        public final void m97401a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3681p0.a.m15753a(constrainAs.getStart(), this.f123709d.getEnd(), C42759h.m134762p(8), 0.0f, 4, null);
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), this.f123709d.getTop(), C42759h.m134762p(22), 0.0f, 4, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m97401a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: AiVisualIdentityContent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hr2.p$i */
    public static final class i implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ UiFloatingActionButton f123710d;

        public i(UiFloatingActionButton uiFloatingActionButton) {
            this.f123710d = uiFloatingActionButton;
        }

        /* renamed from: a */
        public final void m97402a(InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            String accessibility = this.f123710d.getAccessibility();
            if (accessibility != null) {
                C77035t.m241632d0(semantics, accessibility);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            m97402a(interfaceC77038w);
            return Unit.f159932a;
        }
    }

    /* compiled from: AiVisualIdentityContent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hr2.p$j */
    public static final class j implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function1<String, Unit> f123711d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<TextFieldValue> f123712e;

        /* JADX WARN: Multi-variable type inference failed */
        public j(Function1<? super String, Unit> function1, InterfaceC53449i1<TextFieldValue> interfaceC53449i1) {
            this.f123711d = function1;
            this.f123712e = interfaceC53449i1;
        }

        /* renamed from: a */
        public final void m97403a() {
            this.f123711d.invoke(this.f123712e.getValue().m62133h());
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            m97403a();
            return Unit.f159932a;
        }
    }

    /* compiled from: AiVisualIdentityContent.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.sortandfilter.quickaccess.AiVisualIdentityContentKt$QuickAccessCenteredSheetContent$1$1", m123675f = "AiVisualIdentityContent.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: hr2.p$k */
    public static final class k extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f123713d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f123714e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f123715f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC53449i1<Boolean> interfaceC53449i12, Continuation<? super k> continuation) {
            super(2, continuation);
            this.f123714e = interfaceC53449i1;
            this.f123715f = interfaceC53449i12;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new k(this.f123714e, this.f123715f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f123713d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f123714e.setValue(this.f123715f.getValue());
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((k) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: A */
    public static final Unit m97361A(Function1 function1, InterfaceC74590v interfaceC74590v, UiFloatingActionButton uiFloatingActionButton, ClientSideAnalytics clientSideAnalytics, String search) {
        UiFloatingActionButton.Analytics analytics;
        Intrinsics.checkNotNullParameter(search, "search");
        m97369I(search, function1, interfaceC74590v, (uiFloatingActionButton == null || (analytics = uiFloatingActionButton.getAnalytics()) == null) ? null : analytics.getClientSideAnalytics(), clientSideAnalytics);
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final Unit m97362B(ShoppingSortAndFilterButtonTrigger.TextInput textInput, List list, UiFloatingActionButton uiFloatingActionButton, Function1 function1, String str, ClientSideAnalytics clientSideAnalytics, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m97395z(textInput, list, uiFloatingActionButton, function1, str, clientSideAnalytics, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v3, types: [boolean, int] */
    /* renamed from: C */
    public static final void m97363C(final List<ShoppingSortAndFilterButtonTrigger.Suggestion> list, final Function1<? super String, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2018378364);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        int i16 = i15;
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2018378364, i16, -1, "com.eg.shareduicomponents.sortandfilter.quickaccess.SuggestionsContent (AiVisualIdentityContent.kt:392)");
            }
            List<ShoppingSortAndFilterButtonTrigger.Suggestion> list2 = list;
            if (list2 == null || list2.isEmpty()) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hr2.c
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C32844p.m97364D(list, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            Object objMo12231e = interfaceC3048aMo12172C.mo12231e(C66903q.m209722U());
            if (objMo12231e == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) objMo12231e).getTracking();
            Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            float f14 = 0.0f;
            ?? r54 = 1;
            Object obj = null;
            Modifier modifierM7573h = C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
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
            interfaceC3048aMo12172C.mo12271u(1071920286);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                final ShoppingSortAndFilterButtonTrigger.Suggestion suggestion = (ShoppingSortAndFilterButtonTrigger.Suggestion) it.next();
                Modifier.Companion companion2 = Modifier.INSTANCE;
                Modifier modifierM7573h2 = C2043r1.m7573h(companion2, f14, r54, obj);
                interfaceC3048aMo12172C.mo12271u(655128452);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(suggestion);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: hr2.d
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return C32844p.m97365E(suggestion, (InterfaceC77038w) obj2);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                Modifier modifierM241497e = C77028m.m241497e(modifierM7573h2, r54, (Function1) objMo12199O);
                interfaceC3048aMo12172C.mo12271u(655135869);
                boolean zMo12203Q2 = ((i16 & 112) == 32 ? r54 : false) | interfaceC3048aMo12172C.mo12203Q(suggestion) | interfaceC3048aMo12172C.mo12203Q(tracking);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: hr2.e
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C32844p.m97366F(function1, suggestion, tracking);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                Modifier modifierM8471d = C2258n.m8471d(modifierM241497e, false, null, null, (Function0) objMo12199O2, 7, null);
                InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 0);
                int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM8471d);
                InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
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
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
                C2038p1 c2038p1 = C2038p1.f10238a;
                Integer numM195971l = C62963h.m195971l(suggestion.getIcon().getIcon().getToken(), context, "icon__");
                C18470y.m46501b(C71326e.m223049c(numM195971l != null ? numM195971l.intValue() : C18515R.drawable.icon__search, interfaceC3048aMo12172C, 0), EnumC59867a.f237976g, null, null, null, interfaceC3048aMo12172C, 48, 28);
                C18518c c18518c = C18518c.f60317a;
                int i17 = C18518c.f60318b;
                C2049t1.m7612a(C2043r1.m7557A(companion2, c18518c.m48225O6(interfaceC3048aMo12172C, i17)), interfaceC3048aMo12172C, 0);
                InterfaceC3048a interfaceC3048a2 = interfaceC3048aMo12172C;
                C18465v0.m46468a(suggestion.getText(), new AbstractC52073a.c(EnumC52076d.f208148e, null, 0, null, 14, null), null, 0, 0, null, interfaceC3048a2, AbstractC52073a.c.f208127f << 3, 60);
                interfaceC3048aMo12172C = interfaceC3048a2;
                interfaceC3048aMo12172C.mo12244l();
                C2049t1.m7612a(C2043r1.m7574i(companion2, c18518c.m48128C5(interfaceC3048aMo12172C, i17)), interfaceC3048aMo12172C, 0);
                tracking = tracking;
                obj = null;
                r54 = 1;
                it = it;
                i16 = i16;
                f14 = 0.0f;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: hr2.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C32844p.m97367G(list, function1, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: D */
    public static final Unit m97364D(List list, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m97363C(list, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Unit m97365E(ShoppingSortAndFilterButtonTrigger.Suggestion suggestion, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String accessibilityLabel = suggestion.getAccessibilityLabel();
        if (accessibilityLabel != null) {
            C77035t.m241632d0(semantics, accessibilityLabel);
        }
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final Unit m97366F(Function1 function1, ShoppingSortAndFilterButtonTrigger.Suggestion suggestion, InterfaceC74590v interfaceC74590v) {
        function1.invoke(suggestion.getText());
        ShoppingSortAndFilterButtonTrigger.ImpressionAnalytics impressionAnalytics = suggestion.getImpressionAnalytics();
        String referrerId = impressionAnalytics != null ? impressionAnalytics.getReferrerId() : null;
        String str = referrerId == null ? "" : referrerId;
        ShoppingSortAndFilterButtonTrigger.ImpressionAnalytics impressionAnalytics2 = suggestion.getImpressionAnalytics();
        String linkName = impressionAnalytics2 != null ? impressionAnalytics2.getLinkName() : null;
        InterfaceC74590v.a.m234672f(interfaceC74590v, str, linkName == null ? "" : linkName, vr0.f205000g.getRawValue(), null, 8, null);
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final Unit m97367G(List list, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m97363C(list, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: H */
    public static final TextStyle m97368H(@NotNull AbstractC52077e typographyStyle, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(typographyStyle, "typographyStyle");
        interfaceC3048a.mo12271u(-1441563478);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1441563478, i14, -1, "com.eg.shareduicomponents.sortandfilter.quickaccess.getTextStyle (AiVisualIdentityContent.kt:439)");
        }
        TextStyle textStyle = new TextStyle(C71323b.m223039a(typographyStyle.mo163789a(), interfaceC3048a, 0), C42774w.m134875e(C71327f.m223050a(typographyStyle.mo163791c(), interfaceC3048a, 0)), (FontWeight) null, (C7423y) null, (C7424z) null, C18517b.m48104b(), (String) null, 0L, (C33510a) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (C33520k) null, (Shadow) null, (AbstractC26245g) null, 0, 0, C42774w.m134875e(C71327f.m223050a(typographyStyle.mo163794f(), interfaceC3048a, 0)), (TextIndent) null, C7835a.m32276b(), (LineHeightStyle) null, 0, 0, (C33528s) null, 16121820, (DefaultConstructorMarker) null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return textStyle;
    }

    /* renamed from: I */
    public static final void m97369I(String str, Function1<? super String, Unit> function1, InterfaceC74590v interfaceC74590v, ClientSideAnalytics clientSideAnalytics, ClientSideAnalytics clientSideAnalytics2) {
        vr0 eventType;
        vr0 eventType2;
        function1.invoke(str);
        String rawValue = null;
        if (StringsKt.m130339n0(str)) {
            String referrerId = clientSideAnalytics2 != null ? clientSideAnalytics2.getReferrerId() : null;
            String str2 = referrerId == null ? "" : referrerId;
            String linkName = clientSideAnalytics2 != null ? clientSideAnalytics2.getLinkName() : null;
            if (clientSideAnalytics2 != null && (eventType2 = clientSideAnalytics2.getEventType()) != null) {
                rawValue = eventType2.getRawValue();
            }
            InterfaceC74590v.a.m234672f(interfaceC74590v, str2, linkName, rawValue, null, 8, null);
            return;
        }
        String referrerId2 = clientSideAnalytics != null ? clientSideAnalytics.getReferrerId() : null;
        String str3 = referrerId2 == null ? "" : referrerId2;
        String linkName2 = clientSideAnalytics != null ? clientSideAnalytics.getLinkName() : null;
        String str4 = linkName2 == null ? "" : linkName2;
        if (clientSideAnalytics != null && (eventType = clientSideAnalytics.getEventType()) != null) {
            rawValue = eventType.getRawValue();
        }
        InterfaceC74590v.a.m234672f(interfaceC74590v, str3, str4, rawValue, null, 8, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:151:0x039a  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x03b0  */
    /* JADX WARN: Removed duplicated region for block: B:155:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0105  */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m97384o(final p813zj.UiToolbar r71, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r72, final p813zj.ShoppingSortAndFilterButtonTrigger.TextInput r73, final p813zj.ShoppingSortAndFilterButtonTrigger.ApplyAction r74, final java.util.List<p813zj.ShoppingSortAndFilterButtonTrigger.Suggestion> r75, @org.jetbrains.annotations.NotNull final java.lang.String r76, boolean r77, androidx.compose.runtime.InterfaceC3048a r78, final int r79, final int r80) {
        /*
            Method dump skipped, instructions count: 952
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C32844p.m97384o(zj.fd, kotlin.jvm.functions.Function1, zj.m8$n, zj.m8$b, java.util.List, java.lang.String, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: p */
    public static final Unit m97385p(UiToolbar uiToolbar, InterfaceC77038w semantics) {
        UiToolbar.Actions actions;
        UiToolbar.Primary primary;
        String accessibility;
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        if (uiToolbar != null && (actions = uiToolbar.getActions()) != null && (primary = actions.getPrimary()) != null && (accessibility = primary.getAccessibility()) != null) {
            C77035t.m241632d0(semantics, accessibility);
        }
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m97386q(Function1 function1, InterfaceC74590v interfaceC74590v, ClientSideAnalytics clientSideAnalytics) {
        vr0 eventType;
        function1.invoke("");
        String rawValue = null;
        String referrerId = clientSideAnalytics != null ? clientSideAnalytics.getReferrerId() : null;
        String str = referrerId == null ? "" : referrerId;
        String linkName = clientSideAnalytics != null ? clientSideAnalytics.getLinkName() : null;
        if (clientSideAnalytics != null && (eventType = clientSideAnalytics.getEventType()) != null) {
            rawValue = eventType.getRawValue();
        }
        InterfaceC74590v.a.m234672f(interfaceC74590v, str, linkName, rawValue, null, 8, null);
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m97387r(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, "AI filters");
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m97388s(UiToolbar uiToolbar, Function1 function1, ShoppingSortAndFilterButtonTrigger.TextInput textInput, ShoppingSortAndFilterButtonTrigger.ApplyAction applyAction, List list, String str, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m97384o(uiToolbar, function1, textInput, applyAction, list, str, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final void m97389t(final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1948994141);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1948994141, i15, -1, "com.eg.shareduicomponents.sortandfilter.quickaccess.BadgeAndInputDescription (AiVisualIdentityContent.kt:334)");
            }
            if (!z14) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hr2.l
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C32844p.m97390u(z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(companion, "QuickAccessCenteredSheetBadgedAndInput");
            C2008g c2008g = C2008g.f10113a;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7434o(c18518c.m48112A5(interfaceC3048aMo12172C, i16)), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
            C1997d0.m7318a(companion, c2008g.m7434o(c18518c.m48112A5(interfaceC3048aMo12172C, i16)), c2008g.m7434o(c18518c.m48112A5(interfaceC3048aMo12172C, i16)), 0, 0, null, C32854r.f123792a.m97498a(), interfaceC3048aMo12172C, 1572870, 56);
            interfaceC3048aMo12172C.mo12271u(643706082);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: hr2.m
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C32844p.m97391v((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18400a1.m45686b("Let us know what you’re looking for and we’ll help you find your perfect stay.", AbstractC52077e.w.f208369b, C77028m.m241498f(companion, false, (Function1) objMo12199O, 1, null), null, true, null, null, 0, interfaceC3048aMo12172C, (AbstractC52077e.w.f208378k << 3) | 24582, 232);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: hr2.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C32844p.m97392w(z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: u */
    public static final Unit m97390u(boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m97389t(z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m97391v(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, "Let us know what you’re looking for and we’ll help you find your perfect stay.");
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m97392w(boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m97389t(z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final void m97393x(final ShoppingSortAndFilterButtonTrigger.TextInput textInput, final InterfaceC53449i1<TextFieldValue> interfaceC53449i1, final String str, final Context context, final UiFloatingActionButton uiFloatingActionButton, final InterfaceC53449i1<Boolean> interfaceC53449i12, final Function1<? super String, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC53449i1 interfaceC53449i13;
        Object obj;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1314471366);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(textInput) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(interfaceC53449i1) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(context) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(uiFloatingActionButton) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(interfaceC53449i12) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((599187 & i15) == 599186 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1314471366, i15, -1, "com.eg.shareduicomponents.sortandfilter.quickaccess.InputSearchAndAction (AiVisualIdentityContent.kt:243)");
            }
            Object objMo12231e = interfaceC3048aMo12172C.mo12231e(C66903q.m209722U());
            if (objMo12231e == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            InterfaceC74590v tracking = ((InterfaceC74591w) objMo12231e).getTracking();
            interfaceC3048aMo12172C.mo12271u(-409795913);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC53449i1 interfaceC53449i14 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12197N(-270267587);
            Modifier.Companion companion2 = Modifier.INSTANCE;
            interfaceC3048aMo12172C.mo12197N(-3687241);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new C3673l0();
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12221Z();
            C3673l0 c3673l0 = (C3673l0) objMo12199O2;
            interfaceC3048aMo12172C.mo12197N(-3687241);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new ConstraintLayoutScope();
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12221Z();
            ConstraintLayoutScope constraintLayoutScope = (ConstraintLayoutScope) objMo12199O3;
            interfaceC3048aMo12172C.mo12197N(-3687241);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O4 == companion.m12453a()) {
                interfaceC53449i13 = interfaceC53449i14;
                obj = null;
                objMo12199O4 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            } else {
                interfaceC53449i13 = interfaceC53449i14;
                obj = null;
            }
            interfaceC3048aMo12172C.mo12221Z();
            Pair<InterfaceC3321k0, Function0<Unit>> pairM15574j = ConstraintLayoutKt.m15574j(257, constraintLayoutScope, (InterfaceC53449i1) objMo12199O4, c3673l0, interfaceC3048aMo12172C, 4544);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            C3297c0.m13978a(C77028m.m241498f(companion2, false, new a(c3673l0), 1, obj), C76975c.m241305b(interfaceC3048aMo12172C, -819894182, true, new b(constraintLayoutScope, 0, pairM15574j.m122968b(), str, interfaceC53449i13, tracking, textInput, uiFloatingActionButton, interfaceC53449i1, context, interfaceC53449i12, function1)), pairM15574j.m122967a(), interfaceC3048aMo12172C, 48, 0);
            interfaceC3048aMo12172C.mo12221Z();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hr2.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C32844p.m97394y(textInput, interfaceC53449i1, str, context, uiFloatingActionButton, interfaceC53449i12, function1, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: y */
    public static final Unit m97394y(ShoppingSortAndFilterButtonTrigger.TextInput textInput, InterfaceC53449i1 interfaceC53449i1, String str, Context context, UiFloatingActionButton uiFloatingActionButton, InterfaceC53449i1 interfaceC53449i12, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m97393x(textInput, interfaceC53449i1, str, context, uiFloatingActionButton, interfaceC53449i12, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final void m97395z(final ShoppingSortAndFilterButtonTrigger.TextInput textInput, final List<ShoppingSortAndFilterButtonTrigger.Suggestion> list, final UiFloatingActionButton uiFloatingActionButton, final Function1<? super String, Unit> function1, final String str, final ClientSideAnalytics clientSideAnalytics, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        Object objM167685f;
        Context context;
        String value;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1386441955);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(textInput) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(list) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(uiFloatingActionButton) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(clientSideAnalytics) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        int i16 = i15;
        if ((599187 & i16) == 599186 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1386441955, i16, -1, "com.eg.shareduicomponents.sortandfilter.quickaccess.QuickAccessCenteredSheetContent (AiVisualIdentityContent.kt:157)");
            }
            Context context2 = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            Object objMo12231e = interfaceC3048aMo12172C.mo12231e(C66903q.m209722U());
            if (objMo12231e == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) objMo12231e).getTracking();
            interfaceC3048aMo12172C.mo12271u(105691663);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                if (textInput == null || (value = textInput.getValue()) == null) {
                    value = "";
                }
                InterfaceC53449i1 interfaceC53449i1M167685f = C53513x2.m167685f(new TextFieldValue(value, 0L, (C81433t0) null, 6, (DefaultConstructorMarker) null), null, 2, null);
                interfaceC3048aMo12172C.mo12187I(interfaceC53449i1M167685f);
                objMo12199O = interfaceC53449i1M167685f;
            }
            InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            TextFieldValue textFieldValue = (TextFieldValue) interfaceC53449i1.getValue();
            interfaceC3048aMo12172C.mo12271u(105701074);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(textFieldValue);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O2 == companion.m12453a()) {
                objM167685f = C53513x2.m167685f(Boolean.valueOf(!StringsKt.m130339n0(((TextFieldValue) interfaceC53449i1.getValue()).m62133h())), null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objM167685f);
            } else {
                objM167685f = objMo12199O2;
            }
            InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objM167685f;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(105704199);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                context = context2;
                objMo12199O3 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            } else {
                context = context2;
            }
            InterfaceC53449i1 interfaceC53449i13 = (InterfaceC53449i1) objMo12199O3;
            interfaceC3048aMo12172C.mo12262r();
            Object value2 = interfaceC53449i12.getValue();
            interfaceC3048aMo12172C.mo12271u(105706974);
            boolean zMo12268t2 = interfaceC3048aMo12172C.mo12268t(interfaceC53449i12);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t2 || objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new k(interfaceC53449i13, interfaceC53449i12, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(value2, (Function2) objMo12199O4, interfaceC3048aMo12172C, 0);
            Modifier.Companion companion2 = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            Modifier modifierM7351n = C1998d1.m7351n(companion2, c18518c.m48144E5(interfaceC3048aMo12172C, i17), c18518c.m48120B5(interfaceC3048aMo12172C, i17), c18518c.m48144E5(interfaceC3048aMo12172C, i17), c18518c.m48120B5(interfaceC3048aMo12172C, i17));
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7351n);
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
            m97389t(z14, interfaceC3048aMo12172C, (i16 >> 18) & 14);
            C2049t1.m7612a(C2043r1.m7574i(companion2, c18518c.m48144E5(interfaceC3048aMo12172C, i17)), interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12271u(2019104894);
            boolean zMo12203Q = ((i16 & 7168) == 2048) | interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(uiFloatingActionButton) | interfaceC3048aMo12172C.mo12203Q(clientSideAnalytics);
            Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O5 == companion.m12453a()) {
                objMo12199O5 = new Function1() { // from class: hr2.j
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C32844p.m97361A(function1, tracking, uiFloatingActionButton, clientSideAnalytics, (String) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O5);
            }
            interfaceC3048aMo12172C.mo12262r();
            int i18 = i16 >> 6;
            m97393x(textInput, interfaceC53449i1, str, context, uiFloatingActionButton, interfaceC53449i13, (Function1) objMo12199O5, interfaceC3048aMo12172C, (i16 & 14) | 196656 | (i18 & 896) | (57344 & (i16 << 6)));
            C2049t1.m7612a(C2043r1.m7574i(companion2, c18518c.m48136D5(interfaceC3048aMo12172C, i17)), interfaceC3048aMo12172C, 0);
            m97363C(list, function1, interfaceC3048aMo12172C, ((i16 >> 3) & 14) | (i18 & 112));
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hr2.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C32844p.m97362B(textInput, list, uiFloatingActionButton, function1, str, clientSideAnalytics, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* compiled from: AiVisualIdentityContent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hr2.p$d */
    public static final class d implements Function0<Unit> {

        /* renamed from: d */
        public static final d f123704d = new d();

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            m97397a();
            return Unit.f159932a;
        }

        /* renamed from: a */
        public final void m97397a() {
        }
    }
}

package kotlin;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.layout.BoxKt;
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
import ca3.C7810a;
import cd3.AbstractC7990d;
import cd3.EnumC7989c;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.analytics.clickstream.ClickstreamConstants;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18429g;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import du3.C23268a;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.AbstractC32881x0;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C75355b;
import kotlin.C90423g0;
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
import okhttp3.internal.p482ws.WebSocketProtocol;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p166d2.TextFieldValue;
import p396l2.C42759h;
import p607t1.C71326e;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p724x1.C81433t0;
import p724x1.C81435u0;
import p813zj.ShoppingSortAndFilterButtonTrigger;
import p813zj.UiFloatingActionButton;
import p813zj.UiToolbar;
import pc3.EnumC59867a;
import qr1.C62963h;
import rz2.C66903q;
import sb3.EGDSTextAreaValidation;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import vb3.AbstractC77610d;
import vb3.EnumC77608b;
import vb3.EnumC77615i;
import xb3.AbstractC82436f;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;
import xv3.InterfaceC84103o0;

/* compiled from: ShoppingQuickAccessCenteredSheet.kt */
@Metadata(m122959d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u001a[\u0010\f\u001a\u00020\u00052\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u00002\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\f\u0010\r\u001aP\u0010\u0013\u001a\u00020\u00052\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002!\u0010\u0012\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00050\u000e2\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0003¢\u0006\u0004\b\u0013\u0010\u0014\u001a|\u0010!\u001a\u00020\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152!\u0010\u0012\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00050\u000e2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u000e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d2\u0006\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010 \u001a\u00020\nH\u0003¢\u0006\u0004\b!\u0010\"\u001az\u0010'\u001a\u00020\u00052\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u000e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d2\b\u0010\u001a\u001a\u0004\u0018\u00010#2!\u0010$\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00050\u000e2\u0006\u0010\t\u001a\u00020\u00042\b\u0010&\u001a\u0004\u0018\u00010%2\u0006\u0010 \u001a\u00020\nH\u0003¢\u0006\u0004\b'\u0010(\u001aV\u0010-\u001a\u00020\u00052\u0006\u0010)\u001a\u00020\u00042!\u0010$\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00050\u000e2\u0006\u0010+\u001a\u00020*2\b\u0010,\u001a\u0004\u0018\u00010%2\b\u0010&\u001a\u0004\u0018\u00010%H\u0002¢\u0006\u0004\b-\u0010.\u001ar\u00105\u001a\u00020\u00052\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\f\u00100\u001a\b\u0012\u0004\u0012\u00020/0\u00002\u0006\u0010\t\u001a\u00020\u00042\u0006\u00102\u001a\u0002012\b\u0010\u001a\u001a\u0004\u0018\u00010#2\f\u00103\u001a\b\u0012\u0004\u0012\u00020\n0\u00002!\u00104\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00050\u000eH\u0003¢\u0006\u0004\b5\u00106\u001a\u0017\u00107\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\nH\u0003¢\u0006\u0004\b7\u00108\u001aL\u0010;\u001a\u00020\u00052\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u000e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d2!\u0010:\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(9\u0012\u0004\u0012\u00020\u00050\u000eH\u0003¢\u0006\u0004\b;\u0010<¨\u0006="}, m122960d2 = {"Ln0/i1;", "Lhr2/x0$a;", "filterContent", "Lkotlin/Function2;", "", "", "onCenteredSheetEvent", "Lkotlin/Function0;", "hideCenteredSheet", "errorMessage", "", "visualIdentityEnabled", "I", "(Ln0/i1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Ln0/i1;ZLandroidx/compose/runtime/a;I)V", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "filtersApplied", "onSheetClose", "C", "(Ln0/i1;Lkotlin/jvm/functions/Function1;Ljava/lang/String;ZLandroidx/compose/runtime/a;I)V", "Lzj/fd;", "toolbar", "Lzj/m8$n;", "textInput", "Lzj/m8$b;", "applyAction", "Lzj/m8$m;", "suggestionTitle", "", "Lzj/m8$l;", "suggestions", "showBetaMessaging", "s", "(Lzj/fd;Lkotlin/jvm/functions/Function1;Lzj/m8$n;Lzj/m8$b;Lzj/m8$m;Ljava/util/List;Ljava/lang/String;ZLandroidx/compose/runtime/a;II)V", "Lzj/ad;", "onDoneClick", "Lke/l;", "closeAnalytics", "F", "(Lzj/m8$n;Lzj/m8$m;Ljava/util/List;Lzj/ad;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Lke/l;ZLandroidx/compose/runtime/a;I)V", ClickstreamConstants.SEARCH_CATEGORY, "Ltz2/v;", "tracking", "searchAnalytics", "S", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Ltz2/v;Lke/l;Lke/l;)V", "Ld2/q0;", "selected", "Landroid/content/Context;", "context", "showButton", "onSearchAction", "A", "(Lzj/m8$n;Ln0/i1;Ljava/lang/String;Landroid/content/Context;Lzj/ad;Ln0/i1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "w", "(ZLandroidx/compose/runtime/a;I)V", "filterApplied", "onClick", "L", "(Lzj/m8$m;Ljava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "sort-and-filter_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: hr2.m2 */
/* loaded from: classes2.dex */
public final class C32832m2 {

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hr2.m2$a */
    public static final class a extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3673l0 f123622d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C3673l0 c3673l0) {
            super(1);
            this.f123622d = c3673l0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C3679o0.m15752a(semantics, this.f123622d);
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: hr2.m2$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f123623d;

        /* renamed from: e */
        public final /* synthetic */ ConstraintLayoutScope f123624e;

        /* renamed from: f */
        public final /* synthetic */ Function0 f123625f;

        /* renamed from: g */
        public final /* synthetic */ String f123626g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53449i1 f123627h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC74590v f123628i;

        /* renamed from: j */
        public final /* synthetic */ ShoppingSortAndFilterButtonTrigger.TextInput f123629j;

        /* renamed from: k */
        public final /* synthetic */ UiFloatingActionButton f123630k;

        /* renamed from: l */
        public final /* synthetic */ InterfaceC53449i1 f123631l;

        /* renamed from: m */
        public final /* synthetic */ Context f123632m;

        /* renamed from: n */
        public final /* synthetic */ InterfaceC53449i1 f123633n;

        /* renamed from: o */
        public final /* synthetic */ Function1 f123634o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(ConstraintLayoutScope constraintLayoutScope, int i14, Function0 function0, String str, InterfaceC53449i1 interfaceC53449i1, InterfaceC74590v interfaceC74590v, ShoppingSortAndFilterButtonTrigger.TextInput textInput, UiFloatingActionButton uiFloatingActionButton, InterfaceC53449i1 interfaceC53449i12, Context context, InterfaceC53449i1 interfaceC53449i13, Function1 function1) {
            super(2);
            this.f123624e = constraintLayoutScope;
            this.f123625f = function0;
            this.f123626g = str;
            this.f123627h = interfaceC53449i1;
            this.f123628i = interfaceC74590v;
            this.f123629j = textInput;
            this.f123630k = uiFloatingActionButton;
            this.f123631l = interfaceC53449i12;
            this.f123632m = context;
            this.f123633n = interfaceC53449i13;
            this.f123634o = function1;
            this.f123623d = i14;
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
            int helpersHashCode = this.f123624e.getHelpersHashCode();
            this.f123624e.mo15579m();
            ConstraintLayoutScope constraintLayoutScope2 = this.f123624e;
            interfaceC3048a.mo12271u(-389612164);
            ConstraintLayoutScope.C3648a c3648aM15582q = constraintLayoutScope2.m15582q();
            C3662g c3662gM15583a = c3648aM15582q.m15583a();
            C3662g c3662gM15584b = c3648aM15582q.m15584b();
            if (this.f123626g.length() > 0 && !((Boolean) this.f123627h.getValue()).booleanValue()) {
                InterfaceC74590v.a.m234672f(this.f123628i, "HOT.SR.AISearch.error", "No matches error occured", vr0.f205001h.getRawValue(), null, 8, null);
                this.f123627h.setValue(Boolean.TRUE);
            }
            interfaceC3048a.mo12271u(1511464056);
            ShoppingSortAndFilterButtonTrigger.TextInput textInput = this.f123629j;
            if (textInput == null) {
                i15 = helpersHashCode;
                constraintLayoutScope = constraintLayoutScope2;
                c3662g2 = c3662gM15584b;
                c3662g = c3662gM15583a;
            } else {
                Modifier.Companion companion = Modifier.INSTANCE;
                Modifier modifierM7572g = C2043r1.m7572g(companion, 0.87f);
                interfaceC3048a.mo12271u(470981693);
                Object objMo12199O = interfaceC3048a.mo12199O();
                InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
                if (objMo12199O == companion2.m12453a()) {
                    objMo12199O = c.f123635d;
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                Modifier modifierM15580o = constraintLayoutScope2.m15580o(modifierM7572g, c3662gM15583a, (Function1) objMo12199O);
                interfaceC3048a.mo12271u(470985334);
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (objMo12199O2 == companion2.m12453a()) {
                    objMo12199O2 = d.f123636d;
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                interfaceC3048a.mo12262r();
                Modifier modifierM8471d = C2258n.m8471d(modifierM15580o, false, null, null, (Function0) objMo12199O2, 7, null);
                interfaceC3048a.mo12271u(470987524);
                Object objMo12199O3 = interfaceC3048a.mo12199O();
                if (objMo12199O3 == companion2.m12453a()) {
                    objMo12199O3 = e.f123637d;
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
                interfaceC3048a.mo12271u(771574849);
                boolean zMo12268t = interfaceC3048a.mo12268t(this.f123631l) | interfaceC3048a.mo12203Q(this.f123628i);
                Object objMo12199O4 = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O4 == companion2.m12453a()) {
                    objMo12199O4 = new f(this.f123631l, this.f123628i);
                    interfaceC3048a.mo12187I(objMo12199O4);
                }
                interfaceC3048a.mo12262r();
                Modifier modifierM12936a = C3107c.m12936a(companion, (Function1) objMo12199O4);
                String label = textInput.getLabel();
                TextFieldValue textFieldValue = (TextFieldValue) this.f123631l.getValue();
                EGDSTextAreaValidation eGDSTextAreaValidation = new EGDSTextAreaValidation(null, 100, null, null, null, 29, null);
                String str = this.f123626g;
                interfaceC3048a.mo12271u(771600935);
                boolean zMo12268t2 = interfaceC3048a.mo12268t(this.f123631l);
                Object objMo12199O5 = interfaceC3048a.mo12199O();
                if (zMo12268t2 || objMo12199O5 == companion2.m12453a()) {
                    objMo12199O5 = new g(this.f123631l);
                    interfaceC3048a.mo12187I(objMo12199O5);
                }
                interfaceC3048a.mo12262r();
                constraintLayoutScope = constraintLayoutScope2;
                c3662g = c3662gM15583a;
                i15 = helpersHashCode;
                c3662g2 = c3662gM15584b;
                C75355b.m236224c(label, textFieldValue, modifierM12936a, null, str, eGDSTextAreaValidation, false, false, false, 2, 0, null, null, (Function1) objMo12199O5, interfaceC3048a, (EGDSTextAreaValidation.f272800f << 15) | 805306368, 0, 7624);
                interfaceC3048a.mo12244l();
                Unit unit = Unit.f159932a;
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(1511521649);
            UiFloatingActionButton uiFloatingActionButton = this.f123630k;
            if (uiFloatingActionButton != null) {
                AbstractC82441k.Primary primary = new AbstractC82441k.Primary(EnumC82438h.f340256j);
                UiFloatingActionButton.Icon icon2 = uiFloatingActionButton.getIcon();
                EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(primary, new AbstractC82436f.IconOnly((icon2 == null || (icon = icon2.getIcon()) == null || (token = icon.getToken()) == null || (numM195971l = C62963h.m195971l(token, this.f123632m, "icon__")) == null) ? C18515R.drawable.icon__search : numM195971l.intValue(), null, 2, null), null, false, !uiFloatingActionButton.getDisabled() && ((Boolean) this.f123633n.getValue()).booleanValue() && ((TextFieldValue) this.f123631l.getValue()).m62133h().length() <= 100, false, null, 108, null);
                Modifier.Companion companion4 = Modifier.INSTANCE;
                interfaceC3048a.mo12271u(471057753);
                C3662g c3662g3 = c3662g;
                boolean zMo12268t3 = interfaceC3048a.mo12268t(c3662g3);
                Object objMo12199O6 = interfaceC3048a.mo12199O();
                if (zMo12268t3 || objMo12199O6 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O6 = new h(c3662g3);
                    interfaceC3048a.mo12187I(objMo12199O6);
                }
                interfaceC3048a.mo12262r();
                Modifier modifierM15580o2 = constraintLayoutScope.m15580o(companion4, c3662g2, (Function1) objMo12199O6);
                interfaceC3048a.mo12271u(471064112);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(uiFloatingActionButton);
                Object objMo12199O7 = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O7 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O7 = new i(uiFloatingActionButton);
                    interfaceC3048a.mo12187I(objMo12199O7);
                }
                interfaceC3048a.mo12262r();
                Modifier modifierM241498f = C77028m.m241498f(modifierM15580o2, false, (Function1) objMo12199O7, 1, null);
                interfaceC3048a.mo12271u(471070906);
                boolean zMo12268t4 = interfaceC3048a.mo12268t(this.f123634o) | interfaceC3048a.mo12268t(this.f123631l);
                Object objMo12199O8 = interfaceC3048a.mo12199O();
                if (zMo12268t4 || objMo12199O8 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O8 = new j(this.f123634o, this.f123631l);
                    interfaceC3048a.mo12187I(objMo12199O8);
                }
                interfaceC3048a.mo12262r();
                EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O8, modifierM241498f, null, interfaceC3048a, 0, 8);
                Unit unit2 = Unit.f159932a;
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12262r();
            if (this.f123624e.getHelpersHashCode() != i15) {
                this.f123625f.invoke();
            }
        }
    }

    /* compiled from: ShoppingQuickAccessCenteredSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hr2.m2$c */
    public static final class c implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public static final c f123635d = new c();

        /* renamed from: a */
        public final void m97351a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            C3660f.m15635e(constrainAs, constrainAs.getParent(), 0.0f, 2, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m97351a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: ShoppingQuickAccessCenteredSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hr2.m2$e */
    public static final class e implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public static final e f123637d = new e();

        /* renamed from: a */
        public final void m97353a(InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241632d0(semantics, "Refine your search");
            C77035t.m241598D0(semantics, true);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            m97353a(interfaceC77038w);
            return Unit.f159932a;
        }
    }

    /* compiled from: ShoppingQuickAccessCenteredSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hr2.m2$f */
    public static final class f implements Function1<InterfaceC3114f0, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<TextFieldValue> f123638d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f123639e;

        public f(InterfaceC53449i1<TextFieldValue> interfaceC53449i1, InterfaceC74590v interfaceC74590v) {
            this.f123638d = interfaceC53449i1;
            this.f123639e = interfaceC74590v;
        }

        /* renamed from: a */
        public final void m97354a(InterfaceC3114f0 state) {
            Intrinsics.checkNotNullParameter(state, "state");
            if (state.mo12972a()) {
                String strM62133h = this.f123638d.getValue().m62133h();
                InterfaceC53449i1<TextFieldValue> interfaceC53449i1 = this.f123638d;
                interfaceC53449i1.setValue(TextFieldValue.m62127d(interfaceC53449i1.getValue(), null, C81435u0.m257777a(strM62133h.length()), null, 5, null));
                InterfaceC74590v.a.m234672f(this.f123639e, "HOT.SR.AISearch.Focused", "User started typing in AI search", vr0.f205000g.getRawValue(), null, 8, null);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3114f0 interfaceC3114f0) {
            m97354a(interfaceC3114f0);
            return Unit.f159932a;
        }
    }

    /* compiled from: ShoppingQuickAccessCenteredSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hr2.m2$g */
    public static final class g implements Function1<TextFieldValue, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<TextFieldValue> f123640d;

        public g(InterfaceC53449i1<TextFieldValue> interfaceC53449i1) {
            this.f123640d = interfaceC53449i1;
        }

        /* renamed from: a */
        public final void m97355a(TextFieldValue newValue) {
            Intrinsics.checkNotNullParameter(newValue, "newValue");
            this.f123640d.setValue(newValue);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TextFieldValue textFieldValue) {
            m97355a(textFieldValue);
            return Unit.f159932a;
        }
    }

    /* compiled from: ShoppingQuickAccessCenteredSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: hr2.m2$h */
    public static final class h implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3662g f123641d;

        public h(C3662g c3662g) {
            this.f123641d = c3662g;
        }

        /* renamed from: a */
        public final void m97356a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3681p0.a.m15753a(constrainAs.getStart(), this.f123641d.getEnd(), C42759h.m134762p(8), 0.0f, 4, null);
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), this.f123641d.getTop(), C42759h.m134762p(22), 0.0f, 4, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m97356a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: ShoppingQuickAccessCenteredSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hr2.m2$i */
    public static final class i implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ UiFloatingActionButton f123642d;

        public i(UiFloatingActionButton uiFloatingActionButton) {
            this.f123642d = uiFloatingActionButton;
        }

        /* renamed from: a */
        public final void m97357a(InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            String accessibility = this.f123642d.getAccessibility();
            if (accessibility != null) {
                C77035t.m241632d0(semantics, accessibility);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            m97357a(interfaceC77038w);
            return Unit.f159932a;
        }
    }

    /* compiled from: ShoppingQuickAccessCenteredSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hr2.m2$j */
    public static final class j implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function1<String, Unit> f123643d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<TextFieldValue> f123644e;

        /* JADX WARN: Multi-variable type inference failed */
        public j(Function1<? super String, Unit> function1, InterfaceC53449i1<TextFieldValue> interfaceC53449i1) {
            this.f123643d = function1;
            this.f123644e = interfaceC53449i1;
        }

        /* renamed from: a */
        public final void m97358a() {
            this.f123643d.invoke(this.f123644e.getValue().m62133h());
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            m97358a();
            return Unit.f159932a;
        }
    }

    /* compiled from: ShoppingQuickAccessCenteredSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hr2.m2$k */
    public static final class k implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f123645d;

        /* renamed from: e */
        public final /* synthetic */ UiToolbar f123646e;

        /* renamed from: f */
        public final /* synthetic */ Function1<String, Unit> f123647f;

        /* renamed from: g */
        public final /* synthetic */ ShoppingSortAndFilterButtonTrigger.TextInput f123648g;

        /* renamed from: h */
        public final /* synthetic */ ShoppingSortAndFilterButtonTrigger.ApplyAction f123649h;

        /* renamed from: i */
        public final /* synthetic */ List<ShoppingSortAndFilterButtonTrigger.Suggestion> f123650i;

        /* renamed from: j */
        public final /* synthetic */ String f123651j;

        /* renamed from: k */
        public final /* synthetic */ boolean f123652k;

        /* renamed from: l */
        public final /* synthetic */ ShoppingSortAndFilterButtonTrigger.SuggestionTitle f123653l;

        /* JADX WARN: Multi-variable type inference failed */
        public k(boolean z14, UiToolbar uiToolbar, Function1<? super String, Unit> function1, ShoppingSortAndFilterButtonTrigger.TextInput textInput, ShoppingSortAndFilterButtonTrigger.ApplyAction applyAction, List<ShoppingSortAndFilterButtonTrigger.Suggestion> list, String str, boolean z15, ShoppingSortAndFilterButtonTrigger.SuggestionTitle suggestionTitle) {
            this.f123645d = z14;
            this.f123646e = uiToolbar;
            this.f123647f = function1;
            this.f123648g = textInput;
            this.f123649h = applyAction;
            this.f123650i = list;
            this.f123651j = str;
            this.f123652k = z15;
            this.f123653l = suggestionTitle;
        }

        /* renamed from: a */
        public final void m97359a(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(774345927, i14, -1, "com.eg.shareduicomponents.sortandfilter.quickaccess.QuickAccessCenteredSheet.<anonymous> (ShoppingQuickAccessCenteredSheet.kt:124)");
            }
            if (this.f123645d) {
                interfaceC3048a.mo12271u(757533972);
                C32844p.m97384o(this.f123646e, this.f123647f, this.f123648g, this.f123649h, this.f123650i, this.f123651j, this.f123652k, interfaceC3048a, 0, 0);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(757885109);
                C32832m2.m97343s(this.f123646e, this.f123647f, this.f123648g, this.f123649h, this.f123653l, this.f123650i, this.f123651j, this.f123652k, interfaceC3048a, 0, 0);
                interfaceC3048a.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m97359a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ShoppingQuickAccessCenteredSheet.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.sortandfilter.quickaccess.ShoppingQuickAccessCenteredSheetKt$QuickAccessCenteredSheetContent$1$1", m123675f = "ShoppingQuickAccessCenteredSheet.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: hr2.m2$l */
    public static final class l extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f123654d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f123655e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f123656f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC53449i1<Boolean> interfaceC53449i12, Continuation<? super l> continuation) {
            super(2, continuation);
            this.f123655e = interfaceC53449i1;
            this.f123656f = interfaceC53449i12;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new l(this.f123655e, this.f123656f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f123654d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f123655e.setValue(this.f123656f.getValue());
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((l) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ShoppingQuickAccessCenteredSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: hr2.m2$m */
    public static final class m implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ShoppingSortAndFilterButtonTrigger.Suggestion f123657d;

        /* renamed from: e */
        public final /* synthetic */ Context f123658e;

        public m(ShoppingSortAndFilterButtonTrigger.Suggestion suggestion, Context context) {
            this.f123657d = suggestion;
            this.f123658e = context;
        }

        /* renamed from: a */
        public final void m97360a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(2140989251, i14, -1, "com.eg.shareduicomponents.sortandfilter.quickaccess.SuggestionsContent.<anonymous>.<anonymous>.<anonymous> (ShoppingQuickAccessCenteredSheet.kt:493)");
            }
            ShoppingSortAndFilterButtonTrigger.Suggestion suggestion = this.f123657d;
            Context context = this.f123658e;
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, companion);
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
            Integer numM195971l = C62963h.m195971l(suggestion.getIcon().getIcon().getToken(), context, "icon__");
            C18470y.m46501b(C71326e.m223049c(numM195971l != null ? numM195971l.intValue() : C18515R.drawable.icon__search, interfaceC3048a, 0), EnumC59867a.f237976g, null, null, null, interfaceC3048a, 48, 28);
            C2049t1.m7612a(C2043r1.m7557A(companion, C18518c.f60317a.m48225O6(interfaceC3048a, C18518c.f60318b)), interfaceC3048a, 0);
            C18465v0.m46468a(suggestion.getText(), new AbstractC52073a.c(EnumC52076d.f208148e, null, 0, null, 14, null), null, 0, 0, null, interfaceC3048a, AbstractC52073a.c.f208127f << 3, 60);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m97360a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final void m97306A(final ShoppingSortAndFilterButtonTrigger.TextInput textInput, final InterfaceC53449i1<TextFieldValue> interfaceC53449i1, final String str, final Context context, final UiFloatingActionButton uiFloatingActionButton, final InterfaceC53449i1<Boolean> interfaceC53449i12, final Function1<? super String, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC53449i1 interfaceC53449i13;
        Object obj;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1411304961);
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
                C3049b.m12472S(-1411304961, i15, -1, "com.eg.shareduicomponents.sortandfilter.quickaccess.InputSearchAndAction (ShoppingQuickAccessCenteredSheet.kt:329)");
            }
            Object objMo12231e = interfaceC3048aMo12172C.mo12231e(C66903q.m209722U());
            if (objMo12231e == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            InterfaceC74590v tracking = ((InterfaceC74591w) objMo12231e).getTracking();
            interfaceC3048aMo12172C.mo12271u(-409690281);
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
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hr2.l2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C32832m2.m97307B(textInput, interfaceC53449i1, str, context, uiFloatingActionButton, interfaceC53449i12, function1, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: B */
    public static final Unit m97307B(ShoppingSortAndFilterButtonTrigger.TextInput textInput, InterfaceC53449i1 interfaceC53449i1, String str, Context context, UiFloatingActionButton uiFloatingActionButton, InterfaceC53449i1 interfaceC53449i12, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m97306A(textInput, interfaceC53449i1, str, context, uiFloatingActionButton, interfaceC53449i12, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final void m97308C(final InterfaceC53449i1<AbstractC32881x0.a> interfaceC53449i1, final Function1<? super String, Unit> function1, final String str, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        String str2;
        boolean z15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-588729501);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(interfaceC53449i1) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            str2 = str;
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 256 : 128;
        } else {
            str2 = str;
        }
        if ((i14 & 3072) == 0) {
            z15 = z14;
            i15 |= interfaceC3048aMo12172C.mo12274v(z15) ? 2048 : 1024;
        } else {
            z15 = z14;
        }
        int i16 = i15;
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-588729501, i16, -1, "com.eg.shareduicomponents.sortandfilter.quickaccess.QuickAccessCenteredSheet (ShoppingQuickAccessCenteredSheet.kt:109)");
            }
            Object objMo12231e = interfaceC3048aMo12172C.mo12231e(C66903q.m209722U());
            if (objMo12231e == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) objMo12231e).getTracking();
            UiToolbar toolbar = interfaceC53449i1.getValue().getToolbar();
            ShoppingSortAndFilterButtonTrigger.ApplyAction button = interfaceC53449i1.getValue().getButton();
            AbstractC7990d.c cVar = new AbstractC7990d.c(false, C76975c.m241308e(774345927, true, new k(z15, toolbar, function1, interfaceC53449i1.getValue().getInput(), button, interfaceC53449i1.getValue().m97606e(), str2, interfaceC53449i1.getValue().getShowBetaMessaging(), interfaceC53449i1.getValue().getSuggestionsTitle()), interfaceC3048aMo12172C, 54));
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "QuickAccessCenteredSheet");
            EnumC7989c enumC7989c = EnumC7989c.f41016f;
            interfaceC3048aMo12172C.mo12271u(993884559);
            boolean zMo12203Q = ((i16 & 112) == 32) | interfaceC3048aMo12172C.mo12203Q(tracking);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: hr2.e2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C32832m2.m97309D(function1, tracking);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C32800g0.m97276m(cVar, modifierM15206a, true, enumC7989c, (Function0) objMo12199O, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b), interfaceC3048a2, AbstractC7990d.c.f41033d | 3504, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hr2.f2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C32832m2.m97310E(interfaceC53449i1, function1, str, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: D */
    public static final Unit m97309D(Function1 function1, InterfaceC74590v interfaceC74590v) {
        function1.invoke("");
        InterfaceC74590v.a.m234672f(interfaceC74590v, "HOT.SR.AISearch.Closed.Without.Button.Click", "Close AI modal by scrim click", vr0.f205000g.getRawValue(), null, 8, null);
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Unit m97310E(InterfaceC53449i1 interfaceC53449i1, Function1 function1, String str, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m97308C(interfaceC53449i1, function1, str, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final void m97311F(final ShoppingSortAndFilterButtonTrigger.TextInput textInput, final ShoppingSortAndFilterButtonTrigger.SuggestionTitle suggestionTitle, final List<ShoppingSortAndFilterButtonTrigger.Suggestion> list, final UiFloatingActionButton uiFloatingActionButton, final Function1<? super String, Unit> function1, final String str, final ClientSideAnalytics clientSideAnalytics, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        Object objM167685f;
        Context context;
        String value;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1563003540);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(textInput) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(suggestionTitle) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(list) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(uiFloatingActionButton) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(clientSideAnalytics) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((12582912 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 8388608 : 4194304;
        }
        int i16 = i15;
        if ((4793491 & i16) == 4793490 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1563003540, i16, -1, "com.eg.shareduicomponents.sortandfilter.quickaccess.QuickAccessCenteredSheetContent (ShoppingQuickAccessCenteredSheet.kt:242)");
            }
            Context context2 = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            Object objMo12231e = interfaceC3048aMo12172C.mo12231e(C66903q.m209722U());
            if (objMo12231e == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) objMo12231e).getTracking();
            interfaceC3048aMo12172C.mo12271u(105794895);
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
            interfaceC3048aMo12172C.mo12271u(105804306);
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
            interfaceC3048aMo12172C.mo12271u(105807431);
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
            interfaceC3048aMo12172C.mo12271u(105810206);
            boolean zMo12268t2 = interfaceC3048aMo12172C.mo12268t(interfaceC53449i12);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t2 || objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new l(interfaceC53449i13, interfaceC53449i12, null);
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
            m97347w(z14, interfaceC3048aMo12172C, (i16 >> 21) & 14);
            C2049t1.m7612a(C2043r1.m7574i(companion2, c18518c.m48112A5(interfaceC3048aMo12172C, i17)), interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12271u(2019208126);
            boolean zMo12203Q = ((i16 & 57344) == 16384) | interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(uiFloatingActionButton) | interfaceC3048aMo12172C.mo12203Q(clientSideAnalytics);
            Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O5 == companion.m12453a()) {
                objMo12199O5 = new Function1() { // from class: hr2.j2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C32832m2.m97312G(function1, tracking, uiFloatingActionButton, clientSideAnalytics, (String) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O5);
            }
            interfaceC3048aMo12172C.mo12262r();
            m97306A(textInput, interfaceC53449i1, str, context, uiFloatingActionButton, interfaceC53449i13, (Function1) objMo12199O5, interfaceC3048aMo12172C, (57344 & (i16 << 3)) | (i16 & 14) | 196656 | ((i16 >> 9) & 896));
            C2049t1.m7612a(C2043r1.m7574i(companion2, c18518c.m48136D5(interfaceC3048aMo12172C, i17)), interfaceC3048aMo12172C, 0);
            m97317L(suggestionTitle, list, function1, interfaceC3048aMo12172C, ((i16 >> 3) & WebSocketProtocol.PAYLOAD_SHORT) | ((i16 >> 6) & 896));
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hr2.k2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C32832m2.m97313H(textInput, suggestionTitle, list, uiFloatingActionButton, function1, str, clientSideAnalytics, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: G */
    public static final Unit m97312G(Function1 function1, InterfaceC74590v interfaceC74590v, UiFloatingActionButton uiFloatingActionButton, ClientSideAnalytics clientSideAnalytics, String search) {
        UiFloatingActionButton.Analytics analytics;
        Intrinsics.checkNotNullParameter(search, "search");
        m97324S(search, function1, interfaceC74590v, (uiFloatingActionButton == null || (analytics = uiFloatingActionButton.getAnalytics()) == null) ? null : analytics.getClientSideAnalytics(), clientSideAnalytics);
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final Unit m97313H(ShoppingSortAndFilterButtonTrigger.TextInput textInput, ShoppingSortAndFilterButtonTrigger.SuggestionTitle suggestionTitle, List list, UiFloatingActionButton uiFloatingActionButton, Function1 function1, String str, ClientSideAnalytics clientSideAnalytics, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m97311F(textInput, suggestionTitle, list, uiFloatingActionButton, function1, str, clientSideAnalytics, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final void m97314I(@NotNull InterfaceC53449i1<AbstractC32881x0.a> filterContent, @NotNull final Function2<? super String, ? super String, Unit> onCenteredSheetEvent, @NotNull final Function0<Unit> hideCenteredSheet, @NotNull final InterfaceC53449i1<String> errorMessage, boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC53449i1<AbstractC32881x0.a> interfaceC53449i1;
        final boolean z15;
        Intrinsics.checkNotNullParameter(filterContent, "filterContent");
        Intrinsics.checkNotNullParameter(onCenteredSheetEvent, "onCenteredSheetEvent");
        Intrinsics.checkNotNullParameter(hideCenteredSheet, "hideCenteredSheet");
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1681663480);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(filterContent) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onCenteredSheetEvent) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(hideCenteredSheet) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(errorMessage) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC53449i1 = filterContent;
            z15 = z14;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1681663480, i15, -1, "com.eg.shareduicomponents.sortandfilter.quickaccess.ShoppingQuickAccessCenteredSheet (ShoppingQuickAccessCenteredSheet.kt:79)");
            }
            interfaceC3048aMo12172C.mo12271u(-963416202);
            boolean z16 = ((i15 & 112) == 32) | ((i15 & 7168) == 2048) | ((i15 & 896) == 256);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z16 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: hr2.u1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C32832m2.m97315J(onCenteredSheetEvent, errorMessage, hideCenteredSheet, (String) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC53449i1 = filterContent;
            m97308C(interfaceC53449i1, (Function1) objMo12199O, errorMessage.getValue(), z14, interfaceC3048aMo12172C, (i15 & 14) | ((i15 >> 3) & 7168));
            z15 = z14;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final InterfaceC53449i1<AbstractC32881x0.a> interfaceC53449i12 = interfaceC53449i1;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hr2.d2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C32832m2.m97316K(interfaceC53449i12, onCenteredSheetEvent, hideCenteredSheet, errorMessage, z15, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: J */
    public static final Unit m97315J(Function2 function2, InterfaceC53449i1 interfaceC53449i1, Function0 function0, String filtersApplied) {
        Intrinsics.checkNotNullParameter(filtersApplied, "filtersApplied");
        if (!StringsKt.m130339n0(filtersApplied)) {
            function2.invoke("ai_search_query", filtersApplied);
        }
        interfaceC53449i1.setValue("");
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final Unit m97316K(InterfaceC53449i1 interfaceC53449i1, Function2 function2, Function0 function0, InterfaceC53449i1 interfaceC53449i12, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m97314I(interfaceC53449i1, function2, function0, interfaceC53449i12, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* renamed from: L */
    public static final void m97317L(final ShoppingSortAndFilterButtonTrigger.SuggestionTitle suggestionTitle, final List<ShoppingSortAndFilterButtonTrigger.Suggestion> list, final Function1<? super String, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        InterfaceC3048a interfaceC3048a2;
        Context context;
        Modifier.Companion companion;
        ?? r34;
        Object obj;
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1185591317);
        int i16 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(suggestionTitle) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(list) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1185591317, i16, -1, "com.eg.shareduicomponents.sortandfilter.quickaccess.SuggestionsContent (ShoppingQuickAccessCenteredSheet.kt:454)");
            }
            List<ShoppingSortAndFilterButtonTrigger.Suggestion> list2 = list;
            if (list2 == null || list2.isEmpty()) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hr2.y1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return C32832m2.m97318M(suggestionTitle, list, function1, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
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
            Context context2 = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            Modifier.Companion companion2 = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion2);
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
            interfaceC3048aMo12172C.mo12271u(1071994613);
            if (suggestionTitle == null) {
                i15 = i16;
                context = context2;
                obj = null;
                companion = companion2;
                r34 = 1;
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                interfaceC3048aMo12172C.mo12271u(655201695);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(suggestionTitle);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: hr2.z1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return C32832m2.m97319N(suggestionTitle, (InterfaceC77038w) obj2);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048a2 = interfaceC3048aMo12172C;
                context = context2;
                companion = companion2;
                r34 = 1;
                obj = null;
                i15 = i16;
                C18400a1.m45686b(suggestionTitle.getOnEGDSPlainText().getText(), AbstractC52077e.i.f208233b, C77028m.m241498f(companion2, false, (Function1) objMo12199O, 1, null), null, false, null, null, 0, interfaceC3048a2, AbstractC52077e.i.f208242k << 3, 248);
            }
            interfaceC3048a2.mo12262r();
            C2049t1.m7612a(C2043r1.m7574i(companion, C18518c.f60317a.m48112A5(interfaceC3048a2, C18518c.f60318b)), interfaceC3048a2, 0);
            interfaceC3048a2.mo12271u(1072011267);
            for (final ShoppingSortAndFilterButtonTrigger.Suggestion suggestion : list) {
                Modifier modifierM7573h = C2043r1.m7573h(Modifier.INSTANCE, 0.0f, r34, obj);
                interfaceC3048a2.mo12271u(655220260);
                boolean zMo12203Q2 = interfaceC3048a2.mo12203Q(suggestion);
                Object objMo12199O2 = interfaceC3048a2.mo12199O();
                if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: hr2.a2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return C32832m2.m97320O(suggestion, (InterfaceC77038w) obj2);
                        }
                    };
                    interfaceC3048a2.mo12187I(objMo12199O2);
                }
                interfaceC3048a2.mo12262r();
                Modifier modifierM241497e = C77028m.m241497e(modifierM7573h, r34, (Function1) objMo12199O2);
                interfaceC3048a2.mo12271u(655227521);
                int i17 = i15;
                boolean zMo12203Q3 = interfaceC3048a2.mo12203Q(suggestion) | ((i17 & 896) == 256 ? r34 : false) | interfaceC3048a2.mo12203Q(tracking);
                Object objMo12199O3 = interfaceC3048a2.mo12199O();
                if (zMo12203Q3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O3 = new Function0() { // from class: hr2.b2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C32832m2.m97321P(function1, suggestion, tracking);
                        }
                    };
                    interfaceC3048a2.mo12187I(objMo12199O3);
                }
                interfaceC3048a2.mo12262r();
                Context context3 = context;
                InterfaceC3048a interfaceC3048a3 = interfaceC3048a2;
                C18429g.m45916c(modifierM241497e, null, false, false, false, (Function0) objMo12199O3, C76975c.m241308e(2140989251, r34, new m(suggestion, context3), interfaceC3048a2, 54), interfaceC3048a3, 1572864, 30);
                interfaceC3048a2 = interfaceC3048a3;
                context = context3;
                i15 = i17;
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: hr2.c2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C32832m2.m97322Q(suggestionTitle, list, function1, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: M */
    public static final Unit m97318M(ShoppingSortAndFilterButtonTrigger.SuggestionTitle suggestionTitle, List list, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m97317L(suggestionTitle, list, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final Unit m97319N(ShoppingSortAndFilterButtonTrigger.SuggestionTitle suggestionTitle, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String accessibility = suggestionTitle.getOnEGDSPlainText().getAccessibility();
        if (accessibility != null) {
            C77035t.m241632d0(semantics, accessibility);
        }
        return Unit.f159932a;
    }

    /* renamed from: O */
    public static final Unit m97320O(ShoppingSortAndFilterButtonTrigger.Suggestion suggestion, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String accessibilityLabel = suggestion.getAccessibilityLabel();
        if (accessibilityLabel != null) {
            C77035t.m241632d0(semantics, accessibilityLabel);
        }
        return Unit.f159932a;
    }

    /* renamed from: P */
    public static final Unit m97321P(Function1 function1, ShoppingSortAndFilterButtonTrigger.Suggestion suggestion, InterfaceC74590v interfaceC74590v) {
        function1.invoke(suggestion.getText());
        ShoppingSortAndFilterButtonTrigger.ImpressionAnalytics impressionAnalytics = suggestion.getImpressionAnalytics();
        String referrerId = impressionAnalytics != null ? impressionAnalytics.getReferrerId() : null;
        String str = referrerId == null ? "" : referrerId;
        ShoppingSortAndFilterButtonTrigger.ImpressionAnalytics impressionAnalytics2 = suggestion.getImpressionAnalytics();
        String linkName = impressionAnalytics2 != null ? impressionAnalytics2.getLinkName() : null;
        InterfaceC74590v.a.m234672f(interfaceC74590v, str, linkName == null ? "" : linkName, vr0.f205000g.getRawValue(), null, 8, null);
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final Unit m97322Q(ShoppingSortAndFilterButtonTrigger.SuggestionTitle suggestionTitle, List list, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m97317L(suggestionTitle, list, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: S */
    public static final void m97324S(String str, Function1<? super String, Unit> function1, InterfaceC74590v interfaceC74590v, ClientSideAnalytics clientSideAnalytics, ClientSideAnalytics clientSideAnalytics2) {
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

    /* JADX WARN: Removed duplicated region for block: B:100:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0357  */
    /* JADX WARN: Removed duplicated region for block: B:169:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x00fe  */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m97343s(final p813zj.UiToolbar r35, final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r36, final p813zj.ShoppingSortAndFilterButtonTrigger.TextInput r37, final p813zj.ShoppingSortAndFilterButtonTrigger.ApplyAction r38, final p813zj.ShoppingSortAndFilterButtonTrigger.SuggestionTitle r39, final java.util.List<p813zj.ShoppingSortAndFilterButtonTrigger.Suggestion> r40, final java.lang.String r41, boolean r42, androidx.compose.runtime.InterfaceC3048a r43, final int r44, final int r45) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 863
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C32832m2.m97343s(zj.fd, kotlin.jvm.functions.Function1, zj.m8$n, zj.m8$b, zj.m8$m, java.util.List, java.lang.String, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: t */
    public static final Unit m97344t(Function1 function1, InterfaceC74590v interfaceC74590v, ClientSideAnalytics clientSideAnalytics) {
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

    /* renamed from: u */
    public static final Unit m97345u(UiToolbar uiToolbar, InterfaceC77038w semantics) {
        UiToolbar.Actions actions;
        UiToolbar.Primary primary;
        String accessibility;
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        if (uiToolbar != null && (actions = uiToolbar.getActions()) != null && (primary = actions.getPrimary()) != null && (accessibility = primary.getAccessibility()) != null) {
            C77035t.m241632d0(semantics, accessibility);
        }
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m97346v(UiToolbar uiToolbar, Function1 function1, ShoppingSortAndFilterButtonTrigger.TextInput textInput, ShoppingSortAndFilterButtonTrigger.ApplyAction applyAction, ShoppingSortAndFilterButtonTrigger.SuggestionTitle suggestionTitle, List list, String str, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m97343s(uiToolbar, function1, textInput, applyAction, suggestionTitle, list, str, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final void m97347w(final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-590084938);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-590084938, i15, -1, "com.eg.shareduicomponents.sortandfilter.quickaccess.BadgeAndInputDescription (ShoppingQuickAccessCenteredSheet.kt:418)");
            }
            if (!z14) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hr2.v1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C32832m2.m97348x(z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(companion, "QuickAccessCenteredSheetBadgedAndInput");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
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
            C7810a.m32195a(new AbstractC77610d.Standard(EnumC77615i.f316544e, EnumC77608b.f316457k), null, "Beta", null, "Beta", interfaceC3048aMo12172C, AbstractC77610d.Standard.f316509e | 24960, 10);
            interfaceC3048aMo12172C.mo12271u(643782149);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: hr2.w1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C32832m2.m97349y((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18400a1.m45686b("Describe your ideal stay to get relevant matches", AbstractC52077e.i.f208233b, C77028m.m241498f(companion, false, (Function1) objMo12199O, 1, null), null, false, null, null, 0, interfaceC3048aMo12172C, (AbstractC52077e.i.f208242k << 3) | 6, 248);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: hr2.x1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C32832m2.m97350z(z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: x */
    public static final Unit m97348x(boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m97347w(z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m97349y(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, "Describe your ideal stay to get relevant matches");
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m97350z(boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m97347w(z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* compiled from: ShoppingQuickAccessCenteredSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hr2.m2$d */
    public static final class d implements Function0<Unit> {

        /* renamed from: d */
        public static final d f123636d = new d();

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            m97352a();
            return Unit.f159932a;
        }

        /* renamed from: a */
        public final void m97352a() {
        }
    }
}

package kf2;

import android.content.Context;
import android.text.SpannableStringBuilder;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1995c2;
import androidx.compose.foundation.layout.C1997d0;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2042r0;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.EnumC2048t0;
import androidx.compose.foundation.layout.InterfaceC2022k0;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.p019ui.viewinterop.C3593e;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd3.AbstractC7990d;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18409b0;
import com.expediagroup.egds.components.core.composables.C18430g0;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18452r;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.EGDSTypographyAttributes;
import com.expediagroup.egds.components.core.composables.avatar.C18407a;
import com.expediagroup.egds.components.core.views.EGDSTextView;
import com.expediagroup.egds.tokens.C18518c;
import du3.C23268a;
import ge.EgdsStandardBadge;
import ge.EgdsStandardMessagingCard;
import ge.EgdsStylizedText;
import iq1.C35325f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jc2.C36490a;
import ke.ClientSideAnalytics;
import ke.Image;
import ke.Mark;
import kf2.InterfaceC40369a;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.kc3;
import md0.sn3;
import md0.tn3;
import md3.AbstractC52073a;
import md3.AbstractC52077e;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p396l2.C42773v;
import p556qy.AboutTheHostQuery;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p714wr.ShoppingLinkFragment;
import p825zx.ShoppingNavigateToOverlay;
import p825zx.ShoppingOverlay;
import p825zx.ShoppingOverlayContainer;
import p825zx.ShoppingProductJoinListContainer;
import qc3.AbstractC62206h;
import qq1.C62919e0;
import qr1.C62963h;
import rb2.C64031b;
import rz2.C66903q;
import s72.C68042r;
import sb3.EGDSCardAttributes;
import sb3.EGDSCardContent;
import sb3.EnumC68177b;
import sb3.EnumC68197v;
import sl2.C69244g;
import sy.AboutTheHostContentContainer;
import sy.AboutTheHostContentSection;
import sy.AboutTheHostEGDSAvatar;
import sy.AboutTheHostGraphic;
import sy.AboutTheHostShoppingProductContentStylizedTexts;
import sy.AboutTheHostShoppingProductHeader;
import sy.AboutTheHostSummary;
import tc3.AbstractC72106j;
import tc3.EnumC72105i;
import tz2.AbstractC74583o;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import ub3.AbstractC75423c;
import ub3.EnumC75422b;
import uz2.AbstractC76863d;
import vj0.InterfaceC77835d;
import xv3.AbstractC84089k2;
import xv3.C84060e1;
import xv3.InterfaceC84103o0;
import za3.C87006f;

/* compiled from: AboutTheHost.kt */
@Metadata(m122959d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aZ\u0010\u000e\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022!\u0010\u000b\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u00052\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\fH\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001aR\u0010\u0012\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102!\u0010\u000b\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u00052\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0017\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0010H\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0017\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u0016H\u0003¢\u0006\u0004\b\u0018\u0010\u0019\u001a!\u0010\u001a\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0010H\u0003¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u0017\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u001cH\u0003¢\u0006\u0004\b\u001e\u0010\u001f\u001a/\u0010%\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0 2\u0006\u0010$\u001a\u00020#H\u0003¢\u0006\u0004\b%\u0010&\u001a\u001d\u0010)\u001a\u00020\n2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020'0 H\u0003¢\u0006\u0004\b)\u0010*\u001a\u001d\u0010,\u001a\u00020\n2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020+0 H\u0003¢\u0006\u0004\b,\u0010*\u001a\u0017\u0010/\u001a\u00020\n2\u0006\u0010.\u001a\u00020-H\u0003¢\u0006\u0004\b/\u00100\u001a!\u00103\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u00102\u001a\u000201H\u0001¢\u0006\u0004\b3\u00104\u001a\u0017\u00106\u001a\u00020\n2\u0006\u00105\u001a\u00020#H\u0003¢\u0006\u0004\b6\u00107\u001a)\u0010<\u001a\u00020\n2\u000e\u00109\u001a\n\u0012\u0004\u0012\u000208\u0018\u00010 2\b\u0010;\u001a\u0004\u0018\u00010:H\u0003¢\u0006\u0004\b<\u0010=\u001a\u0019\u0010A\u001a\u00020@2\b\u0010?\u001a\u0004\u0018\u00010>H\u0002¢\u0006\u0004\bA\u0010B\u001a\u0015\u0010E\u001a\u00020D*\u0004\u0018\u00010CH\u0002¢\u0006\u0004\bE\u0010F¨\u0006I²\u0006\u0010\u0010H\u001a\u0004\u0018\u00010G8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Luz2/d;", "Lqy/a$c;", "result", "Lkotlin/Function1;", "Lkf2/a;", "Lkotlin/ParameterName;", "name", "action", "", "externalAction", "Lkotlin/Function0;", "contactHostCTA", "z", "(Landroidx/compose/ui/Modifier;Luz2/d;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "Lqy/a$a;", "data", "y", "(Landroidx/compose/ui/Modifier;Lqy/a$a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "K", "(Lqy/a$a;Landroidx/compose/runtime/a;I)V", "Lsy/g0$d;", "header", "i0", "(Lsy/g0$d;Landroidx/compose/runtime/a;I)V", "f0", "(Landroidx/compose/ui/Modifier;Lqy/a$a;Landroidx/compose/runtime/a;II)V", "Lsy/g0$g;", "hostGraphic", "d0", "(Lsy/g0$g;Landroidx/compose/runtime/a;I)V", "", "Lsy/g0$e;", "highlightScoreCards", "", "isPremierHost", "b0", "(Landroidx/compose/ui/Modifier;Ljava/util/List;ZLandroidx/compose/runtime/a;II)V", "Lsy/g0$f;", "hostFeaturedInfo", "Z", "(Ljava/util/List;Landroidx/compose/runtime/a;I)V", "Lsy/g0$h;", "k0", "Lsy/q;", "stylizedTexts", "W", "(Lsy/q;Landroidx/compose/runtime/a;I)V", "Lge/c9;", "egdsStylizedText", "F", "(Landroidx/compose/ui/Modifier;Lge/c9;Landroidx/compose/runtime/a;II)V", "isAppShellFeatureGateEnabled", "D", "(ZLandroidx/compose/runtime/a;I)V", "Lqy/a$d;", "hostContents", "Lzx/k0;", "shoppingJoinListContainer", "M", "(Ljava/util/List;Lzx/k0;Landroidx/compose/runtime/a;I)V", "", "size", "", "n0", "(Ljava/lang/String;)I", "Lmd0/tn3;", "Lsb3/v;", "o0", "(Lmd0/tn3;)Lsb3/v;", "Lkf2/n0;", "contentToLaunch", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: kf2.z */
/* loaded from: classes19.dex */
public final class C40411z {

    /* compiled from: SignalExtensions.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.android.core.signals.SignalExtensionsKt$subscribeComposable$1$1", m123675f = "SignalExtensions.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: kf2.z$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f157218d;

        /* renamed from: e */
        public /* synthetic */ Object f157219e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC77835d f157220f;

        /* renamed from: g */
        public final /* synthetic */ CoroutineContext f157221g;

        /* renamed from: h */
        public final /* synthetic */ Function1 f157222h;

        /* renamed from: i */
        public final /* synthetic */ Function1 f157223i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC77835d interfaceC77835d, CoroutineContext coroutineContext, Function1 function1, Function1 function12, Continuation continuation) {
            super(2, continuation);
            this.f157220f = interfaceC77835d;
            this.f157221g = coroutineContext;
            this.f157222h = function1;
            this.f157223i = function12;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f157220f, this.f157221g, this.f157222h, this.f157223i, continuation);
            aVar.f157219e = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f157218d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f157219e;
            this.f157220f.subscribe(Reflection.m123839c(C40398o0.class), interfaceC84103o0, this.f157221g, this.f157222h, this.f157223i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: AboutTheHost.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kf2.z$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ContentOverlay f157224d;

        public b(ContentOverlay contentOverlay) {
            this.f157224d = contentOverlay;
        }

        /* renamed from: a */
        public final void m121378a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1187917638, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.aboutthehost.HostContentOverlay.<anonymous>.<anonymous> (AboutTheHost.kt:597)");
            }
            C40390k0.m121282g(this.f157224d.getContentFragment(), interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m121378a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: AboutTheHost.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kf2.z$c */
    public static final class c implements Function3<InterfaceC2022k0, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AboutTheHostShoppingProductContentStylizedTexts.ShoppingProductTitle f157225d;

        /* renamed from: e */
        public final /* synthetic */ kc3 f157226e;

        /* renamed from: f */
        public final /* synthetic */ AboutTheHostShoppingProductContentStylizedTexts.Title f157227f;

        /* renamed from: g */
        public final /* synthetic */ AboutTheHostShoppingProductContentStylizedTexts.Subtext f157228g;

        public c(AboutTheHostShoppingProductContentStylizedTexts.ShoppingProductTitle shoppingProductTitle, kc3 kc3Var, AboutTheHostShoppingProductContentStylizedTexts.Title title, AboutTheHostShoppingProductContentStylizedTexts.Subtext subtext) {
            this.f157225d = shoppingProductTitle;
            this.f157226e = kc3Var;
            this.f157227f = title;
            this.f157228g = subtext;
        }

        /* renamed from: a */
        public final void m121379a(InterfaceC2022k0 FlowRow, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(FlowRow, "$this$FlowRow");
            if ((i14 & 6) == 0) {
                i14 |= interfaceC3048a.mo12268t(FlowRow) ? 4 : 2;
            }
            if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1423516686, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.aboutthehost.HostFeature.<anonymous> (AboutTheHost.kt:475)");
            }
            C40411z.m121334X(this.f157225d, this.f157226e, this.f157227f, this.f157228g, FlowRow.mo7513c(Modifier.INSTANCE, InterfaceC3070c.INSTANCE.m12806i()), interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2022k0 interfaceC2022k0, InterfaceC3048a interfaceC3048a, Integer num) {
            m121379a(interfaceC2022k0, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: AboutTheHost.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: kf2.z$d */
    public static final class d implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<AboutTheHostSummary.HighlightScoreCard> f157229d;

        public d(List<AboutTheHostSummary.HighlightScoreCard> list) {
            this.f157229d = list;
        }

        /* renamed from: a */
        public final void m121380a(InterfaceC3048a interfaceC3048a, int i14) {
            Modifier.Companion companion;
            InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
            if ((i14 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                interfaceC3048a2.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(2090528973, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.aboutthehost.HostHighlightScoreCard.<anonymous> (AboutTheHost.kt:339)");
            }
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(companion2, 0.0f, 1, null);
            List<AboutTheHostSummary.HighlightScoreCard> list = this.f157229d;
            InterfaceC3070c.Companion companion3 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion3.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048a2, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a2.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a2, modifierM7573h);
            InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion4.m14357a();
            if (interfaceC3048a2.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a2.mo12250n();
            if (interfaceC3048a2.getInserting()) {
                interfaceC3048a2.mo12213V(function0M14357a);
            } else {
                interfaceC3048a2.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a2);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion4.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion4.m14362f());
            Modifier modifierM7556b = C2042r0.m7556b(C2024l.f10204a.mo7508d(companion2, companion3.m12802e()), EnumC2048t0.Min);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7435p(C18518c.f60317a.m48144E5(interfaceC3048a2, C18518c.f60318b), companion3.m12804g()), companion3.m12809l(), interfaceC3048a2, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a2, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a2.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a2, modifierM7556b);
            Function0<InterfaceC3377c> function0M14357a2 = companion4.m14357a();
            if (interfaceC3048a2.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a2.mo12250n();
            if (interfaceC3048a2.getInserting()) {
                interfaceC3048a2.mo12213V(function0M14357a2);
            } else {
                interfaceC3048a2.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a2);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion4.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion4.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            interfaceC3048a2.mo12271u(-437404226);
            for (AboutTheHostSummary.HighlightScoreCard highlightScoreCard : list) {
                AboutTheHostShoppingProductContentStylizedTexts.Title title = highlightScoreCard.getAboutTheHostShoppingProductContentStylizedTexts().getTitle();
                AboutTheHostShoppingProductContentStylizedTexts.Subtext subtext = highlightScoreCard.getAboutTheHostShoppingProductContentStylizedTexts().getSubtext();
                Modifier.Companion companion5 = Modifier.INSTANCE;
                Modifier modifierM7538e = InterfaceC2035o1.m7538e(c2038p1, C2042r0.m7556b(companion5, EnumC2048t0.Max), 1.0f, false, 2, null);
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7434o(C18518c.f60317a.m48517z5(interfaceC3048a2, C18518c.f60318b)), InterfaceC3070c.INSTANCE.m12804g(), interfaceC3048a2, 48);
                int iM167445a3 = C53447i.m167445a(interfaceC3048a2, 0);
                InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048a2.mo12239i();
                Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048a2, modifierM7538e);
                InterfaceC3377c.Companion companion6 = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a3 = companion6.m14357a();
                if (interfaceC3048a2.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048a2.mo12250n();
                if (interfaceC3048a2.getInserting()) {
                    interfaceC3048a2.mo12213V(function0M14357a3);
                } else {
                    interfaceC3048a2.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048a2);
                C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7539a, companion6.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion6.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion6.m14358b();
                if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                    interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                    interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
                }
                C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion6.m14362f());
                C2044s c2044s = C2044s.f10280a;
                interfaceC3048a2.mo12271u(-2084142114);
                if (title == null) {
                    companion = companion5;
                } else {
                    companion = companion5;
                    C18465v0.m46468a(title.getEgdsStylizedText().getText(), C62919e0.m195863j(title.getEgdsStylizedText(), null, C33519j.INSTANCE.m99525a(), 1, null), C3519q2.m15206a(companion5, "about the host summary highlight card item title"), 0, 0, null, interfaceC3048a2, (AbstractC52073a.f208120e << 3) | 384, 56);
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048a2.mo12262r();
                interfaceC3048a2.mo12271u(-2084122403);
                if (subtext != null) {
                    C18465v0.m46468a(subtext.getEgdsStylizedText().getText(), C62919e0.m195863j(subtext.getEgdsStylizedText(), null, C33519j.INSTANCE.m99525a(), 1, null), C3519q2.m15206a(companion, "about the host summary highlight card item text"), 0, 0, null, interfaceC3048a2, (AbstractC52073a.f208120e << 3) | 384, 56);
                    Unit unit2 = Unit.f159932a;
                }
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12244l();
                interfaceC3048a2 = interfaceC3048a;
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m121380a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: AboutTheHost.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kf2.z$e */
    public /* synthetic */ class e {

        /* renamed from: a */
        public static final /* synthetic */ int[] f157230a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f157231b;

        static {
            int[] iArr = new int[kc3.values().length];
            try {
                iArr[kc3.f194265h.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[kc3.f194264g.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[kc3.f194266i.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f157230a = iArr;
            int[] iArr2 = new int[tn3.values().length];
            try {
                iArr2[tn3.f201664g.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[tn3.f201665h.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[tn3.f201666i.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            f157231b = iArr2;
        }
    }

    /* renamed from: A */
    public static final Unit m121311A(Modifier modifier, AbstractC76863d abstractC76863d, Function1 function1, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m121377z(modifier, abstractC76863d, function1, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final Unit m121312B(Function1 function1, InterfaceC40369a.OpenLink it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(it);
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m121313C(Modifier modifier, AboutTheHostQuery.AboutTheHost aboutTheHost, Function1 function1, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m121376y(modifier, aboutTheHost, function1, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final void m121314D(final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-3017514);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-3017514, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.aboutthehost.AboutTheHostBottomSpacer (AboutTheHost.kt:531)");
            }
            if (z14) {
                interfaceC3048aMo12172C.mo12271u(-1469433389);
                C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48144E5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-1469361748);
                C18452r.m46347a(C3519q2.m15206a(C1998d1.m7350m(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, C18518c.f60317a.m48144E5(interfaceC3048aMo12172C, C18518c.f60318b), 1, null), "about the host summary bottom divider"), interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: kf2.w
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C40411z.m121315E(z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: E */
    public static final Unit m121315E(boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m121314D(z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final void m121316F(final Modifier modifier, @NotNull final EgdsStylizedText egdsStylizedText, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(egdsStylizedText, "egdsStylizedText");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-314038579);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(egdsStylizedText) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-314038579, i16, -1, "com.eg.shareduicomponents.lodging.propertydetails.aboutthehost.AboutTheHostStylizedText (AboutTheHost.kt:495)");
            }
            final SpannableStringBuilder spannableStringBuilderM199163a = C64031b.m199163a(egdsStylizedText.getText(), interfaceC3048aMo12172C, 0);
            final AbstractC52073a abstractC52073aM195863j = C62919e0.m195863j(egdsStylizedText, null, 0, 3, null);
            Modifier modifierM6657c = FocusableKt.m6657c(C3080h.m12844b(modifier), false, null, 3, null);
            interfaceC3048aMo12172C.mo12271u(-1211388896);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(spannableStringBuilderM199163a);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: kf2.n
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C40411z.m121317G(spannableStringBuilderM199163a, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241495c = C77028m.m241495c(modifierM6657c, (Function1) objMo12199O);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM241495c);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2024l c2024l = C2024l.f10204a;
            final float fM134866h = C42773v.m134866h(abstractC52073aM195863j.mo163777b(interfaceC3048aMo12172C, AbstractC52073a.f208120e));
            interfaceC3048aMo12172C.mo12271u(1821652292);
            boolean zMo12277w = interfaceC3048aMo12172C.mo12277w(fM134866h) | interfaceC3048aMo12172C.mo12203Q(abstractC52073aM195863j) | interfaceC3048aMo12172C.mo12203Q(egdsStylizedText);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12277w || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: kf2.o
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C40411z.m121318H(fM134866h, abstractC52073aM195863j, egdsStylizedText, (Context) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            Function1 function1 = (Function1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1821671688);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(spannableStringBuilderM199163a);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new Function1() { // from class: kf2.p
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C40411z.m121319I(spannableStringBuilderM199163a, (EGDSTextView) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            C3593e.m15452a(function1, null, (Function1) objMo12199O3, interfaceC3048aMo12172C, 0, 2);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: kf2.q
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C40411z.m121320J(modifier, egdsStylizedText, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: G */
    public static final Unit m121317G(SpannableStringBuilder spannableStringBuilder, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241632d0(clearAndSetSemantics, spannableStringBuilder.toString());
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final EGDSTextView m121318H(float f14, AbstractC52073a abstractC52073a, EgdsStylizedText egdsStylizedText, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        EGDSTextView eGDSTextView = new EGDSTextView(context, null, 0, 6, null);
        eGDSTextView.setTextSize(f14);
        eGDSTextView.setTextColor(eGDSTextView.getResources().getColor(abstractC52073a.getTheme().getColor(), context.getTheme()));
        eGDSTextView.setTypefaceByWeight(m121366o0(egdsStylizedText.getWeight()).ordinal());
        eGDSTextView.setLineHeight((int) eGDSTextView.getResources().getDimension(m121364n0(egdsStylizedText.getSize())));
        return eGDSTextView;
    }

    /* renamed from: I */
    public static final Unit m121319I(SpannableStringBuilder spannableStringBuilder, EGDSTextView it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.setText(spannableStringBuilder);
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final Unit m121320J(Modifier modifier, EgdsStylizedText egdsStylizedText, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m121316F(modifier, egdsStylizedText, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final void m121321K(final AboutTheHostQuery.AboutTheHost aboutTheHost, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1484809844);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(aboutTheHost) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1484809844, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.aboutthehost.HostAvatarSectionAndScoreCard (AboutTheHost.kt:182)");
            }
            if (C69244g.m216362b(interfaceC3048aMo12172C, 0)) {
                interfaceC3048aMo12172C.mo12271u(-2065097845);
                Modifier.Companion companion = Modifier.INSTANCE;
                Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(companion, 0.0f, 1, null), "about the host avatar and highlight card row");
                InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7424e(), InterfaceC3070c.INSTANCE.m12806i(), interfaceC3048aMo12172C, 54);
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
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
                C2038p1 c2038p1 = C2038p1.f10238a;
                m121348f0(InterfaceC2035o1.m7538e(c2038p1, companion, 1.0f, false, 2, null), aboutTheHost, interfaceC3048aMo12172C, (i15 << 3) & 112, 0);
                List<AboutTheHostSummary.HighlightScoreCard> listM219897e = aboutTheHost.getHostSummary().getAboutTheHostSummary().m219897e();
                List<AboutTheHostSummary.HighlightScoreCard> list = (listM219897e == null || listM219897e.isEmpty()) ? null : listM219897e;
                interfaceC3048aMo12172C.mo12271u(1237226557);
                if (list != null) {
                    Modifier modifierM7538e = InterfaceC2035o1.m7538e(c2038p1, companion, 1.0f, false, 2, null);
                    List<AboutTheHostSummary.Badge> listM219894b = aboutTheHost.getHostSummary().getAboutTheHostSummary().m219894b();
                    m121340b0(modifierM7538e, list, !(listM219894b == null || listM219894b.isEmpty()), interfaceC3048aMo12172C, 0, 0);
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12244l();
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-2064159878);
                m121348f0(null, aboutTheHost, interfaceC3048aMo12172C, (i15 << 3) & 112, 1);
                List<AboutTheHostSummary.HighlightScoreCard> listM219897e2 = aboutTheHost.getHostSummary().getAboutTheHostSummary().m219897e();
                if (listM219897e2 == null || listM219897e2.isEmpty()) {
                    listM219897e2 = null;
                }
                if (listM219897e2 != null) {
                    Modifier.Companion companion3 = Modifier.INSTANCE;
                    C2049t1.m7612a(C2043r1.m7574i(companion3, C18518c.f60317a.m48144E5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
                    Modifier modifierM7573h = C2043r1.m7573h(companion3, 0.0f, 1, null);
                    List<AboutTheHostSummary.Badge> listM219894b2 = aboutTheHost.getHostSummary().getAboutTheHostSummary().m219894b();
                    m121340b0(modifierM7573h, listM219897e2, !(listM219894b2 == null || listM219894b2.isEmpty()), interfaceC3048aMo12172C, 6, 0);
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: kf2.u
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C40411z.m121322L(aboutTheHost, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: L */
    public static final Unit m121322L(AboutTheHostQuery.AboutTheHost aboutTheHost, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m121321K(aboutTheHost, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: M */
    public static final void m121323M(final List<AboutTheHostQuery.HostContent> list, final ShoppingProductJoinListContainer shoppingProductJoinListContainer, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        List<ShoppingProductJoinListContainer.Overlay> listM279275b;
        final InterfaceC53449i1 interfaceC53449i1;
        AboutTheHostContentContainer.Content content;
        AboutTheHostContentSection aboutTheHostContentSection;
        AboutTheHostContentSection.Header header;
        AboutTheHostShoppingProductHeader aboutTheHostShoppingProductHeader;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1521404446);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(shoppingProductJoinListContainer) ? 32 : 16;
        }
        if ((i15 & 19) != 18 || !interfaceC3048aMo12172C.mo12229d()) {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1521404446, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.aboutthehost.HostContentOverlay (AboutTheHost.kt:548)");
            }
            if (list != null) {
                List<AboutTheHostQuery.HostContent> list2 = list;
                ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    arrayList.add(((AboutTheHostQuery.HostContent) it.next()).getAboutTheHostContentContainer());
                }
                String text = null;
                final ArrayList arrayList2 = !arrayList.isEmpty() ? arrayList : null;
                if (arrayList2 != null) {
                    if (shoppingProductJoinListContainer != null && (listM279275b = shoppingProductJoinListContainer.m279275b()) != null) {
                        List<ShoppingProductJoinListContainer.Overlay> list3 = listM279275b;
                        ArrayList arrayList3 = new ArrayList(C41064g.m123540y(list3, 10));
                        Iterator<T> it4 = list3.iterator();
                        while (it4.hasNext()) {
                            arrayList3.add(((ShoppingProductJoinListContainer.Overlay) it4.next()).getShoppingOverlayContainer());
                        }
                        final ArrayList arrayList4 = !arrayList3.isEmpty() ? arrayList3 : null;
                        if (arrayList4 != null) {
                            List<ShoppingProductJoinListContainer.Action> listM279274a = shoppingProductJoinListContainer.m279274a();
                            if (listM279274a != null) {
                                ArrayList arrayList5 = new ArrayList();
                                Iterator<T> it5 = listM279274a.iterator();
                                while (it5.hasNext()) {
                                    ShoppingProductJoinListContainer.OnShoppingNavigateToOverlay onShoppingNavigateToOverlay = ((ShoppingProductJoinListContainer.Action) it5.next()).getOnShoppingNavigateToOverlay();
                                    ShoppingNavigateToOverlay shoppingNavigateToOverlay = onShoppingNavigateToOverlay != null ? onShoppingNavigateToOverlay.getShoppingNavigateToOverlay() : null;
                                    if (shoppingNavigateToOverlay != null) {
                                        arrayList5.add(shoppingNavigateToOverlay);
                                    }
                                }
                                final ArrayList arrayList6 = !arrayList5.isEmpty() ? arrayList5 : null;
                                if (arrayList6 != null) {
                                    final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
                                    interfaceC3048aMo12172C.mo12271u(144413324);
                                    Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                                    InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
                                    if (objMo12199O == companion.m12453a()) {
                                        objMo12199O = C53513x2.m167685f(null, null, 2, null);
                                        interfaceC3048aMo12172C.mo12187I(objMo12199O);
                                    }
                                    final InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O;
                                    interfaceC3048aMo12172C.mo12262r();
                                    InterfaceC77835d interfaceC77835d = (InterfaceC77835d) interfaceC3048aMo12172C.mo12231e(C66903q.m209713L());
                                    interfaceC3048aMo12172C.mo12271u(144421107);
                                    boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(arrayList6) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a) | interfaceC3048aMo12172C.mo12203Q(arrayList4) | interfaceC3048aMo12172C.mo12203Q(arrayList2);
                                    Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                                    if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                                        Function1 function1 = new Function1() { // from class: kf2.d
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return C40411z.m121329S(arrayList6, interfaceC74590vM234673a, arrayList4, arrayList2, interfaceC53449i12, (C40398o0) obj);
                                            }
                                        };
                                        interfaceC53449i1 = interfaceC53449i12;
                                        interfaceC3048aMo12172C.mo12187I(function1);
                                        objMo12199O2 = function1;
                                    } else {
                                        interfaceC53449i1 = interfaceC53449i12;
                                    }
                                    Function1 function12 = (Function1) objMo12199O2;
                                    interfaceC3048aMo12172C.mo12262r();
                                    int i16 = i15 & 112;
                                    interfaceC3048aMo12172C.mo12197N(-780939221);
                                    AbstractC84089k2 abstractC84089k2M264496c = C84060e1.m264496c();
                                    interfaceC3048aMo12172C.mo12197N(-1623276805);
                                    boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(interfaceC77835d) | interfaceC3048aMo12172C.mo12203Q(abstractC84089k2M264496c) | interfaceC3048aMo12172C.mo12268t(null) | interfaceC3048aMo12172C.mo12268t(function12);
                                    Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                                    if (zMo12203Q2 || objMo12199O3 == companion.m12453a()) {
                                        objMo12199O3 = new a(interfaceC77835d, abstractC84089k2M264496c, null, function12, null);
                                        interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                                    }
                                    interfaceC3048aMo12172C.mo12221Z();
                                    C90423g0.m167427g(shoppingProductJoinListContainer, (Function2) objMo12199O3, interfaceC3048aMo12172C, (i16 >> 3) & 14);
                                    interfaceC3048aMo12172C.mo12221Z();
                                    ContentOverlay contentOverlayM121327Q = m121327Q(interfaceC53449i1);
                                    if (contentOverlayM121327Q != null) {
                                        final ShoppingOverlay.OnEGDSSheet onEGDSSheet = contentOverlayM121327Q.getOverlay().getShoppingOverlay().getOnEGDSSheet();
                                        Modifier modifierM15206a = C3519q2.m15206a(C1995c2.m7303a(Modifier.INSTANCE), "about the host dialog sheet");
                                        interfaceC3048aMo12172C.mo12271u(-318372221);
                                        Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                                        if (objMo12199O4 == companion.m12453a()) {
                                            objMo12199O4 = new Function0() { // from class: kf2.e
                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    return C40411z.m121330T(interfaceC53449i1);
                                                }
                                            };
                                            interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                                        }
                                        Function0 function0 = (Function0) objMo12199O4;
                                        interfaceC3048aMo12172C.mo12262r();
                                        List<AboutTheHostContentContainer.Content> listM219095a = contentOverlayM121327Q.getContentFragment().m219095a();
                                        if (listM219095a != null && (content = (AboutTheHostContentContainer.Content) CollectionsKt.firstOrNull(listM219095a)) != null && (aboutTheHostContentSection = content.getAboutTheHostContentSection()) != null && (header = aboutTheHostContentSection.getHeader()) != null && (aboutTheHostShoppingProductHeader = header.getAboutTheHostShoppingProductHeader()) != null) {
                                            text = aboutTheHostShoppingProductHeader.getText();
                                        }
                                        if (text == null) {
                                            text = "";
                                        }
                                        String str = text;
                                        interfaceC3048aMo12172C.mo12271u(-318356255);
                                        boolean zMo12203Q3 = interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a) | interfaceC3048aMo12172C.mo12203Q(onEGDSSheet);
                                        Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
                                        if (zMo12203Q3 || objMo12199O5 == companion.m12453a()) {
                                            objMo12199O5 = new Function0() { // from class: kf2.f
                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    return C40411z.m121331U(interfaceC74590vM234673a, onEGDSSheet, interfaceC53449i1);
                                                }
                                            };
                                            interfaceC3048aMo12172C.mo12187I(objMo12199O5);
                                        }
                                        interfaceC3048aMo12172C.mo12262r();
                                        C87006f.m273044b(modifierM15206a, null, function0, new AbstractC7990d.e(str, (Function0) objMo12199O5, null, null, null, null, false, C76975c.m241308e(-1187917638, true, new b(contentOverlayM121327Q), interfaceC3048aMo12172C, 54), 124, null), true, false, interfaceC3048aMo12172C, (AbstractC7990d.e.f41035o << 9) | 221568, 2);
                                    }
                                    if (C3049b.m12463J()) {
                                        C3049b.m12471R();
                                    }
                                }
                            }
                            if (C3049b.m12463J()) {
                                C3049b.m12471R();
                            }
                            InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                            if (interfaceC53450i2Mo12181F != null) {
                                interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: kf2.c
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return C40411z.m121326P(list, shoppingProductJoinListContainer, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                                    }
                                });
                                return;
                            }
                            return;
                        }
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                    InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
                    if (interfaceC53450i2Mo12181F2 != null) {
                        interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: kf2.y
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return C40411z.m121325O(list, shoppingProductJoinListContainer, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            InterfaceC53450i2 interfaceC53450i2Mo12181F3 = interfaceC3048aMo12172C.mo12181F();
            if (interfaceC53450i2Mo12181F3 != null) {
                interfaceC53450i2Mo12181F3.mo12535a(new Function2() { // from class: kf2.x
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return C40411z.m121324N(list, shoppingProductJoinListContainer, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        interfaceC3048aMo12172C.mo12256p();
        InterfaceC53450i2 interfaceC53450i2Mo12181F4 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F4 != null) {
            interfaceC53450i2Mo12181F4.mo12535a(new Function2() { // from class: kf2.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C40411z.m121332V(list, shoppingProductJoinListContainer, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: N */
    public static final Unit m121324N(List list, ShoppingProductJoinListContainer shoppingProductJoinListContainer, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m121323M(list, shoppingProductJoinListContainer, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: O */
    public static final Unit m121325O(List list, ShoppingProductJoinListContainer shoppingProductJoinListContainer, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m121323M(list, shoppingProductJoinListContainer, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: P */
    public static final Unit m121326P(List list, ShoppingProductJoinListContainer shoppingProductJoinListContainer, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m121323M(list, shoppingProductJoinListContainer, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final ContentOverlay m121327Q(InterfaceC53449i1<ContentOverlay> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: R */
    public static final void m121328R(InterfaceC53449i1<ContentOverlay> interfaceC53449i1, ContentOverlay contentOverlay) {
        interfaceC53449i1.setValue(contentOverlay);
    }

    /* renamed from: S */
    public static final Unit m121329S(List list, InterfaceC74590v interfaceC74590v, List list2, List list3, InterfaceC53449i1 interfaceC53449i1, C40398o0 signal) {
        Object obj;
        Object next;
        Object next2;
        Intrinsics.checkNotNullParameter(signal, "signal");
        Iterator it = list.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.m123810e(((ShoppingNavigateToOverlay) next).getActionId(), signal.getTopic())) {
                break;
            }
        }
        ShoppingNavigateToOverlay shoppingNavigateToOverlay = (ShoppingNavigateToOverlay) next;
        if (shoppingNavigateToOverlay == null) {
            return Unit.f159932a;
        }
        C68042r.m213549l(interfaceC74590v, shoppingNavigateToOverlay.getAnalytics().getClientSideAnalytics());
        Iterator it4 = list2.iterator();
        while (true) {
            if (!it4.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it4.next();
            if (Intrinsics.m123810e(((ShoppingOverlayContainer) next2).getOverlayId(), shoppingNavigateToOverlay.getOverlayId())) {
                break;
            }
        }
        ShoppingOverlayContainer shoppingOverlayContainer = (ShoppingOverlayContainer) next2;
        if (shoppingOverlayContainer == null) {
            return Unit.f159932a;
        }
        Iterator it5 = list3.iterator();
        while (true) {
            if (!it5.hasNext()) {
                break;
            }
            Object next3 = it5.next();
            if (Intrinsics.m123810e(((AboutTheHostContentContainer) next3).getContentId(), shoppingOverlayContainer.getContentId())) {
                obj = next3;
                break;
            }
        }
        AboutTheHostContentContainer aboutTheHostContentContainer = (AboutTheHostContentContainer) obj;
        if (aboutTheHostContentContainer != null) {
            m121328R(interfaceC53449i1, new ContentOverlay(shoppingOverlayContainer.getOverlay(), aboutTheHostContentContainer));
        }
        return Unit.f159932a;
    }

    /* renamed from: T */
    public static final Unit m121330T(InterfaceC53449i1 interfaceC53449i1) {
        m121328R(interfaceC53449i1, null);
        return Unit.f159932a;
    }

    /* renamed from: U */
    public static final Unit m121331U(InterfaceC74590v interfaceC74590v, ShoppingOverlay.OnEGDSSheet onEGDSSheet, InterfaceC53449i1 interfaceC53449i1) {
        ShoppingOverlay.CloseAnalytics closeAnalytics;
        ClientSideAnalytics clientSideAnalytics = null;
        m121328R(interfaceC53449i1, null);
        if (onEGDSSheet != null && (closeAnalytics = onEGDSSheet.getCloseAnalytics()) != null) {
            clientSideAnalytics = closeAnalytics.getClientSideAnalytics();
        }
        C68042r.m213549l(interfaceC74590v, clientSideAnalytics);
        return Unit.f159932a;
    }

    /* renamed from: V */
    public static final Unit m121332V(List list, ShoppingProductJoinListContainer shoppingProductJoinListContainer, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m121323M(list, shoppingProductJoinListContainer, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: W */
    public static final void m121333W(final AboutTheHostShoppingProductContentStylizedTexts aboutTheHostShoppingProductContentStylizedTexts, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(224303883);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(aboutTheHostShoppingProductContentStylizedTexts) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(224303883, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.aboutthehost.HostFeature (AboutTheHost.kt:424)");
            }
            AboutTheHostShoppingProductContentStylizedTexts.ShoppingProductTitle shoppingProductTitle = aboutTheHostShoppingProductContentStylizedTexts.getShoppingProductTitle();
            kc3 subtextPlacement = aboutTheHostShoppingProductContentStylizedTexts.getSubtextPlacement();
            AboutTheHostShoppingProductContentStylizedTexts.Title title = aboutTheHostShoppingProductContentStylizedTexts.getTitle();
            AboutTheHostShoppingProductContentStylizedTexts.Subtext subtext = aboutTheHostShoppingProductContentStylizedTexts.getSubtext();
            int i16 = e.f157230a[subtextPlacement.ordinal()];
            if (i16 == 1) {
                interfaceC3048aMo12172C.mo12271u(413353969);
                Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "about the host summary info item row");
                C2008g c2008g = C2008g.f10113a;
                C18518c c18518c = C18518c.f60317a;
                int i17 = C18518c.f60318b;
                C1997d0.m7318a(modifierM15206a, c2008g.m7434o(c18518c.m48517z5(interfaceC3048aMo12172C, i17)), c2008g.m7434o(c18518c.m48128C5(interfaceC3048aMo12172C, i17)), 0, 0, null, C76975c.m241308e(1423516686, true, new c(shoppingProductTitle, subtextPlacement, title, subtext), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 1572870, 56);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                interfaceC3048aMo12172C.mo12262r();
            } else {
                if (i16 != 2 && i16 != 3) {
                    interfaceC3048aMo12172C.mo12271u(-2064877639);
                    interfaceC3048aMo12172C.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048aMo12172C.mo12271u(413823309);
                Modifier modifierM15206a2 = C3519q2.m15206a(Modifier.INSTANCE, "about the host summary info item column");
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7434o(C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b)), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a2);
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
                m121334X(shoppingProductTitle, subtextPlacement, title, subtext, null, interfaceC3048aMo12172C, 0, 1);
                interfaceC3048aMo12172C.mo12244l();
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: kf2.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C40411z.m121335Y(aboutTheHostShoppingProductContentStylizedTexts, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: X */
    public static final void m121334X(AboutTheHostShoppingProductContentStylizedTexts.ShoppingProductTitle shoppingProductTitle, kc3 kc3Var, AboutTheHostShoppingProductContentStylizedTexts.Title title, AboutTheHostShoppingProductContentStylizedTexts.Subtext subtext, Modifier modifier, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        interfaceC3048a.mo12271u(1577220356);
        if ((i15 & 1) != 0) {
            modifier = Modifier.INSTANCE;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(1577220356, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.aboutthehost.HostFeature.FeaturedInfoItemReusable (AboutTheHost.kt:432)");
        }
        if (shoppingProductTitle != null) {
            interfaceC3048a.mo12271u(387826204);
            String str = kc3Var == kc3.f194264g ? "400" : "300";
            AboutTheHostShoppingProductHeader aboutTheHostShoppingProductHeader = shoppingProductTitle.getAboutTheHostShoppingProductHeader();
            interfaceC3048a.mo12271u(-680221543);
            if (aboutTheHostShoppingProductHeader != null) {
                m121316F(C3519q2.m15206a(modifier, "about the host summary info item title"), new EgdsStylizedText(aboutTheHostShoppingProductHeader.getText(), sn3.f200935l, tn3.f201664g, str), interfaceC3048a, 0, 0);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048a.mo12262r();
            EgdsStylizedText egdsStylizedText = shoppingProductTitle.getEgdsStylizedText();
            if (egdsStylizedText != null) {
                m121316F(C3519q2.m15206a(modifier, "about the host summary info item title"), egdsStylizedText, interfaceC3048a, 0, 0);
                Unit unit2 = Unit.f159932a;
            }
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(388667792);
            if (title != null) {
                m121316F(C3519q2.m15206a(modifier, "about the host summary info item title"), title.getEgdsStylizedText(), interfaceC3048a, 0, 0);
                Unit unit3 = Unit.f159932a;
            }
            interfaceC3048a.mo12262r();
        }
        if (subtext != null) {
            m121316F(C3519q2.m15206a(modifier, "about the host summary info item text"), subtext.getEgdsStylizedText(), interfaceC3048a, 0, 0);
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }

    /* renamed from: Y */
    public static final Unit m121335Y(AboutTheHostShoppingProductContentStylizedTexts aboutTheHostShoppingProductContentStylizedTexts, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m121333W(aboutTheHostShoppingProductContentStylizedTexts, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: Z */
    public static final void m121336Z(final List<AboutTheHostSummary.HostFeaturedInfo> list, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1630774867);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1630774867, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.aboutthehost.HostFeaturedInfo (AboutTheHost.kt:394)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "about the host summary info section");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7434o(C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b)), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
            interfaceC3048aMo12172C.mo12271u(-1215340101);
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                m121333W(((AboutTheHostSummary.HostFeaturedInfo) it.next()).getAboutTheHostShoppingProductContentStylizedTexts(), interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: kf2.t
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C40411z.m121338a0(list, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: a0 */
    public static final Unit m121338a0(List list, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m121336Z(list, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: b0 */
    public static final void m121340b0(Modifier modifier, final List<AboutTheHostSummary.HighlightScoreCard> list, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        final Modifier modifier3;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-86551172);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(list) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-86551172, i16, -1, "com.eg.shareduicomponents.lodging.propertydetails.aboutthehost.HostHighlightScoreCard (AboutTheHost.kt:333)");
            }
            C18436j.m46018h(new EGDSCardAttributes(new EGDSCardContent(true, null, C76975c.m241308e(2090528973, true, new d(list), interfaceC3048aMo12172C, 54), 2, null), z14 ? EnumC68177b.f272722n : EnumC68177b.f272714f, null, null, null, false, false, 124, null), C3519q2.m15206a(modifier3, "about the host summary highlight card"), null, interfaceC3048aMo12172C, EGDSCardAttributes.f272704i, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: kf2.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C40411z.m121342c0(modifier3, list, z14, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c0 */
    public static final Unit m121342c0(Modifier modifier, List list, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m121340b0(modifier, list, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: d0 */
    public static final void m121344d0(final AboutTheHostSummary.HostGraphic hostGraphic, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        Image image;
        Image image2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-900259197);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(hostGraphic) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-900259197, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.aboutthehost.HostProfileAvatar (AboutTheHost.kt:301)");
            }
            AboutTheHostEGDSAvatar aboutTheHostEGDSAvatar = hostGraphic.getAboutTheHostGraphic().getAvatar().getAboutTheHostEGDSAvatar();
            AboutTheHostGraphic.Mark mark = hostGraphic.getAboutTheHostGraphic().getMark();
            Mark mark2 = mark != null ? mark.getMark() : null;
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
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
            Modifier modifierM15206a = C3519q2.m15206a(companion, "about the host summary host avatar image");
            AboutTheHostEGDSAvatar.Image image3 = aboutTheHostEGDSAvatar.getImage();
            String strM120543g = (image3 == null || (image2 = image3.getImage()) == null) ? null : image2.m120543g();
            AbstractC62206h.Remote remote = new AbstractC62206h.Remote(strM120543g == null ? "" : strM120543g, false, null, false, 14, null);
            AboutTheHostEGDSAvatar.Image image4 = aboutTheHostEGDSAvatar.getImage();
            String strM120541e = (image4 == null || (image = image4.getImage()) == null) ? null : image.m120541e();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18407a.m45697b(new AbstractC75423c.b(remote, strM120541e != null ? strM120541e : ""), EnumC75422b.f305397m, modifierM15206a, false, interfaceC3048a2, 432, 8);
            String token = mark2 != null ? mark2.getToken() : null;
            interfaceC3048a2.mo12271u(97120472);
            Integer numM195972m = token != null ? C62963h.m195972m(token, null, interfaceC3048a2, 0, 1) : null;
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12271u(97121334);
            if (numM195972m != null) {
                C18430g0.m45932a(numM195972m.intValue(), C3519q2.m15206a(c2024l.mo7508d(C2043r1.m7587v(companion, C18518c.f60317a.m48314a2(interfaceC3048a2, C18518c.f60318b)), companion2.m12800c()), "about the host summary host avatar mark"), mark2.getDescription(), interfaceC3048a2, 0, 0);
                interfaceC3048a2 = interfaceC3048a2;
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: kf2.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C40411z.m121346e0(hostGraphic, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e0 */
    public static final Unit m121346e0(AboutTheHostSummary.HostGraphic hostGraphic, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m121344d0(hostGraphic, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: f0 */
    public static final void m121348f0(Modifier modifier, final AboutTheHostQuery.AboutTheHost aboutTheHost, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        final Modifier modifier3;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1180880907);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(aboutTheHost) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1180880907, i16, -1, "com.eg.shareduicomponents.lodging.propertydetails.aboutthehost.HostProfileAvatarSection (AboutTheHost.kt:243)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(modifier3, "about the host summary host avatar section");
            C2008g c2008g = C2008g.f10113a;
            C2008g.e eVarM7426g = c2008g.m7426g();
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(eVarM7426g, companion.m12809l(), interfaceC3048aMo12172C, 0);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            m121344d0(aboutTheHost.getHostSummary().getAboutTheHostSummary().getHostGraphic(), interfaceC3048aMo12172C, 0);
            Modifier.Companion companion3 = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i18 = C18518c.f60318b;
            C2049t1.m7612a(C2043r1.m7557A(companion3, c18518c.m48112A5(interfaceC3048aMo12172C, i18)), interfaceC3048aMo12172C, 0);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), companion.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, companion3);
            Function0<InterfaceC3377c> function0M14357a2 = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion2.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            List<AboutTheHostSummary.Badge> listM219894b = aboutTheHost.getHostSummary().getAboutTheHostSummary().m219894b();
            if (listM219894b == null || listM219894b.isEmpty()) {
                listM219894b = null;
            }
            interfaceC3048aMo12172C.mo12271u(1565178769);
            if (listM219894b != null) {
                InterfaceC3321k0 interfaceC3321k0M7537b2 = C2032n1.m7537b(c2008g.m7434o(c18518c.m48517z5(interfaceC3048aMo12172C, i18)), companion.m12809l(), interfaceC3048aMo12172C, 0);
                int iM167445a3 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048aMo12172C, companion3);
                Function0<InterfaceC3377c> function0M14357a3 = companion2.m14357a();
                if (interfaceC3048aMo12172C.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048aMo12172C.mo12250n();
                if (interfaceC3048aMo12172C.getInserting()) {
                    interfaceC3048aMo12172C.mo12213V(function0M14357a3);
                } else {
                    interfaceC3048aMo12172C.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048aMo12172C);
                C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7537b2, companion2.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion2.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion2.m14358b();
                if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                    interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                    interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
                }
                C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion2.m14362f());
                interfaceC3048aMo12172C.mo12271u(183076442);
                Iterator<T> it = listM219894b.iterator();
                while (it.hasNext()) {
                    EgdsStandardBadge egdsStandardBadge = ((AboutTheHostSummary.Badge) it.next()).getEgdsBadge().getEgdsStandardBadge();
                    interfaceC3048aMo12172C.mo12271u(183078838);
                    if (egdsStandardBadge != null) {
                        C35325f.m105605c(C3519q2.m15206a(Modifier.INSTANCE, "about the host summary host avatar badge"), egdsStandardBadge, null, interfaceC3048aMo12172C, 6, 4);
                        Unit unit = Unit.f159932a;
                    }
                    interfaceC3048aMo12172C.mo12262r();
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12244l();
                C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48469t5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
                Unit unit2 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSTypographyAttributes eGDSTypographyAttributes = new EGDSTypographyAttributes(aboutTheHost.getHostSummary().getAboutTheHostSummary().getHostName(), null, true, null, null, 0, 58, null);
            AbstractC52077e.h hVar = AbstractC52077e.h.f208223b;
            Modifier.Companion companion4 = Modifier.INSTANCE;
            C18400a1.m45685a(C3519q2.m15206a(companion4, "about the host summary host name"), eGDSTypographyAttributes, hVar, interfaceC3048aMo12172C, (AbstractC52077e.h.f208232k << 6) | (EGDSTypographyAttributes.f58720g << 3) | 6, 0);
            C2049t1.m7612a(C2043r1.m7574i(companion4, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            AboutTheHostSummary.Action action = aboutTheHost.getHostSummary().getAboutTheHostSummary().getAction();
            final ShoppingLinkFragment shoppingLinkFragment = action != null ? action.getShoppingLinkFragment() : null;
            interfaceC3048aMo12172C.mo12271u(1565215115);
            if (shoppingLinkFragment != null) {
                final InterfaceC77835d interfaceC77835d = (InterfaceC77835d) interfaceC3048aMo12172C.mo12231e(C66903q.m209713L());
                Modifier modifierM15206a2 = C3519q2.m15206a(companion4, "about the host summary profile link");
                AbstractC72106j.c cVar = new AbstractC72106j.c(shoppingLinkFragment.getText(), EnumC72105i.f289076g, false, false, 0.0f, 0, null, 124, null);
                interfaceC3048aMo12172C.mo12271u(2020267653);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC77835d) | interfaceC3048aMo12172C.mo12203Q(shoppingLinkFragment);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: kf2.i
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C40411z.m121350g0(interfaceC77835d, shoppingLinkFragment);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C18409b0.m45711a(cVar, modifierM15206a2, (Function0) objMo12199O, false, interfaceC3048aMo12172C, AbstractC72106j.c.f289105k | 48, 8);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                Unit unit3 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: kf2.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C40411z.m121352h0(modifier3, aboutTheHost, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g0 */
    public static final Unit m121350g0(InterfaceC77835d interfaceC77835d, ShoppingLinkFragment shoppingLinkFragment) {
        interfaceC77835d.publish(new C40398o0(shoppingLinkFragment.getActionId()));
        return Unit.f159932a;
    }

    /* renamed from: h0 */
    public static final Unit m121352h0(Modifier modifier, AboutTheHostQuery.AboutTheHost aboutTheHost, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m121348f0(modifier, aboutTheHost, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: i0 */
    public static final void m121354i0(final AboutTheHostSummary.Header header, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1931029838);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(header) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1931029838, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.aboutthehost.HostProfileHeader (AboutTheHost.kt:227)");
            }
            C18400a1.m45685a(C3519q2.m15206a(Modifier.INSTANCE, "about the host summary title"), new EGDSTypographyAttributes(header.getAboutTheHostShoppingProductHeader().getText(), null, true, null, null, 0, 58, null), AbstractC52077e.g.f208213b, interfaceC3048aMo12172C, (AbstractC52077e.g.f208222k << 6) | (EGDSTypographyAttributes.f58720g << 3) | 6, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: kf2.v
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C40411z.m121356j0(header, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j0 */
    public static final Unit m121356j0(AboutTheHostSummary.Header header, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m121354i0(header, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: k0 */
    public static final void m121358k0(final List<AboutTheHostSummary.PrimaryHostFeaturedInfo> list, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-109187623);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-109187623, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.aboutthehost.PrimaryHostFeaturedInfo (AboutTheHost.kt:409)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "about the host summary info section");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7434o(C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b)), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
            interfaceC3048aMo12172C.mo12271u(-1333286081);
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                m121333W(((AboutTheHostSummary.PrimaryHostFeaturedInfo) it.next()).getAboutTheHostShoppingProductContentStylizedTexts(), interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: kf2.s
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C40411z.m121360l0(list, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: l0 */
    public static final Unit m121360l0(List list, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m121358k0(list, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x001b, code lost:
    
        if (r1.equals("800") == false) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0025, code lost:
    
        if (r1.equals("700") == false) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002f, code lost:
    
        if (r1.equals("600") == false) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0039, code lost:
    
        if (r1.equals("500") == false) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0043, code lost:
    
        if (r1.equals("400") == false) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x004d, code lost:
    
        if (r1.equals("300") == false) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0057, code lost:
    
        if (r1.equals("200") == false) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0061, code lost:
    
        if (r1.equals("100") == false) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x006b, code lost:
    
        if (r1.equals("font__size__900") == false) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0070, code lost:
    
        return com.expediagroup.egds.tokens.C18515R.dimen.font__line_height__900;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0077, code lost:
    
        if (r1.equals("font__size__800") == false) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x007c, code lost:
    
        return com.expediagroup.egds.tokens.C18515R.dimen.font__line_height__800;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0083, code lost:
    
        if (r1.equals("font__size__700") == false) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0088, code lost:
    
        return com.expediagroup.egds.tokens.C18515R.dimen.font__line_height__700;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x008f, code lost:
    
        if (r1.equals("font__size__600") == false) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0094, code lost:
    
        return com.expediagroup.egds.tokens.C18515R.dimen.font__line_height__600;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x009b, code lost:
    
        if (r1.equals("font__size__500") == false) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00a0, code lost:
    
        return com.expediagroup.egds.tokens.C18515R.dimen.font__line_height__500;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00a7, code lost:
    
        if (r1.equals("font__size__400") == false) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00ac, code lost:
    
        return com.expediagroup.egds.tokens.C18515R.dimen.font__line_height__400;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00b3, code lost:
    
        if (r1.equals("font__size__300") == false) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00b8, code lost:
    
        return com.expediagroup.egds.tokens.C18515R.dimen.font__line_height__300;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00bf, code lost:
    
        if (r1.equals("font__size__200") == false) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x00c4, code lost:
    
        return com.expediagroup.egds.tokens.C18515R.dimen.font__line_height__200;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x00cb, code lost:
    
        if (r1.equals("font__size__100") == false) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x00d0, code lost:
    
        return com.expediagroup.egds.tokens.C18515R.dimen.font__line_height__100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0011, code lost:
    
        if (r1.equals("900") == false) goto L78;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* renamed from: n0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final int m121364n0(java.lang.String r1) {
        /*
            if (r1 == 0) goto Ld1
            int r0 = r1.hashCode()
            switch(r0) {
                case -1156355295: goto Lc5;
                case -1156354334: goto Lb9;
                case -1156353373: goto Lad;
                case -1156352412: goto La1;
                case -1156351451: goto L95;
                case -1156350490: goto L89;
                case -1156349529: goto L7d;
                case -1156348568: goto L71;
                case -1156347607: goto L65;
                case 48625: goto L5b;
                case 49586: goto L51;
                case 50547: goto L47;
                case 51508: goto L3d;
                case 52469: goto L33;
                case 53430: goto L29;
                case 54391: goto L1f;
                case 55352: goto L15;
                case 56313: goto Lb;
                default: goto L9;
            }
        L9:
            goto Ld1
        Lb:
            java.lang.String r0 = "900"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L6e
            goto Ld1
        L15:
            java.lang.String r0 = "800"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L7a
            goto Ld1
        L1f:
            java.lang.String r0 = "700"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L86
            goto Ld1
        L29:
            java.lang.String r0 = "600"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L92
            goto Ld1
        L33:
            java.lang.String r0 = "500"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L9e
            goto Ld1
        L3d:
            java.lang.String r0 = "400"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto Laa
            goto Ld1
        L47:
            java.lang.String r0 = "300"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto Lb6
            goto Ld1
        L51:
            java.lang.String r0 = "200"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto Lc2
            goto Ld1
        L5b:
            java.lang.String r0 = "100"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto Lce
            goto Ld1
        L65:
            java.lang.String r0 = "font__size__900"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L6e
            goto Ld1
        L6e:
            int r1 = com.expediagroup.egds.tokens.C18515R.dimen.font__line_height__900
            return r1
        L71:
            java.lang.String r0 = "font__size__800"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L7a
            goto Ld1
        L7a:
            int r1 = com.expediagroup.egds.tokens.C18515R.dimen.font__line_height__800
            return r1
        L7d:
            java.lang.String r0 = "font__size__700"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L86
            goto Ld1
        L86:
            int r1 = com.expediagroup.egds.tokens.C18515R.dimen.font__line_height__700
            return r1
        L89:
            java.lang.String r0 = "font__size__600"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L92
            goto Ld1
        L92:
            int r1 = com.expediagroup.egds.tokens.C18515R.dimen.font__line_height__600
            return r1
        L95:
            java.lang.String r0 = "font__size__500"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L9e
            goto Ld1
        L9e:
            int r1 = com.expediagroup.egds.tokens.C18515R.dimen.font__line_height__500
            return r1
        La1:
            java.lang.String r0 = "font__size__400"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto Laa
            goto Ld1
        Laa:
            int r1 = com.expediagroup.egds.tokens.C18515R.dimen.font__line_height__400
            return r1
        Lad:
            java.lang.String r0 = "font__size__300"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto Lb6
            goto Ld1
        Lb6:
            int r1 = com.expediagroup.egds.tokens.C18515R.dimen.font__line_height__300
            return r1
        Lb9:
            java.lang.String r0 = "font__size__200"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto Lc2
            goto Ld1
        Lc2:
            int r1 = com.expediagroup.egds.tokens.C18515R.dimen.font__line_height__200
            return r1
        Lc5:
            java.lang.String r0 = "font__size__100"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto Lce
            goto Ld1
        Lce:
            int r1 = com.expediagroup.egds.tokens.C18515R.dimen.font__line_height__100
            return r1
        Ld1:
            int r1 = com.expediagroup.egds.tokens.C18515R.dimen.font__line_height__300
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: kf2.C40411z.m121364n0(java.lang.String):int");
    }

    /* renamed from: o0 */
    public static final EnumC68197v m121366o0(tn3 tn3Var) {
        int i14 = tn3Var == null ? -1 : e.f157231b[tn3Var.ordinal()];
        return i14 != 1 ? i14 != 2 ? i14 != 3 ? EnumC68197v.f272867d : EnumC68197v.f272867d : EnumC68197v.f272870g : EnumC68197v.f272868e;
    }

    /* renamed from: y */
    public static final void m121376y(Modifier modifier, @NotNull final AboutTheHostQuery.AboutTheHost data, @NotNull final Function1<? super InterfaceC40369a, Unit> externalAction, @NotNull final Function2<? super InterfaceC3048a, ? super Integer, Unit> contactHostCTA, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        final Modifier modifier3;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(externalAction, "externalAction");
        Intrinsics.checkNotNullParameter(contactHostCTA, "contactHostCTA");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1642747784);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(data) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(externalAction) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(contactHostCTA) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            Modifier modifier4 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(1642747784, i16, -1, "com.eg.shareduicomponents.lodging.propertydetails.aboutthehost.AboutTheHost (AboutTheHost.kt:118)");
            }
            boolean zM109007d = C36490a.m109007d((AbstractC74583o) interfaceC3048aMo12172C.mo12231e(C66903q.m209714M()));
            List<AboutTheHostQuery.HostContent> listM197086a = data.m197086a();
            AboutTheHostQuery.ShoppingJoinListContainer shoppingJoinListContainer = data.getShoppingJoinListContainer();
            m121323M(listM197086a, shoppingJoinListContainer != null ? shoppingJoinListContainer.getShoppingProductJoinListContainer() : null, interfaceC3048aMo12172C, 0);
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(modifier4, 0.0f, 1, null), "about the host summary section");
            C2008g c2008g = C2008g.f10113a;
            C2008g.m mVarM7427h = c2008g.m7427h();
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion.m12808k(), interfaceC3048aMo12172C, 0);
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
            if (zM109007d) {
                interfaceC3048aMo12172C.mo12271u(-2078743133);
                C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48144E5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-2078663029);
                C18452r.m46347a(C3519q2.m15206a(C1998d1.m7350m(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, C18518c.f60317a.m48144E5(interfaceC3048aMo12172C, C18518c.f60318b), 1, null), "about the host summary top divider"), interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            }
            m121354i0(data.getHostSummary().getAboutTheHostSummary().getHeader(), interfaceC3048aMo12172C, 0);
            Modifier.Companion companion3 = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i18 = C18518c.f60318b;
            C2049t1.m7612a(C2043r1.m7574i(companion3, c18518c.m48128C5(interfaceC3048aMo12172C, i18)), interfaceC3048aMo12172C, 0);
            m121321K(data, interfaceC3048aMo12172C, (i16 >> 3) & 14);
            List<AboutTheHostSummary.PrimaryHostFeaturedInfo> listM219901i = data.getHostSummary().getAboutTheHostSummary().m219901i();
            if (listM219901i == null || listM219901i.isEmpty()) {
                listM219901i = null;
            }
            interfaceC3048aMo12172C.mo12271u(1179888971);
            if (listM219901i != null) {
                C2049t1.m7612a(C2043r1.m7574i(companion3, c18518c.m48144E5(interfaceC3048aMo12172C, i18)), interfaceC3048aMo12172C, 0);
                m121358k0(listM219901i, interfaceC3048aMo12172C, 0);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            List<AboutTheHostSummary.HostFeaturedInfo> listM219898f = data.getHostSummary().getAboutTheHostSummary().m219898f();
            if (listM219898f == null || listM219898f.isEmpty()) {
                listM219898f = null;
            }
            interfaceC3048aMo12172C.mo12271u(1179895556);
            if (listM219898f != null) {
                C2049t1.m7612a(C2043r1.m7574i(companion3, c18518c.m48144E5(interfaceC3048aMo12172C, i18)), interfaceC3048aMo12172C, 0);
                m121336Z(listM219898f, interfaceC3048aMo12172C, 0);
                Unit unit2 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            C2049t1.m7612a(C2043r1.m7574i(companion3, c18518c.m48168H5(interfaceC3048aMo12172C, i18)), interfaceC3048aMo12172C, 0);
            Modifier modifierM7573h = C2043r1.m7573h(companion3, 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7421b(), companion.m12809l(), interfaceC3048aMo12172C, 6);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
            Function0<InterfaceC3377c> function0M14357a2 = companion2.m14357a();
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
            Modifier modifier5 = modifier4;
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion2.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            contactHostCTA.invoke(interfaceC3048aMo12172C, Integer.valueOf((i16 >> 9) & 14));
            interfaceC3048aMo12172C.mo12244l();
            AboutTheHostSummary.FraudMessage fraudMessage = data.getHostSummary().getAboutTheHostSummary().getFraudMessage();
            EgdsStandardMessagingCard egdsStandardMessagingCard = fraudMessage != null ? fraudMessage.getEgdsStandardMessagingCard() : null;
            interfaceC3048aMo12172C.mo12271u(1179910926);
            if (egdsStandardMessagingCard != null) {
                C2049t1.m7612a(C2043r1.m7574i(companion3, c18518c.m48128C5(interfaceC3048aMo12172C, i18)), interfaceC3048aMo12172C, 0);
                Modifier modifierM7352o = C1998d1.m7352o(companion3, 0.0f, c18518c.m48152F5(interfaceC3048aMo12172C, i18), 0.0f, 0.0f, 13, null);
                interfaceC3048aMo12172C.mo12271u(2135550415);
                boolean z14 = (i16 & 896) == 256;
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: kf2.m
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C40411z.m121312B(externalAction, (InterfaceC40369a.OpenLink) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C40376d0.m121272d(egdsStandardMessagingCard, modifierM7352o, (Function1) objMo12199O, interfaceC3048aMo12172C, 0, 0);
                Unit unit3 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            m121314D(zM109007d, interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier3 = modifier5;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: kf2.r
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C40411z.m121313C(modifier3, data, externalAction, contactHostCTA, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: z */
    public static final void m121377z(Modifier modifier, @NotNull final AbstractC76863d<AboutTheHostQuery.Data> result, @NotNull final Function1<? super InterfaceC40369a, Unit> externalAction, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Modifier modifier2;
        Function2<? super InterfaceC3048a, ? super Integer, Unit> function22;
        final Modifier modifier3;
        final Function2<? super InterfaceC3048a, ? super Integer, Unit> function23;
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(externalAction, "externalAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1434325589);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(result) : interfaceC3048aMo12172C.mo12203Q(result) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(externalAction) ? 256 : 128;
        }
        int i18 = i15 & 8;
        if (i18 != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function2) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier;
            function23 = function2;
        } else {
            Modifier modifier4 = i17 != 0 ? Modifier.INSTANCE : modifier;
            Function2<? super InterfaceC3048a, ? super Integer, Unit> function2M121297a = i18 != 0 ? C40392l0.f157141a.m121297a() : function2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(1434325589, i16, -1, "com.eg.shareduicomponents.lodging.propertydetails.aboutthehost.AboutTheHost (AboutTheHost.kt:95)");
            }
            if (result instanceof AbstractC76863d.Success) {
                AboutTheHostQuery.AboutTheHost aboutTheHost = ((AboutTheHostQuery.Data) ((AbstractC76863d.Success) result).mo240752a()).getAboutTheHost();
                if (aboutTheHost == null) {
                    modifier2 = modifier4;
                    function22 = function2M121297a;
                } else {
                    int i19 = i16 & 8078;
                    function22 = function2M121297a;
                    modifier2 = modifier4;
                    m121376y(modifier2, aboutTheHost, externalAction, function22, interfaceC3048aMo12172C, i19, 0);
                }
            } else {
                modifier2 = modifier4;
                function22 = function2M121297a;
                if (!(result instanceof AbstractC76863d.Error) && !(result instanceof AbstractC76863d.Loading)) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier3 = modifier2;
            function23 = function22;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: kf2.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C40411z.m121311A(modifier3, result, externalAction, function23, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}

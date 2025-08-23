package kj1;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3343t0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.tokens.C18518c;
import du3.C23268a;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import ke.UiPrimaryButton;
import kotlin.C53423d0;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import my2.C53387s;
import my2.EnumC53389u;
import org.jetbrains.annotations.NotNull;
import p378kc.AffiliatesAccountDashboardNavigatorSuccessResponse;
import p378kc.AffiliatesButton;
import p378kc.AffiliatesButtonAction;
import p378kc.AffiliatesCoachMark;
import p378kc.AffiliatesInteractionAnalyticEvent;
import p378kc.AffiliatesMessagingCard;
import p378kc.AffiliatesNavigateAction;
import rz2.C66903q;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uk1.C75879b;
import xv3.C84086k;
import xv3.C84107p0;
import xv3.C84143y0;
import xv3.InterfaceC84103o0;

/* compiled from: AffiliateAccountDashboardNavigator.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\u001a5\u0010\t\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\t\u0010\n\u001a3\u0010\u0010\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00070\rH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a!\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u001f\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lkc/j4;", "affiliatesCoachMark", "", "isShowCoachMark", "Lkotlin/Function0;", "", "onLetsGo", "j", "(Landroidx/compose/ui/Modifier;Lkc/j4;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Lkc/i1;", "data", "Lkotlin/Function1;", "Lkc/xi$a;", "onAction", "g", "(Lkc/i1;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Landroid/content/Context;", "context", "isMaxCount", "q", "(Landroid/content/Context;Z)V", "", "o", "(Landroid/content/Context;)I", "count", "p", "(Landroid/content/Context;I)V", "affiliate_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: kj1.i0 */
/* loaded from: classes18.dex */
public final class C40572i0 {

    /* compiled from: AffiliateAccountDashboardNavigator.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.affiliate.account.AffiliateAccountDashboardNavigatorKt$AffiliateAccountDashboardNavigatorCoachMark$2$1$1", m123675f = "AffiliateAccountDashboardNavigator.kt", m123676l = {76}, m123677m = "invokeSuspend")
    /* renamed from: kj1.i0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f157909d;

        /* renamed from: e */
        public final /* synthetic */ long f157910e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f157911f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(long j14, InterfaceC53449i1<Boolean> interfaceC53449i1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f157910e = j14;
            this.f157911f = interfaceC53449i1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f157910e, this.f157911f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f157909d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                long jM123970h = C41123b.m123970h(this.f157910e, 1000L);
                this.f157909d = 1;
                if (C84143y0.m264760b(jM123970h, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            this.f157911f.setValue(Boxing.m123669a(false));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: Effects.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"kj1/i0$b", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: kj1.i0$b */
    public static final class b implements InterfaceC53418c0 {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC84103o0 f157912a;

        public b(InterfaceC84103o0 interfaceC84103o0) {
            this.f157912a = interfaceC84103o0;
        }

        @Override // kotlin.InterfaceC53418c0
        public void dispose() {
            C84107p0.m264717d(this.f157912a, null, 1, null);
        }
    }

    /* renamed from: g */
    public static final void m121819g(@NotNull final AffiliatesAccountDashboardNavigatorSuccessResponse data, @NotNull final Modifier modifier, @NotNull final Function1<? super AffiliatesMessagingCard.Action, Unit> onAction, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(480806952);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onAction) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(480806952, i15, -1, "com.eg.shareduicomponents.affiliate.account.AffiliateAccountDashboardNavigator (AffiliateAccountDashboardNavigator.kt:109)");
            }
            final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            final Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            AffiliatesMessagingCard affiliatesMessagingCard = data.getAffiliatesAccountNavigation().getAffiliatesMessagingCard();
            interfaceC3048aMo12172C.mo12271u(-1827045902);
            boolean zMo12203Q = ((i15 & 896) == 256) | interfaceC3048aMo12172C.mo12203Q(context) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: kj1.c0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C40572i0.m121820h(onAction, context, interfaceC74590vM234673a, (AffiliatesMessagingCard.Action) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C40592z.m121851N(affiliatesMessagingCard, (Function1) objMo12199O, new AbstractC52073a.d(EnumC52076d.f208148e, EnumC52075c.f208135f, 0, null, 12, null), C3519q2.m15206a(modifier, "accountDashboardMessagingCard"), interfaceC3048aMo12172C, AbstractC52073a.d.f208128f << 6, 0);
            Iterator<T> it = data.m117912c().iterator();
            while (it.hasNext()) {
                C75879b.m237778a1(interfaceC74590vM234673a, ((AffiliatesAccountDashboardNavigatorSuccessResponse.ImpressionAnalytic) it.next()).getAffiliatesAnalyticEvent(), "Affiliate Partners");
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: kj1.d0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C40572i0.m121821i(data, modifier, onAction, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m121820h(Function1 function1, Context context, InterfaceC74590v interfaceC74590v, AffiliatesMessagingCard.Action it) {
        List<AffiliatesNavigateAction.Analytic> listM117574a;
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(it);
        m121829q(context, true);
        AffiliatesNavigateAction affiliatesNavigateAction = it.getAffiliatesNavigateAction();
        if (affiliatesNavigateAction != null && (listM117574a = affiliatesNavigateAction.m117574a()) != null) {
            Iterator<T> it4 = listM117574a.iterator();
            while (it4.hasNext()) {
                AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent = ((AffiliatesNavigateAction.Analytic) it4.next()).getAffiliatesInteractionAnalyticEvent();
                if (affiliatesInteractionAnalyticEvent != null) {
                    C75879b.m237786c1(interfaceC74590v, affiliatesInteractionAnalyticEvent, "Affiliate Partners");
                }
            }
        }
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m121821i(AffiliatesAccountDashboardNavigatorSuccessResponse affiliatesAccountDashboardNavigatorSuccessResponse, Modifier modifier, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m121819g(affiliatesAccountDashboardNavigatorSuccessResponse, modifier, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final void m121822j(@NotNull final Modifier modifier, @NotNull final AffiliatesCoachMark affiliatesCoachMark, final boolean z14, @NotNull final Function0<Unit> onLetsGo, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final InterfaceC84103o0 interfaceC84103o0;
        final InterfaceC53449i1 interfaceC53449i1;
        CancellationException cancellationException;
        InterfaceC3048a interfaceC3048a2;
        int i16;
        Object obj;
        UiPrimaryButton uiPrimaryButton;
        AffiliatesButton affiliatesButton;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(affiliatesCoachMark, "affiliatesCoachMark");
        Intrinsics.checkNotNullParameter(onLetsGo, "onLetsGo");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2020129201);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(affiliatesCoachMark) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onLetsGo) ? 2048 : 1024;
        }
        int i17 = i15;
        if ((i17 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2020129201, i17, -1, "com.eg.shareduicomponents.affiliate.account.AffiliateAccountDashboardNavigatorCoachMark (AffiliateAccountDashboardNavigator.kt:44)");
            }
            final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            final Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            interfaceC3048aMo12172C.mo12271u(407427353);
            boolean z15 = (i17 & 896) == 256;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.valueOf(m121827o(context) < 3 && z14), null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                C53498u c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                interfaceC3048aMo12172C.mo12187I(c53498u);
                objMo12199O2 = c53498u;
            }
            InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O2).getCoroutineScope();
            AffiliatesCoachMark.DismissButton dismissButton = affiliatesCoachMark.getDismissButton();
            AffiliatesButton.Button button = (dismissButton == null || (affiliatesButton = dismissButton.getAffiliatesButton()) == null) ? null : affiliatesButton.getButton();
            String primary = (button == null || (uiPrimaryButton = button.getUiPrimaryButton()) == null) ? null : uiPrimaryButton.getPrimary();
            final long autoDismissAfterSecs = affiliatesCoachMark.getAutoDismissAfterSecs() * 1000;
            StringBuilder sb4 = new StringBuilder();
            Iterator<T> it = affiliatesCoachMark.m118105d().iterator();
            while (it.hasNext()) {
                Iterator<T> it4 = ((AffiliatesCoachMark.Instruction) it.next()).getOnAffiliatesSpannableText().m118112a().iterator();
                while (it4.hasNext()) {
                    sb4.append(((AffiliatesCoachMark.InlineContent) it4.next()).getOnAffiliatesSpannableTextItem().getText());
                }
            }
            interfaceC3048aMo12172C.mo12271u(407452246);
            if (((Boolean) interfaceC53449i12.getValue()).booleanValue()) {
                m121830r(context, false, 2, null);
                EnumC53389u enumC53389u = EnumC53389u.f214027f;
                String string = sb4.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                String heading = affiliatesCoachMark.getHeading();
                C18518c c18518c = C18518c.f60317a;
                int i18 = C18518c.f60318b;
                interfaceC84103o0 = coroutineScope;
                i16 = 1;
                Modifier modifierM7559C = C2043r1.m7559C(C1998d1.m7352o(modifier, 0.0f, 0.0f, 0.0f, c18518c.m48143E4(interfaceC3048aMo12172C, i18), 7, null), 0.0f, c18518c.m48255S4(interfaceC3048aMo12172C, i18), 1, null);
                interfaceC3048aMo12172C.mo12271u(407464740);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC84103o0) | interfaceC3048aMo12172C.mo12286z(autoDismissAfterSecs) | interfaceC3048aMo12172C.mo12268t(interfaceC53449i12);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O3 = new Function1() { // from class: kj1.e0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return C40572i0.m121825m(interfaceC84103o0, autoDismissAfterSecs, interfaceC53449i12, (InterfaceC3348w) obj2);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                Modifier modifierM14150a = C3343t0.m14150a(modifierM7559C, (Function1) objMo12199O3);
                interfaceC3048aMo12172C.mo12271u(407473774);
                boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(context) | ((i17 & 7168) == 2048) | interfaceC3048aMo12172C.mo12268t(interfaceC53449i12) | interfaceC3048aMo12172C.mo12203Q(affiliatesCoachMark) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a);
                Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q2 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                    interfaceC53449i1 = interfaceC53449i12;
                    obj = new Function0() { // from class: kj1.f0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C40572i0.m121826n(onLetsGo, context, interfaceC53449i1, affiliatesCoachMark, interfaceC74590vM234673a);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(obj);
                } else {
                    obj = objMo12199O4;
                    interfaceC53449i1 = interfaceC53449i12;
                }
                Function0 function0 = (Function0) obj;
                interfaceC3048aMo12172C.mo12262r();
                cancellationException = null;
                C53387s.m167290h(string, heading, modifierM14150a, primary, enumC53389u, function0, interfaceC3048aMo12172C, 24576, 0);
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                interfaceC84103o0 = coroutineScope;
                interfaceC53449i1 = interfaceC53449i12;
                cancellationException = null;
                interfaceC3048a2 = interfaceC3048aMo12172C;
                i16 = 1;
            }
            interfaceC3048a2.mo12262r();
            if (!((Boolean) interfaceC53449i1.getValue()).booleanValue()) {
                C84107p0.m264717d(interfaceC84103o0, cancellationException, i16, cancellationException);
            }
            Unit unit = Unit.f159932a;
            interfaceC3048a2.mo12271u(407500683);
            boolean zMo12203Q3 = interfaceC3048a2.mo12203Q(interfaceC84103o0);
            Object objMo12199O5 = interfaceC3048a2.mo12199O();
            if (zMo12203Q3 || objMo12199O5 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O5 = new Function1() { // from class: kj1.g0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return C40572i0.m121823k(interfaceC84103o0, (C53423d0) obj2);
                    }
                };
                interfaceC3048a2.mo12187I(objMo12199O5);
            }
            interfaceC3048a2.mo12262r();
            C90423g0.m167423c(unit, (Function1) objMo12199O5, interfaceC3048a2, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: kj1.h0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C40572i0.m121824l(modifier, affiliatesCoachMark, z14, onLetsGo, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final InterfaceC53418c0 m121823k(InterfaceC84103o0 interfaceC84103o0, C53423d0 DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        return new b(interfaceC84103o0);
    }

    /* renamed from: l */
    public static final Unit m121824l(Modifier modifier, AffiliatesCoachMark affiliatesCoachMark, boolean z14, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m121822j(modifier, affiliatesCoachMark, z14, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m121825m(InterfaceC84103o0 interfaceC84103o0, long j14, InterfaceC53449i1 interfaceC53449i1, InterfaceC3348w it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C84086k.m264625d(interfaceC84103o0, null, null, new a(j14, interfaceC53449i1, null), 3, null);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m121826n(Function0 function0, Context context, InterfaceC53449i1 interfaceC53449i1, AffiliatesCoachMark affiliatesCoachMark, InterfaceC74590v interfaceC74590v) {
        AffiliatesButtonAction affiliatesButtonAction;
        AffiliatesNavigateAction affiliatesNavigateAction;
        AffiliatesButton affiliatesButton;
        function0.invoke();
        m121829q(context, true);
        interfaceC53449i1.setValue(Boolean.FALSE);
        AffiliatesCoachMark.DismissButton dismissButton = affiliatesCoachMark.getDismissButton();
        AffiliatesButton.Action action = (dismissButton == null || (affiliatesButton = dismissButton.getAffiliatesButton()) == null) ? null : affiliatesButton.getAction();
        if (action != null && (affiliatesButtonAction = action.getAffiliatesButtonAction()) != null && (affiliatesNavigateAction = affiliatesButtonAction.getAffiliatesNavigateAction()) != null) {
            Iterator<T> it = affiliatesNavigateAction.m117574a().iterator();
            while (it.hasNext()) {
                AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent = ((AffiliatesNavigateAction.Analytic) it.next()).getAffiliatesInteractionAnalyticEvent();
                if (affiliatesInteractionAnalyticEvent != null) {
                    C75879b.m237750R0(interfaceC74590v, affiliatesInteractionAnalyticEvent, "Affiliate Partners");
                }
            }
        }
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final int m121827o(Context context) {
        return context.getSharedPreferences("affiliates_shared_pref", 0).getInt("affiliate_account_coach_mark_count", 0);
    }

    /* renamed from: p */
    public static final void m121828p(Context context, int i14) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("affiliates_shared_pref", 0).edit();
        editorEdit.putInt("affiliate_account_coach_mark_count", i14);
        editorEdit.apply();
    }

    /* renamed from: q */
    public static final void m121829q(@NotNull Context context, boolean z14) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (z14) {
            m121828p(context, 3);
        } else {
            m121828p(context, m121827o(context) + 1);
        }
    }

    /* renamed from: r */
    public static /* synthetic */ void m121830r(Context context, boolean z14, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            z14 = false;
        }
        m121829q(context, z14);
    }
}

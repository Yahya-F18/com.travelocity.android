package kotlin;

import a03.InterfaceC0078e;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2039q;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.cars.utils.ReqResponseLog;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18422e0;
import com.expediagroup.egds.components.core.composables.C18432h;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.components.core.composables.EGDSTypographyAttributes;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import du3.C23268a;
import hq1.C32718a;
import io.ably.lib.transport.Defaults;
import java.util.Iterator;
import java.util.List;
import ke.Image;
import ke.UiBanner;
import ke.UiPrimaryButton;
import kotlin.C36723b4;
import kotlin.C36893q0;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C90423g0;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.AffiliatesClientContextInput;
import md0.ContextInput;
import md0.EnumC46996bm;
import md3.AbstractC52073a;
import md3.AbstractC52077e;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p317ic.ConfirmAffiliateAccountLinkMutation;
import p378kc.AffiliatesConfirmAccountLinkFailureResponse;
import p378kc.AffiliatesConfirmAccountLinkSuccessResponse;
import p378kc.AffiliatesNavigateAction;
import p662v4.C77246a;
import qc3.AbstractC62206h;
import qc3.EnumC62201c;
import rz2.C66903q;
import sb3.AbstractC68185j;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uk1.C75879b;
import wb3.EnumC79141d;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;
import xv3.InterfaceC84103o0;

/* compiled from: AffiliateAccountOnBoarding.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a+\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001aH\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\t2!\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00060\u000bH\u0001¢\u0006\u0004\b\u0011\u0010\u0012\u001aH\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042!\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00060\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\tH\u0001¢\u0006\u0004\b\u0013\u0010\u0014\u001aB\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00152!\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00060\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001a'\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u00192\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\tH\u0007¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0019\u0010\u001f\u001a\u00020\u00062\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0007¢\u0006\u0004\b\u001f\u0010 \u001a\u0017\u0010\"\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\fH\u0007¢\u0006\u0004\b\"\u0010#¨\u0006$"}, m122960d2 = {"Lmd0/s7;", "clientContext", "Lmd0/u40;", "context", "Ljj1/b4;", "viewModel", "", "r", "(Lmd0/s7;Lmd0/u40;Ljj1/b4;Landroidx/compose/runtime/a;II)V", "Lkotlin/Function0;", "onDismiss", "Lkotlin/Function1;", "Ljj1/y0;", "Lkotlin/ParameterName;", "name", ReqResponseLog.KEY_RESPONSE, "onFailure", "x", "(Ljj1/b4;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", Defaults.ABLY_VERSION_PARAM, "(Ljj1/b4;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Lkc/f7;", "fragment", "t", "(Lkc/f7;Lkotlin/jvm/functions/Function1;Ljj1/b4;Landroidx/compose/runtime/a;I)V", "Lkc/j7;", "data", "m", "(Lkc/j7;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Lkc/j7$e;", "toolboxPreviewImage", "z", "(Lkc/j7$e;Landroidx/compose/runtime/a;I)V", "confirmAccountLinkFailureResponse", "k", "(Ljj1/y0;Landroidx/compose/runtime/a;I)V", "affiliate_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: jj1.q0 */
/* loaded from: classes18.dex */
public final class C36893q0 {

    /* compiled from: AffiliateAccountOnBoarding.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: jj1.q0$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AffiliatesConfirmAccountLinkSuccessResponse f141710d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f141711e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f141712f;

        /* compiled from: AffiliateAccountOnBoarding.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.affiliate.AffiliateAccountOnBoardingKt$AffiliateConfirmAccountOnboarding$4$1$1", m123675f = "AffiliateAccountOnBoarding.kt", m123676l = {}, m123677m = "invokeSuspend")
        @SourceDebugExtension
        /* renamed from: jj1.q0$a$a, reason: collision with other inner class name */
        public static final class C89841a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f141713d;

            /* renamed from: e */
            public final /* synthetic */ AffiliatesConfirmAccountLinkSuccessResponse f141714e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC74590v f141715f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C89841a(AffiliatesConfirmAccountLinkSuccessResponse affiliatesConfirmAccountLinkSuccessResponse, InterfaceC74590v interfaceC74590v, Continuation<? super C89841a> continuation) {
                super(2, continuation);
                this.f141714e = affiliatesConfirmAccountLinkSuccessResponse;
                this.f141715f = interfaceC74590v;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C89841a(this.f141714e, this.f141715f, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.f141713d != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                List<AffiliatesConfirmAccountLinkSuccessResponse.ImpressionAnalytic> listM118122e = this.f141714e.m118122e();
                InterfaceC74590v interfaceC74590v = this.f141715f;
                Iterator<T> it = listM118122e.iterator();
                while (it.hasNext()) {
                    C75879b.m237806h1(interfaceC74590v, ((AffiliatesConfirmAccountLinkSuccessResponse.ImpressionAnalytic) it.next()).getAffiliatesImpressionAnalyticEvent(), "Account Linking Panel");
                }
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((C89841a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        public a(AffiliatesConfirmAccountLinkSuccessResponse affiliatesConfirmAccountLinkSuccessResponse, InterfaceC74590v interfaceC74590v, Function0<Unit> function0) {
            this.f141710d = affiliatesConfirmAccountLinkSuccessResponse;
            this.f141711e = interfaceC74590v;
            this.f141712f = function0;
        }

        /* renamed from: h */
        public static final Unit m110403h(Function0 function0, AffiliatesConfirmAccountLinkSuccessResponse.GoToAccountButton goToAccountButton, InterfaceC74590v interfaceC74590v) {
            function0.invoke();
            AffiliatesNavigateAction affiliatesNavigateAction = goToAccountButton.getAffiliatesButton().getAction().getAffiliatesButtonAction().getAffiliatesNavigateAction();
            if (affiliatesNavigateAction != null) {
                C75879b.m237774Z0(interfaceC74590v, affiliatesNavigateAction, "Account Linking Panel");
            }
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m110404g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-240757118, i14, -1, "com.eg.shareduicomponents.affiliate.AffiliateConfirmAccountOnboarding.<anonymous> (AffiliateAccountOnBoarding.kt:174)");
            }
            List<AffiliatesConfirmAccountLinkSuccessResponse.ImpressionAnalytic> listM118122e = this.f141710d.m118122e();
            interfaceC3048a.mo12271u(1835071138);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f141710d) | interfaceC3048a.mo12203Q(this.f141711e);
            AffiliatesConfirmAccountLinkSuccessResponse affiliatesConfirmAccountLinkSuccessResponse = this.f141710d;
            InterfaceC74590v interfaceC74590v = this.f141711e;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new C89841a(affiliatesConfirmAccountLinkSuccessResponse, interfaceC74590v, null);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C90423g0.m167427g(listM118122e, (Function2) objMo12199O, interfaceC3048a, 0);
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7571f = C2043r1.m7571f(companion, 0.0f, 1, null);
            C2008g c2008g = C2008g.f10113a;
            C2008g.m mVarM7427h = c2008g.m7427h();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3070c.b bVarM12804g = companion2.m12804g();
            AffiliatesConfirmAccountLinkSuccessResponse affiliatesConfirmAccountLinkSuccessResponse2 = this.f141710d;
            final Function0<Unit> function0 = this.f141712f;
            final InterfaceC74590v interfaceC74590v2 = this.f141711e;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, bVarM12804g, interfaceC3048a, 54);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7571f);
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
            Modifier modifierM7546b = InterfaceC2039q.m7546b(c2044s, C2043r1.m7571f(companion, 0.0f, 1, null), 0.6f, false, 2, null);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12802e(), false);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, modifierM7546b);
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2024l c2024l = C2024l.f10204a;
            Modifier modifierM7571f2 = C2043r1.m7571f(companion, 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), companion2.m12804g(), interfaceC3048a, 54);
            int iM167445a3 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048a, modifierM7571f2);
            Function0<InterfaceC3377c> function0M14357a3 = companion3.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a3);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7539a2, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion3.m14358b();
            if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
            }
            C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion3.m14362f());
            C36771f4.f141304a.m110178i().setValue(affiliatesConfirmAccountLinkSuccessResponse2.getAffiliatesState().getAffiliatesState().getToken());
            Unit unit = Unit.f159932a;
            C18400a1.m45685a(C3519q2.m15206a(C2043r1.m7563G(companion, companion2.m12802e(), false, 2, null), "headingTag"), new EGDSTypographyAttributes(affiliatesConfirmAccountLinkSuccessResponse2.getHeading(), null, false, null, null, 0, 62, null), AbstractC52077e.f.f208203b, interfaceC3048a, (AbstractC52077e.f.f208212k << 6) | (EGDSTypographyAttributes.f58720g << 3) | 6, 0);
            String message = affiliatesConfirmAccountLinkSuccessResponse2.getMessage();
            EnumC52076d enumC52076d = EnumC52076d.f208148e;
            C33519j.Companion companion4 = C33519j.INSTANCE;
            AbstractC52073a.d dVar = new AbstractC52073a.d(enumC52076d, null, companion4.m99525a(), null, 10, null);
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(companion, 0.0f, c18518c.m48120B5(interfaceC3048a, i15), 0.0f, 0.0f, 13, null), "messageTag");
            int i16 = AbstractC52073a.d.f208128f;
            C18465v0.m46468a(message, dVar, modifierM15206a, 0, 0, null, interfaceC3048a, i16 << 3, 56);
            C36893q0.m110401z(affiliatesConfirmAccountLinkSuccessResponse2.getToolboxPreviewImage(), interfaceC3048a, 0);
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12244l();
            Modifier modifierM7546b2 = InterfaceC2039q.m7546b(c2044s, C2043r1.m7571f(companion, 0.0f, 1, null), 0.4f, false, 2, null);
            InterfaceC3321k0 interfaceC3321k0M7207h2 = BoxKt.m7207h(companion2.m12802e(), false);
            int iM167445a4 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i4 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f4 = C3093f.m12883f(interfaceC3048a, modifierM7546b2);
            Function0<InterfaceC3377c> function0M14357a4 = companion3.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a4);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a4 = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC3321k0M7207h2, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC53486rMo12239i4, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b4 = companion3.m14358b();
            if (interfaceC3048aM167455a4.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a4.mo12199O(), Integer.valueOf(iM167445a4))) {
                interfaceC3048aM167455a4.mo12187I(Integer.valueOf(iM167445a4));
                interfaceC3048aM167455a4.mo12235g(Integer.valueOf(iM167445a4), function2M14358b4);
            }
            C53451i3.m167457c(interfaceC3048aM167455a4, modifierM12883f4, companion3.m14362f());
            Modifier modifierM7571f3 = C2043r1.m7571f(companion, 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7539a3 = C2036p.m7539a(c2008g.m7420a(), companion2.m12804g(), interfaceC3048a, 54);
            int iM167445a5 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i5 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f5 = C3093f.m12883f(interfaceC3048a, modifierM7571f3);
            Function0<InterfaceC3377c> function0M14357a5 = companion3.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a5);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a5 = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a5, interfaceC3321k0M7539a3, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a5, interfaceC53486rMo12239i5, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b5 = companion3.m14358b();
            if (interfaceC3048aM167455a5.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a5.mo12199O(), Integer.valueOf(iM167445a5))) {
                interfaceC3048aM167455a5.mo12187I(Integer.valueOf(iM167445a5));
                interfaceC3048aM167455a5.mo12235g(Integer.valueOf(iM167445a5), function2M14358b5);
            }
            C53451i3.m167457c(interfaceC3048aM167455a5, modifierM12883f5, companion3.m14362f());
            C18465v0.m46468a(affiliatesConfirmAccountLinkSuccessResponse2.getToolboxInstruction(), new AbstractC52073a.d(enumC52076d, null, companion4.m99525a(), null, 10, null), C3519q2.m15206a(C1998d1.m7352o(companion, 0.0f, c18518c.m48509y5(interfaceC3048a, i15), 0.0f, 0.0f, 13, null), "toolBoxInstructionTag"), 0, 0, null, interfaceC3048a, i16 << 3, 56);
            interfaceC3048a.mo12271u(1129792936);
            final AffiliatesConfirmAccountLinkSuccessResponse.GoToAccountButton goToAccountButton = affiliatesConfirmAccountLinkSuccessResponse2.getGoToAccountButton();
            AbstractC82441k.Primary primary = new AbstractC82441k.Primary(EnumC82438h.f340254h);
            UiPrimaryButton uiPrimaryButton = goToAccountButton.getAffiliatesButton().getButton().getUiPrimaryButton();
            EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(primary, null, uiPrimaryButton != null ? uiPrimaryButton.getPrimary() : null, false, false, false, null, 122, null);
            Modifier modifierM15206a2 = C3519q2.m15206a(C1998d1.m7352o(C2043r1.m7573h(companion, 0.0f, 1, null), 0.0f, c18518c.m48136D5(interfaceC3048a, i15), 0.0f, 0.0f, 13, null), "gotoAccountButtonTag");
            interfaceC3048a.mo12271u(-1566446074);
            boolean zMo12268t = interfaceC3048a.mo12268t(function0) | interfaceC3048a.mo12203Q(goToAccountButton) | interfaceC3048a.mo12203Q(interfaceC74590v2);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: jj1.p0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C36893q0.a.m110403h(function0, goToAccountButton, interfaceC74590v2);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O2, modifierM15206a2, null, interfaceC3048a, 0, 8);
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m110404g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: AffiliateAccountOnBoarding.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.affiliate.AffiliateAccountOnBoardingKt$ConfirmAffiliateLinkAccountMutation$1$1", m123675f = "AffiliateAccountOnBoarding.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: jj1.q0$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f141716d;

        /* renamed from: e */
        public final /* synthetic */ C36723b4 f141717e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC0078e<ConfirmAffiliateAccountLinkMutation.Data> f141718f;

        /* renamed from: g */
        public final /* synthetic */ ContextInput f141719g;

        /* renamed from: h */
        public final /* synthetic */ AffiliatesClientContextInput f141720h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C36723b4 c36723b4, InterfaceC0078e<ConfirmAffiliateAccountLinkMutation.Data> interfaceC0078e, ContextInput contextInput, AffiliatesClientContextInput affiliatesClientContextInput, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f141717e = c36723b4;
            this.f141718f = interfaceC0078e;
            this.f141719g = contextInput;
            this.f141720h = affiliatesClientContextInput;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f141717e, this.f141718f, this.f141719g, this.f141720h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f141716d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f141717e.m109782Y3(this.f141718f, new ConfirmAffiliateAccountLinkMutation(this.f141719g, this.f141720h));
            this.f141717e.m109807w3();
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: A */
    public static final Unit m110375A(AffiliatesConfirmAccountLinkSuccessResponse.ToolboxPreviewImage toolboxPreviewImage, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m110401z(toolboxPreviewImage, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final void m110386k(@NotNull final AffiliateConfirmAccountFailureResponse confirmAccountLinkFailureResponse, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(confirmAccountLinkFailureResponse, "confirmAccountLinkFailureResponse");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1069095581);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(confirmAccountLinkFailureResponse) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1069095581, i15, -1, "com.eg.shareduicomponents.affiliate.AffiliateAccountConnectError (AffiliateAccountOnBoarding.kt:293)");
            }
            AffiliatesConfirmAccountLinkFailureResponse.Banner banner = confirmAccountLinkFailureResponse.getBanner();
            UiBanner uiBanner = banner != null ? banner.getUiBanner() : null;
            if (uiBanner != null) {
                C18432h.m45947j(C3519q2.m15206a(Modifier.INSTANCE, "accountConnectErrorTag"), null, uiBanner.getHeading(), uiBanner.getMessage(), Integer.valueOf(C18515R.drawable.icon__error), null, EnumC79141d.f325973f, interfaceC3048aMo12172C, 1572870, 34);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jj1.g0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C36893q0.m110387l(confirmAccountLinkFailureResponse, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: l */
    public static final Unit m110387l(AffiliateConfirmAccountFailureResponse affiliateConfirmAccountFailureResponse, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m110386k(affiliateConfirmAccountFailureResponse, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:63:? A[RETURN, SYNTHETIC] */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m110388m(@org.jetbrains.annotations.NotNull final p378kc.AffiliatesConfirmAccountLinkSuccessResponse r24, kotlin.jvm.functions.Function0<kotlin.Unit> r25, androidx.compose.runtime.InterfaceC3048a r26, final int r27, final int r28) {
        /*
            Method dump skipped, instructions count: 316
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C36893q0.m110388m(kc.j7, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: n */
    public static final Unit m110389n() {
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m110390o(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m110391p(Function0 function0, AffiliatesConfirmAccountLinkSuccessResponse affiliatesConfirmAccountLinkSuccessResponse, InterfaceC74590v interfaceC74590v) {
        function0.invoke();
        C75879b.m237768X0(interfaceC74590v, affiliatesConfirmAccountLinkSuccessResponse.getCloseAction().getAffiliatesCloseAction(), "Account Linking Panel");
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m110392q(AffiliatesConfirmAccountLinkSuccessResponse affiliatesConfirmAccountLinkSuccessResponse, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m110388m(affiliatesConfirmAccountLinkSuccessResponse, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00f1  */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m110393r(md0.AffiliatesClientContextInput r9, md0.ContextInput r10, @org.jetbrains.annotations.NotNull kotlin.C36723b4 r11, androidx.compose.runtime.InterfaceC3048a r12, final int r13, final int r14) {
        /*
            Method dump skipped, instructions count: 263
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C36893q0.m110393r(md0.s7, md0.u40, jj1.b4, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: s */
    public static final Unit m110394s(AffiliatesClientContextInput affiliatesClientContextInput, ContextInput contextInput, C36723b4 c36723b4, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m110393r(affiliatesClientContextInput, contextInput, c36723b4, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final void m110395t(@NotNull final AffiliatesConfirmAccountLinkFailureResponse fragment, @NotNull final Function1<? super AffiliateConfirmAccountFailureResponse, Unit> onFailure, @NotNull final C36723b4 viewModel, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(onFailure, "onFailure");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1726397733);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(fragment) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onFailure) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(viewModel) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1726397733, i15, -1, "com.eg.shareduicomponents.affiliate.HandleFailureResponse (AffiliateAccountOnBoarding.kt:133)");
            }
            InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            onFailure.invoke(new AffiliateConfirmAccountFailureResponse(fragment.getBanner(), fragment.m117535b()));
            Iterator<T> it = fragment.m117535b().iterator();
            while (it.hasNext()) {
                viewModel.m109752A4(interfaceC74590vM234673a, ((AffiliatesConfirmAccountLinkFailureResponse.ImpressionAnalytic) it.next()).getAffiliatesImpressionAnalyticEvent());
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jj1.o0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C36893q0.m110396u(fragment, onFailure, viewModel, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: u */
    public static final Unit m110396u(AffiliatesConfirmAccountLinkFailureResponse affiliatesConfirmAccountLinkFailureResponse, Function1 function1, C36723b4 c36723b4, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m110395t(affiliatesConfirmAccountLinkFailureResponse, function1, c36723b4, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final void m110397v(@NotNull final C36723b4 viewModel, @NotNull final Function1<? super AffiliateConfirmAccountFailureResponse, Unit> onFailure, @NotNull final Function0<Unit> onDismiss, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(onFailure, "onFailure");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-40569556);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(viewModel) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onFailure) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onDismiss) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-40569556, i15, -1, "com.eg.shareduicomponents.affiliate.HandleMutationResult (AffiliateAccountOnBoarding.kt:105)");
            }
            ConfirmAffiliateAccountLinkMutation.Data dataMo240752a = ((C36723b4.AffiliateAccountLinkMutationState) C77246a.m242495c(viewModel.m109761F3(), null, null, null, interfaceC3048aMo12172C, 0, 7).getValue()).m109814a().mo240752a();
            ConfirmAffiliateAccountLinkMutation.ConfirmAffiliateAccountLink confirmAffiliateAccountLink = dataMo240752a != null ? dataMo240752a.getConfirmAffiliateAccountLink() : null;
            if ((confirmAffiliateAccountLink != null ? confirmAffiliateAccountLink.getAffiliatesConfirmAccountLinkFailureResponse() : null) != null) {
                interfaceC3048aMo12172C.mo12271u(-1321221019);
                m110395t(confirmAffiliateAccountLink.getAffiliatesConfirmAccountLinkFailureResponse(), onFailure, viewModel, interfaceC3048aMo12172C, ((i15 << 6) & 896) | (i15 & 112));
                interfaceC3048aMo12172C.mo12262r();
            } else {
                if ((confirmAffiliateAccountLink != null ? confirmAffiliateAccountLink.getAffiliatesConfirmAccountLinkSuccessResponse() : null) != null) {
                    interfaceC3048aMo12172C.mo12271u(-1320937679);
                    m110388m(confirmAffiliateAccountLink.getAffiliatesConfirmAccountLinkSuccessResponse(), onDismiss, interfaceC3048aMo12172C, (i15 >> 3) & 112, 0);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    interfaceC3048aMo12172C.mo12271u(-1320740364);
                    interfaceC3048aMo12172C.mo12262r();
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jj1.j0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C36893q0.m110398w(viewModel, onFailure, onDismiss, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: w */
    public static final Unit m110398w(C36723b4 c36723b4, Function1 function1, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m110397v(c36723b4, function1, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final void m110399x(@NotNull final C36723b4 viewModel, @NotNull final Function0<Unit> onDismiss, @NotNull final Function1<? super AffiliateConfirmAccountFailureResponse, Unit> onFailure, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Intrinsics.checkNotNullParameter(onFailure, "onFailure");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1499437351);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(viewModel) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onDismiss) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onFailure) ? 256 : 128;
        }
        int i16 = i15;
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1499437351, i16, -1, "com.eg.shareduicomponents.affiliate.InitiateAccountOnBoarding (AffiliateAccountOnBoarding.kt:84)");
            }
            InterfaceC3070c interfaceC3070cM12802e = InterfaceC3070c.INSTANCE.m12802e();
            Modifier modifierM15206a = C3519q2.m15206a(C1882e.m6778d(C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null), Color.m13120n(Color.INSTANCE.m13139i(), 0.5f, 0.0f, 0.0f, 0.0f, 14, null), null, 2, null), "spinnerTestTag");
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(interfaceC3070cM12802e, false);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2024l c2024l = C2024l.f10204a;
            C18422e0.m45866b(AbstractC68185j.c.f272777i, null, null, interfaceC3048aMo12172C, AbstractC68185j.c.f272778j, 6);
            interfaceC3048aMo12172C.mo12244l();
            m110393r(null, null, viewModel, interfaceC3048aMo12172C, (i16 << 6) & 896, 3);
            m110397v(viewModel, onFailure, onDismiss, interfaceC3048aMo12172C, (i16 & 14) | ((i16 >> 3) & 112) | ((i16 << 3) & 896));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jj1.h0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C36893q0.m110400y(viewModel, onDismiss, onFailure, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: y */
    public static final Unit m110400y(C36723b4 c36723b4, Function0 function0, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m110399x(c36723b4, function0, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final void m110401z(final AffiliatesConfirmAccountLinkSuccessResponse.ToolboxPreviewImage toolboxPreviewImage, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1504846044);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(toolboxPreviewImage) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1504846044, i15, -1, "com.eg.shareduicomponents.affiliate.ToolBoxImage (AffiliateAccountOnBoarding.kt:276)");
            }
            Image image = toolboxPreviewImage != null ? toolboxPreviewImage.getImage() : null;
            if (image == null) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                EnumC46996bm enumC46996bmM120540d = image.m120540d();
                if (enumC46996bmM120540d == null) {
                    enumC46996bmM120540d = EnumC46996bm.f188602n;
                }
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C18399a0.m45666b(new AbstractC62206h.Remote(image.m120543g(), false, null, false, 14, null), C3519q2.m15206a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48477u5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), "toolBoxPreviewImageTag"), null, null, C32718a.m96931e(enumC46996bmM120540d, null, 1, null), null, EnumC62201c.f247586d, 0, false, null, null, null, null, interfaceC3048a2, 1572864, 0, 8108);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jj1.f0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C36893q0.m110375A(toolboxPreviewImage, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}

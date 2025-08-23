package kotlin;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2012h;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2039q;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.p019ui.graphics.C3220s1;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.components.core.composables.EGDSTypographyAttributes;
import com.expediagroup.egds.tokens.C18518c;
import du3.C23268a;
import java.util.Iterator;
import java.util.List;
import ke.HttpURI;
import ke.Mark;
import kotlin.C36731c0;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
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
import md3.AbstractC52073a;
import md3.AbstractC52077e;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p317ic.AffiliatesInitiateAccountLinkQuery;
import p378kc.AffiliatesCancelAction;
import p378kc.AffiliatesInitiateAccountLinkFailureResponse;
import p378kc.AffiliatesInitiateAccountLinkSignInResponse;
import p378kc.AffiliatesInitiateAccountLinkSuccessResponse;
import p378kc.AffiliatesLinkAccountAction;
import p378kc.AffiliatesSignInFirstAction;
import p607t1.C71326e;
import p658v0.C76975c;
import pc3.EnumC59867a;
import qc3.AbstractC62206h;
import qc3.EnumC62201c;
import qr1.C62963h;
import qr1.C62970o;
import qr1.C62974s;
import sb3.EGDSCardAttributes;
import sb3.EGDSCardContent;
import sb3.EnumC68177b;
import sb3.EnumC68178c;
import tz2.InterfaceC74590v;
import uk1.C75879b;
import uz2.AbstractC76863d;
import xv3.InterfaceC84103o0;

/* compiled from: AccountConnect.kt */
@Metadata(m122959d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aK\u0010\n\u001a\u00020\u00052\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a?\u0010\u000f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u000e\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a/\u0010\u0012\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00112\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u000e\u001a\u00020\bH\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u001f\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001a[\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u00142\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u000e\b\u0002\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u001e\u0010\u001f\u001a7\u0010!\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020 2\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b!\u0010\"\u001a'\u0010(\u001a\u00020\u00052\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020#2\u0006\u0010'\u001a\u00020&H\u0007¢\u0006\u0004\b(\u0010)\u001a\u0017\u0010+\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020*H\u0007¢\u0006\u0004\b+\u0010,¨\u00061²\u0006\u000e\u0010.\u001a\u00020-8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u00100\u001a\u00020/8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Lic/g$c;", "state", "Lkotlin/Function0;", "", "onDismiss", "onSignIn", "Ljj1/b4;", "affiliateViewModel", "y", "(Ln0/d3;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Ljj1/b4;Landroidx/compose/runtime/a;II)V", "Lic/g$a;", "data", "viewModel", "L", "(Lic/g$a;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Ljj1/b4;Landroidx/compose/runtime/a;II)V", "Lkc/wf;", "C", "(Lkc/wf;Lkotlin/jvm/functions/Function0;Ljj1/b4;Landroidx/compose/runtime/a;II)V", "", "heading", GrowthMobileProviderImpl.MESSAGE, "c0", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "buttonLevel1", "buttonLevel2", "loadingState", "onButtonLevel1Click", "onButtonLevel2Click", "W", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Lkc/gf;", "Q", "(Lkc/gf;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Lke/n2;", "brandLogoMark", "affiliateLogoMark", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "linkingIcon", "J", "(Lke/n2;Lke/n2;Lcom/bex/graphqlmodels/egds/fragment/Icon;Landroidx/compose/runtime/a;I)V", "Lkc/wf$c;", "H", "(Lkc/wf$c;Landroidx/compose/runtime/a;I)V", "", "isLoadingState", "Ljj1/y0;", "affiliatesConfirmAccountLinkFailureResponse", "affiliate_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: jj1.c0 */
/* loaded from: classes18.dex */
public final class C36731c0 {

    /* compiled from: AccountConnect.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: jj1.c0$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AffiliatesInitiateAccountLinkSuccessResponse f141096d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f141097e;

        /* renamed from: f */
        public final /* synthetic */ C36723b4 f141098f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f141099g;

        /* compiled from: AccountConnect.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.affiliate.AccountConnectKt$AccountConnectScreen$4$1$1", m123675f = "AccountConnect.kt", m123676l = {}, m123677m = "invokeSuspend")
        @SourceDebugExtension
        /* renamed from: jj1.c0$a$a, reason: collision with other inner class name */
        public static final class C89840a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f141100d;

            /* renamed from: e */
            public final /* synthetic */ AffiliatesInitiateAccountLinkSuccessResponse f141101e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC74590v f141102f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C89840a(AffiliatesInitiateAccountLinkSuccessResponse affiliatesInitiateAccountLinkSuccessResponse, InterfaceC74590v interfaceC74590v, Continuation<? super C89840a> continuation) {
                super(2, continuation);
                this.f141101e = affiliatesInitiateAccountLinkSuccessResponse;
                this.f141102f = interfaceC74590v;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C89840a(this.f141101e, this.f141102f, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.f141100d != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                List<AffiliatesInitiateAccountLinkSuccessResponse.ImpressionAnalytic> listM119805h = this.f141101e.m119805h();
                InterfaceC74590v interfaceC74590v = this.f141102f;
                Iterator<T> it = listM119805h.iterator();
                while (it.hasNext()) {
                    C75879b.m237871z1(interfaceC74590v, ((AffiliatesInitiateAccountLinkSuccessResponse.ImpressionAnalytic) it.next()).getAffiliatesImpressionAnalyticEvent(), "Account Linking Panel");
                }
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((C89840a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        public a(AffiliatesInitiateAccountLinkSuccessResponse affiliatesInitiateAccountLinkSuccessResponse, InterfaceC74590v interfaceC74590v, C36723b4 c36723b4, Function0<Unit> function0) {
            this.f141096d = affiliatesInitiateAccountLinkSuccessResponse;
            this.f141097e = interfaceC74590v;
            this.f141098f = c36723b4;
            this.f141099g = function0;
        }

        /* renamed from: C */
        public static final void m109889C(InterfaceC53449i1<AffiliateConfirmAccountFailureResponse> interfaceC53449i1, AffiliateConfirmAccountFailureResponse affiliateConfirmAccountFailureResponse) {
            interfaceC53449i1.setValue(affiliateConfirmAccountFailureResponse);
        }

        /* renamed from: m */
        public static final boolean m109894m(InterfaceC53449i1<Boolean> interfaceC53449i1) {
            return interfaceC53449i1.getValue().booleanValue();
        }

        /* renamed from: n */
        public static final Unit m109895n(InterfaceC53449i1 interfaceC53449i1) {
            m109899x(interfaceC53449i1, true);
            return Unit.f159932a;
        }

        /* renamed from: r */
        public static final Unit m109896r(AffiliatesInitiateAccountLinkSuccessResponse affiliatesInitiateAccountLinkSuccessResponse, InterfaceC74590v interfaceC74590v) {
            AffiliatesLinkAccountAction affiliatesLinkAccountAction = affiliatesInitiateAccountLinkSuccessResponse.getConnectButton().getOnAffiliatesButton().getAction().getAffiliatesButtonAction().getAffiliatesLinkAccountAction();
            if (affiliatesLinkAccountAction != null) {
                C75879b.m237798f1(interfaceC74590v, affiliatesLinkAccountAction, "Account Linking Panel");
            }
            return Unit.f159932a;
        }

        /* renamed from: v */
        public static final Unit m109897v(AffiliatesInitiateAccountLinkSuccessResponse affiliatesInitiateAccountLinkSuccessResponse, InterfaceC74590v interfaceC74590v) {
            AffiliatesCancelAction affiliatesCancelAction = affiliatesInitiateAccountLinkSuccessResponse.getCancelButton().getOnAffiliatesButton().getAction().getAffiliatesButtonAction().getAffiliatesCancelAction();
            if (affiliatesCancelAction != null) {
                C75879b.m237794e1(interfaceC74590v, affiliatesCancelAction, "Account Linking Panel");
            }
            return Unit.f159932a;
        }

        /* renamed from: w */
        public static final Unit m109898w(InterfaceC53449i1 interfaceC53449i1, AffiliateConfirmAccountFailureResponse it) {
            Intrinsics.checkNotNullParameter(it, "it");
            m109889C(interfaceC53449i1, it);
            return Unit.f159932a;
        }

        /* renamed from: x */
        public static final void m109899x(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
            interfaceC53449i1.setValue(Boolean.valueOf(z14));
        }

        /* renamed from: y */
        public static final AffiliateConfirmAccountFailureResponse m109900y(InterfaceC53449i1<AffiliateConfirmAccountFailureResponse> interfaceC53449i1) {
            return interfaceC53449i1.getValue();
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m109901k(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        /* renamed from: k */
        public final void m109901k(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1584140392, i14, -1, "com.eg.shareduicomponents.affiliate.AccountConnectScreen.<anonymous> (AccountConnect.kt:179)");
            }
            List<AffiliatesInitiateAccountLinkSuccessResponse.ImpressionAnalytic> listM119805h = this.f141096d.m119805h();
            interfaceC3048a.mo12271u(-1649732071);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f141096d) | interfaceC3048a.mo12203Q(this.f141097e);
            AffiliatesInitiateAccountLinkSuccessResponse affiliatesInitiateAccountLinkSuccessResponse = this.f141096d;
            InterfaceC74590v interfaceC74590v = this.f141097e;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new C89840a(affiliatesInitiateAccountLinkSuccessResponse, interfaceC74590v, null);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C90423g0.m167427g(listM119805h, (Function2) objMo12199O, interfaceC3048a, 0);
            interfaceC3048a.mo12271u(-1649719481);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(-1649715366);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = C53513x2.m167685f(new AffiliateConfirmAccountFailureResponse(null, null), null, 2, null);
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            final InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O3;
            interfaceC3048a.mo12262r();
            C2008g c2008g = C2008g.f10113a;
            C2008g.m mVarM7427h = c2008g.m7427h();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3070c.b bVarM12804g = companion2.m12804g();
            final AffiliatesInitiateAccountLinkSuccessResponse affiliatesInitiateAccountLinkSuccessResponse2 = this.f141096d;
            Function0<Unit> function0 = this.f141099g;
            final InterfaceC74590v interfaceC74590v2 = this.f141097e;
            Modifier.Companion companion3 = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, bVarM12804g, interfaceC3048a, 54);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, companion3);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion4.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion4.m14362f());
            C2044s c2044s = C2044s.f10280a;
            Modifier modifierM7546b = InterfaceC2039q.m7546b(c2044s, C2043r1.m7571f(companion3, 0.0f, 1, null), 0.7f, false, 2, null);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, modifierM7546b);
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7207h, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion4.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion4.m14362f());
            C2024l c2024l = C2024l.f10204a;
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), companion2.m12804g(), interfaceC3048a, 54);
            int iM167445a3 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048a, companion3);
            Function0<InterfaceC3377c> function0M14357a3 = companion4.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7539a2, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion4.m14358b();
            if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
            }
            C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion4.m14362f());
            C36731c0.m109864c0(affiliatesInitiateAccountLinkSuccessResponse2.getHeading(), affiliatesInitiateAccountLinkSuccessResponse2.getMessage(), interfaceC3048a, 0);
            C36731c0.m109840H(affiliatesInitiateAccountLinkSuccessResponse2.getAffiliatesConnectionInfo(), interfaceC3048a, 0);
            Mark mark = affiliatesInitiateAccountLinkSuccessResponse2.getBrandLogo().getMark();
            Mark mark2 = affiliatesInitiateAccountLinkSuccessResponse2.getAffiliatesLogo().getMark();
            Modifier modifierM7546b2 = InterfaceC2039q.m7546b(c2044s, companion3, 1.0f, false, 2, null);
            InterfaceC3321k0 interfaceC3321k0M7207h2 = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a4 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i4 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f4 = C3093f.m12883f(interfaceC3048a, modifierM7546b2);
            Function0<InterfaceC3377c> function0M14357a4 = companion4.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC3321k0M7207h2, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC53486rMo12239i4, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b4 = companion4.m14358b();
            if (interfaceC3048aM167455a4.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a4.mo12199O(), Integer.valueOf(iM167445a4))) {
                interfaceC3048aM167455a4.mo12187I(Integer.valueOf(iM167445a4));
                interfaceC3048aM167455a4.mo12235g(Integer.valueOf(iM167445a4), function2M14358b4);
            }
            C53451i3.m167457c(interfaceC3048aM167455a4, modifierM12883f4, companion4.m14362f());
            C36731c0.m109842J(mark, mark2, affiliatesInitiateAccountLinkSuccessResponse2.getLinkingIcon().getIcon(), interfaceC3048a, 0);
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12244l();
            Modifier modifierM7546b3 = InterfaceC2039q.m7546b(c2044s, C1998d1.m7352o(C2043r1.m7571f(companion3, 0.0f, 1, null), 0.0f, C18518c.f60317a.m48136D5(interfaceC3048a, C18518c.f60318b), 0.0f, 0.0f, 13, null), 0.3f, false, 2, null);
            InterfaceC3321k0 interfaceC3321k0M7207h3 = BoxKt.m7207h(companion2.m12802e(), false);
            int iM167445a5 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i5 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f5 = C3093f.m12883f(interfaceC3048a, modifierM7546b3);
            Function0<InterfaceC3377c> function0M14357a5 = companion4.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a5, interfaceC3321k0M7207h3, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a5, interfaceC53486rMo12239i5, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b5 = companion4.m14358b();
            if (interfaceC3048aM167455a5.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a5.mo12199O(), Integer.valueOf(iM167445a5))) {
                interfaceC3048aM167455a5.mo12187I(Integer.valueOf(iM167445a5));
                interfaceC3048aM167455a5.mo12235g(Integer.valueOf(iM167445a5), function2M14358b5);
            }
            C53451i3.m167457c(interfaceC3048aM167455a5, modifierM12883f5, companion4.m14362f());
            InterfaceC3321k0 interfaceC3321k0M7539a3 = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048a, 0);
            int iM167445a6 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i6 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f6 = C3093f.m12883f(interfaceC3048a, companion3);
            Function0<InterfaceC3377c> function0M14357a6 = companion4.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a6);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a6 = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a6, interfaceC3321k0M7539a3, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a6, interfaceC53486rMo12239i6, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b6 = companion4.m14358b();
            if (interfaceC3048aM167455a6.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a6.mo12199O(), Integer.valueOf(iM167445a6))) {
                interfaceC3048aM167455a6.mo12187I(Integer.valueOf(iM167445a6));
                interfaceC3048aM167455a6.mo12235g(Integer.valueOf(iM167445a6), function2M14358b6);
            }
            C53451i3.m167457c(interfaceC3048aM167455a6, modifierM12883f6, companion4.m14362f());
            interfaceC3048a.mo12271u(-21447750);
            if (m109900y(interfaceC53449i12).getBanner() != null) {
                C36893q0.m110386k(m109900y(interfaceC53449i12), interfaceC3048a, 0);
                m109899x(interfaceC53449i1, false);
            }
            interfaceC3048a.mo12262r();
            String primary = affiliatesInitiateAccountLinkSuccessResponse2.getConnectButton().getOnAffiliatesButton().getButton().getEgdsButtonFragment().getPrimary();
            interfaceC3048a.mo12271u(-21435067);
            if (primary != null) {
                String primary2 = affiliatesInitiateAccountLinkSuccessResponse2.getCancelButton().getOnAffiliatesButton().getButton().getEgdsButtonFragment().getPrimary();
                interfaceC3048a.mo12271u(-21430784);
                if (primary2 != null) {
                    interfaceC3048a.mo12271u(-1104638991);
                    Object objMo12199O4 = interfaceC3048a.mo12199O();
                    if (objMo12199O4 == companion.m12453a()) {
                        objMo12199O4 = new Function0() { // from class: jj1.y
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C36731c0.a.m109895n(interfaceC53449i1);
                            }
                        };
                        interfaceC3048a.mo12187I(objMo12199O4);
                    }
                    Function0 function02 = (Function0) objMo12199O4;
                    interfaceC3048a.mo12262r();
                    interfaceC3048a.mo12271u(-1104632970);
                    boolean zMo12203Q2 = interfaceC3048a.mo12203Q(affiliatesInitiateAccountLinkSuccessResponse2) | interfaceC3048a.mo12203Q(interfaceC74590v2);
                    Object objMo12199O5 = interfaceC3048a.mo12199O();
                    if (zMo12203Q2 || objMo12199O5 == companion.m12453a()) {
                        objMo12199O5 = new Function0() { // from class: jj1.z
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C36731c0.a.m109896r(affiliatesInitiateAccountLinkSuccessResponse2, interfaceC74590v2);
                            }
                        };
                        interfaceC3048a.mo12187I(objMo12199O5);
                    }
                    Function0 function03 = (Function0) objMo12199O5;
                    interfaceC3048a.mo12262r();
                    interfaceC3048a.mo12271u(-1104611922);
                    boolean zMo12203Q3 = interfaceC3048a.mo12203Q(affiliatesInitiateAccountLinkSuccessResponse2) | interfaceC3048a.mo12203Q(interfaceC74590v2);
                    Object objMo12199O6 = interfaceC3048a.mo12199O();
                    if (zMo12203Q3 || objMo12199O6 == companion.m12453a()) {
                        objMo12199O6 = new Function0() { // from class: jj1.a0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C36731c0.a.m109897v(affiliatesInitiateAccountLinkSuccessResponse2, interfaceC74590v2);
                            }
                        };
                        interfaceC3048a.mo12187I(objMo12199O6);
                    }
                    interfaceC3048a.mo12262r();
                    C36731c0.m109855W(primary, primary2, function02, function0, function03, (Function0) objMo12199O6, interfaceC3048a, 384, 0);
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048a.mo12262r();
                Unit unit2 = Unit.f159932a;
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12244l();
            if (m109894m(interfaceC53449i1)) {
                C36723b4 c36723b4 = this.f141098f;
                Function0<Unit> function04 = this.f141099g;
                interfaceC3048a.mo12271u(-1649579255);
                Object objMo12199O7 = interfaceC3048a.mo12199O();
                if (objMo12199O7 == companion.m12453a()) {
                    objMo12199O7 = new Function1() { // from class: jj1.b0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C36731c0.a.m109898w(interfaceC53449i12, (AffiliateConfirmAccountFailureResponse) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O7);
                }
                interfaceC3048a.mo12262r();
                C36893q0.m110399x(c36723b4, function04, (Function1) objMo12199O7, interfaceC3048a, 384);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: AccountConnect.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: jj1.c0$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AffiliatesInitiateAccountLinkSuccessResponse.AffiliatesConnectionInfo f141103d;

        public b(AffiliatesInitiateAccountLinkSuccessResponse.AffiliatesConnectionInfo affiliatesConnectionInfo) {
            this.f141103d = affiliatesConnectionInfo;
        }

        /* renamed from: a */
        public final void m109902a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(449493419, i14, -1, "com.eg.shareduicomponents.affiliate.AccountInfo.<anonymous> (AccountConnect.kt:535)");
            }
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            InterfaceC3070c.b bVarM12808k = companion.m12808k();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM7350m = C1998d1.m7350m(companion2, c18518c.m48112A5(interfaceC3048a, i15), 0.0f, 2, null);
            AffiliatesInitiateAccountLinkSuccessResponse.AffiliatesConnectionInfo affiliatesConnectionInfo = this.f141103d;
            C2008g c2008g = C2008g.f10113a;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), bVarM12808k, interfaceC3048a, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7350m);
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
            String title = affiliatesConnectionInfo.getOnAffiliatesConnectionInfo().getTitle();
            AbstractC52073a.b bVar = new AbstractC52073a.b(EnumC52076d.f208150g, null, 0, null, 14, null);
            int i16 = AbstractC52073a.b.f208126f;
            C18465v0.m46468a(title, bVar, null, 0, 0, null, interfaceC3048a, i16 << 3, 60);
            Modifier modifierM7352o = C1998d1.m7352o(companion2, c18518c.m48128C5(interfaceC3048a, i15), c18518c.m48128C5(interfaceC3048a, i15), 0.0f, 0.0f, 12, null);
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), companion.m12808k(), interfaceC3048a, 0);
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
            String emailAddressLabel = affiliatesConnectionInfo.getOnAffiliatesConnectionInfo().getEmailAddressLabel();
            EnumC52076d enumC52076d = EnumC52076d.f208148e;
            C18465v0.m46468a(emailAddressLabel, new AbstractC52073a.b(enumC52076d, null, 0, null, 14, null), null, 0, 0, null, interfaceC3048a, i16 << 3, 60);
            String emailAddress = affiliatesConnectionInfo.getOnAffiliatesConnectionInfo().getEmailAddress();
            EnumC52076d enumC52076d2 = EnumC52076d.f208149f;
            AbstractC52073a.d dVar = new AbstractC52073a.d(enumC52076d2, null, 0, null, 14, null);
            int i17 = AbstractC52073a.d.f208128f;
            C18465v0.m46468a(emailAddress, dVar, null, 0, 0, null, interfaceC3048a, i17 << 3, 60);
            interfaceC3048a.mo12244l();
            Modifier modifierM7352o2 = C1998d1.m7352o(companion2, c18518c.m48128C5(interfaceC3048a, i15), c18518c.m48128C5(interfaceC3048a, i15), 0.0f, 0.0f, 12, null);
            InterfaceC3321k0 interfaceC3321k0M7539a3 = C2036p.m7539a(c2008g.m7427h(), companion.m12808k(), interfaceC3048a, 0);
            int iM167445a3 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048a, modifierM7352o2);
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
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7539a3, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion3.m14358b();
            if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
            }
            C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion3.m14362f());
            C18465v0.m46468a(affiliatesConnectionInfo.getOnAffiliatesConnectionInfo().getCompanyNameLabel(), new AbstractC52073a.b(enumC52076d, null, 0, null, 14, null), null, 0, 0, null, interfaceC3048a, i16 << 3, 60);
            C18465v0.m46468a(affiliatesConnectionInfo.getOnAffiliatesConnectionInfo().getCompanyName(), new AbstractC52073a.d(enumC52076d2, null, 0, null, 14, null), null, 0, 0, null, interfaceC3048a, i17 << 3, 60);
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m109902a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: AccountConnect.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: jj1.c0$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AffiliatesInitiateAccountLinkSignInResponse f141104d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f141105e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f141106f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f141107g;

        /* compiled from: AccountConnect.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.affiliate.AccountConnectKt$AffiliatesInitiateAccountLinkSignInResponseHandler$5$1$1", m123675f = "AccountConnect.kt", m123676l = {}, m123677m = "invokeSuspend")
        @SourceDebugExtension
        /* renamed from: jj1.c0$c$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f141108d;

            /* renamed from: e */
            public final /* synthetic */ AffiliatesInitiateAccountLinkSignInResponse f141109e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC74590v f141110f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AffiliatesInitiateAccountLinkSignInResponse affiliatesInitiateAccountLinkSignInResponse, InterfaceC74590v interfaceC74590v, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f141109e = affiliatesInitiateAccountLinkSignInResponse;
                this.f141110f = interfaceC74590v;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f141109e, this.f141110f, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.f141108d != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                List<AffiliatesInitiateAccountLinkSignInResponse.ImpressionAnalytic> listM117676f = this.f141109e.m117676f();
                InterfaceC74590v interfaceC74590v = this.f141110f;
                Iterator<T> it = listM117676f.iterator();
                while (it.hasNext()) {
                    C75879b.m237868y1(interfaceC74590v, ((AffiliatesInitiateAccountLinkSignInResponse.ImpressionAnalytic) it.next()).getAffiliatesImpressionAnalyticEvent(), "Account Linking Panel");
                }
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        public c(AffiliatesInitiateAccountLinkSignInResponse affiliatesInitiateAccountLinkSignInResponse, InterfaceC74590v interfaceC74590v, Function0<Unit> function0, Function0<Unit> function02) {
            this.f141104d = affiliatesInitiateAccountLinkSignInResponse;
            this.f141105e = interfaceC74590v;
            this.f141106f = function0;
            this.f141107g = function02;
        }

        /* renamed from: i */
        public static final Unit m109905i(AffiliatesInitiateAccountLinkSignInResponse affiliatesInitiateAccountLinkSignInResponse, InterfaceC74590v interfaceC74590v) {
            AffiliatesCancelAction affiliatesCancelAction = affiliatesInitiateAccountLinkSignInResponse.getCancelButton().getOnAffiliatesButton().getAction().getAffiliatesButtonAction().getAffiliatesCancelAction();
            if (affiliatesCancelAction != null) {
                C75879b.m237819k2(interfaceC74590v, affiliatesCancelAction, "Account Linking Panel");
            }
            return Unit.f159932a;
        }

        /* renamed from: k */
        public static final Unit m109906k(AffiliatesInitiateAccountLinkSignInResponse affiliatesInitiateAccountLinkSignInResponse, InterfaceC74590v interfaceC74590v) {
            AffiliatesSignInFirstAction affiliatesSignInFirstAction = affiliatesInitiateAccountLinkSignInResponse.getSignInButton().getOnAffiliatesButton().getAction().getAffiliatesButtonAction().getAffiliatesSignInFirstAction();
            if (affiliatesSignInFirstAction != null) {
                C75879b.m237715F1(interfaceC74590v, affiliatesSignInFirstAction, "Account Linking Panel");
            }
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m109907h(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1655967162, i14, -1, "com.eg.shareduicomponents.affiliate.AffiliatesInitiateAccountLinkSignInResponseHandler.<anonymous> (AccountConnect.kt:375)");
            }
            List<AffiliatesInitiateAccountLinkSignInResponse.ImpressionAnalytic> listM117676f = this.f141104d.m117676f();
            interfaceC3048a.mo12271u(-469904372);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f141104d) | interfaceC3048a.mo12203Q(this.f141105e);
            AffiliatesInitiateAccountLinkSignInResponse affiliatesInitiateAccountLinkSignInResponse = this.f141104d;
            InterfaceC74590v interfaceC74590v = this.f141105e;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new a(affiliatesInitiateAccountLinkSignInResponse, interfaceC74590v, null);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C90423g0.m167427g(listM117676f, (Function2) objMo12199O, interfaceC3048a, 0);
            C2008g.f fVarM7421b = C2008g.f10113a.m7421b();
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            InterfaceC3070c.b bVarM12804g = companion.m12804g();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierM7571f = C2043r1.m7571f(companion2, 0.0f, 1, null);
            final AffiliatesInitiateAccountLinkSignInResponse affiliatesInitiateAccountLinkSignInResponse2 = this.f141104d;
            Function0<Unit> function0 = this.f141106f;
            Function0<Unit> function02 = this.f141107g;
            final InterfaceC74590v interfaceC74590v2 = this.f141105e;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7421b, bVarM12804g, interfaceC3048a, 54);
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
            C2049t1.m7612a(C2043r1.m7571f(InterfaceC2039q.m7546b(c2044s, companion2, 0.1f, false, 2, null), 0.0f, 1, null), interfaceC3048a, 0);
            Modifier modifierMo7548c = c2044s.mo7548c(C2043r1.m7573h(InterfaceC2039q.m7546b(c2044s, companion2, 0.2f, false, 2, null), 0.0f, 1, null), companion.m12804g());
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion.m12812o(), false);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, modifierMo7548c);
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
            C36731c0.m109864c0(affiliatesInitiateAccountLinkSignInResponse2.getHeading(), affiliatesInitiateAccountLinkSignInResponse2.getMessage(), interfaceC3048a, 0);
            interfaceC3048a.mo12244l();
            Modifier modifierMo7548c2 = c2044s.mo7548c(C2043r1.m7573h(InterfaceC2039q.m7546b(c2044s, companion2, 0.4f, false, 2, null), 0.0f, 1, null), companion.m12804g());
            InterfaceC3321k0 interfaceC3321k0M7207h2 = BoxKt.m7207h(companion.m12812o(), false);
            int iM167445a3 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048a, modifierMo7548c2);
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
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7207h2, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion3.m14358b();
            if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
            }
            C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion3.m14362f());
            interfaceC3048a.mo12271u(2097121832);
            Mark mark = affiliatesInitiateAccountLinkSignInResponse2.getBrandLogo().getMark();
            interfaceC3048a.mo12271u(2097124042);
            C36731c0.m109842J(mark, affiliatesInitiateAccountLinkSignInResponse2.getAffiliatesLogo().getMark(), affiliatesInitiateAccountLinkSignInResponse2.getLinkingIcon().getIcon(), interfaceC3048a, 0);
            Unit unit = Unit.f159932a;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            C2049t1.m7612a(C2043r1.m7571f(InterfaceC2039q.m7546b(c2044s, companion2, 0.1f, false, 2, null), 0.0f, 1, null), interfaceC3048a, 0);
            Modifier modifierMo7548c3 = c2044s.mo7548c(C2043r1.m7571f(InterfaceC2039q.m7546b(c2044s, companion2, 0.2f, false, 2, null), 0.0f, 1, null), companion.m12804g());
            InterfaceC3321k0 interfaceC3321k0M7207h3 = BoxKt.m7207h(companion.m12812o(), false);
            int iM167445a4 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i4 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f4 = C3093f.m12883f(interfaceC3048a, modifierMo7548c3);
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
            C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC3321k0M7207h3, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC53486rMo12239i4, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b4 = companion3.m14358b();
            if (interfaceC3048aM167455a4.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a4.mo12199O(), Integer.valueOf(iM167445a4))) {
                interfaceC3048aM167455a4.mo12187I(Integer.valueOf(iM167445a4));
                interfaceC3048aM167455a4.mo12235g(Integer.valueOf(iM167445a4), function2M14358b4);
            }
            C53451i3.m167457c(interfaceC3048aM167455a4, modifierM12883f4, companion3.m14362f());
            String primary = affiliatesInitiateAccountLinkSignInResponse2.getSignInButton().getOnAffiliatesButton().getButton().getEgdsButtonFragment().getPrimary();
            interfaceC3048a.mo12271u(2097152416);
            if (primary != null) {
                String primary2 = affiliatesInitiateAccountLinkSignInResponse2.getCancelButton().getOnAffiliatesButton().getButton().getEgdsButtonFragment().getPrimary();
                interfaceC3048a.mo12271u(2097156052);
                if (primary2 != null) {
                    interfaceC3048a.mo12271u(2006396888);
                    boolean zMo12203Q2 = interfaceC3048a.mo12203Q(affiliatesInitiateAccountLinkSignInResponse2) | interfaceC3048a.mo12203Q(interfaceC74590v2);
                    Object objMo12199O2 = interfaceC3048a.mo12199O();
                    if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O2 = new Function0() { // from class: jj1.d0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C36731c0.c.m109906k(affiliatesInitiateAccountLinkSignInResponse2, interfaceC74590v2);
                            }
                        };
                        interfaceC3048a.mo12187I(objMo12199O2);
                    }
                    Function0 function03 = (Function0) objMo12199O2;
                    interfaceC3048a.mo12262r();
                    interfaceC3048a.mo12271u(2006414970);
                    boolean zMo12203Q3 = interfaceC3048a.mo12203Q(affiliatesInitiateAccountLinkSignInResponse2) | interfaceC3048a.mo12203Q(interfaceC74590v2);
                    Object objMo12199O3 = interfaceC3048a.mo12199O();
                    if (zMo12203Q3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O3 = new Function0() { // from class: jj1.e0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C36731c0.c.m109905i(affiliatesInitiateAccountLinkSignInResponse2, interfaceC74590v2);
                            }
                        };
                        interfaceC3048a.mo12187I(objMo12199O3);
                    }
                    interfaceC3048a.mo12262r();
                    C36731c0.m109855W(primary, primary2, function0, function02, function03, (Function0) objMo12199O3, interfaceC3048a, 0, 0);
                }
                interfaceC3048a.mo12262r();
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
            m109907h(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final Unit m109833A() {
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final Unit m109834B(InterfaceC53426d3 interfaceC53426d3, Function0 function0, Function0 function02, C36723b4 c36723b4, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m109887y(interfaceC53426d3, function0, function02, c36723b4, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:74:? A[RETURN, SYNTHETIC] */
    /* renamed from: C */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m109835C(@org.jetbrains.annotations.NotNull final p378kc.AffiliatesInitiateAccountLinkSuccessResponse r25, kotlin.jvm.functions.Function0<kotlin.Unit> r26, @org.jetbrains.annotations.NotNull final kotlin.C36723b4 r27, androidx.compose.runtime.InterfaceC3048a r28, final int r29, final int r30) {
        /*
            Method dump skipped, instructions count: 347
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C36731c0.m109835C(kc.wf, kotlin.jvm.functions.Function0, jj1.b4, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: D */
    public static final Unit m109836D() {
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Unit m109837E(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final Unit m109838F(Function0 function0, AffiliatesInitiateAccountLinkSuccessResponse affiliatesInitiateAccountLinkSuccessResponse, InterfaceC74590v interfaceC74590v) {
        function0.invoke();
        C75879b.m237768X0(interfaceC74590v, affiliatesInitiateAccountLinkSuccessResponse.getCloseAction().getAffiliatesCloseAction(), "Account Linking Panel");
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final Unit m109839G(AffiliatesInitiateAccountLinkSuccessResponse affiliatesInitiateAccountLinkSuccessResponse, Function0 function0, C36723b4 c36723b4, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m109835C(affiliatesInitiateAccountLinkSuccessResponse, function0, c36723b4, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final void m109840H(@NotNull final AffiliatesInitiateAccountLinkSuccessResponse.AffiliatesConnectionInfo data, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1138099739);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1138099739, i15, -1, "com.eg.shareduicomponents.affiliate.AccountInfo (AccountConnect.kt:524)");
            }
            C18436j.m46018h(new EGDSCardAttributes(new EGDSCardContent(true, null, C76975c.m241308e(449493419, true, new b(data), interfaceC3048aMo12172C, 54), 2, null), EnumC68177b.f272713e, null, null, EnumC68178c.f272728e, false, false, 108, null), C3519q2.m15206a(C1998d1.m7352o(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, C18518c.f60317a.m48477u5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), "accountInfoCard"), null, interfaceC3048aMo12172C, EGDSCardAttributes.f272704i, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jj1.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C36731c0.m109841I(data, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: I */
    public static final Unit m109841I(AffiliatesInitiateAccountLinkSuccessResponse.AffiliatesConnectionInfo affiliatesConnectionInfo, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m109840H(affiliatesConnectionInfo, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, java.lang.String, md0.uh1] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* renamed from: J */
    public static final void m109842J(@NotNull Mark brandLogoMark, @NotNull final Mark affiliateLogoMark, @NotNull final Icon linkingIcon, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3070c.Companion companion;
        ?? r04;
        ?? r34;
        C2044s c2044s;
        Modifier.Companion companion2;
        int i16;
        final Mark mark;
        HttpURI httpURI;
        Intrinsics.checkNotNullParameter(brandLogoMark, "brandLogoMark");
        Intrinsics.checkNotNullParameter(affiliateLogoMark, "affiliateLogoMark");
        Intrinsics.checkNotNullParameter(linkingIcon, "linkingIcon");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(484344588);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(brandLogoMark) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(affiliateLogoMark) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(linkingIcon) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            mark = brandLogoMark;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(484344588, i15, -1, "com.eg.shareduicomponents.affiliate.AccountScreenImages (AccountConnect.kt:472)");
            }
            InterfaceC3070c.Companion companion3 = InterfaceC3070c.INSTANCE;
            InterfaceC3070c.b bVarM12804g = companion3.m12804g();
            C2008g c2008g = C2008g.f10113a;
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            C2008g.f fVarM7434o = c2008g.m7434o(c18518c.m48136D5(interfaceC3048aMo12172C, i17));
            Modifier.Companion companion4 = Modifier.INSTANCE;
            Modifier modifierM7352o = C1998d1.m7352o(C1998d1.m7350m(companion4, c18518c.m48509y5(interfaceC3048aMo12172C, i17), 0.0f, 2, null), 0.0f, c18518c.m48509y5(interfaceC3048aMo12172C, i17), 0.0f, 0.0f, 13, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7434o, bVarM12804g, interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
            InterfaceC3377c.Companion companion5 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion5.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion5.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion5.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion5.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion5.m14362f());
            C2044s c2044s2 = C2044s.f10280a;
            Mark.Url url = affiliateLogoMark.getUrl();
            String value = (url == null || (httpURI = url.getHttpURI()) == null) ? null : httpURI.getValue();
            interfaceC3048aMo12172C.mo12271u(156066683);
            if (value == null) {
                companion = companion3;
                c2044s = c2044s2;
                i16 = 1;
                companion2 = companion4;
                r04 = 0;
                r34 = 0;
            } else {
                AbstractC62206h.Remote remote = new AbstractC62206h.Remote(value, false, null, false, 12, null);
                EnumC62201c enumC62201c = EnumC62201c.f247586d;
                Modifier modifierM7546b = InterfaceC2039q.m7546b(c2044s2, C2012h.m7455b(C3080h.m12843a(C3519q2.m15206a(c2044s2.mo7548c(C2043r1.m7571f(companion4, 0.0f, 1, null), companion3.m12804g()), "affiliateLogoTag"), C3220s1.m13574a()), 1.0f, false, 2, null), 1.0f, false, 2, null);
                companion = companion3;
                r04 = 0;
                r34 = 0;
                c2044s = c2044s2;
                companion2 = companion4;
                i16 = 1;
                C18399a0.m45666b(remote, modifierM7546b, null, null, null, null, enumC62201c, 0, false, null, null, null, null, interfaceC3048aMo12172C, 1572864, 0, 8124);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            }
            interfaceC3048aMo12172C.mo12262r();
            Integer numM195972m = C62963h.m195972m("icon__" + linkingIcon.getToken(), r04, interfaceC3048aMo12172C, r34, i16);
            Intrinsics.m123812g(numM195972m);
            InterfaceC3048a interfaceC3048a2 = interfaceC3048aMo12172C;
            C18470y.m46501b(C71326e.m223049c(numM195972m.intValue(), interfaceC3048aMo12172C, r34), EnumC59867a.f237979j, C3519q2.m15206a(c2044s.mo7548c(companion2, companion.m12804g()), "swapVertIconTag"), null, null, interfaceC3048a2, 48, 24);
            interfaceC3048aMo12172C = interfaceC3048a2;
            interfaceC3048aMo12172C.mo12271u(156094013);
            mark = brandLogoMark;
            C62974s.m195993d(InterfaceC2039q.m7546b(c2044s, C2012h.m7455b(C3080h.m12843a(C3519q2.m15206a(c2044s.mo7548c(C2043r1.m7571f(companion2, 0.0f, i16, r04), companion.m12804g()), "brandLogoTag"), C3220s1.m13574a()), 1.0f, r34, 2, r04), 1.0f, false, 2, null), C62974s.m196001l(mark, r04, i16, r04), null, false, null, null, interfaceC3048aMo12172C, C62970o.f251191d << 3, 60);
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jj1.p
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C36731c0.m109843K(mark, affiliateLogoMark, linkingIcon, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: K */
    public static final Unit m109843K(Mark mark, Mark mark2, Icon icon, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m109842J(mark, mark2, icon, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:89:0x01cd  */
    /* renamed from: L */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m109844L(@org.jetbrains.annotations.NotNull final p317ic.AffiliatesInitiateAccountLinkQuery.AffiliatesInitiateAccountLink r13, kotlin.jvm.functions.Function0<kotlin.Unit> r14, kotlin.jvm.functions.Function0<kotlin.Unit> r15, @org.jetbrains.annotations.NotNull final kotlin.C36723b4 r16, androidx.compose.runtime.InterfaceC3048a r17, final int r18, final int r19) {
        /*
            Method dump skipped, instructions count: 488
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C36731c0.m109844L(ic.g$a, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, jj1.b4, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: M */
    public static final Unit m109845M(AffiliatesInitiateAccountLinkFailureResponse affiliatesInitiateAccountLinkFailureResponse, InterfaceC74590v interfaceC74590v) {
        C75879b.m237768X0(interfaceC74590v, affiliatesInitiateAccountLinkFailureResponse.getCloseAction().getAffiliatesCloseAction(), "Account Linking Panel");
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final Unit m109846N(AffiliatesInitiateAccountLinkQuery.AffiliatesInitiateAccountLink affiliatesInitiateAccountLink, Function0 function0, Function0 function02, C36723b4 c36723b4, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m109844L(affiliatesInitiateAccountLink, function0, function02, c36723b4, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: O */
    public static final Unit m109847O() {
        return Unit.f159932a;
    }

    /* renamed from: P */
    public static final Unit m109848P() {
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:81:? A[RETURN, SYNTHETIC] */
    /* renamed from: Q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m109849Q(@org.jetbrains.annotations.NotNull final p378kc.AffiliatesInitiateAccountLinkSignInResponse r25, kotlin.jvm.functions.Function0<kotlin.Unit> r26, kotlin.jvm.functions.Function0<kotlin.Unit> r27, androidx.compose.runtime.InterfaceC3048a r28, final int r29, final int r30) {
        /*
            Method dump skipped, instructions count: 381
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C36731c0.m109849Q(kc.gf, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: R */
    public static final Unit m109850R() {
        return Unit.f159932a;
    }

    /* renamed from: S */
    public static final Unit m109851S() {
        return Unit.f159932a;
    }

    /* renamed from: T */
    public static final Unit m109852T(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: U */
    public static final Unit m109853U(Function0 function0, AffiliatesInitiateAccountLinkSignInResponse affiliatesInitiateAccountLinkSignInResponse, InterfaceC74590v interfaceC74590v) {
        function0.invoke();
        C75879b.m237712E1(interfaceC74590v, affiliatesInitiateAccountLinkSignInResponse.getCloseAction().getAffiliatesCloseAction(), "Account Linking Panel");
        return Unit.f159932a;
    }

    /* renamed from: V */
    public static final Unit m109854V(AffiliatesInitiateAccountLinkSignInResponse affiliatesInitiateAccountLinkSignInResponse, Function0 function0, Function0 function02, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m109849Q(affiliatesInitiateAccountLinkSignInResponse, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:134:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01ee  */
    /* renamed from: W */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m109855W(@org.jetbrains.annotations.NotNull final java.lang.String r22, @org.jetbrains.annotations.NotNull final java.lang.String r23, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r24, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function0<kotlin.Unit> r25, kotlin.jvm.functions.Function0<kotlin.Unit> r26, kotlin.jvm.functions.Function0<kotlin.Unit> r27, androidx.compose.runtime.InterfaceC3048a r28, final int r29, final int r30) {
        /*
            Method dump skipped, instructions count: 709
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C36731c0.m109855W(java.lang.String, java.lang.String, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: X */
    public static final Unit m109856X() {
        return Unit.f159932a;
    }

    /* renamed from: Y */
    public static final Unit m109857Y() {
        return Unit.f159932a;
    }

    /* renamed from: Z */
    public static final Unit m109858Z(Function0 function0, Function0 function02) {
        function0.invoke();
        function02.invoke();
        return Unit.f159932a;
    }

    /* renamed from: a0 */
    public static final Unit m109860a0(Function0 function0, Function0 function02) {
        function0.invoke();
        function02.invoke();
        return Unit.f159932a;
    }

    /* renamed from: b0 */
    public static final Unit m109862b0(String str, String str2, Function0 function0, Function0 function02, Function0 function03, Function0 function04, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m109855W(str, str2, function0, function02, function03, function04, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: c0 */
    public static final void m109864c0(@NotNull String heading, @NotNull String message, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final String str;
        final String str2;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(heading, "heading");
        Intrinsics.checkNotNullParameter(message, "message");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1162036898);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(heading) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(message) ? 32 : 16;
        }
        int i16 = i15;
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            str = message;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            str2 = heading;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1162036898, i16, -1, "com.eg.shareduicomponents.affiliate.HeadingNMessageComponent (AccountConnect.kt:287)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C2008g.m mVarM7427h = C2008g.f10113a.m7427h();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048aMo12172C, 0);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C33519j.Companion companion4 = C33519j.INSTANCE;
            C18400a1.m45685a(C3519q2.m15206a(c2044s.mo7548c(companion, companion2.m12804g()), "connectAccountHeading"), new EGDSTypographyAttributes(heading, null, false, null, C33519j.m99518h(companion4.m99525a()), 0, 46, null), AbstractC52077e.f.f208203b, interfaceC3048aMo12172C, (EGDSTypographyAttributes.f58720g << 3) | (AbstractC52077e.f.f208212k << 6), 0);
            str = message;
            str2 = heading;
            C18465v0.m46468a(str, new AbstractC52073a.d(EnumC52076d.f208148e, null, companion4.m99525a(), null, 10, null), C3519q2.m15206a(c2044s.mo7548c(C1998d1.m7352o(companion, 0.0f, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), companion2.m12804g()), "connectAccountMessage"), 0, 0, null, interfaceC3048aMo12172C, ((i16 >> 3) & 14) | (AbstractC52073a.d.f208128f << 3), 56);
            interfaceC3048a2 = interfaceC3048aMo12172C;
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jj1.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C36731c0.m109866d0(str2, str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d0 */
    public static final Unit m109866d0(String str, String str2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m109864c0(str, str2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final void m109887y(@NotNull final InterfaceC53426d3<? extends AbstractC76863d<AffiliatesInitiateAccountLinkQuery.Data>> state, Function0<Unit> function0, Function0<Unit> function02, @NotNull final C36723b4 affiliateViewModel, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Function0<Unit> function03;
        Function0<Unit> function04;
        Function0<Unit> function05;
        final Function0<Unit> function06;
        final Function0<Unit> function07;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(affiliateViewModel, "affiliateViewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1905274725);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(state) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 32 : 16;
        }
        int i18 = i15 & 4;
        if (i18 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function02) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(affiliateViewModel) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function07 = function0;
            function06 = function02;
        } else {
            if (i17 != 0) {
                interfaceC3048aMo12172C.mo12271u(517944928);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: jj1.a
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C36731c0.m109888z();
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                function03 = (Function0) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
            } else {
                function03 = function0;
            }
            if (i18 != 0) {
                interfaceC3048aMo12172C.mo12271u(517945920);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: jj1.l
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C36731c0.m109833A();
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                function04 = (Function0) objMo12199O2;
            } else {
                function04 = function02;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1905274725, i16, -1, "com.eg.shareduicomponents.affiliate.AccountConnect (AccountConnect.kt:80)");
            }
            AbstractC76863d<AffiliatesInitiateAccountLinkQuery.Data> value = state.getValue();
            if (value instanceof AbstractC76863d.Loading) {
                interfaceC3048aMo12172C.mo12271u(-1123426715);
                C90415j2.m110299g(function03, interfaceC3048aMo12172C, (i16 >> 3) & 14, 0);
                interfaceC3048aMo12172C.mo12262r();
                function05 = function04;
            } else if (value instanceof AbstractC76863d.Success) {
                interfaceC3048aMo12172C.mo12271u(-1123324539);
                int i19 = i16 & 8176;
                Function0<Unit> function08 = function03;
                Function0<Unit> function09 = function04;
                m109844L(((AffiliatesInitiateAccountLinkQuery.Data) ((AbstractC76863d.Success) value).mo240752a()).getAffiliatesInitiateAccountLink(), function08, function09, affiliateViewModel, interfaceC3048aMo12172C, i19, 0);
                function03 = function08;
                function05 = function09;
                interfaceC3048aMo12172C.mo12262r();
            } else {
                function05 = function04;
                interfaceC3048aMo12172C.mo12271u(-1123028551);
                C36709a2.m109701M(null, null, function03, null, interfaceC3048aMo12172C, (i16 << 3) & 896, 11);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            function06 = function05;
            function07 = function03;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jj1.q
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C36731c0.m109834B(state, function07, function06, affiliateViewModel, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: z */
    public static final Unit m109888z() {
        return Unit.f159932a;
    }
}

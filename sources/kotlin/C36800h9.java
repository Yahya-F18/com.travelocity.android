package kotlin;

import android.content.Context;
import android.content.Intent;
import androidx.compose.foundation.C1882e;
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
import androidx.compose.material.C2738f2;
import androidx.compose.material.EnumC2743g2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.p019ui.platform.InterfaceC3514p2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.ReqResponseLog;
import com.expediagroup.egds.components.core.composables.C18452r;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import du3.C23268a;
import io.ably.lib.transport.Defaults;
import java.util.Iterator;
import java.util.List;
import kk1.C40627c1;
import kotlin.C20475j;
import kotlin.C36723b4;
import kotlin.C36800h9;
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
import lk1.InterfaceC44157c;
import md0.AffiliatesClientContextInput;
import md0.AffiliatesCreateLinkRequestInput;
import md0.ContextInput;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.p482ws.WebSocketProtocol;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p005a3.C0149a;
import p307i2.C33519j;
import p317ic.CreateLinkMutation;
import p378kc.AffiliatesButton;
import p378kc.AffiliatesButtonAction;
import p378kc.AffiliatesCloseAction;
import p378kc.AffiliatesCopyLinkAction;
import p378kc.AffiliatesCreateCustomLinkSuccessResponse;
import p378kc.AffiliatesCreateTagForm;
import p378kc.AffiliatesCustomLinkForm;
import p378kc.AffiliatesDescriptiveLinkForm;
import p378kc.AffiliatesDownloadImages;
import p378kc.AffiliatesDownloadImagesGalleryForm;
import p378kc.AffiliatesIconText;
import p378kc.AffiliatesLodgingInfo;
import p378kc.AffiliatesShareLinkAction;
import p378kc.AffiliatesStandardLink;
import p378kc.AffiliatesSwitch;
import p378kc.AffiliatesTransitionButton;
import p378kc.LinkSheetFailureContentFragment;
import p378kc.LodgingLinkSheetContentFragment;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import pc3.EnumC59867a;
import re.EgdsStylizedTextFragment;
import rz2.C66903q;
import s72.C68037m;
import sk1.LodgingLinkSheetSuccessModel;
import sk1.VanityLinkMutationCurrentStateModel;
import tz2.AbstractC74583o;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uk1.C75879b;
import uz2.AbstractC76863d;
import xb3.AbstractC82436f;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;
import xv3.InterfaceC84103o0;

/* compiled from: DescriptiveLinkComponents.kt */
@Metadata(m122959d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001am\u0010\u0011\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0011\u0010\u0012\u001a_\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u000e\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u00132\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0016\u0010\u0017\u001a/\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0019\u0010\u001a\u001a/\u0010\u001d\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0017\u0010!\u001a\u00020\t2\u0006\u0010 \u001a\u00020\u001fH\u0001¢\u0006\u0004\b!\u0010\"\u001a/\u0010$\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020#2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000eH\u0001¢\u0006\u0004\b$\u0010%\u001a\u0017\u0010(\u001a\u00020\t2\u0006\u0010'\u001a\u00020&H\u0001¢\u0006\u0004\b(\u0010)\u001a\u0017\u0010,\u001a\u00020\t2\u0006\u0010+\u001a\u00020*H\u0007¢\u0006\u0004\b,\u0010-\u001a/\u0010/\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020#2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010.\u001a\u00020\u000eH\u0001¢\u0006\u0004\b/\u0010%\u001aE\u00104\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020#2\b\u00101\u001a\u0004\u0018\u0001002\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e022\u0006\u0010\u0007\u001a\u00020\u00062\f\u00103\u001a\b\u0012\u0004\u0012\u00020\u000e02H\u0001¢\u0006\u0004\b4\u00105\u001a\u001f\u00106\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020#H\u0003¢\u0006\u0004\b6\u00107¨\u00068"}, m122960d2 = {"Lmd0/s7;", "clientContext", "Lmd0/u40;", "context", "Lmd0/v9;", ReqResponseLog.KEY_REQUEST, "Ljj1/b4;", "viewModel", "Lkotlin/Function0;", "", "onDismiss", "onViewStats", "Lcq1/j;", "bottomSheetDialogHelper", "", "isAffiliateTagFormAvailable", "switchState", "C", "(Lmd0/s7;Lmd0/u40;Lmd0/v9;Ljj1/b4;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lcq1/j;ZZLandroidx/compose/runtime/a;II)V", "Luz2/d;", "Lic/o$c;", "stateData", "x", "(Ljj1/b4;Luz2/d;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lcq1/j;ZZLandroidx/compose/runtime/a;II)V", "affiliateLinkMutationResponse", "U", "(Lic/o$c;Ljj1/b4;Lcq1/j;ZLandroidx/compose/runtime/a;I)V", "Lkc/zz;", "data", "M", "(Lkc/zz;Ljj1/b4;Lcq1/j;ZLandroidx/compose/runtime/a;I)V", "Lkc/c3;", "shareButton", "Y", "(Lkc/c3;Landroidx/compose/runtime/a;I)V", "Lsk1/c;", "Q", "(Lsk1/c;Ljj1/b4;Lcq1/j;ZLandroidx/compose/runtime/a;I)V", "Lkc/di;", "affiliatesLodgingInfo", "O", "(Lkc/di;Landroidx/compose/runtime/a;I)V", "Lkc/ce;", "affiliatesIconText", "W", "(Lkc/ce;Landroidx/compose/runtime/a;I)V", "defaultSwitchState", "I", "Lkc/r8;", "customLinkData", "Ln0/i1;", "isCopied", Defaults.ABLY_VERSION_PARAM, "(Lsk1/c;Lkc/r8;Ln0/i1;Ljj1/b4;Ln0/i1;Landroidx/compose/runtime/a;I)V", "S", "(Ljj1/b4;Lsk1/c;Landroidx/compose/runtime/a;I)V", "affiliate_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: jj1.h9 */
/* loaded from: classes18.dex */
public final class C36800h9 {

    /* compiled from: DescriptiveLinkComponents.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.affiliate.DescriptiveLinkComponentsKt$CreateAffiliateLinkMutation$3$1", m123675f = "DescriptiveLinkComponents.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: jj1.h9$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f141436d;

        /* renamed from: e */
        public final /* synthetic */ C2738f2 f141437e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f141438f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C2738f2 c2738f2, Function0<Unit> function0, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f141437e = c2738f2;
            this.f141438f = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f141437e, this.f141438f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f141436d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (this.f141437e.m10805e() == EnumC2743g2.Hidden) {
                this.f141438f.invoke();
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: DescriptiveLinkComponents.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: jj1.h9$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C36723b4 f141439d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53426d3<C36723b4.AffiliateLinkMutationState> f141440e;

        /* renamed from: f */
        public final /* synthetic */ C36825ja f141441f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC74583o f141442g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC44157c f141443h;

        /* renamed from: i */
        public final /* synthetic */ Context f141444i;

        /* renamed from: j */
        public final /* synthetic */ Function0<Unit> f141445j;

        /* renamed from: k */
        public final /* synthetic */ Function0<Unit> f141446k;

        /* renamed from: l */
        public final /* synthetic */ C20475j f141447l;

        /* renamed from: m */
        public final /* synthetic */ boolean f141448m;

        /* renamed from: n */
        public final /* synthetic */ boolean f141449n;

        public b(C36723b4 c36723b4, InterfaceC53426d3<C36723b4.AffiliateLinkMutationState> interfaceC53426d3, C36825ja c36825ja, AbstractC74583o abstractC74583o, InterfaceC44157c interfaceC44157c, Context context, Function0<Unit> function0, Function0<Unit> function02, C20475j c20475j, boolean z14, boolean z15) {
            this.f141439d = c36723b4;
            this.f141440e = interfaceC53426d3;
            this.f141441f = c36825ja;
            this.f141442g = abstractC74583o;
            this.f141443h = interfaceC44157c;
            this.f141444i = context;
            this.f141445j = function0;
            this.f141446k = function02;
            this.f141447l = c20475j;
            this.f141448m = z14;
            this.f141449n = z15;
        }

        /* renamed from: h */
        public static final Unit m110276h(C36825ja c36825ja, AbstractC74583o abstractC74583o, InterfaceC44157c interfaceC44157c, Context context, Function0 function0) {
            c36825ja.m110314p3(abstractC74583o, interfaceC44157c, context, function0);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m110277g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1740665027, i14, -1, "com.eg.shareduicomponents.affiliate.CreateAffiliateLinkMutation.<anonymous> (DescriptiveLinkComponents.kt:130)");
            }
            C36723b4 c36723b4 = this.f141439d;
            AbstractC76863d<CreateLinkMutation.Data> abstractC76863dM109815a = this.f141440e.getValue().m109815a();
            interfaceC3048a.mo12271u(-1983250488);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f141441f) | interfaceC3048a.mo12203Q(this.f141442g) | interfaceC3048a.mo12203Q(this.f141443h) | interfaceC3048a.mo12203Q(this.f141444i) | interfaceC3048a.mo12268t(this.f141445j);
            final C36825ja c36825ja = this.f141441f;
            final AbstractC74583o abstractC74583o = this.f141442g;
            final InterfaceC44157c interfaceC44157c = this.f141443h;
            final Context context = this.f141444i;
            final Function0<Unit> function0 = this.f141445j;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                Function0 function02 = new Function0() { // from class: jj1.i9
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C36800h9.b.m110276h(c36825ja, abstractC74583o, interfaceC44157c, context, function0);
                    }
                };
                interfaceC3048a.mo12187I(function02);
                objMo12199O = function02;
            }
            interfaceC3048a.mo12262r();
            C36800h9.m110272x(c36723b4, abstractC76863dM109815a, (Function0) objMo12199O, this.f141446k, this.f141447l, this.f141448m, this.f141449n, interfaceC3048a, (AbstractC76863d.f311893d << 3) | (C20475j.f70343e << 12), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m110277g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: DescriptiveLinkComponents.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.affiliate.DescriptiveLinkComponentsKt$MainLinkComponent$1$1", m123675f = "DescriptiveLinkComponents.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: jj1.h9$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f141450d;

        /* renamed from: e */
        public final /* synthetic */ LodgingLinkSheetSuccessModel f141451e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f141452f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(LodgingLinkSheetSuccessModel lodgingLinkSheetSuccessModel, InterfaceC74590v interfaceC74590v, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f141451e = lodgingLinkSheetSuccessModel;
            this.f141452f = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f141451e, this.f141452f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f141450d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            List<LodgingLinkSheetContentFragment.ImpressionAnalytic> listM215904f = this.f141451e.m215904f();
            if (listM215904f != null) {
                InterfaceC74590v interfaceC74590v = this.f141452f;
                Iterator<T> it = listM215904f.iterator();
                while (it.hasNext()) {
                    C75879b.m237822l1(interfaceC74590v, ((LodgingLinkSheetContentFragment.ImpressionAnalytic) it.next()).getAffiliatesImpressionAnalyticEvent(), "Create Link Panel");
                }
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: A */
    public static final Unit m110222A(Function0 function0, AbstractC76863d abstractC76863d, C36723b4 c36723b4, InterfaceC74590v interfaceC74590v) {
        CreateLinkMutation.CreateAffiliateLink createAffiliateLink;
        function0.invoke();
        CreateLinkMutation.Data data = (CreateLinkMutation.Data) abstractC76863d.mo240752a();
        if (data != null && (createAffiliateLink = data.getCreateAffiliateLink()) != null) {
            c36723b4.m109754B4(createAffiliateLink, "Create Link Panel", interfaceC74590v);
        }
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final Unit m110223B(C36723b4 c36723b4, AbstractC76863d abstractC76863d, Function0 function0, Function0 function02, C20475j c20475j, boolean z14, boolean z15, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m110272x(c36723b4, abstractC76863d, function0, function02, c20475j, z14, z15, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0364  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0382  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0391  */
    /* JADX WARN: Removed duplicated region for block: B:185:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0104  */
    /* renamed from: C */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m110224C(md0.AffiliatesClientContextInput r29, md0.ContextInput r30, md0.AffiliatesCreateLinkRequestInput r31, @org.jetbrains.annotations.NotNull final kotlin.C36723b4 r32, kotlin.jvm.functions.Function0<kotlin.Unit> r33, kotlin.jvm.functions.Function0<kotlin.Unit> r34, @org.jetbrains.annotations.NotNull final kotlin.C20475j r35, final boolean r36, final boolean r37, androidx.compose.runtime.InterfaceC3048a r38, final int r39, final int r40) {
        /*
            Method dump skipped, instructions count: 934
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C36800h9.m110224C(md0.s7, md0.u40, md0.v9, jj1.b4, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, cq1.j, boolean, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: D */
    public static final Unit m110225D() {
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Unit m110226E() {
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final boolean m110227F(C36825ja c36825ja, AbstractC74583o abstractC74583o, InterfaceC44157c interfaceC44157c, Context context, Function0 function0, EnumC2743g2 newState) {
        Intrinsics.checkNotNullParameter(newState, "newState");
        if (newState != EnumC2743g2.Hidden) {
            return true;
        }
        c36825ja.m110314p3(abstractC74583o, interfaceC44157c, context, function0);
        return true;
    }

    /* renamed from: G */
    public static final Unit m110228G(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241645k(semantics);
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final Unit m110229H(AffiliatesClientContextInput affiliatesClientContextInput, ContextInput contextInput, AffiliatesCreateLinkRequestInput affiliatesCreateLinkRequestInput, C36723b4 c36723b4, Function0 function0, Function0 function02, C20475j c20475j, boolean z14, boolean z15, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m110224C(affiliatesClientContextInput, contextInput, affiliatesCreateLinkRequestInput, c36723b4, function0, function02, c20475j, z14, z15, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final void m110230I(@NotNull final LodgingLinkSheetSuccessModel data, @NotNull final C36723b4 viewModel, @NotNull final C20475j bottomSheetDialogHelper, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(bottomSheetDialogHelper, "bottomSheetDialogHelper");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-424172728);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(viewModel) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(bottomSheetDialogHelper) : interfaceC3048aMo12172C.mo12203Q(bottomSheetDialogHelper) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 2048 : 1024;
        }
        int i16 = i15;
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-424172728, i16, -1, "com.eg.shareduicomponents.affiliate.CreateLinkComponent (DescriptiveLinkComponents.kt:389)");
            }
            final InterfaceC3514p2 interfaceC3514p2 = (InterfaceC3514p2) interfaceC3048aMo12172C.mo12231e(C3448c1.m14936q());
            interfaceC3048aMo12172C.mo12271u(264915143);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.TRUE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(264916949);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53513x2.m167685f(Boolean.valueOf(z14), null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(264920072);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = C53513x2.m167685f(new VanityLinkMutationCurrentStateModel(null, null, null, 7, null), null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            InterfaceC53449i1 interfaceC53449i13 = (InterfaceC53449i1) objMo12199O3;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(264922920);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            final InterfaceC53449i1 interfaceC53449i14 = (InterfaceC53449i1) objMo12199O4;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(264924648);
            Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O5 == companion.m12453a()) {
                objMo12199O5 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O5);
            }
            InterfaceC53449i1 interfaceC53449i15 = (InterfaceC53449i1) objMo12199O5;
            interfaceC3048aMo12172C.mo12262r();
            C36962w3.m110438s(viewModel, interfaceC53449i1, interfaceC53449i13, interfaceC53449i14, interfaceC3048aMo12172C, ((i16 >> 3) & 14) | 3504);
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierM7571f = C2043r1.m7571f(C1998d1.m7350m(companion2, C18518c.f60317a.m48144E5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 2, null), 0.0f, 1, null);
            interfaceC3048aMo12172C.mo12271u(264937508);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(interfaceC3514p2);
            Object objMo12199O6 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O6 == companion.m12453a()) {
                objMo12199O6 = new Function0() { // from class: jj1.d9
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C36800h9.m110231J(interfaceC3514p2);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O6);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM8471d = C2258n.m8471d(modifierM7571f, false, null, null, (Function0) objMo12199O6, 7, null);
            InterfaceC3070c.Companion companion3 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion3.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM8471d);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion4.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion4.m14362f());
            C2024l c2024l = C2024l.f10204a;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), companion3.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, companion2);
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion4.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion4.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048aMo12172C.mo12271u(-624062049);
            Object objMo12199O7 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O7 == companion.m12453a()) {
                objMo12199O7 = new Function1() { // from class: jj1.e9
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C36800h9.m110232K(interfaceC53449i14, ((Boolean) obj).booleanValue());
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O7);
            }
            Function1 function1 = (Function1) objMo12199O7;
            interfaceC3048aMo12172C.mo12262r();
            int i17 = i16 << 6;
            int i18 = i17 & 896;
            C36962w3.m110434o(interfaceC53449i12, interfaceC53449i13, data, viewModel, bottomSheetDialogHelper, interfaceC53449i15, function1, interfaceC3048aMo12172C, 1769526 | i18 | (i17 & 7168) | (C20475j.f70343e << 12) | (i17 & 57344));
            interfaceC3048aMo12172C.mo12271u(-624060532);
            if (!viewModel.getCreateTagFormStatus()) {
                C36962w3.m110430k(interfaceC53449i1, (VanityLinkMutationCurrentStateModel) interfaceC53449i13.getValue(), data, interfaceC53449i15, interfaceC3048aMo12172C, i18 | 3078);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12271u(1588107179);
            if (((Boolean) interfaceC53449i14.getValue()).booleanValue()) {
                C36741ca.m110027K(interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jj1.f9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C36800h9.m110233L(data, viewModel, bottomSheetDialogHelper, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: J */
    public static final Unit m110231J(InterfaceC3514p2 interfaceC3514p2) {
        if (interfaceC3514p2 != null) {
            interfaceC3514p2.mo14995b();
        }
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final Unit m110232K(InterfaceC53449i1 interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final Unit m110233L(LodgingLinkSheetSuccessModel lodgingLinkSheetSuccessModel, C36723b4 c36723b4, C20475j c20475j, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m110230I(lodgingLinkSheetSuccessModel, c36723b4, c20475j, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: M */
    public static final void m110234M(@NotNull final LodgingLinkSheetContentFragment data, @NotNull final C36723b4 viewModel, @NotNull final C20475j bottomSheetDialogHelper, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        boolean z15;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(bottomSheetDialogHelper, "bottomSheetDialogHelper");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1110942688);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(viewModel) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(bottomSheetDialogHelper) : interfaceC3048aMo12172C.mo12203Q(bottomSheetDialogHelper) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            z15 = z14;
            i15 |= interfaceC3048aMo12172C.mo12274v(z15) ? 2048 : 1024;
        } else {
            z15 = z14;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1110942688, i15, -1, "com.eg.shareduicomponents.affiliate.HandleLodgingSuccessResponse (DescriptiveLinkComponents.kt:255)");
            }
            AffiliatesCloseAction affiliatesCloseAction = data.getCloseAction().getAffiliatesCloseAction();
            LodgingLinkSheetContentFragment.StatsLink statsLink = data.getStatsLink();
            AffiliatesStandardLink affiliatesStandardLink = statsLink != null ? statsLink.getAffiliatesStandardLink() : null;
            AffiliatesLodgingInfo affiliatesLodgingInfo = data.getLodgingInfo().getAffiliatesLodgingInfo();
            LodgingLinkSheetContentFragment.Switch r44 = data.getSwitch();
            AffiliatesSwitch affiliatesSwitch = r44 != null ? r44.getAffiliatesSwitch() : null;
            AffiliatesDescriptiveLinkForm affiliatesDescriptiveLinkForm = data.getDescriptiveLinkForm().getAffiliatesDescriptiveLinkForm();
            LodgingLinkSheetContentFragment.CustomLinkForm customLinkForm = data.getCustomLinkForm();
            AffiliatesCustomLinkForm affiliatesCustomLinkForm = customLinkForm != null ? customLinkForm.getAffiliatesCustomLinkForm() : null;
            LodgingLinkSheetContentFragment.CreateTagForm createTagForm = data.getCreateTagForm();
            AffiliatesCreateTagForm affiliatesCreateTagForm = createTagForm != null ? createTagForm.getAffiliatesCreateTagForm() : null;
            AffiliatesIconText affiliatesIconText = data.getStatusMessage().getAffiliatesIconText();
            LodgingLinkSheetContentFragment.DownloadImages downloadImages = data.getDownloadImages();
            AffiliatesDownloadImages affiliatesDownloadImages = downloadImages != null ? downloadImages.getAffiliatesDownloadImages() : null;
            LodgingLinkSheetContentFragment.DownloadImagesGalleryForm downloadImagesGalleryForm = data.getDownloadImagesGalleryForm();
            viewModel.m109799q4(new LodgingLinkSheetSuccessModel(affiliatesCloseAction, affiliatesStandardLink, affiliatesLodgingInfo, affiliatesSwitch, affiliatesDescriptiveLinkForm, affiliatesCustomLinkForm, affiliatesCreateTagForm, affiliatesIconText, affiliatesDownloadImages, downloadImagesGalleryForm != null ? downloadImagesGalleryForm.getAffiliatesDownloadImagesGalleryForm() : null, data.getShareToBlog().getAffiliatesShareToBlog(), data.getOnloadAction().getAffiliatesCopyLinkAction(), data.m120381g()));
            viewModel.m109797o4(false);
            m110238Q(viewModel.getLodgingLinkSheetSuccessModelData(), viewModel, bottomSheetDialogHelper, z15, interfaceC3048aMo12172C, (i15 & 112) | (C20475j.f70343e << 6) | (i15 & 896) | (i15 & 7168));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jj1.g9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C36800h9.m110235N(data, viewModel, bottomSheetDialogHelper, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: N */
    public static final Unit m110235N(LodgingLinkSheetContentFragment lodgingLinkSheetContentFragment, C36723b4 c36723b4, C20475j c20475j, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m110234M(lodgingLinkSheetContentFragment, c36723b4, c20475j, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: O */
    public static final void m110236O(@NotNull final AffiliatesLodgingInfo affiliatesLodgingInfo, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(affiliatesLodgingInfo, "affiliatesLodgingInfo");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1734953974);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(affiliatesLodgingInfo) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1734953974, i15, -1, "com.eg.shareduicomponents.affiliate.LodgingInfoComponent (DescriptiveLinkComponents.kt:340)");
            }
            C18465v0.m46468a(affiliatesLodgingInfo.getPropertyName(), new AbstractC52073a.e(EnumC52076d.f208149f, null, C33519j.INSTANCE.m99530f(), null, 10, null), C3519q2.m15206a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b), 7, null), "linkPropertyName"), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.e.f208129f << 3, 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jj1.s8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C36800h9.m110237P(affiliatesLodgingInfo, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: P */
    public static final Unit m110237P(AffiliatesLodgingInfo affiliatesLodgingInfo, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m110236O(affiliatesLodgingInfo, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final void m110238Q(@NotNull LodgingLinkSheetSuccessModel data, @NotNull C36723b4 viewModel, @NotNull C20475j bottomSheetDialogHelper, boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final LodgingLinkSheetSuccessModel lodgingLinkSheetSuccessModel;
        final C36723b4 c36723b4;
        final C20475j c20475j;
        final boolean z15;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(bottomSheetDialogHelper, "bottomSheetDialogHelper");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1831846917);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(viewModel) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(bottomSheetDialogHelper) : interfaceC3048aMo12172C.mo12203Q(bottomSheetDialogHelper) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            z15 = z14;
            c20475j = bottomSheetDialogHelper;
            c36723b4 = viewModel;
            lodgingLinkSheetSuccessModel = data;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1831846917, i15, -1, "com.eg.shareduicomponents.affiliate.MainLinkComponent (DescriptiveLinkComponents.kt:324)");
            }
            InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            List<LodgingLinkSheetContentFragment.ImpressionAnalytic> listM215904f = data.m215904f();
            interfaceC3048aMo12172C.mo12271u(897485596);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(data) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new c(data, interfaceC74590vM234673a, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(listM215904f, (Function2) objMo12199O, interfaceC3048aMo12172C, 0);
            m110230I(data, viewModel, bottomSheetDialogHelper, z14, interfaceC3048aMo12172C, (i15 & WebSocketProtocol.PAYLOAD_SHORT) | (C20475j.f70343e << 6) | (i15 & 896) | (i15 & 7168));
            lodgingLinkSheetSuccessModel = data;
            c36723b4 = viewModel;
            c20475j = bottomSheetDialogHelper;
            z15 = z14;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jj1.c9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C36800h9.m110239R(lodgingLinkSheetSuccessModel, c36723b4, c20475j, z15, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: R */
    public static final Unit m110239R(LodgingLinkSheetSuccessModel lodgingLinkSheetSuccessModel, C36723b4 c36723b4, C20475j c20475j, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m110238Q(lodgingLinkSheetSuccessModel, c36723b4, c20475j, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: S */
    public static final void m110240S(final C36723b4 c36723b4, final LodgingLinkSheetSuccessModel lodgingLinkSheetSuccessModel, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(275557454);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(c36723b4) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(lodgingLinkSheetSuccessModel) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(275557454, i15, -1, "com.eg.shareduicomponents.affiliate.PhotoSelectionSection (DescriptiveLinkComponents.kt:512)");
            }
            if (C36721b2.m109737c((AbstractC74583o) interfaceC3048aMo12172C.mo12231e(C66903q.m209714M()))) {
                int i16 = i15;
                AffiliatesDownloadImages downloadImages = lodgingLinkSheetSuccessModel.getDownloadImages();
                if (downloadImages != null) {
                    AffiliatesDownloadImagesGalleryForm downloadImagesGalleryForm = lodgingLinkSheetSuccessModel.getDownloadImagesGalleryForm();
                    interfaceC3048aMo12172C.mo12271u(1295395769);
                    if (downloadImagesGalleryForm != null) {
                        C18452r.m46347a(C1882e.m6778d(C1998d1.m7350m(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48477u5(interfaceC3048aMo12172C, C18518c.f60318b), 1, null), C18516a.f60310a.m47271Ug(interfaceC3048aMo12172C, C18516a.f60311b), null, 2, null), interfaceC3048aMo12172C, 0);
                        AffiliatesLodgingInfo lodgingInfo = lodgingLinkSheetSuccessModel.getLodgingInfo();
                        String propertyName = lodgingInfo != null ? lodgingInfo.getPropertyName() : null;
                        if (propertyName == null) {
                            propertyName = "";
                        }
                        C40627c1.m122074n(c36723b4, propertyName, downloadImages, downloadImagesGalleryForm, interfaceC3048aMo12172C, i16 & 14);
                        Unit unit = Unit.f159932a;
                    }
                    interfaceC3048aMo12172C.mo12262r();
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jj1.q8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C36800h9.m110241T(c36723b4, lodgingLinkSheetSuccessModel, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: T */
    public static final Unit m110241T(C36723b4 c36723b4, LodgingLinkSheetSuccessModel lodgingLinkSheetSuccessModel, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m110240S(c36723b4, lodgingLinkSheetSuccessModel, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: U */
    public static final void m110242U(@NotNull final CreateLinkMutation.Data affiliateLinkMutationResponse, @NotNull C36723b4 viewModel, @NotNull C20475j bottomSheetDialogHelper, boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final boolean z15;
        final C20475j c20475j;
        final C36723b4 c36723b4;
        Intrinsics.checkNotNullParameter(affiliateLinkMutationResponse, "affiliateLinkMutationResponse");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(bottomSheetDialogHelper, "bottomSheetDialogHelper");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2014614239);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(affiliateLinkMutationResponse) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(viewModel) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(bottomSheetDialogHelper) : interfaceC3048aMo12172C.mo12203Q(bottomSheetDialogHelper) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            z15 = z14;
            c20475j = bottomSheetDialogHelper;
            c36723b4 = viewModel;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2014614239, i15, -1, "com.eg.shareduicomponents.affiliate.ResponseHandler (DescriptiveLinkComponents.kt:227)");
            }
            String str = affiliateLinkMutationResponse.getCreateAffiliateLink().get__typename();
            if (str.contentEquals("AffiliatesCreateLinkLodgingSuccessResponse")) {
                interfaceC3048aMo12172C.mo12271u(-1032214232);
                LodgingLinkSheetContentFragment lodgingLinkSheetContentFragment = affiliateLinkMutationResponse.getCreateAffiliateLink().getLodgingLinkSheetContentFragment();
                if (lodgingLinkSheetContentFragment == null) {
                    z15 = z14;
                    c20475j = bottomSheetDialogHelper;
                    c36723b4 = viewModel;
                } else {
                    m110234M(lodgingLinkSheetContentFragment, viewModel, bottomSheetDialogHelper, z14, interfaceC3048aMo12172C, (i15 & 112) | (C20475j.f70343e << 6) | (i15 & 896) | (i15 & 7168));
                    c36723b4 = viewModel;
                    c20475j = bottomSheetDialogHelper;
                    z15 = z14;
                }
                interfaceC3048aMo12172C.mo12262r();
            } else {
                z15 = z14;
                c20475j = bottomSheetDialogHelper;
                c36723b4 = viewModel;
                if (str.contentEquals("AffiliatesCreateLinkDefaultSuccessResponse")) {
                    interfaceC3048aMo12172C.mo12271u(-1032204550);
                    interfaceC3048aMo12172C.mo12262r();
                    affiliateLinkMutationResponse.getCreateAffiliateLink().getDefaultLinkSheetContentFragment();
                } else if (str.contentEquals("AffiliatesCreateLinkFailureResponse")) {
                    interfaceC3048aMo12172C.mo12271u(-1032198441);
                    LinkSheetFailureContentFragment linkSheetFailureContentFragment = affiliateLinkMutationResponse.getCreateAffiliateLink().getLinkSheetFailureContentFragment();
                    if (linkSheetFailureContentFragment != null) {
                        C36962w3.m110432m(linkSheetFailureContentFragment, interfaceC3048aMo12172C, 0);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    interfaceC3048aMo12172C.mo12271u(-1933206470);
                    interfaceC3048aMo12172C.mo12262r();
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jj1.b9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C36800h9.m110243V(affiliateLinkMutationResponse, c36723b4, c20475j, z15, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: V */
    public static final Unit m110243V(CreateLinkMutation.Data data, C36723b4 c36723b4, C20475j c20475j, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m110242U(data, c36723b4, c20475j, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: W */
    public static final void m110244W(@NotNull final AffiliatesIconText affiliatesIconText, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(affiliatesIconText, "affiliatesIconText");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(334930689);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(affiliatesIconText) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(334930689, i15, -1, "com.eg.shareduicomponents.affiliate.SaveToHistory (DescriptiveLinkComponents.kt:355)");
            }
            InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
            C2008g.e eVarM7426g = C2008g.f10113a.m7426g();
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(companion, 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 13, null), "linkSavedToHistory");
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(eVarM7426g, cVarM12806i, interfaceC3048aMo12172C, 54);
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
            C18470y.m46500a(C18515R.drawable.icon__check_circle, EnumC59867a.f237976g, null, null, Integer.valueOf(EnumC52075c.f208136g.getColor()), interfaceC3048aMo12172C, 48, 12);
            interfaceC3048aMo12172C.mo12271u(-1990004066);
            EgdsStylizedTextFragment egdsStylizedTextFragment = affiliatesIconText.getText().getEgdsStylizedTextFragment();
            C18465v0.m46468a(egdsStylizedTextFragment.getText(), new AbstractC52073a.b(EnumC52076d.f208148e, C68037m.m213518a(egdsStylizedTextFragment.getTheme()), C33519j.INSTANCE.m99525a(), null, 8, null), C1998d1.m7352o(companion, c18518c.m48112A5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 0.0f, 14, null), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.b.f208126f << 3, 56);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jj1.r8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C36800h9.m110245X(affiliatesIconText, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: X */
    public static final Unit m110245X(AffiliatesIconText affiliatesIconText, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m110244W(affiliatesIconText, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: Y */
    public static final void m110246Y(@NotNull final AffiliatesButton shareButton, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(shareButton, "shareButton");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-684765334);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(shareButton) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-684765334, i15, -1, "com.eg.shareduicomponents.affiliate.ShareButton (DescriptiveLinkComponents.kt:285)");
            }
            final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            final Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            AffiliatesShareLinkAction affiliatesShareLinkAction = shareButton.getAction().getAffiliatesButtonAction().getAffiliatesShareLinkAction();
            final String url = affiliatesShareLinkAction != null ? affiliatesShareLinkAction.getUrl() : null;
            EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Tertiary(EnumC82438h.f340253g, null, 2, null), new AbstractC82436f.Leading(C18515R.drawable.icon__share, null, 2, null), "Share Link", false, false, false, null, Constants.SWIPE_MIN_DISTANCE, null);
            interfaceC3048aMo12172C.mo12271u(-1826747663);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(url) | interfaceC3048aMo12172C.mo12203Q(context) | interfaceC3048aMo12172C.mo12203Q(shareButton) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: jj1.o8
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C36800h9.m110247Z(context, shareButton, url, interfaceC74590vM234673a);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O, C3519q2.m15206a(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), "linkShareButton"), null, interfaceC3048aMo12172C, 384, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jj1.p8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C36800h9.m110249a0(shareButton, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: Z */
    public static final Unit m110247Z(Context context, AffiliatesButton affiliatesButton, String str, InterfaceC74590v interfaceC74590v) {
        Intent intent = new Intent();
        intent.setAction("android.intent.action.SEND");
        intent.putExtra("android.intent.extra.TEXT", str);
        intent.setType("text/plain");
        intent.setFlags(268435456);
        C0149a.startActivity(context, Intent.createChooser(intent, null), null);
        AffiliatesShareLinkAction affiliatesShareLinkAction = affiliatesButton.getAction().getAffiliatesButtonAction().getAffiliatesShareLinkAction();
        if (affiliatesShareLinkAction != null) {
            C75879b.m237709D1(interfaceC74590v, affiliatesShareLinkAction, "Create Link Panel");
        }
        return Unit.f159932a;
    }

    /* renamed from: a0 */
    public static final Unit m110249a0(AffiliatesButton affiliatesButton, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m110246Y(affiliatesButton, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final void m110270v(@NotNull final LodgingLinkSheetSuccessModel data, final AffiliatesCreateCustomLinkSuccessResponse affiliatesCreateCustomLinkSuccessResponse, @NotNull final InterfaceC53449i1<Boolean> switchState, @NotNull final C36723b4 viewModel, @NotNull final InterfaceC53449i1<Boolean> isCopied, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        AffiliatesDescriptiveLinkForm.CopyButton copyButton;
        AffiliatesTransitionButton affiliatesTransitionButton;
        AffiliatesTransitionButton.TransitionButton transitionButton;
        AffiliatesButton affiliatesButton;
        AffiliatesButton.Action action;
        AffiliatesButtonAction affiliatesButtonAction;
        AffiliatesDescriptiveLinkForm.ShareButton shareButton;
        AffiliatesDescriptiveLinkForm.CopyButton copyButton2;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(switchState, "switchState");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(isCopied, "isCopied");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1976997910);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(affiliatesCreateCustomLinkSuccessResponse) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(switchState) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(viewModel) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(isCopied) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1976997910, i15, -1, "com.eg.shareduicomponents.affiliate.AffiliateCreateLinkComponent (DescriptiveLinkComponents.kt:442)");
            }
            interfaceC3048aMo12172C.mo12271u(312187005);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            AffiliatesCopyLinkAction affiliatesCopyLinkAction = null;
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            AffiliatesLodgingInfo lodgingInfo = data.getLodgingInfo();
            interfaceC3048aMo12172C.mo12271u(312188827);
            if (lodgingInfo != null) {
                m110236O(lodgingInfo, interfaceC3048aMo12172C, 0);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            int i16 = i15 >> 3;
            C36962w3.m110443x(data, switchState, viewModel, interfaceC3048aMo12172C, (i15 & 14) | (i16 & 112) | (i16 & 896));
            if (affiliatesCreateCustomLinkSuccessResponse != null) {
                interfaceC3048aMo12172C.mo12271u(1088162645);
                C36741ca.m110070x(affiliatesCreateCustomLinkSuccessResponse.getLabel(), affiliatesCreateCustomLinkSuccessResponse.getUrl(), affiliatesCreateCustomLinkSuccessResponse.getUrlDescription(), interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(1088344274);
                AffiliatesDescriptiveLinkForm descriptiveLinkForm = data.getDescriptiveLinkForm();
                if (descriptiveLinkForm != null) {
                    C36741ca.m110070x(descriptiveLinkForm.getLabel(), descriptiveLinkForm.getUrl(), null, interfaceC3048aMo12172C, 384);
                    Unit unit2 = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            if (affiliatesCreateCustomLinkSuccessResponse == null) {
                interfaceC3048aMo12172C.mo12271u(1088533436);
                AffiliatesDescriptiveLinkForm descriptiveLinkForm2 = data.getDescriptiveLinkForm();
                AffiliatesTransitionButton affiliatesTransitionButton2 = (descriptiveLinkForm2 == null || (copyButton2 = descriptiveLinkForm2.getCopyButton()) == null) ? null : copyButton2.getAffiliatesTransitionButton();
                interfaceC3048aMo12172C.mo12271u(312211260);
                if (affiliatesTransitionButton2 != null) {
                    C36741ca.m110019C(affiliatesTransitionButton2, interfaceC53449i1, isCopied, interfaceC3048aMo12172C, ((i15 >> 6) & 896) | 48);
                    Unit unit3 = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
                AffiliatesDescriptiveLinkForm descriptiveLinkForm3 = data.getDescriptiveLinkForm();
                AffiliatesButton affiliatesButton2 = (descriptiveLinkForm3 == null || (shareButton = descriptiveLinkForm3.getShareButton()) == null) ? null : shareButton.getAffiliatesButton();
                if (affiliatesButton2 != null) {
                    m110246Y(affiliatesButton2, interfaceC3048aMo12172C, 0);
                    Unit unit4 = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(1088926609);
                interfaceC3048aMo12172C.mo12271u(312223590);
                C36741ca.m110019C(affiliatesCreateCustomLinkSuccessResponse.getCopyButton().getAffiliatesTransitionButton(), interfaceC53449i1, isCopied, interfaceC3048aMo12172C, ((i15 >> 6) & 896) | 48);
                interfaceC3048aMo12172C.mo12262r();
                m110246Y(affiliatesCreateCustomLinkSuccessResponse.getShareButton().getAffiliatesButton(), interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            }
            AffiliatesIconText statusMessage = data.getStatusMessage();
            interfaceC3048aMo12172C.mo12271u(312229812);
            if (statusMessage != null) {
                m110244W(statusMessage, interfaceC3048aMo12172C, 0);
                Unit unit5 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            m110240S(viewModel, data, interfaceC3048aMo12172C, ((i15 << 3) & 112) | ((i15 >> 9) & 14));
            if (((Boolean) interfaceC53449i1.getValue()).booleanValue()) {
                if (affiliatesCreateCustomLinkSuccessResponse == null) {
                    interfaceC3048aMo12172C.mo12271u(1089351960);
                    AffiliatesDescriptiveLinkForm descriptiveLinkForm4 = data.getDescriptiveLinkForm();
                    if (descriptiveLinkForm4 != null && (copyButton = descriptiveLinkForm4.getCopyButton()) != null && (affiliatesTransitionButton = copyButton.getAffiliatesTransitionButton()) != null && (transitionButton = affiliatesTransitionButton.getTransitionButton()) != null && (affiliatesButton = transitionButton.getAffiliatesButton()) != null && (action = affiliatesButton.getAction()) != null && (affiliatesButtonAction = action.getAffiliatesButtonAction()) != null) {
                        affiliatesCopyLinkAction = affiliatesButtonAction.getAffiliatesCopyLinkAction();
                    }
                    if (affiliatesCopyLinkAction != null) {
                        C36741ca.m110029M(affiliatesCopyLinkAction, interfaceC53449i1, interfaceC3048aMo12172C, 48);
                        Unit unit6 = Unit.f159932a;
                    }
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    interfaceC3048aMo12172C.mo12271u(1089784410);
                    AffiliatesCopyLinkAction affiliatesCopyLinkAction2 = affiliatesCreateCustomLinkSuccessResponse.getCopyButton().getAffiliatesTransitionButton().getTransitionButton().getAffiliatesButton().getAction().getAffiliatesButtonAction().getAffiliatesCopyLinkAction();
                    if (affiliatesCopyLinkAction2 != null) {
                        C36741ca.m110029M(affiliatesCopyLinkAction2, interfaceC53449i1, interfaceC3048aMo12172C, 48);
                        Unit unit7 = Unit.f159932a;
                    }
                    interfaceC3048aMo12172C.mo12262r();
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jj1.n8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C36800h9.m110271w(data, affiliatesCreateCustomLinkSuccessResponse, switchState, viewModel, isCopied, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: w */
    public static final Unit m110271w(LodgingLinkSheetSuccessModel lodgingLinkSheetSuccessModel, AffiliatesCreateCustomLinkSuccessResponse affiliatesCreateCustomLinkSuccessResponse, InterfaceC53449i1 interfaceC53449i1, C36723b4 c36723b4, InterfaceC53449i1 interfaceC53449i12, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m110270v(lodgingLinkSheetSuccessModel, affiliatesCreateCustomLinkSuccessResponse, interfaceC53449i1, c36723b4, interfaceC53449i12, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x034b  */
    /* JADX WARN: Removed duplicated region for block: B:159:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0141  */
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m110272x(@org.jetbrains.annotations.NotNull final kotlin.C36723b4 r22, @org.jetbrains.annotations.NotNull final uz2.AbstractC76863d<p317ic.CreateLinkMutation.Data> r23, kotlin.jvm.functions.Function0<kotlin.Unit> r24, kotlin.jvm.functions.Function0<kotlin.Unit> r25, @org.jetbrains.annotations.NotNull final kotlin.C20475j r26, final boolean r27, final boolean r28, androidx.compose.runtime.InterfaceC3048a r29, final int r30, final int r31) {
        /*
            Method dump skipped, instructions count: 865
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C36800h9.m110272x(jj1.b4, uz2.d, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, cq1.j, boolean, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: y */
    public static final Unit m110273y() {
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m110274z() {
        return Unit.f159932a;
    }
}

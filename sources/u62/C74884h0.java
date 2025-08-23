package u62;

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
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.p019ui.graphics.ColorKt;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import du3.C23268a;
import hq1.C32718a;
import java.util.List;
import ke.ClientSideAnalytics;
import ke.Image;
import ke.UiLinkAction;
import ke.Uri;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.EnumC46996bm;
import md0.xx1;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p307i2.C33529t;
import p396l2.C42759h;
import p396l2.C42769r;
import p396l2.InterfaceC42755d;
import p497oy.OfferToken;
import p587rx.DisplayPrice;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p724x1.C81427q0;
import p724x1.C81429r0;
import pc3.EnumC59867a;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qc3.EnumC62199a;
import qc3.EnumC62201c;
import qr1.C62963h;
import s72.C68031g;
import s72.C68042r;
import ss.AbandonedCheckoutPriceDetailsQuery;
import ss.HomePrepareCheckoutMutation;
import tz2.InterfaceC74590v;
import u62.AbstractC74871b;
import u62.C74884h0;
import us.HomeCard;
import us.HomeDismissAction;
import us.HomePrepareCheckoutAction;
import us.HomeUiPrimaryButton;
import us.HomeUiSecondaryButton;
import xv3.InterfaceC84103o0;

/* compiled from: FinishBookingCardV2.kt */
@Metadata(m122959d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\u001au\u0010\u0013\u001a\u00020\u00112\b\b\u0002\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000fH\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001aw\u0010\u0015\u001a\u00020\u00112\b\b\u0002\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000fH\u0001¢\u0006\u0004\b\u0015\u0010\u0016\u001a3\u0010\u001c\u001a\u00020\u00112\b\u0010\u0017\u001a\u0004\u0018\u00010\u00042\b\u0010\u0018\u001a\u0004\u0018\u00010\u00042\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0019H\u0001¢\u0006\u0004\b\u001c\u0010\u001d\u001a)\u0010\u001e\u001a\u00020\u00112\b\u0010\u0017\u001a\u0004\u0018\u00010\u00042\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0019H\u0001¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u008b\u0001\u0010(\u001a\u00020\u00112\b\u0010\u0017\u001a\u0004\u0018\u00010\u00042\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u00192\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\b\u001a\u00020\u00072\b\u0010!\u001a\u0004\u0018\u00010 2\u000e\u0010#\u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010\u00192\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00070$2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f2\b\u0010'\u001a\u0004\u0018\u00010&H\u0007¢\u0006\u0004\b(\u0010)\u001a\u0017\u0010,\u001a\u00020+2\u0006\u0010*\u001a\u00020\u0004H\u0003¢\u0006\u0004\b,\u0010-\u001a)\u00102\u001a\u00020\u00112\u0006\u0010/\u001a\u00020.2\b\u00100\u001a\u0004\u0018\u00010.2\u0006\u00101\u001a\u00020\u0007H\u0001¢\u0006\u0004\b2\u00103\u001a\u0019\u00105\u001a\u00020\u00112\b\u00104\u001a\u0004\u0018\u00010.H\u0001¢\u0006\u0004\b5\u00106\u001a!\u00109\u001a\u00020\u00112\u0006\u00107\u001a\u00020.2\b\b\u0002\u00108\u001a\u00020+H\u0003¢\u0006\u0004\b9\u0010:\u001a-\u0010<\u001a\u00020\u00112\b\u0010\u0018\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010;\u001a\u00020\u0007H\u0001¢\u0006\u0004\b<\u0010=¨\u0006@²\u0006\u000e\u0010>\u001a\u00020+8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010?\u001a\u00020\u00078\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lus/f;", "homeCard", "", "headingTitle", "abandonedCheckoutId", "", "hasError", "Lss/a$a;", "abandonedCheckoutPriceDetails", "Lu62/a;", "supportedFeature", "Lu62/j0;", "prepareCheckoutState", "Lkotlin/Function1;", "Lu62/b;", "", "finishBookingAction", "M", "(Landroidx/compose/ui/Modifier;Lus/f;Ljava/lang/String;Ljava/lang/String;ZLss/a$a;Lu62/a;Lu62/j0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "w", "(Landroidx/compose/ui/Modifier;Lus/f;Ljava/lang/String;Ljava/lang/String;Lu62/a;Lu62/j0;ZLss/a$a;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", Constants.HOTEL_FILTER_HOTEL_NAME, "urgencyMessage", "", "Lus/f$m;", "bookingDetails", "K", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Landroidx/compose/runtime/a;I)V", "O", "(Ljava/lang/String;Ljava/util/List;Landroidx/compose/runtime/a;I)V", "Lus/f0;", "homePrepareCheckout", "Lus/f$b;", OTUXParamsKeys.OT_UX_BUTTONS, "Ln0/i1;", "checkoutButtonEnabled", "Lus/f$a;", "homeCardAction", "z", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lss/a$a;ZLus/f0;Ljava/util/List;Ln0/i1;Lkotlin/jvm/functions/Function1;Lus/f$a;Landroidx/compose/runtime/a;I)V", TextNodeElement.JSON_PROPERTY_TEXT, "Ll2/h;", "f0", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)F", "Lrx/b8;", "leadPrice", "strikethroughPrice", "swap", "T", "(Lrx/b8;Lrx/b8;ZLandroidx/compose/runtime/a;I)V", AppsFlyerConstants.PRICE, "Q", "(Lrx/b8;Landroidx/compose/runtime/a;I)V", "strikeOutPrice", "paddingTop", "X", "(Lrx/b8;FLandroidx/compose/runtime/a;II)V", "isPriceMessage", "V", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;ZLandroidx/compose/runtime/a;II)V", "componentWidth", "showDialog", "global-navigation_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: u62.h0 */
/* loaded from: classes19.dex */
public final class C74884h0 {

    /* compiled from: FinishBookingCardV2.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.globalnav.finishbooking.FinishBookingCardV2Kt$FinishBookingCardV2$1$1", m123675f = "FinishBookingCardV2.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: u62.h0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f302747d;

        /* renamed from: e */
        public final /* synthetic */ PrepareCheckoutState f302748e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f302749f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC74590v f302750g;

        /* renamed from: h */
        public final /* synthetic */ HomeCard f302751h;

        /* renamed from: i */
        public final /* synthetic */ Function1<AbstractC74871b, Unit> f302752i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(PrepareCheckoutState prepareCheckoutState, InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC74590v interfaceC74590v, HomeCard homeCard, Function1<? super AbstractC74871b, Unit> function1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f302748e = prepareCheckoutState;
            this.f302749f = interfaceC53449i1;
            this.f302750g = interfaceC74590v;
            this.f302751h = homeCard;
            this.f302752i = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f302748e, this.f302749f, this.f302750g, this.f302751h, this.f302752i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String checkoutUrl;
            HomeCard.Action action;
            HomePrepareCheckoutAction homePrepareCheckoutAction;
            List<HomePrepareCheckoutAction.OfferToken> listM239202d;
            HomePrepareCheckoutAction.OfferToken offerToken;
            OfferToken offerToken2;
            HomeCard.Action action2;
            HomePrepareCheckoutAction homePrepareCheckoutAction2;
            HomePrepareCheckoutAction.Analytics analytics;
            C23268a.m68194g();
            if (this.f302747d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (this.f302748e != null) {
                this.f302749f.setValue(Boxing.m123669a(true));
                HomePrepareCheckoutMutation.PrepareCheckout prepareCheckout = this.f302748e.getPrepareCheckout();
                if (prepareCheckout != null && (checkoutUrl = prepareCheckout.getCheckoutUrl()) != null && checkoutUrl.length() != 0) {
                    InterfaceC74590v interfaceC74590v = this.f302750g;
                    HomeCard homeCard = this.f302751h;
                    xx1 lineOfBusiness = null;
                    C68042r.m213549l(interfaceC74590v, (homeCard == null || (action2 = homeCard.getAction()) == null || (homePrepareCheckoutAction2 = action2.getHomePrepareCheckoutAction()) == null || (analytics = homePrepareCheckoutAction2.getAnalytics()) == null) ? null : analytics.getClientSideAnalytics());
                    HomeCard homeCard2 = this.f302751h;
                    if (homeCard2 != null && (action = homeCard2.getAction()) != null && (homePrepareCheckoutAction = action.getHomePrepareCheckoutAction()) != null && (listM239202d = homePrepareCheckoutAction.m239202d()) != null && (offerToken = (HomePrepareCheckoutAction.OfferToken) CollectionsKt.m123365x0(listM239202d, 0)) != null && (offerToken2 = offerToken.getOfferToken()) != null) {
                        lineOfBusiness = offerToken2.getLineOfBusiness();
                    }
                    Function1<AbstractC74871b, Unit> function1 = this.f302752i;
                    if (lineOfBusiness == null) {
                        lineOfBusiness = xx1.f206408l;
                    }
                    function1.invoke(new AbstractC74871b.OnNavigationAction(prepareCheckout, lineOfBusiness));
                }
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: FinishBookingCardV2.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: u62.h0$b */
    public static final class b implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ float f302753d;

        /* renamed from: e */
        public final /* synthetic */ EnumC74869a f302754e;

        /* renamed from: f */
        public final /* synthetic */ HomeCard f302755f;

        /* renamed from: g */
        public final /* synthetic */ String f302756g;

        /* renamed from: h */
        public final /* synthetic */ List<HomeCard.Secondary> f302757h;

        /* renamed from: i */
        public final /* synthetic */ String f302758i;

        /* renamed from: j */
        public final /* synthetic */ AbandonedCheckoutPriceDetailsQuery.AbandonedCheckoutPriceDetails f302759j;

        /* renamed from: k */
        public final /* synthetic */ boolean f302760k;

        /* renamed from: l */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f302761l;

        /* renamed from: m */
        public final /* synthetic */ Function1<AbstractC74871b, Unit> f302762m;

        /* renamed from: n */
        public final /* synthetic */ Image f302763n;

        /* renamed from: o */
        public final /* synthetic */ HomeDismissAction f302764o;

        /* renamed from: p */
        public final /* synthetic */ float f302765p;

        /* renamed from: q */
        public final /* synthetic */ InterfaceC74590v f302766q;

        /* JADX WARN: Multi-variable type inference failed */
        public b(float f14, EnumC74869a enumC74869a, HomeCard homeCard, String str, List<HomeCard.Secondary> list, String str2, AbandonedCheckoutPriceDetailsQuery.AbandonedCheckoutPriceDetails abandonedCheckoutPriceDetails, boolean z14, InterfaceC53449i1<Boolean> interfaceC53449i1, Function1<? super AbstractC74871b, Unit> function1, Image image, HomeDismissAction homeDismissAction, float f15, InterfaceC74590v interfaceC74590v) {
            this.f302753d = f14;
            this.f302754e = enumC74869a;
            this.f302755f = homeCard;
            this.f302756g = str;
            this.f302757h = list;
            this.f302758i = str2;
            this.f302759j = abandonedCheckoutPriceDetails;
            this.f302760k = z14;
            this.f302761l = interfaceC53449i1;
            this.f302762m = function1;
            this.f302763n = image;
            this.f302764o = homeDismissAction;
            this.f302765p = f15;
            this.f302766q = interfaceC74590v;
        }

        /* renamed from: h */
        public static final Unit m235213h(Function1 function1, InterfaceC74590v interfaceC74590v, HomeDismissAction homeDismissAction) {
            function1.invoke(AbstractC74871b.c.f302699a);
            C68042r.m213549l(interfaceC74590v, homeDismissAction.getDismissAction().getEgdsDismissAction().getAnalytics().getClientSideAnalytics());
            return Unit.f159932a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: g */
        public final void m235214g(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) {
            EnumC62199a enumC62199aM96930d;
            HomePrepareCheckoutAction homePrepareCheckoutAction;
            float f14;
            InterfaceC74590v interfaceC74590v;
            Function1<AbstractC74871b, Unit> function1;
            EnumC74869a enumC74869a;
            HomeDismissAction homeDismissAction;
            Modifier.Companion companion;
            boolean z14;
            InterfaceC53449i1<Boolean> interfaceC53449i1;
            String str;
            AbandonedCheckoutPriceDetailsQuery.AbandonedCheckoutPriceDetails abandonedCheckoutPriceDetails;
            List<HomeCard.Secondary> list;
            String str2;
            HomeCard homeCard;
            InterfaceC3048a interfaceC3048a2;
            int i15;
            final Function1<AbstractC74871b, Unit> function12;
            HomeDismissAction.DismissIcon dismissIcon;
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-661225038, i14, -1, "com.eg.shareduicomponents.globalnav.finishbooking.FinishBookingCardV2.<anonymous>.<anonymous>.<anonymous> (FinishBookingCardV2.kt:193)");
            }
            float f15 = this.f302753d;
            EnumC74869a enumC74869a2 = this.f302754e;
            HomeCard homeCard2 = this.f302755f;
            String str3 = this.f302756g;
            List<HomeCard.Secondary> list2 = this.f302757h;
            String str4 = this.f302758i;
            AbandonedCheckoutPriceDetailsQuery.AbandonedCheckoutPriceDetails abandonedCheckoutPriceDetails2 = this.f302759j;
            boolean z15 = this.f302760k;
            InterfaceC53449i1<Boolean> interfaceC53449i12 = this.f302761l;
            Function1<AbstractC74871b, Unit> function13 = this.f302762m;
            Image image = this.f302763n;
            HomeDismissAction homeDismissAction2 = this.f302764o;
            float f16 = this.f302765p;
            InterfaceC74590v interfaceC74590v2 = this.f302766q;
            Modifier.Companion companion2 = Modifier.INSTANCE;
            C2008g.m mVarM7427h = C2008g.f10113a.m7427h();
            InterfaceC3070c.Companion companion3 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion3.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, companion2);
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
            Modifier modifierM7574i = C2043r1.m7574i(C2043r1.m7573h(companion2, 0.0f, 1, null), f15);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion3.m12811n(), false);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, modifierM7574i);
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
            interfaceC3048a.mo12271u(1077806004);
            if (image == null) {
                homePrepareCheckoutAction = null;
                str = str4;
                abandonedCheckoutPriceDetails = abandonedCheckoutPriceDetails2;
                z14 = z15;
                interfaceC53449i1 = interfaceC53449i12;
                function1 = function13;
                homeDismissAction = homeDismissAction2;
                interfaceC3048a2 = interfaceC3048a;
                f14 = f16;
                enumC74869a = enumC74869a2;
                interfaceC74590v = interfaceC74590v2;
                list = list2;
                str2 = str3;
                companion = companion2;
                homeCard = homeCard2;
            } else {
                Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7571f(companion2, 0.0f, 1, null), "FinishBookingV2Image");
                AbstractC62206h.Remote remote = new AbstractC62206h.Remote(image.m120543g(), false, null, false, 14, null);
                EnumC46996bm enumC46996bmM120540d = image.m120540d();
                if (enumC46996bmM120540d == null || (enumC62199aM96930d = C32718a.m96930d(enumC46996bmM120540d, EnumC62199a.f247576m)) == null) {
                    enumC62199aM96930d = EnumC62199a.f247576m;
                }
                homePrepareCheckoutAction = null;
                f14 = f16;
                interfaceC74590v = interfaceC74590v2;
                function1 = function13;
                enumC74869a = enumC74869a2;
                homeDismissAction = homeDismissAction2;
                companion = companion2;
                z14 = z15;
                interfaceC53449i1 = interfaceC53449i12;
                str = str4;
                abandonedCheckoutPriceDetails = abandonedCheckoutPriceDetails2;
                list = list2;
                str2 = str3;
                homeCard = homeCard2;
                C18399a0.m45666b(remote, modifierM15206a, image.m120541e(), new AbstractC62205g.FillMaxWidth(0.0f, 1, null), enumC62199aM96930d, null, EnumC62201c.f247587e, 0, false, null, null, null, null, interfaceC3048a, 1572912, 0, 8096);
                interfaceC3048a2 = interfaceC3048a;
                Unit unit = Unit.f159932a;
            }
            interfaceC3048a2.mo12262r();
            final HomeDismissAction homeDismissAction3 = homeDismissAction;
            Icon icon = (homeDismissAction3 == null || (dismissIcon = homeDismissAction3.getDismissIcon()) == null) ? homePrepareCheckoutAction : dismissIcon.getIcon();
            interfaceC3048a2.mo12271u(1077833698);
            if (icon == 0) {
                function12 = function1;
                i15 = 0;
            } else {
                Modifier.Companion companion5 = companion;
                Modifier modifierM7352o = C1998d1.m7352o(companion5, 0.0f, f14, f14, 0.0f, 9, null);
                C18518c c18518c = C18518c.f60317a;
                int i16 = C18518c.f60318b;
                Modifier modifierM6778d = C1882e.m6778d(C3080h.m12843a(C2043r1.m7587v(modifierM7352o, c18518c.m48152F5(interfaceC3048a2, i16)), C2329e.m8723g()), ColorKt.Color(2399931932L), null, 2, null);
                i15 = 0;
                InterfaceC3321k0 interfaceC3321k0M7207h2 = BoxKt.m7207h(companion3.m12802e(), false);
                int iM167445a3 = C53447i.m167445a(interfaceC3048a2, 0);
                InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048a2.mo12239i();
                Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048a2, modifierM6778d);
                Function0<InterfaceC3377c> function0M14357a3 = companion4.m14357a();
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
                C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7207h2, companion4.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion4.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion4.m14358b();
                if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                    interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                    interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
                }
                C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion4.m14362f());
                int iM195970k = C62963h.m195970k(icon.getToken(), null, C18515R.drawable.icon__close, interfaceC3048a2, 0, 1);
                EnumC59867a enumC59867aM213507b = C68031g.m213507b(icon.getSize());
                long jM46869F4 = C18516a.f60310a.m46869F4(interfaceC3048a2, C18516a.f60311b);
                String description = icon.getDescription();
                Modifier modifierM7574i2 = C2043r1.m7574i(C2043r1.m7557A(C1998d1.m7348k(companion5, c18518c.m48112A5(interfaceC3048a2, i16)), c18518c.m48128C5(interfaceC3048a2, i16)), c18518c.m48128C5(interfaceC3048a2, i16));
                interfaceC3048a2.mo12271u(413348739);
                function12 = function1;
                final InterfaceC74590v interfaceC74590v3 = interfaceC74590v;
                boolean zMo12268t = interfaceC3048a2.mo12268t(function12) | interfaceC3048a2.mo12203Q(interfaceC74590v3) | interfaceC3048a2.mo12203Q(homeDismissAction3);
                Object objMo12199O = interfaceC3048a2.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: u62.i0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C74884h0.b.m235213h(function12, interfaceC74590v3, homeDismissAction3);
                        }
                    };
                    interfaceC3048a2.mo12187I(objMo12199O);
                }
                interfaceC3048a2.mo12262r();
                InterfaceC3048a interfaceC3048a3 = interfaceC3048a2;
                C18470y.m46503d(iM195970k, enumC59867aM213507b, C3519q2.m15206a(C2258n.m8471d(modifierM7574i2, false, null, null, (Function0) objMo12199O, 7, null), "FinishBookingV2CloseIcon"), description, jM46869F4, interfaceC3048a3, 0, 0);
                interfaceC3048a2 = interfaceC3048a3;
                interfaceC3048a2.mo12244l();
                Unit unit2 = Unit.f159932a;
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            if (enumC74869a == EnumC74869a.f302688d) {
                interfaceC3048a2.mo12271u(-2047464314);
                Function1<AbstractC74871b, Unit> function14 = function12;
                HomeCard.Action action = homeCard.getAction();
                List<HomeCard.Button> listM239151c = homeCard.m239151c();
                HomeCard.Action action2 = homeCard.getAction();
                InterfaceC3048a interfaceC3048a4 = interfaceC3048a2;
                C74884h0.m235211z(str2, list, str, abandonedCheckoutPriceDetails, z14, action2 != null ? action2.getHomePrepareCheckoutAction() : homePrepareCheckoutAction, listM239151c, interfaceC53449i1, function14, action, interfaceC3048a4, 12582912);
                interfaceC3048a2 = interfaceC3048a4;
                interfaceC3048a2.mo12262r();
            } else {
                interfaceC3048a2.mo12271u(-2046707666);
                C74884h0.m235164K(str2, homeCard.getUrgencyMessage(), list, interfaceC3048a2, i15);
                interfaceC3048a2.mo12262r();
            }
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m235214g(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: FinishBookingCardV2.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.globalnav.finishbooking.FinishBookingCardV2Kt$FinishBookingCardV2$2$2$3$1", m123675f = "FinishBookingCardV2.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: u62.h0$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f302767d;

        /* renamed from: e */
        public final /* synthetic */ ClientSideAnalytics f302768e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f302769f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(ClientSideAnalytics clientSideAnalytics, InterfaceC74590v interfaceC74590v, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f302768e = clientSideAnalytics;
            this.f302769f = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f302768e, this.f302769f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f302767d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            ClientSideAnalytics clientSideAnalytics = this.f302768e;
            if (clientSideAnalytics != null) {
                C68042r.m213549l(this.f302769f, clientSideAnalytics);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: A */
    public static final float m235154A(InterfaceC53449i1<C42759h> interfaceC53449i1) {
        return interfaceC53449i1.getValue().m134769v();
    }

    /* renamed from: B */
    public static final void m235155B(InterfaceC53449i1<C42759h> interfaceC53449i1, float f14) {
        interfaceC53449i1.setValue(C42759h.m134760k(f14));
    }

    /* renamed from: C */
    public static final Unit m235156C(InterfaceC42755d interfaceC42755d, InterfaceC53449i1 interfaceC53449i1, InterfaceC3348w it) {
        Intrinsics.checkNotNullParameter(it, "it");
        m235155B(interfaceC53449i1, interfaceC42755d.mo6764w(C42769r.m134846g(it.mo14052b())));
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m235157D(String str, Function1 function1) {
        if (str != null) {
            function1.invoke(new AbstractC74871b.LoadingLivePrice(str));
        }
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Unit m235158E(HomeUiPrimaryButton homeUiPrimaryButton, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241654o0(semantics, C77024i.INSTANCE.m241445a());
        String accessibility = homeUiPrimaryButton.getAccessibility();
        if (accessibility == null && (accessibility = homeUiPrimaryButton.getPrimary()) == null) {
            accessibility = "";
        }
        C77035t.m241632d0(semantics, accessibility);
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final Unit m235159F(Function1 function1, HomeUiPrimaryButton homeUiPrimaryButton) {
        UiLinkAction uiLinkAction;
        UiLinkAction.Analytics analytics;
        UiLinkAction uiLinkAction2;
        UiLinkAction.Resource resource;
        Uri uri;
        HomeUiPrimaryButton.Action action = homeUiPrimaryButton.getAction();
        ClientSideAnalytics clientSideAnalytics = null;
        String value = (action == null || (uiLinkAction2 = action.getUiLinkAction()) == null || (resource = uiLinkAction2.getResource()) == null || (uri = resource.getUri()) == null) ? null : uri.getValue();
        HomeUiPrimaryButton.Action action2 = homeUiPrimaryButton.getAction();
        if (action2 != null && (uiLinkAction = action2.getUiLinkAction()) != null && (analytics = uiLinkAction.getAnalytics()) != null) {
            clientSideAnalytics = analytics.getClientSideAnalytics();
        }
        function1.invoke(new AbstractC74871b.OnClickAction(value, clientSideAnalytics));
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final Unit m235160G(HomeUiSecondaryButton homeUiSecondaryButton, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241654o0(semantics, C77024i.INSTANCE.m241445a());
        String accessibility = homeUiSecondaryButton.getAccessibility();
        if (accessibility == null && (accessibility = homeUiSecondaryButton.getPrimary()) == null) {
            accessibility = "";
        }
        C77035t.m241632d0(semantics, accessibility);
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final Unit m235161H(HomePrepareCheckoutAction homePrepareCheckoutAction, HomeUiSecondaryButton homeUiSecondaryButton, Function1 function1, InterfaceC53449i1 interfaceC53449i1, HomePrepareCheckoutAction homePrepareCheckoutAction2) {
        UiLinkAction uiLinkAction;
        UiLinkAction.Analytics analytics;
        UiLinkAction uiLinkAction2;
        UiLinkAction.Resource resource;
        Uri uri;
        if (homePrepareCheckoutAction == null) {
            HomeUiSecondaryButton.Action action = homeUiSecondaryButton.getAction();
            ClientSideAnalytics clientSideAnalytics = null;
            String value = (action == null || (uiLinkAction2 = action.getUiLinkAction()) == null || (resource = uiLinkAction2.getResource()) == null || (uri = resource.getUri()) == null) ? null : uri.getValue();
            HomeUiSecondaryButton.Action action2 = homeUiSecondaryButton.getAction();
            if (action2 != null && (uiLinkAction = action2.getUiLinkAction()) != null && (analytics = uiLinkAction.getAnalytics()) != null) {
                clientSideAnalytics = analytics.getClientSideAnalytics();
            }
            function1.invoke(new AbstractC74871b.OnClickAction(value, clientSideAnalytics));
        } else {
            interfaceC53449i1.setValue(Boolean.FALSE);
            function1.invoke(new AbstractC74871b.OnHybridCheckoutAction(homePrepareCheckoutAction2));
        }
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final Unit m235162I(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241675z(clearAndSetSemantics);
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final Unit m235163J(String str, List list, String str2, AbandonedCheckoutPriceDetailsQuery.AbandonedCheckoutPriceDetails abandonedCheckoutPriceDetails, boolean z14, HomePrepareCheckoutAction homePrepareCheckoutAction, List list2, InterfaceC53449i1 interfaceC53449i1, Function1 function1, HomeCard.Action action, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m235211z(str, list, str2, abandonedCheckoutPriceDetails, z14, homePrepareCheckoutAction, list2, interfaceC53449i1, function1, action, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final void m235164K(final String str, final String str2, final List<HomeCard.Secondary> list, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2096849240);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(list) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2096849240, i15, -1, "com.eg.shareduicomponents.globalnav.finishbooking.FinishBookingContentWithoutPrice (FinishBookingCardV2.kt:286)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7348k = C1998d1.m7348k(companion, c18518c.m48120B5(interfaceC3048aMo12172C, i16));
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7348k);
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
            int i17 = i15 & 14;
            int i18 = i15 >> 3;
            m235168O(str, list, interfaceC3048aMo12172C, i17 | (i18 & 112));
            m235175V(str2, C1998d1.m7352o(companion, 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 13, null), false, interfaceC3048aMo12172C, i18 & 14, 4);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: u62.a0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C74884h0.m235165L(str, str2, list, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: L */
    public static final Unit m235165L(String str, String str2, List list, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m235164K(str, str2, list, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:129:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0101  */
    /* renamed from: M */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m235166M(androidx.compose.p019ui.Modifier r19, us.HomeCard r20, final java.lang.String r21, final java.lang.String r22, final boolean r23, final ss.AbandonedCheckoutPriceDetailsQuery.AbandonedCheckoutPriceDetails r24, u62.EnumC74869a r25, u62.PrepareCheckoutState r26, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super u62.AbstractC74871b, kotlin.Unit> r27, androidx.compose.runtime.InterfaceC3048a r28, final int r29, final int r30) {
        /*
            Method dump skipped, instructions count: 419
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: u62.C74884h0.m235166M(androidx.compose.ui.Modifier, us.f, java.lang.String, java.lang.String, boolean, ss.a$a, u62.a, u62.j0, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: N */
    public static final Unit m235167N(Modifier modifier, HomeCard homeCard, String str, String str2, boolean z14, AbandonedCheckoutPriceDetailsQuery.AbandonedCheckoutPriceDetails abandonedCheckoutPriceDetails, EnumC74869a enumC74869a, PrepareCheckoutState prepareCheckoutState, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m235166M(modifier, homeCard, str, str2, z14, abandonedCheckoutPriceDetails, enumC74869a, prepareCheckoutState, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: O */
    public static final void m235168O(final String str, final List<HomeCard.Secondary> list, InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2109973509);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(list) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2109973509, i15, -1, "com.eg.shareduicomponents.globalnav.finishbooking.HotelDetailComponent (FinishBookingCardV2.kt:299)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            int i16 = 0;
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
            interfaceC3048aMo12172C.mo12271u(1213500387);
            if (str != null) {
                C18465v0.m46468a(str, new AbstractC52073a.d(EnumC52076d.f208149f, null, 0, null, 14, null), C3519q2.m15206a(companion, "FinishBookingV2HotelNameText"), C33529t.INSTANCE.m99604b(), 2, null, interfaceC3048aMo12172C, (AbstractC52073a.d.f208128f << 3) | 28032, 32);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1213513274);
            if (list != null) {
                interfaceC3048aMo12172C.mo12271u(1213514659);
                for (Object obj : list) {
                    int i17 = i16 + 1;
                    if (i16 < 0) {
                        C41063f.m123537x();
                    }
                    C18465v0.m46468a(((HomeCard.Secondary) obj).getEgdsText().getText(), new AbstractC52073a.c(null, null, 0, null, 15, null), C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), C33529t.INSTANCE.m99604b(), i16 % 2 == 1 ? 2 : 1, null, interfaceC3048aMo12172C, (AbstractC52073a.c.f208127f << 3) | 3072, 32);
                    i16 = i17;
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: u62.q
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C74884h0.m235169P(str, list, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: P */
    public static final Unit m235169P(String str, List list, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m235168O(str, list, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final void m235170Q(final DisplayPrice displayPrice, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-832396236);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(displayPrice) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-832396236, i15, -1, "com.eg.shareduicomponents.globalnav.finishbooking.PriceDetails (FinishBookingCardV2.kt:566)");
            }
            if (displayPrice != null) {
                String role = displayPrice.getRole();
                if (Intrinsics.m123810e(role, "LEAD")) {
                    interfaceC3048aMo12172C.mo12271u(487016748);
                    String formatted = displayPrice.getPrice().getFormatted();
                    AbstractC52073a.e eVar = new AbstractC52073a.e(EnumC52076d.f208149f, null, 0, null, 14, null);
                    Modifier.Companion companion = Modifier.INSTANCE;
                    interfaceC3048aMo12172C.mo12271u(431361344);
                    boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(displayPrice);
                    Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function1() { // from class: u62.r
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C74884h0.m235171R(displayPrice, (InterfaceC77038w) obj);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C18465v0.m46468a(formatted, eVar, C3519q2.m15206a(C77028m.m241498f(companion, false, (Function1) objMo12199O, 1, null), "FinishBookingV2LeadPrice"), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.e.f208129f << 3, 56);
                    interfaceC3048aMo12172C.mo12262r();
                } else if (Intrinsics.m123810e(role, "STRIKEOUT")) {
                    interfaceC3048aMo12172C.mo12271u(487655224);
                    m235177X(displayPrice, 0.0f, interfaceC3048aMo12172C, 0, 2);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    interfaceC3048aMo12172C.mo12271u(487722804);
                    interfaceC3048aMo12172C.mo12262r();
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: u62.s
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C74884h0.m235172S(displayPrice, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: R */
    public static final Unit m235171R(DisplayPrice displayPrice, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String accessibilityLabel = displayPrice.getPrice().getAccessibilityLabel();
        if (accessibilityLabel != null) {
            C77035t.m241632d0(semantics, accessibilityLabel);
        }
        return Unit.f159932a;
    }

    /* renamed from: S */
    public static final Unit m235172S(DisplayPrice displayPrice, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m235170Q(displayPrice, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: T */
    public static final void m235173T(@NotNull final DisplayPrice leadPrice, final DisplayPrice displayPrice, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(leadPrice, "leadPrice");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1584871950);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(leadPrice) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(displayPrice) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1584871950, i15, -1, "com.eg.shareduicomponents.globalnav.finishbooking.PriceItem (FinishBookingCardV2.kt:541)");
            }
            if (z14) {
                interfaceC3048aMo12172C.mo12271u(-1727050303);
                Modifier modifierM7352o = C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48396k4(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null);
                InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
                Modifier modifierM7565I = C2043r1.m7565I(modifierM7352o, companion.m12807j(), false, 2, null);
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), companion.m12807j(), interfaceC3048aMo12172C, 48);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7565I);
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
                m235170Q(displayPrice, interfaceC3048aMo12172C, (i15 >> 3) & 14);
                m235170Q(leadPrice, interfaceC3048aMo12172C, i15 & 14);
                interfaceC3048aMo12172C.mo12244l();
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-1726731623);
                Modifier modifierM7352o2 = C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48396k4(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null);
                InterfaceC3070c.Companion companion3 = InterfaceC3070c.INSTANCE;
                Modifier modifierM7565I2 = C2043r1.m7565I(modifierM7352o2, companion3.m12807j(), false, 2, null);
                InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), companion3.m12806i(), interfaceC3048aMo12172C, 48);
                int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7565I2);
                InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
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
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion4.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion4.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion4.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion4.m14362f());
                C2038p1 c2038p1 = C2038p1.f10238a;
                m235170Q(displayPrice, interfaceC3048aMo12172C, (i15 >> 3) & 14);
                m235170Q(leadPrice, interfaceC3048aMo12172C, i15 & 14);
                interfaceC3048aMo12172C.mo12244l();
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: u62.p
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C74884h0.m235174U(leadPrice, displayPrice, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: U */
    public static final Unit m235174U(DisplayPrice displayPrice, DisplayPrice displayPrice2, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m235173T(displayPrice, displayPrice2, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:74:? A[RETURN, SYNTHETIC] */
    /* renamed from: V */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m235175V(final java.lang.String r39, androidx.compose.p019ui.Modifier r40, boolean r41, androidx.compose.runtime.InterfaceC3048a r42, final int r43, final int r44) {
        /*
            Method dump skipped, instructions count: 322
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: u62.C74884h0.m235175V(java.lang.String, androidx.compose.ui.Modifier, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: W */
    public static final Unit m235176W(String str, Modifier modifier, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m235175V(str, modifier, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x021b  */
    /* renamed from: X */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m235177X(final p587rx.DisplayPrice r32, float r33, androidx.compose.runtime.InterfaceC3048a r34, final int r35, final int r36) {
        /*
            Method dump skipped, instructions count: 557
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: u62.C74884h0.m235177X(rx.b8, float, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: Y */
    public static final boolean m235178Y(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: Z */
    public static final void m235179Z(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: a0 */
    public static final Unit m235181a0(InterfaceC53449i1 interfaceC53449i1) {
        m235179Z(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: b0 */
    public static final Unit m235183b0(InterfaceC53449i1 interfaceC53449i1) {
        m235179Z(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: c0 */
    public static final Unit m235185c0(InterfaceC53449i1 interfaceC53449i1) {
        m235179Z(interfaceC53449i1, true);
        return Unit.f159932a;
    }

    /* renamed from: d0 */
    public static final Unit m235187d0(DisplayPrice displayPrice, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String accessibilityLabel = displayPrice.getPrice().getAccessibilityLabel();
        if (accessibilityLabel != null) {
            C77035t.m241632d0(semantics, accessibilityLabel);
        }
        return Unit.f159932a;
    }

    /* renamed from: e0 */
    public static final Unit m235189e0(DisplayPrice displayPrice, float f14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m235177X(displayPrice, f14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: f0 */
    public static final float m235191f0(String str, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1804668564);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1804668564, i14, -1, "com.eg.shareduicomponents.globalnav.finishbooking.measureTextWidth (FinishBookingCardV2.kt:526)");
        }
        float fMo6764w = ((InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g())).mo6764w(C42769r.m134846g(C81427q0.m257741b(C81429r0.m257750a(0, interfaceC3048a, 0, 1), str, null, 0, false, 0, 0L, null, null, null, false, 1022, null).getSize()));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fMo6764w;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0441  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0456  */
    /* JADX WARN: Removed duplicated region for block: B:205:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0101  */
    /* renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m235208w(androidx.compose.p019ui.Modifier r34, us.HomeCard r35, final java.lang.String r36, java.lang.String r37, u62.EnumC74869a r38, u62.PrepareCheckoutState r39, final boolean r40, final ss.AbandonedCheckoutPriceDetailsQuery.AbandonedCheckoutPriceDetails r41, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super u62.AbstractC74871b, kotlin.Unit> r42, androidx.compose.runtime.InterfaceC3048a r43, final int r44, final int r45) {
        /*
            Method dump skipped, instructions count: 1118
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: u62.C74884h0.m235208w(androidx.compose.ui.Modifier, us.f, java.lang.String, java.lang.String, u62.a, u62.j0, boolean, ss.a$a, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: x */
    public static final Unit m235209x(Modifier modifier, HomeCard homeCard, String str, String str2, EnumC74869a enumC74869a, PrepareCheckoutState prepareCheckoutState, boolean z14, AbandonedCheckoutPriceDetailsQuery.AbandonedCheckoutPriceDetails abandonedCheckoutPriceDetails, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m235208w(modifier, homeCard, str, str2, enumC74869a, prepareCheckoutState, z14, abandonedCheckoutPriceDetails, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m235210y(HomeCard homeCard, Function1 function1) {
        UiLinkAction uiLinkAction;
        HomeCard.ClickAction clickAction = homeCard.getClickAction();
        if (clickAction != null && (uiLinkAction = clickAction.getUiLinkAction()) != null) {
            function1.invoke(new AbstractC74871b.OnClickAction(uiLinkAction.getResource().getUri().getValue(), uiLinkAction.getAnalytics().getClientSideAnalytics()));
        }
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0444  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0509  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x050d  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x0860  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0192  */
    /* renamed from: z */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m235211z(final java.lang.String r38, final java.util.List<us.HomeCard.Secondary> r39, final java.lang.String r40, final ss.AbandonedCheckoutPriceDetailsQuery.AbandonedCheckoutPriceDetails r41, final boolean r42, final us.HomePrepareCheckoutAction r43, final java.util.List<us.HomeCard.Button> r44, @org.jetbrains.annotations.NotNull final kotlin.InterfaceC53449i1<java.lang.Boolean> r45, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super u62.AbstractC74871b, kotlin.Unit> r46, final us.HomeCard.Action r47, androidx.compose.runtime.InterfaceC3048a r48, final int r49) {
        /*
            Method dump skipped, instructions count: 2182
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: u62.C74884h0.m235211z(java.lang.String, java.util.List, java.lang.String, ss.a$a, boolean, us.f0, java.util.List, n0.i1, kotlin.jvm.functions.Function1, us.f$a, androidx.compose.runtime.a, int):void");
    }
}

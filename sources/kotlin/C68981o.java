package kotlin;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4086d1;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import com.expedia.android.foundation.remotelogger.model.Log;
import com.expedia.bookings.androidcommon.checkout.CheckoutLoggingEvent;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.CarConstants;
import com.expediagroup.egds.tokens.C18518c;
import du3.C23268a;
import java.util.List;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.GraphQLPairInput;
import md0.m82;
import md0.xx1;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p692w4.AbstractC78835a;
import p727x4.C81550a;
import p727x4.C81552c;
import wn1.C80072a;
import wn1.C80082k;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import yk0.C85666f;
import yk0.C85668h;

/* compiled from: CheckoutMessageModule.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aC\u0010\t\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\b\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\t\u0010\n\u001a+\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\r2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0010\u0010\u0011\u001aY\u0010\u0016\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0000\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0001¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0015\u0010\u0018\u001a\u00020\u000b*\u0004\u0018\u00010\u0000H\u0001¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"", "mmLocation", "checkoutSessionId", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "Lkotlin/Function1;", "", "navigateToWebView", "legacyUrl", "d", "(Ljava/lang/String;Ljava/lang/String;Lmd0/xx1;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "Lmd0/m82;", "messageModuleLocation", "Lma/w0;", "", "Lmd0/df1;", PhoneLaunchActivity.TAG, "(Lmd0/m82;Ljava/lang/String;)Lma/w0;", "Lxv3/o0;", "scope", "Lyk0/f;", "logger", "g", "(Lmd0/m82;Ljava/lang/String;Lxv3/o0;Lyk0/f;Lkotlin/jvm/functions/Function1;Lmd0/xx1;)Lkotlin/jvm/functions/Function1;", "j", "(Ljava/lang/String;)Lmd0/m82;", "checkout_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: sk0.o */
/* loaded from: classes17.dex */
public final class C68981o {

    /* compiled from: CheckoutMessageModule.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.checkout.presentation.checkoutScreen.view.CheckoutMessageModuleKt$getPrimaryLinkClickAction$1$1$1", m123675f = "CheckoutMessageModule.kt", m123676l = {110}, m123677m = "invokeSuspend")
    /* renamed from: sk0.o$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f276675d;

        /* renamed from: e */
        public final /* synthetic */ C85666f f276676e;

        /* renamed from: f */
        public final /* synthetic */ xx1 f276677f;

        /* renamed from: g */
        public final /* synthetic */ String f276678g;

        /* renamed from: h */
        public final /* synthetic */ String f276679h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C85666f c85666f, xx1 xx1Var, String str, String str2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f276676e = c85666f;
            this.f276677f = xx1Var;
            this.f276678g = str;
            this.f276679h = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f276676e, this.f276677f, this.f276678g, this.f276679h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f276675d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C85666f c85666f = this.f276676e;
                Log.Level level = Log.Level.INFO;
                CheckoutLoggingEvent.RedirectToClassicCheckoutEvent redirectToClassicCheckoutEvent = new CheckoutLoggingEvent.RedirectToClassicCheckoutEvent(true, false, this.f276678g, this.f276677f.toString(), null, this.f276679h, 16, null);
                this.f276675d = 1;
                if (c85666f.m269095e(level, redirectToClassicCheckoutEvent, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: d */
    public static final void m215821d(@NotNull final String mmLocation, @NotNull final String checkoutSessionId, @NotNull final xx1 lineOfBusiness, @NotNull final Function1<? super String, Unit> navigateToWebView, @NotNull final String legacyUrl, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        m82 m82Var;
        Intrinsics.checkNotNullParameter(mmLocation, "mmLocation");
        Intrinsics.checkNotNullParameter(checkoutSessionId, "checkoutSessionId");
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        Intrinsics.checkNotNullParameter(navigateToWebView, "navigateToWebView");
        Intrinsics.checkNotNullParameter(legacyUrl, "legacyUrl");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-768468739);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(mmLocation) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(checkoutSessionId) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(lineOfBusiness) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(navigateToWebView) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(legacyUrl) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        int i16 = i15;
        if ((i16 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-768468739, i16, -1, "com.eg.checkout.presentation.checkoutScreen.view.CheckoutMessageModule (CheckoutMessageModule.kt:36)");
            }
            C85666f c85666f = (C85666f) interfaceC3048aMo12172C.mo12231e(C85668h.m269101f());
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                C53498u c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                interfaceC3048aMo12172C.mo12187I(c53498u);
                objMo12199O = c53498u;
            }
            InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O).getCoroutineScope();
            interfaceC3048aMo12172C.mo12271u(-1063954701);
            int i17 = i16 & 14;
            boolean z14 = i17 == 4;
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = m215827j(mmLocation);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            m82 m82Var2 = (m82) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1063950845);
            boolean z15 = i17 == 4;
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O3 == companion.m12453a()) {
                m82Var = m82Var2;
                objMo12199O3 = m215824g(m82Var, checkoutSessionId, coroutineScope, c85666f, navigateToWebView, lineOfBusiness);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            } else {
                m82Var = m82Var2;
            }
            Function1 function1 = (Function1) objMo12199O3;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1063939568);
            boolean z16 = i17 == 4;
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (z16 || objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = m215823f(m82Var, legacyUrl);
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            AbstractC46506w0 abstractC46506w0 = (AbstractC46506w0) objMo12199O4;
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, mmLocation);
            float fM48128C5 = C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b);
            String str = "MESSAGE_MODULE_VIEWMODEL_KEY" + mmLocation;
            interfaceC3048aMo12172C.mo12197N(1729797275);
            InterfaceC4101i1 interfaceC4101i1M258235a = C81550a.f337110a.m258235a(interfaceC3048aMo12172C, 6);
            if (interfaceC4101i1M258235a == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            AbstractC4086d1 abstractC4086d1M258242e = C81552c.m258242e(Reflection.m123839c(C80072a.class), interfaceC4101i1M258235a, str, null, interfaceC4101i1M258235a instanceof InterfaceC4121o ? ((InterfaceC4121o) interfaceC4101i1M258235a).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b, interfaceC3048aMo12172C, 0, 0);
            interfaceC3048aMo12172C.mo12221Z();
            C80082k.m252926q(modifierM15206a, checkoutSessionId, m82Var, false, fM48128C5, 0.0f, function1, abstractC46506w0, null, lineOfBusiness, (C80072a) abstractC4086d1M258242e, null, null, null, interfaceC3048aMo12172C, (i16 & 112) | 3072 | ((i16 << 21) & 1879048192), C80072a.f330775s, 14624);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sk0.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C68981o.m215822e(mmLocation, checkoutSessionId, lineOfBusiness, navigateToWebView, legacyUrl, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final Unit m215822e(String str, String str2, xx1 xx1Var, Function1 function1, String str3, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m215821d(str, str2, xx1Var, function1, str3, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: f */
    public static final AbstractC46506w0<List<GraphQLPairInput>> m215823f(@NotNull m82 messageModuleLocation, @NotNull String legacyUrl) {
        Intrinsics.checkNotNullParameter(messageModuleLocation, "messageModuleLocation");
        Intrinsics.checkNotNullParameter(legacyUrl, "legacyUrl");
        return messageModuleLocation == m82.f195577C ? AbstractC46506w0.INSTANCE.m146518b(C41062e.m123518e(new GraphQLPairInput("classicRedirectUrl", legacyUrl))) : AbstractC46506w0.INSTANCE.m146517a();
    }

    @NotNull
    /* renamed from: g */
    public static final Function1<String, Unit> m215824g(@NotNull m82 messageModuleLocation, @NotNull final String checkoutSessionId, @NotNull final InterfaceC84103o0 scope, @NotNull final C85666f logger, @NotNull final Function1<? super String, Unit> navigateToWebView, @NotNull final xx1 lineOfBusiness) {
        Intrinsics.checkNotNullParameter(messageModuleLocation, "messageModuleLocation");
        Intrinsics.checkNotNullParameter(checkoutSessionId, "checkoutSessionId");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(navigateToWebView, "navigateToWebView");
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        return messageModuleLocation == m82.f195577C ? new Function1() { // from class: sk0.m
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C68981o.m215825h(scope, navigateToWebView, logger, lineOfBusiness, checkoutSessionId, (String) obj);
            }
        } : new Function1() { // from class: sk0.n
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C68981o.m215826i((String) obj);
            }
        };
    }

    /* renamed from: h */
    public static final Unit m215825h(InterfaceC84103o0 interfaceC84103o0, Function1 function1, C85666f c85666f, xx1 xx1Var, String str, String str2) {
        if (str2 != null) {
            C84086k.m264625d(interfaceC84103o0, null, null, new a(c85666f, xx1Var, str, str2, null), 3, null);
            function1.invoke(str2);
        }
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m215826i(String str) {
        return Unit.f159932a;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    @NotNull
    /* renamed from: j */
    public static final m82 m215827j(String str) {
        if (str != null) {
            switch (str.hashCode()) {
                case -1844178990:
                    if (str.equals("CHECKOUT_AFTER_PRICE_TOTAL")) {
                        return m82.f195590k;
                    }
                    break;
                case -1600769531:
                    if (str.equals("CHECKOUT_ABOVE_CPM")) {
                        return m82.f195586g;
                    }
                    break;
                case -1528299392:
                    if (str.equals("CHECKOUT_REDIRECT_BANNER_NATIVE")) {
                        return m82.f195577C;
                    }
                    break;
                case -1271261886:
                    if (str.equals("CHECKOUT_TOP_OF_PAGE_NATIVE")) {
                        return m82.f195599t;
                    }
                    break;
                case -945276435:
                    if (str.equals("COUPON_IN_MODULE")) {
                        return m82.f195601v;
                    }
                    break;
                case -879703419:
                    if (str.equals("CHECKOUT_RIGHT_SIDE_PAGE_AFTER_PRICE_DETAILS")) {
                        return m82.f195596q;
                    }
                    break;
                case -666598461:
                    if (str.equals("CONFIRMATION_SUMMARY_IN_MODULE")) {
                        return m82.f195600u;
                    }
                    break;
                case -586869231:
                    if (str.equals("CPM_NOTIFICATION_IN_MODULE")) {
                        return m82.f195603x;
                    }
                    break;
                case -564503802:
                    if (str.equals("CHECKOUT_BEFORE_SMARTFORM")) {
                        return m82.f195592m;
                    }
                    break;
                case -554920910:
                    if (str.equals("CHECKOUT_BEFORE_LEGAL")) {
                        return m82.f195591l;
                    }
                    break;
                case 236632723:
                    if (str.equals("CHECKOUT_AFTER_IMPORTANT_INFORMATION")) {
                        return m82.f195589j;
                    }
                    break;
                case 493703559:
                    if (str.equals("GIFTCARD_IN_MODULE")) {
                        return m82.f195605z;
                    }
                    break;
                case 493720718:
                    if (str.equals("CHECKOUT_TOP_OF_PAGE_AFTER_SECURE_HEADLINE")) {
                        return m82.f195598s;
                    }
                    break;
                case 819249795:
                    if (str.equals("PRICE_DETAILS_IN_MODULE_NATIVE")) {
                        return m82.f195576B;
                    }
                    break;
                case 892700873:
                    if (str.equals("CHECKOUT_AFTER_HEADER")) {
                        return m82.f195587h;
                    }
                    break;
                case 1002046427:
                    if (str.equals("CHECKOUT_RIGHT_SIDE_PAGE_NATIVE")) {
                        return m82.f195578D;
                    }
                    break;
                case 1531382471:
                    if (str.equals("CPM_IN_MODULE")) {
                        return m82.f195602w;
                    }
                    break;
                case 1652997371:
                    if (str.equals("CHECKOUT_RIGHT_SIDE_PAGE")) {
                        return m82.f195595p;
                    }
                    break;
                case 1723933577:
                    if (str.equals("ERROR_PAGE_AFTER_HEADER")) {
                        return m82.f195604y;
                    }
                    break;
                case 1804886388:
                    if (str.equals("CHECKOUT_TOP_OF_PAGE")) {
                        return m82.f195597r;
                    }
                    break;
                case 1869083785:
                    if (str.equals("CHECKOUT_ON_TOP_OF_CPM")) {
                        return m82.f195593n;
                    }
                    break;
            }
        }
        return m82.f195581G;
    }
}

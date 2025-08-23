package qk0;

import com.expedia.bookings.androidcommon.utils.network.EGNetworkStatusProvider;
import com.expedia.bookings.server.EndPoint;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import jm1.EnumC37220e;
import jm1.EnumC37225f0;
import jm1.InterfaceC37240j;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

/* compiled from: CheckoutContextProvider.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B;\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0001\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0015\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001a\u0010\u001b\u001a\u00020\u00168\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010 \u001a\u00020\u001c8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u0010\u0010\u001fR\u001a\u0010&\u001a\u00020!8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%¨\u0006'"}, m122960d2 = {"Lqk0/f;", "Ljm1/j;", "Lcom/expedia/bookings/platformfeatures/user/IBaseUserStateManager;", "userStateManager", "Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "userLoginStateChangeListener", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "endpointProviderInterface", "Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "buildConfigProvider", "Lxv3/o0;", "coroutineScope", "Lcom/expedia/bookings/androidcommon/utils/network/EGNetworkStatusProvider;", "egNetworkStatusProvider", "<init>", "(Lcom/expedia/bookings/platformfeatures/user/IBaseUserStateManager;Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;Lcom/expedia/bookings/server/EndpointProviderInterface;Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;Lxv3/o0;Lcom/expedia/bookings/androidcommon/utils/network/EGNetworkStatusProvider;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lcom/expedia/bookings/androidcommon/utils/network/EGNetworkStatusProvider;", "", "b", "Z", "isUserLoggedIn", "Ljm1/f0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljm1/f0;", "getEnvironment", "()Ljm1/f0;", "environment", "Ljm1/e;", "d", "Ljm1/e;", "()Ljm1/e;", "buildVariant", "", "e", "Ljava/lang/String;", "getDomainUrl", "()Ljava/lang/String;", "domainUrl", "checkout_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qk0.f */
/* loaded from: classes17.dex */
public final class C62525f implements InterfaceC37240j {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final EGNetworkStatusProvider egNetworkStatusProvider;

    /* renamed from: b, reason: from kotlin metadata */
    public boolean isUserLoggedIn;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final EnumC37225f0 environment;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final EnumC37220e buildVariant;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final String domainUrl;

    /* compiled from: CheckoutContextProvider.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u000b\u0010\u0002\u001a\u00070\u0003¢\u0006\u0002\b\u0004H\n"}, m122960d2 = {"<anonymous>", "", "isLoggedIn", "", "Lkotlin/jvm/internal/EnhancedNullability;"}, m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.checkout.network.CheckoutContextProvider$1", m123675f = "CheckoutContextProvider.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: qk0.f$a */
    public static final class a extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f249091d;

        /* renamed from: e */
        public /* synthetic */ Object f249092e;

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = C62525f.this.new a(continuation);
            aVar.f249092e = obj;
            return aVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Boolean bool, Continuation<? super Unit> continuation) {
            return ((a) create(bool, continuation)).invokeSuspend(Unit.f159932a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f249091d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            Boolean bool = (Boolean) this.f249092e;
            C62525f.this.isUserLoggedIn = bool.booleanValue();
            return Unit.f159932a;
        }
    }

    /* compiled from: CheckoutContextProvider.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qk0.f$b */
    public /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f249094a;

        static {
            int[] iArr = new int[EndPoint.values().length];
            try {
                iArr[EndPoint.PRODUCTION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EndPoint.INTEGRATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EndPoint.STAGE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EndPoint.DEV.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EndPoint.PUBLIC_INTEGRATION.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EndPoint.TRUNK.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[EndPoint.CUSTOM_SERVER.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[EndPoint.LOCAL_SPINNER.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[EndPoint.MOCK_MODE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            f249094a = iArr;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00f2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C62525f(@org.jetbrains.annotations.NotNull com.expedia.bookings.platformfeatures.user.IBaseUserStateManager r2, @org.jetbrains.annotations.NotNull com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener r3, @org.jetbrains.annotations.NotNull com.expedia.bookings.server.EndpointProviderInterface r4, @org.jetbrains.annotations.NotNull com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider r5, @org.jetbrains.annotations.NotNull xv3.InterfaceC84103o0 r6, @org.jetbrains.annotations.NotNull com.expedia.bookings.androidcommon.utils.network.EGNetworkStatusProvider r7) {
        /*
            Method dump skipped, instructions count: 350
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: qk0.C62525f.<init>(com.expedia.bookings.platformfeatures.user.IBaseUserStateManager, com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener, com.expedia.bookings.server.EndpointProviderInterface, com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider, xv3.o0, com.expedia.bookings.androidcommon.utils.network.EGNetworkStatusProvider):void");
    }

    @Override // jm1.InterfaceC37240j
    @NotNull
    /* renamed from: a, reason: from getter */
    public EnumC37220e getBuildVariant() {
        return this.buildVariant;
    }
}

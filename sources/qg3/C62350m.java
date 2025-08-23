package qg3;

import android.content.Context;
import androidx.view.AbstractC4086d1;
import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5617o0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.platformfeatures.user.IBaseUserStateManager;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.bookings.services.repo.RefreshableEGResultRepo;
import com.expedia.bookings.utils.navigation.INavUtilsWrapper;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.l45;
import org.jetbrains.annotations.NotNull;
import p183dn.DestinationWishListResponse;
import uz2.AbstractC76863d;
import ws3.AbstractC80849q;
import xv3.AbstractC84087k0;
import xv3.C84107p0;

/* compiled from: DestinationWishlistViewModel.kt */
@Metadata(m122959d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001BD\b\u0007\u0012\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0002\b\u0005\u0012\b\b\u0001\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0013\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0012¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u001f0\u001e¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\u0015¢\u0006\u0004\b\"\u0010\u0017R%\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0002\b\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R.\u0010:\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0015038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109¨\u0006;"}, m122960d2 = {"Lqg3/m;", "Landroidx/lifecycle/d1;", "Lcom/expedia/bookings/services/repo/RefreshableEGResultRepo;", "Lmd0/l45;", "Ldn/v4;", "Lkotlin/jvm/JvmSuppressWildcards;", "wishlistEntryPointRepo", "Lcom/expedia/bookings/utils/navigation/INavUtilsWrapper;", "navUtils", "Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "userLoginStateChangeListener", "Lcom/expedia/bookings/platformfeatures/user/IBaseUserStateManager;", "userStateManager", "Lxv3/k0;", "ioDispatcher", "<init>", "(Lcom/expedia/bookings/services/repo/RefreshableEGResultRepo;Lcom/expedia/bookings/utils/navigation/INavUtilsWrapper;Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;Lcom/expedia/bookings/platformfeatures/user/IBaseUserStateManager;Lxv3/k0;)V", "Lws3/q;", "", "s3", "()Lws3/q;", "", "w3", "()V", "isUserAuth", "()Z", "Landroid/content/Context;", "context", "u3", "(Landroid/content/Context;)V", "Law3/s0;", "Luz2/d;", "t3", "()Law3/s0;", "v3", "d", "Lcom/expedia/bookings/services/repo/RefreshableEGResultRepo;", "e", "Lcom/expedia/bookings/utils/navigation/INavUtilsWrapper;", PhoneLaunchActivity.TAG, "Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "getUserLoginStateChangeListener", "()Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "g", "Lcom/expedia/bookings/platformfeatures/user/IBaseUserStateManager;", "getUserStateManager", "()Lcom/expedia/bookings/platformfeatures/user/IBaseUserStateManager;", "h", "Lxv3/k0;", "getIoDispatcher", "()Lxv3/k0;", "Lkotlin/Function1;", "i", "Lkotlin/jvm/functions/Function1;", "r3", "()Lkotlin/jvm/functions/Function1;", "y3", "(Lkotlin/jvm/functions/Function1;)V", "authTrigger", "discover_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: qg3.m */
/* loaded from: classes6.dex */
public final class C62350m extends AbstractC4086d1 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final RefreshableEGResultRepo<l45, DestinationWishListResponse> wishlistEntryPointRepo;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final INavUtilsWrapper navUtils;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final UserLoginStateChangeListener userLoginStateChangeListener;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final IBaseUserStateManager userStateManager;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final AbstractC84087k0 ioDispatcher;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public Function1<? super Boolean, Unit> authTrigger;

    /* compiled from: SafeCollector.common.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Law3/i;", "Law3/j;", "collector", "", "collect", "(Law3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: qg3.m$a */
    public static final class a implements InterfaceC5604i<AbstractC76863d<? extends DestinationWishListResponse>> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC5604i f248432d;

        /* compiled from: Emitters.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: qg3.m$a$a, reason: collision with other inner class name */
        public static final class C90065a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC5606j f248433d;

            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @DebugMetadata(m123674c = "com.experiences.discover.item.wishlist.DestinationWishlistViewModel$getWishlistDataItem$$inlined$map$1$2", m123675f = "DestinationWishlistViewModel.kt", m123676l = {50}, m123677m = "emit")
            /* renamed from: qg3.m$a$a$a, reason: collision with other inner class name */
            public static final class C90066a extends ContinuationImpl {

                /* renamed from: d */
                public /* synthetic */ Object f248434d;

                /* renamed from: e */
                public int f248435e;

                public C90066a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.f248434d = obj;
                    this.f248435e |= Integer.MIN_VALUE;
                    return C90065a.this.emit(null, this);
                }
            }

            public C90065a(InterfaceC5606j interfaceC5606j) {
                this.f248433d = interfaceC5606j;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // aw3.InterfaceC5606j
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                /*
                    r4 = this;
                    boolean r0 = r6 instanceof qg3.C62350m.a.C90065a.C90066a
                    if (r0 == 0) goto L13
                    r0 = r6
                    qg3.m$a$a$a r0 = (qg3.C62350m.a.C90065a.C90066a) r0
                    int r1 = r0.f248435e
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f248435e = r1
                    goto L18
                L13:
                    qg3.m$a$a$a r0 = new qg3.m$a$a$a
                    r0.<init>(r6)
                L18:
                    java.lang.Object r6 = r0.f248434d
                    java.lang.Object r1 = du3.C23268a.m68194g()
                    int r2 = r0.f248435e
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    kotlin.ResultKt.m122984b(r6)
                    goto L45
                L29:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L31:
                    kotlin.ResultKt.m122984b(r6)
                    aw3.j r4 = r4.f248433d
                    com.expedia.bookings.platformfeatures.result.EGResult r5 = (com.expedia.bookings.platformfeatures.result.EGResult) r5
                    uz2.d r5 = com.expedia.bookings.utils.EGResultExtensionsKt.toSharedUIEGResult(r5)
                    r0.f248435e = r3
                    java.lang.Object r4 = r4.emit(r5, r0)
                    if (r4 != r1) goto L45
                    return r1
                L45:
                    kotlin.Unit r4 = kotlin.Unit.f159932a
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: qg3.C62350m.a.C90065a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public a(InterfaceC5604i interfaceC5604i) {
            this.f248432d = interfaceC5604i;
        }

        @Override // aw3.InterfaceC5604i
        public Object collect(InterfaceC5606j<? super AbstractC76863d<? extends DestinationWishListResponse>> interfaceC5606j, Continuation continuation) {
            Object objCollect = this.f248432d.collect(new C90065a(interfaceC5606j), continuation);
            return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
        }
    }

    public C62350m(@NotNull RefreshableEGResultRepo<l45, DestinationWishListResponse> wishlistEntryPointRepo, @NotNull INavUtilsWrapper navUtils, @NotNull UserLoginStateChangeListener userLoginStateChangeListener, @NotNull IBaseUserStateManager userStateManager, @NotNull AbstractC84087k0 ioDispatcher) {
        Intrinsics.checkNotNullParameter(wishlistEntryPointRepo, "wishlistEntryPointRepo");
        Intrinsics.checkNotNullParameter(navUtils, "navUtils");
        Intrinsics.checkNotNullParameter(userLoginStateChangeListener, "userLoginStateChangeListener");
        Intrinsics.checkNotNullParameter(userStateManager, "userStateManager");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        this.wishlistEntryPointRepo = wishlistEntryPointRepo;
        this.navUtils = navUtils;
        this.userLoginStateChangeListener = userLoginStateChangeListener;
        this.userStateManager = userStateManager;
        this.ioDispatcher = ioDispatcher;
        this.authTrigger = new Function1() { // from class: qg3.l
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C62350m.m194289q3(((Boolean) obj).booleanValue());
            }
        };
    }

    /* renamed from: q3 */
    public static final Unit m194289q3(boolean z14) {
        return Unit.f159932a;
    }

    /* renamed from: x3 */
    public static final Unit m194290x3(boolean z14) {
        return Unit.f159932a;
    }

    public final boolean isUserAuth() {
        return this.userStateManager.isUserAuthenticated();
    }

    @NotNull
    /* renamed from: r3 */
    public final Function1<Boolean, Unit> m194291r3() {
        return this.authTrigger;
    }

    @NotNull
    /* renamed from: s3 */
    public final AbstractC80849q<Boolean> m194292s3() {
        return this.userLoginStateChangeListener.getUserLoginStateChanged();
    }

    @NotNull
    /* renamed from: t3 */
    public final InterfaceC5625s0<AbstractC76863d<DestinationWishListResponse>> m194293t3() {
        return C5608k.m25683d0(new a(this.wishlistEntryPointRepo.load(l45.f194819g)), C84107p0.m264714a(this.ioDispatcher), InterfaceC5617o0.Companion.m25746b(InterfaceC5617o0.INSTANCE, 5000L, 0L, 2, null), new AbstractC76863d.Loading(null, null, 2, null));
    }

    /* renamed from: u3 */
    public final void m194294u3(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.navUtils.showAccountSignIn(context);
    }

    /* renamed from: v3 */
    public final void m194295v3() {
        this.wishlistEntryPointRepo.refresh(l45.f194819g, true);
    }

    /* renamed from: w3 */
    public final void m194296w3() {
        this.authTrigger = new Function1() { // from class: qg3.k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C62350m.m194290x3(((Boolean) obj).booleanValue());
            }
        };
    }

    /* renamed from: y3 */
    public final void m194297y3(@NotNull Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.authTrigger = function1;
    }
}

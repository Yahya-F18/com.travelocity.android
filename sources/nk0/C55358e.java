package nk0;

import com.expedia.bookings.apollographql.Checkout.GetSessionInfoQuery;
import com.expedia.bookings.fragment.PendingPointsDialogFragment;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.scheduler.BexDispatcher;
import com.expedia.bookings.scheduler.BexDispatchers;
import com.expedia.bookings.webview.WebViewConstants;
import com.expedia.cars.utils.Navigation;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.checkout.domain.EmptySessionTokenPresentException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kk0.CheckoutSessionIdentifier;
import kk0.CheckoutSessionInfo;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import qk0.C62526g;
import xv3.AbstractC84087k0;
import yk0.C85666f;

/* compiled from: GetSessionInfoUseCase.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0001\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B#\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001c\u0010\r\u001a\u0004\u0018\u00010\u00032\b\u0010\f\u001a\u0004\u0018\u00010\u0002H\u0096@¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u000f\u001a\u00020\u0002H\u0082@¢\u0006\u0004\b\u0010\u0010\u000eJ\u001b\u0010\u0014\u001a\u00020\u0003*\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lnk0/e;", "Lnk0/j;", "Lnk0/f;", "Lkk0/b;", "Lqk0/g;", "checkoutNetworkService", "Lyk0/f;", "logger", "Lxv3/k0;", "dispatcher", "<init>", "(Lqk0/g;Lyk0/f;Lxv3/k0;)V", "input", "d", "(Lnk0/f;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", Navigation.CAR_SEARCH_PARAMS, "e", "Lcom/expedia/bookings/apollographql/Checkout/GetSessionInfoQuery$Data;", "", "checkoutSessionId", PhoneLaunchActivity.TAG, "(Lcom/expedia/bookings/apollographql/Checkout/GetSessionInfoQuery$Data;Ljava/lang/String;)Lkk0/b;", "b", "Lqk0/g;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lyk0/f;", "checkout_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: nk0.e */
/* loaded from: classes17.dex */
public final class C55358e extends AbstractC55363j<GetSessionQueryParams, CheckoutSessionInfo> {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C62526g checkoutNetworkService;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C85666f logger;

    /* compiled from: GetSessionInfoUseCase.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.checkout.domain.GetSessionInfoUseCase", m123675f = "GetSessionInfoUseCase.kt", m123676l = {WebViewConstants.MINIMUM_LOADER_VALUE_TO_SHOW_CHECKOUT, PendingPointsDialogFragment.HOTEL_DAYS}, m123677m = "getSessionInfo")
    /* renamed from: nk0.e$a */
    public static final class a extends ContinuationImpl {

        /* renamed from: d */
        public Object f219206d;

        /* renamed from: e */
        public Object f219207e;

        /* renamed from: f */
        public /* synthetic */ Object f219208f;

        /* renamed from: h */
        public int f219210h;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f219208f = obj;
            this.f219210h |= Integer.MIN_VALUE;
            return C55358e.this.m172442e(null, this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C55358e(@NotNull C62526g checkoutNetworkService, @NotNull C85666f logger, @BexDispatcher(BexDispatchers.f48983IO) @NotNull AbstractC84087k0 dispatcher) {
        super(dispatcher);
        Intrinsics.checkNotNullParameter(checkoutNetworkService, "checkoutNetworkService");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        this.checkoutNetworkService = checkoutNetworkService;
        this.logger = logger;
    }

    @Override // nk0.AbstractC55363j
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public Object mo172434a(GetSessionQueryParams getSessionQueryParams, @NotNull Continuation<? super CheckoutSessionInfo> continuation) {
        if (getSessionQueryParams != null) {
            return m172442e(getSessionQueryParams, continuation);
        }
        throw new IllegalArgumentException("checkout identifiers are null");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m172442e(nk0.GetSessionQueryParams r21, kotlin.coroutines.Continuation<? super kk0.CheckoutSessionInfo> r22) {
        /*
            r20 = this;
            r0 = r20
            r1 = r21
            r2 = r22
            boolean r3 = r2 instanceof nk0.C55358e.a
            if (r3 == 0) goto L19
            r3 = r2
            nk0.e$a r3 = (nk0.C55358e.a) r3
            int r4 = r3.f219210h
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L19
            int r4 = r4 - r5
            r3.f219210h = r4
            goto L1e
        L19:
            nk0.e$a r3 = new nk0.e$a
            r3.<init>(r2)
        L1e:
            java.lang.Object r2 = r3.f219208f
            java.lang.Object r4 = du3.C23268a.m68194g()
            int r5 = r3.f219210h
            r6 = 2
            r7 = 1
            if (r5 == 0) goto L4f
            if (r5 == r7) goto L3e
            if (r5 != r6) goto L36
            java.lang.Object r0 = r3.f219206d
            kk0.b r0 = (kk0.CheckoutSessionInfo) r0
            kotlin.ResultKt.m122984b(r2)
            return r0
        L36:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L3e:
            java.lang.Object r0 = r3.f219207e
            nk0.f r0 = (nk0.GetSessionQueryParams) r0
            java.lang.Object r1 = r3.f219206d
            nk0.e r1 = (nk0.C55358e) r1
            kotlin.ResultKt.m122984b(r2)
            r19 = r1
            r1 = r0
            r0 = r19
            goto L61
        L4f:
            kotlin.ResultKt.m122984b(r2)
            qk0.g r2 = r0.checkoutNetworkService
            r3.f219206d = r0
            r3.f219207e = r1
            r3.f219210h = r7
            java.lang.Object r2 = r2.m194700a(r1, r3)
            if (r2 != r4) goto L61
            goto La5
        L61:
            ma.e r2 = (ma.C46469e) r2
            D extends ma.u0$a r2 = r2.data
            com.expedia.bookings.apollographql.Checkout.GetSessionInfoQuery$Data r2 = (com.expedia.bookings.apollographql.Checkout.GetSessionInfoQuery.Data) r2
            r5 = 0
            if (r2 == 0) goto L73
            java.lang.String r8 = r1.getSessionId()
            kk0.b r2 = r0.m172443f(r2, r8)
            goto L74
        L73:
            r2 = r5
        L74:
            yk0.f r0 = r0.logger
            if (r2 != 0) goto L7b
            com.expedia.android.foundation.remotelogger.model.Log$Level r8 = com.expedia.android.foundation.remotelogger.model.Log.Level.ERROR
            goto L7d
        L7b:
            com.expedia.android.foundation.remotelogger.model.Log$Level r8 = com.expedia.android.foundation.remotelogger.model.Log.Level.INFO
        L7d:
            java.lang.String r13 = r1.getSessionId()
            if (r2 == 0) goto L85
        L83:
            r10 = r7
            goto L87
        L85:
            r7 = 0
            goto L83
        L87:
            boolean r12 = r1.getIsValidate()
            com.expedia.bookings.androidcommon.checkout.CheckoutLoggingEvent$GetSessionQueryEvent r9 = new com.expedia.bookings.androidcommon.checkout.CheckoutLoggingEvent$GetSessionQueryEvent
            r17 = 2
            r18 = 0
            r11 = 0
            r14 = 1
            r15 = 0
            java.lang.String r16 = "HOTELS"
            r9.<init>(r10, r11, r12, r13, r14, r15, r16, r17, r18)
            r3.f219206d = r2
            r3.f219207e = r5
            r3.f219210h = r6
            java.lang.Object r0 = r0.m269095e(r8, r9, r3)
            if (r0 != r4) goto La6
        La5:
            return r4
        La6:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: nk0.C55358e.m172442e(nk0.f, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: f */
    public final CheckoutSessionInfo m172443f(GetSessionInfoQuery.Data data, String str) throws EmptySessionTokenPresentException {
        if (data.getCheckout().getGetSession().getToken() == null) {
            throw EmptySessionTokenPresentException.f44429d;
        }
        CheckoutSessionIdentifier checkoutSessionIdentifier = new CheckoutSessionIdentifier(str, data.getCheckout().getGetSession().getToken());
        List<GetSessionInfoQuery.Signal> signals = data.getCheckout().getGetSession().getSignals();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(signals, 10));
        Iterator<T> it = signals.iterator();
        while (it.hasNext()) {
            arrayList.add(((GetSessionInfoQuery.Signal) it.next()).getCheckoutUISignal());
        }
        return new CheckoutSessionInfo(checkoutSessionIdentifier, arrayList);
    }
}

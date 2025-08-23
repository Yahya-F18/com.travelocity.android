package com.expedia.bookings.androidcommon.checkout;

import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.utils.PersistentCookieManager;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xv3.C84060e1;
import xv3.C84086k;
import xv3.C84107p0;
import xv3.InterfaceC84103o0;

/* compiled from: WebCheckoutCookieManager.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/checkout/WebCheckoutCookieManager;", "", "endpointProviderInterface", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "cookieManager", "Lcom/expedia/bookings/utils/PersistentCookieManager;", "<init>", "(Lcom/expedia/bookings/server/EndpointProviderInterface;Lcom/expedia/bookings/utils/PersistentCookieManager;)V", "syncWebCookiesWithNative", "", "url", "", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class WebCheckoutCookieManager {
    public static final int $stable = 8;

    @NotNull
    private final PersistentCookieManager cookieManager;

    @NotNull
    private final EndpointProviderInterface endpointProviderInterface;

    /* compiled from: WebCheckoutCookieManager.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.androidcommon.checkout.WebCheckoutCookieManager$syncWebCookiesWithNative$1", m123675f = "WebCheckoutCookieManager.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.androidcommon.checkout.WebCheckoutCookieManager$syncWebCookiesWithNative$1 */
    public static final class C100651 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $url;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C100651(String str, Continuation<? super C100651> continuation) {
            super(2, continuation);
            this.$url = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WebCheckoutCookieManager.this.new C100651(this.$url, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            PersistentCookieManager persistentCookieManager = WebCheckoutCookieManager.this.cookieManager;
            String e3EndpointUrl = this.$url;
            if (e3EndpointUrl == null) {
                e3EndpointUrl = WebCheckoutCookieManager.this.endpointProviderInterface.getE3EndpointUrl();
            }
            persistentCookieManager.syncWebCookiesWithNative(e3EndpointUrl);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C100651) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public WebCheckoutCookieManager(@NotNull EndpointProviderInterface endpointProviderInterface, @NotNull PersistentCookieManager cookieManager) {
        Intrinsics.checkNotNullParameter(endpointProviderInterface, "endpointProviderInterface");
        Intrinsics.checkNotNullParameter(cookieManager, "cookieManager");
        this.endpointProviderInterface = endpointProviderInterface;
        this.cookieManager = cookieManager;
    }

    public final void syncWebCookiesWithNative(String url) {
        C84086k.m264625d(C84107p0.m264714a(C84060e1.m264495b()), null, null, new C100651(url, null), 3, null);
    }
}

package nk0;

import android.content.Context;
import com.expedia.bookings.apollographql.Checkout.CheckoutBookMutation;
import com.expedia.bookings.scheduler.BexDispatcher;
import com.expedia.bookings.scheduler.BexDispatchers;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.risk.trustwidget.model.client.ClientConfig;
import kk0.CheckoutSessionIdentifier;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import qk0.C62523d;
import xv3.AbstractC84087k0;

/* compiled from: BookProductUseCase.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\f\b\u0001\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B;\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0018\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0004\b\u000e\u0010\u000fJ\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002H\u0096@¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0015R&\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\f0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lnk0/b;", "Lnk0/j;", "Lkk0/a;", "Lcom/expedia/bookings/apollographql/Checkout/CheckoutBookMutation$Book;", "Lqk0/d;", "networkService", "Lxv3/k0;", "dispatcher", "Landroid/content/Context;", "context", "Lkotlin/Function2;", "Lcom/expedia/risk/trustwidget/model/client/ClientConfig;", "", "getTrustWidgetPayloadSync", "<init>", "(Lqk0/d;Lxv3/k0;Landroid/content/Context;Lkotlin/jvm/functions/Function2;)V", "input", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lkk0/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "Lqk0/d;", "Landroid/content/Context;", "d", "Lkotlin/jvm/functions/Function2;", "checkout_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: nk0.b */
/* loaded from: classes17.dex */
public final class C55355b extends AbstractC55363j<CheckoutSessionIdentifier, CheckoutBookMutation.Book> {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C62523d networkService;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Function2<ClientConfig, Context, String> getTrustWidgetPayloadSync;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C55355b(@NotNull C62523d networkService, @BexDispatcher(BexDispatchers.f48983IO) @NotNull AbstractC84087k0 dispatcher, @NotNull Context context, @NotNull Function2<? super ClientConfig, ? super Context, String> getTrustWidgetPayloadSync) {
        super(dispatcher);
        Intrinsics.checkNotNullParameter(networkService, "networkService");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(getTrustWidgetPayloadSync, "getTrustWidgetPayloadSync");
        this.networkService = networkService;
        this.context = context;
        this.getTrustWidgetPayloadSync = getTrustWidgetPayloadSync;
    }

    @Override // nk0.AbstractC55363j
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public Object mo172434a(CheckoutSessionIdentifier checkoutSessionIdentifier, @NotNull Continuation<? super CheckoutBookMutation.Book> continuation) {
        if (checkoutSessionIdentifier == null) {
            throw new IllegalArgumentException("checkout identifiers are null");
        }
        String strInvoke = this.getTrustWidgetPayloadSync.invoke(C55356c.m172438b(), this.context);
        return this.networkService.m194695a(checkoutSessionIdentifier.getCheckoutSessionId(), checkoutSessionIdentifier.getCheckoutSessionToken(), strInvoke, continuation);
    }
}

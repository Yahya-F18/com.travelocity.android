package nk0;

import com.expedia.bookings.scheduler.BexDispatcher;
import com.expedia.bookings.scheduler.BexDispatchers;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p735xc.CheckoutDetailsBookButtonQuery;
import qk0.C62522c;
import xv3.AbstractC84087k0;

/* compiled from: GetBookButtonDataUseCase.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0001\u0018\u00002\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001B\u0019\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u0002H\u0096@¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lnk0/d;", "Lnk0/j;", "", "Lxc/a$f;", "Lxv3/k0;", "dispatcher", "Lqk0/c;", "networkService", "<init>", "(Lxv3/k0;Lqk0/c;)V", "input", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "Lqk0/c;", "checkout_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: nk0.d */
/* loaded from: classes17.dex */
public final class C55357d extends AbstractC55363j<String, CheckoutDetailsBookButtonQuery.Data> {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C62522c networkService;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C55357d(@BexDispatcher(BexDispatchers.f48983IO) @NotNull AbstractC84087k0 dispatcher, @NotNull C62522c networkService) {
        super(dispatcher);
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        Intrinsics.checkNotNullParameter(networkService, "networkService");
        this.networkService = networkService;
    }

    @Override // nk0.AbstractC55363j
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public Object mo172434a(String str, @NotNull Continuation<? super CheckoutDetailsBookButtonQuery.Data> continuation) {
        if (str != null) {
            return this.networkService.m194693a(str, continuation);
        }
        throw new IllegalArgumentException("checkoutSessionId is null");
    }
}

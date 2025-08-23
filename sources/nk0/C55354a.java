package nk0;

import com.expedia.bookings.apollographql.Checkout.AbandonBookingMutation;
import com.expedia.bookings.scheduler.BexDispatcher;
import com.expedia.bookings.scheduler.BexDispatchers;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kk0.CheckoutSessionIdentifier;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import qk0.C62520a;
import xv3.AbstractC84087k0;

/* compiled from: AbandonBookingUseCase.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0001\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u001b\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u0002H\u0096@¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lnk0/a;", "Lnk0/j;", "Lkk0/a;", "Lcom/expedia/bookings/apollographql/Checkout/AbandonBookingMutation$AbandonBooking;", "Lqk0/a;", "abandonBookingService", "Lxv3/k0;", "dispatcher", "<init>", "(Lqk0/a;Lxv3/k0;)V", "input", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lkk0/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "Lqk0/a;", "checkout_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: nk0.a */
/* loaded from: classes17.dex */
public final class C55354a extends AbstractC55363j<CheckoutSessionIdentifier, AbandonBookingMutation.AbandonBooking> {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C62520a abandonBookingService;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C55354a(@NotNull C62520a abandonBookingService, @BexDispatcher(BexDispatchers.f48983IO) @NotNull AbstractC84087k0 dispatcher) {
        super(dispatcher);
        Intrinsics.checkNotNullParameter(abandonBookingService, "abandonBookingService");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        this.abandonBookingService = abandonBookingService;
    }

    @Override // nk0.AbstractC55363j
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public Object mo172434a(CheckoutSessionIdentifier checkoutSessionIdentifier, @NotNull Continuation<? super AbandonBookingMutation.AbandonBooking> continuation) {
        if (checkoutSessionIdentifier == null) {
            throw new IllegalArgumentException("checkout identifiers are null");
        }
        return this.abandonBookingService.m194689a(checkoutSessionIdentifier.getCheckoutSessionId(), checkoutSessionIdentifier.getCheckoutSessionToken(), continuation);
    }
}

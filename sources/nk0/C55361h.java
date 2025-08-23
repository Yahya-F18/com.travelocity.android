package nk0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kk0.PublishInteractionAttributes;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import qk0.C62531l;
import qk0.InteractionEvent;
import xv3.AbstractC84087k0;

/* compiled from: PublishInteractionUseCase.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001B\u001b\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u0002H\u0096@¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lnk0/h;", "Lnk0/j;", "Lkk0/c;", "", "Lqk0/l;", "networkService", "Lxv3/k0;", "dispatcher", "<init>", "(Lqk0/l;Lxv3/k0;)V", "input", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lkk0/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "Lqk0/l;", "checkout_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: nk0.h */
/* loaded from: classes17.dex */
public final class C55361h extends AbstractC55363j<PublishInteractionAttributes, String> {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C62531l networkService;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C55361h(@NotNull C62531l networkService, @NotNull AbstractC84087k0 dispatcher) {
        super(dispatcher);
        Intrinsics.checkNotNullParameter(networkService, "networkService");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        this.networkService = networkService;
    }

    @Override // nk0.AbstractC55363j
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public Object mo172434a(PublishInteractionAttributes publishInteractionAttributes, @NotNull Continuation<? super String> continuation) {
        if (publishInteractionAttributes == null) {
            throw new IllegalArgumentException("Publish Interaction Event Attributes are null");
        }
        return this.networkService.m194711a(new InteractionEvent(publishInteractionAttributes.getErrorToken(), publishInteractionAttributes.getEventName(), publishInteractionAttributes.getOrderId(), publishInteractionAttributes.getSessionId(), publishInteractionAttributes.getTripId(), publishInteractionAttributes.getPageLocation()), continuation);
    }
}

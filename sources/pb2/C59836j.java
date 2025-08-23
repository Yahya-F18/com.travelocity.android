package pb2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p825zx.ShoppingInvokeFunction;
import ql2.InterfaceC62622c;

/* compiled from: ShoppingBannerInvokeFunctionProvider.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nR#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00040\u00038\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lpb2/j;", "Lql2/c;", "Lzx/p;", "Lkotlin/Function1;", "", "onActionInvoked", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "data", "b", "(Lzx/p;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkotlin/jvm/functions/Function1;", "getOnActionInvoked", "()Lkotlin/jvm/functions/Function1;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pb2.j */
/* loaded from: classes19.dex */
public final class C59836j implements InterfaceC62622c<ShoppingInvokeFunction> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Function1<ShoppingInvokeFunction, Unit> onActionInvoked;

    /* JADX WARN: Multi-variable type inference failed */
    public C59836j(@NotNull Function1<? super ShoppingInvokeFunction, Unit> onActionInvoked) {
        Intrinsics.checkNotNullParameter(onActionInvoked, "onActionInvoked");
        this.onActionInvoked = onActionInvoked;
    }

    @Override // ql2.InterfaceC62622c
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void mo187064a(@NotNull ShoppingInvokeFunction data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.onActionInvoked.invoke(data);
    }
}

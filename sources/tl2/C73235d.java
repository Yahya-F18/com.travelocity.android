package tl2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p825zx.ShoppingScrollsToView;
import ql2.InterfaceC62637r;

/* compiled from: SectionGroupScrollProvider.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nR#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00040\u00038\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Ltl2/d;", "Lql2/r;", "Lzx/s0;", "Lkotlin/Function1;", "", "onScrollInvoked", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "scrollsToView", "b", "(Lzx/s0;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkotlin/jvm/functions/Function1;", "getOnScrollInvoked", "()Lkotlin/jvm/functions/Function1;", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tl2.d */
/* loaded from: classes2.dex */
public final class C73235d implements InterfaceC62637r<ShoppingScrollsToView> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Function1<ShoppingScrollsToView, Unit> onScrollInvoked;

    /* JADX WARN: Multi-variable type inference failed */
    public C73235d(@NotNull Function1<? super ShoppingScrollsToView, Unit> onScrollInvoked) {
        Intrinsics.checkNotNullParameter(onScrollInvoked, "onScrollInvoked");
        this.onScrollInvoked = onScrollInvoked;
    }

    @Override // ql2.InterfaceC62637r
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void mo194941a(@NotNull ShoppingScrollsToView scrollsToView) {
        Intrinsics.checkNotNullParameter(scrollsToView, "scrollsToView");
        if (scrollsToView.getTargetRef().length() > 0) {
            this.onScrollInvoked.invoke(scrollsToView);
        }
    }
}

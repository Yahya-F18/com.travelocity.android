package rl2;

import androidx.view.AbstractC4086d1;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import ke.ClickStreamEventFragment;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p825zx.ShoppingScrollsToView;
import rl2.AbstractC65694d;
import sl2.AbstractC69301z;
import tz2.InterfaceC74590v;

/* compiled from: ProductAmenitiesViewModel.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0001¢\u0006\u0004\b\r\u0010\u000eJ3\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\t2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00060\u0011H\u0000¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00040\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00040\u001a8F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, m122960d2 = {"Lrl2/l;", "Landroidx/lifecycle/d1;", "<init>", "()V", "", "shouldScroll", "", "r3", "(Z)V", "Ltz2/v;", "tracking", "Lzx/s0;", "shoppingScrollsToView", "q3", "(Ltz2/v;Lzx/s0;)V", "Lsl2/z;", "interaction", "Lkotlin/Function1;", "Lrl2/d;", "productAmenitiesInteraction", "p3", "(Lsl2/z;Ltz2/v;Lkotlin/jvm/functions/Function1;)V", "Law3/e0;", "d", "Law3/e0;", "_shouldScrollToRooms", "Law3/s0;", "o3", "()Law3/s0;", "shouldScrollToRooms", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rl2.l */
/* loaded from: classes2.dex */
public final class C65702l extends AbstractC4086d1 {

    /* renamed from: e */
    public static final int f263656e = 8;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<Boolean> _shouldScrollToRooms = C5629u0.m25784a(Boolean.FALSE);

    @NotNull
    /* renamed from: o3 */
    public final InterfaceC5625s0<Boolean> m205901o3() {
        return this._shouldScrollToRooms;
    }

    /* renamed from: p3 */
    public final void m205902p3(@NotNull AbstractC69301z interaction, @NotNull InterfaceC74590v tracking, @NotNull Function1<? super AbstractC65694d, Unit> productAmenitiesInteraction) {
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(productAmenitiesInteraction, "productAmenitiesInteraction");
        if (interaction instanceof AbstractC69301z.OnShoppingScrollsToViewInvoked) {
            m205904r3(true);
            m205903q3(tracking, ((AbstractC69301z.OnShoppingScrollsToViewInvoked) interaction).getShoppingScrollsToView());
        } else if (interaction instanceof AbstractC69301z.c) {
            productAmenitiesInteraction.invoke(AbstractC65694d.a.f263636a);
        }
    }

    /* renamed from: q3 */
    public final void m205903q3(@NotNull InterfaceC74590v tracking, @NotNull ShoppingScrollsToView shoppingScrollsToView) {
        ClickStreamEventFragment clickStreamEventFragment;
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(shoppingScrollsToView, "shoppingScrollsToView");
        ShoppingScrollsToView.Event event = shoppingScrollsToView.getEvent();
        if (event == null || (clickStreamEventFragment = event.getClickStreamEventFragment()) == null) {
            return;
        }
        C65693c.m205885a(tracking, clickStreamEventFragment);
    }

    /* renamed from: r3 */
    public final void m205904r3(boolean shouldScroll) {
        this._shouldScrollToRooms.setValue(Boolean.valueOf(shouldScroll));
    }
}

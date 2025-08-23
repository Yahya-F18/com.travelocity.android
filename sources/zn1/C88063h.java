package zn1;

import androidx.view.AbstractC4086d1;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import eo1.EnumC25300a;
import kotlin.C53513x2;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: OKCCViewModel.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00040\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001d\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00040\u001b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, m122960d2 = {"Lzn1/h;", "Landroidx/lifecycle/d1;", "<init>", "()V", "", "isVisible", "", "r3", "(Z)V", "Leo1/a;", "variant", "q3", "(Leo1/a;)V", "Law3/e0;", "d", "Law3/e0;", "_showOKCCLoadingCard", "Law3/s0;", "e", "Law3/s0;", "p3", "()Law3/s0;", "showOKCCLoadingCard", "Ln0/i1;", PhoneLaunchActivity.TAG, "Ln0/i1;", "_refreshOnPriceUpdate", "Ln0/d3;", "g", "Ln0/d3;", "o3", "()Ln0/d3;", "refreshOnPriceUpdate", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zn1.h */
/* loaded from: classes18.dex */
public final class C88063h extends AbstractC4086d1 {

    /* renamed from: h */
    public static final int f364344h = 8;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<Boolean> _showOKCCLoadingCard;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<Boolean> showOKCCLoadingCard;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<Boolean> _refreshOnPriceUpdate;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53426d3<Boolean> refreshOnPriceUpdate;

    public C88063h() {
        InterfaceC5597e0<Boolean> interfaceC5597e0M25784a = C5629u0.m25784a(Boolean.TRUE);
        this._showOKCCLoadingCard = interfaceC5597e0M25784a;
        this.showOKCCLoadingCard = C5608k.m25678b(interfaceC5597e0M25784a);
        InterfaceC53449i1<Boolean> interfaceC53449i1M167685f = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
        this._refreshOnPriceUpdate = interfaceC53449i1M167685f;
        this.refreshOnPriceUpdate = interfaceC53449i1M167685f;
    }

    @NotNull
    /* renamed from: o3 */
    public final InterfaceC53426d3<Boolean> m277159o3() {
        return this.refreshOnPriceUpdate;
    }

    @NotNull
    /* renamed from: p3 */
    public final InterfaceC5625s0<Boolean> m277160p3() {
        return this.showOKCCLoadingCard;
    }

    /* renamed from: q3 */
    public final void m277161q3(@NotNull EnumC25300a variant) {
        Intrinsics.checkNotNullParameter(variant, "variant");
        this._refreshOnPriceUpdate.setValue(Boolean.valueOf(variant.m75073b()));
    }

    /* renamed from: r3 */
    public final void m277162r3(boolean isVisible) {
        this._showOKCCLoadingCard.setValue(Boolean.valueOf(isVisible));
    }
}

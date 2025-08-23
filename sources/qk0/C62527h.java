package qk0;

import aw3.InterfaceC5625s0;
import com.expedia.bookings.androidcommon.utils.network.EGNetworkStatusProvider;
import jm1.InterfaceC37222e1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CheckoutNetworkStatusProvider.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lqk0/h;", "Ljm1/e1;", "Lcom/expedia/bookings/androidcommon/utils/network/EGNetworkStatusProvider;", "egNetworkStatusProvider", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/network/EGNetworkStatusProvider;)V", "d", "Lcom/expedia/bookings/androidcommon/utils/network/EGNetworkStatusProvider;", "Law3/s0;", "", "isOnline", "()Law3/s0;", "checkout_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qk0.h */
/* loaded from: classes17.dex */
public final class C62527h implements InterfaceC37222e1 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final EGNetworkStatusProvider egNetworkStatusProvider;

    public C62527h(@NotNull EGNetworkStatusProvider egNetworkStatusProvider) {
        Intrinsics.checkNotNullParameter(egNetworkStatusProvider, "egNetworkStatusProvider");
        this.egNetworkStatusProvider = egNetworkStatusProvider;
    }

    @Override // jm1.InterfaceC37222e1
    @NotNull
    public InterfaceC5625s0<Boolean> isOnline() {
        return this.egNetworkStatusProvider.isOnline();
    }
}

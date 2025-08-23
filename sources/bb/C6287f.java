package bb;

import aw3.InterfaceC5604i;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.C46467d;
import ma.C46469e;
import ma.InterfaceC46494q0;
import ma.InterfaceC46502u0;
import ma.InterfaceC46510y0;
import org.jetbrains.annotations.NotNull;
import p206eb.InterfaceC24400b;

/* compiled from: NetworkInterceptor.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J;\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000e0\r\"\b\b\u0000\u0010\b*\u00020\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012¨\u0006\u0014"}, m122960d2 = {"Lbb/f;", "Lbb/a;", "Leb/b;", "networkTransport", "subscriptionNetworkTransport", "<init>", "(Leb/b;Leb/b;)V", "Lma/u0$a;", "D", "Lma/d;", ReqResponseLog.KEY_REQUEST, "Lbb/b;", Constants.HOTEL_FILTER_CHAIN, "Law3/i;", "Lma/e;", "intercept", "(Lma/d;Lbb/b;)Law3/i;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Leb/b;", "b", "apollo-runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bb.f */
/* loaded from: classes12.dex */
public final class C6287f implements InterfaceC6282a {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC24400b networkTransport;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC24400b subscriptionNetworkTransport;

    public C6287f(@NotNull InterfaceC24400b networkTransport, @NotNull InterfaceC24400b subscriptionNetworkTransport) {
        Intrinsics.checkNotNullParameter(networkTransport, "networkTransport");
        Intrinsics.checkNotNullParameter(subscriptionNetworkTransport, "subscriptionNetworkTransport");
        this.networkTransport = networkTransport;
        this.subscriptionNetworkTransport = subscriptionNetworkTransport;
    }

    @Override // bb.InterfaceC6282a
    @NotNull
    public <D extends InterfaceC46502u0.a> InterfaceC5604i<C46469e<D>> intercept(@NotNull C46467d<D> request, @NotNull InterfaceC6283b chain) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(chain, "chain");
        InterfaceC46502u0<D> interfaceC46502u0M146376g = request.m146376g();
        if (interfaceC46502u0M146376g instanceof InterfaceC46510y0) {
            return this.networkTransport.mo72136a(request);
        }
        if (interfaceC46502u0M146376g instanceof InterfaceC46494q0) {
            return this.networkTransport.mo72136a(request);
        }
        throw new IllegalStateException("");
    }
}

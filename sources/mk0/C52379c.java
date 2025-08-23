package mk0;

import android.content.Context;
import com.expedia.bookings.scheduler.BexDispatcher;
import com.expedia.bookings.scheduler.BexDispatchers;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.risk.trustwidget.api.TrustWidgetAPI;
import com.expedia.risk.trustwidget.model.client.ClientConfig;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import nk0.C55355b;
import nk0.C55357d;
import nk0.C55361h;
import nk0.C55364k;
import org.jetbrains.annotations.NotNull;
import qk0.C62522c;
import qk0.C62523d;
import qk0.C62529j;
import qk0.C62531l;
import xv3.AbstractC84087k0;
import xv3.C84060e1;

/* compiled from: CheckoutModule.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0001¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\r2\b\b\u0001\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u00132\b\b\u0001\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u00172\b\b\u0001\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lmk0/c;", "", "<init>", "()V", "Lqk0/d;", "networkService", "Lxv3/k0;", "dispatcher", "Landroid/content/Context;", "context", "Lnk0/b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqk0/d;Lxv3/k0;Landroid/content/Context;)Lnk0/b;", "Lqk0/j;", "Lnk0/k;", "e", "(Lqk0/j;Lxv3/k0;)Lnk0/k;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lxv3/k0;", "Lqk0/l;", "Lnk0/h;", "d", "(Lqk0/l;Lxv3/k0;)Lnk0/h;", "Lqk0/c;", "Lnk0/d;", "b", "(Lqk0/c;Lxv3/k0;)Lnk0/d;", "checkout_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mk0.c */
/* loaded from: classes17.dex */
public final class C52379c {

    /* compiled from: CheckoutModule.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mk0.c$a */
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function2<ClientConfig, Context, String> {

        /* renamed from: d */
        public static final a f209780d = new a();

        public a() {
            super(2, TrustWidgetAPI.class, "getTrustPayloadSync", "getTrustPayloadSync(Lcom/expedia/risk/trustwidget/model/client/ClientConfig;Landroid/content/Context;)Ljava/lang/String;", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: r, reason: merged with bridge method [inline-methods] */
        public final String invoke(ClientConfig p04, Context p14) {
            Intrinsics.checkNotNullParameter(p04, "p0");
            Intrinsics.checkNotNullParameter(p14, "p1");
            return TrustWidgetAPI.getTrustPayloadSync(p04, p14);
        }
    }

    @NotNull
    /* renamed from: a */
    public final C55355b m164774a(@NotNull C62523d networkService, @BexDispatcher(BexDispatchers.f48983IO) @NotNull AbstractC84087k0 dispatcher, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(networkService, "networkService");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        Intrinsics.checkNotNullParameter(context, "context");
        return new C55355b(networkService, dispatcher, context, a.f209780d);
    }

    @NotNull
    /* renamed from: b */
    public final C55357d m164775b(@NotNull C62522c networkService, @BexDispatcher(BexDispatchers.f48983IO) @NotNull AbstractC84087k0 dispatcher) {
        Intrinsics.checkNotNullParameter(networkService, "networkService");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        return new C55357d(dispatcher, networkService);
    }

    @BexDispatcher(BexDispatchers.f48983IO)
    @NotNull
    /* renamed from: c */
    public final AbstractC84087k0 m164776c() {
        return C84060e1.m264495b();
    }

    @NotNull
    /* renamed from: d */
    public final C55361h m164777d(@NotNull C62531l networkService, @BexDispatcher(BexDispatchers.f48983IO) @NotNull AbstractC84087k0 dispatcher) {
        Intrinsics.checkNotNullParameter(networkService, "networkService");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        return new C55361h(networkService, dispatcher);
    }

    @NotNull
    /* renamed from: e */
    public final C55364k m164778e(@NotNull C62529j networkService, @BexDispatcher(BexDispatchers.f48983IO) @NotNull AbstractC84087k0 dispatcher) {
        Intrinsics.checkNotNullParameter(networkService, "networkService");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        return new C55364k(dispatcher, networkService);
    }
}

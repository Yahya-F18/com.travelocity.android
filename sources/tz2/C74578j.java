package tz2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.ClientInfoInput;
import md0.IdentityInput;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;
import uz2.C76860a;

/* compiled from: HttpClientProvider.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0002¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\r\u001a\u00020\f2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\tH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0010\u001a\u0004\b\u0014\u0010\u0012¨\u0006\u0015"}, m122960d2 = {"Ltz2/j;", "Ltz2/p;", "Lma/w0;", "Lmd0/z00;", "clientInfo", "Lmd0/ck1;", "identityInfo", "<init>", "(Lma/w0;Lma/w0;)V", "", "", "headers", "Lokhttp3/OkHttpClient;", "getHttpClient", "(Ljava/util/Map;)Lokhttp3/OkHttpClient;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "getClientInfo", "()Lma/w0;", "b", "getIdentityInfo", "shared-ui-core_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tz2.j */
/* loaded from: classes2.dex */
public final class C74578j implements InterfaceC74584p {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final AbstractC46506w0<ClientInfoInput> clientInfo;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final AbstractC46506w0<IdentityInput> identityInfo;

    public C74578j(@NotNull AbstractC46506w0<ClientInfoInput> clientInfo, @NotNull AbstractC46506w0<IdentityInput> identityInfo) {
        Intrinsics.checkNotNullParameter(clientInfo, "clientInfo");
        Intrinsics.checkNotNullParameter(identityInfo, "identityInfo");
        this.clientInfo = clientInfo;
        this.identityInfo = identityInfo;
    }

    @Override // tz2.InterfaceC74584p
    @NotNull
    public OkHttpClient getHttpClient(@NotNull Map<String, String> headers) {
        Intrinsics.checkNotNullParameter(headers, "headers");
        if (this.clientInfo.m146515a() != null && this.identityInfo.m146515a() != null) {
            headers = null;
        }
        if (headers == null) {
            ClientInfoInput clientInfoInputM146515a = this.clientInfo.m146515a();
            if (clientInfoInputM146515a == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            ClientInfoInput clientInfoInput = clientInfoInputM146515a;
            IdentityInput identityInputM146515a = this.identityInfo.m146515a();
            if (identityInputM146515a == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            headers = C41077t.m123594n(TuplesKt.m122991a("Client-Info", clientInfoInput.getName() + "," + ((Object) clientInfoInput.m163145b().m146515a()) + ",external"), TuplesKt.m122991a("Device-User-Agent-ID", identityInputM146515a.getDuaid()));
        }
        return new OkHttpClient.Builder().addInterceptor(new C76860a(headers)).build();
    }
}

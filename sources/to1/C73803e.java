package to1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import la.C43325c;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;
import yg1.InterfaceC85381a;

/* compiled from: SecureApolloClientProvider.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, m122960d2 = {"Lto1/e;", "Lyg1/a;", "Lla/c;", "apolloClient", "<init>", "(Lla/c;)V", "", "serverUrl", "Lokhttp3/OkHttpClient;", "okHttpClient", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Lokhttp3/OkHttpClient;)Lla/c;", "Lla/c;", "getClient", "()Lla/c;", "client", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: to1.e */
/* loaded from: classes18.dex */
public final class C73803e implements InterfaceC85381a {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C43325c client;

    public C73803e(@NotNull C43325c apolloClient) {
        Intrinsics.checkNotNullParameter(apolloClient, "apolloClient");
        this.client = apolloClient;
    }

    @Override // yg1.InterfaceC85381a
    @NotNull
    /* renamed from: a */
    public C43325c mo232810a(@NotNull String serverUrl, @NotNull OkHttpClient okHttpClient) {
        Intrinsics.checkNotNullParameter(serverUrl, "serverUrl");
        Intrinsics.checkNotNullParameter(okHttpClient, "okHttpClient");
        return this.client;
    }
}

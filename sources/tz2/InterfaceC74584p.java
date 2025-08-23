package tz2;

import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.C41077t;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;

/* compiled from: HttpClientProvider.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J%\u0010\u0006\u001a\u00020\u00052\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Ltz2/p;", "", "", "", "headers", "Lokhttp3/OkHttpClient;", "getHttpClient", "(Ljava/util/Map;)Lokhttp3/OkHttpClient;", "shared-ui-core_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tz2.p */
/* loaded from: classes2.dex */
public interface InterfaceC74584p {

    /* compiled from: HttpClientProvider.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tz2.p$a */
    public static final class a {
        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: a */
        public static /* synthetic */ OkHttpClient m234658a(InterfaceC74584p interfaceC74584p, Map map, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getHttpClient");
            }
            if ((i14 & 1) != 0) {
                map = C41077t.m123590j();
            }
            return interfaceC74584p.getHttpClient(map);
        }
    }

    @NotNull
    OkHttpClient getHttpClient(@NotNull Map<String, String> headers);
}

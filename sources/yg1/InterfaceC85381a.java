package yg1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import la.C43325c;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;

/* compiled from: ApolloClientProvider.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lyg1/a;", "", "", "serverUrl", "Lokhttp3/OkHttpClient;", "okHttpClient", "Lla/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Lokhttp3/OkHttpClient;)Lla/c;", "network_productionRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: yg1.a */
/* loaded from: classes17.dex */
public interface InterfaceC85381a {

    /* compiled from: ApolloClientProvider.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: yg1.a$a */
    public static final class a {
        /* renamed from: a */
        public static /* synthetic */ C43325c m268283a(InterfaceC85381a interfaceC85381a, String str, OkHttpClient okHttpClient, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getInstance");
            }
            if ((i14 & 1) != 0) {
                str = "";
            }
            if ((i14 & 2) != 0) {
                okHttpClient = new OkHttpClient();
            }
            return interfaceC85381a.mo232810a(str, okHttpClient);
        }
    }

    @NotNull
    /* renamed from: a */
    C43325c mo232810a(@NotNull String serverUrl, @NotNull OkHttpClient okHttpClient);
}

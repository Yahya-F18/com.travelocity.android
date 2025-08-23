package zg1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import xg1.EdgeToken;
import xg1.InterfaceC82819b;

/* compiled from: TokenizationService.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J=\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\b2\u0006\u0010\n\u001a\u00020\u0006H\u0086@ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000f\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0010"}, m122960d2 = {"Lzg1/a;", "", "Lxg1/b;", "tokenApi", "<init>", "(Lxg1/b;)V", "", "url", "", "data", "accessToken", "Lretrofit2/Response;", "Lxg1/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lxg1/b;", "network_productionRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: zg1.a */
/* loaded from: classes17.dex */
public final class C87234a {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC82819b tokenApi;

    public C87234a(@NotNull InterfaceC82819b tokenApi) {
        Intrinsics.checkNotNullParameter(tokenApi, "tokenApi");
        this.tokenApi = tokenApi;
    }

    /* renamed from: a */
    public final Object m274043a(@NotNull String str, @NotNull Map<String, ? extends Object> map, @NotNull String str2, @NotNull Continuation<? super Response<EdgeToken>> continuation) {
        return this.tokenApi.m261444a(str, map, "Bearer " + str2, continuation);
    }
}

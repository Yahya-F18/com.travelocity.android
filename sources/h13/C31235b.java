package h13;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;
import t03.InterfaceC71307i;

/* compiled from: NaverRedirectUriProvider.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u0000 \n2\u00020\u0001:\u0001\u0007B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lh13/b;", "", "Lt03/i;", "clientInfoConfig", "<init>", "(Lt03/i;)V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "Lt03/i;", "b", "social_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: h13.b */
/* loaded from: classes3.dex */
public final class C31235b {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC71307i clientInfoConfig;

    public C31235b(@NotNull InterfaceC71307i clientInfoConfig) {
        Intrinsics.checkNotNullParameter(clientInfoConfig, "clientInfoConfig");
        this.clientInfoConfig = clientInfoConfig;
    }

    /* renamed from: a */
    public final String m93129a() {
        HttpUrl httpUrl = HttpUrl.INSTANCE.parse(this.clientInfoConfig.getBaseEndpointURL());
        if (httpUrl == null) {
            return null;
        }
        return httpUrl + "user/oidc/authenticate";
    }
}

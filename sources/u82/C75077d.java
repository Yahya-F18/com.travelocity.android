package u82;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;

/* compiled from: NaverRedirectUriProvider.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u0000 \t2\u00020\u0001:\u0001\u0006B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\b¨\u0006\n"}, m122960d2 = {"Lu82/d;", "", "", "baseEndPointUrl", "<init>", "(Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "Ljava/lang/String;", "b", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: u82.d */
/* loaded from: classes19.dex */
public final class C75077d {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String baseEndPointUrl;

    public C75077d(@NotNull String baseEndPointUrl) {
        Intrinsics.checkNotNullParameter(baseEndPointUrl, "baseEndPointUrl");
        this.baseEndPointUrl = baseEndPointUrl;
    }

    /* renamed from: a */
    public final String m235338a() {
        HttpUrl httpUrl = HttpUrl.INSTANCE.parse(this.baseEndPointUrl);
        if (httpUrl == null) {
            return null;
        }
        return httpUrl + "user/oidc/authenticate";
    }
}

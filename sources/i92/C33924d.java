package i92;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: InsurtechLogEvent.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\f\b\u0011\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000b\u001a\u0004\b\u000e\u0010\rR\u001a\u0010\u0005\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\u000b\u001a\u0004\b\u000f\u0010\rR(\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\n\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Li92/d;", "", "", "featureName", "featureLocation", GrowthMobileProviderImpl.MESSAGE, "", "additionalData", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/lang/String;", "b", "d", "Ljava/util/Map;", "()Ljava/util/Map;", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: i92.d */
/* loaded from: classes19.dex */
public class C33924d {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String featureName;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String featureLocation;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final String message;

    /* renamed from: d, reason: from kotlin metadata */
    public final Map<String, String> additionalData;

    public C33924d(@NotNull String featureName, @NotNull String featureLocation, @NotNull String message, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        Intrinsics.checkNotNullParameter(featureLocation, "featureLocation");
        Intrinsics.checkNotNullParameter(message, "message");
        this.featureName = featureName;
        this.featureLocation = featureLocation;
        this.message = message;
        this.additionalData = map;
    }

    /* renamed from: a */
    public Map<String, String> mo100886a() {
        throw null;
    }

    @NotNull
    /* renamed from: b */
    public String mo100887b() {
        throw null;
    }

    @NotNull
    /* renamed from: c */
    public String mo100888c() {
        throw null;
    }

    @NotNull
    /* renamed from: d */
    public String mo100889d() {
        throw null;
    }
}

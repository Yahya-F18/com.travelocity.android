package i92;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: InsurtechLogEvent.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0010\b\u0001\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000b\u001a\u0004\b\u000f\u0010\rR\u001a\u0010\u0005\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u0011\u0010\rR(\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Li92/f;", "Li92/d;", "", "featureName", "featureLocation", GrowthMobileProviderImpl.MESSAGE, "", "additionalData", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "e", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/lang/String;", PhoneLaunchActivity.TAG, "b", "g", "d", "h", "Ljava/util/Map;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/Map;", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: i92.f */
/* loaded from: classes19.dex */
public final class C33926f extends C33924d {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final String featureName;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final String featureLocation;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final String message;

    /* renamed from: h, reason: from kotlin metadata */
    public final Map<String, String> additionalData;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C33926f(String str, String str2, String str3, Map map, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i14 & 4) != 0) {
            str3 = "INSURTECH_" + str + "_PRESENTED";
        }
        this(str, str2, str3, (i14 & 8) != 0 ? null : map);
    }

    @Override // i92.C33924d
    /* renamed from: a */
    public Map<String, String> mo100886a() {
        return this.additionalData;
    }

    @Override // i92.C33924d
    @NotNull
    /* renamed from: b, reason: from getter */
    public String getFeatureLocation() {
        return this.featureLocation;
    }

    @Override // i92.C33924d
    @NotNull
    /* renamed from: c, reason: from getter */
    public String getFeatureName() {
        return this.featureName;
    }

    @Override // i92.C33924d
    @NotNull
    /* renamed from: d, reason: from getter */
    public String getMessage() {
        return this.message;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C33926f(@NotNull String featureName, @NotNull String featureLocation, @NotNull String message, Map<String, String> map) {
        super(featureName, featureLocation, message, map);
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        Intrinsics.checkNotNullParameter(featureLocation, "featureLocation");
        Intrinsics.checkNotNullParameter(message, "message");
        this.featureName = featureName;
        this.featureLocation = featureLocation;
        this.message = message;
        this.additionalData = map;
    }
}

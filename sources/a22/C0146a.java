package a22;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import mo.RandomAccessOneQuery;
import org.jetbrains.annotations.NotNull;
import tz2.AbstractC74587s;
import tz2.C74588t;
import tz2.InterfaceC74589u;
import uz2.AbstractC76863d;

/* compiled from: FastTrackTelemetry.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\f\u001a\u00020\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\f\u0010\rJ%\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00102\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001b\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u00028\u0002X\u0082D¢\u0006\u0006\n\u0004\b\f\u0010\u0017R\u0014\u0010\u001e\u001a\u00020\u00028\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001d\u0010\u0017R\u0014\u0010 \u001a\u00020\u00028\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001f\u0010\u0017R\u0016\u0010\u0014\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006#"}, m122960d2 = {"La22/a;", "", "", "featureId", "Ltz2/u;", "telemetry", "<init>", "(Ljava/lang/String;Ltz2/u;)V", "Luz2/d;", "Lmo/a$b;", "state", "", "d", "(Luz2/d;)V", "", "addLoadingTime", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Z)Ljava/util/Map;", "", "startTime", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(J)Ljava/lang/String;", "Ljava/lang/String;", "b", "Ltz2/u;", "Z", "startTracking", "featureIdKey", "e", "componentName", PhoneLaunchActivity.TAG, "loadingTimeKey", "g", "J", "fast-track_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: a22.a */
/* loaded from: classes19.dex */
public final class C0146a {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String featureId;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74589u telemetry;

    /* renamed from: c, reason: from kotlin metadata */
    public boolean startTracking;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String featureIdKey;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final String componentName;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final String loadingTimeKey;

    /* renamed from: g, reason: from kotlin metadata */
    public long startTime;

    public C0146a(@NotNull String featureId, @NotNull InterfaceC74589u telemetry) {
        Intrinsics.checkNotNullParameter(featureId, "featureId");
        Intrinsics.checkNotNullParameter(telemetry, "telemetry");
        this.featureId = featureId;
        this.telemetry = telemetry;
        this.featureIdKey = "featureId";
        this.componentName = "RandomAccessOneQuery";
        this.loadingTimeKey = "loadingDurationInSeconds";
        this.startTime = System.currentTimeMillis();
    }

    /* renamed from: b */
    public static /* synthetic */ Map m374b(C0146a c0146a, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = true;
        }
        return c0146a.m375a(z14);
    }

    /* renamed from: a */
    public final Map<String, String> m375a(boolean addLoadingTime) {
        HashMap map = new HashMap();
        map.put(this.featureIdKey, this.featureId);
        if (addLoadingTime) {
            map.put(this.loadingTimeKey, m376c(this.startTime));
        }
        return map;
    }

    /* renamed from: c */
    public final String m376c(long startTime) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.f160334a;
        String str = String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Float.valueOf((System.currentTimeMillis() - startTime) / 1000.0f)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    /* renamed from: d */
    public final void m377d(@NotNull AbstractC76863d<RandomAccessOneQuery.Data> state) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (state instanceof AbstractC76863d.Loading) {
            this.startTracking = true;
            return;
        }
        if (state instanceof AbstractC76863d.Success) {
            if (this.startTracking) {
                C74588t.m234663a(this.telemetry, new AbstractC74587s.Success(this.componentName, m374b(this, false, 1, null)));
                this.startTracking = false;
                return;
            }
            return;
        }
        if (this.startTracking) {
            C74588t.m234663a(this.telemetry, new AbstractC74587s.Error(this.componentName, ((AbstractC76863d.Error) state).getThrowable().toString(), m375a(false)));
            this.startTracking = false;
        }
    }
}

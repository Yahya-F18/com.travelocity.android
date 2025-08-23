package js2;

import com.expedia.flights.search.utils.DurationRecorder;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DurationRecorder.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0004\b\u0007\u0018\u0000 \u000b2\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\nJ\u0017\u0010\f\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010R \u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00040\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0012R \u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00040\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0012¨\u0006\u0015"}, m122960d2 = {"Ljs2/b;", "", "<init>", "()V", "", "timestamp", "", "tag", "", "e", "(JLjava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)J", "", "b", "(Ljava/lang/String;)Z", "", "Ljava/util/Map;", "tagToStartTimestamp", "tagToEndTimestamp", "sponsored-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: js2.b */
/* loaded from: classes2.dex */
public final class C37954b {

    /* renamed from: d */
    public static final int f146007d = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Map<String, Long> tagToStartTimestamp = new LinkedHashMap();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Map<String, Long> tagToEndTimestamp = new LinkedHashMap();

    /* renamed from: d */
    public static /* synthetic */ void m113764d(C37954b c37954b, long j14, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            j14 = System.currentTimeMillis();
        }
        if ((i14 & 2) != 0) {
            str = DurationRecorder.TAG_DEFAULT;
        }
        c37954b.m113768c(j14, str);
    }

    /* renamed from: f */
    public static /* synthetic */ void m113765f(C37954b c37954b, long j14, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            j14 = System.currentTimeMillis();
        }
        if ((i14 & 2) != 0) {
            str = DurationRecorder.TAG_DEFAULT;
        }
        c37954b.m113769e(j14, str);
    }

    /* renamed from: a */
    public final long m113766a(@NotNull String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Long l14 = this.tagToEndTimestamp.get(tag);
        Intrinsics.m123812g(l14);
        long jLongValue = l14.longValue();
        Long l15 = this.tagToStartTimestamp.get(tag);
        Intrinsics.m123812g(l15);
        return jLongValue - l15.longValue();
    }

    /* renamed from: b */
    public final boolean m113767b(@NotNull String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        return this.tagToStartTimestamp.containsKey(tag) && this.tagToEndTimestamp.containsKey(tag);
    }

    /* renamed from: c */
    public final void m113768c(long timestamp, @NotNull String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.tagToEndTimestamp.put(tag, Long.valueOf(timestamp));
    }

    /* renamed from: e */
    public final void m113769e(long timestamp, @NotNull String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.tagToStartTimestamp.put(tag, Long.valueOf(timestamp));
    }
}

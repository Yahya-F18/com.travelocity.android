package vx2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.salesforce.marketingcloud.sfmcsdk.components.http.NetworkManager;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SurveyEligibilityEvaluator.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0001\u0012B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0012\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0015R\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lvx2/f0;", "", "", "userTurnsThreshold", "", "sessionLengthThresholdMillis", "timeSinceLastSurveyThresholdMillis", "<init>", "(IJJ)V", "Lvx2/t;", "sessionTracker", "lastSurveyTimestamp", "currentTimestamp", "", "b", "(Lvx2/t;JJ)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lvx2/t;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(JJ)Z", "I", "J", "d", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: vx2.f0 */
/* loaded from: classes2.dex */
public final class C78512f0 {

    /* renamed from: a, reason: from kotlin metadata */
    public final int userTurnsThreshold;

    /* renamed from: b, reason: from kotlin metadata */
    public final long sessionLengthThresholdMillis;

    /* renamed from: c, reason: from kotlin metadata */
    public final long timeSinceLastSurveyThresholdMillis;

    public C78512f0(int i14, long j14, long j15) {
        this.userTurnsThreshold = i14;
        this.sessionLengthThresholdMillis = j14;
        this.timeSinceLastSurveyThresholdMillis = j15;
    }

    /* renamed from: a */
    public final boolean m246478a(long lastSurveyTimestamp, long currentTimestamp) {
        return currentTimestamp - lastSurveyTimestamp > this.timeSinceLastSurveyThresholdMillis;
    }

    /* renamed from: b */
    public final boolean m246479b(@NotNull InterfaceC78539t sessionTracker, long lastSurveyTimestamp, long currentTimestamp) {
        Intrinsics.checkNotNullParameter(sessionTracker, "sessionTracker");
        if (m246478a(lastSurveyTimestamp, currentTimestamp)) {
            return sessionTracker.getNumUserTurns() >= this.userTurnsThreshold || m246480c(sessionTracker);
        }
        return false;
    }

    /* renamed from: c */
    public final boolean m246480c(InterfaceC78539t sessionTracker) {
        Long lMo246465b = sessionTracker.mo246465b();
        return sessionTracker.getWasPrompted() && lMo246465b != null && lMo246465b.longValue() > this.sessionLengthThresholdMillis;
    }

    public /* synthetic */ C78512f0(int i14, long j14, long j15, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this((i15 & 1) != 0 ? 1 : i14, (i15 & 2) != 0 ? 5000L : j14, (i15 & 4) != 0 ? NetworkManager.MAX_SERVER_RETRY : j15);
    }
}

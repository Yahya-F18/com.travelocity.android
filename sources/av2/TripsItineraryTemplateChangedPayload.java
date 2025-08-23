package av2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsItineraryTemplateChangedPayload.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000e\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0010\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lav2/f;", "", "", "pollingInterval", "", "aiEnhancementDisabled", "<init>", "(Ljava/lang/Integer;Z)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/Integer;", "getPollingInterval", "()Ljava/lang/Integer;", "b", "Z", "()Z", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: av2.f, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class TripsItineraryTemplateChangedPayload {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final Integer pollingInterval;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean aiEnhancementDisabled;

    /* JADX WARN: Multi-variable type inference failed */
    public TripsItineraryTemplateChangedPayload() {
        this(null, false, 3, 0 == true ? 1 : 0);
    }

    /* renamed from: a, reason: from getter */
    public final boolean getAiEnhancementDisabled() {
        return this.aiEnhancementDisabled;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsItineraryTemplateChangedPayload)) {
            return false;
        }
        TripsItineraryTemplateChangedPayload tripsItineraryTemplateChangedPayload = (TripsItineraryTemplateChangedPayload) other;
        return Intrinsics.m123810e(this.pollingInterval, tripsItineraryTemplateChangedPayload.pollingInterval) && this.aiEnhancementDisabled == tripsItineraryTemplateChangedPayload.aiEnhancementDisabled;
    }

    public int hashCode() {
        Integer num = this.pollingInterval;
        return ((num == null ? 0 : num.hashCode()) * 31) + Boolean.hashCode(this.aiEnhancementDisabled);
    }

    @NotNull
    public String toString() {
        return "TripsItineraryTemplateChangedPayload(pollingInterval=" + this.pollingInterval + ", aiEnhancementDisabled=" + this.aiEnhancementDisabled + ")";
    }

    public TripsItineraryTemplateChangedPayload(Integer num, boolean z14) {
        this.pollingInterval = num;
        this.aiEnhancementDisabled = z14;
    }

    public /* synthetic */ TripsItineraryTemplateChangedPayload(Integer num, boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : num, (i14 & 2) != 0 ? false : z14);
    }
}

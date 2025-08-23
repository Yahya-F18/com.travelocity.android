package ur1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: CommunicationCenterAppContext.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0010\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lur1/e;", "", "", "isInternetAvailable", "shouldDisplayPushOptInReminder", "<init>", "(ZZ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "b", "()Z", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ur1.e, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class CommunicationCenterAppContext {

    /* renamed from: c */
    public static final int f309379c = 0;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean isInternetAvailable;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean shouldDisplayPushOptInReminder;

    public CommunicationCenterAppContext(boolean z14, boolean z15) {
        this.isInternetAvailable = z14;
        this.shouldDisplayPushOptInReminder = z15;
    }

    /* renamed from: a, reason: from getter */
    public final boolean getShouldDisplayPushOptInReminder() {
        return this.shouldDisplayPushOptInReminder;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getIsInternetAvailable() {
        return this.isInternetAvailable;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CommunicationCenterAppContext)) {
            return false;
        }
        CommunicationCenterAppContext communicationCenterAppContext = (CommunicationCenterAppContext) other;
        return this.isInternetAvailable == communicationCenterAppContext.isInternetAvailable && this.shouldDisplayPushOptInReminder == communicationCenterAppContext.shouldDisplayPushOptInReminder;
    }

    public int hashCode() {
        return (Boolean.hashCode(this.isInternetAvailable) * 31) + Boolean.hashCode(this.shouldDisplayPushOptInReminder);
    }

    @NotNull
    public String toString() {
        return "CommunicationCenterAppContext(isInternetAvailable=" + this.isInternetAvailable + ", shouldDisplayPushOptInReminder=" + this.shouldDisplayPushOptInReminder + ")";
    }
}

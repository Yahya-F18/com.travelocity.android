package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ActivityUpdateInput.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0014\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Lmd0/k5;", "", "Lmd0/t2;", "newActivity", "oldActivity", "<init>", "(Lmd0/t2;Lmd0/t2;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/t2;", "()Lmd0/t2;", "b", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.k5, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class ActivityUpdateInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ActivityNaturalKeyInput newActivity;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final ActivityNaturalKeyInput oldActivity;

    public ActivityUpdateInput(@NotNull ActivityNaturalKeyInput newActivity, @NotNull ActivityNaturalKeyInput oldActivity) {
        Intrinsics.checkNotNullParameter(newActivity, "newActivity");
        Intrinsics.checkNotNullParameter(oldActivity, "oldActivity");
        this.newActivity = newActivity;
        this.oldActivity = oldActivity;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ActivityNaturalKeyInput getNewActivity() {
        return this.newActivity;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final ActivityNaturalKeyInput getOldActivity() {
        return this.oldActivity;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActivityUpdateInput)) {
            return false;
        }
        ActivityUpdateInput activityUpdateInput = (ActivityUpdateInput) other;
        return Intrinsics.m123810e(this.newActivity, activityUpdateInput.newActivity) && Intrinsics.m123810e(this.oldActivity, activityUpdateInput.oldActivity);
    }

    public int hashCode() {
        return (this.newActivity.hashCode() * 31) + this.oldActivity.hashCode();
    }

    @NotNull
    public String toString() {
        return "ActivityUpdateInput(newActivity=" + this.newActivity + ", oldActivity=" + this.oldActivity + ")";
    }
}

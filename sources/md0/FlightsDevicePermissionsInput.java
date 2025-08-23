package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsDevicePermissionsInput.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lmd0/e31;", "", "", "Lmd0/tf2;", "pushNotificationsEnabled", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.e31, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class FlightsDevicePermissionsInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<tf2> pushNotificationsEnabled;

    /* JADX WARN: Multi-variable type inference failed */
    public FlightsDevicePermissionsInput(@NotNull List<? extends tf2> pushNotificationsEnabled) {
        Intrinsics.checkNotNullParameter(pushNotificationsEnabled, "pushNotificationsEnabled");
        this.pushNotificationsEnabled = pushNotificationsEnabled;
    }

    @NotNull
    /* renamed from: a */
    public final List<tf2> m149212a() {
        return this.pushNotificationsEnabled;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof FlightsDevicePermissionsInput) && Intrinsics.m123810e(this.pushNotificationsEnabled, ((FlightsDevicePermissionsInput) other).pushNotificationsEnabled);
    }

    public int hashCode() {
        return this.pushNotificationsEnabled.hashCode();
    }

    @NotNull
    public String toString() {
        return "FlightsDevicePermissionsInput(pushNotificationsEnabled=" + this.pushNotificationsEnabled + ")";
    }
}

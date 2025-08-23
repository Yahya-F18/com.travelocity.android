package jm1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CheckoutSignal.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Ljm1/t;", "", "", "targetModule", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jm1.t, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class CheckoutReloadModuleSignalPayload {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String targetModule;

    public CheckoutReloadModuleSignalPayload(@NotNull String targetModule) {
        Intrinsics.checkNotNullParameter(targetModule, "targetModule");
        this.targetModule = targetModule;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getTargetModule() {
        return this.targetModule;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof CheckoutReloadModuleSignalPayload) && Intrinsics.m123810e(this.targetModule, ((CheckoutReloadModuleSignalPayload) other).targetModule);
    }

    public int hashCode() {
        return this.targetModule.hashCode();
    }

    @NotNull
    public String toString() {
        return "CheckoutReloadModuleSignalPayload(targetModule=" + this.targetModule + ")";
    }
}

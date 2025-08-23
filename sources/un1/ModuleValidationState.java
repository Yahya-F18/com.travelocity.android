package un1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ClientSideValidationBannerHandling.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0081\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\t¨\u0006\u0014"}, m122960d2 = {"Lun1/d;", "", "", "errorCount", "", "moduleName", "<init>", "(ILjava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "b", "Ljava/lang/String;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: un1.d, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class ModuleValidationState {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int errorCount;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String moduleName;

    public ModuleValidationState(int i14, @NotNull String moduleName) {
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        this.errorCount = i14;
        this.moduleName = moduleName;
    }

    /* renamed from: a, reason: from getter */
    public final int getErrorCount() {
        return this.errorCount;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getModuleName() {
        return this.moduleName;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ModuleValidationState)) {
            return false;
        }
        ModuleValidationState moduleValidationState = (ModuleValidationState) other;
        return this.errorCount == moduleValidationState.errorCount && Intrinsics.m123810e(this.moduleName, moduleValidationState.moduleName);
    }

    public int hashCode() {
        return (Integer.hashCode(this.errorCount) * 31) + this.moduleName.hashCode();
    }

    @NotNull
    public String toString() {
        return "ModuleValidationState(errorCount=" + this.errorCount + ", moduleName=" + this.moduleName + ")";
    }
}

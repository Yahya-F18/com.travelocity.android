package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SmartFormDataInput.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lmd0/zf3;", "", "", "timestamp", "Lmd0/nh3;", "userInput", "<init>", "(Ljava/lang/String;Lmd0/nh3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lmd0/nh3;", "()Lmd0/nh3;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.zf3, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class SmartFormDataInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String timestamp;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final SmartFormUserInput userInput;

    public SmartFormDataInput(@NotNull String timestamp, @NotNull SmartFormUserInput userInput) {
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
        Intrinsics.checkNotNullParameter(userInput, "userInput");
        this.timestamp = timestamp;
        this.userInput = userInput;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getTimestamp() {
        return this.timestamp;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final SmartFormUserInput getUserInput() {
        return this.userInput;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SmartFormDataInput)) {
            return false;
        }
        SmartFormDataInput smartFormDataInput = (SmartFormDataInput) other;
        return Intrinsics.m123810e(this.timestamp, smartFormDataInput.timestamp) && Intrinsics.m123810e(this.userInput, smartFormDataInput.userInput);
    }

    public int hashCode() {
        return (this.timestamp.hashCode() * 31) + this.userInput.hashCode();
    }

    @NotNull
    public String toString() {
        return "SmartFormDataInput(timestamp=" + this.timestamp + ", userInput=" + this.userInput + ")";
    }
}

package ma2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PostPurchaseSignals.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lma2/r;", "Lma2/u;", "", "moduleName", "Lma2/s;", "payload", "<init>", "(Ljava/lang/String;Lma2/s;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "getModuleName", "d", "Lma2/s;", "b", "()Lma2/s;", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ma2.r, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class PostPurchaseScrollUISignal extends AbstractC46536u {

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String moduleName;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final PostPurchaseScrollUISignalData payload;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PostPurchaseScrollUISignal(@NotNull String moduleName, @NotNull PostPurchaseScrollUISignalData payload) {
        super(moduleName, payload, null);
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        Intrinsics.checkNotNullParameter(payload, "payload");
        this.moduleName = moduleName;
        this.payload = payload;
    }

    @Override // vj0.InterfaceC77834c
    @NotNull
    /* renamed from: b, reason: from getter */
    public PostPurchaseScrollUISignalData getPayload() {
        return this.payload;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PostPurchaseScrollUISignal)) {
            return false;
        }
        PostPurchaseScrollUISignal postPurchaseScrollUISignal = (PostPurchaseScrollUISignal) other;
        return Intrinsics.m123810e(this.moduleName, postPurchaseScrollUISignal.moduleName) && Intrinsics.m123810e(this.payload, postPurchaseScrollUISignal.payload);
    }

    public int hashCode() {
        return (this.moduleName.hashCode() * 31) + this.payload.hashCode();
    }

    @NotNull
    public String toString() {
        return "PostPurchaseScrollUISignal(moduleName=" + this.moduleName + ", payload=" + this.payload + ")";
    }
}

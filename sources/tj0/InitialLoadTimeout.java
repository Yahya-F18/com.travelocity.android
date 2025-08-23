package tj0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: RumEvents.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0007¨\u0006\u0013"}, m122960d2 = {"Ltj0/p;", "Ltj0/o;", "", "viewId", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "metrics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tj0.p, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class InitialLoadTimeout extends AbstractC72660o {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String viewId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InitialLoadTimeout(@NotNull String viewId) {
        super(viewId, null, 2, null);
        Intrinsics.checkNotNullParameter(viewId, "viewId");
        this.viewId = viewId;
    }

    @Override // tj0.AbstractC72660o, tj0.InterfaceC72669x
    @NotNull
    /* renamed from: a, reason: from getter */
    public String getViewId() {
        return this.viewId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof InitialLoadTimeout) && Intrinsics.m123810e(this.viewId, ((InitialLoadTimeout) other).viewId);
    }

    public int hashCode() {
        return this.viewId.hashCode();
    }

    @NotNull
    public String toString() {
        return "InitialLoadTimeout(viewId=" + this.viewId + ")";
    }
}

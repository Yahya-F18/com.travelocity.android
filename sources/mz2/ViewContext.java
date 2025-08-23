package mz2;

import bk0.ViewMetadata;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pj0.InterfaceC60320a;

/* compiled from: AnalyticsProviderImpl.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0011\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010¨\u0006\u0012"}, m122960d2 = {"Lmz2/a;", "Lpj0/a;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lbk0/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lbk0/d;", "()Lbk0/d;", "viewMetadata", "shared-ui-core_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mz2.a, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class ViewContext implements InterfaceC60320a {

    /* renamed from: b */
    public static final int f214107b = ViewMetadata.f35027d;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ViewMetadata viewMetadata;

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ViewMetadata getViewMetadata() {
        return this.viewMetadata;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ViewContext) && Intrinsics.m123810e(this.viewMetadata, ((ViewContext) other).viewMetadata);
    }

    public int hashCode() {
        return this.viewMetadata.hashCode();
    }

    @NotNull
    public String toString() {
        return "ViewContext(viewMetadata=" + this.viewMetadata + ")";
    }
}

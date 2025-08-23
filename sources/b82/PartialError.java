package b82;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.UiBanner;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PartialErrorProvider.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J&\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lb82/i0;", "", "Lke/h3;", "uiBanner", "", "showDefaultError", "<init>", "(Lke/h3;Z)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lke/h3;Z)Lb82/i0;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lke/h3;", "d", "()Lke/h3;", "b", "Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Z", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: b82.i0, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class PartialError {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final UiBanner uiBanner;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean showDefaultError;

    /* JADX WARN: Multi-variable type inference failed */
    public PartialError() {
        this(null, false, 3, 0 == true ? 1 : 0);
    }

    /* renamed from: b */
    public static /* synthetic */ PartialError m27379b(PartialError partialError, UiBanner uiBanner, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            uiBanner = partialError.uiBanner;
        }
        if ((i14 & 2) != 0) {
            z14 = partialError.showDefaultError;
        }
        return partialError.m27380a(uiBanner, z14);
    }

    @NotNull
    /* renamed from: a */
    public final PartialError m27380a(UiBanner uiBanner, boolean showDefaultError) {
        return new PartialError(uiBanner, showDefaultError);
    }

    /* renamed from: c, reason: from getter */
    public final boolean getShowDefaultError() {
        return this.showDefaultError;
    }

    /* renamed from: d, reason: from getter */
    public final UiBanner getUiBanner() {
        return this.uiBanner;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PartialError)) {
            return false;
        }
        PartialError partialError = (PartialError) other;
        return Intrinsics.m123810e(this.uiBanner, partialError.uiBanner) && this.showDefaultError == partialError.showDefaultError;
    }

    public int hashCode() {
        UiBanner uiBanner = this.uiBanner;
        return ((uiBanner == null ? 0 : uiBanner.hashCode()) * 31) + Boolean.hashCode(this.showDefaultError);
    }

    @NotNull
    public String toString() {
        return "PartialError(uiBanner=" + this.uiBanner + ", showDefaultError=" + this.showDefaultError + ")";
    }

    public PartialError(UiBanner uiBanner, boolean z14) {
        this.uiBanner = uiBanner;
        this.showDefaultError = z14;
    }

    public /* synthetic */ PartialError(UiBanner uiBanner, boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : uiBanner, (i14 & 2) != 0 ? false : z14);
    }
}

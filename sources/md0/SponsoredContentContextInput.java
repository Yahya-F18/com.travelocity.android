package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: SponsoredContentContextInput.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0005¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u0016\u0010\fR\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u001f\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0018\u001a\u0004\b\u001a\u0010\u0019¨\u0006\u001b"}, m122960d2 = {"Lmd0/sl3;", "", "", "pageName", "sponsoredContentId", "Lma/w0;", "Lmd0/fm3;", "targeting", "variant", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lma/w0;Lma/w0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lma/w0;", "()Lma/w0;", "d", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.sl3, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class SponsoredContentContextInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String pageName;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String sponsoredContentId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<SponsoredContentTargetingInput> targeting;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> variant;

    public SponsoredContentContextInput(@NotNull String pageName, @NotNull String sponsoredContentId, @NotNull AbstractC46506w0<SponsoredContentTargetingInput> targeting, @NotNull AbstractC46506w0<String> variant) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(sponsoredContentId, "sponsoredContentId");
        Intrinsics.checkNotNullParameter(targeting, "targeting");
        Intrinsics.checkNotNullParameter(variant, "variant");
        this.pageName = pageName;
        this.sponsoredContentId = sponsoredContentId;
        this.targeting = targeting;
        this.variant = variant;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getPageName() {
        return this.pageName;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getSponsoredContentId() {
        return this.sponsoredContentId;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<SponsoredContentTargetingInput> m158067c() {
        return this.targeting;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<String> m158068d() {
        return this.variant;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SponsoredContentContextInput)) {
            return false;
        }
        SponsoredContentContextInput sponsoredContentContextInput = (SponsoredContentContextInput) other;
        return Intrinsics.m123810e(this.pageName, sponsoredContentContextInput.pageName) && Intrinsics.m123810e(this.sponsoredContentId, sponsoredContentContextInput.sponsoredContentId) && Intrinsics.m123810e(this.targeting, sponsoredContentContextInput.targeting) && Intrinsics.m123810e(this.variant, sponsoredContentContextInput.variant);
    }

    public int hashCode() {
        return (((((this.pageName.hashCode() * 31) + this.sponsoredContentId.hashCode()) * 31) + this.targeting.hashCode()) * 31) + this.variant.hashCode();
    }

    @NotNull
    public String toString() {
        return "SponsoredContentContextInput(pageName=" + this.pageName + ", sponsoredContentId=" + this.sponsoredContentId + ", targeting=" + this.targeting + ", variant=" + this.variant + ")";
    }

    public /* synthetic */ SponsoredContentContextInput(String str, String str2, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 8) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02);
    }
}

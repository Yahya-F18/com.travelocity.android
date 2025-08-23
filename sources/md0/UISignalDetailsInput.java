package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: UISignalDetailsInput.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u001f\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000fR\u0017\u0010\u0013\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0004R\u001f\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\f8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u000e\u001a\u0004\b\u0014\u0010\u000f¨\u0006\u0016"}, m122960d2 = {"Lmd0/cr4;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lma/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "description", "b", "Ljava/lang/String;", "reasonUrn", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, OTUXParamsKeys.OT_UX_SUMMARY, "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.cr4, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class UISignalDetailsInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> description;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String reasonUrn;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> summary;

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<String> m148478a() {
        return this.description;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getReasonUrn() {
        return this.reasonUrn;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<String> m148480c() {
        return this.summary;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UISignalDetailsInput)) {
            return false;
        }
        UISignalDetailsInput uISignalDetailsInput = (UISignalDetailsInput) other;
        return Intrinsics.m123810e(this.description, uISignalDetailsInput.description) && Intrinsics.m123810e(this.reasonUrn, uISignalDetailsInput.reasonUrn) && Intrinsics.m123810e(this.summary, uISignalDetailsInput.summary);
    }

    public int hashCode() {
        return (((this.description.hashCode() * 31) + this.reasonUrn.hashCode()) * 31) + this.summary.hashCode();
    }

    @NotNull
    public String toString() {
        return "UISignalDetailsInput(description=" + this.description + ", reasonUrn=" + this.reasonUrn + ", summary=" + this.summary + ")";
    }
}

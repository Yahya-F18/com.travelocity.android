package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: UISignalAdditionalDetailsInput.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u001f\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\f8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010R\u001f\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\f8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u000f\u001a\u0004\b\u0012\u0010\u0010R\u0017\u0010\u0016\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0004¨\u0006\u0017"}, m122960d2 = {"Lmd0/br4;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lma/w0;", "Lmd0/dr4;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "linkSignalAdditionalDetail", "b", "stringSignalAdditionalDetail", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "urn", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.br4, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class UISignalAdditionalDetailsInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<UISignalLinkDetailsInput> linkSignalAdditionalDetail;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> stringSignalAdditionalDetail;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String urn;

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<UISignalLinkDetailsInput> m147957a() {
        return this.linkSignalAdditionalDetail;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<String> m147958b() {
        return this.stringSignalAdditionalDetail;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getUrn() {
        return this.urn;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UISignalAdditionalDetailsInput)) {
            return false;
        }
        UISignalAdditionalDetailsInput uISignalAdditionalDetailsInput = (UISignalAdditionalDetailsInput) other;
        return Intrinsics.m123810e(this.linkSignalAdditionalDetail, uISignalAdditionalDetailsInput.linkSignalAdditionalDetail) && Intrinsics.m123810e(this.stringSignalAdditionalDetail, uISignalAdditionalDetailsInput.stringSignalAdditionalDetail) && Intrinsics.m123810e(this.urn, uISignalAdditionalDetailsInput.urn);
    }

    public int hashCode() {
        return (((this.linkSignalAdditionalDetail.hashCode() * 31) + this.stringSignalAdditionalDetail.hashCode()) * 31) + this.urn.hashCode();
    }

    @NotNull
    public String toString() {
        return "UISignalAdditionalDetailsInput(linkSignalAdditionalDetail=" + this.linkSignalAdditionalDetail + ", stringSignalAdditionalDetail=" + this.stringSignalAdditionalDetail + ", urn=" + this.urn + ")";
    }
}

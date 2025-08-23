package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: UISignalSummaryInput.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001BK\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0016\b\u0002\u0010\b\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00060\u0002\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\rR%\u0010\b\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00060\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u001a\u0010\u0017R\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001b\u0010\u0017¨\u0006\u001c"}, m122960d2 = {"Lmd0/jr4;", "", "Lma/w0;", "", "description", "reasonUrn", "", "Lmd0/br4;", "signalAdditionalDetails", OTUXParamsKeys.OT_UX_SUMMARY, "<init>", "(Lma/w0;Ljava/lang/String;Lma/w0;Lma/w0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.jr4, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class UISignalSummaryInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> description;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String reasonUrn;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<UISignalAdditionalDetailsInput>> signalAdditionalDetails;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> summary;

    /* JADX WARN: Multi-variable type inference failed */
    public UISignalSummaryInput(@NotNull AbstractC46506w0<String> description, @NotNull String reasonUrn, @NotNull AbstractC46506w0<? extends List<UISignalAdditionalDetailsInput>> signalAdditionalDetails, @NotNull AbstractC46506w0<String> summary) {
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(reasonUrn, "reasonUrn");
        Intrinsics.checkNotNullParameter(signalAdditionalDetails, "signalAdditionalDetails");
        Intrinsics.checkNotNullParameter(summary, "summary");
        this.description = description;
        this.reasonUrn = reasonUrn;
        this.signalAdditionalDetails = signalAdditionalDetails;
        this.summary = summary;
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<String> m152301a() {
        return this.description;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getReasonUrn() {
        return this.reasonUrn;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<List<UISignalAdditionalDetailsInput>> m152303c() {
        return this.signalAdditionalDetails;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<String> m152304d() {
        return this.summary;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UISignalSummaryInput)) {
            return false;
        }
        UISignalSummaryInput uISignalSummaryInput = (UISignalSummaryInput) other;
        return Intrinsics.m123810e(this.description, uISignalSummaryInput.description) && Intrinsics.m123810e(this.reasonUrn, uISignalSummaryInput.reasonUrn) && Intrinsics.m123810e(this.signalAdditionalDetails, uISignalSummaryInput.signalAdditionalDetails) && Intrinsics.m123810e(this.summary, uISignalSummaryInput.summary);
    }

    public int hashCode() {
        return (((((this.description.hashCode() * 31) + this.reasonUrn.hashCode()) * 31) + this.signalAdditionalDetails.hashCode()) * 31) + this.summary.hashCode();
    }

    @NotNull
    public String toString() {
        return "UISignalSummaryInput(description=" + this.description + ", reasonUrn=" + this.reasonUrn + ", signalAdditionalDetails=" + this.signalAdditionalDetails + ", summary=" + this.summary + ")";
    }

    public /* synthetic */ UISignalSummaryInput(AbstractC46506w0 abstractC46506w0, String str, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, str, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02, (i14 & 8) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w03);
    }
}

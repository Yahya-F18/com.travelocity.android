package q22;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AncillaryCardData.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0081\b\u0018\u00002\u00020\u0001B'\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001c\u001a\u0004\b\u0015\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lq22/j;", "", "", "Lq22/i;", "sections", "Lq22/l;", "expandToggle", "Lq22/a;", "ancillaryAction", "<init>", "(Ljava/util/List;Lq22/l;Lq22/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/List;", "b", "Lq22/l;", "()Lq22/l;", "Lq22/a;", "()Lq22/a;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: q22.j, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class AncillaryCardSectionSectionData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<AncillaryCardSection> sections;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final ExpandToggle expandToggle;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final AncillaryAction ancillaryAction;

    public AncillaryCardSectionSectionData(@NotNull List<AncillaryCardSection> sections, @NotNull ExpandToggle expandToggle, AncillaryAction ancillaryAction) {
        Intrinsics.checkNotNullParameter(sections, "sections");
        Intrinsics.checkNotNullParameter(expandToggle, "expandToggle");
        this.sections = sections;
        this.expandToggle = expandToggle;
        this.ancillaryAction = ancillaryAction;
    }

    /* renamed from: a, reason: from getter */
    public final AncillaryAction getAncillaryAction() {
        return this.ancillaryAction;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final ExpandToggle getExpandToggle() {
        return this.expandToggle;
    }

    @NotNull
    /* renamed from: c */
    public final List<AncillaryCardSection> m193037c() {
        return this.sections;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AncillaryCardSectionSectionData)) {
            return false;
        }
        AncillaryCardSectionSectionData ancillaryCardSectionSectionData = (AncillaryCardSectionSectionData) other;
        return Intrinsics.m123810e(this.sections, ancillaryCardSectionSectionData.sections) && Intrinsics.m123810e(this.expandToggle, ancillaryCardSectionSectionData.expandToggle) && Intrinsics.m123810e(this.ancillaryAction, ancillaryCardSectionSectionData.ancillaryAction);
    }

    public int hashCode() {
        int iHashCode = ((this.sections.hashCode() * 31) + this.expandToggle.hashCode()) * 31;
        AncillaryAction ancillaryAction = this.ancillaryAction;
        return iHashCode + (ancillaryAction == null ? 0 : ancillaryAction.hashCode());
    }

    @NotNull
    public String toString() {
        return "AncillaryCardSectionSectionData(sections=" + this.sections + ", expandToggle=" + this.expandToggle + ", ancillaryAction=" + this.ancillaryAction + ")";
    }
}

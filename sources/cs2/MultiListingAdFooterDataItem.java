package cs2;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.sn3;
import md0.tn3;
import org.jetbrains.annotations.NotNull;

/* compiled from: MultiListingAdFooterData.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u0014\u0010\fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001b\u001a\u0004\b\u0017\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lcs2/b;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, Constants.HOTEL_FILTER_ACCESSIBILITY, "Lmd0/tn3;", TextElement.JSON_PROPERTY_WEIGHT, "Lmd0/sn3;", "theme", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lmd0/tn3;Lmd0/sn3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/tn3;", "d", "()Lmd0/tn3;", "Lmd0/sn3;", "()Lmd0/sn3;", "sponsored-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: cs2.b, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class MultiListingAdFooterDataItem {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String text;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String accessibility;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final tn3 weight;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final sn3 theme;

    public MultiListingAdFooterDataItem(@NotNull String text, @NotNull String accessibility, tn3 tn3Var, sn3 sn3Var) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(accessibility, "accessibility");
        this.text = text;
        this.accessibility = accessibility;
        this.weight = tn3Var;
        this.theme = sn3Var;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* renamed from: c, reason: from getter */
    public final sn3 getTheme() {
        return this.theme;
    }

    /* renamed from: d, reason: from getter */
    public final tn3 getWeight() {
        return this.weight;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MultiListingAdFooterDataItem)) {
            return false;
        }
        MultiListingAdFooterDataItem multiListingAdFooterDataItem = (MultiListingAdFooterDataItem) other;
        return Intrinsics.m123810e(this.text, multiListingAdFooterDataItem.text) && Intrinsics.m123810e(this.accessibility, multiListingAdFooterDataItem.accessibility) && this.weight == multiListingAdFooterDataItem.weight && this.theme == multiListingAdFooterDataItem.theme;
    }

    public int hashCode() {
        int iHashCode = ((this.text.hashCode() * 31) + this.accessibility.hashCode()) * 31;
        tn3 tn3Var = this.weight;
        int iHashCode2 = (iHashCode + (tn3Var == null ? 0 : tn3Var.hashCode())) * 31;
        sn3 sn3Var = this.theme;
        return iHashCode2 + (sn3Var != null ? sn3Var.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MultiListingAdFooterDataItem(text=" + this.text + ", accessibility=" + this.accessibility + ", weight=" + this.weight + ", theme=" + this.theme + ")";
    }
}

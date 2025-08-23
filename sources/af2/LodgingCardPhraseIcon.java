package af2;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LodgingPropertyListingSummarySectionsData.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0013\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Laf2/j;", "", "", "accesibility", "", "rating", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "<init>", "(Ljava/lang/String;DLcom/bex/graphqlmodels/egds/fragment/Icon;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getAccesibility", "b", "D", "()D", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "()Lcom/bex/graphqlmodels/egds/fragment/Icon;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: af2.j, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class LodgingCardPhraseIcon {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String accesibility;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final double rating;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final Icon icon;

    public LodgingCardPhraseIcon(String str, double d14, @NotNull Icon icon) {
        Intrinsics.checkNotNullParameter(icon, "icon");
        this.accesibility = str;
        this.rating = d14;
        this.icon = icon;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final Icon getIcon() {
        return this.icon;
    }

    /* renamed from: b, reason: from getter */
    public final double getRating() {
        return this.rating;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LodgingCardPhraseIcon)) {
            return false;
        }
        LodgingCardPhraseIcon lodgingCardPhraseIcon = (LodgingCardPhraseIcon) other;
        return Intrinsics.m123810e(this.accesibility, lodgingCardPhraseIcon.accesibility) && Double.compare(this.rating, lodgingCardPhraseIcon.rating) == 0 && Intrinsics.m123810e(this.icon, lodgingCardPhraseIcon.icon);
    }

    public int hashCode() {
        String str = this.accesibility;
        return ((((str == null ? 0 : str.hashCode()) * 31) + Double.hashCode(this.rating)) * 31) + this.icon.hashCode();
    }

    @NotNull
    public String toString() {
        return "LodgingCardPhraseIcon(accesibility=" + this.accesibility + ", rating=" + this.rating + ", icon=" + this.icon + ")";
    }

    public /* synthetic */ LodgingCardPhraseIcon(String str, double d14, Icon icon, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, d14, icon);
    }
}

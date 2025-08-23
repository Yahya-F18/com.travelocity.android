package a52;

import androidx.compose.p019ui.Modifier;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import rr1.AbstractC65899b;

/* compiled from: FlightsGraphicPlacardModel.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0019\b\u0087\b\u0018\u00002\u00020\u0001B[\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0017\u001a\u00020\t2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0012R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001a\u001a\u0004\b\u001c\u0010\u0012R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u0019\u0010\u001fR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001c\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b%\u0010'\u001a\u0004\b\u001d\u0010(R%\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b#\u0010+¨\u0006,"}, m122960d2 = {"La52/r;", "", "", "heading", GrowthMobileProviderImpl.MESSAGE, "Lrr1/b;", "graphic", "Landroidx/compose/ui/Modifier;", "modifier", "", "showBorder", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "iconData", "Lkotlin/Pair;", "moreInfoClickedEvent", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lrr1/b;Landroidx/compose/ui/Modifier;ZLcom/bex/graphqlmodels/egds/fragment/Icon;Lkotlin/Pair;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "d", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lrr1/b;", "()Lrr1/b;", "Landroidx/compose/ui/Modifier;", "getModifier", "()Landroidx/compose/ui/Modifier;", "e", "Z", PhoneLaunchActivity.TAG, "()Z", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "()Lcom/bex/graphqlmodels/egds/fragment/Icon;", "g", "Lkotlin/Pair;", "()Lkotlin/Pair;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: a52.r, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class GraphicPlacard {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String heading;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String message;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final AbstractC65899b graphic;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final Modifier modifier;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final boolean showBorder;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final Icon iconData;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final Pair<String, String> moreInfoClickedEvent;

    public GraphicPlacard(String str, @NotNull String message, AbstractC65899b abstractC65899b, @NotNull Modifier modifier, boolean z14, Icon icon, Pair<String, String> pair) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        this.heading = str;
        this.message = message;
        this.graphic = abstractC65899b;
        this.modifier = modifier;
        this.showBorder = z14;
        this.iconData = icon;
        this.moreInfoClickedEvent = pair;
    }

    /* renamed from: a, reason: from getter */
    public final AbstractC65899b getGraphic() {
        return this.graphic;
    }

    /* renamed from: b, reason: from getter */
    public final String getHeading() {
        return this.heading;
    }

    /* renamed from: c, reason: from getter */
    public final Icon getIconData() {
        return this.iconData;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* renamed from: e */
    public final Pair<String, String> m775e() {
        return this.moreInfoClickedEvent;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GraphicPlacard)) {
            return false;
        }
        GraphicPlacard graphicPlacard = (GraphicPlacard) other;
        return Intrinsics.m123810e(this.heading, graphicPlacard.heading) && Intrinsics.m123810e(this.message, graphicPlacard.message) && Intrinsics.m123810e(this.graphic, graphicPlacard.graphic) && Intrinsics.m123810e(this.modifier, graphicPlacard.modifier) && this.showBorder == graphicPlacard.showBorder && Intrinsics.m123810e(this.iconData, graphicPlacard.iconData) && Intrinsics.m123810e(this.moreInfoClickedEvent, graphicPlacard.moreInfoClickedEvent);
    }

    /* renamed from: f, reason: from getter */
    public final boolean getShowBorder() {
        return this.showBorder;
    }

    public int hashCode() {
        String str = this.heading;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.message.hashCode()) * 31;
        AbstractC65899b abstractC65899b = this.graphic;
        int iHashCode2 = (((((iHashCode + (abstractC65899b == null ? 0 : abstractC65899b.hashCode())) * 31) + this.modifier.hashCode()) * 31) + Boolean.hashCode(this.showBorder)) * 31;
        Icon icon = this.iconData;
        int iHashCode3 = (iHashCode2 + (icon == null ? 0 : icon.hashCode())) * 31;
        Pair<String, String> pair = this.moreInfoClickedEvent;
        return iHashCode3 + (pair != null ? pair.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "GraphicPlacard(heading=" + this.heading + ", message=" + this.message + ", graphic=" + this.graphic + ", modifier=" + this.modifier + ", showBorder=" + this.showBorder + ", iconData=" + this.iconData + ", moreInfoClickedEvent=" + this.moreInfoClickedEvent + ")";
    }

    public /* synthetic */ GraphicPlacard(String str, String str2, AbstractC65899b abstractC65899b, Modifier modifier, boolean z14, Icon icon, Pair pair, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, abstractC65899b, (i14 & 8) != 0 ? Modifier.INSTANCE : modifier, (i14 & 16) != 0 ? false : z14, (i14 & 32) != 0 ? null : icon, (i14 & 64) != 0 ? null : pair);
    }
}

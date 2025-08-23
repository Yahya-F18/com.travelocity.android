package l22;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightAncillaryPage.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ6\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0016\u001a\u0004\b\u0017\u0010\u000eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Ll22/s;", "", "", "headerTitle", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "Lkotlin/Function0;", "", "onCloseButtonClick", "<init>", "(Ljava/lang/String;Lcom/bex/graphqlmodels/egds/fragment/Icon;Lkotlin/jvm/functions/Function0;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Lcom/bex/graphqlmodels/egds/fragment/Icon;Lkotlin/jvm/functions/Function0;)Ll22/s;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "b", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lcom/bex/graphqlmodels/egds/fragment/Icon;", "Lkotlin/jvm/functions/Function0;", "d", "()Lkotlin/jvm/functions/Function0;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: l22.s, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class FlightAncillaryToolbarData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String headerTitle;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final Icon icon;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function0<Unit> onCloseButtonClick;

    public FlightAncillaryToolbarData(@NotNull String headerTitle, Icon icon, @NotNull Function0<Unit> onCloseButtonClick) {
        Intrinsics.checkNotNullParameter(headerTitle, "headerTitle");
        Intrinsics.checkNotNullParameter(onCloseButtonClick, "onCloseButtonClick");
        this.headerTitle = headerTitle;
        this.icon = icon;
        this.onCloseButtonClick = onCloseButtonClick;
    }

    @NotNull
    /* renamed from: a */
    public final FlightAncillaryToolbarData m135021a(@NotNull String headerTitle, Icon icon, @NotNull Function0<Unit> onCloseButtonClick) {
        Intrinsics.checkNotNullParameter(headerTitle, "headerTitle");
        Intrinsics.checkNotNullParameter(onCloseButtonClick, "onCloseButtonClick");
        return new FlightAncillaryToolbarData(headerTitle, icon, onCloseButtonClick);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getHeaderTitle() {
        return this.headerTitle;
    }

    /* renamed from: c, reason: from getter */
    public final Icon getIcon() {
        return this.icon;
    }

    @NotNull
    /* renamed from: d */
    public final Function0<Unit> m135024d() {
        return this.onCloseButtonClick;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightAncillaryToolbarData)) {
            return false;
        }
        FlightAncillaryToolbarData flightAncillaryToolbarData = (FlightAncillaryToolbarData) other;
        return Intrinsics.m123810e(this.headerTitle, flightAncillaryToolbarData.headerTitle) && Intrinsics.m123810e(this.icon, flightAncillaryToolbarData.icon) && Intrinsics.m123810e(this.onCloseButtonClick, flightAncillaryToolbarData.onCloseButtonClick);
    }

    public int hashCode() {
        int iHashCode = this.headerTitle.hashCode() * 31;
        Icon icon = this.icon;
        return ((iHashCode + (icon == null ? 0 : icon.hashCode())) * 31) + this.onCloseButtonClick.hashCode();
    }

    @NotNull
    public String toString() {
        return "FlightAncillaryToolbarData(headerTitle=" + this.headerTitle + ", icon=" + this.icon + ", onCloseButtonClick=" + this.onCloseButtonClick + ")";
    }

    public /* synthetic */ FlightAncillaryToolbarData(String str, Icon icon, Function0 function0, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i14 & 2) != 0 ? null : icon, function0);
    }
}

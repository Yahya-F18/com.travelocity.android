package l62;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import ge.EgdsTextWrapper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.ww0;
import org.jetbrains.annotations.NotNull;

/* compiled from: OneClickFareUpgradeLoadingDataHelper.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0081\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001b\u001a\u0004\b\u0017\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Ll62/f1;", "", "Lge/sa;", "egdsTextWrapper", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "Lmd0/ww0;", "fareNameAvailable", "<init>", "(Lge/sa;Lcom/bex/graphqlmodels/egds/fragment/Icon;Lmd0/ww0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lge/sa;", "()Lge/sa;", "b", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lcom/bex/graphqlmodels/egds/fragment/Icon;", "Lmd0/ww0;", "()Lmd0/ww0;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: l62.f1, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class OneClickFareUpgradeTitle {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final EgdsTextWrapper egdsTextWrapper;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final Icon icon;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final ww0 fareNameAvailable;

    public OneClickFareUpgradeTitle(EgdsTextWrapper egdsTextWrapper, Icon icon, ww0 ww0Var) {
        this.egdsTextWrapper = egdsTextWrapper;
        this.icon = icon;
        this.fareNameAvailable = ww0Var;
    }

    /* renamed from: a, reason: from getter */
    public final EgdsTextWrapper getEgdsTextWrapper() {
        return this.egdsTextWrapper;
    }

    /* renamed from: b, reason: from getter */
    public final ww0 getFareNameAvailable() {
        return this.fareNameAvailable;
    }

    /* renamed from: c, reason: from getter */
    public final Icon getIcon() {
        return this.icon;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OneClickFareUpgradeTitle)) {
            return false;
        }
        OneClickFareUpgradeTitle oneClickFareUpgradeTitle = (OneClickFareUpgradeTitle) other;
        return Intrinsics.m123810e(this.egdsTextWrapper, oneClickFareUpgradeTitle.egdsTextWrapper) && Intrinsics.m123810e(this.icon, oneClickFareUpgradeTitle.icon) && this.fareNameAvailable == oneClickFareUpgradeTitle.fareNameAvailable;
    }

    public int hashCode() {
        EgdsTextWrapper egdsTextWrapper = this.egdsTextWrapper;
        int iHashCode = (egdsTextWrapper == null ? 0 : egdsTextWrapper.hashCode()) * 31;
        Icon icon = this.icon;
        int iHashCode2 = (iHashCode + (icon == null ? 0 : icon.hashCode())) * 31;
        ww0 ww0Var = this.fareNameAvailable;
        return iHashCode2 + (ww0Var != null ? ww0Var.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "OneClickFareUpgradeTitle(egdsTextWrapper=" + this.egdsTextWrapper + ", icon=" + this.icon + ", fareNameAvailable=" + this.fareNameAvailable + ")";
    }
}

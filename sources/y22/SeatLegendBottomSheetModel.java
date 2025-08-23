package y22;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.DialogElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsActionButtonFragment;

/* compiled from: LegendData.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0012\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\fR#\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u001a\u001a\u0004\b\u0014\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Ly22/r;", "", "", "sheetTitle", "", "Ly22/s;", "legendVariantList", "Llq/q1$b;", DialogElement.JSON_PROPERTY_CLOSE_ACTION, "<init>", "(Ljava/lang/String;Ljava/util/List;Llq/q1$b;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Ljava/util/List;", "()Ljava/util/List;", "Llq/q1$b;", "()Llq/q1$b;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: y22.r, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class SeatLegendBottomSheetModel {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String sheetTitle;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<List<SeatLegendVariant>> legendVariantList;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final FlightsActionButtonFragment.ClientAction closeAction;

    /* JADX WARN: Multi-variable type inference failed */
    public SeatLegendBottomSheetModel(String str, @NotNull List<? extends List<SeatLegendVariant>> legendVariantList, FlightsActionButtonFragment.ClientAction clientAction) {
        Intrinsics.checkNotNullParameter(legendVariantList, "legendVariantList");
        this.sheetTitle = str;
        this.legendVariantList = legendVariantList;
        this.closeAction = clientAction;
    }

    /* renamed from: a, reason: from getter */
    public final FlightsActionButtonFragment.ClientAction getCloseAction() {
        return this.closeAction;
    }

    @NotNull
    /* renamed from: b */
    public final List<List<SeatLegendVariant>> m266759b() {
        return this.legendVariantList;
    }

    /* renamed from: c, reason: from getter */
    public final String getSheetTitle() {
        return this.sheetTitle;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SeatLegendBottomSheetModel)) {
            return false;
        }
        SeatLegendBottomSheetModel seatLegendBottomSheetModel = (SeatLegendBottomSheetModel) other;
        return Intrinsics.m123810e(this.sheetTitle, seatLegendBottomSheetModel.sheetTitle) && Intrinsics.m123810e(this.legendVariantList, seatLegendBottomSheetModel.legendVariantList) && Intrinsics.m123810e(this.closeAction, seatLegendBottomSheetModel.closeAction);
    }

    public int hashCode() {
        String str = this.sheetTitle;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.legendVariantList.hashCode()) * 31;
        FlightsActionButtonFragment.ClientAction clientAction = this.closeAction;
        return iHashCode + (clientAction != null ? clientAction.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SeatLegendBottomSheetModel(sheetTitle=" + this.sheetTitle + ", legendVariantList=" + this.legendVariantList + ", closeAction=" + this.closeAction + ")";
    }
}

package eb2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: OpenDialogAction.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001b\u001a\u0004\b\u001f\u0010\u001dR\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u000e¨\u0006#"}, m122960d2 = {"Leb2/k0;", "", "Leb2/x;", "buttonLayout", "", "Leb2/a0;", OTUXParamsKeys.OT_UX_BUTTONS, "Leb2/d0;", "content", "", "heading", "<init>", "(Leb2/x;Ljava/util/List;Ljava/util/List;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Leb2/x;", "getButtonLayout", "()Leb2/x;", "b", "Ljava/util/List;", "getButtons", "()Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getContent", "d", "Ljava/lang/String;", "getHeading", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: eb2.k0, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class TripsModalDialogVM {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC24466x buttonLayout;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final List<TripsDialogButtonVM> buttons;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final List<TripsEmbeddedContentListVM> content;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String heading;

    public TripsModalDialogVM(@NotNull EnumC24466x buttonLayout, List<TripsDialogButtonVM> list, List<TripsEmbeddedContentListVM> list2, String str) {
        Intrinsics.checkNotNullParameter(buttonLayout, "buttonLayout");
        this.buttonLayout = buttonLayout;
        this.buttons = list;
        this.content = list2;
        this.heading = str;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsModalDialogVM)) {
            return false;
        }
        TripsModalDialogVM tripsModalDialogVM = (TripsModalDialogVM) other;
        return this.buttonLayout == tripsModalDialogVM.buttonLayout && Intrinsics.m123810e(this.buttons, tripsModalDialogVM.buttons) && Intrinsics.m123810e(this.content, tripsModalDialogVM.content) && Intrinsics.m123810e(this.heading, tripsModalDialogVM.heading);
    }

    public int hashCode() {
        int iHashCode = this.buttonLayout.hashCode() * 31;
        List<TripsDialogButtonVM> list = this.buttons;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<TripsEmbeddedContentListVM> list2 = this.content;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str = this.heading;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TripsModalDialogVM(buttonLayout=" + this.buttonLayout + ", buttons=" + this.buttons + ", content=" + this.content + ", heading=" + this.heading + ")";
    }
}

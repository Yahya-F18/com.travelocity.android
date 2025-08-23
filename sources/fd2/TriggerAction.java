package fd2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import te2.ShoppingButtonData;

/* compiled from: LodgingPropertiesCarouselData.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lfd2/c0;", "", "Lfd2/d0;", "location", "Lte2/b;", "button", "<init>", "(Lfd2/d0;Lte2/b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lfd2/d0;", "b", "()Lfd2/d0;", "Lte2/b;", "()Lte2/b;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fd2.c0, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class TriggerAction {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC27007d0 location;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final ShoppingButtonData button;

    public TriggerAction(@NotNull EnumC27007d0 location, ShoppingButtonData shoppingButtonData) {
        Intrinsics.checkNotNullParameter(location, "location");
        this.location = location;
        this.button = shoppingButtonData;
    }

    /* renamed from: a, reason: from getter */
    public final ShoppingButtonData getButton() {
        return this.button;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final EnumC27007d0 getLocation() {
        return this.location;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TriggerAction)) {
            return false;
        }
        TriggerAction triggerAction = (TriggerAction) other;
        return this.location == triggerAction.location && Intrinsics.m123810e(this.button, triggerAction.button);
    }

    public int hashCode() {
        int iHashCode = this.location.hashCode() * 31;
        ShoppingButtonData shoppingButtonData = this.button;
        return iHashCode + (shoppingButtonData == null ? 0 : shoppingButtonData.hashCode());
    }

    @NotNull
    public String toString() {
        return "TriggerAction(location=" + this.location + ", button=" + this.button + ")";
    }
}

package pd2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p497oy.ShoppingLink;

/* compiled from: LodgingPropertyListingFooterActionsData.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lpd2/q;", "Lpd2/b;", "Loy/ce;", "shoppingLink", "<init>", "(Loy/ce;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Loy/ce;", "()Loy/ce;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pd2.q, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class ShoppingLinkContent implements InterfaceC59936b {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ShoppingLink shoppingLink;

    public ShoppingLinkContent(@NotNull ShoppingLink shoppingLink) {
        Intrinsics.checkNotNullParameter(shoppingLink, "shoppingLink");
        this.shoppingLink = shoppingLink;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ShoppingLink getShoppingLink() {
        return this.shoppingLink;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ShoppingLinkContent) && Intrinsics.m123810e(this.shoppingLink, ((ShoppingLinkContent) other).shoppingLink);
    }

    public int hashCode() {
        return this.shoppingLink.hashCode();
    }

    @NotNull
    public String toString() {
        return "ShoppingLinkContent(shoppingLink=" + this.shoppingLink + ")";
    }
}

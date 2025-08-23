package p813zj;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: ShoppingSortAndFilterField.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b$\b\u0086\b\u0018\u00002\u00020\u0001Bs\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0092\u0001\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010$\u001a\u00020#2\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b$\u0010%R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010\u001dR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b&\u00103R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b1\u00106R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b-\u00109R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b/\u0010:\u001a\u0004\b)\u0010;R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b>\u0010@\u001a\u0004\b<\u0010AR\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\b(\u0010B\u001a\u0004\b7\u0010CR\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\b4\u0010F¨\u0006G"}, m122960d2 = {"Lzj/da;", "Lma/m0;", "", "__typename", "Lzj/z4;", "shoppingDropdownField", "Lzj/f8;", "shoppingSelectionField", "Lzj/c5;", "shoppingMultiSelectionField", "Lzj/b6;", "shoppingRangeField", "Lzj/k5;", "shoppingMultiSelectionTileField", "Lzj/g5;", "shoppingMultiSelectionStackedTileField", "Lzj/wb;", "shoppingTextInputField", "Lzj/pb;", "shoppingStepInputField", "Lzj/x7;", "shoppingSelectedFiltersField", "Lzj/v6;", "shoppingRangeTextInputField", "<init>", "(Ljava/lang/String;Lzj/z4;Lzj/f8;Lzj/c5;Lzj/b6;Lzj/k5;Lzj/g5;Lzj/wb;Lzj/pb;Lzj/x7;Lzj/v6;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Lzj/z4;Lzj/f8;Lzj/c5;Lzj/b6;Lzj/k5;Lzj/g5;Lzj/wb;Lzj/pb;Lzj/x7;Lzj/v6;)Lzj/da;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "m", "e", "Lzj/z4;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lzj/z4;", PhoneLaunchActivity.TAG, "Lzj/f8;", "j", "()Lzj/f8;", "g", "Lzj/c5;", "()Lzj/c5;", "h", "Lzj/b6;", "()Lzj/b6;", "i", "Lzj/k5;", "()Lzj/k5;", "Lzj/g5;", "()Lzj/g5;", "k", "Lzj/wb;", "l", "()Lzj/wb;", "Lzj/pb;", "()Lzj/pb;", "Lzj/x7;", "()Lzj/x7;", "n", "Lzj/v6;", "()Lzj/v6;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zj.da, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class ShoppingSortAndFilterField implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final ShoppingDropdownField shoppingDropdownField;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final ShoppingSelectionField shoppingSelectionField;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final ShoppingMultiSelectionField shoppingMultiSelectionField;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final ShoppingRangeField shoppingRangeField;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final ShoppingMultiSelectionTileField shoppingMultiSelectionTileField;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final ShoppingMultiSelectionStackedTileField shoppingMultiSelectionStackedTileField;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final ShoppingTextInputField shoppingTextInputField;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final ShoppingStepInputField shoppingStepInputField;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final ShoppingSelectedFiltersField shoppingSelectedFiltersField;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    public final ShoppingRangeTextInputField shoppingRangeTextInputField;

    public ShoppingSortAndFilterField(@NotNull String __typename, ShoppingDropdownField c87873z4, ShoppingSelectionField c87580f8, ShoppingMultiSelectionField c87532c5, ShoppingRangeField c87518b6, ShoppingMultiSelectionTileField c87652k5, ShoppingMultiSelectionStackedTileField c87592g5, ShoppingTextInputField c87838wb, ShoppingStepInputField shoppingStepInputField, ShoppingSelectedFiltersField shoppingSelectedFiltersField, ShoppingRangeTextInputField c87818v6) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.__typename = __typename;
        this.shoppingDropdownField = c87873z4;
        this.shoppingSelectionField = c87580f8;
        this.shoppingMultiSelectionField = c87532c5;
        this.shoppingRangeField = c87518b6;
        this.shoppingMultiSelectionTileField = c87652k5;
        this.shoppingMultiSelectionStackedTileField = c87592g5;
        this.shoppingTextInputField = c87838wb;
        this.shoppingStepInputField = shoppingStepInputField;
        this.shoppingSelectedFiltersField = shoppingSelectedFiltersField;
        this.shoppingRangeTextInputField = c87818v6;
    }

    /* renamed from: b */
    public static /* synthetic */ ShoppingSortAndFilterField m275088b(ShoppingSortAndFilterField shoppingSortAndFilterField, String str, ShoppingDropdownField c87873z4, ShoppingSelectionField c87580f8, ShoppingMultiSelectionField c87532c5, ShoppingRangeField c87518b6, ShoppingMultiSelectionTileField c87652k5, ShoppingMultiSelectionStackedTileField c87592g5, ShoppingTextInputField c87838wb, ShoppingStepInputField shoppingStepInputField, ShoppingSelectedFiltersField shoppingSelectedFiltersField, ShoppingRangeTextInputField c87818v6, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = shoppingSortAndFilterField.__typename;
        }
        if ((i14 & 2) != 0) {
            c87873z4 = shoppingSortAndFilterField.shoppingDropdownField;
        }
        if ((i14 & 4) != 0) {
            c87580f8 = shoppingSortAndFilterField.shoppingSelectionField;
        }
        if ((i14 & 8) != 0) {
            c87532c5 = shoppingSortAndFilterField.shoppingMultiSelectionField;
        }
        if ((i14 & 16) != 0) {
            c87518b6 = shoppingSortAndFilterField.shoppingRangeField;
        }
        if ((i14 & 32) != 0) {
            c87652k5 = shoppingSortAndFilterField.shoppingMultiSelectionTileField;
        }
        if ((i14 & 64) != 0) {
            c87592g5 = shoppingSortAndFilterField.shoppingMultiSelectionStackedTileField;
        }
        if ((i14 & 128) != 0) {
            c87838wb = shoppingSortAndFilterField.shoppingTextInputField;
        }
        if ((i14 & 256) != 0) {
            shoppingStepInputField = shoppingSortAndFilterField.shoppingStepInputField;
        }
        if ((i14 & 512) != 0) {
            shoppingSelectedFiltersField = shoppingSortAndFilterField.shoppingSelectedFiltersField;
        }
        if ((i14 & 1024) != 0) {
            c87818v6 = shoppingSortAndFilterField.shoppingRangeTextInputField;
        }
        ShoppingSelectedFiltersField shoppingSelectedFiltersField2 = shoppingSelectedFiltersField;
        ShoppingRangeTextInputField c87818v62 = c87818v6;
        ShoppingTextInputField c87838wb2 = c87838wb;
        ShoppingStepInputField shoppingStepInputField2 = shoppingStepInputField;
        ShoppingMultiSelectionTileField c87652k52 = c87652k5;
        ShoppingMultiSelectionStackedTileField c87592g52 = c87592g5;
        ShoppingRangeField c87518b62 = c87518b6;
        ShoppingSelectionField c87580f82 = c87580f8;
        return shoppingSortAndFilterField.m275089a(str, c87873z4, c87580f82, c87532c5, c87518b62, c87652k52, c87592g52, c87838wb2, shoppingStepInputField2, shoppingSelectedFiltersField2, c87818v62);
    }

    @NotNull
    /* renamed from: a */
    public final ShoppingSortAndFilterField m275089a(@NotNull String __typename, ShoppingDropdownField shoppingDropdownField, ShoppingSelectionField shoppingSelectionField, ShoppingMultiSelectionField shoppingMultiSelectionField, ShoppingRangeField shoppingRangeField, ShoppingMultiSelectionTileField shoppingMultiSelectionTileField, ShoppingMultiSelectionStackedTileField shoppingMultiSelectionStackedTileField, ShoppingTextInputField shoppingTextInputField, ShoppingStepInputField shoppingStepInputField, ShoppingSelectedFiltersField shoppingSelectedFiltersField, ShoppingRangeTextInputField shoppingRangeTextInputField) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        return new ShoppingSortAndFilterField(__typename, shoppingDropdownField, shoppingSelectionField, shoppingMultiSelectionField, shoppingRangeField, shoppingMultiSelectionTileField, shoppingMultiSelectionStackedTileField, shoppingTextInputField, shoppingStepInputField, shoppingSelectedFiltersField, shoppingRangeTextInputField);
    }

    /* renamed from: c, reason: from getter */
    public final ShoppingDropdownField getShoppingDropdownField() {
        return this.shoppingDropdownField;
    }

    /* renamed from: d, reason: from getter */
    public final ShoppingMultiSelectionField getShoppingMultiSelectionField() {
        return this.shoppingMultiSelectionField;
    }

    /* renamed from: e, reason: from getter */
    public final ShoppingMultiSelectionStackedTileField getShoppingMultiSelectionStackedTileField() {
        return this.shoppingMultiSelectionStackedTileField;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShoppingSortAndFilterField)) {
            return false;
        }
        ShoppingSortAndFilterField shoppingSortAndFilterField = (ShoppingSortAndFilterField) other;
        return Intrinsics.m123810e(this.__typename, shoppingSortAndFilterField.__typename) && Intrinsics.m123810e(this.shoppingDropdownField, shoppingSortAndFilterField.shoppingDropdownField) && Intrinsics.m123810e(this.shoppingSelectionField, shoppingSortAndFilterField.shoppingSelectionField) && Intrinsics.m123810e(this.shoppingMultiSelectionField, shoppingSortAndFilterField.shoppingMultiSelectionField) && Intrinsics.m123810e(this.shoppingRangeField, shoppingSortAndFilterField.shoppingRangeField) && Intrinsics.m123810e(this.shoppingMultiSelectionTileField, shoppingSortAndFilterField.shoppingMultiSelectionTileField) && Intrinsics.m123810e(this.shoppingMultiSelectionStackedTileField, shoppingSortAndFilterField.shoppingMultiSelectionStackedTileField) && Intrinsics.m123810e(this.shoppingTextInputField, shoppingSortAndFilterField.shoppingTextInputField) && Intrinsics.m123810e(this.shoppingStepInputField, shoppingSortAndFilterField.shoppingStepInputField) && Intrinsics.m123810e(this.shoppingSelectedFiltersField, shoppingSortAndFilterField.shoppingSelectedFiltersField) && Intrinsics.m123810e(this.shoppingRangeTextInputField, shoppingSortAndFilterField.shoppingRangeTextInputField);
    }

    /* renamed from: f, reason: from getter */
    public final ShoppingMultiSelectionTileField getShoppingMultiSelectionTileField() {
        return this.shoppingMultiSelectionTileField;
    }

    /* renamed from: g, reason: from getter */
    public final ShoppingRangeField getShoppingRangeField() {
        return this.shoppingRangeField;
    }

    /* renamed from: h, reason: from getter */
    public final ShoppingRangeTextInputField getShoppingRangeTextInputField() {
        return this.shoppingRangeTextInputField;
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        ShoppingDropdownField c87873z4 = this.shoppingDropdownField;
        int iHashCode2 = (iHashCode + (c87873z4 == null ? 0 : c87873z4.hashCode())) * 31;
        ShoppingSelectionField c87580f8 = this.shoppingSelectionField;
        int iHashCode3 = (iHashCode2 + (c87580f8 == null ? 0 : c87580f8.hashCode())) * 31;
        ShoppingMultiSelectionField c87532c5 = this.shoppingMultiSelectionField;
        int iHashCode4 = (iHashCode3 + (c87532c5 == null ? 0 : c87532c5.hashCode())) * 31;
        ShoppingRangeField c87518b6 = this.shoppingRangeField;
        int iHashCode5 = (iHashCode4 + (c87518b6 == null ? 0 : c87518b6.hashCode())) * 31;
        ShoppingMultiSelectionTileField c87652k5 = this.shoppingMultiSelectionTileField;
        int iHashCode6 = (iHashCode5 + (c87652k5 == null ? 0 : c87652k5.hashCode())) * 31;
        ShoppingMultiSelectionStackedTileField c87592g5 = this.shoppingMultiSelectionStackedTileField;
        int iHashCode7 = (iHashCode6 + (c87592g5 == null ? 0 : c87592g5.hashCode())) * 31;
        ShoppingTextInputField c87838wb = this.shoppingTextInputField;
        int iHashCode8 = (iHashCode7 + (c87838wb == null ? 0 : c87838wb.hashCode())) * 31;
        ShoppingStepInputField shoppingStepInputField = this.shoppingStepInputField;
        int iHashCode9 = (iHashCode8 + (shoppingStepInputField == null ? 0 : shoppingStepInputField.hashCode())) * 31;
        ShoppingSelectedFiltersField shoppingSelectedFiltersField = this.shoppingSelectedFiltersField;
        int iHashCode10 = (iHashCode9 + (shoppingSelectedFiltersField == null ? 0 : shoppingSelectedFiltersField.hashCode())) * 31;
        ShoppingRangeTextInputField c87818v6 = this.shoppingRangeTextInputField;
        return iHashCode10 + (c87818v6 != null ? c87818v6.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public final ShoppingSelectedFiltersField getShoppingSelectedFiltersField() {
        return this.shoppingSelectedFiltersField;
    }

    /* renamed from: j, reason: from getter */
    public final ShoppingSelectionField getShoppingSelectionField() {
        return this.shoppingSelectionField;
    }

    /* renamed from: k, reason: from getter */
    public final ShoppingStepInputField getShoppingStepInputField() {
        return this.shoppingStepInputField;
    }

    /* renamed from: l, reason: from getter */
    public final ShoppingTextInputField getShoppingTextInputField() {
        return this.shoppingTextInputField;
    }

    @NotNull
    /* renamed from: m, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    @NotNull
    public String toString() {
        return "ShoppingSortAndFilterField(__typename=" + this.__typename + ", shoppingDropdownField=" + this.shoppingDropdownField + ", shoppingSelectionField=" + this.shoppingSelectionField + ", shoppingMultiSelectionField=" + this.shoppingMultiSelectionField + ", shoppingRangeField=" + this.shoppingRangeField + ", shoppingMultiSelectionTileField=" + this.shoppingMultiSelectionTileField + ", shoppingMultiSelectionStackedTileField=" + this.shoppingMultiSelectionStackedTileField + ", shoppingTextInputField=" + this.shoppingTextInputField + ", shoppingStepInputField=" + this.shoppingStepInputField + ", shoppingSelectedFiltersField=" + this.shoppingSelectedFiltersField + ", shoppingRangeTextInputField=" + this.shoppingRangeTextInputField + ")";
    }
}

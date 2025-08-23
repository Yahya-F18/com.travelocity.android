package ar2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p813zj.ShoppingTextInputField;

/* compiled from: FilterSelection.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0081\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\t¨\u0006\u0017"}, m122960d2 = {"Lar2/l;", "Lar2/c;", "Lzj/wb;", "field", "", "hotelId", "<init>", "(Lzj/wb;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lzj/wb;", "()Lzj/wb;", "b", "Ljava/lang/String;", "sort-and-filter_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ar2.l, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class TextInputSelection extends AbstractC5120c {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ShoppingTextInputField field;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String hotelId;

    public /* synthetic */ TextInputSelection(ShoppingTextInputField shoppingTextInputField, String str, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(shoppingTextInputField, (i14 & 2) != 0 ? null : str);
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ShoppingTextInputField getField() {
        return this.field;
    }

    /* renamed from: b, reason: from getter */
    public final String getHotelId() {
        return this.hotelId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TextInputSelection)) {
            return false;
        }
        TextInputSelection textInputSelection = (TextInputSelection) other;
        return Intrinsics.m123810e(this.field, textInputSelection.field) && Intrinsics.m123810e(this.hotelId, textInputSelection.hotelId);
    }

    public int hashCode() {
        int iHashCode = this.field.hashCode() * 31;
        String str = this.hotelId;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "TextInputSelection(field=" + this.field + ", hotelId=" + this.hotelId + ")";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextInputSelection(@NotNull ShoppingTextInputField field, String str) {
        super(null);
        Intrinsics.checkNotNullParameter(field, "field");
        this.field = field;
        this.hotelId = str;
    }
}

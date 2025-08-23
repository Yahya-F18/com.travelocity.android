package jd3;

import androidx.compose.p019ui.InterfaceC3070c;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSTableModels.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B8\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012%\b\u0002\u0010\n\u001a\u001f\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R4\u0010\n\u001a\u001f\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Ljd3/h;", "", "Ljd3/i;", "cellStyle", "Lkotlin/Function1;", "Ljd3/o;", "Lkotlin/ParameterName;", "name", "source", "", "onClickListener", "<init>", "(Ljd3/i;Lkotlin/jvm/functions/Function1;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljd3/i;", "()Ljd3/i;", "b", "Lkotlin/jvm/functions/Function1;", "getOnClickListener", "()Lkotlin/jvm/functions/Function1;", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: jd3.h, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class EGDSTableCellAttributes {

    /* renamed from: c */
    public static final int f140115c = 0;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final EGDSTableCellStyle cellStyle;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final Function1<C36532o, Unit> onClickListener;

    /* JADX WARN: Multi-variable type inference failed */
    public EGDSTableCellAttributes() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final EGDSTableCellStyle getCellStyle() {
        return this.cellStyle;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSTableCellAttributes)) {
            return false;
        }
        EGDSTableCellAttributes eGDSTableCellAttributes = (EGDSTableCellAttributes) other;
        return Intrinsics.m123810e(this.cellStyle, eGDSTableCellAttributes.cellStyle) && Intrinsics.m123810e(this.onClickListener, eGDSTableCellAttributes.onClickListener);
    }

    public int hashCode() {
        int iHashCode = this.cellStyle.hashCode() * 31;
        Function1<C36532o, Unit> function1 = this.onClickListener;
        return iHashCode + (function1 == null ? 0 : function1.hashCode());
    }

    @NotNull
    public String toString() {
        return "EGDSTableCellAttributes(cellStyle=" + this.cellStyle + ", onClickListener=" + this.onClickListener + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EGDSTableCellAttributes(@NotNull EGDSTableCellStyle cellStyle, Function1<? super C36532o, Unit> function1) {
        Intrinsics.checkNotNullParameter(cellStyle, "cellStyle");
        this.cellStyle = cellStyle;
        this.onClickListener = function1;
    }

    public /* synthetic */ EGDSTableCellAttributes(EGDSTableCellStyle eGDSTableCellStyle, Function1 function1, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? new EGDSTableCellStyle(InterfaceC3070c.INSTANCE.m12802e(), 1.0f, null, 4, null) : eGDSTableCellStyle, (i14 & 2) != 0 ? null : function1);
    }
}

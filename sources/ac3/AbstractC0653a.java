package ac3;

import androidx.compose.foundation.lazy.grid.InterfaceC2097b;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutFlexItemElement;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p396l2.InterfaceC42755d;

/* compiled from: EGDSCalendarColumns.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\r\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H ¢\u0006\u0004\b\u0005\u0010\u0006J1\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\f*\u00020\u00072\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\bH ¢\u0006\u0004\b\r\u0010\u000e\u0082\u0001\u0002\u000f\u0010¨\u0006\u0011"}, m122960d2 = {"Lac3/a;", "", "<init>", "()V", "Landroidx/compose/foundation/lazy/grid/b;", "b", "()Landroidx/compose/foundation/lazy/grid/b;", "Ll2/d;", "", "gridWidth", "columnSpacing", "totalMonthsAmount", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ll2/d;III)Ljava/util/List;", "Lac3/a$a;", "Lac3/a$b;", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: ac3.a */
/* loaded from: classes7.dex */
public abstract class AbstractC0653a {

    /* compiled from: EGDSCalendarColumns.kt */
    @Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0010¢\u0006\u0004\b\u0003\u0010\u0004J1\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\n*\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006H\u0010¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J-\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00060\n2\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001a\u0010\u001bR\u001d\u0010 \u001a\u00020\u001c8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u000b\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006!"}, m122960d2 = {"Lac3/a$a;", "Lac3/a;", "Landroidx/compose/foundation/lazy/grid/b$a;", "e", "()Landroidx/compose/foundation/lazy/grid/b$a;", "Ll2/d;", "", "gridWidth", "columnSpacing", "totalMonthsAmount", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ll2/d;III)Ljava/util/List;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "gridSize", "slotCount", "spacing", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(III)Ljava/util/List;", "Ll2/h;", "F", "d", "()F", LayoutFlexItemElement.JSON_PROPERTY_MIN_WIDTH, "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ac3.a$a, reason: from toString */
    public static final /* data */ class Adaptive extends AbstractC0653a {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final float minWidth;

        @Override // ac3.AbstractC0653a
        @NotNull
        /* renamed from: a */
        public List<Integer> mo2064a(@NotNull InterfaceC42755d interfaceC42755d, int i14, int i15, int i16) {
            Intrinsics.checkNotNullParameter(interfaceC42755d, "<this>");
            return m2066c(i14, Math.min(Math.max((i14 + i15) / (interfaceC42755d.mo6757S0(this.minWidth) + i15), 1), i16), i15);
        }

        /* renamed from: c */
        public final List<Integer> m2066c(int gridSize, int slotCount, int spacing) {
            int i14 = gridSize - (spacing * (slotCount - 1));
            int i15 = i14 / slotCount;
            int i16 = i14 % slotCount;
            ArrayList arrayList = new ArrayList(slotCount);
            int i17 = 0;
            while (i17 < slotCount) {
                arrayList.add(Integer.valueOf((i17 < i16 ? 1 : 0) + i15));
                i17++;
            }
            return arrayList;
        }

        /* renamed from: d, reason: from getter */
        public final float getMinWidth() {
            return this.minWidth;
        }

        @Override // ac3.AbstractC0653a
        @NotNull
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public InterfaceC2097b.a mo2065b() {
            return new InterfaceC2097b.a(this.minWidth, null);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Adaptive) && C42759h.m134764r(this.minWidth, ((Adaptive) other).minWidth);
        }

        public int hashCode() {
            return C42759h.m134765t(this.minWidth);
        }

        @NotNull
        public String toString() {
            return "Adaptive(minWidth=" + C42759h.m134766u(this.minWidth) + ")";
        }
    }

    /* compiled from: EGDSCalendarColumns.kt */
    @Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0010¢\u0006\u0004\b\u0007\u0010\bJ1\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\r*\u00020\t2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0002H\u0010¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u001a\u001a\u0004\b\u001b\u0010\u0014¨\u0006\u001c"}, m122960d2 = {"Lac3/a$b;", "Lac3/a;", "", "amount", "<init>", "(I)V", "Landroidx/compose/foundation/lazy/grid/b$b;", "d", "()Landroidx/compose/foundation/lazy/grid/b$b;", "Ll2/d;", "gridWidth", "columnSpacing", "totalMonthsAmount", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ll2/d;III)Ljava/util/List;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ac3.a$b, reason: from toString */
    public static final /* data */ class Fixed extends AbstractC0653a {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final int amount;

        public Fixed(int i14) {
            super(null);
            this.amount = i14;
        }

        @Override // ac3.AbstractC0653a
        @NotNull
        /* renamed from: a */
        public List<Integer> mo2064a(@NotNull InterfaceC42755d interfaceC42755d, int i14, int i15, int i16) {
            Intrinsics.checkNotNullParameter(interfaceC42755d, "<this>");
            return mo2065b().mo7814a(interfaceC42755d, i14, i15);
        }

        /* renamed from: c, reason: from getter */
        public final int getAmount() {
            return this.amount;
        }

        @Override // ac3.AbstractC0653a
        @NotNull
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public InterfaceC2097b.b mo2065b() {
            return new InterfaceC2097b.b(this.amount);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Fixed) && this.amount == ((Fixed) other).amount;
        }

        public int hashCode() {
            return Integer.hashCode(this.amount);
        }

        @NotNull
        public String toString() {
            return "Fixed(amount=" + this.amount + ")";
        }
    }

    public /* synthetic */ AbstractC0653a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    /* renamed from: a */
    public abstract List<Integer> mo2064a(@NotNull InterfaceC42755d interfaceC42755d, int i14, int i15, int i16);

    @NotNull
    /* renamed from: b */
    public abstract InterfaceC2097b mo2065b();

    public AbstractC0653a() {
    }
}

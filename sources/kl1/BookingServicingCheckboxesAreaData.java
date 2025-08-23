package kl1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ml1.C52494l;
import org.jetbrains.annotations.NotNull;

/* compiled from: BookingServicingCardElement.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012>\b\u0002\u0010\u000b\u001a8\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016RM\u0010\u000b\u001a8\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lkl1/q;", "", "Lkotlin/Function2;", "", "Lml1/l;", "Lkotlin/ParameterName;", "name", "checkboxes", "", "isCheckAll", "", "onCheckChanged", "<init>", "(Lkotlin/jvm/functions/Function2;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkotlin/jvm/functions/Function2;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lkotlin/jvm/functions/Function2;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kl1.q, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class BookingServicingCheckboxesAreaData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function2<List<C52494l>, Boolean, Unit> onCheckChanged;

    /* JADX WARN: Multi-variable type inference failed */
    public BookingServicingCheckboxesAreaData() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* renamed from: b */
    public static final Unit m122425b(List list, boolean z14) {
        Intrinsics.checkNotNullParameter(list, "<unused var>");
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: c */
    public final Function2<List<C52494l>, Boolean, Unit> m122426c() {
        return this.onCheckChanged;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof BookingServicingCheckboxesAreaData) && Intrinsics.m123810e(this.onCheckChanged, ((BookingServicingCheckboxesAreaData) other).onCheckChanged);
    }

    public int hashCode() {
        return this.onCheckChanged.hashCode();
    }

    @NotNull
    public String toString() {
        return "BookingServicingCheckboxesAreaData(onCheckChanged=" + this.onCheckChanged + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public BookingServicingCheckboxesAreaData(@NotNull Function2<? super List<C52494l>, ? super Boolean, Unit> onCheckChanged) {
        Intrinsics.checkNotNullParameter(onCheckChanged, "onCheckChanged");
        this.onCheckChanged = onCheckChanged;
    }

    public /* synthetic */ BookingServicingCheckboxesAreaData(Function2 function2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? new Function2() { // from class: kl1.p
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return BookingServicingCheckboxesAreaData.m122425b((List) obj, ((Boolean) obj2).booleanValue());
            }
        } : function2);
    }
}

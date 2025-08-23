package h43;

import ad3.EGDSRadioButtonAttributes;
import com.expedia.flights.fdo.presentation.FlightDetailSideSheetViewModelImpl;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSRadioGroupComposeViewModel.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0019\u001a\u0004\b\u001a\u0010\u0010\"\u0004\b\u001b\u0010\u001cR#\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001d\u001a\u0004\b\u0015\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Lh43/a;", "", "", "Lad3/a;", "radioButtonAttributes", "", FlightDetailSideSheetViewModelImpl.FLIGHT_DETAIL_SELECTED_INDEX, "Lkotlin/Function1;", "", "onClick", "<init>", "(Ljava/util/List;ILkotlin/jvm/functions/Function1;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "b", "()Ljava/util/List;", "I", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "setSelectedIndex", "(I)V", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: h43.a, reason: from toString */
/* loaded from: classes3.dex */
public final /* data */ class EGDSRadioGroupComposeViewModel {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<EGDSRadioButtonAttributes> radioButtonAttributes;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public int selectedIndex;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function1<Integer, Unit> onClick;

    /* JADX WARN: Multi-variable type inference failed */
    public EGDSRadioGroupComposeViewModel(@NotNull List<EGDSRadioButtonAttributes> radioButtonAttributes, int i14, @NotNull Function1<? super Integer, Unit> onClick) {
        Intrinsics.checkNotNullParameter(radioButtonAttributes, "radioButtonAttributes");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        this.radioButtonAttributes = radioButtonAttributes;
        this.selectedIndex = i14;
        this.onClick = onClick;
    }

    @NotNull
    /* renamed from: a */
    public final Function1<Integer, Unit> m93420a() {
        return this.onClick;
    }

    @NotNull
    /* renamed from: b */
    public final List<EGDSRadioButtonAttributes> m93421b() {
        return this.radioButtonAttributes;
    }

    /* renamed from: c, reason: from getter */
    public final int getSelectedIndex() {
        return this.selectedIndex;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSRadioGroupComposeViewModel)) {
            return false;
        }
        EGDSRadioGroupComposeViewModel eGDSRadioGroupComposeViewModel = (EGDSRadioGroupComposeViewModel) other;
        return Intrinsics.m123810e(this.radioButtonAttributes, eGDSRadioGroupComposeViewModel.radioButtonAttributes) && this.selectedIndex == eGDSRadioGroupComposeViewModel.selectedIndex && Intrinsics.m123810e(this.onClick, eGDSRadioGroupComposeViewModel.onClick);
    }

    public int hashCode() {
        return (((this.radioButtonAttributes.hashCode() * 31) + Integer.hashCode(this.selectedIndex)) * 31) + this.onClick.hashCode();
    }

    @NotNull
    public String toString() {
        return "EGDSRadioGroupComposeViewModel(radioButtonAttributes=" + this.radioButtonAttributes + ", selectedIndex=" + this.selectedIndex + ", onClick=" + this.onClick + ")";
    }
}

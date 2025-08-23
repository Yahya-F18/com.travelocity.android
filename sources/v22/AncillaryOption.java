package v22;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.EnumC46789an;
import md0.bz0;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightBaggageViewModelDataModels.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001e\b\u0081\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0017\u001a\u00020\u000e2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001d\u001a\u0004\b\u001e\u0010\u0013R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b \u0010\"\u001a\u0004\b#\u0010$R\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0006¢\u0006\f\n\u0004\b#\u0010%\u001a\u0004\b\u0019\u0010&R\"\u0010\u000f\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b'\u0010)\"\u0004\b*\u0010+¨\u0006,"}, m122960d2 = {"Lv22/a;", "", "Lmd0/an;", "baggageType", "", "groupName", "Lmd0/bz0;", "optionType", "Ln0/i1;", "", "selectedOptionIndexState", "", "Lv22/p;", "ancillaryList", "", "isEnabled", "<init>", "(Lmd0/an;Ljava/lang/String;Lmd0/bz0;Ln0/i1;Ljava/util/List;Z)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/an;", "b", "()Lmd0/an;", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/bz0;", "d", "()Lmd0/bz0;", "Ln0/i1;", "e", "()Ln0/i1;", "Ljava/util/List;", "()Ljava/util/List;", PhoneLaunchActivity.TAG, "Z", "()Z", "g", "(Z)V", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: v22.a, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class AncillaryOption {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC46789an baggageType;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String groupName;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final bz0 optionType;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final InterfaceC53449i1<Integer> selectedOptionIndexState;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<SelectedAncillary> ancillaryList;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public boolean isEnabled;

    public AncillaryOption(@NotNull EnumC46789an baggageType, @NotNull String groupName, @NotNull bz0 optionType, @NotNull InterfaceC53449i1<Integer> selectedOptionIndexState, @NotNull List<SelectedAncillary> ancillaryList, boolean z14) {
        Intrinsics.checkNotNullParameter(baggageType, "baggageType");
        Intrinsics.checkNotNullParameter(groupName, "groupName");
        Intrinsics.checkNotNullParameter(optionType, "optionType");
        Intrinsics.checkNotNullParameter(selectedOptionIndexState, "selectedOptionIndexState");
        Intrinsics.checkNotNullParameter(ancillaryList, "ancillaryList");
        this.baggageType = baggageType;
        this.groupName = groupName;
        this.optionType = optionType;
        this.selectedOptionIndexState = selectedOptionIndexState;
        this.ancillaryList = ancillaryList;
        this.isEnabled = z14;
    }

    @NotNull
    /* renamed from: a */
    public final List<SelectedAncillary> m242352a() {
        return this.ancillaryList;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final EnumC46789an getBaggageType() {
        return this.baggageType;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getGroupName() {
        return this.groupName;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final bz0 getOptionType() {
        return this.optionType;
    }

    @NotNull
    /* renamed from: e */
    public final InterfaceC53449i1<Integer> m242356e() {
        return this.selectedOptionIndexState;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AncillaryOption)) {
            return false;
        }
        AncillaryOption ancillaryOption = (AncillaryOption) other;
        return this.baggageType == ancillaryOption.baggageType && Intrinsics.m123810e(this.groupName, ancillaryOption.groupName) && this.optionType == ancillaryOption.optionType && Intrinsics.m123810e(this.selectedOptionIndexState, ancillaryOption.selectedOptionIndexState) && Intrinsics.m123810e(this.ancillaryList, ancillaryOption.ancillaryList) && this.isEnabled == ancillaryOption.isEnabled;
    }

    /* renamed from: f, reason: from getter */
    public final boolean getIsEnabled() {
        return this.isEnabled;
    }

    /* renamed from: g */
    public final void m242358g(boolean z14) {
        this.isEnabled = z14;
    }

    public int hashCode() {
        return (((((((((this.baggageType.hashCode() * 31) + this.groupName.hashCode()) * 31) + this.optionType.hashCode()) * 31) + this.selectedOptionIndexState.hashCode()) * 31) + this.ancillaryList.hashCode()) * 31) + Boolean.hashCode(this.isEnabled);
    }

    @NotNull
    public String toString() {
        return "AncillaryOption(baggageType=" + this.baggageType + ", groupName=" + this.groupName + ", optionType=" + this.optionType + ", selectedOptionIndexState=" + this.selectedOptionIndexState + ", ancillaryList=" + this.ancillaryList + ", isEnabled=" + this.isEnabled + ")";
    }
}

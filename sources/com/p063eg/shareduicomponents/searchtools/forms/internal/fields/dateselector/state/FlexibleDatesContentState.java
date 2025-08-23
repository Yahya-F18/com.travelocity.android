package com.p063eg.shareduicomponents.searchtools.forms.internal.fields.dateselector.state;

import android.os.Parcel;
import android.os.Parcelable;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p689w1.EnumC78664a;

/* compiled from: FlexibleDatesContentState.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0015\b\u0081\b\u0018\u00002\u00020\u0001BO\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0004\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u0002¢\u0006\u0004\b\u0014\u0010\u0015JX\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00062\b\b\u0002\u0010\b\u001a\u00020\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u000b\u001a\u00020\tHÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u0015J\u001a\u0010\u001e\u001a\u00020\t2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b$\u0010&R\u001f\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b'\u0010)R\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010%\u001a\u0004\b \u0010&R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0017\u0010\u000b\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b*\u00100¨\u00061"}, m122960d2 = {"Lcom/eg/shareduicomponents/searchtools/forms/internal/fields/dateselector/state/FlexibleDatesContentState;", "Landroid/os/Parcelable;", "", "selectedNight", "Lw1/a;", "mustIncludeWeekendState", "", "selectedMonths", "lastIncludeWeekendState", "", "includeWeekendEnabled", "isIncludeWeekendForciblyPrevSelection", "<init>", "(Ljava/lang/Integer;Lw1/a;Ljava/util/Set;Lw1/a;Ljava/lang/Boolean;Z)V", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Integer;Lw1/a;Ljava/util/Set;Lw1/a;Ljava/lang/Boolean;Z)Lcom/eg/shareduicomponents/searchtools/forms/internal/fields/dateselector/state/FlexibleDatesContentState;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/Integer;", "g", "()Ljava/lang/Integer;", "e", "Lw1/a;", "()Lw1/a;", PhoneLaunchActivity.TAG, "Ljava/util/Set;", "()Ljava/util/Set;", "h", "Ljava/lang/Boolean;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/lang/Boolean;", "i", "Z", "()Z", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class FlexibleDatesContentState implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<FlexibleDatesContentState> CREATOR = new C9458a();

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final Integer selectedNight;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC78664a mustIncludeWeekendState;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final Set<Integer> selectedMonths;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC78664a lastIncludeWeekendState;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final Boolean includeWeekendEnabled;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final boolean isIncludeWeekendForciblyPrevSelection;

    /* compiled from: FlexibleDatesContentState.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.eg.shareduicomponents.searchtools.forms.internal.fields.dateselector.state.FlexibleDatesContentState$a */
    public static final class C9458a implements Parcelable.Creator<FlexibleDatesContentState> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final FlexibleDatesContentState createFromParcel(Parcel parcel) {
            LinkedHashSet linkedHashSet;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            Integer numValueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            EnumC78664a enumC78664aValueOf = EnumC78664a.valueOf(parcel.readString());
            if (parcel.readInt() == 0) {
                linkedHashSet = null;
            } else {
                int i14 = parcel.readInt();
                linkedHashSet = new LinkedHashSet(i14);
                for (int i15 = 0; i15 != i14; i15++) {
                    linkedHashSet.add(Integer.valueOf(parcel.readInt()));
                }
            }
            return new FlexibleDatesContentState(numValueOf, enumC78664aValueOf, linkedHashSet, EnumC78664a.valueOf(parcel.readString()), parcel.readInt() != 0 ? Boolean.valueOf(parcel.readInt() != 0) : null, parcel.readInt() != 0);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final FlexibleDatesContentState[] newArray(int i14) {
            return new FlexibleDatesContentState[i14];
        }
    }

    public FlexibleDatesContentState() {
        this(null, null, null, null, null, false, 63, null);
    }

    /* renamed from: b */
    public static /* synthetic */ FlexibleDatesContentState m36939b(FlexibleDatesContentState flexibleDatesContentState, Integer num, EnumC78664a enumC78664a, Set set, EnumC78664a enumC78664a2, Boolean bool, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            num = flexibleDatesContentState.selectedNight;
        }
        if ((i14 & 2) != 0) {
            enumC78664a = flexibleDatesContentState.mustIncludeWeekendState;
        }
        if ((i14 & 4) != 0) {
            set = flexibleDatesContentState.selectedMonths;
        }
        if ((i14 & 8) != 0) {
            enumC78664a2 = flexibleDatesContentState.lastIncludeWeekendState;
        }
        if ((i14 & 16) != 0) {
            bool = flexibleDatesContentState.includeWeekendEnabled;
        }
        if ((i14 & 32) != 0) {
            z14 = flexibleDatesContentState.isIncludeWeekendForciblyPrevSelection;
        }
        Boolean bool2 = bool;
        boolean z15 = z14;
        return flexibleDatesContentState.m36940a(num, enumC78664a, set, enumC78664a2, bool2, z15);
    }

    @NotNull
    /* renamed from: a */
    public final FlexibleDatesContentState m36940a(Integer selectedNight, @NotNull EnumC78664a mustIncludeWeekendState, Set<Integer> selectedMonths, @NotNull EnumC78664a lastIncludeWeekendState, Boolean includeWeekendEnabled, boolean isIncludeWeekendForciblyPrevSelection) {
        Intrinsics.checkNotNullParameter(mustIncludeWeekendState, "mustIncludeWeekendState");
        Intrinsics.checkNotNullParameter(lastIncludeWeekendState, "lastIncludeWeekendState");
        return new FlexibleDatesContentState(selectedNight, mustIncludeWeekendState, selectedMonths, lastIncludeWeekendState, includeWeekendEnabled, isIncludeWeekendForciblyPrevSelection);
    }

    /* renamed from: c, reason: from getter */
    public final Boolean getIncludeWeekendEnabled() {
        return this.includeWeekendEnabled;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final EnumC78664a getLastIncludeWeekendState() {
        return this.lastIncludeWeekendState;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final EnumC78664a getMustIncludeWeekendState() {
        return this.mustIncludeWeekendState;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlexibleDatesContentState)) {
            return false;
        }
        FlexibleDatesContentState flexibleDatesContentState = (FlexibleDatesContentState) other;
        return Intrinsics.m123810e(this.selectedNight, flexibleDatesContentState.selectedNight) && this.mustIncludeWeekendState == flexibleDatesContentState.mustIncludeWeekendState && Intrinsics.m123810e(this.selectedMonths, flexibleDatesContentState.selectedMonths) && this.lastIncludeWeekendState == flexibleDatesContentState.lastIncludeWeekendState && Intrinsics.m123810e(this.includeWeekendEnabled, flexibleDatesContentState.includeWeekendEnabled) && this.isIncludeWeekendForciblyPrevSelection == flexibleDatesContentState.isIncludeWeekendForciblyPrevSelection;
    }

    /* renamed from: f */
    public final Set<Integer> m36944f() {
        return this.selectedMonths;
    }

    /* renamed from: g, reason: from getter */
    public final Integer getSelectedNight() {
        return this.selectedNight;
    }

    /* renamed from: h, reason: from getter */
    public final boolean getIsIncludeWeekendForciblyPrevSelection() {
        return this.isIncludeWeekendForciblyPrevSelection;
    }

    public int hashCode() {
        Integer num = this.selectedNight;
        int iHashCode = (((num == null ? 0 : num.hashCode()) * 31) + this.mustIncludeWeekendState.hashCode()) * 31;
        Set<Integer> set = this.selectedMonths;
        int iHashCode2 = (((iHashCode + (set == null ? 0 : set.hashCode())) * 31) + this.lastIncludeWeekendState.hashCode()) * 31;
        Boolean bool = this.includeWeekendEnabled;
        return ((iHashCode2 + (bool != null ? bool.hashCode() : 0)) * 31) + Boolean.hashCode(this.isIncludeWeekendForciblyPrevSelection);
    }

    @NotNull
    public String toString() {
        return "FlexibleDatesContentState(selectedNight=" + this.selectedNight + ", mustIncludeWeekendState=" + this.mustIncludeWeekendState + ", selectedMonths=" + this.selectedMonths + ", lastIncludeWeekendState=" + this.lastIncludeWeekendState + ", includeWeekendEnabled=" + this.includeWeekendEnabled + ", isIncludeWeekendForciblyPrevSelection=" + this.isIncludeWeekendForciblyPrevSelection + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        Integer num = this.selectedNight;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        dest.writeString(this.mustIncludeWeekendState.name());
        Set<Integer> set = this.selectedMonths;
        if (set == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(set.size());
            Iterator<Integer> it = set.iterator();
            while (it.hasNext()) {
                dest.writeInt(it.next().intValue());
            }
        }
        dest.writeString(this.lastIncludeWeekendState.name());
        Boolean bool = this.includeWeekendEnabled;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        dest.writeInt(this.isIncludeWeekendForciblyPrevSelection ? 1 : 0);
    }

    public FlexibleDatesContentState(Integer num, @NotNull EnumC78664a mustIncludeWeekendState, Set<Integer> set, @NotNull EnumC78664a lastIncludeWeekendState, Boolean bool, boolean z14) {
        Intrinsics.checkNotNullParameter(mustIncludeWeekendState, "mustIncludeWeekendState");
        Intrinsics.checkNotNullParameter(lastIncludeWeekendState, "lastIncludeWeekendState");
        this.selectedNight = num;
        this.mustIncludeWeekendState = mustIncludeWeekendState;
        this.selectedMonths = set;
        this.lastIncludeWeekendState = lastIncludeWeekendState;
        this.includeWeekendEnabled = bool;
        this.isIncludeWeekendForciblyPrevSelection = z14;
    }

    public /* synthetic */ FlexibleDatesContentState(Integer num, EnumC78664a enumC78664a, Set set, EnumC78664a enumC78664a2, Boolean bool, boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : num, (i14 & 2) != 0 ? EnumC78664a.Indeterminate : enumC78664a, (i14 & 4) != 0 ? null : set, (i14 & 8) != 0 ? EnumC78664a.Off : enumC78664a2, (i14 & 16) != 0 ? null : bool, (i14 & 32) != 0 ? false : z14);
    }
}

package me3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import od3.InterfaceC57374c;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSTypeheadMultiselectWithClearAttributes.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001BW\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0017\u001a\u00020\r2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\u0012R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b \u0010\"R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b#\u0010!\u001a\u0004\b\u001d\u0010\"R#\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u000b8\u0006¢\u0006\f\n\u0004\b\u001b\u0010$\u001a\u0004\b#\u0010%R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u001f\u0010&\u001a\u0004\b\u0019\u0010'¨\u0006("}, m122960d2 = {"Lme3/c;", "", "", "Lod3/c;", "selectedItems", "", "selectedItemsTitle", "Lkotlin/Function0;", "", "onDoneButtonClick", "onClearAllClick", "Lkotlin/Function1;", "onSelectedItemClick", "", "enableDoneButtonWithNoSelections", "<init>", "(Ljava/util/List;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "e", "()Ljava/util/List;", "b", "Ljava/lang/String;", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lkotlin/jvm/functions/Function0;", "()Lkotlin/jvm/functions/Function0;", "d", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "Z", "()Z", "maps_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: me3.c, reason: from toString */
/* loaded from: classes8.dex */
public final /* data */ class EGDSTypeheadMultiselectWithClearAttributes {

    /* renamed from: g */
    public static final int f208645g = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<InterfaceC57374c> selectedItems;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String selectedItemsTitle;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function0<Unit> onDoneButtonClick;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function0<Unit> onClearAllClick;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function1<InterfaceC57374c, Unit> onSelectedItemClick;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final boolean enableDoneButtonWithNoSelections;

    /* JADX WARN: Multi-variable type inference failed */
    public EGDSTypeheadMultiselectWithClearAttributes(@NotNull List<? extends InterfaceC57374c> selectedItems, @NotNull String selectedItemsTitle, @NotNull Function0<Unit> onDoneButtonClick, @NotNull Function0<Unit> onClearAllClick, @NotNull Function1<? super InterfaceC57374c, Unit> onSelectedItemClick, boolean z14) {
        Intrinsics.checkNotNullParameter(selectedItems, "selectedItems");
        Intrinsics.checkNotNullParameter(selectedItemsTitle, "selectedItemsTitle");
        Intrinsics.checkNotNullParameter(onDoneButtonClick, "onDoneButtonClick");
        Intrinsics.checkNotNullParameter(onClearAllClick, "onClearAllClick");
        Intrinsics.checkNotNullParameter(onSelectedItemClick, "onSelectedItemClick");
        this.selectedItems = selectedItems;
        this.selectedItemsTitle = selectedItemsTitle;
        this.onDoneButtonClick = onDoneButtonClick;
        this.onClearAllClick = onClearAllClick;
        this.onSelectedItemClick = onSelectedItemClick;
        this.enableDoneButtonWithNoSelections = z14;
    }

    /* renamed from: a, reason: from getter */
    public final boolean getEnableDoneButtonWithNoSelections() {
        return this.enableDoneButtonWithNoSelections;
    }

    @NotNull
    /* renamed from: b */
    public final Function0<Unit> m163990b() {
        return this.onClearAllClick;
    }

    @NotNull
    /* renamed from: c */
    public final Function0<Unit> m163991c() {
        return this.onDoneButtonClick;
    }

    @NotNull
    /* renamed from: d */
    public final Function1<InterfaceC57374c, Unit> m163992d() {
        return this.onSelectedItemClick;
    }

    @NotNull
    /* renamed from: e */
    public final List<InterfaceC57374c> m163993e() {
        return this.selectedItems;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSTypeheadMultiselectWithClearAttributes)) {
            return false;
        }
        EGDSTypeheadMultiselectWithClearAttributes eGDSTypeheadMultiselectWithClearAttributes = (EGDSTypeheadMultiselectWithClearAttributes) other;
        return Intrinsics.m123810e(this.selectedItems, eGDSTypeheadMultiselectWithClearAttributes.selectedItems) && Intrinsics.m123810e(this.selectedItemsTitle, eGDSTypeheadMultiselectWithClearAttributes.selectedItemsTitle) && Intrinsics.m123810e(this.onDoneButtonClick, eGDSTypeheadMultiselectWithClearAttributes.onDoneButtonClick) && Intrinsics.m123810e(this.onClearAllClick, eGDSTypeheadMultiselectWithClearAttributes.onClearAllClick) && Intrinsics.m123810e(this.onSelectedItemClick, eGDSTypeheadMultiselectWithClearAttributes.onSelectedItemClick) && this.enableDoneButtonWithNoSelections == eGDSTypeheadMultiselectWithClearAttributes.enableDoneButtonWithNoSelections;
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getSelectedItemsTitle() {
        return this.selectedItemsTitle;
    }

    public int hashCode() {
        return (((((((((this.selectedItems.hashCode() * 31) + this.selectedItemsTitle.hashCode()) * 31) + this.onDoneButtonClick.hashCode()) * 31) + this.onClearAllClick.hashCode()) * 31) + this.onSelectedItemClick.hashCode()) * 31) + Boolean.hashCode(this.enableDoneButtonWithNoSelections);
    }

    @NotNull
    public String toString() {
        return "EGDSTypeheadMultiselectWithClearAttributes(selectedItems=" + this.selectedItems + ", selectedItemsTitle=" + this.selectedItemsTitle + ", onDoneButtonClick=" + this.onDoneButtonClick + ", onClearAllClick=" + this.onClearAllClick + ", onSelectedItemClick=" + this.onSelectedItemClick + ", enableDoneButtonWithNoSelections=" + this.enableDoneButtonWithNoSelections + ")";
    }
}

package a72;

import androidx.compose.foundation.layout.InterfaceC2006f1;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;

/* compiled from: PropertyTypesGridConfiguration.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ8\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0014\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b \u0010\u0012¨\u0006\""}, m122960d2 = {"La72/i;", "", "Landroidx/compose/foundation/layout/f1;", "paddingValues", "Ll2/h;", "gridItemsPadding", "", "showBackButton", "", "gridSpan", "<init>", "(Landroidx/compose/foundation/layout/f1;FZILkotlin/jvm/internal/DefaultConstructorMarker;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/layout/f1;FZI)La72/i;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Landroidx/compose/foundation/layout/f1;", "e", "()Landroidx/compose/foundation/layout/f1;", "b", "F", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()F", "Z", PhoneLaunchActivity.TAG, "()Z", "d", "I", "global-navigation_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: a72.i, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class PropertyTypesGridConfiguration {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final InterfaceC2006f1 paddingValues;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final float gridItemsPadding;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean showBackButton;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final int gridSpan;

    public /* synthetic */ PropertyTypesGridConfiguration(InterfaceC2006f1 interfaceC2006f1, float f14, boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC2006f1, f14, z14, i14);
    }

    /* renamed from: b */
    public static /* synthetic */ PropertyTypesGridConfiguration m914b(PropertyTypesGridConfiguration propertyTypesGridConfiguration, InterfaceC2006f1 interfaceC2006f1, float f14, boolean z14, int i14, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            interfaceC2006f1 = propertyTypesGridConfiguration.paddingValues;
        }
        if ((i15 & 2) != 0) {
            f14 = propertyTypesGridConfiguration.gridItemsPadding;
        }
        if ((i15 & 4) != 0) {
            z14 = propertyTypesGridConfiguration.showBackButton;
        }
        if ((i15 & 8) != 0) {
            i14 = propertyTypesGridConfiguration.gridSpan;
        }
        return propertyTypesGridConfiguration.m915a(interfaceC2006f1, f14, z14, i14);
    }

    @NotNull
    /* renamed from: a */
    public final PropertyTypesGridConfiguration m915a(@NotNull InterfaceC2006f1 paddingValues, float gridItemsPadding, boolean showBackButton, int gridSpan) {
        Intrinsics.checkNotNullParameter(paddingValues, "paddingValues");
        return new PropertyTypesGridConfiguration(paddingValues, gridItemsPadding, showBackButton, gridSpan, null);
    }

    /* renamed from: c, reason: from getter */
    public final float getGridItemsPadding() {
        return this.gridItemsPadding;
    }

    /* renamed from: d, reason: from getter */
    public final int getGridSpan() {
        return this.gridSpan;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final InterfaceC2006f1 getPaddingValues() {
        return this.paddingValues;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PropertyTypesGridConfiguration)) {
            return false;
        }
        PropertyTypesGridConfiguration propertyTypesGridConfiguration = (PropertyTypesGridConfiguration) other;
        return Intrinsics.m123810e(this.paddingValues, propertyTypesGridConfiguration.paddingValues) && C42759h.m134764r(this.gridItemsPadding, propertyTypesGridConfiguration.gridItemsPadding) && this.showBackButton == propertyTypesGridConfiguration.showBackButton && this.gridSpan == propertyTypesGridConfiguration.gridSpan;
    }

    /* renamed from: f, reason: from getter */
    public final boolean getShowBackButton() {
        return this.showBackButton;
    }

    public int hashCode() {
        return (((((this.paddingValues.hashCode() * 31) + C42759h.m134765t(this.gridItemsPadding)) * 31) + Boolean.hashCode(this.showBackButton)) * 31) + Integer.hashCode(this.gridSpan);
    }

    @NotNull
    public String toString() {
        return "PropertyTypesGridConfiguration(paddingValues=" + this.paddingValues + ", gridItemsPadding=" + C42759h.m134766u(this.gridItemsPadding) + ", showBackButton=" + this.showBackButton + ", gridSpan=" + this.gridSpan + ")";
    }

    public PropertyTypesGridConfiguration(InterfaceC2006f1 paddingValues, float f14, boolean z14, int i14) {
        Intrinsics.checkNotNullParameter(paddingValues, "paddingValues");
        this.paddingValues = paddingValues;
        this.gridItemsPadding = f14;
        this.showBackButton = z14;
        this.gridSpan = i14;
    }
}

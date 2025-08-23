package t23;

import androidx.recyclerview.widget.RecyclerView;
import com.expedia.android.design.component.typography.UDSTypographyViewModel;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import j23.AbstractC36062d;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGHorizontalContainerViewModel.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0010\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0014\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R!\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001e\u001a\u0004\b\u0016\u0010\u001fR\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u0018\u0010 \u001a\u0004\b\u001a\u0010!¨\u0006\""}, m122960d2 = {"Lt23/a;", "", "", "Lj23/d;", "items", "Landroidx/recyclerview/widget/RecyclerView$o;", "itemDecoration", "", "equalizeViewsToWidthOfScreen", "Lcom/expedia/android/design/component/typography/UDSTypographyViewModel;", "errorMessageViewModel", "<init>", "(Ljava/util/List;Landroidx/recyclerview/widget/RecyclerView$o;ZLcom/expedia/android/design/component/typography/UDSTypographyViewModel;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "d", "()Ljava/util/List;", "b", "Landroidx/recyclerview/widget/RecyclerView$o;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Landroidx/recyclerview/widget/RecyclerView$o;", "Z", "()Z", "Lcom/expedia/android/design/component/typography/UDSTypographyViewModel;", "()Lcom/expedia/android/design/component/typography/UDSTypographyViewModel;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: t23.a, reason: from toString */
/* loaded from: classes3.dex */
public final /* data */ class EGHorizontalContainerViewModel {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<AbstractC36062d<?>> items;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final RecyclerView.AbstractC4677o itemDecoration;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean equalizeViewsToWidthOfScreen;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final UDSTypographyViewModel errorMessageViewModel;

    /* JADX WARN: Multi-variable type inference failed */
    public EGHorizontalContainerViewModel(@NotNull List<? extends AbstractC36062d<?>> items, @NotNull RecyclerView.AbstractC4677o itemDecoration, boolean z14, UDSTypographyViewModel uDSTypographyViewModel) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(itemDecoration, "itemDecoration");
        this.items = items;
        this.itemDecoration = itemDecoration;
        this.equalizeViewsToWidthOfScreen = z14;
        this.errorMessageViewModel = uDSTypographyViewModel;
    }

    /* renamed from: a, reason: from getter */
    public final boolean getEqualizeViewsToWidthOfScreen() {
        return this.equalizeViewsToWidthOfScreen;
    }

    /* renamed from: b, reason: from getter */
    public final UDSTypographyViewModel getErrorMessageViewModel() {
        return this.errorMessageViewModel;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final RecyclerView.AbstractC4677o getItemDecoration() {
        return this.itemDecoration;
    }

    @NotNull
    /* renamed from: d */
    public final List<AbstractC36062d<?>> m223305d() {
        return this.items;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGHorizontalContainerViewModel)) {
            return false;
        }
        EGHorizontalContainerViewModel eGHorizontalContainerViewModel = (EGHorizontalContainerViewModel) other;
        return Intrinsics.m123810e(this.items, eGHorizontalContainerViewModel.items) && Intrinsics.m123810e(this.itemDecoration, eGHorizontalContainerViewModel.itemDecoration) && this.equalizeViewsToWidthOfScreen == eGHorizontalContainerViewModel.equalizeViewsToWidthOfScreen && Intrinsics.m123810e(this.errorMessageViewModel, eGHorizontalContainerViewModel.errorMessageViewModel);
    }

    public int hashCode() {
        int iHashCode = ((((this.items.hashCode() * 31) + this.itemDecoration.hashCode()) * 31) + Boolean.hashCode(this.equalizeViewsToWidthOfScreen)) * 31;
        UDSTypographyViewModel uDSTypographyViewModel = this.errorMessageViewModel;
        return iHashCode + (uDSTypographyViewModel == null ? 0 : uDSTypographyViewModel.hashCode());
    }

    @NotNull
    public String toString() {
        return "EGHorizontalContainerViewModel(items=" + this.items + ", itemDecoration=" + this.itemDecoration + ", equalizeViewsToWidthOfScreen=" + this.equalizeViewsToWidthOfScreen + ", errorMessageViewModel=" + this.errorMessageViewModel + ")";
    }

    public /* synthetic */ EGHorizontalContainerViewModel(List list, RecyclerView.AbstractC4677o abstractC4677o, boolean z14, UDSTypographyViewModel uDSTypographyViewModel, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, abstractC4677o, z14, (i14 & 8) != 0 ? null : uDSTypographyViewModel);
    }
}

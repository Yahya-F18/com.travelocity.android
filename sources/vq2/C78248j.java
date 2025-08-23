package vq2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p497oy.LodgingPriceSection;
import re.CompareRemoveRowFragment;
import re.CompareViewRowFragment;

/* compiled from: TableFooterDataSource.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0011\u001a\u0004\b\r\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lvq2/j;", "", "Loy/v8;", "priceSection", "Lre/jj;", "viewButton", "Lre/ti;", "removeButton", "<init>", "(Loy/v8;Lre/jj;Lre/ti;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Loy/v8;", "()Loy/v8;", "b", "Lre/jj;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lre/jj;", "Lre/ti;", "()Lre/ti;", "shopping-compare_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: vq2.j */
/* loaded from: classes2.dex */
public final class C78248j {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final LodgingPriceSection priceSection;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final CompareViewRowFragment viewButton;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final CompareRemoveRowFragment removeButton;

    public C78248j(@NotNull LodgingPriceSection priceSection, @NotNull CompareViewRowFragment viewButton, @NotNull CompareRemoveRowFragment removeButton) {
        Intrinsics.checkNotNullParameter(priceSection, "priceSection");
        Intrinsics.checkNotNullParameter(viewButton, "viewButton");
        Intrinsics.checkNotNullParameter(removeButton, "removeButton");
        this.priceSection = priceSection;
        this.viewButton = viewButton;
        this.removeButton = removeButton;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final LodgingPriceSection getPriceSection() {
        return this.priceSection;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final CompareRemoveRowFragment getRemoveButton() {
        return this.removeButton;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final CompareViewRowFragment getViewButton() {
        return this.viewButton;
    }
}

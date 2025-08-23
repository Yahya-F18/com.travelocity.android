package e33;

import com.expedia.android.design.component.dateRange.UDSDateRange;
import com.expedia.android.design.component.dateRange.UDSDateRangeViewModel;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import j23.AbstractC36073o;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGFlexViewHolder.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Le33/a;", "Lj23/o;", "Lcom/expedia/android/design/component/dateRange/UDSDateRangeViewModel;", "Lcom/expedia/android/design/component/dateRange/UDSDateRange;", "view", "<init>", "(Lcom/expedia/android/design/component/dateRange/UDSDateRange;)V", "viewModel", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lcom/expedia/android/design/component/dateRange/UDSDateRangeViewModel;)V", "d", "Lcom/expedia/android/design/component/dateRange/UDSDateRange;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: e33.a */
/* loaded from: classes3.dex */
public final class C23918a extends AbstractC36073o<UDSDateRangeViewModel> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final UDSDateRange view;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C23918a(@NotNull UDSDateRange view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.view = view;
    }

    @Override // j23.AbstractC36073o
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public void mo616b(@NotNull UDSDateRangeViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.view.setViewModel(viewModel);
    }
}

package t23;

import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.expedia.android.design.component.typography.UDSTypographyView;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import j23.AbstractC36062d;
import j23.AbstractC36073o;
import j23.C36070l;
import java.util.List;
import kotlin.C7545j;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HorizontalContainerViewHolder.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B'\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0014\u001a\u00020\u000e2\u0010\u0010\u0013\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00120\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0018R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0019R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lt23/c;", "Lj23/o;", "Lt23/a;", "Landroid/view/View;", "container", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Lcom/expedia/android/design/component/typography/UDSTypographyView;", "errorTypography", "Lj23/l;", "adapter", "<init>", "(Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Lcom/expedia/android/design/component/typography/UDSTypographyView;Lj23/l;)V", "viewModel", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lt23/a;)V", "", "Lj23/d;", "items", "d", "(Ljava/util/List;)V", "e", "()V", "Landroidx/recyclerview/widget/RecyclerView;", "Lcom/expedia/android/design/component/typography/UDSTypographyView;", PhoneLaunchActivity.TAG, "Lj23/l;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: t23.c */
/* loaded from: classes3.dex */
public final class C71395c extends AbstractC36073o<EGHorizontalContainerViewModel> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final RecyclerView recyclerView;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final UDSTypographyView errorTypography;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final C36070l adapter;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C71395c(@NotNull View container, @NotNull RecyclerView recyclerView, @NotNull UDSTypographyView errorTypography, @NotNull C36070l adapter) {
        super(container);
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(errorTypography, "errorTypography");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        this.recyclerView = recyclerView;
        this.errorTypography = errorTypography;
        this.adapter = adapter;
    }

    @Override // j23.AbstractC36073o
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public void mo616b(@NotNull EGHorizontalContainerViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        C7545j.m31529a(this.recyclerView);
        this.recyclerView.addItemDecoration(viewModel.getItemDecoration());
        List<AbstractC36062d<?>> listM223305d = viewModel.m223305d();
        if (viewModel.getEqualizeViewsToWidthOfScreen()) {
            m223308d(listM223305d);
        } else {
            m223309e();
        }
        if (viewModel.getErrorMessageViewModel() != null) {
            this.errorTypography.setViewModel(viewModel.getErrorMessageViewModel());
            this.errorTypography.setVisibility(0);
        } else {
            this.errorTypography.setVisibility(8);
        }
        this.adapter.submitList(listM223305d);
    }

    /* renamed from: d */
    public final void m223308d(List<? extends AbstractC36062d<?>> items) {
        RecyclerView recyclerView = this.recyclerView;
        recyclerView.setLayoutManager(new GridLayoutManager(recyclerView.getContext(), items.isEmpty() ? 1 : items.size()));
    }

    /* renamed from: e */
    public final void m223309e() {
        RecyclerView recyclerView = this.recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
    }
}

package b53;

import android.view.View;
import androidx.recyclerview.widget.AbstractC4708n;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import j23.AbstractC36062d;
import j23.AbstractC36073o;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGTypographyColumnViewHolder.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BG\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u001a\u0010\u0007\u001a\u0016\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0006\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0005\u0012\u001a\u0010\b\u001a\u0016\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0006\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0005¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eR(\u0010\u0007\u001a\u0016\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0006\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R(\u0010\b\u001a\u0016\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0006\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010¨\u0006\u0012"}, m122960d2 = {"Lb53/b;", "Lj23/o;", "Lb53/d;", "Landroid/view/View;", "view", "Landroidx/recyclerview/widget/n;", "Lj23/d;", "leftColumnAdapter", "rightColumnAdapter", "<init>", "(Landroid/view/View;Landroidx/recyclerview/widget/n;Landroidx/recyclerview/widget/n;)V", "viewModel", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lb53/d;)V", "d", "Landroidx/recyclerview/widget/n;", "e", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: b53.b */
/* loaded from: classes3.dex */
public final class C6045b extends AbstractC36073o<InterfaceC6047d> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final AbstractC4708n<AbstractC36062d<?>, AbstractC36073o<?>> leftColumnAdapter;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final AbstractC4708n<AbstractC36062d<?>, AbstractC36073o<?>> rightColumnAdapter;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6045b(@NotNull View view, @NotNull AbstractC4708n<AbstractC36062d<?>, AbstractC36073o<?>> leftColumnAdapter, @NotNull AbstractC4708n<AbstractC36062d<?>, AbstractC36073o<?>> rightColumnAdapter) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(leftColumnAdapter, "leftColumnAdapter");
        Intrinsics.checkNotNullParameter(rightColumnAdapter, "rightColumnAdapter");
        this.leftColumnAdapter = leftColumnAdapter;
        this.rightColumnAdapter = rightColumnAdapter;
    }

    @Override // j23.AbstractC36073o
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public void mo616b(@NotNull InterfaceC6047d viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.leftColumnAdapter.submitList(viewModel.getLeftColumnViewModels());
        this.rightColumnAdapter.submitList(viewModel.getRightColumnViewModels());
    }
}

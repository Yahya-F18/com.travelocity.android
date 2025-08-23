package d33;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.egcomponents.C9494R;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutFlexElement;
import com.google.android.flexbox.C18788d;
import com.google.android.flexbox.FlexboxLayoutManager;
import j23.AbstractC36073o;
import j23.C36070l;
import kotlin.C7545j;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p005a3.C0149a;

/* compiled from: EGFlexContainerViewHolder.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Ld33/b;", "Lj23/o;", "Ld33/d;", "Landroidx/recyclerview/widget/RecyclerView;", "view", "Lj23/l;", "adapter", "<init>", "(Landroidx/recyclerview/widget/RecyclerView;Lj23/l;)V", "viewModel", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ld33/d;)V", "", LayoutFlexElement.JSON_PROPERTY_DIRECTION, "d", "(I)V", "Landroidx/recyclerview/widget/RecyclerView;", "e", "Lj23/l;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: d33.b */
/* loaded from: classes3.dex */
public final class C21234b extends AbstractC36073o<InterfaceC21236d> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final RecyclerView view;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final C36070l adapter;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21234b(@NotNull RecyclerView view, @NotNull C36070l adapter) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        this.view = view;
        this.adapter = adapter;
    }

    @Override // j23.AbstractC36073o
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public void mo616b(@NotNull InterfaceC21236d viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        RecyclerView recyclerView = this.view;
        FlexboxLayoutManager flexboxLayoutManager = new FlexboxLayoutManager(this.view.getContext(), viewModel.getDirection(), viewModel.getWrap());
        flexboxLayoutManager.m49601V(viewModel.getAlignItems());
        flexboxLayoutManager.m49604Y(viewModel.getJustifyContent());
        m62383d(viewModel.getDirection());
        recyclerView.setLayoutManager(flexboxLayoutManager);
        this.adapter.submitList(viewModel.getItems());
    }

    /* renamed from: d */
    public final void m62383d(int direction) {
        Context context = this.view.getContext();
        C18788d c18788d = new C18788d(context);
        Pair pair = (direction == 0 || direction == 1) ? new Pair(2, Integer.valueOf(C9494R.drawable.flex_container_vertical_decoration)) : new Pair(1, Integer.valueOf(C9494R.drawable.flex_container_horizontal_decoration));
        int iIntValue = ((Number) pair.m122967a()).intValue();
        int iIntValue2 = ((Number) pair.m122968b()).intValue();
        c18788d.setOrientation(iIntValue);
        c18788d.setDrawable(C0149a.getDrawable(context, iIntValue2));
        RecyclerView recyclerView = this.view;
        C7545j.m31529a(recyclerView);
        recyclerView.addItemDecoration(c18788d);
    }
}

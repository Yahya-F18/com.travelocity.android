package j23;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import kotlin.C7543h;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGCItemDecoration.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lj23/e;", "Landroidx/recyclerview/widget/RecyclerView$o;", "Lj23/f;", "spacer", "<init>", "(Lj23/f;)V", "Landroid/graphics/Rect;", "outRect", "Landroid/view/View;", "view", "Landroidx/recyclerview/widget/RecyclerView;", LocalState.JSON_PROPERTY_PARENT, "Landroidx/recyclerview/widget/RecyclerView$a0;", "state", "", "getItemOffsets", "(Landroid/graphics/Rect;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$a0;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lj23/f;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: j23.e */
/* loaded from: classes3.dex */
public final class C36063e extends RecyclerView.AbstractC4677o {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC36064f spacer;

    public C36063e(@NotNull InterfaceC36064f spacer) {
        Intrinsics.checkNotNullParameter(spacer, "spacer");
        this.spacer = spacer;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4677o
    public void getItemOffsets(@NotNull Rect outRect, @NotNull View view, @NotNull RecyclerView parent, @NotNull RecyclerView.C4659a0 state) {
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        int childAdapterPosition = parent.getChildAdapterPosition(view);
        RecyclerView.AbstractC4670h adapter = parent.getAdapter();
        if (adapter == null || childAdapterPosition < 0 || childAdapterPosition >= adapter.getItemCount()) {
            outRect.set(0, 0, 0, 0);
            return;
        }
        EnumC36065g enumC36065gM31526a = null;
        if (childAdapterPosition > 0) {
            int itemViewType = adapter.getItemViewType(childAdapterPosition - 1);
            C7543h c7543h = C7543h.f38867a;
            if (c7543h.m31527b(itemViewType)) {
                enumC36065gM31526a = c7543h.m31526a(itemViewType);
            }
        }
        EnumC36065g enumC36065g = enumC36065gM31526a;
        int itemViewType2 = adapter.getItemViewType(childAdapterPosition);
        C7543h c7543h2 = C7543h.f38867a;
        if (!c7543h2.m31527b(itemViewType2)) {
            outRect.set(0, 0, 0, 0);
        } else {
            this.spacer.getItemOffsets(outRect, c7543h2.m31526a(itemViewType2), childAdapterPosition, adapter.getItemCount(), enumC36065g);
        }
    }
}

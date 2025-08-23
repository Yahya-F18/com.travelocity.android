package r23;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import ju3.C38171b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p423m3.C46047i1;

/* compiled from: PeekItemDecoration.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u000f\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0014\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Lr23/f;", "Landroidx/recyclerview/widget/RecyclerView$o;", "<init>", "()V", "Landroid/graphics/Rect;", "outRect", "Landroid/view/View;", "view", "Landroidx/recyclerview/widget/RecyclerView;", LocalState.JSON_PROPERTY_PARENT, "Landroidx/recyclerview/widget/RecyclerView$a0;", "state", "", "getItemOffsets", "(Landroid/graphics/Rect;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$a0;)V", "d", "(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/View;)V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "maxHeight", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: r23.f */
/* loaded from: classes3.dex */
public final class C63604f extends RecyclerView.AbstractC4677o {

    /* renamed from: a, reason: from kotlin metadata */
    public int maxHeight;

    /* renamed from: c */
    public static final void m198039c(C63604f c63604f, RecyclerView recyclerView, View view) {
        c63604f.m198041d(recyclerView, view);
    }

    /* renamed from: e */
    public static final void m198040e(View view, View view2, C63604f c63604f) {
        View childAt;
        ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
        if (viewGroup != null && (childAt = viewGroup.getChildAt(0)) != null) {
            c63604f.maxHeight = Math.max(childAt.getHeight(), c63604f.maxHeight);
        }
        ViewGroup viewGroup2 = (ViewGroup) view2;
        if (viewGroup2.getLayoutParams().height < c63604f.maxHeight) {
            viewGroup2.getLayoutParams().height = c63604f.maxHeight;
            viewGroup2.requestLayout();
        }
    }

    /* renamed from: d */
    public final void m198041d(@NotNull RecyclerView parent, @NotNull final View view) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(view, "view");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.width = parent.getWidth() - C38171b.m114355d(parent.getContext().getResources().getDimension(C18515R.dimen.spacing__4x) * 5);
        view.setLayoutParams(layoutParams);
        for (final View view2 : C46047i1.m145298a(parent)) {
            if (view2 instanceof ViewGroup) {
                view2.post(new Runnable() { // from class: r23.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        C63604f.m198040e(view, view2, this);
                    }
                });
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4677o
    public void getItemOffsets(@NotNull Rect outRect, @NotNull final View view, @NotNull final RecyclerView parent, @NotNull RecyclerView.C4659a0 state) {
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        view.post(new Runnable() { // from class: r23.d
            @Override // java.lang.Runnable
            public final void run() {
                C63604f.m198039c(this.f253786d, parent, view);
            }
        });
    }
}

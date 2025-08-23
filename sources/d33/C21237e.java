package d33;

import android.view.View;
import androidx.compose.p019ui.platform.AbstractComposeView;
import androidx.compose.p019ui.platform.C3497m0;
import androidx.compose.p019ui.platform.C3510o3;
import androidx.compose.runtime.Recomposer;
import androidx.recyclerview.widget.C4702h;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.flexbox.FlexboxLayoutManager;
import j23.AbstractC36062d;
import j23.AbstractC36073o;
import j23.C36070l;
import kotlin.C7542g;
import kotlin.InterfaceC7554s;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlexEGComponentsRecyclerViewAdapter.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001\u0017B'\u0012\u0012\b\u0002\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\u000e\u001a\u00020\r2\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, m122960d2 = {"Ld33/e;", "Lj23/l;", "Landroidx/recyclerview/widget/h$f;", "Lj23/d;", "diffCallback", "Lc53/s;", "onBindEGCItemListener", "<init>", "(Landroidx/recyclerview/widget/h$f;Lc53/s;)V", "Lj23/o;", "holder", "", "position", "", "d", "(Lj23/o;I)V", "Landroidx/compose/ui/platform/AbstractComposeView;", "view", "i", "(Landroidx/compose/ui/platform/AbstractComposeView;)V", "Landroid/view/View;", "j", "(Landroid/view/View;I)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: d33.e */
/* loaded from: classes3.dex */
public final class C21237e extends C36070l {
    public /* synthetic */ C21237e(C4702h.f fVar, InterfaceC7554s interfaceC7554s, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? C7542g.f38866a : fVar, (i14 & 2) != 0 ? null : interfaceC7554s);
    }

    @Override // j23.C36070l, androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    /* renamed from: d */
    public void onBindViewHolder(@NotNull AbstractC36073o<?> holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        View itemView = holder.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        m62387j(itemView, position);
        if (itemView instanceof AbstractComposeView) {
            m62386i((AbstractComposeView) itemView);
        }
        super.onBindViewHolder(holder, position);
    }

    /* renamed from: i */
    public final void m62386i(AbstractComposeView view) {
        if (view.isAttachedToWindow() || C3510o3.m15196f(view) != null) {
            view = null;
        }
        if (view != null) {
            C3510o3.m15199i(view, new Recomposer(C3497m0.INSTANCE.m15155a()));
        }
    }

    /* renamed from: j */
    public final void m62387j(View view, int position) {
        Object viewModel = getItem(position).getViewModel();
        if (viewModel instanceof InterfaceC21233a) {
            FlexboxLayoutManager.LayoutParams layoutParams = new FlexboxLayoutManager.LayoutParams(-2, -2);
            Float grow = ((InterfaceC21233a) viewModel).getGrow();
            layoutParams.m49621e(grow != null ? grow.floatValue() : 0.0f);
            view.setLayoutParams(layoutParams);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21237e(@NotNull C4702h.f<AbstractC36062d<?>> diffCallback, InterfaceC7554s interfaceC7554s) {
        super(diffCallback, interfaceC7554s);
        Intrinsics.checkNotNullParameter(diffCallback, "diffCallback");
    }
}

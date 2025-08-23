package f33;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.C4702h;
import androidx.recyclerview.widget.RecyclerView;
import com.egcomponents.C9494R;
import com.expedia.android.design.C9671R;
import com.expedia.android.design.component.UDSFlexPillList;
import com.expedia.bookings.utils.SpaceDecoration;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import j23.AbstractC36062d;
import j23.C36059a;
import j23.C36070l;
import j23.InterfaceC36074p;
import kotlin.C7538e;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGFlexPillListViewHolderFactory.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J)\u0010\n\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0010\u0010\t\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lf33/b;", "Lj23/p;", "Lf33/a;", "<init>", "()V", "Landroid/view/ViewGroup;", LocalState.JSON_PROPERTY_PARENT, "Landroidx/recyclerview/widget/h$f;", "Lj23/d;", "diffCallback", "b", "(Landroid/view/ViewGroup;Landroidx/recyclerview/widget/h$f;)Lf33/a;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: f33.b */
/* loaded from: classes3.dex */
public final class C26332b implements InterfaceC36074p<C26331a> {

    /* renamed from: a */
    @NotNull
    public static final C26332b f95724a = new C26332b();

    @Override // j23.InterfaceC36074p
    @NotNull
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C26331a mo624a(@NotNull ViewGroup parent, @NotNull C4702h.f<AbstractC36062d<?>> diffCallback) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(diffCallback, "diffCallback");
        View viewInflate = C7538e.f38854a.inflate(C9494R.layout.flex_pill_list, parent, false);
        Intrinsics.m123813h(viewInflate, "null cannot be cast to non-null type com.expedia.android.design.component.UDSFlexPillList");
        UDSFlexPillList uDSFlexPillList = (UDSFlexPillList) viewInflate;
        C36070l c36070lMo62390a = C36059a.f138182a.mo62390a(diffCallback);
        RecyclerView recyclerView = (RecyclerView) uDSFlexPillList.findViewById(C9671R.id.flex_pill_list);
        recyclerView.setAdapter(c36070lMo62390a);
        Resources resources = parent.getContext().getResources();
        recyclerView.addItemDecoration(new SpaceDecoration(0, 0, resources.getDimensionPixelSize(C18515R.dimen.pill__spacing_outer_right), resources.getDimensionPixelSize(C18515R.dimen.pill__spacing_outer_right), 0, 0, 0, 0, 243, null));
        return new C26331a(uDSFlexPillList, c36070lMo62390a);
    }
}

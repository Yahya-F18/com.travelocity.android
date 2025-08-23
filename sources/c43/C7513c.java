package c43;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.C4702h;
import androidx.recyclerview.widget.RecyclerView;
import com.egcomponents.C9494R;
import com.expedia.android.design.C9671R;
import com.expedia.android.design.component.UDSPillList;
import com.expedia.bookings.utils.SpaceDecoration;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import j23.AbstractC36062d;
import j23.C36059a;
import j23.C36070l;
import j23.InterfaceC36074p;
import kotlin.C7538e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGPillListViewHolderFactory.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J)\u0010\n\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0010\u0010\t\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lc43/c;", "Lj23/p;", "Lc43/a;", "<init>", "()V", "Landroid/view/ViewGroup;", LocalState.JSON_PROPERTY_PARENT, "Landroidx/recyclerview/widget/h$f;", "Lj23/d;", "diffCallback", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroid/view/ViewGroup;Landroidx/recyclerview/widget/h$f;)Lc43/a;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: c43.c */
/* loaded from: classes3.dex */
public final class C7513c implements InterfaceC36074p<C7511a> {

    /* renamed from: a */
    @NotNull
    public static final C7513c f38782a = new C7513c();

    /* renamed from: d */
    public static final Unit m31455d(RecyclerView recyclerView) {
        recyclerView.scrollToPosition(0);
        return Unit.f159932a;
    }

    @Override // j23.InterfaceC36074p
    @NotNull
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public C7511a mo624a(@NotNull ViewGroup parent, @NotNull C4702h.f<AbstractC36062d<?>> diffCallback) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(diffCallback, "diffCallback");
        View viewInflate = C7538e.f38854a.inflate(C9494R.layout.pill_list, parent, false);
        Intrinsics.m123813h(viewInflate, "null cannot be cast to non-null type com.expedia.android.design.component.UDSPillList");
        UDSPillList uDSPillList = (UDSPillList) viewInflate;
        C36070l c36070lMo62390a = C36059a.f138182a.mo62390a(diffCallback);
        final RecyclerView recyclerView = (RecyclerView) uDSPillList.findViewById(C9671R.id.uds_pill_list);
        recyclerView.setAdapter(c36070lMo62390a);
        Resources resources = parent.getContext().getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(C18515R.dimen.pill__spacing_outer_right);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(C18515R.dimen.spacing__2x);
        recyclerView.addItemDecoration(new SpaceDecoration(dimensionPixelSize, 0, 0, 0, dimensionPixelSize2, 0, dimensionPixelSize2, 0, 174, null));
        c36070lMo62390a.m107947h(new Function0() { // from class: c43.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C7513c.m31455d(recyclerView);
            }
        });
        return new C7511a(uDSPillList, c36070lMo62390a);
    }
}

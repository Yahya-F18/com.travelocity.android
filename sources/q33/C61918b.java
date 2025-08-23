package q33;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.C4702h;
import androidx.recyclerview.widget.RecyclerView;
import com.egcomponents.C9494R;
import com.expedia.bookings.utils.SpaceDecoration;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import j23.AbstractC36062d;
import j23.C36061c;
import j23.C36079u;
import j23.InterfaceC36074p;
import kotlin.C7538e;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGImageTopCardViewHolderFactory.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J)\u0010\n\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0010\u0010\t\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lq33/b;", "Lj23/p;", "Lq33/a;", "<init>", "()V", "Landroid/view/ViewGroup;", LocalState.JSON_PROPERTY_PARENT, "Landroidx/recyclerview/widget/h$f;", "Lj23/d;", "diffCallback", "b", "(Landroid/view/ViewGroup;Landroidx/recyclerview/widget/h$f;)Lq33/a;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: q33.b */
/* loaded from: classes3.dex */
public final class C61918b implements InterfaceC36074p<C61917a> {

    /* renamed from: a */
    @NotNull
    public static final C61918b f246203a = new C61918b();

    @Override // j23.InterfaceC36074p
    @NotNull
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C61917a mo624a(@NotNull ViewGroup parent, @NotNull C4702h.f<AbstractC36062d<?>> diffCallback) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(diffCallback, "diffCallback");
        View viewInflate = C7538e.f38854a.inflate(C9494R.layout.image_top_card, parent, false);
        C36079u c36079uMo107863h = C36061c.f138188a.mo107863h(C9494R.layout.top_card_secondary_text_view);
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(C9494R.id.image_top_card_secondary_text_recyclerview);
        recyclerView.setAdapter(c36079uMo107863h);
        recyclerView.addItemDecoration(new SpaceDecoration(0, viewInflate.getContext().getResources().getDimensionPixelSize(C18515R.dimen.spacing__1x), 0, 0, 0, 0, 0, 0, 253, null));
        View viewFindViewById = viewInflate.findViewById(C9494R.id.image_top_card_imageview);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        View viewFindViewById2 = viewInflate.findViewById(C9494R.id.image_top_card_primary_textview);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        return new C61917a(viewInflate, (ImageView) viewFindViewById, (TextView) viewFindViewById2, c36079uMo107863h);
    }
}

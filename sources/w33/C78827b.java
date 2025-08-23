package w33;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.C4702h;
import com.egcomponents.C9494R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import com.google.android.gms.maps.MapView;
import j23.AbstractC36062d;
import j23.InterfaceC36074p;
import kotlin.C7538e;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGFlightPathMapViewHolderFactory.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J)\u0010\n\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0010\u0010\t\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lw33/b;", "Lj23/p;", "Lw33/e;", "<init>", "()V", "Landroid/view/ViewGroup;", LocalState.JSON_PROPERTY_PARENT, "Landroidx/recyclerview/widget/h$f;", "Lj23/d;", "diffCallback", "b", "(Landroid/view/ViewGroup;Landroidx/recyclerview/widget/h$f;)Lw33/e;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: w33.b */
/* loaded from: classes3.dex */
public final class C78827b implements InterfaceC36074p<C78830e> {

    /* renamed from: a */
    @NotNull
    public static final C78827b f323487a = new C78827b();

    @Override // j23.InterfaceC36074p
    @NotNull
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C78830e mo624a(@NotNull ViewGroup parent, @NotNull C4702h.f<AbstractC36062d<?>> diffCallback) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(diffCallback, "diffCallback");
        View viewInflate = C7538e.f38854a.inflate(C9494R.layout.eg_flight_mapview_lite, parent, false);
        View viewFindViewById = viewInflate.findViewById(C9494R.id.eg_map_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        return new C78830e(viewInflate, (MapView) viewFindViewById);
    }
}

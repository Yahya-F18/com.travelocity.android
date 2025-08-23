package l43;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.C4702h;
import com.egcomponents.C9494R;
import com.expedia.android.design.component.UDSCardView;
import com.expediagroup.egds.components.core.views.EGDSIconSpotlightView;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import j23.AbstractC36062d;
import j23.InterfaceC36074p;
import kotlin.C7538e;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGSlimCardViewHolderFactory.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J)\u0010\n\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0010\u0010\t\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Ll43/b;", "Lj23/p;", "Ll43/a;", "<init>", "()V", "Landroid/view/ViewGroup;", LocalState.JSON_PROPERTY_PARENT, "Landroidx/recyclerview/widget/h$f;", "Lj23/d;", "diffCallback", "b", "(Landroid/view/ViewGroup;Landroidx/recyclerview/widget/h$f;)Ll43/a;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: l43.b */
/* loaded from: classes3.dex */
public final class C42987b implements InterfaceC36074p<C42986a> {

    /* renamed from: a */
    @NotNull
    public static final C42987b f171364a = new C42987b();

    @Override // j23.InterfaceC36074p
    @NotNull
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C42986a mo624a(@NotNull ViewGroup parent, @NotNull C4702h.f<AbstractC36062d<?>> diffCallback) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(diffCallback, "diffCallback");
        View viewInflate = C7538e.f38854a.inflate(C9494R.layout.eg_slim_card, parent, false);
        View viewFindViewById = viewInflate.findViewById(C9494R.id.eg_slim_card_root);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        UDSCardView uDSCardView = (UDSCardView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(C9494R.id.eg_slim_card_primary_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(C9494R.id.eg_slim_card_secondary_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        TextView textView2 = (TextView) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(C9494R.id.eg_slim_card_sub_text_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        View viewFindViewById5 = viewInflate.findViewById(C9494R.id.eg_slim_card_sub_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        TextView textView3 = (TextView) viewFindViewById5;
        View viewFindViewById6 = viewInflate.findViewById(C9494R.id.eg_slim_card_sub_text_left_graphic);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        ImageView imageView = (ImageView) viewFindViewById6;
        View viewFindViewById7 = viewInflate.findViewById(C9494R.id.eg_icon_spotlight);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        EGDSIconSpotlightView eGDSIconSpotlightView = (EGDSIconSpotlightView) viewFindViewById7;
        View viewFindViewById8 = viewInflate.findViewById(C9494R.id.eg_slim_card_left_graphic);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        return new C42986a(viewInflate, uDSCardView, textView, viewFindViewById4, textView2, textView3, imageView, (ImageView) viewFindViewById8, eGDSIconSpotlightView);
    }
}

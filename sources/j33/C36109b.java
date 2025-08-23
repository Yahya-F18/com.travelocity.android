package j33;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.recyclerview.widget.C4702h;
import androidx.recyclerview.widget.RecyclerView;
import com.egcomponents.C9494R;
import com.expedia.android.design.component.UDSFullBleedImageCard;
import com.expedia.android.design.component.UDSScrim;
import com.expediagroup.egds.components.core.views.EGDSButton;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import com.google.android.flexbox.FlexboxLayout;
import j23.AbstractC36062d;
import j23.InterfaceC36074p;
import kotlin.C7538e;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGFullBleedImageCardViewHolderFactory.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J)\u0010\n\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0010\u0010\t\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lj33/b;", "Lj23/p;", "Lj33/a;", "<init>", "()V", "Landroid/view/ViewGroup;", LocalState.JSON_PROPERTY_PARENT, "Landroidx/recyclerview/widget/h$f;", "Lj23/d;", "diffCallback", "b", "(Landroid/view/ViewGroup;Landroidx/recyclerview/widget/h$f;)Lj33/a;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: j33.b */
/* loaded from: classes3.dex */
public final class C36109b implements InterfaceC36074p<C36108a> {

    /* renamed from: a */
    @NotNull
    public static final C36109b f138527a = new C36109b();

    @Override // j23.InterfaceC36074p
    @NotNull
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C36108a mo624a(@NotNull ViewGroup parent, @NotNull C4702h.f<AbstractC36062d<?>> diffCallback) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(diffCallback, "diffCallback");
        View viewInflate = C7538e.f38854a.inflate(C9494R.layout.full_bleed_image_card, parent, false);
        View viewFindViewById = viewInflate.findViewById(C9494R.id.full_bleed_primary_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(C9494R.id.full_bleed_secondary_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        TextView textView2 = (TextView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(C9494R.id.full_bleed_card);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        UDSFullBleedImageCard uDSFullBleedImageCard = (UDSFullBleedImageCard) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(C9494R.id.full_bleed_scrim);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        UDSScrim uDSScrim = (UDSScrim) viewFindViewById4;
        View viewFindViewById5 = viewInflate.findViewById(C9494R.id.eg_image_full_bleed_card_top_badge_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        FlexboxLayout flexboxLayout = (FlexboxLayout) viewFindViewById5;
        View viewFindViewById6 = viewInflate.findViewById(C9494R.id.full_bleed_timer_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        TextView textView3 = (TextView) viewFindViewById6;
        View viewFindViewById7 = viewInflate.findViewById(C9494R.id.access_timer_icon);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        ImageView imageView = (ImageView) viewFindViewById7;
        View viewFindViewById8 = viewInflate.findViewById(C9494R.id.eg_image_full_bleed_card_top_invite_button);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        EGDSButton eGDSButton = (EGDSButton) viewFindViewById8;
        View viewFindViewById9 = viewInflate.findViewById(C9494R.id.full_bleed_enriched_secondary_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        ComposeView composeView = (ComposeView) viewFindViewById9;
        View viewFindViewById10 = viewInflate.findViewById(C9494R.id.full_bleed_badge_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
        return new C36108a(viewInflate, textView, textView2, uDSFullBleedImageCard, uDSScrim, flexboxLayout, textView3, imageView, eGDSButton, composeView, (RecyclerView) viewFindViewById10);
    }
}

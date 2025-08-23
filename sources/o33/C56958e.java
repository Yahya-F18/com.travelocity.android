package o33;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.recyclerview.widget.C4702h;
import com.egcomponents.C9494R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import com.google.android.flexbox.FlexboxLayout;
import j23.AbstractC36062d;
import j23.InterfaceC36074p;
import kotlin.C7538e;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGImageSlimCardViewHolderFactory.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J)\u0010\n\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0010\u0010\t\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lo33/e;", "Lj23/p;", "Lo33/d;", "<init>", "()V", "Landroid/view/ViewGroup;", LocalState.JSON_PROPERTY_PARENT, "Landroidx/recyclerview/widget/h$f;", "Lj23/d;", "diffCallback", "b", "(Landroid/view/ViewGroup;Landroidx/recyclerview/widget/h$f;)Lo33/d;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: o33.e */
/* loaded from: classes3.dex */
public final class C56958e implements InterfaceC36074p<C56957d> {

    /* renamed from: a */
    @NotNull
    public static final C56958e f225632a = new C56958e();

    @Override // j23.InterfaceC36074p
    @NotNull
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C56957d mo624a(@NotNull ViewGroup parent, @NotNull C4702h.f<AbstractC36062d<?>> diffCallback) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(diffCallback, "diffCallback");
        View viewInflate = C7538e.f38854a.inflate(C9494R.layout.eg_image_slim_card, parent, false);
        View viewFindViewById = viewInflate.findViewById(C9494R.id.eg_image_slim_card_thumbnail);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        ImageView imageView = (ImageView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(C9494R.id.eg_image_slim_card_notifications_icon);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        ImageView imageView2 = (ImageView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(C9494R.id.eg_image_slim_card_action_icon);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        ImageView imageView3 = (ImageView) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(C9494R.id.eg_image_slim_card_action_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById4;
        View viewFindViewById5 = viewInflate.findViewById(C9494R.id.eg_image_slim_card_action_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        ViewGroup viewGroup = (ViewGroup) viewFindViewById5;
        View viewFindViewById6 = viewInflate.findViewById(C9494R.id.eg_image_slim_card_toggle_action_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        ViewGroup viewGroup2 = (ViewGroup) viewFindViewById6;
        View viewFindViewById7 = viewInflate.findViewById(C9494R.id.eg_image_slim_card_primary);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        TextView textView2 = (TextView) viewFindViewById7;
        View viewFindViewById8 = viewInflate.findViewById(C9494R.id.eg_image_slim_card_secondaries);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        ViewGroup viewGroup3 = (ViewGroup) viewFindViewById8;
        View viewFindViewById9 = viewInflate.findViewById(C9494R.id.eg_image_slim_card_badge_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        FlexboxLayout flexboxLayout = (FlexboxLayout) viewFindViewById9;
        View viewFindViewById10 = viewInflate.findViewById(C9494R.id.eg_image_slim_card_liveprice);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
        return new C56957d(viewInflate, textView2, viewGroup3, imageView, imageView3, imageView2, textView, viewGroup, viewGroup2, flexboxLayout, (ComposeView) viewFindViewById10);
    }
}

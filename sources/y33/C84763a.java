package y33;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.egcomponents.C9494R;
import com.expedia.android.design.C9671R;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.EGImageLoader;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import j23.AbstractC36073o;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n33.C53659a;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGMenuListItemViewHolder.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Ly33/a;", "Lj23/o;", "Ly33/c;", "Landroid/view/View;", "view", "<init>", "(Landroid/view/View;)V", "viewModel", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ly33/c;)V", "d", "Landroid/view/View;", "Landroid/widget/TextView;", "e", "Landroid/widget/TextView;", TextNodeElement.JSON_PROPERTY_TEXT, "Landroid/widget/ImageView;", PhoneLaunchActivity.TAG, "Landroid/widget/ImageView;", IconElement.JSON_PROPERTY_ICON, "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: y33.a */
/* loaded from: classes3.dex */
public final class C84763a extends AbstractC36073o<InterfaceViewOnClickListenerC84765c> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final View view;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final TextView text;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final ImageView icon;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C84763a(@NotNull View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.view = view;
        View viewFindViewById = view.findViewById(C9494R.id.eg_menu_list_item_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.text = (TextView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(C9494R.id.eg_menu_list_item_icon);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.icon = (ImageView) viewFindViewById2;
    }

    @Override // j23.AbstractC36073o
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public void mo616b(@NotNull InterfaceViewOnClickListenerC84765c viewModel) {
        String str;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.text.setText(viewModel.getPrimary());
        this.view.setOnClickListener(viewModel);
        String string = this.view.getContext().getString(C9671R.string.accessibility_cont_desc_role_button);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        CharSequence accessibility = viewModel.getAccessibility();
        if (accessibility != null) {
            View view = this.view;
            if (Intrinsics.m123810e(viewModel.getAccessibility(), viewModel.getPrimary())) {
                str = ((Object) accessibility) + " " + string;
            } else {
                str = ((Object) viewModel.getPrimary()) + " " + ((Object) accessibility) + " " + string;
            }
            view.setContentDescription(str);
        } else {
            this.view.setContentDescription(((Object) viewModel.getPrimary()) + " " + string);
        }
        if (viewModel.getIcon() == null) {
            this.icon.setVisibility(8);
        } else {
            EGImageLoader.DefaultImpls.load$default(C53659a.f214981a, this.icon, viewModel.getIcon(), null, null, 12, null);
            this.icon.setVisibility(0);
        }
    }
}

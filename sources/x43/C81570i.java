package x43;

import android.content.Context;
import android.view.Menu;
import android.view.View;
import android.widget.TextView;
import com.expedia.android.design.C9671R;
import com.expedia.android.design.component.UDSToolbar;
import com.expedia.android.design.extensions.TextViewExtensionsKt;
import com.expedia.bookings.data.DrawableResource;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18515R;
import j23.AbstractC36073o;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGTopViewNavViewHolder.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\n\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B'\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\t\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lx43/i;", "Lj23/o;", "Lx43/k;", "Landroid/view/View;", "view", "Lcom/expedia/android/design/component/UDSToolbar;", "toolbar", "Landroid/widget/TextView;", "primaryTextView", "secondaryTextView", "<init>", "(Landroid/view/View;Lcom/expedia/android/design/component/UDSToolbar;Landroid/widget/TextView;Landroid/widget/TextView;)V", "viewModel", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lx43/k;)V", "d", "Landroid/view/View;", "e", "Lcom/expedia/android/design/component/UDSToolbar;", PhoneLaunchActivity.TAG, "Landroid/widget/TextView;", "g", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: x43.i */
/* loaded from: classes3.dex */
public final class C81570i extends AbstractC36073o<InterfaceViewOnClickListenerC81572k> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final View view;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final UDSToolbar toolbar;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final TextView primaryTextView;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final TextView secondaryTextView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C81570i(@NotNull View view, @NotNull UDSToolbar toolbar, @NotNull TextView primaryTextView, @NotNull TextView secondaryTextView) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(toolbar, "toolbar");
        Intrinsics.checkNotNullParameter(primaryTextView, "primaryTextView");
        Intrinsics.checkNotNullParameter(secondaryTextView, "secondaryTextView");
        this.view = view;
        this.toolbar = toolbar;
        this.primaryTextView = primaryTextView;
        this.secondaryTextView = secondaryTextView;
    }

    @Override // j23.AbstractC36073o
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public void mo616b(@NotNull InterfaceViewOnClickListenerC81572k viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.view.setImportantForAccessibility(2);
        m258274d(viewModel);
        TextViewExtensionsKt.setTextAndVisibility(this.primaryTextView, viewModel.getPrimaryText());
        TextViewExtensionsKt.setTextAndVisibility(this.secondaryTextView, viewModel.getSecondaryText());
    }

    /* renamed from: d */
    public final void m258274d(InterfaceViewOnClickListenerC81572k viewModel) {
        String text;
        Context context = this.toolbar.getContext();
        DrawableResource.ResIdHolder navIcon = viewModel.getNavIcon();
        List<InterfaceViewOnClickListenerC81563b> rightActionItem = viewModel.getRightActionItem();
        if (navIcon == null && rightActionItem == null) {
            this.toolbar.setVisibility(8);
        } else {
            this.toolbar.setVisibility(0);
            this.toolbar.setNavigationOnClickListener(viewModel);
            this.toolbar.setElevation(0.0f);
            if (navIcon != null) {
                this.toolbar.getToolbarNavIcon().setImageResource(navIcon.getId());
                UDSToolbar uDSToolbar = this.toolbar;
                String contentDescription = navIcon.getContentDescription();
                if (contentDescription == null) {
                    contentDescription = context.getString(C9671R.string.toolbar_nav_icon_cont_desc);
                    Intrinsics.checkNotNullExpressionValue(contentDescription, "getString(...)");
                }
                uDSToolbar.setNavIconContentDescription(contentDescription);
            } else {
                this.toolbar.setNavIcon(null);
            }
            if (rightActionItem != null) {
                List<InterfaceViewOnClickListenerC81563b> list = rightActionItem;
                ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
                for (InterfaceViewOnClickListenerC81563b interfaceViewOnClickListenerC81563b : list) {
                    this.toolbar.getMenu().clear();
                    Menu menu = this.toolbar.getMenu();
                    if (interfaceViewOnClickListenerC81563b == null || (text = interfaceViewOnClickListenerC81563b.getText()) == null) {
                        text = "";
                    }
                    menu.add(text).setActionView(interfaceViewOnClickListenerC81563b != null ? C81562a.f337147a.mo258257a(this.toolbar, interfaceViewOnClickListenerC81563b) : null).setShowAsAction(2);
                    arrayList.add(Unit.f159932a);
                }
            }
        }
        this.toolbar.setBackgroundColor(context.getColor(C18515R.color.canvas__neutral__background_color));
    }
}

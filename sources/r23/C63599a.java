package r23;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.egcomponents.C9494R;
import com.expedia.android.design.extensions.ImageViewExtensionsKt;
import com.expedia.android.design.extensions.TextViewExtensionsKt;
import com.expedia.bookings.data.DrawableResource;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.SpaceDecoration;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18515R;
import j23.AbstractC36062d;
import j23.AbstractC36073o;
import j23.C36070l;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n33.C53661c;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGCarouselViewHolder.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B7\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0007\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0017R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Lr23/a;", "Lj23/o;", "Lr23/c;", "Landroid/view/View;", "view", "Landroid/widget/TextView;", "headerTextView", "subHeaderTextView", "Landroidx/appcompat/widget/AppCompatImageView;", "subHeaderIcon", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Lj23/l;", "adapter", "<init>", "(Landroid/view/View;Landroid/widget/TextView;Landroid/widget/TextView;Landroidx/appcompat/widget/AppCompatImageView;Landroidx/recyclerview/widget/RecyclerView;Lj23/l;)V", "viewModel", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lr23/c;)V", "d", "Landroid/view/View;", "e", "Landroid/widget/TextView;", PhoneLaunchActivity.TAG, "g", "Landroidx/appcompat/widget/AppCompatImageView;", "h", "Landroidx/recyclerview/widget/RecyclerView;", "i", "Lj23/l;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: r23.a */
/* loaded from: classes3.dex */
public final class C63599a extends AbstractC36073o<InterfaceC63601c> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final View view;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final TextView headerTextView;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final TextView subHeaderTextView;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final AppCompatImageView subHeaderIcon;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final RecyclerView recyclerView;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final C36070l adapter;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C63599a(@NotNull View view, @NotNull TextView headerTextView, @NotNull TextView subHeaderTextView, @NotNull AppCompatImageView subHeaderIcon, @NotNull RecyclerView recyclerView, @NotNull C36070l adapter) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(headerTextView, "headerTextView");
        Intrinsics.checkNotNullParameter(subHeaderTextView, "subHeaderTextView");
        Intrinsics.checkNotNullParameter(subHeaderIcon, "subHeaderIcon");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        this.view = view;
        this.headerTextView = headerTextView;
        this.subHeaderTextView = subHeaderTextView;
        this.subHeaderIcon = subHeaderIcon;
        this.recyclerView = recyclerView;
        this.adapter = adapter;
    }

    @Override // j23.AbstractC36073o
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public void mo616b(@NotNull InterfaceC63601c viewModel) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.view.setTag(viewModel.getTag());
        Resources resources = this.view.getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(C18515R.dimen.spacing__3x);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(viewModel.getStartPadding());
        Integer minHeight = viewModel.getMinHeight();
        if (minHeight != null) {
            this.recyclerView.setMinimumHeight(minHeight.intValue());
        }
        this.recyclerView.setVisibility(!viewModel.getItems().isEmpty() ? 0 : 8);
        ConstraintLayout constraintLayout = (ConstraintLayout) this.view.findViewById(C9494R.id.eg_carousel_sub_header_root);
        SpaceDecoration spaceDecoration = new SpaceDecoration(dimensionPixelSize, 0, 0, 0, dimensionPixelSize2, 0, dimensionPixelSize2, 0, 174, null);
        this.recyclerView.removeItemDecoration(spaceDecoration);
        this.recyclerView.addItemDecoration(spaceDecoration);
        if (!viewModel.getItems().isEmpty()) {
            List<AbstractC36062d<?>> items = viewModel.getItems();
            if (!(items instanceof Collection) || !items.isEmpty()) {
                Iterator<T> it = items.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (((AbstractC36062d) it.next()) instanceof AbstractC36062d.SlimCard) {
                        this.recyclerView.setMinimumHeight(0);
                        this.recyclerView.addItemDecoration(new C63604f());
                        break;
                    }
                }
            }
        }
        ViewGroup.LayoutParams layoutParams = this.headerTextView.getLayoutParams();
        Intrinsics.m123813h(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.C3708b c3708b = (ConstraintLayout.C3708b) layoutParams;
        c3708b.setMargins(dimensionPixelSize2, 0, dimensionPixelSize2, 0);
        this.headerTextView.setLayoutParams(c3708b);
        ViewGroup.LayoutParams layoutParams2 = constraintLayout.getLayoutParams();
        Intrinsics.m123813h(layoutParams2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.C3708b c3708b2 = (ConstraintLayout.C3708b) layoutParams2;
        c3708b2.setMargins(dimensionPixelSize2, resources.getDimensionPixelSize(C18515R.dimen.sizing__1x), dimensionPixelSize2, 0);
        constraintLayout.setLayoutParams(c3708b2);
        TextViewExtensionsKt.setTextAndVisibility(this.headerTextView, viewModel.getHeading());
        TextViewExtensionsKt.setTextAndVisibility(this.subHeaderTextView, viewModel.getSubHeading());
        DrawableResource subHeadingIcon = viewModel.getSubHeadingIcon();
        if (subHeadingIcon instanceof DrawableResource.UrlHolder) {
            DrawableResource.UrlHolder urlHolder = (DrawableResource.UrlHolder) subHeadingIcon;
            C53661c.f214985a.create(this.subHeaderIcon).m35227r(urlHolder.getUrl()).m35217z0(this.subHeaderIcon);
            this.subHeaderIcon.setContentDescription(urlHolder.getContentDescription());
        } else if (subHeadingIcon instanceof DrawableResource.ResIdHolder) {
            DrawableResource.ResIdHolder resIdHolder = (DrawableResource.ResIdHolder) subHeadingIcon;
            ImageViewExtensionsKt.setImageResourceAndVisibility(this.subHeaderIcon, Integer.valueOf(resIdHolder.getId()));
            this.subHeaderIcon.setContentDescription(resIdHolder.getContentDescription());
        } else {
            this.subHeaderIcon.setVisibility(8);
        }
        this.adapter.submitList(viewModel.getItems());
    }
}

package q33;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.expedia.android.design.extensions.TextViewExtensionsKt;
import com.expedia.bookings.data.DrawableResource;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.EGImageLoader;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import j23.AbstractC36073o;
import j23.C36079u;
import kotlin.C7540f;
import kotlin.InterfaceC7536d;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import n33.C53659a;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGImageTopCardViewHolder.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B'\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lq33/a;", "Lj23/o;", "Lq33/c;", "Landroid/view/View;", "view", "Landroid/widget/ImageView;", "imageView", "Landroid/widget/TextView;", "primaryTextView", "Lj23/u;", "secondaryTextAdapter", "<init>", "(Landroid/view/View;Landroid/widget/ImageView;Landroid/widget/TextView;Lj23/u;)V", "viewModel", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lq33/c;)V", "d", "Landroid/view/View;", "e", "Landroid/widget/ImageView;", PhoneLaunchActivity.TAG, "Landroid/widget/TextView;", "g", "Lj23/u;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: q33.a */
/* loaded from: classes3.dex */
public final class C61917a extends AbstractC36073o<InterfaceViewOnClickListenerC61919c> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final View view;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final ImageView imageView;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final TextView primaryTextView;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final C36079u secondaryTextAdapter;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C61917a(@NotNull View view, @NotNull ImageView imageView, @NotNull TextView primaryTextView, @NotNull C36079u secondaryTextAdapter) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        Intrinsics.checkNotNullParameter(primaryTextView, "primaryTextView");
        Intrinsics.checkNotNullParameter(secondaryTextAdapter, "secondaryTextAdapter");
        this.view = view;
        this.imageView = imageView;
        this.primaryTextView = primaryTextView;
        this.secondaryTextAdapter = secondaryTextAdapter;
    }

    @Override // j23.AbstractC36073o
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public void mo616b(@NotNull InterfaceViewOnClickListenerC61919c viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        C53659a c53659a = C53659a.f214981a;
        ImageView imageView = this.imageView;
        DrawableResource image = viewModel.getImage();
        C7540f c7540f = C7540f.f38857a;
        Context context = this.view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        EGImageLoader.DefaultImpls.load$default(c53659a, imageView, image, c7540f.create(context), null, 8, null);
        TextViewExtensionsKt.setTextAndVisibility(this.primaryTextView, viewModel.getPrimary());
        this.secondaryTextAdapter.submitList(viewModel.getSecondaries());
        this.view.setOnClickListener(viewModel);
        this.view.setTag(viewModel.getTag());
        if (viewModel instanceof InterfaceC7536d) {
            this.view.setContentDescription(((InterfaceC7536d) viewModel).getContentDescription());
        }
    }
}

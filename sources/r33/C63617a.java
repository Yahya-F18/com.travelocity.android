package r33;

import android.content.Context;
import android.content.res.Resources;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.expedia.bookings.data.DrawableResource;
import com.expedia.bookings.utils.EGImageLoader;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import e53.AbstractC24121a;
import e53.C24122b;
import j23.AbstractC36073o;
import kotlin.C7540f;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import n33.C53659a;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGImageViewHolder.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lr33/a;", "Lj23/o;", "Lr33/c;", "Landroid/widget/ImageView;", "imageView", "<init>", "(Landroid/widget/ImageView;)V", "viewModel", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lr33/c;)V", "d", "Landroid/widget/ImageView;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: r33.a */
/* loaded from: classes3.dex */
public final class C63617a extends AbstractC36073o<InterfaceViewOnClickListenerC63619c> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final ImageView imageView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C63617a(@NotNull ImageView imageView) {
        super(imageView);
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        this.imageView = imageView;
    }

    @Override // j23.AbstractC36073o
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public void mo616b(@NotNull InterfaceViewOnClickListenerC63619c viewModel) {
        boolean z14;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        AbstractC24121a height = viewModel.getHeight();
        Resources resources = this.imageView.getContext().getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        int iM71045a = C24122b.m71045a(height, resources);
        AbstractC24121a width = viewModel.getWidth();
        Resources resources2 = this.imageView.getContext().getResources();
        Intrinsics.checkNotNullExpressionValue(resources2, "getResources(...)");
        int iM71045a2 = C24122b.m71045a(width, resources2);
        ViewGroup.LayoutParams layoutParams = this.imageView.getLayoutParams();
        boolean z15 = true;
        if (layoutParams.height != iM71045a) {
            layoutParams.height = iM71045a;
            z14 = true;
        } else {
            z14 = false;
        }
        if (layoutParams.width != iM71045a2) {
            layoutParams.width = iM71045a2;
        } else {
            z15 = z14;
        }
        if (z15) {
            this.imageView.setLayoutParams(layoutParams);
        }
        C53659a c53659a = C53659a.f214981a;
        ImageView imageView = this.imageView;
        DrawableResource image = viewModel.getImage();
        C7540f c7540f = C7540f.f38857a;
        Context context = this.imageView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        EGImageLoader.DefaultImpls.load$default(c53659a, imageView, image, c7540f.create(context), null, 8, null);
        this.imageView.setTag(viewModel.getTag());
        this.imageView.setOnClickListener(viewModel);
    }
}

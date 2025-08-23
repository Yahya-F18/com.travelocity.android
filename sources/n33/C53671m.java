package n33;

import android.graphics.drawable.PictureDrawable;
import android.widget.ImageView;
import ce0.EnumC8009a;
import com.bumptech.glide.load.engine.GlideException;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import te0.InterfaceC72487f;
import ue0.AbstractC75548e;
import ue0.InterfaceC75551h;

/* compiled from: SvgSoftwareLayerSetter.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J9\u0010\r\u001a\u00020\u000b2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\u00072\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJA\u0010\u0012\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020\u00072\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Ln33/m;", "Lte0/f;", "Landroid/graphics/drawable/PictureDrawable;", "<init>", "()V", "Lcom/bumptech/glide/load/engine/GlideException;", "e", "", "model", "Lue0/h;", "target", "", "isFirstResource", "b", "(Lcom/bumptech/glide/load/engine/GlideException;Ljava/lang/Object;Lue0/h;Z)Z", "resource", "Lce0/a;", "dataSource", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroid/graphics/drawable/PictureDrawable;Ljava/lang/Object;Lue0/h;Lce0/a;Z)Z", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: n33.m */
/* loaded from: classes3.dex */
public final class C53671m implements InterfaceC72487f<PictureDrawable> {
    @Override // te0.InterfaceC72487f
    /* renamed from: b */
    public boolean mo55791b(GlideException e14, @NotNull Object model, @NotNull InterfaceC75551h<PictureDrawable> target, boolean isFirstResource) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(target, "target");
        ImageView imageViewM236768j = ((AbstractC75548e) target).m236768j();
        Intrinsics.checkNotNullExpressionValue(imageViewM236768j, "getView(...)");
        imageViewM236768j.setLayerType(0, null);
        return false;
    }

    @Override // te0.InterfaceC72487f
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean mo55790a(PictureDrawable resource, @NotNull Object model, @NotNull InterfaceC75551h<PictureDrawable> target, @NotNull EnumC8009a dataSource, boolean isFirstResource) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        ImageView imageViewM236768j = ((AbstractC75548e) target).m236768j();
        Intrinsics.checkNotNullExpressionValue(imageViewM236768j, "getView(...)");
        imageViewM236768j.setLayerType(1, null);
        return false;
    }
}

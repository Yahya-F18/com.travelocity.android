package q23;

import android.content.res.Resources;
import android.view.View;
import android.widget.FrameLayout;
import com.expedia.bookings.data.DrawableResource;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.views.EGDSButton;
import j23.AbstractC36073o;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xb3.AbstractC82436f;

/* compiled from: EGButtonViewHolder.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lq23/a;", "Lj23/o;", "Lq23/c;", "Landroid/view/View;", "view", "Lcom/expediagroup/egds/components/core/views/EGDSButton;", "button", "<init>", "(Landroid/view/View;Lcom/expediagroup/egds/components/core/views/EGDSButton;)V", "viewModel", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lq23/c;)V", "d", "Lcom/expediagroup/egds/components/core/views/EGDSButton;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: q23.a */
/* loaded from: classes3.dex */
public final class C61879a extends AbstractC36073o<InterfaceViewOnClickListenerC61881c> {

    /* renamed from: e */
    public static final int f246057e = EGDSButton.f58727n;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final EGDSButton button;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C61879a(@NotNull View view, @NotNull EGDSButton button) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(button, "button");
        this.button = button;
    }

    @Override // j23.AbstractC36073o
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public void mo616b(@NotNull InterfaceViewOnClickListenerC61881c viewModel) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.button.setLayoutParams(new FrameLayout.LayoutParams(viewModel.getWidth() == EnumC61882d.f246061e ? -2 : -1, -2, viewModel.getHorizontalAlignment()));
        this.button.setLabel(viewModel.getText());
        DrawableResource.ResIdHolder image = viewModel.getImage();
        if (image != null) {
            this.button.setIconType(new AbstractC82436f.Leading(image.getId(), image.getContentDescription()));
        } else {
            this.button.setIconType(AbstractC82436f.d.f340245d);
        }
        this.button.setEnabled(viewModel.getEnabled());
        this.button.setOnClickListener(viewModel);
    }
}

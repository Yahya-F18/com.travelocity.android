package v23;

import com.expedia.android.design.component.UDSBanner;
import com.expedia.bookings.data.DrawableResource;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import j23.AbstractC36073o;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGInlineNotificationViewHolder.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lv23/a;", "Lj23/o;", "Lv23/c;", "Lcom/expedia/android/design/component/UDSBanner;", "banner", "<init>", "(Lcom/expedia/android/design/component/UDSBanner;)V", "viewModel", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lv23/c;)V", "d", "Lcom/expedia/android/design/component/UDSBanner;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: v23.a */
/* loaded from: classes3.dex */
public final class C77208a extends AbstractC36073o<InterfaceViewOnClickListenerC77210c> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final UDSBanner banner;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C77208a(@NotNull UDSBanner banner) {
        super(banner);
        Intrinsics.checkNotNullParameter(banner, "banner");
        this.banner = banner;
    }

    @Override // j23.AbstractC36073o
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public void mo616b(@NotNull InterfaceViewOnClickListenerC77210c viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.banner.setBody(viewModel.getBody());
        this.banner.setBottomLink(viewModel.getBottomLink());
        this.banner.setBottomLinkSecondary(viewModel.getBottomSecondaryLink());
        this.banner.setHeading(viewModel.getTitle());
        DrawableResource.ResIdHolder icon = viewModel.getIcon();
        if (icon != null) {
            UDSBanner uDSBanner = this.banner;
            uDSBanner.setLeftIconImage(uDSBanner.getContext().getDrawable(icon.getId()));
        }
        this.banner.setOnClickListener(viewModel);
        this.banner.setBottomLinkClickListener(viewModel);
        this.banner.setBottomLinkSecondaryClickListener(viewModel);
    }
}

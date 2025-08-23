package b53;

import com.expedia.android.design.component.typography.UDSTypographyListItemView;
import com.expedia.android.design.component.typography.UDSTypographyListItemViewModel;
import com.expedia.bookings.data.DrawableResource;
import com.expedia.bookings.data.UDSTypographyAttrs;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import j23.AbstractC36073o;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGTypographyViewHolder.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lb53/l;", "Lj23/o;", "Lb53/n;", "Lcom/expedia/android/design/component/typography/UDSTypographyListItemView;", "view", "<init>", "(Lcom/expedia/android/design/component/typography/UDSTypographyListItemView;)V", "viewModel", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lb53/n;)V", "d", "Lcom/expedia/android/design/component/typography/UDSTypographyListItemView;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: b53.l */
/* loaded from: classes3.dex */
public final class C6055l extends AbstractC36073o<InterfaceC6057n> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final UDSTypographyListItemView view;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6055l(@NotNull UDSTypographyListItemView view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.view = view;
    }

    @Override // j23.AbstractC36073o
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public void mo616b(@NotNull InterfaceC6057n viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        UDSTypographyAttrs attrs = viewModel.getBaseStyle().getAttrs();
        CharSequence text = viewModel.getText();
        String contentDescription = viewModel.getContentDescription();
        DrawableResource.ResIdHolder resIdHolder = viewModel.getCom.expediagroup.ui.platform.mojo.protocol.model.IconElement.JSON_PROPERTY_ICON java.lang.String();
        this.view.setViewModel(new UDSTypographyListItemViewModel(attrs.copy((49103 & 1) != 0 ? attrs.text : text, (49103 & 2) != 0 ? attrs.contentDescription : contentDescription, (49103 & 4) != 0 ? attrs.style : 0, (49103 & 8) != 0 ? attrs.color : 0, (49103 & 16) != 0 ? attrs.paddingTop : null, (49103 & 32) != 0 ? attrs.maxLines : null, (49103 & 64) != 0 ? attrs.icon : resIdHolder != null ? Integer.valueOf(resIdHolder.getId()) : null, (49103 & 128) != 0 ? attrs.iconSize : null, (49103 & 256) != 0 ? attrs.listContentType : null, (49103 & 512) != 0 ? attrs.iconRightPadding : null, (49103 & 1024) != 0 ? attrs.lineHeight : null, (49103 & 2048) != 0 ? attrs.listPosition : viewModel.getListPosition(), (49103 & 4096) != 0 ? attrs.iconContentDescription : null, (49103 & Segment.SIZE) != 0 ? attrs.gravity : null, (49103 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? attrs.accessibilityHeading : false, (49103 & 32768) != 0 ? attrs.textSelectable : false), null, 2, null));
    }
}

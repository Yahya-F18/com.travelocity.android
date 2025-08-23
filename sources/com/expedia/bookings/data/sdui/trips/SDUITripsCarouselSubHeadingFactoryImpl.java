package com.expedia.bookings.data.sdui.trips;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.data.sdui.SDUIExtensionsKt;
import com.expedia.bookings.data.sdui.SDUIIcon;
import com.expedia.bookings.data.sdui.SDUIMark;
import ge.EgdsGraphicText;
import ge.EgdsPlainText;
import ke.Mark;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p415lq.UIGraphicFragment;
import s30.TripsCarouselSubHeader;

/* compiled from: SDUITripsCarouselSubHeadingFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsCarouselSubHeadingFactoryImpl;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsCarouselSubHeadingFactory;", "<init>", "()V", "Ls30/j4;", "subHeader", "Lcom/expedia/bookings/data/sdui/trips/SDUICarouselSubHeader;", "create", "(Ls30/j4;)Lcom/expedia/bookings/data/sdui/trips/SDUICarouselSubHeader;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class SDUITripsCarouselSubHeadingFactoryImpl implements SDUITripsCarouselSubHeadingFactory {
    @Override // com.expedia.bookings.data.sdui.trips.SDUITripsCarouselSubHeadingFactory
    public SDUICarouselSubHeader create(@NotNull TripsCarouselSubHeader subHeader) {
        Mark mark;
        Icon icon;
        Intrinsics.checkNotNullParameter(subHeader, "subHeader");
        EgdsGraphicText egdsGraphicText = subHeader.getEgdsGraphicText();
        EgdsPlainText egdsPlainText = subHeader.getEgdsPlainText();
        SDUIMark sDUIMark = null;
        if (egdsPlainText != null) {
            return new SDUICarouselSubHeader(egdsPlainText.getText(), null, null);
        }
        if (egdsGraphicText == null) {
            return null;
        }
        String text = egdsGraphicText.getText();
        UIGraphicFragment.OnIcon onIcon = egdsGraphicText.getGraphic().getUIGraphicFragment().getOnIcon();
        SDUIIcon sDUIIcon = (onIcon == null || (icon = onIcon.getIcon()) == null) ? null : SDUIExtensionsKt.toSDUIIcon(icon);
        UIGraphicFragment.OnMark onMark = egdsGraphicText.getGraphic().getUIGraphicFragment().getOnMark();
        if (onMark != null && (mark = onMark.getMark()) != null) {
            sDUIMark = SDUIExtensionsKt.toSDUIMark(mark);
        }
        return new SDUICarouselSubHeader(text, sDUIIcon, sDUIMark);
    }
}

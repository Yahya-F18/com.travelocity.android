package com.expedia.bookings.sdui.factory;

import com.expedia.bookings.androidcommon.utils.ResourceFinder;
import com.expedia.bookings.data.DrawableResource;
import com.expedia.bookings.data.sdui.SDUIGraphic;
import com.expedia.bookings.data.sdui.SDUIIcon;
import com.expedia.bookings.data.sdui.SDUIMark;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: GraphicDrawableResIdHolderFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/sdui/factory/GraphicDrawableResIdHolderFactoryImpl;", "Lcom/expedia/bookings/sdui/factory/GraphicDrawableResIdHolderFactory;", "finder", "Lcom/expedia/bookings/androidcommon/utils/ResourceFinder;", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/ResourceFinder;)V", "create", "Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", "graphic", "Lcom/expedia/bookings/data/sdui/SDUIGraphic;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class GraphicDrawableResIdHolderFactoryImpl implements GraphicDrawableResIdHolderFactory {
    public static final int $stable = 8;

    @NotNull
    private final ResourceFinder finder;

    public GraphicDrawableResIdHolderFactoryImpl(@NotNull ResourceFinder finder) {
        Intrinsics.checkNotNullParameter(finder, "finder");
        this.finder = finder;
    }

    @Override // com.expedia.bookings.sdui.factory.GraphicDrawableResIdHolderFactory
    public DrawableResource.ResIdHolder create(@NotNull SDUIGraphic graphic) {
        String id4;
        Integer drawableResId;
        String token;
        Integer drawableResId2;
        Intrinsics.checkNotNullParameter(graphic, "graphic");
        if (graphic.getMark() != null) {
            SDUIMark mark = graphic.getMark();
            if (mark == null || (token = mark.getToken()) == null || (drawableResId2 = this.finder.getDrawableResId(token)) == null) {
                return null;
            }
            int iIntValue = drawableResId2.intValue();
            SDUIMark mark2 = graphic.getMark();
            return new DrawableResource.ResIdHolder(iIntValue, mark2 != null ? mark2.getDescription() : null, false, 4, null);
        }
        SDUIIcon icon = graphic.getIcon();
        if (icon == null || (id4 = icon.getId()) == null || (drawableResId = this.finder.getDrawableResId(id4)) == null) {
            return null;
        }
        int iIntValue2 = drawableResId.intValue();
        SDUIIcon icon2 = graphic.getIcon();
        return new DrawableResource.ResIdHolder(iIntValue2, icon2 != null ? icon2.getDescription() : null, false, 4, null);
    }
}

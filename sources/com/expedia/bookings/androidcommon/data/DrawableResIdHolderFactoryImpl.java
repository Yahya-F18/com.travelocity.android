package com.expedia.bookings.androidcommon.data;

import com.expedia.bookings.androidcommon.utils.ResourceFinder;
import com.expedia.bookings.data.DrawableResource;
import com.expedia.bookings.data.sdui.SDUIIcon;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DrawableResIdHolderFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/data/DrawableResIdHolderFactoryImpl;", "Lcom/expedia/bookings/androidcommon/data/DrawableResIdHolderFactory;", "finder", "Lcom/expedia/bookings/androidcommon/utils/ResourceFinder;", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/ResourceFinder;)V", "create", "Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", IconElement.JSON_PROPERTY_ICON, "Lcom/expedia/bookings/data/sdui/SDUIIcon;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class DrawableResIdHolderFactoryImpl implements DrawableResIdHolderFactory {
    public static final int $stable = 8;

    @NotNull
    private final ResourceFinder finder;

    public DrawableResIdHolderFactoryImpl(@NotNull ResourceFinder finder) {
        Intrinsics.checkNotNullParameter(finder, "finder");
        this.finder = finder;
    }

    @Override // com.expedia.bookings.androidcommon.data.DrawableResIdHolderFactory
    public DrawableResource.ResIdHolder create(@NotNull SDUIIcon icon) {
        Intrinsics.checkNotNullParameter(icon, "icon");
        Integer drawableResId = this.finder.getDrawableResId("icon__" + icon.getId());
        if (drawableResId == null) {
            return null;
        }
        return new DrawableResource.ResIdHolder(drawableResId.intValue(), icon.getDescription(), false, 4, null);
    }
}

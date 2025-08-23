package com.expedia.bookings.androidcommon.extensions;

import com.expedia.bookings.androidcommon.shared.data.DrawableProvider;
import com.expedia.bookings.apollographql.fragment.CoordinateObject;
import com.expedia.bookings.apollographql.fragment.UrlImage;
import com.expedia.bookings.p090vo.Region;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: GraphQLFragmentExtensions.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\u0014\u0010\u0003\u001a\u00020\u0004*\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, m122960d2 = {"toRegionVO", "Lcom/expedia/bookings/vo/Region;", "Lcom/expedia/bookings/apollographql/fragment/Region;", "toDrawableProvider", "Lcom/expedia/bookings/androidcommon/shared/data/DrawableProvider;", "Lcom/expedia/bookings/apollographql/fragment/UrlImage;", "isCenterInside", "", "AndroidCommon_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class GraphQLFragmentExtensionsKt {
    @NotNull
    public static final DrawableProvider toDrawableProvider(@NotNull UrlImage urlImage, boolean z14) {
        Intrinsics.checkNotNullParameter(urlImage, "<this>");
        return new DrawableProvider.URLHolder(urlImage.getUrl(), urlImage.getDescription(), z14);
    }

    public static /* synthetic */ DrawableProvider toDrawableProvider$default(UrlImage urlImage, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = false;
        }
        return toDrawableProvider(urlImage, z14);
    }

    @NotNull
    public static final Region toRegionVO(@NotNull com.expedia.bookings.apollographql.fragment.Region region) {
        Intrinsics.checkNotNullParameter(region, "<this>");
        CoordinateObject coordinateObject = region.getCoordinates().getCoordinateObject();
        return new Region(region.getId(), region.getName(), region.getFullName(), coordinateObject.getLatitude(), coordinateObject.getLongitude());
    }
}

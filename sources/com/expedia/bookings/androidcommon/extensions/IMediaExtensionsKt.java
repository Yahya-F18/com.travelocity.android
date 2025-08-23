package com.expedia.bookings.androidcommon.extensions;

import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.bitmaps.IMedia;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: IMediaExtensions.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u001a\"\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006¨\u0006\b"}, m122960d2 = {"getHotelContentDescriptionInGallery", "", "Lcom/expedia/bookings/androidcommon/bitmaps/IMedia;", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "position", "", "totalCount", "AndroidCommon_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class IMediaExtensionsKt {
    @NotNull
    public static final String getHotelContentDescriptionInGallery(@NotNull IMedia iMedia, @NotNull StringSource stringSource, int i14, int i15) {
        Intrinsics.checkNotNullParameter(iMedia, "<this>");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        String description = iMedia.getDescription();
        return (description == null || StringsKt.m130339n0(description)) ? stringSource.fetchWithPhrase(C10001R.string.hotel_gallery_photo_count_cont_desc_TEMPLATE, C41077t.m123594n(TuplesKt.m122991a(LocalStatePropertyMutation.JSON_PROPERTY_INDEX, String.valueOf(i14 + 1)), TuplesKt.m122991a("count", String.valueOf(i15)))) : stringSource.fetchWithPhrase(C10001R.string.gallery_photo_count_plus_description_cont_desc_TEMPLATE, C41077t.m123594n(TuplesKt.m122991a(LocalStatePropertyMutation.JSON_PROPERTY_INDEX, String.valueOf(i14 + 1)), TuplesKt.m122991a("count", String.valueOf(i15)), TuplesKt.m122991a("api_description", iMedia.getDescription())));
    }
}

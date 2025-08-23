package com.expedia.bookings.androidcommon.utils;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: HotelSettingsProvider.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u001c\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\u0010H&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0012\u0010\b\u001a\u00020\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/utils/HotelSettingsProvider;", "", "serpMapSettings", "Lcom/expedia/bookings/androidcommon/utils/MapSettings;", "getSerpMapSettings", "()Lcom/expedia/bookings/androidcommon/utils/MapSettings;", "pdpMapSettings", "getPdpMapSettings", "prefetchPageSizeConfig", "Lcom/expedia/bookings/androidcommon/utils/PreFetchPageSizeConfig;", "getPrefetchPageSizeConfig", "()Lcom/expedia/bookings/androidcommon/utils/PreFetchPageSizeConfig;", "getSearchPageSize", "", "startIndex", "isMap", "", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface HotelSettingsProvider {

    /* compiled from: HotelSettingsProvider.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ int getSearchPageSize$default(HotelSettingsProvider hotelSettingsProvider, int i14, boolean z14, int i15, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getSearchPageSize");
            }
            if ((i15 & 1) != 0) {
                i14 = 0;
            }
            if ((i15 & 2) != 0) {
                z14 = false;
            }
            return hotelSettingsProvider.getSearchPageSize(i14, z14);
        }
    }

    @NotNull
    MapSettings getPdpMapSettings();

    @NotNull
    PreFetchPageSizeConfig getPrefetchPageSizeConfig();

    int getSearchPageSize(int startIndex, boolean isMap);

    @NotNull
    MapSettings getSerpMapSettings();
}

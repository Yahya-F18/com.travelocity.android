package com.expedia.bookings.itin.tripstore.utils;

import com.expedia.bookings.androidcommon.itin.ItinSource;
import com.expedia.bookings.androidcommon.utils.Log;
import com.expedia.bookings.itin.tripstore.data.Itin;
import com.expedia.bookings.itin.tripstore.data.ItinDetailsResponse;
import com.google.gson.C19427e;
import com.google.gson.C19428f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: JsonToItinUtil.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0007H\u0016J\u0014\u0010\u000b\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u0007H\u0002J\u000e\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\u000eH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/utils/JsonToItinUtil;", "Lcom/expedia/bookings/androidcommon/itin/ItinSource;", "fileUtils", "Lcom/expedia/bookings/itin/tripstore/utils/ITripsJsonFileUtils;", "<init>", "(Lcom/expedia/bookings/itin/tripstore/utils/ITripsJsonFileUtils;)V", "LOGGING_TAG", "", "getItin", "Lcom/expedia/bookings/itin/tripstore/data/Itin;", "itinId", "parseItin", "itinJson", "getItinList", "", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class JsonToItinUtil implements ItinSource {
    public static final int $stable = 8;

    @NotNull
    private final String LOGGING_TAG;

    @NotNull
    private final ITripsJsonFileUtils fileUtils;

    public JsonToItinUtil(@NotNull ITripsJsonFileUtils fileUtils) {
        Intrinsics.checkNotNullParameter(fileUtils, "fileUtils");
        this.fileUtils = fileUtils;
        this.LOGGING_TAG = "JsonToItinUtil";
    }

    private final Itin parseItin(String itinJson) {
        C19427e c19427eM53935c = new C19428f().m53935c();
        if (itinJson != null && itinJson.length() != 0) {
            try {
                ItinDetailsResponse itinDetailsResponse = (ItinDetailsResponse) c19427eM53935c.m53906l(itinJson, ItinDetailsResponse.class);
                if (itinDetailsResponse != null) {
                    return itinDetailsResponse.getItin();
                }
                return null;
            } catch (Exception e14) {
                Log.m40552d(this.LOGGING_TAG, String.valueOf(e14.getCause()));
            }
        }
        return null;
    }

    @Override // com.expedia.bookings.androidcommon.itin.ItinSource
    public Itin getItin(String itinId) {
        return parseItin(this.fileUtils.readFromFile(itinId));
    }

    @Override // com.expedia.bookings.androidcommon.itin.ItinSource
    @NotNull
    public List<Itin> getItinList() {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = this.fileUtils.readFromFileDirectory().iterator();
        while (it.hasNext()) {
            Itin itin = parseItin((String) it.next());
            if (itin != null) {
                arrayList.add(itin);
            }
        }
        return arrayList;
    }
}

package com.expedia.bookings.androidcommon.itin;

import com.expedia.bookings.itin.tripstore.data.Itin;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: ItinSource.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u000e\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007H&¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/itin/ItinSource;", "", "getItin", "Lcom/expedia/bookings/itin/tripstore/data/Itin;", "itinId", "", "getItinList", "", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface ItinSource {
    Itin getItin(String itinId);

    @NotNull
    List<Itin> getItinList();
}

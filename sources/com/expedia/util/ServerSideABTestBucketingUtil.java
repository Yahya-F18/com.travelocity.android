package com.expedia.util;

import com.expedia.bookings.androidcommon.cookiemanagement.CookieManagementEvent;
import com.expedia.bookings.androidcommon.cookiemanagement.util.ABOVCookieUtil;
import com.expedia.bookings.androidcommon.utils.AppExposureInputs;
import com.expedia.bookings.androidcommon.utils.BexApiExposureInputsImpl;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: ServerSideABTestBucketingUtil.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010%\n\u0000\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\b\u0010\u000e\u001a\u0004\u0018\u00010\rJ\u001c\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0012\u001a\u00020\rH\u0002J$\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\r2\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00110\u0016H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/util/ServerSideABTestBucketingUtil;", "", "exposureInputs", "Lcom/expedia/bookings/androidcommon/utils/AppExposureInputs;", "bexApiExposureInputs", "Lcom/expedia/bookings/androidcommon/utils/BexApiExposureInputsImpl;", "abovCookieUtil", "Lcom/expedia/bookings/androidcommon/cookiemanagement/util/ABOVCookieUtil;", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/AppExposureInputs;Lcom/expedia/bookings/androidcommon/utils/BexApiExposureInputsImpl;Lcom/expedia/bookings/androidcommon/cookiemanagement/util/ABOVCookieUtil;)V", "setValue", "", "abacusValue", "", "getValue", "getForceBucketedAbTestMap", "", "", CookieManagementEvent.COOKIE_VALUE, "setAbTestInMap", "abTestString", "map", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class ServerSideABTestBucketingUtil {
    public static final int $stable = (ABOVCookieUtil.$stable | BexApiExposureInputsImpl.$stable) | AppExposureInputs.$stable;

    @NotNull
    private final ABOVCookieUtil abovCookieUtil;

    @NotNull
    private final BexApiExposureInputsImpl bexApiExposureInputs;

    @NotNull
    private final AppExposureInputs exposureInputs;

    public ServerSideABTestBucketingUtil(@NotNull AppExposureInputs exposureInputs, @NotNull BexApiExposureInputsImpl bexApiExposureInputs, @NotNull ABOVCookieUtil abovCookieUtil) {
        Intrinsics.checkNotNullParameter(exposureInputs, "exposureInputs");
        Intrinsics.checkNotNullParameter(bexApiExposureInputs, "bexApiExposureInputs");
        Intrinsics.checkNotNullParameter(abovCookieUtil, "abovCookieUtil");
        this.exposureInputs = exposureInputs;
        this.bexApiExposureInputs = bexApiExposureInputs;
        this.abovCookieUtil = abovCookieUtil;
    }

    private final Map<String, Integer> getForceBucketedAbTestMap(String cookieValue) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (!StringsKt.m130301U(cookieValue, ":", false, 2, null)) {
            setAbTestInMap(cookieValue, linkedHashMap);
            return linkedHashMap;
        }
        Iterator it = StringsKt.split$default(cookieValue, new String[]{":"}, false, 0, 6, null).iterator();
        while (it.hasNext()) {
            setAbTestInMap((String) it.next(), linkedHashMap);
        }
        return linkedHashMap;
    }

    private final void setAbTestInMap(String abTestString, Map<String, Integer> map) {
        List listSplit$default = StringsKt.split$default(abTestString, new String[]{"|"}, false, 0, 6, null);
        if (listSplit$default.size() == 3) {
            map.put((String) listSplit$default.get(0), Integer.valueOf(Integer.parseInt((String) listSplit$default.get(2))));
        }
    }

    public final String getValue() {
        return this.abovCookieUtil.getValue();
    }

    public final void setValue(@NotNull String abacusValue) {
        Intrinsics.checkNotNullParameter(abacusValue, "abacusValue");
        this.abovCookieUtil.setValue(abacusValue);
        this.exposureInputs.setForceBucketedAbTestMap(getForceBucketedAbTestMap(abacusValue));
        this.bexApiExposureInputs.setForceBucketedAbTestMap(getForceBucketedAbTestMap(abacusValue));
    }
}

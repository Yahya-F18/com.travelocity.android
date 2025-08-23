package com.expedia.bookings.itin.utils;

import com.expedia.bookings.itin.utils.data.GuestItinInfo;
import com.google.gson.C19427e;
import com.google.gson.JsonSyntaxException;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tp3.C73923a;

/* compiled from: GuestItinInfoGsonParser.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\u000b\u001a\u00020\n2\u0016\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\b¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\b2\u0006\u0010\r\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/itin/utils/GuestItinInfoGsonParser;", "", "Lcom/google/gson/e;", "gson", "<init>", "(Lcom/google/gson/e;)V", "Ljava/util/ArrayList;", "Lcom/expedia/bookings/itin/utils/data/GuestItinInfo;", "Lkotlin/collections/ArrayList;", "guestItinInfoList", "", "toJson", "(Ljava/util/ArrayList;)Ljava/lang/String;", TypeaheadConstants.RESPONSE_FORMAT, "fromJson", "(Ljava/lang/String;)Ljava/util/ArrayList;", "Lcom/google/gson/e;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class GuestItinInfoGsonParser {
    public static final int $stable = 8;

    @NotNull
    private final C19427e gson;

    public GuestItinInfoGsonParser(@NotNull C19427e gson) {
        Intrinsics.checkNotNullParameter(gson, "gson");
        this.gson = gson;
    }

    @NotNull
    public final ArrayList<GuestItinInfo> fromJson(@NotNull String json) throws JsonSyntaxException {
        Intrinsics.checkNotNullParameter(json, "json");
        Object objM53907m = this.gson.m53907m(json, new C73923a<ArrayList<GuestItinInfo>>() { // from class: com.expedia.bookings.itin.utils.GuestItinInfoGsonParser$fromJson$type$1
        }.getType());
        Intrinsics.checkNotNullExpressionValue(objM53907m, "fromJson(...)");
        return (ArrayList) objM53907m;
    }

    @NotNull
    public final String toJson(@NotNull ArrayList<GuestItinInfo> guestItinInfoList) {
        Intrinsics.checkNotNullParameter(guestItinInfoList, "guestItinInfoList");
        String strM53917x = this.gson.m53917x(guestItinInfoList);
        Intrinsics.checkNotNullExpressionValue(strM53917x, "toJson(...)");
        return strM53917x;
    }
}

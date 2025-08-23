package com.expedia.profile.utils;

import com.expedia.bookings.data.sdui.profile.SDUIProfileElement;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;
import sb3.Option;

/* compiled from: EGDSSelectOptionsUtil.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J=\u0010\t\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0002\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00072\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/profile/utils/EGDSSelectOptionsUtil;", "", "", "Lcom/expedia/bookings/data/sdui/profile/SDUIProfileElement$SDUIProfileSelectInputOption;", UrlParamsAndKeys.optionsParam, "", "elementId", "Lkotlin/Pair;", "Lsb3/t;", "createOptionListAndValue", "(Ljava/util/List;Ljava/lang/String;)Lkotlin/Pair;", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface EGDSSelectOptionsUtil {
    @NotNull
    Pair<List<Option>, Option> createOptionListAndValue(List<SDUIProfileElement.SDUIProfileSelectInputOption> options, String elementId);
}

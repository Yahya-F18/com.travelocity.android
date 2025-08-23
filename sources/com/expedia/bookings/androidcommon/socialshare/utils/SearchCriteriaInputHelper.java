package com.expedia.bookings.androidcommon.socialshare.utils;

import com.expedia.cars.utils.Navigation;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.BooleanValueInput;
import md0.DateValueInput;
import md0.NumberValueInput;
import md0.SelectedValueInput;
import md0.ShoppingSearchCriteriaInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchCriteriaInputHelper.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/socialshare/utils/SearchCriteriaInputHelper;", "", "<init>", "()V", "Lmd0/ge3;", "input", "", "", Navigation.CAR_SEARCH_PARAMS, "", "getParams", "(Lmd0/ge3;Ljava/util/Map;)V", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class SearchCriteriaInputHelper {
    public static final int $stable = 0;

    public final void getParams(@NotNull ShoppingSearchCriteriaInput input, @NotNull Map<String, String> params) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(params, "params");
        List<SelectedValueInput> listM146515a = input.m150482g().m146515a();
        if (listM146515a != null) {
            for (SelectedValueInput selectedValueInput : listM146515a) {
                params.put(selectedValueInput.getId(), selectedValueInput.getValue());
            }
        }
        List<BooleanValueInput> listM146515a2 = input.m150478c().m146515a();
        if (listM146515a2 != null) {
            for (BooleanValueInput booleanValueInput : listM146515a2) {
                params.put(booleanValueInput.getId(), String.valueOf(booleanValueInput.getValue()));
            }
        }
        List<NumberValueInput> listM146515a3 = input.m150479d().m146515a();
        if (listM146515a3 != null) {
            for (NumberValueInput numberValueInput : listM146515a3) {
                params.put(numberValueInput.getId(), String.valueOf(numberValueInput.getValue()));
            }
        }
        List<DateValueInput> listM146515a4 = input.m150480e().m146515a();
        if (listM146515a4 != null) {
            for (DateValueInput dateValueInput : listM146515a4) {
                params.put(dateValueInput.getId(), dateValueInput.getValue().toString());
            }
        }
    }
}

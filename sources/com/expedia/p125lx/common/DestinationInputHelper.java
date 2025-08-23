package com.expedia.p125lx.common;

import com.expedia.cars.utils.Navigation;
import com.expedia.p125lx.infosite.data.LXInfositeParcelableParams;
import kotlin.Metadata;
import md0.ActivityDestinationInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: DestinationInputHelper.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\u0005\u0010\tJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\u0005\u0010\f¨\u0006\r"}, m122960d2 = {"Lcom/expedia/lx/common/DestinationInputHelper;", "", "Lcom/expedia/lx/common/SearchParamsInfo;", "searchParams", "Lmd0/e1;", "buildDestinationInput", "(Lcom/expedia/lx/common/SearchParamsInfo;)Lmd0/e1;", "Lcom/expedia/lx/common/DestinationData;", "destinationData", "(Lcom/expedia/lx/common/DestinationData;)Lmd0/e1;", "Lcom/expedia/lx/infosite/data/LXInfositeParcelableParams;", Navigation.CAR_SEARCH_PARAMS, "(Lcom/expedia/lx/infosite/data/LXInfositeParcelableParams;)Lmd0/e1;", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes2.dex */
public interface DestinationInputHelper {
    @NotNull
    ActivityDestinationInput buildDestinationInput(@NotNull DestinationData destinationData);

    @NotNull
    ActivityDestinationInput buildDestinationInput(@NotNull SearchParamsInfo searchParams);

    @NotNull
    ActivityDestinationInput buildDestinationInput(@NotNull LXInfositeParcelableParams params);
}

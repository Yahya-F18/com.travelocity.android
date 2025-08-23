package com.expedia.p125lx.mapper;

import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.p125lx.common.LXFilterSelection;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p431mf.AndroidActivityResultsActivitySearchQuery;
import p813zj.ShoppingSortAndFilters;

/* compiled from: LXResultsMapper.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\n\u001a\u00020\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H&¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\r\u001a\u0004\u0018\u00010\fH&¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H&¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H&¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H&¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0004H&¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/lx/mapper/LXResultsMapper;", "", "Lmf/d$d;", ReqResponseLog.KEY_RESPONSE, "", "searchResponse", "(Lmf/d$d;)V", "", "Lcom/expedia/lx/common/LXFilterSelection;", "filters", "setNewFiltersApplied", "(Ljava/util/List;)V", "Lzj/cb;", "getUniversalFilters", "()Lzj/cb;", "getNewFiltersApplied", "()Ljava/util/List;", "", "areNewFiltersApplied", "()Z", "", "getAppliedFilterCount", "()I", "reset", "()V", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes13.dex */
public interface LXResultsMapper {
    boolean areNewFiltersApplied();

    int getAppliedFilterCount();

    @NotNull
    List<LXFilterSelection> getNewFiltersApplied();

    ShoppingSortAndFilters getUniversalFilters();

    void reset();

    void searchResponse(@NotNull AndroidActivityResultsActivitySearchQuery.ActivitySearch response);

    void setNewFiltersApplied(@NotNull List<LXFilterSelection> filters);
}

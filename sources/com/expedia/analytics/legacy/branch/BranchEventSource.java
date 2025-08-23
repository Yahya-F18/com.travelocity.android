package com.expedia.analytics.legacy.branch;

import aw3.InterfaceC5605i0;
import ds3.C23110c;
import io.branch.indexing.BranchUniversalObject;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: BranchEventSource.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00020\u000f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/analytics/legacy/branch/BranchEventSource;", "", "Lcom/expedia/analytics/legacy/branch/BranchInitResult;", "branchInitResult", "", "setBranchInitResult", "(Lcom/expedia/analytics/legacy/branch/BranchInitResult;)V", "", "name", "Lds3/c;", "getBranchEvent", "(Ljava/lang/String;)Lds3/c;", "Lio/branch/indexing/BranchUniversalObject;", "getBranchUniversalObject", "(Ljava/lang/String;)Lio/branch/indexing/BranchUniversalObject;", "Law3/i0;", "getBranchInitResultFlow", "()Law3/i0;", "branchInitResultFlow", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface BranchEventSource {
    @NotNull
    C23110c getBranchEvent(@NotNull String name);

    @NotNull
    InterfaceC5605i0<BranchInitResult> getBranchInitResultFlow();

    @NotNull
    BranchUniversalObject getBranchUniversalObject(@NotNull String name);

    void setBranchInitResult(@NotNull BranchInitResult branchInitResult);
}

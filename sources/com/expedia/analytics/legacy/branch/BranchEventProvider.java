package com.expedia.analytics.legacy.branch;

import aw3.C5609k0;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5605i0;
import ds3.C23110c;
import io.branch.indexing.BranchUniversalObject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BranchEventProvider.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R \u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u00148\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/analytics/legacy/branch/BranchEventProvider;", "Lcom/expedia/analytics/legacy/branch/BranchEventSource;", "<init>", "()V", "Lcom/expedia/analytics/legacy/branch/BranchInitResult;", "branchInitResult", "", "setBranchInitResult", "(Lcom/expedia/analytics/legacy/branch/BranchInitResult;)V", "", "name", "Lds3/c;", "getBranchEvent", "(Ljava/lang/String;)Lds3/c;", "Lio/branch/indexing/BranchUniversalObject;", "getBranchUniversalObject", "(Ljava/lang/String;)Lio/branch/indexing/BranchUniversalObject;", "Law3/d0;", "_branchInitResultFlow", "Law3/d0;", "Law3/i0;", "branchInitResultFlow", "Law3/i0;", "getBranchInitResultFlow", "()Law3/i0;", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class BranchEventProvider implements BranchEventSource {

    @NotNull
    private final InterfaceC5595d0<BranchInitResult> _branchInitResultFlow;

    @NotNull
    private final InterfaceC5605i0<BranchInitResult> branchInitResultFlow;

    public BranchEventProvider() {
        InterfaceC5595d0<BranchInitResult> interfaceC5595d0M25715b = C5609k0.m25715b(1, 0, null, 6, null);
        this._branchInitResultFlow = interfaceC5595d0M25715b;
        this.branchInitResultFlow = interfaceC5595d0M25715b;
    }

    @Override // com.expedia.analytics.legacy.branch.BranchEventSource
    @NotNull
    public C23110c getBranchEvent(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new C23110c(name);
    }

    @Override // com.expedia.analytics.legacy.branch.BranchEventSource
    @NotNull
    public InterfaceC5605i0<BranchInitResult> getBranchInitResultFlow() {
        return this.branchInitResultFlow;
    }

    @Override // com.expedia.analytics.legacy.branch.BranchEventSource
    @NotNull
    public BranchUniversalObject getBranchUniversalObject(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        BranchUniversalObject branchUniversalObject = new BranchUniversalObject();
        branchUniversalObject.m104758c().m105233d(name);
        return branchUniversalObject;
    }

    @Override // com.expedia.analytics.legacy.branch.BranchEventSource
    public void setBranchInitResult(@NotNull BranchInitResult branchInitResult) {
        Intrinsics.checkNotNullParameter(branchInitResult, "branchInitResult");
        this._branchInitResultFlow.mo25601h(branchInitResult);
    }
}

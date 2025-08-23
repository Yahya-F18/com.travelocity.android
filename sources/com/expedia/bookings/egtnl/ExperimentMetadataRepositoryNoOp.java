package com.expedia.bookings.egtnl;

import aw3.C5629u0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.platformfeatures.result.EGResult;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: ExperimentMetadataRepositoryNoOp.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003R,\u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00070\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR,\u0010\u000e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00070\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000b\u001a\u0004\b\u000f\u0010\r¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/egtnl/ExperimentMetadataRepositoryNoOp;", "Lcom/expedia/bookings/egtnl/ExperimentMetadataRepository;", "<init>", "()V", "", "fetch", "Law3/s0;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "", "Lcom/expedia/bookings/egtnl/ExperimentMetadata;", "serverExperiments", "Law3/s0;", "getServerExperiments", "()Law3/s0;", "clientSideExperiments", "getClientSideExperiments", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ExperimentMetadataRepositoryNoOp implements ExperimentMetadataRepository {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC5625s0<EGResult<List<ExperimentMetadata>>> serverExperiments = C5629u0.m25784a(new EGResult.Loading(null));

    @NotNull
    private final InterfaceC5625s0<EGResult<List<ExperimentMetadata>>> clientSideExperiments = C5629u0.m25784a(new EGResult.Loading(null));

    @Override // com.expedia.bookings.egtnl.ExperimentMetadataRepository
    @NotNull
    public InterfaceC5625s0<EGResult<List<ExperimentMetadata>>> getClientSideExperiments() {
        return this.clientSideExperiments;
    }

    @Override // com.expedia.bookings.egtnl.ExperimentMetadataRepository
    @NotNull
    public InterfaceC5625s0<EGResult<List<ExperimentMetadata>>> getServerExperiments() {
        return this.serverExperiments;
    }

    @Override // com.expedia.bookings.egtnl.ExperimentMetadataRepository
    public void fetch() {
    }
}

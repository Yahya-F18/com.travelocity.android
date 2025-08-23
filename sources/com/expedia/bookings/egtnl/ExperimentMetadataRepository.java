package com.expedia.bookings.egtnl;

import aw3.InterfaceC5625s0;
import com.expedia.bookings.platformfeatures.result.EGResult;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: ExperimentMetadataRepository.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004R&\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00060\u00058&X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR&\u0010\r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00060\u00058&X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\n¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/egtnl/ExperimentMetadataRepository;", "", "", "fetch", "()V", "Law3/s0;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "", "Lcom/expedia/bookings/egtnl/ExperimentMetadata;", "getServerExperiments", "()Law3/s0;", "serverExperiments", "getClientSideExperiments", "clientSideExperiments", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface ExperimentMetadataRepository {
    void fetch();

    @NotNull
    InterfaceC5625s0<EGResult<List<ExperimentMetadata>>> getClientSideExperiments();

    @NotNull
    InterfaceC5625s0<EGResult<List<ExperimentMetadata>>> getServerExperiments();
}

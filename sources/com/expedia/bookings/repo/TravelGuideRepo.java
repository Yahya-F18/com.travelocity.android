package com.expedia.bookings.repo;

import com.expedia.bookings.platformfeatures.result.EGResult;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import ws3.AbstractC80849q;

/* compiled from: TravelGuideRepo.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J-\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00070\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/repo/TravelGuideRepo;", "", "", "gaiaId", "", "forceFetch", "Lws3/q;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "travelGuideUrl", "(Ljava/lang/String;Z)Lws3/q;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface TravelGuideRepo {

    /* compiled from: TravelGuideRepo.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ AbstractC80849q travelGuideUrl$default(TravelGuideRepo travelGuideRepo, String str, boolean z14, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: travelGuideUrl");
            }
            if ((i14 & 2) != 0) {
                z14 = false;
            }
            return travelGuideRepo.travelGuideUrl(str, z14);
        }
    }

    @NotNull
    AbstractC80849q<EGResult<String>> travelGuideUrl(@NotNull String gaiaId, boolean forceFetch);
}

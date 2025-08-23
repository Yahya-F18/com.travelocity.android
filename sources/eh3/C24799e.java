package eh3;

import a40.TravelContentTextQuery;
import aw3.InterfaceC5604i;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.services.repo.RefreshableEGResultRepo;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vg3.TravelContentTextQueryParams;

/* compiled from: GetTravelContentTextUseCase.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\"\b\u0007\u0012\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0002\b\u0005¢\u0006\u0004\b\u0007\u0010\bJ0\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\r0\f2\u0006\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\tH\u0086\u0002¢\u0006\u0004\b\u000e\u0010\u000fR%\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0002\b\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Leh3/e;", "", "Lcom/expedia/bookings/services/repo/RefreshableEGResultRepo;", "Lvg3/c;", "La40/a$e;", "Lkotlin/jvm/JvmSuppressWildcards;", "travelContentTextRepo", "<init>", "(Lcom/expedia/bookings/services/repo/RefreshableEGResultRepo;)V", "", "contentTopic", "campaignName", "Law3/i;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/lang/String;)Law3/i;", "Lcom/expedia/bookings/services/repo/RefreshableEGResultRepo;", "merchandising_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: eh3.e */
/* loaded from: classes6.dex */
public final class C24799e {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final RefreshableEGResultRepo<TravelContentTextQueryParams, TravelContentTextQuery.Data> travelContentTextRepo;

    public C24799e(@NotNull RefreshableEGResultRepo<TravelContentTextQueryParams, TravelContentTextQuery.Data> travelContentTextRepo) {
        Intrinsics.checkNotNullParameter(travelContentTextRepo, "travelContentTextRepo");
        this.travelContentTextRepo = travelContentTextRepo;
    }

    @NotNull
    /* renamed from: a */
    public final InterfaceC5604i<EGResult<TravelContentTextQuery.Data>> m73594a(@NotNull String contentTopic, String campaignName) {
        Intrinsics.checkNotNullParameter(contentTopic, "contentTopic");
        return this.travelContentTextRepo.load(new TravelContentTextQueryParams(contentTopic, "richTextMediaActions", campaignName));
    }
}

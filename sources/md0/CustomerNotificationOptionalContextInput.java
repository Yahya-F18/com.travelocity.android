package md0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: CustomerNotificationOptionalContextInput.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B\u007f\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00050\u0002\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0016\b\u0002\u0010\n\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00050\u0002\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R%\u0010\u0007\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0018\u001a\u0004\b\u001a\u0010\u0019R\u001f\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001b\u0010\u0019R\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u001c\u0010\u0019R%\u0010\n\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u001d\u0010\u0019R\u001f\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0018\u001a\u0004\b\u001e\u0010\u0019¨\u0006\u001f"}, m122960d2 = {"Lmd0/ub0;", "", "Lma/w0;", "", "itineraryNumber", "", "Lmd0/vb0;", "journeyCriterias", "referer", "regionId", "regionIds", "tripFolderId", "<init>", "(Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", PhoneLaunchActivity.TAG, "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.ub0, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class CustomerNotificationOptionalContextInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> itineraryNumber;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<CustomerNotificationOptionalContextJourneyCriteriaInput>> journeyCriterias;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> referer;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> regionId;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<String>> regionIds;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> tripFolderId;

    public CustomerNotificationOptionalContextInput() {
        this(null, null, null, null, null, null, 63, null);
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<String> m159062a() {
        return this.itineraryNumber;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<List<CustomerNotificationOptionalContextJourneyCriteriaInput>> m159063b() {
        return this.journeyCriterias;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<String> m159064c() {
        return this.referer;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<String> m159065d() {
        return this.regionId;
    }

    @NotNull
    /* renamed from: e */
    public final AbstractC46506w0<List<String>> m159066e() {
        return this.regionIds;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CustomerNotificationOptionalContextInput)) {
            return false;
        }
        CustomerNotificationOptionalContextInput customerNotificationOptionalContextInput = (CustomerNotificationOptionalContextInput) other;
        return Intrinsics.m123810e(this.itineraryNumber, customerNotificationOptionalContextInput.itineraryNumber) && Intrinsics.m123810e(this.journeyCriterias, customerNotificationOptionalContextInput.journeyCriterias) && Intrinsics.m123810e(this.referer, customerNotificationOptionalContextInput.referer) && Intrinsics.m123810e(this.regionId, customerNotificationOptionalContextInput.regionId) && Intrinsics.m123810e(this.regionIds, customerNotificationOptionalContextInput.regionIds) && Intrinsics.m123810e(this.tripFolderId, customerNotificationOptionalContextInput.tripFolderId);
    }

    @NotNull
    /* renamed from: f */
    public final AbstractC46506w0<String> m159067f() {
        return this.tripFolderId;
    }

    public int hashCode() {
        return (((((((((this.itineraryNumber.hashCode() * 31) + this.journeyCriterias.hashCode()) * 31) + this.referer.hashCode()) * 31) + this.regionId.hashCode()) * 31) + this.regionIds.hashCode()) * 31) + this.tripFolderId.hashCode();
    }

    @NotNull
    public String toString() {
        return "CustomerNotificationOptionalContextInput(itineraryNumber=" + this.itineraryNumber + ", journeyCriterias=" + this.journeyCriterias + ", referer=" + this.referer + ", regionId=" + this.regionId + ", regionIds=" + this.regionIds + ", tripFolderId=" + this.tripFolderId + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CustomerNotificationOptionalContextInput(@NotNull AbstractC46506w0<String> itineraryNumber, @NotNull AbstractC46506w0<? extends List<CustomerNotificationOptionalContextJourneyCriteriaInput>> journeyCriterias, @NotNull AbstractC46506w0<String> referer, @NotNull AbstractC46506w0<String> regionId, @NotNull AbstractC46506w0<? extends List<String>> regionIds, @NotNull AbstractC46506w0<String> tripFolderId) {
        Intrinsics.checkNotNullParameter(itineraryNumber, "itineraryNumber");
        Intrinsics.checkNotNullParameter(journeyCriterias, "journeyCriterias");
        Intrinsics.checkNotNullParameter(referer, "referer");
        Intrinsics.checkNotNullParameter(regionId, "regionId");
        Intrinsics.checkNotNullParameter(regionIds, "regionIds");
        Intrinsics.checkNotNullParameter(tripFolderId, "tripFolderId");
        this.itineraryNumber = itineraryNumber;
        this.journeyCriterias = journeyCriterias;
        this.referer = referer;
        this.regionId = regionId;
        this.regionIds = regionIds;
        this.tripFolderId = tripFolderId;
    }

    public /* synthetic */ CustomerNotificationOptionalContextInput(AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, AbstractC46506w0 abstractC46506w05, AbstractC46506w0 abstractC46506w06, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w03, (i14 & 8) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w04, (i14 & 16) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w05, (i14 & 32) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w06);
    }
}

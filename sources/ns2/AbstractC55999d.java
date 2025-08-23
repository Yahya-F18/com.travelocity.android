package ns2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TravelAdsVideoData.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\u0006B\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b\u0082\u0001\u0001\t¨\u0006\n"}, m122960d2 = {"Lns2/d;", "", "Lns2/c;", "videoContainer", "<init>", "(Lns2/c;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lns2/c;", "()Lns2/c;", "Lns2/d$a;", "sponsored-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ns2.d */
/* loaded from: classes2.dex */
public abstract class AbstractC55999d {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final TravelAdsVideoContainer videoContainer;

    /* compiled from: TravelAdsVideoData.kt */
    @Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\f\u001a\u0004\b\u0011\u0010\r¨\u0006\u0012"}, m122960d2 = {"Lns2/d$a;", "Lns2/d;", "", "propertyId", "", "searchResultsIndex", "viewModelKey", "Lns2/c;", "videoContainer", "<init>", "(Ljava/lang/String;ILjava/lang/String;Lns2/c;)V", "b", "Ljava/lang/String;", "()Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "I", "()I", "d", "sponsored-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ns2.d$a */
    public static final class a extends AbstractC55999d {

        /* renamed from: e */
        public static final int f222315e = 0;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final String propertyId;

        /* renamed from: c, reason: from kotlin metadata */
        public final int searchResultsIndex;

        /* renamed from: d, reason: from kotlin metadata */
        public final String viewModelKey;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull String propertyId, int i14, String str, @NotNull TravelAdsVideoContainer videoContainer) {
            super(videoContainer, null);
            Intrinsics.checkNotNullParameter(propertyId, "propertyId");
            Intrinsics.checkNotNullParameter(videoContainer, "videoContainer");
            this.propertyId = propertyId;
            this.searchResultsIndex = i14;
            this.viewModelKey = str;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getPropertyId() {
            return this.propertyId;
        }

        /* renamed from: c, reason: from getter */
        public final int getSearchResultsIndex() {
            return this.searchResultsIndex;
        }

        /* renamed from: d, reason: from getter */
        public final String getViewModelKey() {
            return this.viewModelKey;
        }
    }

    public /* synthetic */ AbstractC55999d(TravelAdsVideoContainer travelAdsVideoContainer, DefaultConstructorMarker defaultConstructorMarker) {
        this(travelAdsVideoContainer);
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final TravelAdsVideoContainer getVideoContainer() {
        return this.videoContainer;
    }

    public AbstractC55999d(TravelAdsVideoContainer travelAdsVideoContainer) {
        this.videoContainer = travelAdsVideoContainer;
    }
}

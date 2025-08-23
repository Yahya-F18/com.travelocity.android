package ao2;

import bb2.InterfaceC6298b;
import bb2.InterfaceC6299c;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kb2.TripsViewData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kw.OfferRecommendationCards;
import kw.OffersRecommendationClientSideAnalytics;
import kw.OffersRecommendationStandardLink;
import kw.RecommendationMediaItem;
import org.jetbrains.annotations.NotNull;

/* compiled from: OffersRecommendationInteraction.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\b\u0004\u0005\u0006\u0007\b\t\n\u000bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\b\f\r\u000e\u000f\u0010\u0011\u0012\u0013¨\u0006\u0014"}, m122960d2 = {"Lao2/p;", "", "<init>", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "d", "g", "h", PhoneLaunchActivity.TAG, "b", "Lao2/p$a;", "Lao2/p$b;", "Lao2/p$c;", "Lao2/p$d;", "Lao2/p$e;", "Lao2/p$f;", "Lao2/p$g;", "Lao2/p$h;", "recommendations_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ao2.p */
/* loaded from: classes2.dex */
public abstract class AbstractC4997p {

    /* renamed from: a */
    public static final int f27203a = 0;

    /* compiled from: OffersRecommendationInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lao2/p$a;", "Lao2/p;", "Lkw/a$c;", "item", "<init>", "(Lkw/a$c;)V", "b", "Lkw/a$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lkw/a$c;", "recommendations_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ao2.p$a */
    public static final class a extends AbstractC4997p {

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final OfferRecommendationCards.CardAction item;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull OfferRecommendationCards.CardAction item) {
            super(null);
            Intrinsics.checkNotNullParameter(item, "item");
            this.item = item;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OfferRecommendationCards.CardAction getItem() {
            return this.item;
        }
    }

    /* compiled from: OffersRecommendationInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lao2/p$b;", "Lao2/p;", "Lkw/o0;", "item", "<init>", "(Lkw/o0;)V", "b", "Lkw/o0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lkw/o0;", "recommendations_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ao2.p$b */
    public static final class b extends AbstractC4997p {

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final OffersRecommendationClientSideAnalytics item;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull OffersRecommendationClientSideAnalytics item) {
            super(null);
            Intrinsics.checkNotNullParameter(item, "item");
            this.item = item;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OffersRecommendationClientSideAnalytics getItem() {
            return this.item;
        }
    }

    /* compiled from: OffersRecommendationInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lao2/p$c;", "Lao2/p;", "Lkw/o0;", "item", "<init>", "(Lkw/o0;)V", "b", "Lkw/o0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lkw/o0;", "recommendations_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ao2.p$c */
    public static final class c extends AbstractC4997p {

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final OffersRecommendationClientSideAnalytics item;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(@NotNull OffersRecommendationClientSideAnalytics item) {
            super(null);
            Intrinsics.checkNotNullParameter(item, "item");
            this.item = item;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OffersRecommendationClientSideAnalytics getItem() {
            return this.item;
        }
    }

    /* compiled from: OffersRecommendationInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lao2/p$d;", "Lao2/p;", "Lkw/o0;", "item", "<init>", "(Lkw/o0;)V", "b", "Lkw/o0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lkw/o0;", "recommendations_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ao2.p$d */
    public static final class d extends AbstractC4997p {

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final OffersRecommendationClientSideAnalytics item;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(@NotNull OffersRecommendationClientSideAnalytics item) {
            super(null);
            Intrinsics.checkNotNullParameter(item, "item");
            this.item = item;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OffersRecommendationClientSideAnalytics getItem() {
            return this.item;
        }
    }

    /* compiled from: OffersRecommendationInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lao2/p$e;", "Lao2/p;", "Lkw/b1$a;", "item", "<init>", "(Lkw/b1$a;)V", "b", "Lkw/b1$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lkw/b1$a;", "recommendations_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ao2.p$e */
    public static final class e extends AbstractC4997p {

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final OffersRecommendationStandardLink.Action item;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(@NotNull OffersRecommendationStandardLink.Action item) {
            super(null);
            Intrinsics.checkNotNullParameter(item, "item");
            this.item = item;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OffersRecommendationStandardLink.Action getItem() {
            return this.item;
        }
    }

    /* compiled from: OffersRecommendationInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lao2/p$f;", "Lao2/p;", "Lkw/q1$a;", "item", "<init>", "(Lkw/q1$a;)V", "b", "Lkw/q1$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lkw/q1$a;", "recommendations_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ao2.p$f */
    public static final class f extends AbstractC4997p {

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final RecommendationMediaItem.Attribution item;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(@NotNull RecommendationMediaItem.Attribution item) {
            super(null);
            Intrinsics.checkNotNullParameter(item, "item");
            this.item = item;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final RecommendationMediaItem.Attribution getItem() {
            return this.item;
        }
    }

    /* compiled from: OffersRecommendationInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0004\u0010\t¨\u0006\n"}, m122960d2 = {"Lao2/p$g;", "Lao2/p;", "Lbb2/b;", "", "isLoading", "<init>", "(Z)V", "b", "Z", "()Z", "recommendations_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ao2.p$g */
    public static final class g extends AbstractC4997p implements InterfaceC6298b {

        /* renamed from: b, reason: from kotlin metadata */
        public final boolean isLoading;

        public g(boolean z14) {
            super(null);
            this.isLoading = z14;
        }

        @Override // bb2.InterfaceC6298b
        /* renamed from: isLoading, reason: from getter */
        public boolean getIsLoading() {
            return this.isLoading;
        }
    }

    /* compiled from: OffersRecommendationInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lao2/p$h;", "Lao2/p;", "Lbb2/c;", "Lkb2/k2;", "tripsViewData", "<init>", "(Lkb2/k2;)V", "b", "Lkb2/k2;", "getTripsViewData", "()Lkb2/k2;", "recommendations_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ao2.p$h */
    public static final class h extends AbstractC4997p implements InterfaceC6299c {

        /* renamed from: c */
        public static final int f27211c = TripsViewData.f151558e;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final TripsViewData tripsViewData;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(@NotNull TripsViewData tripsViewData) {
            super(null);
            Intrinsics.checkNotNullParameter(tripsViewData, "tripsViewData");
            this.tripsViewData = tripsViewData;
        }

        @Override // bb2.InterfaceC6299c
        @NotNull
        public TripsViewData getTripsViewData() {
            return this.tripsViewData;
        }
    }

    public /* synthetic */ AbstractC4997p(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AbstractC4997p() {
    }
}

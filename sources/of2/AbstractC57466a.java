package of2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vc2.PropertyGalleryAnalyticsData;

/* compiled from: PropertyCarouselAction.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, m122960d2 = {"Lof2/a;", "", "<init>", "()V", "d", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "Lof2/a$a;", "Lof2/a$b;", "Lof2/a$c;", "Lof2/a$d;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: of2.a */
/* loaded from: classes19.dex */
public abstract class AbstractC57466a {

    /* compiled from: PropertyCarouselAction.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lof2/a$a;", "Lof2/a;", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "swipeDirection", "<init>", "(ILjava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "()I", "b", "Ljava/lang/String;", "()Ljava/lang/String;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: of2.a$a */
    public static final class a extends AbstractC57466a {

        /* renamed from: a, reason: from kotlin metadata */
        public final int index;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final String swipeDirection;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i14, @NotNull String swipeDirection) {
            super(null);
            Intrinsics.checkNotNullParameter(swipeDirection, "swipeDirection");
            this.index = i14;
            this.swipeDirection = swipeDirection;
        }

        /* renamed from: a, reason: from getter */
        public final int getIndex() {
            return this.index;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getSwipeDirection() {
            return this.swipeDirection;
        }
    }

    /* compiled from: PropertyCarouselAction.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m122960d2 = {"Lof2/a$b;", "Lof2/a;", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "<init>", "(I)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "()I", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: of2.a$b */
    public static final class b extends AbstractC57466a {

        /* renamed from: a, reason: from kotlin metadata */
        public final int index;

        public b(int i14) {
            super(null);
            this.index = i14;
        }

        /* renamed from: a, reason: from getter */
        public final int getIndex() {
            return this.index;
        }
    }

    /* compiled from: PropertyCarouselAction.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m122960d2 = {"Lof2/a$c;", "Lof2/a;", "Lvc2/b;", "analytics", "<init>", "(Lvc2/b;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lvc2/b;", "()Lvc2/b;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: of2.a$c */
    public static final class c extends AbstractC57466a {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final PropertyGalleryAnalyticsData analytics;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(@NotNull PropertyGalleryAnalyticsData analytics) {
            super(null);
            Intrinsics.checkNotNullParameter(analytics, "analytics");
            this.analytics = analytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PropertyGalleryAnalyticsData getAnalytics() {
            return this.analytics;
        }
    }

    /* compiled from: PropertyCarouselAction.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lof2/a$d;", "Lof2/a;", "", "shouldScroll", "<init>", "(Z)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "getShouldScroll", "()Z", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: of2.a$d */
    public static final class d extends AbstractC57466a {

        /* renamed from: a, reason: from kotlin metadata */
        public final boolean shouldScroll;

        public d(boolean z14) {
            super(null);
            this.shouldScroll = z14;
        }
    }

    public /* synthetic */ AbstractC57466a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AbstractC57466a() {
    }
}

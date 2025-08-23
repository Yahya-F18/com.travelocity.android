package sn2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.ClickStreamEventFragment;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import un2.TravelerQAFeedbackRequestOptionModel;

/* compiled from: TravelerQAEvent.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\n\u0004\u0005\u0006\u0007\b\t\n\u000b\f\rB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\n\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017¨\u0006\u0018"}, m122960d2 = {"Lsn2/a;", "", "<init>", "()V", PhoneLaunchActivity.TAG, "g", "e", "i", "d", "h", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "j", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lsn2/a$a;", "Lsn2/a$b;", "Lsn2/a$c;", "Lsn2/a$d;", "Lsn2/a$e;", "Lsn2/a$f;", "Lsn2/a$g;", "Lsn2/a$h;", "Lsn2/a$i;", "Lsn2/a$j;", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sn2.a */
/* loaded from: classes2.dex */
public abstract class AbstractC69419a {

    /* compiled from: TravelerQAEvent.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m122960d2 = {"Lsn2/a$a;", "Lsn2/a;", "Lke/l;", "analytics", "<init>", "(Lke/l;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lke/l;", "()Lke/l;", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sn2.a$a */
    public static final class a extends AbstractC69419a {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final ClientSideAnalytics analytics;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull ClientSideAnalytics analytics) {
            super(null);
            Intrinsics.checkNotNullParameter(analytics, "analytics");
            this.analytics = analytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClientSideAnalytics getAnalytics() {
            return this.analytics;
        }
    }

    /* compiled from: TravelerQAEvent.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m122960d2 = {"Lsn2/a$b;", "Lsn2/a;", "Lun2/c;", "event", "<init>", "(Lun2/c;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lun2/c;", "()Lun2/c;", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sn2.a$b */
    public static final class b extends AbstractC69419a {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final TravelerQAFeedbackRequestOptionModel event;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull TravelerQAFeedbackRequestOptionModel event) {
            super(null);
            Intrinsics.checkNotNullParameter(event, "event");
            this.event = event;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TravelerQAFeedbackRequestOptionModel getEvent() {
            return this.event;
        }
    }

    /* compiled from: TravelerQAEvent.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m122960d2 = {"Lsn2/a$c;", "Lsn2/a;", "Lke/a;", "analytics", "<init>", "(Lke/a;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lke/a;", "()Lke/a;", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sn2.a$c */
    public static final class c extends AbstractC69419a {

        /* renamed from: a, reason: from kotlin metadata */
        public final ClickStreamEventFragment analytics;

        public c(ClickStreamEventFragment clickStreamEventFragment) {
            super(null);
            this.analytics = clickStreamEventFragment;
        }

        /* renamed from: a, reason: from getter */
        public final ClickStreamEventFragment getAnalytics() {
            return this.analytics;
        }
    }

    /* compiled from: TravelerQAEvent.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lsn2/a$d;", "Lsn2/a;", "Lke/a;", "analytics", "", "guestRatingCount", "<init>", "(Lke/a;I)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lke/a;", "()Lke/a;", "b", "I", "()I", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sn2.a$d */
    public static final class d extends AbstractC69419a {

        /* renamed from: a, reason: from kotlin metadata */
        public final ClickStreamEventFragment analytics;

        /* renamed from: b, reason: from kotlin metadata */
        public final int guestRatingCount;

        public d(ClickStreamEventFragment clickStreamEventFragment, int i14) {
            super(null);
            this.analytics = clickStreamEventFragment;
            this.guestRatingCount = i14;
        }

        /* renamed from: a, reason: from getter */
        public final ClickStreamEventFragment getAnalytics() {
            return this.analytics;
        }

        /* renamed from: b, reason: from getter */
        public final int getGuestRatingCount() {
            return this.guestRatingCount;
        }
    }

    /* compiled from: TravelerQAEvent.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lsn2/a$e;", "Lsn2/a;", "<init>", "()V", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sn2.a$e */
    public static final class e extends AbstractC69419a {

        /* renamed from: a */
        @NotNull
        public static final e f278266a = new e();

        public e() {
            super(null);
        }
    }

    /* compiled from: TravelerQAEvent.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m122960d2 = {"Lsn2/a$f;", "Lsn2/a;", "Lke/a;", "analytics", "<init>", "(Lke/a;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lke/a;", "()Lke/a;", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sn2.a$f */
    public static final class f extends AbstractC69419a {

        /* renamed from: a, reason: from kotlin metadata */
        public final ClickStreamEventFragment analytics;

        public f(ClickStreamEventFragment clickStreamEventFragment) {
            super(null);
            this.analytics = clickStreamEventFragment;
        }

        /* renamed from: a, reason: from getter */
        public final ClickStreamEventFragment getAnalytics() {
            return this.analytics;
        }
    }

    /* compiled from: TravelerQAEvent.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m122960d2 = {"Lsn2/a$g;", "Lsn2/a;", "", "newValue", "<init>", "(Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "()Ljava/lang/String;", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sn2.a$g */
    public static final class g extends AbstractC69419a {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final String newValue;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(@NotNull String newValue) {
            super(null);
            Intrinsics.checkNotNullParameter(newValue, "newValue");
            this.newValue = newValue;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getNewValue() {
            return this.newValue;
        }
    }

    /* compiled from: TravelerQAEvent.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m122960d2 = {"Lsn2/a$h;", "Lsn2/a;", "Lke/a;", "analytics", "<init>", "(Lke/a;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lke/a;", "()Lke/a;", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sn2.a$h */
    public static final class h extends AbstractC69419a {

        /* renamed from: a, reason: from kotlin metadata */
        public final ClickStreamEventFragment analytics;

        public h(ClickStreamEventFragment clickStreamEventFragment) {
            super(null);
            this.analytics = clickStreamEventFragment;
        }

        /* renamed from: a, reason: from getter */
        public final ClickStreamEventFragment getAnalytics() {
            return this.analytics;
        }
    }

    /* compiled from: TravelerQAEvent.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m122960d2 = {"Lsn2/a$i;", "Lsn2/a;", "Lke/a;", "analytics", "<init>", "(Lke/a;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lke/a;", "()Lke/a;", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sn2.a$i */
    public static final class i extends AbstractC69419a {

        /* renamed from: a, reason: from kotlin metadata */
        public final ClickStreamEventFragment analytics;

        public i(ClickStreamEventFragment clickStreamEventFragment) {
            super(null);
            this.analytics = clickStreamEventFragment;
        }

        /* renamed from: a, reason: from getter */
        public final ClickStreamEventFragment getAnalytics() {
            return this.analytics;
        }
    }

    /* compiled from: TravelerQAEvent.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005¨\u0006\u0007"}, m122960d2 = {"Lsn2/a$j;", "Lsn2/a;", "Lke/l;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lke/l;", "()Lke/l;", "analytics", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sn2.a$j */
    public static final class j extends AbstractC69419a {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final ClientSideAnalytics analytics;

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClientSideAnalytics getAnalytics() {
            return this.analytics;
        }
    }

    public /* synthetic */ AbstractC69419a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AbstractC69419a() {
    }
}

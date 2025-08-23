package ph1;

import bb2.InterfaceC6298b;
import bb2.InterfaceC6299c;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import jh1.DialogData;
import kb2.TripsViewData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.ActivityDateRangeInput;
import md0.DateInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: LXCarouselInteraction.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0007\u0004\u0005\u0006\u0007\b\t\nB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0007\u000b\f\r\u000e\u000f\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lph1/a;", "", "<init>", "()V", PhoneLaunchActivity.TAG, "g", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "b", "d", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lph1/a$a;", "Lph1/a$b;", "Lph1/a$c;", "Lph1/a$d;", "Lph1/a$e;", "Lph1/a$f;", "Lph1/a$g;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ph1.a */
/* loaded from: classes18.dex */
public abstract class AbstractC60047a {

    /* renamed from: a */
    public static final int f238747a = 0;

    /* compiled from: LXCarouselInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\n\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lph1/a$a;", "Lph1/a;", "", "activityId", "Lmd0/fc0;", "dateInput", "Ljh1/c;", "dialogData", "<init>", "(Ljava/lang/String;Lmd0/fc0;Ljh1/c;)V", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/fc0;", "getDateInput", "()Lmd0/fc0;", "d", "Ljh1/c;", "()Ljh1/c;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ph1.a$a */
    public static final class a extends AbstractC60047a {

        /* renamed from: b, reason: from kotlin metadata */
        public final String activityId;

        /* renamed from: c, reason: from kotlin metadata */
        public final DateInput dateInput;

        /* renamed from: d, reason: from kotlin metadata */
        public final DialogData dialogData;

        public a(String str, DateInput dateInput, DialogData dialogData) {
            super(null);
            this.activityId = str;
            this.dateInput = dateInput;
            this.dialogData = dialogData;
        }

        /* renamed from: a, reason: from getter */
        public final String getActivityId() {
            return this.activityId;
        }

        /* renamed from: b, reason: from getter */
        public final DialogData getDialogData() {
            return this.dialogData;
        }
    }

    /* compiled from: LXCarouselInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\n\u0010\u0010R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000e\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lph1/a$b;", "Lph1/a;", "", "activityId", "Lmd0/d1;", "dateRange", "Ljh1/c;", "dialogData", "<init>", "(Ljava/lang/String;Lmd0/d1;Ljh1/c;)V", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/d1;", "()Lmd0/d1;", "d", "Ljh1/c;", "()Ljh1/c;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ph1.a$b */
    public static final class b extends AbstractC60047a {

        /* renamed from: b, reason: from kotlin metadata */
        public final String activityId;

        /* renamed from: c, reason: from kotlin metadata */
        public final ActivityDateRangeInput dateRange;

        /* renamed from: d, reason: from kotlin metadata */
        public final DialogData dialogData;

        public b(String str, ActivityDateRangeInput activityDateRangeInput, DialogData dialogData) {
            super(null);
            this.activityId = str;
            this.dateRange = activityDateRangeInput;
            this.dialogData = dialogData;
        }

        /* renamed from: a, reason: from getter */
        public final String getActivityId() {
            return this.activityId;
        }

        /* renamed from: b, reason: from getter */
        public final ActivityDateRangeInput getDateRange() {
            return this.dateRange;
        }

        /* renamed from: c, reason: from getter */
        public final DialogData getDialogData() {
            return this.dialogData;
        }
    }

    /* compiled from: LXCarouselInteraction.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lph1/a$c;", "Lph1/a;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ph1.a$c */
    public static final /* data */ class c extends AbstractC60047a {

        /* renamed from: b */
        @NotNull
        public static final c f238754b = new c();

        public c() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof c);
        }

        public int hashCode() {
            return 263467907;
        }

        @NotNull
        public String toString() {
            return "LXCarouselShowedActionTrigger";
        }
    }

    /* compiled from: LXCarouselInteraction.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lph1/a$d;", "Lph1/a;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ph1.a$d */
    public static final /* data */ class d extends AbstractC60047a {

        /* renamed from: b */
        @NotNull
        public static final d f238755b = new d();

        public d() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof d);
        }

        public int hashCode() {
            return -816737970;
        }

        @NotNull
        public String toString() {
            return "NoAction";
        }
    }

    /* compiled from: LXCarouselInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lph1/a$e;", "Lph1/a;", "", "webUrl", "<init>", "(Ljava/lang/String;)V", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ph1.a$e */
    public static final class e extends AbstractC60047a {

        /* renamed from: b, reason: from kotlin metadata */
        public final String webUrl;

        public e(String str) {
            super(null);
            this.webUrl = str;
        }

        /* renamed from: a, reason: from getter */
        public final String getWebUrl() {
            return this.webUrl;
        }
    }

    /* compiled from: LXCarouselInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0004\u0010\t¨\u0006\n"}, m122960d2 = {"Lph1/a$f;", "Lph1/a;", "Lbb2/b;", "", "isLoading", "<init>", "(Z)V", "b", "Z", "()Z", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ph1.a$f */
    public static final class f extends AbstractC60047a implements InterfaceC6298b {

        /* renamed from: b, reason: from kotlin metadata */
        public final boolean isLoading;

        public f(boolean z14) {
            super(null);
            this.isLoading = z14;
        }

        @Override // bb2.InterfaceC6298b
        /* renamed from: isLoading, reason: from getter */
        public boolean getIsLoading() {
            return this.isLoading;
        }
    }

    /* compiled from: LXCarouselInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lph1/a$g;", "Lph1/a;", "Lbb2/c;", "Lkb2/k2;", "tripsViewData", "<init>", "(Lkb2/k2;)V", "b", "Lkb2/k2;", "getTripsViewData", "()Lkb2/k2;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ph1.a$g */
    public static final class g extends AbstractC60047a implements InterfaceC6299c {

        /* renamed from: c */
        public static final int f238758c = TripsViewData.f151558e;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final TripsViewData tripsViewData;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(@NotNull TripsViewData tripsViewData) {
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

    public /* synthetic */ AbstractC60047a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AbstractC60047a() {
    }
}

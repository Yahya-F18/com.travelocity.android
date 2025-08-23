package lf2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.common.preparecheckout.LodgingNavigateToCheckoutData;
import kotlin.EnumC73855f;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.g33;
import org.jetbrains.annotations.NotNull;
import sy.RatePlan;

/* compiled from: BottomBar.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\t\u0004\u0005\u0006\u0007\b\t\n\u000b\fB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\t\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015¨\u0006\u0016"}, m122960d2 = {"Llf2/b;", "", "<init>", "()V", "b", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "i", PhoneLaunchActivity.TAG, "h", "e", "d", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", "Llf2/b$a;", "Llf2/b$b;", "Llf2/b$c;", "Llf2/b$d;", "Llf2/b$e;", "Llf2/b$f;", "Llf2/b$g;", "Llf2/b$h;", "Llf2/b$i;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lf2.b */
/* loaded from: classes19.dex */
public abstract class AbstractC43754b {

    /* compiled from: BottomBar.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Llf2/b$a;", "Llf2/b;", "Ltp1/f;", "lodgingTemplate", "<init>", "(Ltp1/f;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ltp1/f;", "getLodgingTemplate", "()Ltp1/f;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lf2.b$a, reason: from toString */
    public static final /* data */ class CheckAvailabilityButtonHandler extends AbstractC43754b {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final EnumC73855f lodgingTemplate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CheckAvailabilityButtonHandler(@NotNull EnumC73855f lodgingTemplate) {
            super(null);
            Intrinsics.checkNotNullParameter(lodgingTemplate, "lodgingTemplate");
            this.lodgingTemplate = lodgingTemplate;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CheckAvailabilityButtonHandler) && this.lodgingTemplate == ((CheckAvailabilityButtonHandler) other).lodgingTemplate;
        }

        public int hashCode() {
            return this.lodgingTemplate.hashCode();
        }

        @NotNull
        public String toString() {
            return "CheckAvailabilityButtonHandler(lodgingTemplate=" + this.lodgingTemplate + ")";
        }
    }

    /* compiled from: BottomBar.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Llf2/b$b;", "Llf2/b;", "Lsy/qt;", "ratePlan", "", "etpSelected", "<init>", "(Lsy/qt;Ljava/lang/Boolean;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lsy/qt;", "()Lsy/qt;", "b", "Ljava/lang/Boolean;", "getEtpSelected", "()Ljava/lang/Boolean;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lf2.b$b */
    public static final class b extends AbstractC43754b {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final RatePlan ratePlan;

        /* renamed from: b, reason: from kotlin metadata */
        public final Boolean etpSelected;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull RatePlan ratePlan, Boolean bool) {
            super(null);
            Intrinsics.checkNotNullParameter(ratePlan, "ratePlan");
            this.ratePlan = ratePlan;
            this.etpSelected = bool;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final RatePlan getRatePlan() {
            return this.ratePlan;
        }

        public /* synthetic */ b(RatePlan ratePlan, Boolean bool, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(ratePlan, (i14 & 2) != 0 ? null : bool);
        }
    }

    /* compiled from: BottomBar.kt */
    @Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0018\u001a\u0004\b\u0014\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Llf2/b$c;", "Llf2/b;", "", "throwable", "Lkotlin/Function0;", "", "retryFunction", "<init>", "(Ljava/lang/Throwable;Lkotlin/jvm/functions/Function0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/Throwable;", "b", "()Ljava/lang/Throwable;", "Lkotlin/jvm/functions/Function0;", "()Lkotlin/jvm/functions/Function0;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lf2.b$c, reason: from toString */
    public static final /* data */ class Error extends AbstractC43754b {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Throwable throwable;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Function0<Unit> retryFunction;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Error(@NotNull Throwable throwable, @NotNull Function0<Unit> retryFunction) {
            super(null);
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            Intrinsics.checkNotNullParameter(retryFunction, "retryFunction");
            this.throwable = throwable;
            this.retryFunction = retryFunction;
        }

        @NotNull
        /* renamed from: a */
        public final Function0<Unit> m137471a() {
            return this.retryFunction;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final Throwable getThrowable() {
            return this.throwable;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Error)) {
                return false;
            }
            Error error = (Error) other;
            return Intrinsics.m123810e(this.throwable, error.throwable) && Intrinsics.m123810e(this.retryFunction, error.retryFunction);
        }

        public int hashCode() {
            return (this.throwable.hashCode() * 31) + this.retryFunction.hashCode();
        }

        @NotNull
        public String toString() {
            return "Error(throwable=" + this.throwable + ", retryFunction=" + this.retryFunction + ")";
        }
    }

    /* compiled from: BottomBar.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Llf2/b$d;", "Llf2/b;", "", "isPrepareCheckoutLoading", "<init>", "(Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "()Z", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lf2.b$d, reason: from toString */
    public static final /* data */ class Loading extends AbstractC43754b {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final boolean isPrepareCheckoutLoading;

        public Loading(boolean z14) {
            super(null);
            this.isPrepareCheckoutLoading = z14;
        }

        /* renamed from: a, reason: from getter */
        public final boolean getIsPrepareCheckoutLoading() {
            return this.isPrepareCheckoutLoading;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Loading) && this.isPrepareCheckoutLoading == ((Loading) other).isPrepareCheckoutLoading;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isPrepareCheckoutLoading);
        }

        @NotNull
        public String toString() {
            return "Loading(isPrepareCheckoutLoading=" + this.isPrepareCheckoutLoading + ")";
        }
    }

    /* compiled from: BottomBar.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Llf2/b$e;", "Llf2/b;", "Lcom/eg/shareduicomponents/common/preparecheckout/LodgingNavigateToCheckoutData;", "data", "<init>", "(Lcom/eg/shareduicomponents/common/preparecheckout/LodgingNavigateToCheckoutData;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lcom/eg/shareduicomponents/common/preparecheckout/LodgingNavigateToCheckoutData;", "()Lcom/eg/shareduicomponents/common/preparecheckout/LodgingNavigateToCheckoutData;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lf2.b$e, reason: from toString */
    public static final /* data */ class NavigateToLodgingCheckoutAction extends AbstractC43754b {

        /* renamed from: b */
        public static final int f175300b = LodgingNavigateToCheckoutData.f44842p;

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final LodgingNavigateToCheckoutData data;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NavigateToLodgingCheckoutAction(@NotNull LodgingNavigateToCheckoutData data) {
            super(null);
            Intrinsics.checkNotNullParameter(data, "data");
            this.data = data;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LodgingNavigateToCheckoutData getData() {
            return this.data;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof NavigateToLodgingCheckoutAction) && Intrinsics.m123810e(this.data, ((NavigateToLodgingCheckoutAction) other).data);
        }

        public int hashCode() {
            return this.data.hashCode();
        }

        @NotNull
        public String toString() {
            return "NavigateToLodgingCheckoutAction(data=" + this.data + ")";
        }
    }

    /* compiled from: BottomBar.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\f\u001a\u0004\b\b\u0010\r¨\u0006\u000e"}, m122960d2 = {"Llf2/b$f;", "Llf2/b;", "Lsy/qt;", "ratePlan", "Ltp1/f;", "lodgingTemplate", "<init>", "(Lsy/qt;Ltp1/f;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lsy/qt;", "b", "()Lsy/qt;", "Ltp1/f;", "()Ltp1/f;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lf2.b$f */
    public static final class f extends AbstractC43754b {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final RatePlan ratePlan;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final EnumC73855f lodgingTemplate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(@NotNull RatePlan ratePlan, @NotNull EnumC73855f lodgingTemplate) {
            super(null);
            Intrinsics.checkNotNullParameter(ratePlan, "ratePlan");
            Intrinsics.checkNotNullParameter(lodgingTemplate, "lodgingTemplate");
            this.ratePlan = ratePlan;
            this.lodgingTemplate = lodgingTemplate;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EnumC73855f getLodgingTemplate() {
            return this.lodgingTemplate;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final RatePlan getRatePlan() {
            return this.ratePlan;
        }
    }

    /* compiled from: BottomBar.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0011\u0010\b¨\u0006\u0014"}, m122960d2 = {"Llf2/b$g;", "Llf2/b;", "", "header", "body", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lf2.b$g, reason: from toString */
    public static final /* data */ class ShowInfoDialog extends AbstractC43754b {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String header;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String body;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShowInfoDialog(String str, @NotNull String body) {
            super(null);
            Intrinsics.checkNotNullParameter(body, "body");
            this.header = str;
            this.body = body;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getBody() {
            return this.body;
        }

        /* renamed from: b, reason: from getter */
        public final String getHeader() {
            return this.header;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ShowInfoDialog)) {
                return false;
            }
            ShowInfoDialog showInfoDialog = (ShowInfoDialog) other;
            return Intrinsics.m123810e(this.header, showInfoDialog.header) && Intrinsics.m123810e(this.body, showInfoDialog.body);
        }

        public int hashCode() {
            String str = this.header;
            return ((str == null ? 0 : str.hashCode()) * 31) + this.body.hashCode();
        }

        @NotNull
        public String toString() {
            return "ShowInfoDialog(header=" + this.header + ", body=" + this.body + ")";
        }
    }

    /* compiled from: BottomBar.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r¨\u0006\u000e"}, m122960d2 = {"Llf2/b$h;", "Llf2/b;", "Lsy/qt;", "ratePlan", "Lmd0/g33;", "targetRef", "<init>", "(Lsy/qt;Lmd0/g33;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lsy/qt;", "()Lsy/qt;", "b", "Lmd0/g33;", "()Lmd0/g33;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lf2.b$h */
    public static final class h extends AbstractC43754b {

        /* renamed from: a, reason: from kotlin metadata */
        public final RatePlan ratePlan;

        /* renamed from: b, reason: from kotlin metadata */
        public final g33 targetRef;

        public h(RatePlan ratePlan, g33 g33Var) {
            super(null);
            this.ratePlan = ratePlan;
            this.targetRef = g33Var;
        }

        /* renamed from: a, reason: from getter */
        public final RatePlan getRatePlan() {
            return this.ratePlan;
        }

        /* renamed from: b, reason: from getter */
        public final g33 getTargetRef() {
            return this.targetRef;
        }
    }

    /* compiled from: BottomBar.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Llf2/b$i;", "Llf2/b;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lf2.b$i */
    public static final /* data */ class i extends AbstractC43754b {

        /* renamed from: a */
        @NotNull
        public static final i f175308a = new i();

        public i() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof i);
        }

        public int hashCode() {
            return 1541617876;
        }

        @NotNull
        public String toString() {
            return "ViewInventoryHandler";
        }
    }

    public /* synthetic */ AbstractC43754b(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AbstractC43754b() {
    }
}

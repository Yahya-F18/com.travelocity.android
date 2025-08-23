package rf2;

import androidx.compose.p019ui.layout.InterfaceC3348w;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.p063eg.shareduicomponents.common.preparecheckout.LodgingNavigateToCheckoutData;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.lr2;
import org.jetbrains.annotations.NotNull;
import p497oy.LodgingAdaptExAnalyticsEvent;
import p681vt.ShoppingAdaptExCampaignEvents;
import sy.RatePlan;
import vc2.PropertyGalleryAnalyticsData;

/* compiled from: PropertyUnitCategorizationInteraction.kt */
@Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0014\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0014\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#$%&'()*+¨\u0006,"}, m122960d2 = {"Lrf2/e0;", "", "<init>", "()V", "o", "p", "n", "q", "b", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "l", "d", "t", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "r", "j", PhoneLaunchActivity.TAG, "g", "h", "i", "m", "k", "e", "s", "Lrf2/e0$a;", "Lrf2/e0$b;", "Lrf2/e0$c;", "Lrf2/e0$d;", "Lrf2/e0$e;", "Lrf2/e0$f;", "Lrf2/e0$g;", "Lrf2/e0$h;", "Lrf2/e0$i;", "Lrf2/e0$j;", "Lrf2/e0$k;", "Lrf2/e0$l;", "Lrf2/e0$m;", "Lrf2/e0$n;", "Lrf2/e0$o;", "Lrf2/e0$p;", "Lrf2/e0$q;", "Lrf2/e0$r;", "Lrf2/e0$s;", "Lrf2/e0$t;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rf2.e0 */
/* loaded from: classes19.dex */
public abstract class AbstractC65360e0 {

    /* compiled from: PropertyUnitCategorizationInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m122960d2 = {"Lrf2/e0$a;", "Lrf2/e0;", "", "url", "<init>", "(Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "()Ljava/lang/String;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rf2.e0$a */
    public static final class a extends AbstractC65360e0 {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final String url;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull String url) {
            super(null);
            Intrinsics.checkNotNullParameter(url, "url");
            this.url = url;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getUrl() {
            return this.url;
        }
    }

    /* compiled from: PropertyUnitCategorizationInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bR\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\n\u001a\u0004\b\t\u0010\f¨\u0006\r"}, m122960d2 = {"Lrf2/e0$b;", "Lrf2/e0;", "", "Loy/t0;", "adaptExEvents", "Lvt/f;", "adaptExCampaignEvents", "<init>", "(Ljava/util/List;Ljava/util/List;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "b", "()Ljava/util/List;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rf2.e0$b */
    public static final class b extends AbstractC65360e0 {

        /* renamed from: a, reason: from kotlin metadata */
        public final List<LodgingAdaptExAnalyticsEvent> adaptExEvents;

        /* renamed from: b, reason: from kotlin metadata */
        public final List<ShoppingAdaptExCampaignEvents> adaptExCampaignEvents;

        public b(List<LodgingAdaptExAnalyticsEvent> list, List<ShoppingAdaptExCampaignEvents> list2) {
            super(null);
            this.adaptExEvents = list;
            this.adaptExCampaignEvents = list2;
        }

        /* renamed from: a */
        public final List<ShoppingAdaptExCampaignEvents> m204486a() {
            return this.adaptExCampaignEvents;
        }

        /* renamed from: b */
        public final List<LodgingAdaptExAnalyticsEvent> m204487b() {
            return this.adaptExEvents;
        }
    }

    /* compiled from: PropertyUnitCategorizationInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lrf2/e0$c;", "Lrf2/e0;", "Landroidx/compose/ui/layout/w;", "layoutCoordinates", "<init>", "(Landroidx/compose/ui/layout/w;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/compose/ui/layout/w;", "getLayoutCoordinates", "()Landroidx/compose/ui/layout/w;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rf2.e0$c */
    public static final class c extends AbstractC65360e0 {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final InterfaceC3348w layoutCoordinates;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(@NotNull InterfaceC3348w layoutCoordinates) {
            super(null);
            Intrinsics.checkNotNullParameter(layoutCoordinates, "layoutCoordinates");
            this.layoutCoordinates = layoutCoordinates;
        }
    }

    /* compiled from: PropertyUnitCategorizationInteraction.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lrf2/e0$d;", "Lrf2/e0;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rf2.e0$d */
    public static final /* data */ class d extends AbstractC65360e0 {

        /* renamed from: a */
        @NotNull
        public static final d f261899a = new d();

        public d() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof d);
        }

        public int hashCode() {
            return 2002099669;
        }

        @NotNull
        public String toString() {
            return "CheckAvailability";
        }
    }

    /* compiled from: PropertyUnitCategorizationInteraction.kt */
    @Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0018\u001a\u0004\b\u0014\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lrf2/e0$e;", "Lrf2/e0;", "", "throwable", "Lkotlin/Function0;", "", "retryFunction", "<init>", "(Ljava/lang/Throwable;Lkotlin/jvm/functions/Function0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/Throwable;", "b", "()Ljava/lang/Throwable;", "Lkotlin/jvm/functions/Function0;", "()Lkotlin/jvm/functions/Function0;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rf2.e0$e, reason: from toString */
    public static final /* data */ class Error extends AbstractC65360e0 {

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
        public final Function0<Unit> m204488a() {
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

    /* compiled from: PropertyUnitCategorizationInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lrf2/e0$f;", "Lrf2/e0;", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "<init>", "(I)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "getIndex", "()I", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rf2.e0$f */
    public static final class f extends AbstractC65360e0 {

        /* renamed from: a, reason: from kotlin metadata */
        public final int index;

        public f(int i14) {
            super(null);
            this.index = i14;
        }
    }

    /* compiled from: PropertyUnitCategorizationInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lrf2/e0$g;", "Lrf2/e0;", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "<init>", "(I)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "getIndex", "()I", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rf2.e0$g */
    public static final class g extends AbstractC65360e0 {

        /* renamed from: a, reason: from kotlin metadata */
        public final int index;

        public g(int i14) {
            super(null);
            this.index = i14;
        }
    }

    /* compiled from: PropertyUnitCategorizationInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lrf2/e0$h;", "Lrf2/e0;", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "scrollDirection", "<init>", "(ILjava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "getIndex", "()I", "b", "Ljava/lang/String;", "getScrollDirection", "()Ljava/lang/String;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rf2.e0$h */
    public static final class h extends AbstractC65360e0 {

        /* renamed from: a, reason: from kotlin metadata */
        public final int index;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final String scrollDirection;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(int i14, @NotNull String scrollDirection) {
            super(null);
            Intrinsics.checkNotNullParameter(scrollDirection, "scrollDirection");
            this.index = i14;
            this.scrollDirection = scrollDirection;
        }
    }

    /* compiled from: PropertyUnitCategorizationInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lrf2/e0$i;", "Lrf2/e0;", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "<init>", "(I)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "getIndex", "()I", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rf2.e0$i */
    public static final class i extends AbstractC65360e0 {

        /* renamed from: a, reason: from kotlin metadata */
        public final int index;

        public i(int i14) {
            super(null);
            this.index = i14;
        }
    }

    /* compiled from: PropertyUnitCategorizationInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lrf2/e0$j;", "Lrf2/e0;", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "<init>", "(I)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "getIndex", "()I", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rf2.e0$j */
    public static final class j extends AbstractC65360e0 {

        /* renamed from: a, reason: from kotlin metadata */
        public final int index;

        public j(int i14) {
            super(null);
            this.index = i14;
        }
    }

    /* compiled from: PropertyUnitCategorizationInteraction.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lrf2/e0$k;", "Lrf2/e0;", "", "isPrepareCheckoutLoading", "<init>", "(Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "()Z", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rf2.e0$k, reason: from toString */
    public static final /* data */ class Loading extends AbstractC65360e0 {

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

    /* compiled from: PropertyUnitCategorizationInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m122960d2 = {"Lrf2/e0$l;", "Lrf2/e0;", "Lmd0/lr2;", "points", "<init>", "(Lmd0/lr2;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/lr2;", "()Lmd0/lr2;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rf2.e0$l */
    public static final class l extends AbstractC65360e0 {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final lr2 points;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(@NotNull lr2 points) {
            super(null);
            Intrinsics.checkNotNullParameter(points, "points");
            this.points = points;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final lr2 getPoints() {
            return this.points;
        }
    }

    /* compiled from: PropertyUnitCategorizationInteraction.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lrf2/e0$m;", "Lrf2/e0;", "Lcom/eg/shareduicomponents/common/preparecheckout/LodgingNavigateToCheckoutData;", "data", "<init>", "(Lcom/eg/shareduicomponents/common/preparecheckout/LodgingNavigateToCheckoutData;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lcom/eg/shareduicomponents/common/preparecheckout/LodgingNavigateToCheckoutData;", "()Lcom/eg/shareduicomponents/common/preparecheckout/LodgingNavigateToCheckoutData;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rf2.e0$m, reason: from toString */
    public static final /* data */ class NavigateToLodgingCheckoutAction extends AbstractC65360e0 {

        /* renamed from: b */
        public static final int f261910b = LodgingNavigateToCheckoutData.f44842p;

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

    /* compiled from: PropertyUnitCategorizationInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m122960d2 = {"Lrf2/e0$n;", "Lrf2/e0;", "Lvc2/b;", "propertyGalleryAnalyticsData", "<init>", "(Lvc2/b;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lvc2/b;", "()Lvc2/b;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rf2.e0$n */
    public static final class n extends AbstractC65360e0 {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final PropertyGalleryAnalyticsData propertyGalleryAnalyticsData;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(@NotNull PropertyGalleryAnalyticsData propertyGalleryAnalyticsData) {
            super(null);
            Intrinsics.checkNotNullParameter(propertyGalleryAnalyticsData, "propertyGalleryAnalyticsData");
            this.propertyGalleryAnalyticsData = propertyGalleryAnalyticsData;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PropertyGalleryAnalyticsData getPropertyGalleryAnalyticsData() {
            return this.propertyGalleryAnalyticsData;
        }
    }

    /* compiled from: PropertyUnitCategorizationInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m122960d2 = {"Lrf2/e0$o;", "Lrf2/e0;", "Lvc2/b;", "propertyGalleryAnalyticsData", "<init>", "(Lvc2/b;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lvc2/b;", "()Lvc2/b;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rf2.e0$o */
    public static final class o extends AbstractC65360e0 {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final PropertyGalleryAnalyticsData propertyGalleryAnalyticsData;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(@NotNull PropertyGalleryAnalyticsData propertyGalleryAnalyticsData) {
            super(null);
            Intrinsics.checkNotNullParameter(propertyGalleryAnalyticsData, "propertyGalleryAnalyticsData");
            this.propertyGalleryAnalyticsData = propertyGalleryAnalyticsData;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PropertyGalleryAnalyticsData getPropertyGalleryAnalyticsData() {
            return this.propertyGalleryAnalyticsData;
        }
    }

    /* compiled from: PropertyUnitCategorizationInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m122960d2 = {"Lrf2/e0$p;", "Lrf2/e0;", "Lvc2/b;", "propertyGalleryAnalyticsData", "<init>", "(Lvc2/b;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lvc2/b;", "()Lvc2/b;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rf2.e0$p */
    public static final class p extends AbstractC65360e0 {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final PropertyGalleryAnalyticsData propertyGalleryAnalyticsData;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(@NotNull PropertyGalleryAnalyticsData propertyGalleryAnalyticsData) {
            super(null);
            Intrinsics.checkNotNullParameter(propertyGalleryAnalyticsData, "propertyGalleryAnalyticsData");
            this.propertyGalleryAnalyticsData = propertyGalleryAnalyticsData;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PropertyGalleryAnalyticsData getPropertyGalleryAnalyticsData() {
            return this.propertyGalleryAnalyticsData;
        }
    }

    /* compiled from: PropertyUnitCategorizationInteraction.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lrf2/e0$r;", "Lrf2/e0;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rf2.e0$r */
    public static final /* data */ class r extends AbstractC65360e0 {

        /* renamed from: a */
        @NotNull
        public static final r f261920a = new r();

        public r() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof r);
        }

        public int hashCode() {
            return -479149968;
        }

        @NotNull
        public String toString() {
            return "ScrollToTopOfRoomContainer";
        }
    }

    /* compiled from: PropertyUnitCategorizationInteraction.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0011\u0010\b¨\u0006\u0014"}, m122960d2 = {"Lrf2/e0$s;", "Lrf2/e0;", "", "header", "body", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rf2.e0$s, reason: from toString */
    public static final /* data */ class ShowInfoDialog extends AbstractC65360e0 {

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

    /* compiled from: PropertyUnitCategorizationInteraction.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lrf2/e0$t;", "Lrf2/e0;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rf2.e0$t */
    public static final /* data */ class t extends AbstractC65360e0 {

        /* renamed from: a */
        @NotNull
        public static final t f261923a = new t();

        public t() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof t);
        }

        public int hashCode() {
            return -529292216;
        }

        @NotNull
        public String toString() {
            return "SuitabilityChangeClicked";
        }
    }

    public /* synthetic */ AbstractC65360e0(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AbstractC65360e0() {
    }

    /* compiled from: PropertyUnitCategorizationInteraction.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0007\u0018\u00002\u00020\u0001BK\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0006¢\u0006\u0004\b\r\u0010\u000eB+\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\r\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R(\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0015\u0010\u0018\u0012\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0010\u0010\u0019R(\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001c\u0010\u0018\u0012\u0004\b\u001e\u0010\u001b\u001a\u0004\b\u001d\u0010\u0019¨\u0006\u001f"}, m122960d2 = {"Lrf2/e0$q;", "Lrf2/e0;", "", "etpSelected", "Lsy/qt;", "ratePlan", "", "", "groundTransportationOfferToken", "Loy/t0;", "adaptExEvents", "Lvt/f;", "adaptExCampaignEvents", "<init>", "(ZLsy/qt;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "(ZLsy/qt;Ljava/util/List;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "b", "()Z", "Lsy/qt;", "d", "()Lsy/qt;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "getAdaptExEvents$annotations", "()V", "e", "getAdaptExCampaignEvents", "getAdaptExCampaignEvents$annotations", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rf2.e0$q */
    public static final class q extends AbstractC65360e0 {

        /* renamed from: a, reason: from kotlin metadata */
        public final boolean etpSelected;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final RatePlan ratePlan;

        /* renamed from: c, reason: from kotlin metadata */
        public final List<String> groundTransportationOfferToken;

        /* renamed from: d, reason: from kotlin metadata */
        public final List<LodgingAdaptExAnalyticsEvent> adaptExEvents;

        /* renamed from: e, reason: from kotlin metadata */
        public final List<ShoppingAdaptExCampaignEvents> adaptExCampaignEvents;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        @Deprecated
        public q(boolean z14, @NotNull RatePlan ratePlan, List<String> list, List<LodgingAdaptExAnalyticsEvent> list2, List<ShoppingAdaptExCampaignEvents> list3) {
            super(null);
            Intrinsics.checkNotNullParameter(ratePlan, "ratePlan");
            this.etpSelected = z14;
            this.ratePlan = ratePlan;
            this.groundTransportationOfferToken = list;
            this.adaptExEvents = list2;
            this.adaptExCampaignEvents = list3;
        }

        /* renamed from: a */
        public final List<LodgingAdaptExAnalyticsEvent> m204496a() {
            return this.adaptExEvents;
        }

        /* renamed from: b, reason: from getter */
        public final boolean getEtpSelected() {
            return this.etpSelected;
        }

        /* renamed from: c */
        public final List<String> m204498c() {
            return this.groundTransportationOfferToken;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final RatePlan getRatePlan() {
            return this.ratePlan;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public q(boolean z14, @NotNull RatePlan ratePlan, List<String> list) {
            this(z14, ratePlan, list, null, null);
            Intrinsics.checkNotNullParameter(ratePlan, "ratePlan");
        }
    }
}

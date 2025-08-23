package hp2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.hotels.utils.HotelDetailConstants;
import kotlin.AbstractC27767l2;
import kotlin.InterfaceC27756j;
import kotlin.InterfaceC27760k;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import md0.y73;
import org.jetbrains.annotations.NotNull;
import q00.SearchLocationQuery;

/* compiled from: SearchLocationInternalAction.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\b\u0002\u0003\u0004\u0005\u0006\u0007\b\t\u0082\u0001\b\n\u000b\f\r\u000e\u000f\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lhp2/a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "h", "g", PhoneLaunchActivity.TAG, "Lhp2/a$a;", "Lhp2/a$b;", "Lhp2/a$c;", "Lhp2/a$d;", "Lhp2/a$e;", "Lhp2/a$f;", "Lhp2/a$g;", "Lhp2/a$h;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hp2.a */
/* loaded from: classes2.dex */
public interface InterfaceC32704a {

    /* compiled from: SearchLocationInternalAction.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m122960d2 = {"Lhp2/a$a;", "Lhp2/a;", "Lfp2/j;", "searchLocationItem", "<init>", "(Lfp2/j;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lfp2/j;", "()Lfp2/j;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hp2.a$a */
    public static final class a implements InterfaceC32704a {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final InterfaceC27756j searchLocationItem;

        public a(@NotNull InterfaceC27756j searchLocationItem) {
            Intrinsics.checkNotNullParameter(searchLocationItem, "searchLocationItem");
            this.searchLocationItem = searchLocationItem;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final InterfaceC27756j getSearchLocationItem() {
            return this.searchLocationItem;
        }
    }

    /* compiled from: SearchLocationInternalAction.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m122960d2 = {"Lhp2/a$b;", "Lhp2/a;", "Lmd0/y73;", "status", "<init>", "(Lmd0/y73;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/y73;", "()Lmd0/y73;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hp2.a$b */
    public static final class b implements InterfaceC32704a {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final y73 status;

        public b(@NotNull y73 status) {
            Intrinsics.checkNotNullParameter(status, "status");
            this.status = status;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final y73 getStatus() {
            return this.status;
        }
    }

    /* compiled from: SearchLocationInternalAction.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m122960d2 = {"Lhp2/a$c;", "Lhp2/a;", "", "input", "<init>", "(Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "()Ljava/lang/String;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hp2.a$c */
    public static final class c implements InterfaceC32704a {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final String input;

        public c(@NotNull String input) {
            Intrinsics.checkNotNullParameter(input, "input");
            this.input = input;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getInput() {
            return this.input;
        }
    }

    /* compiled from: SearchLocationInternalAction.kt */
    @Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\u000e\u001a\u0004\b\n\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lhp2/a$d;", "Lhp2/a;", "Lfp2/k;", "searchLocationBasicItem", "Lkotlin/Function1;", "Lfp2/l2;", "", "eventHandler", "<init>", "(Lfp2/k;Lkotlin/jvm/functions/Function1;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lfp2/k;", "b", "()Lfp2/k;", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hp2.a$d */
    public static final class d implements InterfaceC32704a {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final InterfaceC27760k searchLocationBasicItem;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final Function1<AbstractC27767l2, Unit> eventHandler;

        /* JADX WARN: Multi-variable type inference failed */
        public d(@NotNull InterfaceC27760k searchLocationBasicItem, @NotNull Function1<? super AbstractC27767l2, Unit> eventHandler) {
            Intrinsics.checkNotNullParameter(searchLocationBasicItem, "searchLocationBasicItem");
            Intrinsics.checkNotNullParameter(eventHandler, "eventHandler");
            this.searchLocationBasicItem = searchLocationBasicItem;
            this.eventHandler = eventHandler;
        }

        @NotNull
        /* renamed from: a */
        public final Function1<AbstractC27767l2, Unit> m96879a() {
            return this.eventHandler;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final InterfaceC27760k getSearchLocationBasicItem() {
            return this.searchLocationBasicItem;
        }
    }

    /* compiled from: SearchLocationInternalAction.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m122960d2 = {"Lhp2/a$e;", "Lhp2/a;", "Lq00/c$f;", "searchLocationData", "<init>", "(Lq00/c$f;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lq00/c$f;", "()Lq00/c$f;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hp2.a$e */
    public static final class e implements InterfaceC32704a {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final SearchLocationQuery.SearchLocation searchLocationData;

        public e(@NotNull SearchLocationQuery.SearchLocation searchLocationData) {
            Intrinsics.checkNotNullParameter(searchLocationData, "searchLocationData");
            this.searchLocationData = searchLocationData;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final SearchLocationQuery.SearchLocation getSearchLocationData() {
            return this.searchLocationData;
        }
    }

    /* compiled from: SearchLocationInternalAction.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lhp2/a$f;", "Lhp2/a;", "", HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY, "", "termLength", "<init>", "(JI)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "J", "()J", "b", "I", "()I", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hp2.a$f */
    public static final class f implements InterfaceC32704a {

        /* renamed from: a, reason: from kotlin metadata */
        public final long duration;

        /* renamed from: b, reason: from kotlin metadata */
        public final int termLength;

        public f(long j14, int i14) {
            this.duration = j14;
            this.termLength = i14;
        }

        /* renamed from: a, reason: from getter */
        public final long getDuration() {
            return this.duration;
        }

        /* renamed from: b, reason: from getter */
        public final int getTermLength() {
            return this.termLength;
        }
    }

    /* compiled from: SearchLocationInternalAction.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lhp2/a$g;", "Lhp2/a;", "<init>", "()V", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hp2.a$g */
    public static final class g implements InterfaceC32704a {
    }

    /* compiled from: SearchLocationInternalAction.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lhp2/a$h;", "Lhp2/a;", "<init>", "()V", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hp2.a$h */
    public static final class h implements InterfaceC32704a {
    }
}

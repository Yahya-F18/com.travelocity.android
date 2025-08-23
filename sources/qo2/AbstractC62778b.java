package qo2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.search.utils.PackageEvent;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.SuggestionLink;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ro2.FlightSRPParams;

/* compiled from: FlightSearchFormAction.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\n\u0004\u0005\u0006\u0007\b\t\n\u000b\f\rB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\n\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017¨\u0006\u0018"}, m122960d2 = {"Lqo2/b;", "", "<init>", "()V", PhoneLaunchActivity.TAG, "d", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "h", "i", "j", "b", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "g", "Lqo2/b$a;", "Lqo2/b$b;", "Lqo2/b$c;", "Lqo2/b$d;", "Lqo2/b$e;", "Lqo2/b$f;", "Lqo2/b$g;", "Lqo2/b$h;", "Lqo2/b$i;", "Lqo2/b$j;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qo2.b */
/* loaded from: classes2.dex */
public abstract class AbstractC62778b {

    /* compiled from: FlightSearchFormAction.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lqo2/b$a;", "Lqo2/b;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qo2.b$a */
    public static final /* data */ class a extends AbstractC62778b {

        /* renamed from: a */
        @NotNull
        public static final a f250425a = new a();

        public a() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof a);
        }

        public int hashCode() {
            return 824305278;
        }

        @NotNull
        public String toString() {
            return "FormLoadingFailed";
        }
    }

    /* compiled from: FlightSearchFormAction.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u0005\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lqo2/b$b;", "Lqo2/b;", "Lro2/c;", "flightSRPParams", "", "isFormValid", "<init>", "(Lro2/c;Z)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lro2/c;", "getFlightSRPParams", "()Lro2/c;", "b", "Z", "()Z", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qo2.b$b */
    public static final class b extends AbstractC62778b {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final FlightSRPParams flightSRPParams;

        /* renamed from: b, reason: from kotlin metadata */
        public final boolean isFormValid;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull FlightSRPParams flightSRPParams, boolean z14) {
            super(null);
            Intrinsics.checkNotNullParameter(flightSRPParams, "flightSRPParams");
            this.flightSRPParams = flightSRPParams;
            this.isFormValid = z14;
        }
    }

    /* compiled from: FlightSearchFormAction.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lqo2/b$c;", "Lqo2/b;", "Lro2/c;", "flightSRPParams", "", "isFormValid", "<init>", "(Lro2/c;Z)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lro2/c;", "()Lro2/c;", "b", "Z", "()Z", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qo2.b$c */
    public static final class c extends AbstractC62778b {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final FlightSRPParams flightSRPParams;

        /* renamed from: b, reason: from kotlin metadata */
        public final boolean isFormValid;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(@NotNull FlightSRPParams flightSRPParams, boolean z14) {
            super(null);
            Intrinsics.checkNotNullParameter(flightSRPParams, "flightSRPParams");
            this.flightSRPParams = flightSRPParams;
            this.isFormValid = z14;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightSRPParams getFlightSRPParams() {
            return this.flightSRPParams;
        }

        /* renamed from: b, reason: from getter */
        public final boolean getIsFormValid() {
            return this.isFormValid;
        }
    }

    /* compiled from: FlightSearchFormAction.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lqo2/b$d;", "Lqo2/b;", "Lro2/c;", "flightSRPParams", "", "isFormValid", "<init>", "(Lro2/c;Z)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lro2/c;", "()Lro2/c;", "b", "Z", "()Z", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qo2.b$d */
    public static final class d extends AbstractC62778b {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final FlightSRPParams flightSRPParams;

        /* renamed from: b, reason: from kotlin metadata */
        public final boolean isFormValid;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(@NotNull FlightSRPParams flightSRPParams, boolean z14) {
            super(null);
            Intrinsics.checkNotNullParameter(flightSRPParams, "flightSRPParams");
            this.flightSRPParams = flightSRPParams;
            this.isFormValid = z14;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightSRPParams getFlightSRPParams() {
            return this.flightSRPParams;
        }

        /* renamed from: b, reason: from getter */
        public final boolean getIsFormValid() {
            return this.isFormValid;
        }
    }

    /* compiled from: FlightSearchFormAction.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lqo2/b$e;", "Lqo2/b;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qo2.b$e */
    public static final /* data */ class e extends AbstractC62778b {

        /* renamed from: a */
        @NotNull
        public static final e f250432a = new e();

        public e() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof e);
        }

        public int hashCode() {
            return 1298589163;
        }

        @NotNull
        public String toString() {
            return PackageEvent.NAVIGATION_ITEM_CLICK;
        }
    }

    /* compiled from: FlightSearchFormAction.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m122960d2 = {"Lqo2/b$f;", "Lqo2/b;", "Lro2/c;", "flightSRPParams", "<init>", "(Lro2/c;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lro2/c;", "()Lro2/c;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qo2.b$f */
    public static final class f extends AbstractC62778b {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final FlightSRPParams flightSRPParams;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(@NotNull FlightSRPParams flightSRPParams) {
            super(null);
            Intrinsics.checkNotNullParameter(flightSRPParams, "flightSRPParams");
            this.flightSRPParams = flightSRPParams;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightSRPParams getFlightSRPParams() {
            return this.flightSRPParams;
        }
    }

    /* compiled from: FlightSearchFormAction.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m122960d2 = {"Lqo2/b$g;", "Lqo2/b;", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionLink;", "suggestionLink", "<init>", "(Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionLink;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionLink;", "()Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionLink;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qo2.b$g */
    public static final class g extends AbstractC62778b {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final SuggestionLink suggestionLink;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(@NotNull SuggestionLink suggestionLink) {
            super(null);
            Intrinsics.checkNotNullParameter(suggestionLink, "suggestionLink");
            this.suggestionLink = suggestionLink;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final SuggestionLink getSuggestionLink() {
            return this.suggestionLink;
        }
    }

    /* compiled from: FlightSearchFormAction.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lqo2/b$h;", "Lqo2/b;", "Lro2/c;", "flightSRPParams", "", "isFormValid", "<init>", "(Lro2/c;Z)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lro2/c;", "()Lro2/c;", "b", "Z", "()Z", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qo2.b$h */
    public static final class h extends AbstractC62778b {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final FlightSRPParams flightSRPParams;

        /* renamed from: b, reason: from kotlin metadata */
        public final boolean isFormValid;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(@NotNull FlightSRPParams flightSRPParams, boolean z14) {
            super(null);
            Intrinsics.checkNotNullParameter(flightSRPParams, "flightSRPParams");
            this.flightSRPParams = flightSRPParams;
            this.isFormValid = z14;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightSRPParams getFlightSRPParams() {
            return this.flightSRPParams;
        }

        /* renamed from: b, reason: from getter */
        public final boolean getIsFormValid() {
            return this.isFormValid;
        }
    }

    /* compiled from: FlightSearchFormAction.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lqo2/b$i;", "Lqo2/b;", "Lro2/c;", "flightSRPParams", "", "isFormValid", "<init>", "(Lro2/c;Z)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lro2/c;", "()Lro2/c;", "b", "Z", "()Z", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qo2.b$i */
    public static final class i extends AbstractC62778b {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final FlightSRPParams flightSRPParams;

        /* renamed from: b, reason: from kotlin metadata */
        public final boolean isFormValid;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(@NotNull FlightSRPParams flightSRPParams, boolean z14) {
            super(null);
            Intrinsics.checkNotNullParameter(flightSRPParams, "flightSRPParams");
            this.flightSRPParams = flightSRPParams;
            this.isFormValid = z14;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightSRPParams getFlightSRPParams() {
            return this.flightSRPParams;
        }

        /* renamed from: b, reason: from getter */
        public final boolean getIsFormValid() {
            return this.isFormValid;
        }
    }

    /* compiled from: FlightSearchFormAction.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lqo2/b$j;", "Lqo2/b;", "Lro2/c;", "flightSRPParams", "", "isFormValid", "<init>", "(Lro2/c;Z)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lro2/c;", "()Lro2/c;", "b", "Z", "()Z", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qo2.b$j */
    public static final class j extends AbstractC62778b {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final FlightSRPParams flightSRPParams;

        /* renamed from: b, reason: from kotlin metadata */
        public final boolean isFormValid;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(@NotNull FlightSRPParams flightSRPParams, boolean z14) {
            super(null);
            Intrinsics.checkNotNullParameter(flightSRPParams, "flightSRPParams");
            this.flightSRPParams = flightSRPParams;
            this.isFormValid = z14;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightSRPParams getFlightSRPParams() {
            return this.flightSRPParams;
        }

        /* renamed from: b, reason: from getter */
        public final boolean getIsFormValid() {
            return this.isFormValid;
        }
    }

    public /* synthetic */ AbstractC62778b(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AbstractC62778b() {
    }
}

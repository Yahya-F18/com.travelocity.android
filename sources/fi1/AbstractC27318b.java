package fi1;

import ci1.OfferTripAction;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.ActivityOfferFilterInput;
import md0.DateInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: OfferCardInteractions.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, m122960d2 = {"Lfi1/b;", "", "<init>", "()V", "d", "b", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "Lfi1/b$a;", "Lfi1/b$b;", "Lfi1/b$c;", "Lfi1/b$d;", "Lfi1/b$e;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fi1.b */
/* loaded from: classes18.dex */
public abstract class AbstractC27318b {

    /* compiled from: OfferCardInteractions.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m122960d2 = {"Lfi1/b$a;", "Lfi1/b;", "Lmd0/fc0;", "onDateSelected", "<init>", "(Lmd0/fc0;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/fc0;", "()Lmd0/fc0;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fi1.b$a */
    public static final class a extends AbstractC27318b {

        /* renamed from: a, reason: from kotlin metadata */
        public final DateInput onDateSelected;

        public a(DateInput dateInput) {
            super(null);
            this.onDateSelected = dateInput;
        }

        /* renamed from: a, reason: from getter */
        public final DateInput getOnDateSelected() {
            return this.onDateSelected;
        }
    }

    /* compiled from: OfferCardInteractions.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007R#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lfi1/b$b;", "Lfi1/b;", "Lkotlin/Pair;", "Lmd0/fc0;", "", "onDateUpdated", "<init>", "(Lkotlin/Pair;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkotlin/Pair;", "()Lkotlin/Pair;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fi1.b$b */
    public static final class b extends AbstractC27318b {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final Pair<DateInput, Integer> onDateUpdated;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull Pair<DateInput, Integer> onDateUpdated) {
            super(null);
            Intrinsics.checkNotNullParameter(onDateUpdated, "onDateUpdated");
            this.onDateUpdated = onDateUpdated;
        }

        @NotNull
        /* renamed from: a */
        public final Pair<DateInput, Integer> m81220a() {
            return this.onDateUpdated;
        }
    }

    /* compiled from: OfferCardInteractions.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007R%\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lfi1/b$c;", "Lfi1/b;", "Lkotlin/Pair;", "Lmd0/z2;", "", "onOfferUpdateQueryCall", "<init>", "(Lkotlin/Pair;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkotlin/Pair;", "()Lkotlin/Pair;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fi1.b$c */
    public static final class c extends AbstractC27318b {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final Pair<ActivityOfferFilterInput, String> onOfferUpdateQueryCall;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(@NotNull Pair<ActivityOfferFilterInput, String> onOfferUpdateQueryCall) {
            super(null);
            Intrinsics.checkNotNullParameter(onOfferUpdateQueryCall, "onOfferUpdateQueryCall");
            this.onOfferUpdateQueryCall = onOfferUpdateQueryCall;
        }

        @NotNull
        /* renamed from: a */
        public final Pair<ActivityOfferFilterInput, String> m81221a() {
            return this.onOfferUpdateQueryCall;
        }
    }

    /* compiled from: OfferCardInteractions.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m122960d2 = {"Lfi1/b$d;", "Lfi1/b;", "", "createTrip", "<init>", "(Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "()Ljava/lang/String;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fi1.b$d */
    public static final class d extends AbstractC27318b {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final String createTrip;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(@NotNull String createTrip) {
            super(null);
            Intrinsics.checkNotNullParameter(createTrip, "createTrip");
            this.createTrip = createTrip;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getCreateTrip() {
            return this.createTrip;
        }
    }

    /* compiled from: OfferCardInteractions.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007R%\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lfi1/b$e;", "Lfi1/b;", "Lkotlin/Pair;", "Lfi1/a;", "Lci1/o;", "onOfferTripAction", "<init>", "(Lkotlin/Pair;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkotlin/Pair;", "()Lkotlin/Pair;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fi1.b$e */
    public static final class e extends AbstractC27318b {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final Pair<EnumC27317a, OfferTripAction> onOfferTripAction;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(@NotNull Pair<? extends EnumC27317a, OfferTripAction> onOfferTripAction) {
            super(null);
            Intrinsics.checkNotNullParameter(onOfferTripAction, "onOfferTripAction");
            this.onOfferTripAction = onOfferTripAction;
        }

        @NotNull
        /* renamed from: a */
        public final Pair<EnumC27317a, OfferTripAction> m81223a() {
            return this.onOfferTripAction;
        }
    }

    public /* synthetic */ AbstractC27318b(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AbstractC27318b() {
    }
}

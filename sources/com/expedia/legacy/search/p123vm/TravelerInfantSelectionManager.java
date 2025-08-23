package com.expedia.legacy.search.p123vm;

import com.expedia.bookings.data.TravelerCounts;
import com.expedia.bookings.extensions.ObservableOld;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt3.C78331a;
import vt3.C78332b;
import zs3.InterfaceC88517g;

/* compiled from: TravelerInfantSelectionManager.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R%\u0010\u0007\u001a\u0010\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\"\u0010\u000e\u001a\r\u0012\t\u0012\u00070\f¢\u0006\u0002\b\r0\u000b8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\"\u0010\u0012\u001a\r\u0012\t\u0012\u00070\f¢\u0006\u0002\b\r0\u000b8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u000f\u001a\u0004\b\u0012\u0010\u0011R%\u0010\u0013\u001a\u0010\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\f0\f0\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\b\u001a\u0004\b\u0014\u0010\nR%\u0010\u0015\u001a\u0010\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\f0\f0\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\b\u001a\u0004\b\u0016\u0010\nR%\u0010\u0017\u001a\u0010\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\f0\f0\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\b\u001a\u0004\b\u0018\u0010\n¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/legacy/search/vm/TravelerInfantSelectionManager;", "", "<init>", "()V", "Lvt3/b;", "Lcom/expedia/bookings/data/TravelerCounts;", "kotlin.jvm.PlatformType", "travelersCounts", "Lvt3/b;", "getTravelersCounts", "()Lvt3/b;", "Lvt3/a;", "", "Lkotlin/jvm/internal/EnhancedNullability;", "infantPreferenceSeatingObservable", "Lvt3/a;", "getInfantPreferenceSeatingObservable", "()Lvt3/a;", "isInfantInLapObservable", "infantInSeatObservable", "getInfantInSeatObservable", "tooManyInfantsInLap", "getTooManyInfantsInLap", "tooManyInfantsInSeat", "getTooManyInfantsInSeat", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class TravelerInfantSelectionManager {
    public static final int $stable = 8;

    @NotNull
    private final C78332b<Boolean> infantInSeatObservable;

    @NotNull
    private final C78331a<Boolean> infantPreferenceSeatingObservable;

    @NotNull
    private final C78331a<Boolean> isInfantInLapObservable;

    @NotNull
    private final C78332b<Boolean> tooManyInfantsInLap;

    @NotNull
    private final C78332b<Boolean> tooManyInfantsInSeat;

    @NotNull
    private final C78332b<TravelerCounts> travelersCounts;

    public TravelerInfantSelectionManager() {
        C78332b<TravelerCounts> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.travelersCounts = c78332bM246056c;
        Boolean bool = Boolean.FALSE;
        C78331a<Boolean> c78331aM246047d = C78331a.m246047d(bool);
        Intrinsics.checkNotNullExpressionValue(c78331aM246047d, "createDefault(...)");
        this.infantPreferenceSeatingObservable = c78331aM246047d;
        C78331a<Boolean> c78331aM246047d2 = C78331a.m246047d(bool);
        Intrinsics.checkNotNullExpressionValue(c78331aM246047d2, "createDefault(...)");
        this.isInfantInLapObservable = c78331aM246047d2;
        C78332b<Boolean> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.infantInSeatObservable = c78332bM246056c2;
        C78332b<Boolean> c78332bM246056c3 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c3, "create(...)");
        this.tooManyInfantsInLap = c78332bM246056c3;
        C78332b<Boolean> c78332bM246056c4 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c4, "create(...)");
        this.tooManyInfantsInSeat = c78332bM246056c4;
        ObservableOld.INSTANCE.combineLatest(c78332bM246056c, c78331aM246047d2, new Function2() { // from class: com.expedia.legacy.search.vm.t
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return TravelerInfantSelectionManager._init_$lambda$0((TravelerCounts) obj, (Boolean) obj2);
            }
        }).subscribe(new InterfaceC88517g() { // from class: com.expedia.legacy.search.vm.TravelerInfantSelectionManager.2
            @Override // zs3.InterfaceC88517g
            public final void accept(TravelerInfantSelectionManager$1$1 it) {
                Intrinsics.checkNotNullParameter(it, "it");
                TravelerCounts travelers = it.getTravelers();
                int adults = travelers.getAdults();
                int youths = travelers.getYouths();
                int infants = travelers.getInfants();
                boolean z14 = false;
                TravelerInfantSelectionManager.this.getInfantPreferenceSeatingObservable().onNext(Boolean.valueOf(infants > 0));
                TravelerInfantSelectionManager.this.getTooManyInfantsInLap().onNext(Boolean.valueOf(it.getIsInfantInLap().booleanValue() && infants > adults + youths));
                C78332b<Boolean> tooManyInfantsInSeat = TravelerInfantSelectionManager.this.getTooManyInfantsInSeat();
                if (!it.getIsInfantInLap().booleanValue() && infants > 2 && adults + youths == 1) {
                    z14 = true;
                }
                tooManyInfantsInSeat.onNext(Boolean.valueOf(z14));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TravelerInfantSelectionManager$1$1 _init_$lambda$0(TravelerCounts travelerCounts, Boolean bool) {
        return new TravelerInfantSelectionManager$1$1(travelerCounts, bool);
    }

    @NotNull
    public final C78332b<Boolean> getInfantInSeatObservable() {
        return this.infantInSeatObservable;
    }

    @NotNull
    public final C78331a<Boolean> getInfantPreferenceSeatingObservable() {
        return this.infantPreferenceSeatingObservable;
    }

    @NotNull
    public final C78332b<Boolean> getTooManyInfantsInLap() {
        return this.tooManyInfantsInLap;
    }

    @NotNull
    public final C78332b<Boolean> getTooManyInfantsInSeat() {
        return this.tooManyInfantsInSeat;
    }

    @NotNull
    public final C78332b<TravelerCounts> getTravelersCounts() {
        return this.travelersCounts;
    }

    @NotNull
    public final C78331a<Boolean> isInfantInLapObservable() {
        return this.isInfantInLapObservable;
    }
}

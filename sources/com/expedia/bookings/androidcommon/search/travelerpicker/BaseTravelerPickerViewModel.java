package com.expedia.bookings.androidcommon.search.travelerpicker;

import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.TravelerParams;
import com.expedia.bookings.platformfeatures.LineOfBusiness;
import com.expedia.bookings.utils.StrUtils;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt3.C78331a;
import vt3.C78332b;
import zs3.InterfaceC88517g;

/* compiled from: BaseTravelerPickerViewModel.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0018\b'\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u0005R%\u0010\u0012\u001a\u0010\u0012\f\u0012\n \u0011*\u0004\u0018\u00010\u00100\u00100\u000f8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R%\u0010\u0016\u001a\u0010\u0012\f\u0012\n \u0011*\u0004\u0018\u00010\u00100\u00100\u000f8\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0017\u0010\u0015R\"\u0010\u0019\u001a\r\u0012\t\u0012\u00070\u0006¢\u0006\u0002\b\u00180\u000f8\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0013\u001a\u0004\b\u001a\u0010\u0015R%\u0010\u001c\u001a\u0010\u0012\f\u0012\n \u0011*\u0004\u0018\u00010\u001b0\u001b0\u000f8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0013\u001a\u0004\b\u001d\u0010\u0015R%\u0010 \u001a\u0010\u0012\f\u0012\n \u0011*\u0004\u0018\u00010\u001f0\u001f0\u001e8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b \u0010\"R%\u0010#\u001a\u0010\u0012\f\u0012\n \u0011*\u0004\u0018\u00010\u001f0\u001f0\u001e8\u0006¢\u0006\f\n\u0004\b#\u0010!\u001a\u0004\b#\u0010\"R*\u0010&\u001a\u00020$2\u0006\u0010%\u001a\u00020$8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R%\u0010,\u001a\u0010\u0012\f\u0012\n \u0011*\u0004\u0018\u00010\u001f0\u001f0\u000f8\u0006¢\u0006\f\n\u0004\b,\u0010\u0013\u001a\u0004\b-\u0010\u0015R%\u0010.\u001a\u0010\u0012\f\u0012\n \u0011*\u0004\u0018\u00010\u001f0\u001f0\u000f8\u0006¢\u0006\f\n\u0004\b.\u0010\u0013\u001a\u0004\b/\u0010\u0015R%\u00100\u001a\u0010\u0012\f\u0012\n \u0011*\u0004\u0018\u00010\u001f0\u001f0\u000f8\u0006¢\u0006\f\n\u0004\b0\u0010\u0013\u001a\u0004\b1\u0010\u0015R%\u00102\u001a\u0010\u0012\f\u0012\n \u0011*\u0004\u0018\u00010\u001f0\u001f0\u000f8\u0006¢\u0006\f\n\u0004\b2\u0010\u0013\u001a\u0004\b3\u0010\u0015R%\u00104\u001a\u0010\u0012\f\u0012\n \u0011*\u0004\u0018\u00010\b0\b0\u000f8\u0006¢\u0006\f\n\u0004\b4\u0010\u0013\u001a\u0004\b5\u0010\u0015R%\u00106\u001a\u0010\u0012\f\u0012\n \u0011*\u0004\u0018\u00010\b0\b0\u000f8\u0006¢\u0006\f\n\u0004\b6\u0010\u0013\u001a\u0004\b7\u0010\u0015R%\u00108\u001a\u0010\u0012\f\u0012\n \u0011*\u0004\u0018\u00010\u00100\u00100\u001e8\u0006¢\u0006\f\n\u0004\b8\u0010!\u001a\u0004\b9\u0010\"R%\u0010:\u001a\u0010\u0012\f\u0012\n \u0011*\u0004\u0018\u00010\u00100\u00100\u001e8\u0006¢\u0006\f\n\u0004\b:\u0010!\u001a\u0004\b;\u0010\"¨\u0006<"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/search/travelerpicker/BaseTravelerPickerViewModel;", "", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;)V", "Lcom/expedia/bookings/data/TravelerParams;", "travelers", "", "makeTravelerText", "(Lcom/expedia/bookings/data/TravelerParams;)V", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "getStringSource", "()Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "setStringSource", "Lvt3/a;", "", "kotlin.jvm.PlatformType", "adultTextObservable", "Lvt3/a;", "getAdultTextObservable", "()Lvt3/a;", "childTextObservable", "getChildTextObservable", "Lkotlin/jvm/internal/EnhancedNullability;", "travelerParamsObservable", "getTravelerParamsObservable", "", "guestsTextObservable", "getGuestsTextObservable", "Lvt3/b;", "", "isDefaultSelectionChangedObservable", "Lvt3/b;", "()Lvt3/b;", "isTravelerSelectionChanged", "Lcom/expedia/bookings/platformfeatures/LineOfBusiness;", "value", "lob", "Lcom/expedia/bookings/platformfeatures/LineOfBusiness;", "getLob", "()Lcom/expedia/bookings/platformfeatures/LineOfBusiness;", "setLob", "(Lcom/expedia/bookings/platformfeatures/LineOfBusiness;)V", "enableAdultIncrementStream", "getEnableAdultIncrementStream", "enableAdultDecrementStream", "getEnableAdultDecrementStream", "enableChildIncrementStream", "getEnableChildIncrementStream", "enableChildDecrementStream", "getEnableChildDecrementStream", "adultTravelerCountChangeObservable", "getAdultTravelerCountChangeObservable", "childTravelerCountChangeObservable", "getChildTravelerCountChangeObservable", "childPlusButtonContentDescription", "getChildPlusButtonContentDescription", "childMinusButtonContentDescription", "getChildMinusButtonContentDescription", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public abstract class BaseTravelerPickerViewModel {
    public static final int $stable = 8;

    @NotNull
    private final C78331a<String> adultTextObservable;

    @NotNull
    private final C78331a<Unit> adultTravelerCountChangeObservable;

    @NotNull
    private final C78332b<String> childMinusButtonContentDescription;

    @NotNull
    private final C78332b<String> childPlusButtonContentDescription;

    @NotNull
    private final C78331a<String> childTextObservable;

    @NotNull
    private final C78331a<Unit> childTravelerCountChangeObservable;

    @NotNull
    private final C78331a<Boolean> enableAdultDecrementStream;

    @NotNull
    private final C78331a<Boolean> enableAdultIncrementStream;

    @NotNull
    private final C78331a<Boolean> enableChildDecrementStream;

    @NotNull
    private final C78331a<Boolean> enableChildIncrementStream;

    @NotNull
    private final C78331a<CharSequence> guestsTextObservable;

    @NotNull
    private final C78332b<Boolean> isDefaultSelectionChangedObservable;

    @NotNull
    private final C78332b<Boolean> isTravelerSelectionChanged;

    @NotNull
    private LineOfBusiness lob;

    @NotNull
    private StringSource stringSource;

    @NotNull
    private final C78331a<TravelerParams> travelerParamsObservable;

    public BaseTravelerPickerViewModel(@NotNull StringSource stringSource) {
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        this.stringSource = stringSource;
        C78331a<String> c78331aM246046c = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c, "create(...)");
        this.adultTextObservable = c78331aM246046c;
        C78331a<String> c78331aM246046c2 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c2, "create(...)");
        this.childTextObservable = c78331aM246046c2;
        C78331a<TravelerParams> c78331aM246047d = C78331a.m246047d(new TravelerParams(1, C41063f.m123527n(), C41063f.m123527n(), C41063f.m123527n()));
        Intrinsics.checkNotNullExpressionValue(c78331aM246047d, "createDefault(...)");
        this.travelerParamsObservable = c78331aM246047d;
        C78331a<CharSequence> c78331aM246046c3 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c3, "create(...)");
        this.guestsTextObservable = c78331aM246046c3;
        C78332b<Boolean> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.isDefaultSelectionChangedObservable = c78332bM246056c;
        C78332b<Boolean> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.isTravelerSelectionChanged = c78332bM246056c2;
        this.lob = LineOfBusiness.HOTELS;
        C78331a<Boolean> c78331aM246046c4 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c4, "create(...)");
        this.enableAdultIncrementStream = c78331aM246046c4;
        C78331a<Boolean> c78331aM246046c5 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c5, "create(...)");
        this.enableAdultDecrementStream = c78331aM246046c5;
        C78331a<Boolean> c78331aM246046c6 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c6, "create(...)");
        this.enableChildIncrementStream = c78331aM246046c6;
        C78331a<Boolean> c78331aM246046c7 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c7, "create(...)");
        this.enableChildDecrementStream = c78331aM246046c7;
        C78331a<Unit> c78331aM246046c8 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c8, "create(...)");
        this.adultTravelerCountChangeObservable = c78331aM246046c8;
        C78331a<Unit> c78331aM246046c9 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c9, "create(...)");
        this.childTravelerCountChangeObservable = c78331aM246046c9;
        C78332b<String> c78332bM246056c3 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c3, "create(...)");
        this.childPlusButtonContentDescription = c78332bM246056c3;
        C78332b<String> c78332bM246056c4 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c4, "create(...)");
        this.childMinusButtonContentDescription = c78332bM246056c4;
        c78331aM246047d.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.androidcommon.search.travelerpicker.BaseTravelerPickerViewModel.1
            @Override // zs3.InterfaceC88517g
            public final void accept(TravelerParams travelerParams) {
                BaseTravelerPickerViewModel baseTravelerPickerViewModel = BaseTravelerPickerViewModel.this;
                Intrinsics.m123812g(travelerParams);
                baseTravelerPickerViewModel.makeTravelerText(travelerParams);
                BaseTravelerPickerViewModel.this.getAdultTextObservable().onNext(BaseTravelerPickerViewModel.this.getStringSource().fetchQuantityString(C10001R.plurals.number_of_adults, travelerParams.getNumberOfAdults(), Integer.valueOf(travelerParams.getNumberOfAdults())));
                BaseTravelerPickerViewModel.this.getChildTextObservable().onNext(BaseTravelerPickerViewModel.this.getStringSource().fetchQuantityString(C10001R.plurals.number_of_children, travelerParams.getChildrenAges().size(), Integer.valueOf(travelerParams.getChildrenAges().size())));
            }
        });
    }

    @NotNull
    public final C78331a<String> getAdultTextObservable() {
        return this.adultTextObservable;
    }

    @NotNull
    public final C78331a<Unit> getAdultTravelerCountChangeObservable() {
        return this.adultTravelerCountChangeObservable;
    }

    @NotNull
    public final C78332b<String> getChildMinusButtonContentDescription() {
        return this.childMinusButtonContentDescription;
    }

    @NotNull
    public final C78332b<String> getChildPlusButtonContentDescription() {
        return this.childPlusButtonContentDescription;
    }

    @NotNull
    public final C78331a<String> getChildTextObservable() {
        return this.childTextObservable;
    }

    @NotNull
    public final C78331a<Unit> getChildTravelerCountChangeObservable() {
        return this.childTravelerCountChangeObservable;
    }

    @NotNull
    public final C78331a<Boolean> getEnableAdultDecrementStream() {
        return this.enableAdultDecrementStream;
    }

    @NotNull
    public final C78331a<Boolean> getEnableAdultIncrementStream() {
        return this.enableAdultIncrementStream;
    }

    @NotNull
    public final C78331a<Boolean> getEnableChildDecrementStream() {
        return this.enableChildDecrementStream;
    }

    @NotNull
    public final C78331a<Boolean> getEnableChildIncrementStream() {
        return this.enableChildIncrementStream;
    }

    @NotNull
    public final C78331a<CharSequence> getGuestsTextObservable() {
        return this.guestsTextObservable;
    }

    @NotNull
    public final LineOfBusiness getLob() {
        return this.lob;
    }

    @NotNull
    public final StringSource getStringSource() {
        return this.stringSource;
    }

    @NotNull
    public final C78331a<TravelerParams> getTravelerParamsObservable() {
        return this.travelerParamsObservable;
    }

    @NotNull
    public final C78332b<Boolean> isDefaultSelectionChangedObservable() {
        return this.isDefaultSelectionChangedObservable;
    }

    @NotNull
    public final C78332b<Boolean> isTravelerSelectionChanged() {
        return this.isTravelerSelectionChanged;
    }

    public void makeTravelerText(@NotNull TravelerParams travelers) {
        Intrinsics.checkNotNullParameter(travelers, "travelers");
        int numberOfAdults = travelers.getNumberOfAdults() + travelers.getChildrenAges().size();
        C78331a<CharSequence> c78331a = this.guestsTextObservable;
        LineOfBusiness lineOfBusiness = this.lob;
        c78331a.onNext((lineOfBusiness == LineOfBusiness.PACKAGES || lineOfBusiness == LineOfBusiness.FLIGHTS) ? StrUtils.INSTANCE.formatTravelerString(this.stringSource, numberOfAdults) : StrUtils.formatGuestString(this.stringSource, numberOfAdults));
    }

    public final void setLob(@NotNull LineOfBusiness value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.lob = value;
        TravelerParams travelerParamsM246049e = this.travelerParamsObservable.m246049e();
        Intrinsics.m123812g(travelerParamsM246049e);
        makeTravelerText(travelerParamsM246049e);
    }

    public final void setStringSource(@NotNull StringSource stringSource) {
        Intrinsics.checkNotNullParameter(stringSource, "<set-?>");
        this.stringSource = stringSource;
    }
}

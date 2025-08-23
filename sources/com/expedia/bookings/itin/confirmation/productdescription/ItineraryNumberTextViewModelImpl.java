package com.expedia.bookings.itin.confirmation.productdescription;

import com.expedia.android.trips.C9867R;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.itin.confirmation.utils.ItinConfirmationRepository;
import com.expedia.bookings.itin.tripstore.data.Itin;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.C41076s;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ItineraryNumberTextViewModelImpl.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u0013\u001a\u00020\u000bH\u0016J\u0010\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\nH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR&\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000f¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/bookings/itin/confirmation/productdescription/ItineraryNumberTextViewModelImpl;", "Lcom/expedia/bookings/itin/confirmation/productdescription/ItineraryNumberTextViewModel;", "repository", "Lcom/expedia/bookings/itin/confirmation/utils/ItinConfirmationRepository;", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "<init>", "(Lcom/expedia/bookings/itin/confirmation/utils/ItinConfirmationRepository;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;)V", "setText", "Lkotlin/Function1;", "", "", "getSetText", "()Lkotlin/jvm/functions/Function1;", "setSetText", "(Lkotlin/jvm/functions/Function1;)V", "setContentDesc", "getSetContentDesc", "setSetContentDesc", "bindView", "getFormattedItinNumber", "string", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ItineraryNumberTextViewModelImpl implements ItineraryNumberTextViewModel {
    public static final int $stable = 8;

    @NotNull
    private final ItinConfirmationRepository repository;

    @NotNull
    private Function1<? super String, Unit> setContentDesc;

    @NotNull
    private Function1<? super String, Unit> setText;

    @NotNull
    private final StringSource stringSource;

    public ItineraryNumberTextViewModelImpl(@NotNull ItinConfirmationRepository repository, @NotNull StringSource stringSource) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        this.repository = repository;
        this.stringSource = stringSource;
        this.setText = new Function1() { // from class: com.expedia.bookings.itin.confirmation.productdescription.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ItineraryNumberTextViewModelImpl.setText$lambda$0((String) obj);
            }
        };
        this.setContentDesc = new Function1() { // from class: com.expedia.bookings.itin.confirmation.productdescription.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ItineraryNumberTextViewModelImpl.setContentDesc$lambda$1((String) obj);
            }
        };
    }

    private final String getFormattedItinNumber(String string) {
        char[] charArray = string.toCharArray();
        Intrinsics.checkNotNullExpressionValue(charArray, "toCharArray(...)");
        return ArraysKt___ArraysKt.m123284v0(charArray, " ", null, null, 0, null, null, 62, null) + " ";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setContentDesc$lambda$1(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setText$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    @Override // com.expedia.bookings.itin.confirmation.productdescription.ItineraryNumberTextViewModel
    public void bindView() {
        String tripNumber;
        Itin itin = this.repository.getItin();
        if (itin == null || (tripNumber = itin.getTripNumber()) == null) {
            return;
        }
        getSetText().invoke(this.stringSource.fetchWithPhrase(C9867R.string.itin_confirmation_itinerary_number_text_TEMPLATE, C41076s.m123584f(TuplesKt.m122991a("number", tripNumber))));
        getSetContentDesc().invoke(this.stringSource.fetchWithPhrase(C9867R.string.itin_confirmation_itinerary_number_text_TEMPLATE, C41076s.m123584f(TuplesKt.m122991a("number", getFormattedItinNumber(tripNumber)))));
    }

    @Override // com.expedia.bookings.itin.confirmation.productdescription.ItineraryNumberTextViewModel
    @NotNull
    public Function1<String, Unit> getSetContentDesc() {
        return this.setContentDesc;
    }

    @Override // com.expedia.bookings.itin.confirmation.productdescription.ItineraryNumberTextViewModel
    @NotNull
    public Function1<String, Unit> getSetText() {
        return this.setText;
    }

    @Override // com.expedia.bookings.itin.confirmation.productdescription.ItineraryNumberTextViewModel
    public void setSetContentDesc(@NotNull Function1<? super String, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.setContentDesc = function1;
    }

    @Override // com.expedia.bookings.itin.confirmation.productdescription.ItineraryNumberTextViewModel
    public void setSetText(@NotNull Function1<? super String, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.setText = function1;
    }
}

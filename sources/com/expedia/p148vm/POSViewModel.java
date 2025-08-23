package com.expedia.p148vm;

import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.pos.IPointOfSale;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41076s;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: POSViewModel.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011J\b\u0010\u0012\u001a\u00020\u0007H\u0007J\b\u0010\u0013\u001a\u0004\u0018\u00010\u0011J\u0006\u0010\u0014\u001a\u00020\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/vm/POSViewModel;", "", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "pointOfSale", "Lcom/expedia/bookings/androidcommon/pos/IPointOfSale;", "numberOfPOS", "", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/androidcommon/pos/IPointOfSale;I)V", "getStringSource", "()Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "getPointOfSale", "()Lcom/expedia/bookings/androidcommon/pos/IPointOfSale;", "getNumberOfPOS", "()I", "getCountryText", "", "getFlagIconView", "getContentDescription", "getPOSSelectorVisibility", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class POSViewModel {
    public static final int $stable = 8;
    private final int numberOfPOS;

    @NotNull
    private final IPointOfSale pointOfSale;

    @NotNull
    private final StringSource stringSource;

    public POSViewModel(@NotNull StringSource stringSource, @NotNull IPointOfSale pointOfSale, int i14) {
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(pointOfSale, "pointOfSale");
        this.stringSource = stringSource;
        this.pointOfSale = pointOfSale;
        this.numberOfPOS = i14;
    }

    public final String getContentDescription() {
        return this.stringSource.fetchWithPhrase(C9869R.string.region_pos_cont_desc_TEMPLATE, C41076s.m123584f(TuplesKt.m122991a("countrycode", this.pointOfSale.getThreeLetterCountryCode())));
    }

    public final String getCountryText() {
        return this.pointOfSale.getThreeLetterCountryCode();
    }

    public final int getFlagIconView() {
        return this.pointOfSale.getCountryFlagResId();
    }

    public final int getNumberOfPOS() {
        return this.numberOfPOS;
    }

    public final int getPOSSelectorVisibility() {
        return this.numberOfPOS > 1 ? 0 : 8;
    }

    @NotNull
    public final IPointOfSale getPointOfSale() {
        return this.pointOfSale;
    }

    @NotNull
    public final StringSource getStringSource() {
        return this.stringSource;
    }
}

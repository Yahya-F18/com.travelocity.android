package com.expedia.flights.shared.navigation;

import android.os.Bundle;
import com.expedia.flights.shared.FlightsConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LegProviderImpl.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\f\u0010\u0006\u001a\u00060\u0007j\u0002`\bH\u0016R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, m122960d2 = {"Lcom/expedia/flights/shared/navigation/LegProviderImpl;", "Lcom/expedia/flights/shared/navigation/LegProvider;", "args", "Landroid/os/Bundle;", "<init>", "(Landroid/os/Bundle;)V", "getLegNumber", "", "Lcom/expedia/flights/results/LegNumber;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class LegProviderImpl implements LegProvider {
    public static final int $stable = 8;
    private final Bundle args;

    public LegProviderImpl(Bundle bundle) {
        this.args = bundle;
    }

    @Override // com.expedia.flights.shared.navigation.LegProvider
    public int getLegNumber() throws NumberFormatException {
        Bundle bundle = this.args;
        if (bundle == null) {
            throw new IllegalStateException("LegNumber not passed");
        }
        int i14 = bundle.getInt(FlightsConstants.LEG_NUMBER, -1);
        if (i14 != -1) {
            return i14;
        }
        String string = this.args.getString(FlightsConstants.LEG_NUMBER, "-1");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        int i15 = Integer.parseInt(string);
        if (i15 != -1) {
            return i15;
        }
        throw new IllegalStateException("LegNumber not passed");
    }
}

package com.expedia.bookings.sdui.factory;

import com.expedia.bookings.data.sdui.trips.SDUIButton;
import j23.AbstractC36062d;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsViewHeadingFactory.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J;\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/sdui/factory/TripsViewHeadingFactory;", "", "", "title", "subTitle", "Lcom/expedia/bookings/data/sdui/trips/SDUIButton;", "rightAction", "tag", "Lj23/d$p1;", "create", "(Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/data/sdui/trips/SDUIButton;Ljava/lang/String;)Lj23/d$p1;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface TripsViewHeadingFactory {

    /* compiled from: TripsViewHeadingFactory.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ AbstractC36062d.ViewHeading create$default(TripsViewHeadingFactory tripsViewHeadingFactory, String str, String str2, SDUIButton sDUIButton, String str3, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: create");
            }
            if ((i14 & 2) != 0) {
                str2 = null;
            }
            if ((i14 & 4) != 0) {
                sDUIButton = null;
            }
            if ((i14 & 8) != 0) {
                str3 = null;
            }
            return tripsViewHeadingFactory.create(str, str2, sDUIButton, str3);
        }
    }

    @NotNull
    AbstractC36062d.ViewHeading create(@NotNull String title, String subTitle, SDUIButton rightAction, String tag);
}

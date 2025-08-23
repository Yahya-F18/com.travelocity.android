package com.expedia.bookings.itin.confirmation.share;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: UIStateUIDialog.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/bookings/itin/confirmation/share/UIStateUIDialog;", "", "Error", "Loading", "Lcom/expedia/bookings/itin/confirmation/share/UIStateUIDialog$Error;", "Lcom/expedia/bookings/itin/confirmation/share/UIStateUIDialog$Loading;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface UIStateUIDialog {

    /* compiled from: UIStateUIDialog.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lcom/expedia/bookings/itin/confirmation/share/UIStateUIDialog$Error;", "Lcom/expedia/bookings/itin/confirmation/share/UIStateUIDialog;", "<init>", "()V", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Error implements UIStateUIDialog {
        public static final int $stable = 0;

        @NotNull
        public static final Error INSTANCE = new Error();

        private Error() {
        }
    }

    /* compiled from: UIStateUIDialog.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lcom/expedia/bookings/itin/confirmation/share/UIStateUIDialog$Loading;", "Lcom/expedia/bookings/itin/confirmation/share/UIStateUIDialog;", "<init>", "()V", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Loading implements UIStateUIDialog {
        public static final int $stable = 0;

        @NotNull
        public static final Loading INSTANCE = new Loading();

        private Loading() {
        }
    }
}

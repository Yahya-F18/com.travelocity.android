package com.expedia.bookings.androidcommon.videoplayer;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: VideoState.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/videoplayer/VideoState;", "", "Loading", "Playing", "Error", "Lcom/expedia/bookings/androidcommon/videoplayer/VideoState$Error;", "Lcom/expedia/bookings/androidcommon/videoplayer/VideoState$Loading;", "Lcom/expedia/bookings/androidcommon/videoplayer/VideoState$Playing;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface VideoState {

    /* compiled from: VideoState.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/videoplayer/VideoState$Error;", "Lcom/expedia/bookings/androidcommon/videoplayer/VideoState;", "<init>", "()V", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Error implements VideoState {
        public static final int $stable = 0;

        @NotNull
        public static final Error INSTANCE = new Error();

        private Error() {
        }
    }

    /* compiled from: VideoState.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/videoplayer/VideoState$Loading;", "Lcom/expedia/bookings/androidcommon/videoplayer/VideoState;", "<init>", "()V", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Loading implements VideoState {
        public static final int $stable = 0;

        @NotNull
        public static final Loading INSTANCE = new Loading();

        private Loading() {
        }
    }

    /* compiled from: VideoState.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/videoplayer/VideoState$Playing;", "Lcom/expedia/bookings/androidcommon/videoplayer/VideoState;", "<init>", "()V", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Playing implements VideoState {
        public static final int $stable = 0;

        @NotNull
        public static final Playing INSTANCE = new Playing();

        private Playing() {
        }
    }
}

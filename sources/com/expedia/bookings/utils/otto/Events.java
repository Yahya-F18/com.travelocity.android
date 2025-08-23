package com.expedia.bookings.utils.otto;

import android.os.Handler;
import android.os.Looper;
import com.expedia.bookings.androidcommon.utils.Log;
import ir3.C35451b;

/* loaded from: classes5.dex */
public class Events {
    private static final String TAG = "ExpediaOtto";
    private static C35451b sBus = new BetterBus();

    public static class BetterBus extends C35451b {
        private static final Handler mHandler = new Handler(Looper.getMainLooper());

        @Override // ir3.C35451b
        public void post(final Object obj) {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                super.post(obj);
            } else {
                mHandler.post(new Runnable() { // from class: com.expedia.bookings.utils.otto.Events.BetterBus.3
                    @Override // java.lang.Runnable
                    public void run() {
                        BetterBus.super.post(obj);
                    }
                });
            }
        }

        @Override // ir3.C35451b
        public void register(final Object obj) throws IllegalAccessException, IllegalArgumentException {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                super.register(obj);
            } else {
                mHandler.post(new Runnable() { // from class: com.expedia.bookings.utils.otto.Events.BetterBus.1
                    @Override // java.lang.Runnable
                    public void run() throws IllegalAccessException, IllegalArgumentException {
                        BetterBus.super.register(obj);
                    }
                });
            }
        }

        @Override // ir3.C35451b
        public void unregister(final Object obj) {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                super.unregister(obj);
            } else {
                mHandler.post(new Runnable() { // from class: com.expedia.bookings.utils.otto.Events.BetterBus.2
                    @Override // java.lang.Runnable
                    public void run() {
                        BetterBus.super.unregister(obj);
                    }
                });
            }
        }

        private BetterBus() {
        }
    }

    public static class FinishActivity {
    }

    private Events() {
    }

    public static void post(Object obj) {
        Log.m40565v(TAG, "Posting event: " + obj);
        sBus.post(obj);
    }

    public static void register(Object obj) throws IllegalAccessException, IllegalArgumentException {
        Log.m40565v(TAG, "Registering: " + obj);
        sBus.register(obj);
    }

    public static void resetBus() {
        sBus = new BetterBus();
    }

    public static void unregister(Object obj) {
        Log.m40565v(TAG, "Unregistering: " + obj);
        sBus.unregister(obj);
    }
}

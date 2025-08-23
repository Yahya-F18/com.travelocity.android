package com.expedia.account.util;

import android.os.Handler;
import android.os.Looper;
import com.expedia.bookings.androidcommon.utils.Log;
import ir3.C35451b;

/* loaded from: classes3.dex */
public class Events {
    private static final C35451b sBus = new BetterBus();

    public static class AccountSignInButtonClicked {
        public String email;
        public String password;

        public AccountSignInButtonClicked(String str, String str2) {
            this.email = str;
            this.password = str2;
        }
    }

    public static class BetterBus extends C35451b {
        private static final Handler mHandler = new Handler(Looper.getMainLooper());

        @Override // ir3.C35451b
        public void post(final Object obj) {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                super.post(obj);
            } else {
                mHandler.post(new Runnable() { // from class: com.expedia.account.util.Events.BetterBus.3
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
                mHandler.post(new Runnable() { // from class: com.expedia.account.util.Events.BetterBus.1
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
                mHandler.post(new Runnable() { // from class: com.expedia.account.util.Events.BetterBus.2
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

    public static class CreateAccountButtonClicked {
    }

    public static class ForgotPasswordButtonClicked {
    }

    public static class KeyBoardVisibilityChanged {
        public boolean isVisible;

        public KeyBoardVisibilityChanged(boolean z14) {
            this.isVisible = z14;
        }
    }

    public static class LinkFromFacebookFired {
    }

    public static class ObscureBackgroundDesired {
        public float amount;

        public ObscureBackgroundDesired(float f14) {
            this.amount = f14;
        }
    }

    public static class OverallProgress {
        public boolean forward;
        public float progress;

        public OverallProgress(boolean z14, float f14) {
            this.forward = z14;
            this.progress = f14;
        }
    }

    public static class PartialUserDataChanged {
    }

    public static class SignInButtonClicked {
        public String email;
        public String password;

        public SignInButtonClicked(String str, String str2) {
            this.email = str;
            this.password = str2;
        }
    }

    public static class SignInWithFacebookButtonClicked {
    }

    public static class SignInWithGoogleButtonClicked {
    }

    public static class UserChangedSpamOptin {
        public boolean wantsSpam;

        public UserChangedSpamOptin(boolean z14) {
            this.wantsSpam = z14;
        }
    }

    private Events() {
    }

    public static void post(Object obj) {
        Log.m40564v("Posting event: " + obj);
        sBus.post(obj);
    }

    public static void register(Object obj) throws IllegalAccessException, IllegalArgumentException {
        Log.m40564v("Registering: " + obj);
        sBus.register(obj);
    }

    public static void unregister(Object obj) {
        Log.m40564v("Unregistering: " + obj);
        sBus.unregister(obj);
    }
}

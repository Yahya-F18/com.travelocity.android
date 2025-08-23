package com.qualtrics.digital;

/* loaded from: classes11.dex */
class CrashReporter {
    public static void logCrash(Throwable th4) {
        SiteInterceptService.instance().postErrorLog(th4);
    }

    public static void logCrash(String str, Throwable th4) {
        SiteInterceptService.instance().postErrorLog(str, false, th4);
    }
}

package com.qualtrics.digital;

import android.util.Log;

/* loaded from: classes11.dex */
class QualtricsLog {
    private static final String LOG_TAG = "Qualtrics";
    static QualtricsLogLevel mLogLevel = QualtricsLogLevel.NONE;

    private QualtricsLog() {
    }

    public static void logError(String str) {
        Log.e("Qualtrics", str);
    }

    public static void logInfo(String str) {
        if (mLogLevel == QualtricsLogLevel.INFO) {
            Log.i("Qualtrics", str);
        }
    }

    public static void setLogLevel(QualtricsLogLevel qualtricsLogLevel) {
        mLogLevel = qualtricsLogLevel;
    }

    public static void logError(String str, Throwable th4) {
        Log.e("Qualtrics", str, th4);
    }

    public static void logError(Throwable th4) {
        if (th4 == null || th4.toString() == null) {
            return;
        }
        Log.e("Qualtrics", th4.toString());
    }
}

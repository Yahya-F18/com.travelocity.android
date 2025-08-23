package com.qualtrics.digital;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.util.Log;
import com.qualtrics.C19851R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.regex.Pattern;

/* loaded from: classes11.dex */
public class Qualtrics {
    private static Qualtrics mInstance;
    protected InterceptManager mInterceptManager = null;
    public Properties properties = Properties.instance(null);
    QualtricsWebviewTheme webviewTheme = new QualtricsWebviewTheme(C19851R.drawable.ic_close_black_24dp, Color.parseColor("#F5F5F5"));

    private Qualtrics() {
    }

    public static Qualtrics instance() {
        if (mInstance == null) {
            mInstance = new Qualtrics();
        }
        return mInstance;
    }

    private void logInvalidId(String str) {
        Log.e("Qualtrics", String.format(Locale.US, "Invalid %s, initialization cancelled", str));
    }

    private boolean validateID(String str, String str2) {
        if (str2 == null) {
            return false;
        }
        return Pattern.compile(String.format(Locale.US, "%s_[0-9a-zA-Z]{11,15}", str)).matcher(str2).matches();
    }

    public boolean display(Context context, int i14, boolean z14) {
        try {
            InterceptManager interceptManager = this.mInterceptManager;
            if (interceptManager != null) {
                return interceptManager.display(context, i14, z14);
            }
            return false;
        } catch (Throwable th4) {
            CrashReporter.logCrash(th4);
            return false;
        }
    }

    public boolean displayIntercept(Context context, String str, int i14, boolean z14) {
        try {
            InterceptManager interceptManager = this.mInterceptManager;
            if (interceptManager != null) {
                return interceptManager.displayIntercept(context, str, i14, z14);
            }
            return false;
        } catch (Throwable th4) {
            CrashReporter.logCrash(th4);
            return false;
        }
    }

    public void displayTarget(Context context, String str) {
        displayTarget(context, str, 0, false);
    }

    public void evaluateIntercept(String str, IQualtricsCallback iQualtricsCallback) {
        try {
            InterceptManager interceptManager = this.mInterceptManager;
            if (interceptManager != null) {
                interceptManager.mClientCallbackUtils.setEvaluateInterceptCallback(iQualtricsCallback);
                this.mInterceptManager.evaluateIntercept(str);
            } else {
                Log.e("Qualtrics", "Cannot evaluate logic, SDK has not been initialized");
                iQualtricsCallback.run(new TargetingResult(TargetingResultStatus.error, null, new Exception("Cannot evaluate logic, SDK has not been initialized")));
            }
        } catch (Throwable th4) {
            CrashReporter.logCrash(th4);
        }
    }

    public void evaluateProject(IQualtricsProjectEvaluationCallback iQualtricsProjectEvaluationCallback) {
        try {
            InterceptManager interceptManager = this.mInterceptManager;
            if (interceptManager != null) {
                interceptManager.mClientCallbackUtils.setEvaluateProjectCallback(iQualtricsProjectEvaluationCallback);
                this.mInterceptManager.evaluateProject();
                return;
            }
            Log.e("Qualtrics", "Cannot evaluate logic, SDK has not been initialized");
            TargetingResult targetingResult = new TargetingResult(TargetingResultStatus.error, null, new Exception("Cannot evaluate logic, SDK has not been initialized"));
            HashMap map = new HashMap();
            map.put("Error", targetingResult);
            iQualtricsProjectEvaluationCallback.run(map);
        } catch (Throwable th4) {
            CrashReporter.logCrash(th4);
        }
    }

    public void evaluateTargetingLogic(IQualtricsCallback iQualtricsCallback) {
        try {
            InterceptManager interceptManager = this.mInterceptManager;
            if (interceptManager != null) {
                interceptManager.evaluateTargetingLogic(iQualtricsCallback);
            } else {
                Log.e("Qualtrics", "Cannot evaluate logic, SDK has not been initialized");
                iQualtricsCallback.run(new TargetingResult(TargetingResultStatus.error, null, new Exception("Cannot evaluate logic, SDK has not been initialized")));
            }
        } catch (Throwable th4) {
            CrashReporter.logCrash(th4);
        }
    }

    public ArrayList<String> getInitializedIntercepts() {
        InterceptManager interceptManager = this.mInterceptManager;
        return interceptManager != null ? interceptManager.getInitializedIntercepts() : new ArrayList<>();
    }

    public ArrayList<String> getPassingIntercepts() {
        InterceptManager interceptManager = this.mInterceptManager;
        return interceptManager != null ? interceptManager.getPassingIntercepts() : new ArrayList<>();
    }

    public String getQualtricsContactId(String str) {
        return ClientSideInterceptUtils.instance().getQTouchpoint(str);
    }

    public QualtricsWebviewTheme getWebviewTheme() {
        return this.webviewTheme;
    }

    public boolean hide() {
        try {
            InterceptManager interceptManager = this.mInterceptManager;
            if (interceptManager == null) {
                return false;
            }
            interceptManager.hide();
            return true;
        } catch (Throwable th4) {
            CrashReporter.logCrash(th4);
            return false;
        }
    }

    public void initialize(String str, String str2, String str3, Context context) {
        initialize(str, str2, str3, context, null);
    }

    public void initializeProject(String str, String str2, Context context) {
        initializeProject(str, str2, null, context, null);
    }

    public void registerViewVisit(String str) {
        try {
            ViewCounter.instance().registerViewVisit(str);
        } catch (Throwable th4) {
            CrashReporter.logCrash(th4);
        }
    }

    public void resetTimer() {
        DurationTimer.instance().start();
    }

    public void resetViewCounter() {
        ViewCounter.instance().reset();
    }

    public void setCustomNetworkRequestInterceptor(IQualtricsRequestInterceptor iQualtricsRequestInterceptor) {
        RequestInterceptorProvider.getInstance().setRequestHandler(iQualtricsRequestInterceptor);
    }

    public void setEmbeddedFeedbackDialogCloseListener(IQualtricsEmbeddedFeedbackDialogCloseListener iQualtricsEmbeddedFeedbackDialogCloseListener) {
        ClientCallbackUtils.instance().setEmbeddedFeedbackOnCloseListener(iQualtricsEmbeddedFeedbackDialogCloseListener);
    }

    public void setLogLevel(QualtricsLogLevel qualtricsLogLevel) {
        QualtricsLog.setLogLevel(qualtricsLogLevel);
    }

    public void setWebviewTheme(QualtricsWebviewTheme qualtricsWebviewTheme) {
        this.webviewTheme = qualtricsWebviewTheme;
    }

    public void displayTarget(Context context, String str, boolean z14) {
        displayTarget(context, str, 0, z14);
    }

    public void initialize(String str, String str2, String str3, Context context, IQualtricsInitializationCallback iQualtricsInitializationCallback) {
        try {
            if (!validateID("ZN", str2)) {
                logInvalidId("zone ID");
                if (iQualtricsInitializationCallback != null) {
                    iQualtricsInitializationCallback.run(new InitializationResult(Boolean.FALSE, "Invalid Zone ID"));
                    return;
                }
                return;
            }
            if (!validateID("SI", str3)) {
                logInvalidId("intercept ID");
                if (iQualtricsInitializationCallback != null) {
                    iQualtricsInitializationCallback.run(new InitializationResult(Boolean.FALSE, "Invalid Intercept ID"));
                    return;
                }
                return;
            }
            if (str == null) {
                logInvalidId("brand ID");
                if (iQualtricsInitializationCallback != null) {
                    iQualtricsInitializationCallback.run(new InitializationResult(Boolean.FALSE, "Invalid Brand ID"));
                    return;
                }
                return;
            }
            DurationTimer.instance().start();
            QualtricsNotificationManager.createChannel(context);
            this.properties.setContext(context);
            InterceptManager interceptManager = new InterceptManager(str, str2, str3, context, SDKUtils.instance(), ClientCallbackUtils.instance(), ClientSideInterceptUtils.instance());
            this.mInterceptManager = interceptManager;
            if (iQualtricsInitializationCallback != null) {
                interceptManager.loadIntercept(iQualtricsInitializationCallback);
            } else {
                interceptManager.loadIntercept();
            }
        } catch (Throwable th4) {
            CrashReporter.logCrash(th4);
        }
    }

    public void initializeProject(String str, String str2, Context context, IQualtricsProjectInitializationCallback iQualtricsProjectInitializationCallback) {
        initializeProject(str, str2, null, context, iQualtricsProjectInitializationCallback);
    }

    public void displayTarget(Context context, String str, int i14, boolean z14) {
        if (context == null || str == null) {
            return;
        }
        Intent intent = new Intent(context, (Class<?>) QualtricsSurveyActivity.class);
        intent.putExtra("targetURL", str);
        intent.putExtra("autoCloseAtEndOfSurvey", z14);
        intent.setFlags(268435456);
        intent.putExtra("layoutFlags", i14);
        context.startActivity(intent);
    }

    public void initializeProject(String str, String str2, String str3, Context context) {
        initializeProject(str, str2, str3, context, null);
    }

    public boolean display(Context context) {
        return display(context, 0, false);
    }

    public boolean displayIntercept(Context context, String str) {
        return displayIntercept(context, str, 0, false);
    }

    public void initializeProject(String str, String str2, String str3, Context context, IQualtricsProjectInitializationCallback iQualtricsProjectInitializationCallback) {
        try {
            if (!validateID("ZN", str2)) {
                logInvalidId("zone ID");
                if (iQualtricsProjectInitializationCallback != null) {
                    HashMap map = new HashMap();
                    map.put("Error", new InitializationResult(Boolean.FALSE, "Invalid Zone ID"));
                    iQualtricsProjectInitializationCallback.run(map);
                    return;
                }
                return;
            }
            if (str == null) {
                logInvalidId("brand ID");
                if (iQualtricsProjectInitializationCallback != null) {
                    HashMap map2 = new HashMap();
                    map2.put("Error", new InitializationResult(Boolean.FALSE, "Invalid Brand ID"));
                    iQualtricsProjectInitializationCallback.run(map2);
                    return;
                }
                return;
            }
            if (str3 != null && str3.equals("")) {
                str3 = null;
            }
            DurationTimer.instance().start();
            QualtricsNotificationManager.createChannel(context);
            this.properties.setContext(context);
            InterceptManager interceptManager = new InterceptManager(str, str2, context, SDKUtils.instance(), ClientCallbackUtils.instance(), ClientSideInterceptUtils.instance(), str3);
            this.mInterceptManager = interceptManager;
            if (iQualtricsProjectInitializationCallback != null) {
                interceptManager.loadProject(iQualtricsProjectInitializationCallback);
            } else {
                interceptManager.loadProject();
            }
        } catch (Throwable th4) {
            CrashReporter.logCrash(th4);
        }
    }

    public boolean display(Context context, boolean z14) {
        return display(context, 0, z14);
    }

    public boolean displayIntercept(Context context, String str, int i14) {
        return displayIntercept(context, str, i14, false);
    }
}

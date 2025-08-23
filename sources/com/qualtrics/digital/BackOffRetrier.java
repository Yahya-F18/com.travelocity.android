package com.qualtrics.digital;

import java.util.concurrent.TimeUnit;

/* loaded from: classes11.dex */
public class BackOffRetrier {
    private String retrierName;
    private IBackOffRetrierFormulaCallback retryBackOffFormula;
    int retryCount = 0;
    public int retryLimit;

    public BackOffRetrier(String str, int i14, IBackOffRetrierFormulaCallback iBackOffRetrierFormulaCallback) {
        this.retrierName = str;
        this.retryLimit = i14;
        this.retryBackOffFormula = iBackOffRetrierFormulaCallback;
    }

    public void backOffAndRetry(IBackOffRetrierCallback iBackOffRetrierCallback) throws InterruptedException {
        int i14 = this.retryCount;
        if (i14 >= this.retryLimit) {
            QualtricsLog.logInfo("Retrier for " + this.retrierName + " - Exceeded retry limit of " + this.retryLimit + "; No longer retrying");
            return;
        }
        int i15 = i14 + 1;
        this.retryCount = i15;
        int backOffDelay = this.retryBackOffFormula.getBackOffDelay(i15);
        QualtricsLog.logInfo("Retrying " + this.retrierName + " after " + backOffDelay + " seconds");
        try {
            TimeUnit.SECONDS.sleep(backOffDelay);
            iBackOffRetrierCallback.run();
        } catch (InterruptedException unused) {
            QualtricsLog.logError("Error: Retrier for " + this.retrierName + " - thread interrupted while waiting to retry");
            backOffAndRetry(iBackOffRetrierCallback);
        }
    }

    public int getRetryCount() {
        return this.retryCount;
    }

    public void resetRetryCount() {
        this.retryCount = 0;
    }
}

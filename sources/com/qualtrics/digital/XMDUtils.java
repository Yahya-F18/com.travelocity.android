package com.qualtrics.digital;

/* loaded from: classes11.dex */
public class XMDUtils {
    private static final String contactFrequencyRetrierName = "ContactFrequencyRetrier";
    private static XMDUtils instance = null;
    private static final String targetingRetrierName = "TargetingRetrier";
    static String xmdRetryResponseKey = "XMD_RETRY";
    String brandDC;
    String brandId;
    public BackOffRetrier contactFrequencyRetrier;
    String extRefId;
    public boolean isXMDContactAnonymous;
    private IBackOffRetrierFormulaCallback retryBackOffFormula;
    public BackOffRetrier targetingRetrier;
    private int targetingRetryLimit = 3;
    private int contactFrequencyRetryLimit = 3;

    public XMDUtils() {
        IBackOffRetrierFormulaCallback iBackOffRetrierFormulaCallback = new IBackOffRetrierFormulaCallback() { // from class: com.qualtrics.digital.XMDUtils.1
            @Override // com.qualtrics.digital.IBackOffRetrierFormulaCallback
            public int getBackOffDelay(int i14) {
                return (int) (Math.pow(2.0d, i14 - 1) * 2.0d);
            }
        };
        this.retryBackOffFormula = iBackOffRetrierFormulaCallback;
        this.isXMDContactAnonymous = false;
        this.targetingRetrier = new BackOffRetrier(targetingRetrierName, this.targetingRetryLimit, iBackOffRetrierFormulaCallback);
        this.contactFrequencyRetrier = new BackOffRetrier(contactFrequencyRetrierName, this.contactFrequencyRetryLimit, this.retryBackOffFormula);
    }

    public static XMDUtils getInstance() {
        if (instance == null) {
            instance = new XMDUtils();
        }
        return instance;
    }

    public void setXMDImpressionTouchpointParams(String str, String str2, String str3) {
        this.extRefId = str;
        this.brandId = str2;
        this.brandDC = str3;
        this.isXMDContactAnonymous = str == null || str == "";
    }
}

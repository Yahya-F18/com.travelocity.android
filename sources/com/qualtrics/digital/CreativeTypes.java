package com.qualtrics.digital;

/* compiled from: CreativeJsonClasses.java */
/* loaded from: classes11.dex */
class CreativeTypes {
    static final String MOBILE_EMBEDDED_FEEDBACK = "MobileEmbeddedFeedback";
    static final String NOTIFICATION = "MobileNotification";
    static final String POPOVER = "MobilePopOver";

    public static CreativeType getCreativeTypeFromName(String str) {
        str.getClass();
        switch (str) {
            case "MobileEmbeddedFeedback":
                return CreativeType.MobileEmbeddedFeedback;
            case "MobileNotification":
                return CreativeType.MobileNotification;
            case "MobilePopOver":
                return CreativeType.MobilePopOver;
            default:
                QualtricsLog.logError("Creative JSON contains invalid type");
                return null;
        }
    }
}

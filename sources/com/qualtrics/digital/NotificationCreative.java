package com.qualtrics.digital;

import android.content.Context;
import java.util.Map;

/* compiled from: CreativeJsonClasses.java */
/* loaded from: classes11.dex */
class NotificationCreative extends Creative {
    NotificationCreativeDefinition CreativeDefinition;

    @Override // com.qualtrics.digital.Creative
    public boolean display(Context context, String str, String str2, String str3, String str4, int i14, String str5, String str6, Map<String, String> map, boolean z14) {
        if (context == null) {
            return false;
        }
        QualtricsNotificationManager.schedule(context, this.CreativeDefinition.Options, str, str2, str3, str4, z14);
        return true;
    }

    @Override // com.qualtrics.digital.Creative
    public CreativeType getCreativeType() {
        return CreativeType.MobileNotification;
    }
}

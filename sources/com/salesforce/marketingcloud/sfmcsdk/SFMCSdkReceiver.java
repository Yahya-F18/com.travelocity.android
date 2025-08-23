package com.salesforce.marketingcloud.sfmcsdk;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import com.salesforce.marketingcloud.sfmcsdk.components.behaviors.BehaviorType;
import com.salesforce.marketingcloud.sfmcsdk.components.logging.SFMCSdkLogger;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.C41405k;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: SFMCSdkReceiver.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, m122960d2 = {"Lcom/salesforce/marketingcloud/sfmcsdk/SFMCSdkReceiver;", "Landroid/content/BroadcastReceiver;", "()V", "onReceive", "", "context", "Landroid/content/Context;", CancelUrlParams.intent, "Landroid/content/Intent;", "sfmcsdk_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes11.dex */
public final class SFMCSdkReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(@NotNull Context context, @NotNull Intent intent) {
        BehaviorType behaviorTypeFromString;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        String action = intent.getAction();
        if (action == null) {
            action = "";
        }
        String str = action;
        if (StringsKt.m130339n0(str)) {
            return;
        }
        final String strM130409L = C41405k.m130409L(str, context.getApplicationContext().getPackageName() + new Regex(TypeaheadConstants.DOT_VALUE), "", false, 4, null);
        SFMCSdkLogger.INSTANCE.mo58708d("~$SFMCSdkReceiver", new Function0<String>() { // from class: com.salesforce.marketingcloud.sfmcsdk.SFMCSdkReceiver.onReceive.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String invoke() {
                return "onReceive with action: " + strM130409L;
            }
        });
        if (!Intrinsics.m123810e(strM130409L, "android.intent.action.MY_PACKAGE_REPLACED") || (behaviorTypeFromString = BehaviorType.INSTANCE.fromString(strM130409L)) == null) {
            return;
        }
        SFMCSdkJobIntentService.INSTANCE.enqueueSystemBehavior(context, behaviorTypeFromString, intent.getExtras());
    }
}

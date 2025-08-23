package com.salesforce.marketingcloud.sfmcsdk.util;

import android.text.TextUtils;
import com.salesforce.marketingcloud.sfmcsdk.components.logging.SFMCSdkLogger;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: SFMCExtension.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, m122960d2 = {"Lcom/salesforce/marketingcloud/sfmcsdk/util/SFMCExtension;", "", "()V", "TAG", "", "getValidContactKey", "contactKey", "sfmcsdk_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes11.dex */
public final class SFMCExtension {

    @NotNull
    public static final SFMCExtension INSTANCE = new SFMCExtension();

    @NotNull
    public static final String TAG = "~$SFMCExtension";

    private SFMCExtension() {
    }

    @JvmStatic
    public static final String getValidContactKey(@NotNull String contactKey) {
        Intrinsics.checkNotNullParameter(contactKey, "contactKey");
        if (!TextUtils.isEmpty(contactKey) && TextUtils.getTrimmedLength(contactKey) != 0) {
            return StringsKt.m130352t1(contactKey).toString();
        }
        SFMCSdkLogger.INSTANCE.mo58712w(TAG, new Function0<String>() { // from class: com.salesforce.marketingcloud.sfmcsdk.util.SFMCExtension.getValidContactKey.1
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String invoke() {
                return "An empty or blank ContactKey will not be transmitted to the Salesforce servers as its invalid.";
            }
        });
        return null;
    }
}

package com.p063eg.shareduicomponents.identity.atos;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: ATOError.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001B\u001f\b\u0004\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\u0082\u0001\u0002\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lcom/eg/shareduicomponents/identity/atos/CaptchaError;", "Lcom/eg/shareduicomponents/identity/atos/ATOError;", "", "errorMessage", "", "statusCode", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;)V", PhoneLaunchActivity.TAG, "Ljava/lang/String;", "getErrorMessage", "()Ljava/lang/String;", "g", "Ljava/lang/Integer;", "getStatusCode", "()Ljava/lang/Integer;", "Lcom/eg/shareduicomponents/identity/atos/ERROR;", "Lcom/eg/shareduicomponents/identity/atos/NETWORKERROR;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes19.dex */
public abstract class CaptchaError extends ATOError {

    /* renamed from: f, reason: from kotlin metadata */
    public final String errorMessage;

    /* renamed from: g, reason: from kotlin metadata */
    public final Integer statusCode;

    public /* synthetic */ CaptchaError(String str, Integer num, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, num);
    }

    public CaptchaError(String str, Integer num) {
        super(str, num);
        this.errorMessage = str;
        this.statusCode = num;
    }
}

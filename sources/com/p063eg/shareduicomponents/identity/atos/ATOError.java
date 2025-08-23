package com.p063eg.shareduicomponents.identity.atos;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: ATOError.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\f\b\u0017\u0018\u00002\u00060\u0001j\u0002`\u0002B\u001d\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lcom/eg/shareduicomponents/identity/atos/ATOError;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "", "errorMessage", "", "statusCode", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;)V", "d", "Ljava/lang/String;", "getErrorMessage", "()Ljava/lang/String;", "e", "Ljava/lang/Integer;", "getStatusCode", "()Ljava/lang/Integer;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes19.dex */
public class ATOError extends Exception {

    /* renamed from: d, reason: from kotlin metadata */
    public final String errorMessage;

    /* renamed from: e, reason: from kotlin metadata */
    public final Integer statusCode;

    public /* synthetic */ ATOError(String str, Integer num, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i14 & 2) != 0 ? null : num);
    }

    public ATOError(String str, Integer num) {
        super(str);
        this.errorMessage = str;
        this.statusCode = num;
    }
}

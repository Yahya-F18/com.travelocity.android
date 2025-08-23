package com.p063eg.android.core.template.datasources;

import com.expedia.bookings.universallogin.UniversalLoginWebViewClientViewModel;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TemplateRepository.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\f\b\u0001\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lcom/eg/android/core/template/datasources/TemplateResponseErrorException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "", "errorBody", "", UniversalLoginWebViewClientViewModel.PARAM_KEY_CODE, "<init>", "(Ljava/lang/String;I)V", "d", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "e", "I", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()I", "template_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class TemplateResponseErrorException extends Exception {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String errorBody;

    /* renamed from: e, reason: from kotlin metadata */
    public final int code;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateResponseErrorException(@NotNull String errorBody, int i14) {
        super("errorBody: " + errorBody + "\tcode: " + i14);
        Intrinsics.checkNotNullParameter(errorBody, "errorBody");
        this.errorBody = errorBody;
        this.code = i14;
    }

    /* renamed from: a, reason: from getter */
    public final int getCode() {
        return this.code;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getErrorBody() {
        return this.errorBody;
    }
}

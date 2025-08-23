package com.p063eg.android.core.template.models;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.cars.utils.ReqResponseLog;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TemplateState.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\b"}, m122960d2 = {"Lcom/eg/android/core/template/models/TemplateState;", "", "Loading", "Loaded", "Error", "Lcom/eg/android/core/template/models/TemplateState$Error;", "Lcom/eg/android/core/template/models/TemplateState$Loaded;", "Lcom/eg/android/core/template/models/TemplateState$Loading;", "template_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public interface TemplateState {

    /* compiled from: TemplateState.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0019\u001a\u00020\tHÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J=\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÖ\u0003J\t\u0010 \u001a\u00020\tHÖ\u0001J\t\u0010!\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012¨\u0006\""}, m122960d2 = {"Lcom/eg/android/core/template/models/TemplateState$Error;", "Lcom/eg/android/core/template/models/TemplateState;", "type", "Lcom/eg/android/core/template/models/ErrorType;", "throwable", "", "reason", "", "errorCode", "", GrowthMobileProviderImpl.MESSAGE, "<init>", "(Lcom/eg/android/core/template/models/ErrorType;Ljava/lang/Throwable;Ljava/lang/String;ILjava/lang/String;)V", "getType", "()Lcom/eg/android/core/template/models/ErrorType;", "getThrowable", "()Ljava/lang/Throwable;", "getReason", "()Ljava/lang/String;", "getErrorCode", "()I", "getMessage", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "toString", "template_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Error implements TemplateState {
        public static final int $stable = 8;
        private final int errorCode;

        @NotNull
        private final String message;

        @NotNull
        private final String reason;
        private final Throwable throwable;

        @NotNull
        private final ErrorType type;

        public Error() {
            this(null, null, null, 0, null, 31, null);
        }

        public static /* synthetic */ Error copy$default(Error error, ErrorType errorType, Throwable th4, String str, int i14, String str2, int i15, Object obj) {
            if ((i15 & 1) != 0) {
                errorType = error.type;
            }
            if ((i15 & 2) != 0) {
                th4 = error.throwable;
            }
            if ((i15 & 4) != 0) {
                str = error.reason;
            }
            if ((i15 & 8) != 0) {
                i14 = error.errorCode;
            }
            if ((i15 & 16) != 0) {
                str2 = error.message;
            }
            String str3 = str2;
            String str4 = str;
            return error.copy(errorType, th4, str4, i14, str3);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final ErrorType getType() {
            return this.type;
        }

        /* renamed from: component2, reason: from getter */
        public final Throwable getThrowable() {
            return this.throwable;
        }

        @NotNull
        /* renamed from: component3, reason: from getter */
        public final String getReason() {
            return this.reason;
        }

        /* renamed from: component4, reason: from getter */
        public final int getErrorCode() {
            return this.errorCode;
        }

        @NotNull
        /* renamed from: component5, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        @NotNull
        public final Error copy(@NotNull ErrorType type, Throwable throwable, @NotNull String reason, int errorCode, @NotNull String message) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(reason, "reason");
            Intrinsics.checkNotNullParameter(message, "message");
            return new Error(type, throwable, reason, errorCode, message);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Error)) {
                return false;
            }
            Error error = (Error) other;
            return this.type == error.type && Intrinsics.m123810e(this.throwable, error.throwable) && Intrinsics.m123810e(this.reason, error.reason) && this.errorCode == error.errorCode && Intrinsics.m123810e(this.message, error.message);
        }

        public final int getErrorCode() {
            return this.errorCode;
        }

        @NotNull
        public final String getMessage() {
            return this.message;
        }

        @NotNull
        public final String getReason() {
            return this.reason;
        }

        public final Throwable getThrowable() {
            return this.throwable;
        }

        @NotNull
        public final ErrorType getType() {
            return this.type;
        }

        public int hashCode() {
            int iHashCode = this.type.hashCode() * 31;
            Throwable th4 = this.throwable;
            return ((((((iHashCode + (th4 == null ? 0 : th4.hashCode())) * 31) + this.reason.hashCode()) * 31) + Integer.hashCode(this.errorCode)) * 31) + this.message.hashCode();
        }

        @NotNull
        public String toString() {
            return "Error(type=" + this.type + ", throwable=" + this.throwable + ", reason=" + this.reason + ", errorCode=" + this.errorCode + ", message=" + this.message + ")";
        }

        public Error(@NotNull ErrorType type, Throwable th4, @NotNull String reason, int i14, @NotNull String message) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(reason, "reason");
            Intrinsics.checkNotNullParameter(message, "message");
            this.type = type;
            this.throwable = th4;
            this.reason = reason;
            this.errorCode = i14;
            this.message = message;
        }

        /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
            java.lang.NullPointerException
            */
        public /* synthetic */ Error(com.p063eg.android.core.template.models.ErrorType r2, java.lang.Throwable r3, java.lang.String r4, int r5, java.lang.String r6, int r7, kotlin.jvm.internal.DefaultConstructorMarker r8) {
            /*
                r1 = this;
                r8 = r7 & 1
                if (r8 == 0) goto L6
                com.eg.android.core.template.models.ErrorType r2 = com.p063eg.android.core.template.models.ErrorType.GENERIC
            L6:
                r8 = r7 & 2
                if (r8 == 0) goto Lb
                r3 = 0
            Lb:
                r8 = r7 & 4
                java.lang.String r0 = ""
                if (r8 == 0) goto L12
                r4 = r0
            L12:
                r8 = r7 & 8
                if (r8 == 0) goto L17
                r5 = 0
            L17:
                r7 = r7 & 16
                if (r7 == 0) goto L22
                r8 = r0
                r6 = r4
                r7 = r5
                r4 = r2
                r5 = r3
                r3 = r1
                goto L28
            L22:
                r8 = r6
                r7 = r5
                r5 = r3
                r6 = r4
                r3 = r1
                r4 = r2
            L28:
                r3.<init>(r4, r5, r6, r7, r8)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.p063eg.android.core.template.models.TemplateState.Error.<init>(com.eg.android.core.template.models.ErrorType, java.lang.Throwable, java.lang.String, int, java.lang.String, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
        }
    }

    /* compiled from: TemplateState.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, m122960d2 = {"Lcom/eg/android/core/template/models/TemplateState$Loaded;", "Lcom/eg/android/core/template/models/TemplateState;", ReqResponseLog.KEY_RESPONSE, "Lcom/eg/android/core/template/models/TemplateResponse;", "<init>", "(Lcom/eg/android/core/template/models/TemplateResponse;)V", "getResponse", "()Lcom/eg/android/core/template/models/TemplateResponse;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "template_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Loaded implements TemplateState {
        public static final int $stable = 8;

        @NotNull
        private final TemplateResponse response;

        public Loaded(@NotNull TemplateResponse response) {
            Intrinsics.checkNotNullParameter(response, "response");
            this.response = response;
        }

        public static /* synthetic */ Loaded copy$default(Loaded loaded, TemplateResponse templateResponse, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                templateResponse = loaded.response;
            }
            return loaded.copy(templateResponse);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final TemplateResponse getResponse() {
            return this.response;
        }

        @NotNull
        public final Loaded copy(@NotNull TemplateResponse response) {
            Intrinsics.checkNotNullParameter(response, "response");
            return new Loaded(response);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Loaded) && Intrinsics.m123810e(this.response, ((Loaded) other).response);
        }

        @NotNull
        public final TemplateResponse getResponse() {
            return this.response;
        }

        public int hashCode() {
            return this.response.hashCode();
        }

        @NotNull
        public String toString() {
            return "Loaded(response=" + this.response + ")";
        }
    }

    /* compiled from: TemplateState.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m122960d2 = {"Lcom/eg/android/core/template/models/TemplateState$Loading;", "Lcom/eg/android/core/template/models/TemplateState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "template_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Loading implements TemplateState {
        public static final int $stable = 0;

        @NotNull
        public static final Loading INSTANCE = new Loading();

        private Loading() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Loading);
        }

        public int hashCode() {
            return -1269193564;
        }

        @NotNull
        public String toString() {
            return "Loading";
        }
    }
}

package com.expedia.bookings.androidcommon.utils;

import android.content.Context;
import java.io.File;
import java.io.FileNotFoundException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AffiliateTokenSource.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u000eH\u0016J\u0012\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0011H\u0016J\b\u0010\u001a\u001a\u00020\u0011H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\u00020\n8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR*\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u00118V@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/utils/AffiliateTokenSourceIml;", "Lcom/expedia/bookings/androidcommon/utils/AffiliateTokenSource;", "context", "Landroid/content/Context;", "fileCipher", "Lcom/expedia/bookings/androidcommon/utils/FileCipher;", "<init>", "(Landroid/content/Context;Lcom/expedia/bookings/androidcommon/utils/FileCipher;)V", "lContext", "userFileHandle", "Ljava/io/File;", "getUserFileHandle", "()Ljava/io/File;", "deleteAffiliateToken", "", "isAnAffiliate", "value", "", "token", "getToken", "()Ljava/lang/String;", "setToken", "(Ljava/lang/String;)V", "setAffiliateToken", "", "affiliateToken", "getAffiliateToken", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class AffiliateTokenSourceIml implements AffiliateTokenSource {
    public static final int $stable = 8;

    @NotNull
    private final FileCipher fileCipher;

    @NotNull
    private final Context lContext;
    private String token;

    public AffiliateTokenSourceIml(@NotNull Context context, @NotNull FileCipher fileCipher) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fileCipher, "fileCipher");
        this.fileCipher = fileCipher;
        this.lContext = context;
    }

    private final File getUserFileHandle() {
        File fileStreamPath = this.lContext.getFileStreamPath(AffiliateTokenSourceConstants.AFFILIATE_FILENAME);
        Intrinsics.checkNotNullExpressionValue(fileStreamPath, "getFileStreamPath(...)");
        return fileStreamPath;
    }

    @Override // com.expedia.bookings.androidcommon.utils.AffiliateTokenSource
    public boolean deleteAffiliateToken() throws Throwable {
        File fileStreamPath = this.lContext.getFileStreamPath(AffiliateTokenSourceConstants.AFFILIATE_FILENAME);
        setToken(null);
        return fileStreamPath.exists() && fileStreamPath.delete();
    }

    @Override // com.expedia.bookings.androidcommon.utils.AffiliateTokenSource
    @NotNull
    public String getAffiliateToken() throws Throwable {
        File userFileHandle = getUserFileHandle();
        if (!userFileHandle.exists()) {
            throw new FileNotFoundException("The file affiliate_token.dat doesn't exist.");
        }
        setToken(this.fileCipher.loadSecureData(userFileHandle));
        String token = getToken();
        if (token == null || token.length() == 0) {
            userFileHandle.delete();
            throw new IllegalArgumentException("Contents of decrypted affiliate_token.dat file are null or empty");
        }
        String token2 = getToken();
        Intrinsics.m123813h(token2, "null cannot be cast to non-null type kotlin.String");
        return token2;
    }

    @Override // com.expedia.bookings.androidcommon.utils.AffiliateTokenSource
    public String getToken() throws Throwable {
        if (this.token == null) {
            try {
                getAffiliateToken();
            } catch (Exception unused) {
                return null;
            }
        }
        return this.token;
    }

    @Override // com.expedia.bookings.androidcommon.utils.AffiliateTokenSource
    public boolean isAnAffiliate() {
        return getToken() != null;
    }

    @Override // com.expedia.bookings.androidcommon.utils.AffiliateTokenSource
    public void setAffiliateToken(String affiliateToken) throws Throwable {
        if (affiliateToken == null) {
            getUserFileHandle().delete();
        } else if (this.fileCipher.isInitialized()) {
            this.fileCipher.saveSecureData(getUserFileHandle(), affiliateToken);
        }
    }

    @Override // com.expedia.bookings.androidcommon.utils.AffiliateTokenSource
    public void setToken(String str) throws Throwable {
        this.token = str;
        if (str != null) {
            setAffiliateToken(str);
        }
    }

    public /* synthetic */ AffiliateTokenSourceIml(Context context, FileCipher fileCipher, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i14 & 2) != 0 ? new FileCipher(AffiliateTokenSourceConstants.LOCAL_AFFILIATE_FILE_SECRET_KEY) : fileCipher);
    }
}

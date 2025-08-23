package com.expedia.bookings.androidcommon.utils;

import kotlin.Metadata;

/* compiled from: AffiliateTokenSource.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\b\u0010\b\u001a\u00020\tH&J\u0012\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0003H&J\n\u0010\r\u001a\u0004\u0018\u00010\u0003H&J\b\u0010\u000e\u001a\u00020\tH&R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/utils/AffiliateTokenSource;", "", "token", "", "getToken", "()Ljava/lang/String;", "setToken", "(Ljava/lang/String;)V", "deleteAffiliateToken", "", "setAffiliateToken", "", "affiliateToken", "getAffiliateToken", "isAnAffiliate", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface AffiliateTokenSource {
    boolean deleteAffiliateToken();

    String getAffiliateToken();

    String getToken();

    boolean isAnAffiliate();

    void setAffiliateToken(String affiliateToken);

    void setToken(String str);
}

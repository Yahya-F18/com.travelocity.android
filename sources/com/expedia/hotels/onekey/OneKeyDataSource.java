package com.expedia.hotels.onekey;

import kotlin.Metadata;
import md0.SearchContextInput;
import md0.zl2;
import org.jetbrains.annotations.NotNull;
import p604sw.AndroidOneKeyLoyaltyBannerQuery;
import uz2.AbstractC76863d;
import ws3.AbstractC80849q;

/* compiled from: OneKeyDataSource.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001JC\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007H&¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/hotels/onekey/OneKeyDataSource;", "", "", "useLoyaltyCurrency", "Lmd0/zl2;", "pageLocation", "fromPackages", "Lmd0/g73;", "searchContext", "Lws3/q;", "Luz2/d;", "Lsw/a$b;", "getOneKeyData", "(ZLmd0/zl2;Ljava/lang/Boolean;Lmd0/g73;)Lws3/q;", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface OneKeyDataSource {

    /* compiled from: OneKeyDataSource.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ AbstractC80849q getOneKeyData$default(OneKeyDataSource oneKeyDataSource, boolean z14, zl2 zl2Var, Boolean bool, SearchContextInput searchContextInput, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getOneKeyData");
            }
            if ((i14 & 4) != 0) {
                bool = Boolean.FALSE;
            }
            if ((i14 & 8) != 0) {
                searchContextInput = null;
            }
            return oneKeyDataSource.getOneKeyData(z14, zl2Var, bool, searchContextInput);
        }
    }

    @NotNull
    AbstractC80849q<AbstractC76863d<AndroidOneKeyLoyaltyBannerQuery.Data>> getOneKeyData(boolean useLoyaltyCurrency, @NotNull zl2 pageLocation, Boolean fromPackages, SearchContextInput searchContext);
}

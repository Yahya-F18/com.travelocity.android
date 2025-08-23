package up2;

import com.expedia.analytics.legacy.carnival.model.CarnivalConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.ClientInfoInput;
import md0.ContextInput;
import md0.EnumC49272mm;
import md0.IdentityInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: LogExtensions.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a;\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0000*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"", "", "Lmd0/u40;", "contextInput", "viewModelSessionId", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/Map;Lmd0/u40;Ljava/lang/String;)Ljava/util/Map;", "search-tools_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: up2.a */
/* loaded from: classes2.dex */
public final class C76130a {
    @NotNull
    /* renamed from: a */
    public static final Map<String, String> m238399a(@NotNull Map<String, String> map, @NotNull ContextInput contextInput, @NotNull String viewModelSessionId) {
        AbstractC46506w0<String> abstractC46506w0M148364c;
        AbstractC46506w0<EnumC49272mm> abstractC46506w0M148362a;
        AbstractC46506w0<String> abstractC46506w0M163145b;
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        Intrinsics.checkNotNullParameter(viewModelSessionId, "viewModelSessionId");
        try {
            StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            HashMap map2 = new HashMap();
            Intrinsics.m123812g(stackTrace);
            int length = stackTrace.length;
            int i14 = 0;
            int i15 = 0;
            while (i14 < length) {
                StackTraceElement stackTraceElement = stackTrace[i14];
                int i16 = i15 + 1;
                if (4 <= i15 && i15 < 9) {
                    map2.put("stackTrace-" + i15, stackTraceElement.toString());
                }
                i14++;
                i15 = i16;
            }
            Map mapM123597q = C41077t.m123597q(map, map2);
            ClientInfoInput clientInfoInputM146515a = contextInput.m158959c().m146515a();
            String strM146515a = null;
            Pair pairM122991a = TuplesKt.m122991a("appName", String.valueOf(clientInfoInputM146515a != null ? clientInfoInputM146515a.getName() : null));
            ClientInfoInput clientInfoInputM146515a2 = contextInput.m158959c().m146515a();
            Pair pairM122991a2 = TuplesKt.m122991a("versions", String.valueOf((clientInfoInputM146515a2 == null || (abstractC46506w0M163145b = clientInfoInputM146515a2.m163145b()) == null) ? null : abstractC46506w0M163145b.m146515a()));
            IdentityInput identityInputM146515a = contextInput.m158964h().m146515a();
            Pair pairM122991a3 = TuplesKt.m122991a("authState", String.valueOf((identityInputM146515a == null || (abstractC46506w0M148362a = identityInputM146515a.m148362a()) == null) ? null : abstractC46506w0M148362a.m146515a()));
            IdentityInput identityInputM146515a2 = contextInput.m158964h().m146515a();
            Pair pairM122991a4 = TuplesKt.m122991a(CarnivalConstants.APP_OPEN_LAUNCH_RELAUNCH_DUAID, String.valueOf(identityInputM146515a2 != null ? identityInputM146515a2.getDuaid() : null));
            IdentityInput identityInputM146515a3 = contextInput.m158964h().m146515a();
            if (identityInputM146515a3 != null && (abstractC46506w0M148364c = identityInputM146515a3.m148364c()) != null) {
                strM146515a = abstractC46506w0M148364c.m146515a();
            }
            return C41077t.m123599s(mapM123597q, new Pair[]{pairM122991a, pairM122991a2, pairM122991a3, pairM122991a4, TuplesKt.m122991a("expUserId", String.valueOf(strM146515a)), TuplesKt.m122991a(C20314k.a.f69542n, contextInput.getLocale()), TuplesKt.m122991a("siteId", String.valueOf(contextInput.getSiteId())), TuplesKt.m122991a("viewModelSessionId", viewModelSessionId), TuplesKt.m122991a("timestamp", String.valueOf(System.currentTimeMillis()))});
        } catch (Exception e14) {
            return C41077t.m123599s(map, new Pair[]{TuplesKt.m122991a("event", "addUserAndSessionLogDataError"), TuplesKt.m122991a("error", e14.toString())});
        }
    }
}

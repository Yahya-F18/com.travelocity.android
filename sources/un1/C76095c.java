package un1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.af2;
import org.jetbrains.annotations.NotNull;

/* compiled from: MessageUtils.kt */
@Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\u001a=\u0010\u0006\u001a\u00020\u00002\n\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00002\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"", "notificationLocation", "", "isClientSideError", "notificationInModuleModuleName", "notificationInModuleMessageName", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: un1.c */
/* loaded from: classes18.dex */
public final class C76095c {
    @NotNull
    /* renamed from: a */
    public static final String m238220a(String str, boolean z14, String str2, String str3) {
        String str4;
        String lowerCase;
        if (z14) {
            return "client_side";
        }
        if (str == null || str.length() == 0) {
            str = af2.f187801n.toString();
        }
        Locale locale = Locale.ROOT;
        String lowerCase2 = str.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        String lowerCase3 = null;
        String str5 = "";
        if (str2 == null || str2.length() == 0) {
            str4 = "";
        } else {
            if (str2 != null) {
                lowerCase = str2.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            } else {
                lowerCase = null;
            }
            str4 = "_" + lowerCase;
        }
        if (str3 != null && str3.length() != 0) {
            if (str3 != null) {
                lowerCase3 = str3.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
            }
            str5 = "_" + lowerCase3;
        }
        return lowerCase2 + str4 + str5;
    }

    /* renamed from: b */
    public static /* synthetic */ String m238221b(String str, boolean z14, String str2, String str3, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = null;
        }
        if ((i14 & 2) != 0) {
            z14 = false;
        }
        if ((i14 & 4) != 0) {
            str2 = null;
        }
        if ((i14 & 8) != 0) {
            str3 = null;
        }
        return m238220a(str, z14, str2, str3);
    }
}

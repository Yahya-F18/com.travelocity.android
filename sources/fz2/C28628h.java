package fz2;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: CreditCardMasking.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\b\u0010\tJ%\u0010\u000b\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\n\u0018\u00010\n2\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\tJ\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\tJ\u0017\u0010\u0013\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\tJ\u0017\u0010\u0014\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\tJ\u0017\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u0010R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00180\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0019¨\u0006\u001b"}, m122960d2 = {"Lfz2/h;", "", "<init>", "()V", "", "h", "", GrowthMobileProviderImpl.MESSAGE, "i", "(Ljava/lang/String;)Ljava/lang/String;", "", "b", "(Ljava/lang/String;)Ljava/util/List;", "cardString", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Z", "g", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "cardNumber", "d", "", "Lkotlin/text/Regex;", "Ljava/util/List;", "creditCardTypeRegex", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: fz2.h */
/* loaded from: classes2.dex */
public final class C28628h {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final List<Regex> creditCardTypeRegex = new ArrayList();

    /* renamed from: a */
    public final boolean m85256a(@NotNull String cardString) {
        Intrinsics.checkNotNullParameter(cardString, "cardString");
        String strM85258c = m85258c(cardString);
        int i14 = 0;
        boolean z14 = false;
        for (int length = strM85258c.length() - 1; -1 < length; length--) {
            int numericValue = Character.getNumericValue(strM85258c.charAt(length));
            if (z14 && (numericValue = numericValue * 2) > 9) {
                numericValue = (numericValue % 10) + 1;
            }
            i14 += numericValue;
            z14 = !z14;
        }
        return i14 % 10 == 0;
    }

    /* renamed from: b */
    public final List<List<String>> m85257b(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        Regex regex = new Regex("\\b(?:[a-zA-Z]*)((?:\\d[ -.]*?){13,16})\\b");
        ArrayList arrayList = new ArrayList();
        Iterator it = Regex.m130248f(regex, message, 0, 2, null).iterator();
        while (it.hasNext()) {
            List<String> listMo130233c = ((MatchResult) it.next()).mo130233c();
            ArrayList arrayList2 = new ArrayList(C41064g.m123540y(listMo130233c, 10));
            Iterator<T> it4 = listMo130233c.iterator();
            while (it4.hasNext()) {
                arrayList2.add(StringsKt.m130352t1((String) it4.next()).toString());
            }
            List listL0 = CollectionsKt.m123341l0(arrayList2);
            if (!listL0.isEmpty()) {
                arrayList.add(listL0);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }

    /* renamed from: c */
    public final String m85258c(String cardString) {
        return new Regex("[\\s-.]").replace(cardString, "");
    }

    /* renamed from: d */
    public final boolean m85259d(String cardNumber) {
        String strM85258c = m85258c(cardNumber);
        Iterator<T> it = this.creditCardTypeRegex.iterator();
        while (it.hasNext()) {
            if (((Regex) it.next()).m130253h(strM85258c)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: e */
    public final String m85260e(String cardString) {
        return m85261f(cardString) + m85262g(cardString);
    }

    /* renamed from: f */
    public final String m85261f(String cardString) {
        Regex regex = new Regex("\\d");
        String strSubstring = cardString.substring(0, cardString.length() - 4);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return regex.replace(strSubstring, "*");
    }

    /* renamed from: g */
    public final String m85262g(String cardString) {
        String strSubstring = cardString.substring(cardString.length() - 4);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* renamed from: h */
    public final void m85263h() {
        this.creditCardTypeRegex.add(new Regex("^4[0-9]{12}(?:[0-9]{3})?$"));
        this.creditCardTypeRegex.add(new Regex("^5[1-5][0-9]{14}$"));
        this.creditCardTypeRegex.add(new Regex("^3[47][0-9]{13}$"));
        this.creditCardTypeRegex.add(new Regex("^6(?:011|5[0-9]{2})[0-9]{12}$"));
        this.creditCardTypeRegex.add(new Regex("^3(?:0[0-5]|[68][0-9])[0-9]{11}$"));
        this.creditCardTypeRegex.add(new Regex("^(?:2131|1800|35\\d{3})\\d{11}$"));
        this.creditCardTypeRegex.add(new Regex("^(?:5[0678]\\d\\d|6304|6390|67\\d\\d)\\d{8,15}$"));
        this.creditCardTypeRegex.add(new Regex("^(?:62|88)\\d{14,17}$"));
        this.creditCardTypeRegex.add(new Regex("^220[0-4]\\d{12}$"));
        this.creditCardTypeRegex.add(new Regex("^637[0-9]{13}$"));
        this.creditCardTypeRegex.add(new Regex("^(3841|606282|637[0-9]{2})[0-9]{10}$"));
    }

    @NotNull
    /* renamed from: i */
    public final String m85264i(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        List<List<String>> listM85257b = m85257b(message);
        if (listM85257b == null) {
            listM85257b = C41063f.m123527n();
        }
        Iterator<List<String>> it = listM85257b.iterator();
        String strM130407J = message;
        while (it.hasNext()) {
            Iterator<String> it4 = it.next().iterator();
            while (true) {
                if (it4.hasNext()) {
                    String next = it4.next();
                    if (m85259d(next) && m85256a(next)) {
                        strM130407J = C41405k.m130407J(strM130407J, next, m85260e(next), false, 4, null);
                        break;
                    }
                }
            }
        }
        return strM130407J;
    }
}

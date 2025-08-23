package en2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41077t;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p723x0.C81224b;
import p723x0.InterfaceC81233k;
import p723x0.InterfaceC81235m;

/* compiled from: TranslatedReview.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\"%\u0010\u0007\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0004\u0012\u00020\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, m122960d2 = {"Lx0/k;", "Len2/m;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lx0/k;", "e", "()Lx0/k;", "TranslatedReviewSaver", "product_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: en2.p */
/* loaded from: classes2.dex */
public final class C25291p {

    /* renamed from: a */
    @NotNull
    public static final InterfaceC81233k<TranslatedReview, Object> f91179a;

    static {
        final String str = "reviewId";
        final String str2 = TextNodeElement.JSON_PROPERTY_TEXT;
        final String str3 = "title";
        final String str4 = "success";
        f91179a = C81224b.m256789a(new Function2() { // from class: en2.n
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return C25291p.m75056c(str, str2, str3, str4, (InterfaceC81235m) obj, (TranslatedReview) obj2);
            }
        }, new Function1() { // from class: en2.o
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C25291p.m75057d(str, str2, str3, str4, (Map) obj);
            }
        });
    }

    /* renamed from: c */
    public static final Map m75056c(String str, String str2, String str3, String str4, InterfaceC81235m mapSaver, TranslatedReview translatedReview) {
        Intrinsics.checkNotNullParameter(mapSaver, "$this$mapSaver");
        return C41077t.m123594n(TuplesKt.m122991a(str, translatedReview != null ? translatedReview.getReviewId() : null), TuplesKt.m122991a(str2, translatedReview != null ? translatedReview.getText() : null), TuplesKt.m122991a(str3, translatedReview != null ? translatedReview.getTitle() : null), TuplesKt.m122991a(str4, translatedReview != null ? Boolean.valueOf(translatedReview.getIsSuccess()) : null));
    }

    /* renamed from: d */
    public static final TranslatedReview m75057d(String str, String str2, String str3, String str4, Map it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object obj = it.get(str);
        String str5 = obj instanceof String ? (String) obj : null;
        if (str5 == null) {
            str5 = "";
        }
        Object obj2 = it.get(str2);
        String str6 = obj2 instanceof String ? (String) obj2 : null;
        if (str6 == null) {
            str6 = "";
        }
        Object obj3 = it.get(str3);
        String str7 = obj3 instanceof String ? (String) obj3 : null;
        String str8 = str7 != null ? str7 : "";
        Object obj4 = it.get(str4);
        Boolean bool = obj4 instanceof Boolean ? (Boolean) obj4 : null;
        return new TranslatedReview(str5, str6, str8, bool != null ? bool.booleanValue() : false);
    }

    @NotNull
    /* renamed from: e */
    public static final InterfaceC81233k<TranslatedReview, Object> m75058e() {
        return f91179a;
    }
}

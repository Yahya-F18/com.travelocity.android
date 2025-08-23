package androidx.compose.foundation.text;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p724x1.C81400d;

/* compiled from: InlineTextContent.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a#\u0010\u0005\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lx1/d$a;", "", "id", "alternateText", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lx1/d$a;Ljava/lang/String;Ljava/lang/String;)V", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.text.n */
/* loaded from: classes.dex */
public final class C2578n {
    /* renamed from: a */
    public static final void m9869a(@NotNull C81400d.a aVar, @NotNull String str, @NotNull String str2) {
        if (str2.length() <= 0) {
            throw new IllegalArgumentException("alternateText can't be an empty string.");
        }
        aVar.m257455n("androidx.compose.foundation.text.inlineContent", str);
        aVar.m257448g(str2);
        aVar.m257452k();
    }

    /* renamed from: b */
    public static /* synthetic */ void m9870b(C81400d.a aVar, String str, String str2, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            str2 = "�";
        }
        m9869a(aVar, str, str2);
    }
}

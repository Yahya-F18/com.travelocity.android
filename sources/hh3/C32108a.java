package hh3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;

/* compiled from: DeepLinkParserUtils.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a#\u0010\u0005\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lokhttp3/HttpUrl$Builder;", "", "name", "value", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lokhttp3/HttpUrl$Builder;Ljava/lang/String;Ljava/lang/String;)V", "search-entry_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hh3.a */
/* loaded from: classes6.dex */
public final class C32108a {
    /* renamed from: a */
    public static final void m95067a(@NotNull HttpUrl.Builder builder, @NotNull String name, String str) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        Intrinsics.checkNotNullParameter(name, "name");
        if (str == null || str.length() == 0) {
            return;
        }
        builder.addQueryParameter(name, str);
    }
}

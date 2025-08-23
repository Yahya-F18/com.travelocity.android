package sh3;

import android.content.Intent;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchEntryRouter.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0013\u0010\u0001\u001a\u00020\u0000*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0004*\u00020\u0003H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0013\u0010\b\u001a\u00020\u0007*\u00020\u0003H\u0000¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;)Ljava/lang/String;", "Landroid/content/Intent;", "Lokhttp3/HttpUrl;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/content/Intent;)Lokhttp3/HttpUrl;", "", "b", "(Landroid/content/Intent;)Z", "search-entry_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sh3.c */
/* loaded from: classes7.dex */
public final class C68758c {
    /* renamed from: a */
    public static final HttpUrl m214907a(@NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "<this>");
        String stringExtra = intent.getStringExtra("search_entry_deep_link");
        if (stringExtra != null) {
            return HttpUrl.INSTANCE.parse(stringExtra);
        }
        return null;
    }

    /* renamed from: b */
    public static final boolean m214908b(@NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "<this>");
        return intent.getBooleanExtra("navigate_to_result_if_valid_params", true);
    }

    @NotNull
    /* renamed from: c */
    public static final String m214909c(String str) {
        return (str == null || str.length() == 0) ? "CAR_SEARCH_FORM_SCREEN" : str;
    }
}

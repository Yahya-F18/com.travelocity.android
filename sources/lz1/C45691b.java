package lz1;

import android.content.Context;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.stream.Collectors;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.C41405k;
import org.jetbrains.annotations.NotNull;

/* compiled from: ArkoseProtectWebView.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0001\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m122960d2 = {"Llz1/b;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "direct-feedback_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lz1.b */
/* loaded from: classes18.dex */
public final class C45691b {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: ArkoseProtectWebView.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Llz1/b$a;", "", "<init>", "()V", "", "apiKey", "Landroid/content/Context;", "context", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Landroid/content/Context;)Ljava/lang/String;", "direct-feedback_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lz1.b$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m143958a(@NotNull String apiKey, @NotNull Context context) {
            Intrinsics.checkNotNullParameter(apiKey, "apiKey");
            Intrinsics.checkNotNullParameter(context, "context");
            String str = (String) new BufferedReader(new InputStreamReader(context.getAssets().open("arkose/protect.html"))).lines().collect(Collectors.joining(System.getProperty("line.separator")));
            Intrinsics.m123812g(str);
            return C41405k.m130407J(str, "<YOUR_PUBLIC_KEY>", apiKey, false, 4, null);
        }

        public Companion() {
        }
    }
}

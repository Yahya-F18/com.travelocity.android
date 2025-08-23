package ky1;

import android.content.Context;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import io.ably.lib.util.AgentHeaderCreator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.C41407m;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import ri2.C65483a;

/* compiled from: TravelShopExtensionFunctions.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a%\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0000¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"", TextNodeElement.JSON_PROPERTY_TEXT, "", "maxLength", "b", "(Ljava/lang/String;I)Ljava/lang/String;", "Landroid/content/Context;", "context", "baseUrl", "url", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V", "destination_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ky1.a */
/* loaded from: classes18.dex */
public final class C42378a {
    /* renamed from: a */
    public static final void m133489a(@NotNull Context context, @NotNull String baseUrl, @NotNull String url) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        Intrinsics.checkNotNullParameter(url, "url");
        String strReplace = new Regex("https?:\\/\\/(www\\.)?([^\\/]+)(\\.com|\\.net)").replace(url, "");
        C65483a.m204830c(C65483a.f262433a, context, StringsKt.m130358w1(baseUrl, '/') + AgentHeaderCreator.AGENT_DIVIDER + StringsKt.m130362y1(strReplace, '/'), false, false, false, false, false, 124, null);
    }

    @NotNull
    /* renamed from: b */
    public static final String m133490b(@NotNull String text, int i14) {
        Intrinsics.checkNotNullParameter(text, "text");
        if (text.length() <= i14) {
            return text;
        }
        return StringsKt.m130356v1(C41407m.m130429H1(text, i14)).toString() + "…";
    }
}

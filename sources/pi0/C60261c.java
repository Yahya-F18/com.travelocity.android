package pi0;

import bf0.InterfaceC6448a;
import cf0.DatadogContext;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import qi0.RumContext;

/* compiled from: WebViewRumEventContextProvider.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0000\u0018\u0000 \u00102\u00020\u0001:\u0001\tB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000bR\u0016\u0010\u000f\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0011"}, m122960d2 = {"Lpi0/c;", "", "Lbf0/a;", "internalLogger", "<init>", "(Lbf0/a;)V", "Lcf0/a;", "datadogContext", "Lqi0/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcf0/a;)Lqi0/c;", "Lbf0/a;", "", "b", "Z", "rumFeatureDisabled", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "dd-sdk-android-webview_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: pi0.c */
/* loaded from: classes17.dex */
public final class C60261c {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC6448a internalLogger;

    /* renamed from: b, reason: from kotlin metadata */
    public boolean rumFeatureDisabled;

    /* compiled from: WebViewRumEventContextProvider.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: pi0.c$b */
    public static final class b extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final b f239539d = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "You are trying to use the WebView tracking API but the RUM feature was not properly initialized.";
        }
    }

    public C60261c(@NotNull InterfaceC6448a internalLogger) {
        Intrinsics.checkNotNullParameter(internalLogger, "internalLogger");
        this.internalLogger = internalLogger;
    }

    /* renamed from: a */
    public final RumContext m188160a(@NotNull DatadogContext datadogContext) {
        Intrinsics.checkNotNullParameter(datadogContext, "datadogContext");
        if (this.rumFeatureDisabled) {
            return null;
        }
        Map<String, Object> map = datadogContext.m33341e().get("rum");
        Object obj = map != null ? map.get("application_id") : null;
        String str = obj instanceof String ? (String) obj : null;
        Object obj2 = map != null ? map.get("session_id") : null;
        String str2 = obj2 instanceof String ? (String) obj2 : null;
        Object obj3 = map != null ? map.get("session_state") : null;
        String str3 = obj3 instanceof String ? (String) obj3 : null;
        if (str != null) {
            RumContext.Companion companion = RumContext.INSTANCE;
            if (!Intrinsics.m123810e(str, companion.m194496a()) && str2 != null && !Intrinsics.m123810e(str2, companion.m194496a()) && str3 != null && !StringsKt.m130339n0(str3)) {
                return new RumContext(str, str2, str3);
            }
        }
        this.rumFeatureDisabled = true;
        InterfaceC6448a.b.m28025a(this.internalLogger, InterfaceC6448a.c.WARN, InterfaceC6448a.d.USER, b.f239539d, null, false, null, 56, null);
        return null;
    }
}

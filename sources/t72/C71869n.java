package t72;

import android.content.Context;
import android.content.ContextWrapper;
import androidx.appcompat.app.AppCompatActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.risk.trustwidget.api.TrustWidgetAPI;
import com.expedia.risk.trustwidget.model.client.ClientCallback;
import com.expedia.risk.trustwidget.model.client.ClientConfig;
import com.google.android.gms.safetynet.SafetyNet;
import com.google.android.gms.safetynet.SafetyNetClient;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import tz2.InterfaceC74589u;

/* compiled from: Helpers.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0017\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a%\u0010\n\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u0015\u0010\r\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0005¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Landroid/content/Context;", "context", "Landroidx/appcompat/app/AppCompatActivity;", "b", "(Landroid/content/Context;)Landroidx/appcompat/app/AppCompatActivity;", "", "language", "Ltz2/u;", "telemetryProvider", "Lt72/l;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/content/Context;Ljava/lang/String;Ltz2/u;)Lt72/l;", "localeIdentifier", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;)Ljava/lang/String;", "identity_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: t72.n */
/* loaded from: classes19.dex */
public final class C71869n {

    /* compiled from: Helpers.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: t72.n$a */
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function0<String> {

        /* renamed from: d */
        public static final a f288133d = new a();

        public a() {
            super(0, TrustWidgetAPI.class, "getCachedTrustPayload", "getCachedTrustPayload()Ljava/lang/String;", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return TrustWidgetAPI.getCachedTrustPayload();
        }
    }

    /* compiled from: Helpers.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: t72.n$b */
    public /* synthetic */ class b extends FunctionReferenceImpl implements Function3<ClientConfig, Context, ClientCallback<String>, Unit> {

        /* renamed from: d */
        public static final b f288134d = new b();

        public b() {
            super(3, TrustWidgetAPI.class, "getTrustPayloadAsync", "getTrustPayloadAsync(Lcom/expedia/risk/trustwidget/model/client/ClientConfig;Landroid/content/Context;Lcom/expedia/risk/trustwidget/model/client/ClientCallback;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ClientConfig clientConfig, Context context, ClientCallback<String> clientCallback) {
            invoke2(clientConfig, context, clientCallback);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(ClientConfig p04, Context p14, ClientCallback<String> p24) {
            Intrinsics.checkNotNullParameter(p04, "p0");
            Intrinsics.checkNotNullParameter(p14, "p1");
            Intrinsics.checkNotNullParameter(p24, "p2");
            TrustWidgetAPI.getTrustPayloadAsync(p04, p14, p24);
        }
    }

    @NotNull
    /* renamed from: a */
    public static final C71867l m224285a(@NotNull Context context, @NotNull String language, @NotNull InterfaceC74589u telemetryProvider) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(language, "language");
        Intrinsics.checkNotNullParameter(telemetryProvider, "telemetryProvider");
        C71871p c71871p = new C71871p(context, a.f288133d, b.f288134d);
        SafetyNetClient client = SafetyNet.getClient(context);
        Intrinsics.checkNotNullExpressionValue(client, "getClient(...)");
        return new C71867l(c71871p, new C71870o(client), new C71866k(telemetryProvider, language));
    }

    /* renamed from: b */
    public static final AppCompatActivity m224286b(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        while (context instanceof ContextWrapper) {
            if (context instanceof AppCompatActivity) {
                return (AppCompatActivity) context;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        return null;
    }

    @NotNull
    /* renamed from: c */
    public static final String m224287c(@NotNull String localeIdentifier) {
        Intrinsics.checkNotNullParameter(localeIdentifier, "localeIdentifier");
        return StringsKt.m130301U(localeIdentifier, "_", false, 2, null) ? (String) StringsKt.split$default(localeIdentifier, new String[]{"_"}, false, 0, 6, null).get(0) : "en";
    }
}

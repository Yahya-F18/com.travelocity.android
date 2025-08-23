package mi0;

import bf0.InterfaceC6448a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import com.google.gson.C19435m;
import com.google.gson.C19436n;
import com.google.gson.JsonParseException;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import ni0.C55163a;
import oi0.C57524a;
import org.jetbrains.annotations.NotNull;
import pi0.C60260b;

/* compiled from: MixedWebViewEventConsumer.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\r\b\u0000\u0018\u0000 \u00192\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0010BE\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0001\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0001\u0012\u0018\u0010\u0007\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00020\u00060\u0001\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\u000e\u0010\u000fR \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00018\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00018\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0011\u001a\u0004\b\u0014\u0010\u0013R,\u0010\u0007\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00020\u00060\u00018\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0011\u001a\u0004\b\u0016\u0010\u0013R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, m122960d2 = {"Lmi0/b;", "Lmi0/d;", "", "Lcom/google/gson/m;", "rumEventConsumer", "replayEventConsumer", "Lkotlin/Pair;", "logsEventConsumer", "Lbf0/a;", "internalLogger", "<init>", "(Lmi0/d;Lmi0/d;Lmi0/d;Lbf0/a;)V", "event", "", "b", "(Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmi0/d;", "getRumEventConsumer$dd_sdk_android_webview_release", "()Lmi0/d;", "getReplayEventConsumer$dd_sdk_android_webview_release", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getLogsEventConsumer$dd_sdk_android_webview_release", "d", "Lbf0/a;", "e", "dd-sdk-android-webview_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: mi0.b */
/* loaded from: classes17.dex */
public final class C52270b implements InterfaceC52272d<String> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC52272d<C19435m> rumEventConsumer;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC52272d<C19435m> replayEventConsumer;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC52272d<Pair<C19435m, String>> logsEventConsumer;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC6448a internalLogger;

    /* compiled from: MixedWebViewEventConsumer.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: mi0.b$b */
    public static final class b extends Lambda implements Function0<String> {

        /* renamed from: d */
        public final /* synthetic */ String f209262d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str) {
            super(0);
            this.f209262d = str;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            String str = String.format(Locale.US, "The web event: %s is missing the event type.", Arrays.copyOf(new Object[]{this.f209262d}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
    }

    /* compiled from: MixedWebViewEventConsumer.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: mi0.b$c */
    public static final class c extends Lambda implements Function0<String> {

        /* renamed from: d */
        public final /* synthetic */ String f209263d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str) {
            super(0);
            this.f209263d = str;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            String str = String.format(Locale.US, "The web event: %s is missing the wrapped event object.", Arrays.copyOf(new Object[]{this.f209263d}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
    }

    /* compiled from: MixedWebViewEventConsumer.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: mi0.b$d */
    public static final class d extends Lambda implements Function0<String> {

        /* renamed from: d */
        public final /* synthetic */ String f209264d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str) {
            super(0);
            this.f209264d = str;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            String str = String.format(Locale.US, "The event type %s for the bundled web event is unknown.", Arrays.copyOf(new Object[]{this.f209264d}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
    }

    /* compiled from: MixedWebViewEventConsumer.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: mi0.b$e */
    public static final class e extends Lambda implements Function0<String> {

        /* renamed from: d */
        public final /* synthetic */ String f209265d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str) {
            super(0);
            this.f209265d = str;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            String str = String.format(Locale.US, "We could not deserialize the delegated browser event: %s.", Arrays.copyOf(new Object[]{this.f209265d}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
    }

    public C52270b(@NotNull InterfaceC52272d<C19435m> rumEventConsumer, @NotNull InterfaceC52272d<C19435m> replayEventConsumer, @NotNull InterfaceC52272d<Pair<C19435m, String>> logsEventConsumer, @NotNull InterfaceC6448a internalLogger) {
        Intrinsics.checkNotNullParameter(rumEventConsumer, "rumEventConsumer");
        Intrinsics.checkNotNullParameter(replayEventConsumer, "replayEventConsumer");
        Intrinsics.checkNotNullParameter(logsEventConsumer, "logsEventConsumer");
        Intrinsics.checkNotNullParameter(internalLogger, "internalLogger");
        this.rumEventConsumer = rumEventConsumer;
        this.replayEventConsumer = replayEventConsumer;
        this.logsEventConsumer = logsEventConsumer;
        this.internalLogger = internalLogger;
    }

    @Override // mi0.InterfaceC52272d
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void mo164381a(@NotNull String event) {
        Intrinsics.checkNotNullParameter(event, "event");
        try {
            C19435m webEvent = C19436n.m53978d(event).m53956k();
            if (!webEvent.m53969H(ProductTemplateFailureEventKeys.EVENT_TYPE)) {
                InterfaceC6448a.b.m28026b(this.internalLogger, InterfaceC6448a.c.ERROR, C41063f.m123530q(InterfaceC6448a.d.MAINTAINER, InterfaceC6448a.d.TELEMETRY), new b(event), null, false, null, 56, null);
                return;
            }
            if (!webEvent.m53969H("event")) {
                InterfaceC6448a.b.m28026b(this.internalLogger, InterfaceC6448a.c.ERROR, C41063f.m123530q(InterfaceC6448a.d.MAINTAINER, InterfaceC6448a.d.TELEMETRY), new c(event), null, false, null, 56, null);
                return;
            }
            String strMo53949o = webEvent.m53965D(ProductTemplateFailureEventKeys.EVENT_TYPE).mo53949o();
            C19435m wrappedEvent = webEvent.m53965D("event").m53956k();
            if (C55163a.INSTANCE.m171692a().contains(strMo53949o)) {
                this.logsEventConsumer.mo164381a(TuplesKt.m122991a(wrappedEvent, strMo53949o));
                return;
            }
            if (C60260b.INSTANCE.m188158a().contains(strMo53949o)) {
                InterfaceC52272d<C19435m> interfaceC52272d = this.rumEventConsumer;
                Intrinsics.checkNotNullExpressionValue(wrappedEvent, "wrappedEvent");
                interfaceC52272d.mo164381a(wrappedEvent);
            } else {
                if (!C57524a.INSTANCE.m179701a().contains(strMo53949o)) {
                    InterfaceC6448a.b.m28025a(this.internalLogger, InterfaceC6448a.c.ERROR, InterfaceC6448a.d.MAINTAINER, new d(strMo53949o), null, false, null, 56, null);
                    return;
                }
                InterfaceC52272d<C19435m> interfaceC52272d2 = this.replayEventConsumer;
                Intrinsics.checkNotNullExpressionValue(webEvent, "webEvent");
                interfaceC52272d2.mo164381a(webEvent);
            }
        } catch (JsonParseException e14) {
            InterfaceC6448a.b.m28026b(this.internalLogger, InterfaceC6448a.c.ERROR, C41063f.m123530q(InterfaceC6448a.d.MAINTAINER, InterfaceC6448a.d.TELEMETRY), new e(event), e14, false, null, 48, null);
        }
    }
}

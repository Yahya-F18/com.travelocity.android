package zh0;

import ai0.TelemetryConfigurationEvent;
import ai0.TelemetryDebugEvent;
import ai0.TelemetryErrorEvent;
import ai0.TelemetryUsageEvent;
import bf0.InterfaceC6448a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Arrays;
import java.util.Locale;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* compiled from: TelemetryEventExt.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a%\u0010\u0006\u001a\u0004\u0018\u00010\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a%\u0010\n\u001a\u0004\u0018\u00010\t*\u00020\b2\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a%\u0010\u000e\u001a\u0004\u0018\u00010\r*\u00020\f2\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a%\u0010\u0012\u001a\u0004\u0018\u00010\u0011*\u00020\u00102\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lai0/b$h$a;", "", "source", "Lbf0/a;", "internalLogger", "Lai0/b$h;", "b", "(Lai0/b$h$a;Ljava/lang/String;Lbf0/a;)Lai0/b$h;", "Lai0/c$i$a;", "Lai0/c$i;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lai0/c$i$a;Ljava/lang/String;Lbf0/a;)Lai0/c$i;", "Lai0/d$h$a;", "Lai0/d$h;", "d", "(Lai0/d$h$a;Ljava/lang/String;Lbf0/a;)Lai0/d$h;", "Lai0/a$l$a;", "Lai0/a$l;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lai0/a$l$a;Ljava/lang/String;Lbf0/a;)Lai0/a$l;", "dd-sdk-android-rum_release"}, m122961k = 2, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: zh0.a */
/* loaded from: classes17.dex */
public final class C87337a {

    /* compiled from: TelemetryEventExt.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: zh0.a$a */
    public static final class a extends Lambda implements Function0<String> {

        /* renamed from: d */
        public final /* synthetic */ String f361542d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str) {
            super(0);
            this.f361542d = str;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            String str = String.format(Locale.US, "You are using an unknown source %s for your events", Arrays.copyOf(new Object[]{this.f361542d}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
    }

    /* compiled from: TelemetryEventExt.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: zh0.a$b */
    public static final class b extends Lambda implements Function0<String> {

        /* renamed from: d */
        public final /* synthetic */ String f361543d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str) {
            super(0);
            this.f361543d = str;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            String str = String.format(Locale.US, "You are using an unknown source %s for your events", Arrays.copyOf(new Object[]{this.f361543d}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
    }

    /* compiled from: TelemetryEventExt.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: zh0.a$c */
    public static final class c extends Lambda implements Function0<String> {

        /* renamed from: d */
        public final /* synthetic */ String f361544d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str) {
            super(0);
            this.f361544d = str;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            String str = String.format(Locale.US, "You are using an unknown source %s for your events", Arrays.copyOf(new Object[]{this.f361544d}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
    }

    /* compiled from: TelemetryEventExt.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: zh0.a$d */
    public static final class d extends Lambda implements Function0<String> {

        /* renamed from: d */
        public final /* synthetic */ String f361545d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str) {
            super(0);
            this.f361545d = str;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            String str = String.format(Locale.US, "You are using an unknown source %s for your events", Arrays.copyOf(new Object[]{this.f361545d}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
    }

    /* renamed from: a */
    public static final TelemetryConfigurationEvent.l m274309a(@NotNull TelemetryConfigurationEvent.l.Companion companion, @NotNull String source, @NotNull InterfaceC6448a internalLogger) {
        Intrinsics.checkNotNullParameter(companion, "<this>");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(internalLogger, "internalLogger");
        try {
            return companion.m3240a(source);
        } catch (NoSuchElementException e14) {
            InterfaceC6448a.b.m28025a(internalLogger, InterfaceC6448a.c.ERROR, InterfaceC6448a.d.USER, new d(source), e14, false, null, 48, null);
            return null;
        }
    }

    /* renamed from: b */
    public static final TelemetryDebugEvent.h m274310b(@NotNull TelemetryDebugEvent.h.Companion companion, @NotNull String source, @NotNull InterfaceC6448a internalLogger) {
        Intrinsics.checkNotNullParameter(companion, "<this>");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(internalLogger, "internalLogger");
        try {
            return companion.m3268a(source);
        } catch (NoSuchElementException e14) {
            InterfaceC6448a.b.m28025a(internalLogger, InterfaceC6448a.c.ERROR, InterfaceC6448a.d.USER, new a(source), e14, false, null, 48, null);
            return null;
        }
    }

    /* renamed from: c */
    public static final TelemetryErrorEvent.i m274311c(@NotNull TelemetryErrorEvent.i.Companion companion, @NotNull String source, @NotNull InterfaceC6448a internalLogger) {
        Intrinsics.checkNotNullParameter(companion, "<this>");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(internalLogger, "internalLogger");
        try {
            return companion.m3294a(source);
        } catch (NoSuchElementException e14) {
            InterfaceC6448a.b.m28025a(internalLogger, InterfaceC6448a.c.ERROR, InterfaceC6448a.d.USER, new b(source), e14, false, null, 48, null);
            return null;
        }
    }

    /* renamed from: d */
    public static final TelemetryUsageEvent.h m274312d(@NotNull TelemetryUsageEvent.h.Companion companion, @NotNull String source, @NotNull InterfaceC6448a internalLogger) {
        Intrinsics.checkNotNullParameter(companion, "<this>");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(internalLogger, "internalLogger");
        try {
            return companion.m3311a(source);
        } catch (NoSuchElementException e14) {
            InterfaceC6448a.b.m28025a(internalLogger, InterfaceC6448a.c.ERROR, InterfaceC6448a.d.USER, new c(source), e14, false, null, 48, null);
            return null;
        }
    }
}

package ch0;

import bf0.InterfaceC6448a;
import com.expedia.cars.utils.Extensions;
import com.expedia.communications.navigation.CommunicationCenterScreenKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kf0.ThreadDump;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.p385io.CloseableKt;
import kotlin.p385io.TextStreamsKt;
import kotlin.text.C41402h;
import kotlin.text.C41405k;
import kotlin.text.Charsets;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import qg0.C62321b;

/* compiled from: AndroidTraceParser.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\b\u0000\u0018\u0000 \u000e2\u00020\u0001:\u0001\u0011B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0013\u0010\u0013\u001a\u00020\f*\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lch0/b;", "", "Lbf0/a;", "internalLogger", "<init>", "(Lbf0/a;)V", "Ljava/io/InputStream;", "traceInputStream", "", "Lkf0/b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/io/InputStream;)Ljava/util/List;", "", Extensions.KEY_TRACE, "b", "(Ljava/lang/String;)Ljava/util/List;", "threadState", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Ljava/lang/String;", "d", "(Ljava/io/InputStream;)Ljava/lang/String;", "Lbf0/a;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ch0.b */
/* loaded from: classes17.dex */
public final class C8195b {

    /* renamed from: c */
    @NotNull
    public static final Regex f42027c = new Regex("^\"(.+)\".+$");

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC6448a internalLogger;

    /* compiled from: AndroidTraceParser.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: ch0.b$b */
    public static final class b extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final b f42029d = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "Parsing tracing information for the exit reason wasn't successful, no thread dumps were parsed.";
        }
    }

    /* compiled from: AndroidTraceParser.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: ch0.b$c */
    public static final class c extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final c f42030d = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "Failed to read crash trace stream.";
        }
    }

    public C8195b(@NotNull InterfaceC6448a internalLogger) {
        Intrinsics.checkNotNullParameter(internalLogger, "internalLogger");
        this.internalLogger = internalLogger;
    }

    /* renamed from: a */
    public final String m33551a(String threadState) {
        if (Intrinsics.m123810e(threadState, "TimedWaiting")) {
            threadState = "Timed_Waiting";
        }
        Locale US = Locale.US;
        Intrinsics.checkNotNullExpressionValue(US, "US");
        String lowerCase = threadState.toLowerCase(US);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    /* renamed from: b */
    public final List<ThreadDump> m33552b(String trace) {
        List<String> listMo130233c;
        ArrayList arrayList = new ArrayList();
        StringBuilder sb4 = new StringBuilder();
        boolean z14 = false;
        String str = null;
        String str2 = null;
        for (String str3 : StringsKt.m130355v0(trace)) {
            if (StringsKt.m130339n0(str3) && z14) {
                if (sb4.length() > 0 && str != null) {
                    String strM33551a = m33551a(str2 == null ? "" : str2);
                    String string = sb4.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "currentThreadStack.toString()");
                    arrayList.add(new ThreadDump(str, strM33551a, string, Intrinsics.m123810e(str, CommunicationCenterScreenKt.MAIN_DESTINATION)));
                }
                C41402h.m130392i(sb4);
                z14 = false;
            } else if (StringsKt.m130301U(str3, " prio=", false, 2, null) && StringsKt.m130301U(str3, " tid=", false, 2, null)) {
                str2 = (String) CollectionsKt.m123306I0(StringsKt.split$default(str3, new String[]{" "}, false, 0, 6, null));
                MatchResult matchResultM130252g = f42027c.m130252g(str3);
                str = (matchResultM130252g == null || (listMo130233c = matchResultM130252g.mo130233c()) == null) ? null : (String) CollectionsKt.m123365x0(listMo130233c, 1);
                z14 = true;
            } else if (z14) {
                String string2 = StringsKt.m130360x1(str3).toString();
                if (C41405k.m130413P(string2, "at ", false, 2, null) || C41405k.m130413P(string2, "native: ", false, 2, null)) {
                    C62321b.m194184a(sb4, '\n').append(str3);
                }
            }
        }
        if (arrayList.isEmpty()) {
            InterfaceC6448a.b.m28026b(this.internalLogger, InterfaceC6448a.c.ERROR, C41063f.m123530q(InterfaceC6448a.d.MAINTAINER, InterfaceC6448a.d.TELEMETRY), b.f42029d, null, false, null, 56, null);
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: c */
    public final List<ThreadDump> m33553c(@NotNull InputStream traceInputStream) {
        Intrinsics.checkNotNullParameter(traceInputStream, "traceInputStream");
        String strM33554d = m33554d(traceInputStream);
        return StringsKt.m130339n0(strM33554d) ? C41063f.m123527n() : m33552b(strM33554d);
    }

    /* renamed from: d */
    public final String m33554d(InputStream inputStream) {
        try {
            try {
                String strM123725f = TextStreamsKt.m123725f(new InputStreamReader(inputStream, Charsets.UTF_8));
                CloseableKt.m123703a(inputStream, null);
                return strM123725f;
            } finally {
            }
        } catch (IOException e14) {
            InterfaceC6448a.b.m28025a(this.internalLogger, InterfaceC6448a.c.ERROR, InterfaceC6448a.d.USER, c.f42030d, e14, false, null, 48, null);
            return "";
        }
    }
}

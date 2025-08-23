package zg0;

import af0.C0755b;
import bf0.InterfaceC6448a;
import bf0.InterfaceC6449b;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import df0.InterfaceC21725e;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import nh0.C55133g;
import org.jetbrains.annotations.NotNull;

/* compiled from: GlobalRumMonitor.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u000e\u0010\u000fR \u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, m122960d2 = {"Lzg0/a;", "", "<init>", "()V", "Lbf0/b;", "sdkCore", "Lzg0/f;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lbf0/b;)Lzg0/f;", "monitor", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lzg0/f;Lbf0/b;)Z", "", "d", "(Lbf0/b;)V", "", "b", "Ljava/util/Map;", "registeredMonitors", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: zg0.a */
/* loaded from: classes17.dex */
public final class C87222a {

    /* renamed from: a */
    @NotNull
    public static final C87222a f361075a = new C87222a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Map<InterfaceC6449b, InterfaceC87227f> registeredMonitors = new LinkedHashMap();

    /* compiled from: GlobalRumMonitor.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: zg0.a$a */
    public static final class a extends Lambda implements Function0<String> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC6449b f361077d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC6449b interfaceC6449b) {
            super(0);
            this.f361077d = interfaceC6449b;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            String str = String.format(Locale.US, "No RumMonitor for the SDK instance with name %s found, returning no-op implementation.", Arrays.copyOf(new Object[]{this.f361077d.getName()}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
    }

    /* compiled from: GlobalRumMonitor.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: zg0.a$b */
    public static final class b extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final b f361078d = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "A RumMonitor has already been registered for this SDK instance";
        }
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    /* renamed from: a */
    public static final InterfaceC87227f m274015a(@NotNull InterfaceC6449b sdkCore) {
        InterfaceC87227f c55133g;
        InterfaceC6448a interfaceC6448aMo63813g;
        Intrinsics.checkNotNullParameter(sdkCore, "sdkCore");
        Map<InterfaceC6449b, InterfaceC87227f> map = registeredMonitors;
        synchronized (map) {
            try {
                c55133g = map.get(sdkCore);
                if (c55133g == null) {
                    InterfaceC21725e interfaceC21725e = sdkCore instanceof InterfaceC21725e ? (InterfaceC21725e) sdkCore : null;
                    if (interfaceC21725e != null && (interfaceC6448aMo63813g = interfaceC21725e.mo63813g()) != null) {
                        InterfaceC6448a.b.m28025a(interfaceC6448aMo63813g, InterfaceC6448a.c.WARN, InterfaceC6448a.d.USER, new a(sdkCore), null, false, null, 56, null);
                    }
                    c55133g = new C55133g();
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return c55133g;
    }

    /* renamed from: b */
    public static /* synthetic */ InterfaceC87227f m274016b(InterfaceC6449b interfaceC6449b, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            interfaceC6449b = C0755b.m2488b(null, 1, null);
        }
        return m274015a(interfaceC6449b);
    }

    /* renamed from: c */
    public final boolean m274017c(@NotNull InterfaceC87227f monitor, @NotNull InterfaceC6449b sdkCore) {
        boolean z14;
        Intrinsics.checkNotNullParameter(monitor, "monitor");
        Intrinsics.checkNotNullParameter(sdkCore, "sdkCore");
        Map<InterfaceC6449b, InterfaceC87227f> map = registeredMonitors;
        synchronized (map) {
            try {
                if (map.containsKey(sdkCore)) {
                    InterfaceC6448a.b.m28025a(((InterfaceC21725e) sdkCore).mo63813g(), InterfaceC6448a.c.WARN, InterfaceC6448a.d.USER, b.f361078d, null, false, null, 56, null);
                    z14 = false;
                } else {
                    map.put(sdkCore, monitor);
                    z14 = true;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return z14;
    }

    /* renamed from: d */
    public final void m274018d(@NotNull InterfaceC6449b sdkCore) {
        Intrinsics.checkNotNullParameter(sdkCore, "sdkCore");
        Map<InterfaceC6449b, InterfaceC87227f> map = registeredMonitors;
        synchronized (map) {
            map.remove(sdkCore);
        }
    }
}

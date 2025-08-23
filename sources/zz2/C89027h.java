package zz2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import tz2.AbstractC74583o;
import tz2.AbstractC74587s;
import tz2.C74588t;
import tz2.InterfaceC74589u;
import uz2.AbstractC76863d;
import uz2.EGError;

/* compiled from: TelemetryExtensions.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u001a/\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a7\u0010\t\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u00012\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0004\b\t\u0010\n\u001a/\u0010\u000b\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0004\b\u000b\u0010\u0007\u001a;\u0010\u000e\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\n\u0010\r\u001a\u0006\u0012\u0002\b\u00030\f2\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0004\b\u000e\u0010\u000f\u001a7\u0010\u0011\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u00012\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0004\b\u0011\u0010\n\u001a7\u0010\u0016\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00122\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0016\u0010\u0017\u001a#\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u001f\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0003*\u00020\u0012H\u0002¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Ltz2/u;", "", "componentName", "", "additionalData", "", "j", "(Ltz2/u;Ljava/lang/String;Ljava/util/Map;)V", "reason", "h", "(Ltz2/u;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "i", "Luz2/d$a;", "result", "e", "(Ltz2/u;Ljava/lang/String;Luz2/d$a;Ljava/util/Map;)V", "errorMessage", "d", "", "loadingStart", "Ltz2/o;", "experimentProvider", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ltz2/u;Ljava/lang/String;JLjava/lang/String;Ltz2/o;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Long;)Ljava/util/Map;", "b", "(J)Ljava/util/Map;", "shared-ui-core_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zz2.h */
/* loaded from: classes2.dex */
public final class C89027h {
    @NotNull
    /* renamed from: a */
    public static final Map<String, String> m279694a(Long l14) {
        String strValueOf;
        if (l14 == null || (strValueOf = String.valueOf(System.currentTimeMillis() - l14.longValue())) == null) {
            strValueOf = "-1";
        }
        return C41076s.m123584f(TuplesKt.m122991a("loadingDuration", strValueOf));
    }

    /* renamed from: b */
    public static final Map<String, String> m279695b(long j14) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.f160334a;
        String str = String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Float.valueOf((System.currentTimeMillis() - j14) / 1000.0f)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return C41076s.m123584f(TuplesKt.m122991a("loadingDurationInSeconds", str));
    }

    /* renamed from: c */
    public static final void m279696c(@NotNull InterfaceC74589u interfaceC74589u, @NotNull String componentName, long j14, String str, AbstractC74583o abstractC74583o) {
        Intrinsics.checkNotNullParameter(interfaceC74589u, "<this>");
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        if (C89026g.m279693a(abstractC74583o)) {
            C74588t.m234663a(interfaceC74589u, str != null ? new AbstractC74587s.Error(componentName, str, m279695b(j14)) : new AbstractC74587s.Success(componentName, m279695b(j14)));
        }
    }

    /* renamed from: d */
    public static final void m279697d(@NotNull InterfaceC74589u interfaceC74589u, @NotNull String componentName, @NotNull String errorMessage, @NotNull Map<String, String> additionalData) {
        Intrinsics.checkNotNullParameter(interfaceC74589u, "<this>");
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        Intrinsics.checkNotNullParameter(additionalData, "additionalData");
        C74588t.m234663a(interfaceC74589u, new AbstractC74587s.Error(componentName, errorMessage, additionalData));
    }

    /* renamed from: e */
    public static final void m279698e(@NotNull InterfaceC74589u interfaceC74589u, @NotNull String componentName, @NotNull AbstractC76863d.Error<?> result, @NotNull Map<String, String> additionalData) {
        String message;
        EGError eGError;
        Intrinsics.checkNotNullParameter(interfaceC74589u, "<this>");
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(additionalData, "additionalData");
        List<EGError> listM240754c = result.m240754c();
        if (listM240754c == null || (eGError = (EGError) CollectionsKt.firstOrNull(listM240754c)) == null || (message = eGError.getMessage()) == null) {
            message = "Unknown error";
        }
        m279697d(interfaceC74589u, componentName, message, additionalData);
    }

    /* renamed from: f */
    public static /* synthetic */ void m279699f(InterfaceC74589u interfaceC74589u, String str, String str2, Map map, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            map = C41077t.m123590j();
        }
        m279697d(interfaceC74589u, str, str2, map);
    }

    /* renamed from: g */
    public static /* synthetic */ void m279700g(InterfaceC74589u interfaceC74589u, String str, AbstractC76863d.Error error, Map map, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            map = C41077t.m123590j();
        }
        m279698e(interfaceC74589u, str, error, map);
    }

    /* renamed from: h */
    public static final void m279701h(@NotNull InterfaceC74589u interfaceC74589u, @NotNull String componentName, @NotNull String reason, @NotNull Map<String, String> additionalData) {
        Intrinsics.checkNotNullParameter(interfaceC74589u, "<this>");
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(additionalData, "additionalData");
        C74588t.m234663a(interfaceC74589u, new AbstractC74587s.Hidden(componentName, reason, additionalData));
    }

    /* renamed from: i */
    public static final void m279702i(@NotNull InterfaceC74589u interfaceC74589u, @NotNull String componentName, @NotNull Map<String, String> additionalData) {
        Intrinsics.checkNotNullParameter(interfaceC74589u, "<this>");
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        Intrinsics.checkNotNullParameter(additionalData, "additionalData");
        C74588t.m234663a(interfaceC74589u, new AbstractC74587s.Loading(componentName, additionalData));
    }

    /* renamed from: j */
    public static final void m279703j(@NotNull InterfaceC74589u interfaceC74589u, @NotNull String componentName, @NotNull Map<String, String> additionalData) {
        Intrinsics.checkNotNullParameter(interfaceC74589u, "<this>");
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        Intrinsics.checkNotNullParameter(additionalData, "additionalData");
        C74588t.m234663a(interfaceC74589u, new AbstractC74587s.Visible(componentName, additionalData));
    }

    /* renamed from: k */
    public static /* synthetic */ void m279704k(InterfaceC74589u interfaceC74589u, String str, Map map, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            map = C41077t.m123590j();
        }
        m279703j(interfaceC74589u, str, map);
    }
}

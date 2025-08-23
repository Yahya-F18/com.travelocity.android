package com.p063eg.shareduicomponents.identity.common;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import tz2.AbstractC74587s;
import tz2.C74588t;
import tz2.InterfaceC74589u;
import uz2.AbstractC76863d;
import uz2.EGError;

/* compiled from: TelemetryUtils.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a'\u0010\u0006\u001a\u00020\u00052\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0019\u0010\u000b\u001a\u00020\n*\u00020\b2\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\u000b\u0010\f\u001a)\u0010\u000f\u001a\u00020\n*\u00020\b2\u0006\u0010\t\u001a\u00020\u00052\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0002\b\u0003\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"", "Luz2/b;", "errors", "", "throwable", "", "b", "(Ljava/util/List;Ljava/lang/Throwable;)Ljava/lang/String;", "Ltz2/u;", "componentName", "", PhoneLaunchActivity.TAG, "(Ltz2/u;Ljava/lang/String;)V", "Luz2/d$a;", "result", "d", "(Ltz2/u;Ljava/lang/String;Luz2/d$a;)V", "identity_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: com.eg.shareduicomponents.identity.common.i1 */
/* loaded from: classes19.dex */
public final class C9286i1 {
    @NotNull
    /* renamed from: b */
    public static final String m36442b(List<EGError> list, Throwable th4) {
        String strE0;
        String message;
        if (list == null || (strE0 = CollectionsKt.m123302E0(list, ", ", null, null, 0, null, new Function1() { // from class: com.eg.shareduicomponents.identity.common.h1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C9286i1.m36443c((EGError) obj);
            }
        }, 30, null)) == null) {
            strE0 = "";
        }
        if (th4 == null || (message = th4.getMessage()) == null) {
            message = "";
        }
        if (strE0.length() == 0 && message.length() == 0) {
            return "";
        }
        return strE0 + " | " + message;
    }

    /* renamed from: c */
    public static final CharSequence m36443c(EGError it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.toString();
    }

    /* renamed from: d */
    public static final void m36444d(@NotNull InterfaceC74589u interfaceC74589u, @NotNull String componentName, AbstractC76863d.Error<?> error) {
        String strM36442b;
        Intrinsics.checkNotNullParameter(interfaceC74589u, "<this>");
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        if (error == null || (strM36442b = m36442b(error.m240754c(), error.getThrowable())) == null) {
            strM36442b = "";
        }
        C74588t.m234663a(interfaceC74589u, new AbstractC74587s.Error(componentName, strM36442b, null, 4, null));
    }

    /* renamed from: e */
    public static /* synthetic */ void m36445e(InterfaceC74589u interfaceC74589u, String str, AbstractC76863d.Error error, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            error = null;
        }
        m36444d(interfaceC74589u, str, error);
    }

    /* renamed from: f */
    public static final void m36446f(@NotNull InterfaceC74589u interfaceC74589u, @NotNull String componentName) {
        Intrinsics.checkNotNullParameter(interfaceC74589u, "<this>");
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        C74588t.m234663a(interfaceC74589u, new AbstractC74587s.Success(componentName, null, 2, null));
    }
}

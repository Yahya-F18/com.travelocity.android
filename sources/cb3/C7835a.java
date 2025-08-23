package cb3;

import androidx.compose.material.C2711a4;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p307i2.C33514e;
import p307i2.C33515f;
import p307i2.C33519j;
import p307i2.C33521l;
import p396l2.C42773v;
import p724x1.PlatformTextStyle;
import p724x1.TextStyle;

/* compiled from: EGDSTextStyle.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0013\u0010\u0003\u001a\u00020\u0000*\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\"\u0011\u0010\b\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, m122960d2 = {"Lx1/v0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/runtime/a;I)Lx1/v0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lx1/v0;Landroidx/compose/runtime/a;I)Lx1/v0;", "Lx1/c0;", "b", "()Lx1/c0;", "EGDSPlatformTextStyle", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: cb3.a */
/* loaded from: classes7.dex */
public final class C7835a {
    @NotNull
    /* renamed from: a */
    public static final TextStyle m32275a(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1449460608);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1449460608, i14, -1, "com.expediagroup.egds.components.core.composables.textstyle.egdsTextStyleWithFontPadding (EGDSTextStyle.kt:8)");
        }
        TextStyle textStyleM32277c = m32277c((TextStyle) interfaceC3048a.mo12231e(C2711a4.m10606e()), interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return textStyleM32277c;
    }

    @NotNull
    /* renamed from: b */
    public static final PlatformTextStyle m32276b() {
        return new PlatformTextStyle(true);
    }

    @NotNull
    /* renamed from: c */
    public static final TextStyle m32277c(@NotNull TextStyle textStyle, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(textStyle, "<this>");
        interfaceC3048a.mo12271u(-1433202154);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1433202154, i14, -1, "com.expediagroup.egds.components.core.composables.textstyle.includeEGDSFontPadding (EGDSTextStyle.kt:11)");
        }
        TextStyle textStyleM257808L = textStyle.m257808L((16609105 & 1) != 0 ? Color.INSTANCE.m13138h() : 0L, (16609105 & 2) != 0 ? C42773v.INSTANCE.m134870a() : 0L, (16609105 & 4) != 0 ? null : null, (16609105 & 8) != 0 ? null : null, (16609105 & 16) != 0 ? null : null, (16609105 & 32) != 0 ? null : null, (16609105 & 64) != 0 ? null : null, (16609105 & 128) != 0 ? C42773v.INSTANCE.m134870a() : 0L, (16609105 & 256) != 0 ? null : null, (16609105 & 512) != 0 ? null : null, (16609105 & 1024) != 0 ? null : null, (16609105 & 2048) != 0 ? Color.INSTANCE.m13138h() : 0L, (16609105 & 4096) != 0 ? null : null, (16609105 & Segment.SIZE) != 0 ? null : null, (16609105 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? null : null, (16609105 & 32768) != 0 ? C33519j.INSTANCE.m99531g() : 0, (16609105 & 65536) != 0 ? C33521l.INSTANCE.m99560f() : 0, (16609105 & 131072) != 0 ? C42773v.INSTANCE.m134870a() : 0L, (16609105 & 262144) != 0 ? null : null, (16609105 & 524288) != 0 ? null : null, (16609105 & Constants.DEFAULT_MAX_CACHE_SIZE) != 0 ? C33515f.INSTANCE.m99452b() : 0, (16609105 & 2097152) != 0 ? C33514e.INSTANCE.m99438c() : 0, (16609105 & 4194304) != 0 ? null : m32276b(), (16609105 & 8388608) != 0 ? null : null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return textStyleM257808L;
    }
}

package ky2;

import androidx.compose.foundation.text.C2376e;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.Shadow;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.utils.Constants;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import db3.C21573d;
import kotlin.AbstractC7402n;
import kotlin.C53512x1;
import kotlin.C7423y;
import kotlin.C7424z;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p197e2.LocaleList;
import p226f1.AbstractC26245g;
import p307i2.C33510a;
import p307i2.C33528s;
import p307i2.LineHeightStyle;
import p307i2.TextGeometricTransform;
import p307i2.TextIndent;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p724x1.C81400d;
import p724x1.PlatformTextStyle;
import p724x1.TextStyle;

/* compiled from: ClickableTextWrapper.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001an\u0010\u0012\u001a\u00020\u00102\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062'\u0010\u0011\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00060\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00100\u000bH\u0007¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lx1/d;", "annotatedString", "Lmd3/a;", "egdsTextStyle", "", "annotationKey", "Landroidx/compose/ui/graphics/Color;", OTUXParamsKeys.OT_UX_TEXT_COLOR, "description", "Lkotlin/Function1;", "Lx1/d$c;", "Lkotlin/ParameterName;", "name", "stringAnnotation", "", "onClick", "d", "(Landroidx/compose/ui/Modifier;Lx1/d;Lmd3/a;Ljava/lang/String;JLjava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "virtual-agent_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ky2.g0 */
/* loaded from: classes2.dex */
public final class C42416g0 {
    /* renamed from: d */
    public static final void m133630d(Modifier modifier, @NotNull final C81400d annotatedString, @NotNull final AbstractC52073a egdsTextStyle, @NotNull final String annotationKey, final long j14, String str, @NotNull final Function1<? super C81400d.Range<String>, Unit> onClick, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        long j15;
        final String str2;
        final Modifier modifier3;
        Intrinsics.checkNotNullParameter(annotatedString, "annotatedString");
        Intrinsics.checkNotNullParameter(egdsTextStyle, "egdsTextStyle");
        Intrinsics.checkNotNullParameter(annotationKey, "annotationKey");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1148465100);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(annotatedString) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(egdsTextStyle) : interfaceC3048aMo12172C.mo12203Q(egdsTextStyle) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(annotationKey) ? 2048 : 1024;
        }
        if ((i15 & 16) != 0) {
            i16 |= 24576;
            j15 = j14;
        } else {
            j15 = j14;
            if ((i14 & 24576) == 0) {
                i16 |= interfaceC3048aMo12172C.mo12286z(j15) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
            }
        }
        int i18 = i15 & 32;
        if (i18 != 0) {
            i16 |= 196608;
            str2 = str;
        } else {
            str2 = str;
            if ((i14 & 196608) == 0) {
                i16 |= interfaceC3048aMo12172C.mo12268t(str2) ? 131072 : 65536;
            }
        }
        if ((i15 & 64) != 0) {
            i16 |= 1572864;
        } else if ((i14 & 1572864) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onClick) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((i16 & 599187) == 599186 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            Modifier modifier4 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            final String str3 = i18 != 0 ? null : str2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1148465100, i16, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.ui.ClickableTextWrapper (ClickableTextWrapper.kt:35)");
            }
            interfaceC3048aMo12172C.mo12271u(-1203275545);
            int i19 = i16 & 112;
            boolean z14 = ((458752 & i16) == 131072) | (i19 == 32);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: ky2.d0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C42416g0.m133631e(str3, annotatedString, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifier4, false, (Function1) objMo12199O, 1, null);
            AbstractC7402n abstractC7402nM63398a = C21573d.m63398a();
            int i24 = AbstractC52073a.f208120e;
            int i25 = (i16 >> 6) & 14;
            long jMo163777b = egdsTextStyle.mo163777b(interfaceC3048aMo12172C, i24 | i25);
            long jMo163778c = egdsTextStyle.mo163778c(interfaceC3048aMo12172C, i24 | i25);
            TextStyle textStyle = new TextStyle(j15, jMo163777b, egdsTextStyle.getTextWeight().getCom.expediagroup.ui.platform.mojo.protocol.model.TextElement.JSON_PROPERTY_WEIGHT java.lang.String(), (C7423y) null, (C7424z) null, abstractC7402nM63398a, (String) null, 0L, (C33510a) null, (TextGeometricTransform) null, (LocaleList) null, 0L, egdsTextStyle.getTextDecoration(), (Shadow) null, (AbstractC26245g) null, egdsTextStyle.getAlignment(), 0, jMo163778c, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (C33528s) null, 16609240, (DefaultConstructorMarker) null);
            interfaceC3048aMo12172C.mo12271u(-1203283798);
            boolean z15 = (i19 == 32) | ((i16 & 7168) == 2048) | ((3670016 & i16) == 1048576);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: ky2.e0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C42416g0.m133632f(annotatedString, annotationKey, onClick, ((Integer) obj).intValue());
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            String str4 = str3;
            Modifier modifier5 = modifier4;
            C2376e.m8965a(annotatedString, modifierM241498f, textStyle, false, 0, 0, null, (Function1) objMo12199O2, interfaceC3048aMo12172C, (i16 >> 3) & 14, Constants.SWIPE_MIN_DISTANCE);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier3 = modifier5;
            str2 = str4;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ky2.f0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C42416g0.m133633g(modifier3, annotatedString, egdsTextStyle, annotationKey, j14, str2, onClick, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final Unit m133631e(String str, C81400d c81400d, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        if (str == null) {
            str = c81400d.getCom.expediagroup.ui.platform.mojo.protocol.model.TextNodeElement.JSON_PROPERTY_TEXT java.lang.String();
        }
        C77035t.m241632d0(semantics, str);
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m133632f(C81400d c81400d, String str, Function1 function1, int i14) {
        C81400d.Range range = (C81400d.Range) CollectionsKt.firstOrNull(c81400d.m257432j(str, i14, i14));
        if (range != null) {
            function1.invoke(range);
        }
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m133633g(Modifier modifier, C81400d c81400d, AbstractC52073a abstractC52073a, String str, long j14, String str2, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m133630d(modifier, c81400d, abstractC52073a, str, j14, str2, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}

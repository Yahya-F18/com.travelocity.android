package ml1;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import ge.EgdsTextWrapper;
import ke.ClientSideAnalytics;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.um0;
import p005a3.C0149a;
import re.BookingServicingTextFragment;
import s72.C68042r;
import tz2.InterfaceC74590v;

/* compiled from: BookingServicingText.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aA\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a5\u0010\r\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\r\u0010\u000e\u001a7\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u000f2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0003¢\u0006\u0004\b\u0010\u0010\u0011\u001a/\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lre/ge;", "data", "Landroidx/compose/ui/Modifier;", "modifier", "", "rowAlign", "Lmd0/um0;", "defaultHeadingStyle", "Li2/j;", "textAlign", "", PhoneLaunchActivity.TAG, "(Lre/ge;Landroidx/compose/ui/Modifier;ZLmd0/um0;ILandroidx/compose/runtime/a;II)V", "h", "(Lre/ge;Lmd0/um0;IZLandroidx/compose/runtime/a;II)V", "Lge/sa;", "j", "(Lge/sa;Landroidx/compose/ui/Modifier;Lmd0/um0;ILandroidx/compose/runtime/a;II)V", "", "url", "Lke/l;", "analytics", "Landroid/content/Context;", "context", "Ltz2/v;", "tracking", "n", "(Ljava/lang/String;Lke/l;Landroid/content/Context;Ltz2/v;)V", "booking-servicing_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ml1.s1 */
/* loaded from: classes18.dex */
public final class C52519s1 {
    /* JADX WARN: Removed duplicated region for block: B:100:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:121:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00fd  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m165036f(@org.jetbrains.annotations.NotNull final re.BookingServicingTextFragment r16, androidx.compose.p019ui.Modifier r17, boolean r18, md0.um0 r19, int r20, androidx.compose.runtime.InterfaceC3048a r21, final int r22, final int r23) {
        /*
            Method dump skipped, instructions count: 617
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ml1.C52519s1.m165036f(re.ge, androidx.compose.ui.Modifier, boolean, md0.um0, int, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: g */
    public static final Unit m165037g(BookingServicingTextFragment bookingServicingTextFragment, Modifier modifier, boolean z14, um0 um0Var, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m165036f(bookingServicingTextFragment, modifier, z14, um0Var, i14, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:98:? A[RETURN, SYNTHETIC] */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m165038h(final re.BookingServicingTextFragment r15, md0.um0 r16, int r17, final boolean r18, androidx.compose.runtime.InterfaceC3048a r19, final int r20, final int r21) {
        /*
            Method dump skipped, instructions count: 366
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ml1.C52519s1.m165038h(re.ge, md0.um0, int, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: i */
    public static final Unit m165039i(BookingServicingTextFragment bookingServicingTextFragment, um0 um0Var, int i14, boolean z14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m165038h(bookingServicingTextFragment, um0Var, i14, z14, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:117:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0156  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m165040j(final ge.EgdsTextWrapper r20, androidx.compose.p019ui.Modifier r21, md0.um0 r22, int r23, androidx.compose.runtime.InterfaceC3048a r24, final int r25, final int r26) {
        /*
            Method dump skipped, instructions count: 602
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ml1.C52519s1.m165040j(ge.sa, androidx.compose.ui.Modifier, md0.um0, int, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: k */
    public static final Unit m165041k(String str, ClientSideAnalytics clientSideAnalytics, Context context, InterfaceC74590v interfaceC74590v) {
        if (str != null) {
            m165044n(str, clientSideAnalytics, context, interfaceC74590v);
        }
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m165042l(EgdsTextWrapper egdsTextWrapper, Modifier modifier, um0 um0Var, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m165040j(egdsTextWrapper, modifier, um0Var, i14, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m165043m(String str, ClientSideAnalytics clientSideAnalytics, Context context, InterfaceC74590v interfaceC74590v) {
        if (str != null) {
            m165044n(str, clientSideAnalytics, context, interfaceC74590v);
        }
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final void m165044n(String str, ClientSideAnalytics clientSideAnalytics, Context context, InterfaceC74590v interfaceC74590v) {
        C68042r.m213549l(interfaceC74590v, clientSideAnalytics);
        C0149a.startActivity(context, new Intent("android.intent.action.VIEW", Uri.parse(str)), null);
    }
}

package kotlin;

import android.content.res.Resources;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.p063eg.shareduicomponents.communicationcenter.C9130R;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import md3.AbstractC52073a;
import okhttp3.internal.p482ws.RealWebSocket;
import p275h1.AbstractC31158c;
import p607t1.C71330i;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import pc3.EnumC59867a;

/* compiled from: FileMetadataView.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\u001aS\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000bH\u0001¢\u0006\u0004\b\u000f\u0010\u0010\u001aE\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0017\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lh1/c;", IconElement.JSON_PROPERTY_ICON, "Lpc3/a;", "iconSize", "", "attachmentName", "", "fileSize", "mimeType", "Landroidx/compose/ui/c$b;", "horizontalAlignment", "Lmd3/a;", "attachmentNameTextStyle", "metadataTextStyle", "", "g", "(Lh1/c;Lpc3/a;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Landroidx/compose/ui/c$b;Lmd3/a;Lmd3/a;Landroidx/compose/runtime/a;II)V", "d", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Landroidx/compose/ui/c$b;Lmd3/a;Lmd3/a;Landroidx/compose/runtime/a;II)V", "i", "(JLandroidx/compose/runtime/a;I)Ljava/lang/String;", "communication-center_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: is1.i1 */
/* loaded from: classes18.dex */
public final class C35489i1 {
    /* JADX WARN: Removed duplicated region for block: B:101:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0332  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x013d  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m105968d(final java.lang.String r25, final java.lang.String r26, final java.lang.Long r27, final androidx.compose.p019ui.InterfaceC3070c.b r28, final md3.AbstractC52073a r29, md3.AbstractC52073a r30, androidx.compose.runtime.InterfaceC3048a r31, final int r32, final int r33) {
        /*
            Method dump skipped, instructions count: 848
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C35489i1.m105968d(java.lang.String, java.lang.String, java.lang.Long, androidx.compose.ui.c$b, md3.a, md3.a, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: e */
    public static final Unit m105969e(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, C41405k.m130407J(str, "_", " ", false, 4, null));
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m105970f(String str, String str2, Long l14, InterfaceC3070c.b bVar, AbstractC52073a abstractC52073a, AbstractC52073a abstractC52073a2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m105968d(str, str2, l14, bVar, abstractC52073a, abstractC52073a2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0106  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m105971g(@org.jetbrains.annotations.NotNull final p275h1.AbstractC31158c r17, @org.jetbrains.annotations.NotNull final pc3.EnumC59867a r18, @org.jetbrains.annotations.NotNull final java.lang.String r19, final java.lang.Long r20, @org.jetbrains.annotations.NotNull final java.lang.String r21, @org.jetbrains.annotations.NotNull final androidx.compose.p019ui.InterfaceC3070c.b r22, @org.jetbrains.annotations.NotNull final md3.AbstractC52073a r23, md3.AbstractC52073a r24, androidx.compose.runtime.InterfaceC3048a r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 447
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C35489i1.m105971g(h1.c, pc3.a, java.lang.String, java.lang.Long, java.lang.String, androidx.compose.ui.c$b, md3.a, md3.a, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: h */
    public static final Unit m105972h(AbstractC31158c abstractC31158c, EnumC59867a enumC59867a, String str, Long l14, String str2, InterfaceC3070c.b bVar, AbstractC52073a abstractC52073a, AbstractC52073a abstractC52073a2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m105971g(abstractC31158c, enumC59867a, str, l14, str2, bVar, abstractC52073a, abstractC52073a2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final String m105973i(long j14, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
        String strM223056a;
        interfaceC3048a.mo12271u(-1638125670);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1638125670, i14, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.attachments.getDisplayedFileSize (FileMetadataView.kt:128)");
        }
        DecimalFormat decimalFormat = new DecimalFormat("#.##");
        decimalFormat.setRoundingMode(RoundingMode.HALF_DOWN);
        if (j14 < 512) {
            interfaceC3048a.mo12271u(533786125);
            strM223056a = C71330i.m223056a(C9130R.plurals.conversation_attachment_bytes_display, (int) j14, new Object[]{Long.valueOf(j14)}, interfaceC3048a, 0);
            interfaceC3048a.mo12262r();
        } else if ((j14 >> 10) <= 512) {
            interfaceC3048a.mo12271u(533793002);
            strM223056a = C71330i.m223058c(C9130R.string.conversation_attachment_kilobytes_display, new Object[]{decimalFormat.format(j14 / RealWebSocket.DEFAULT_MINIMUM_DEFLATE_SIZE)}, interfaceC3048a, 0);
            interfaceC3048a.mo12262r();
        } else if ((j14 >> 20) <= 512) {
            interfaceC3048a.mo12271u(533799786);
            strM223056a = C71330i.m223058c(C9130R.string.conversation_attachment_megabytes_display, new Object[]{decimalFormat.format(j14 / 1048576)}, interfaceC3048a, 0);
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(533805485);
            strM223056a = C71330i.m223056a(C9130R.plurals.conversation_attachment_bytes_display, (int) j14, new Object[]{Long.valueOf(j14)}, interfaceC3048a, 0);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return strM223056a;
    }
}

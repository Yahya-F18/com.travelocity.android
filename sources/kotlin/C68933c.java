package kotlin;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.UUID;
import jm1.C37293z0;
import jm1.EnumC37215c2;
import jm1.EnumC37291y1;
import jm1.ValidationSignalPayload;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import vj0.InterfaceC77835d;

/* compiled from: BookButtonContainer.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a1\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005H\u0001¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"", "isBookButtonEnabled", "Landroidx/compose/ui/Modifier;", "modifier", "isBookingInProgress", "", "testTag", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(ZLandroidx/compose/ui/Modifier;ZLjava/lang/String;Landroidx/compose/runtime/a;II)V", "checkout_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: sk0.c */
/* loaded from: classes17.dex */
public final class C68933c {
    /* JADX WARN: Removed duplicated region for block: B:26:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:73:? A[RETURN, SYNTHETIC] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m215640c(final boolean r22, androidx.compose.p019ui.Modifier r23, final boolean r24, @org.jetbrains.annotations.NotNull final java.lang.String r25, androidx.compose.runtime.InterfaceC3048a r26, final int r27, final int r28) {
        /*
            Method dump skipped, instructions count: 307
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C68933c.m215640c(boolean, androidx.compose.ui.Modifier, boolean, java.lang.String, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: d */
    public static final Unit m215641d(boolean z14, InterfaceC77835d interfaceC77835d) {
        if (!z14) {
            EnumC37215c2 enumC37215c2 = EnumC37215c2.f143012d;
            EnumC37291y1 enumC37291y1 = EnumC37291y1.f143205d;
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            interfaceC77835d.publish(new C37293z0("checkout", new ValidationSignalPayload(null, enumC37215c2, enumC37291y1, null, string, 9, null)));
        }
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m215642e(boolean z14, Modifier modifier, boolean z15, String str, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m215640c(z14, modifier, z15, str, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}

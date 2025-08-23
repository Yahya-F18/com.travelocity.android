package t02;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.EnumC52075c;
import p587rx.DisplayPrice;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;

/* compiled from: DiscoveryInformativePrice.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a=\u0010\u000b\u001a\u00020\n2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0001¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lrx/b8;", "displayPrice", "", "messageNumber", "", "singleCardIdentifier", "Landroidx/compose/ui/Modifier;", "modifier", "Lmd3/c;", "theme", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lrx/b8;ILjava/lang/String;Landroidx/compose/ui/Modifier;Lmd3/c;Landroidx/compose/runtime/a;II)V", "discovery_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: t02.i */
/* loaded from: classes19.dex */
public final class C71281i {
    /* JADX WARN: Removed duplicated region for block: B:46:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:92:? A[RETURN, SYNTHETIC] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m222949c(final p587rx.DisplayPrice r21, final int r22, @org.jetbrains.annotations.NotNull final java.lang.String r23, androidx.compose.p019ui.Modifier r24, md3.EnumC52075c r25, androidx.compose.runtime.InterfaceC3048a r26, final int r27, final int r28) {
        /*
            Method dump skipped, instructions count: 339
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: t02.C71281i.m222949c(rx.b8, int, java.lang.String, androidx.compose.ui.Modifier, md3.c, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: d */
    public static final Unit m222950d(DisplayPrice displayPrice, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String accessibilityLabel = displayPrice.getPrice().getAccessibilityLabel();
        if (accessibilityLabel != null) {
            C77035t.m241632d0(semantics, accessibilityLabel);
        }
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m222951e(DisplayPrice displayPrice, int i14, String str, Modifier modifier, EnumC52075c enumC52075c, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m222949c(displayPrice, i14, str, modifier, enumC52075c, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }
}

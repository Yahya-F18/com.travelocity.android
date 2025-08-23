package androidx.compose.foundation.text;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.AbstractC7402n;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.text.C41405k;
import org.jetbrains.annotations.NotNull;
import p396l2.C42754c;
import p396l2.C42770s;
import p396l2.InterfaceC42755d;
import p724x1.C81434u;
import p724x1.InterfaceC81424p;
import p724x1.TextStyle;

/* compiled from: TextFieldDelegate.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a;\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\u000b\u0010\f\"\u001a\u0010\u0010\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000b\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Lx1/v0;", "style", "Ll2/d;", "density", "Lc2/n$b;", "fontFamilyResolver", "", TextNodeElement.JSON_PROPERTY_TEXT, "", "maxLines", "Ll2/r;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lx1/v0;Ll2/d;Lc2/n$b;Ljava/lang/String;I)J", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/lang/String;", "EmptyTextReplacement", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.text.l0 */
/* loaded from: classes.dex */
public final class C2573l0 {

    /* renamed from: a */
    @NotNull
    public static final String f13105a = C41405k.m130403F("H", 10);

    /* renamed from: a */
    public static final long m9825a(@NotNull TextStyle textStyle, @NotNull InterfaceC42755d interfaceC42755d, @NotNull AbstractC7402n.b bVar, @NotNull String str, int i14) {
        InterfaceC81424p interfaceC81424pM257773a = C81434u.m257773a(str, textStyle, C42754c.m134740b(0, 0, 0, 0, 15, null), interfaceC42755d, bVar, (64 & 32) != 0 ? C41063f.m123527n() : C41063f.m123527n(), (64 & 64) != 0 ? C41063f.m123527n() : null, (64 & 128) != 0 ? Integer.MAX_VALUE : i14, (64 & 256) != 0 ? false : false);
        return C42770s.m134851a(C2386h0.m9011a(interfaceC81424pM257773a.mo257373b()), C2386h0.m9011a(interfaceC81424pM257773a.getHeight()));
    }

    /* renamed from: b */
    public static /* synthetic */ long m9826b(TextStyle textStyle, InterfaceC42755d interfaceC42755d, AbstractC7402n.b bVar, String str, int i14, int i15, Object obj) {
        if ((i15 & 8) != 0) {
            str = f13105a;
        }
        if ((i15 & 16) != 0) {
            i14 = 1;
        }
        return m9825a(textStyle, interfaceC42755d, bVar, str, i14);
    }

    @NotNull
    /* renamed from: c */
    public static final String m9827c() {
        return f13105a;
    }
}

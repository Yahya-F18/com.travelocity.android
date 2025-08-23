package androidx.compose.foundation.text;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.HeadingElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.util.List;
import kotlin.AbstractC7402n;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p307i2.C33529t;
import p396l2.InterfaceC42755d;
import p724x1.C81400d;
import p724x1.Placeholder;
import p724x1.TextStyle;

/* compiled from: TextDelegate.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0010\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001av\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00012\b\b\u0002\u0010\u0013\u001a\u00020\u00012\u0012\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00150\u0014H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001a"}, m122960d2 = {"", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(F)I", "Landroidx/compose/foundation/text/g0;", "current", "Lx1/d;", TextNodeElement.JSON_PROPERTY_TEXT, "Lx1/v0;", "style", "Ll2/d;", "density", "Lc2/n$b;", "fontFamilyResolver", "", "softWrap", "Li2/t;", HeadingElement.JSON_PROPERTY_OVERFLOW, "maxLines", "minLines", "", "Lx1/d$c;", "Lx1/x;", "placeholders", "b", "(Landroidx/compose/foundation/text/g0;Lx1/d;Lx1/v0;Ll2/d;Lc2/n$b;ZIIILjava/util/List;)Landroidx/compose/foundation/text/g0;", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.text.h0 */
/* loaded from: classes.dex */
public final class C2386h0 {
    /* renamed from: a */
    public static final int m9011a(float f14) {
        return Math.round((float) Math.ceil(f14));
    }

    @NotNull
    /* renamed from: b */
    public static final C2383g0 m9012b(@NotNull C2383g0 c2383g0, @NotNull C81400d c81400d, @NotNull TextStyle textStyle, @NotNull InterfaceC42755d interfaceC42755d, @NotNull AbstractC7402n.b bVar, boolean z14, int i14, int i15, int i16, @NotNull List<C81400d.Range<Placeholder>> list) {
        AbstractC7402n.b bVar2;
        boolean z15;
        int i17;
        int i18;
        int i19;
        List<C81400d.Range<Placeholder>> list2;
        if (Intrinsics.m123810e(c2383g0.getText(), c81400d) && Intrinsics.m123810e(c2383g0.getStyle(), textStyle)) {
            z15 = z14;
            if (c2383g0.getSoftWrap() == z15) {
                i17 = i14;
                if (!C33529t.m99599g(c2383g0.getOverflow(), i17)) {
                    bVar2 = bVar;
                    i18 = i15;
                    i19 = i16;
                    list2 = list;
                    return new C2383g0(c81400d, textStyle, i18, i19, z15, i17, interfaceC42755d, bVar2, list2, null);
                }
                i18 = i15;
                if (c2383g0.getMaxLines() != i18) {
                    bVar2 = bVar;
                    i19 = i16;
                    list2 = list;
                    return new C2383g0(c81400d, textStyle, i18, i19, z15, i17, interfaceC42755d, bVar2, list2, null);
                }
                i19 = i16;
                if (c2383g0.getMinLines() != i19 || !Intrinsics.m123810e(c2383g0.getDensity(), interfaceC42755d)) {
                    bVar2 = bVar;
                    list2 = list;
                    return new C2383g0(c81400d, textStyle, i18, i19, z15, i17, interfaceC42755d, bVar2, list2, null);
                }
                list2 = list;
                if (Intrinsics.m123810e(c2383g0.m8990h(), list2)) {
                    bVar2 = bVar;
                    if (c2383g0.getFontFamilyResolver() == bVar2) {
                        return c2383g0;
                    }
                } else {
                    bVar2 = bVar;
                }
                return new C2383g0(c81400d, textStyle, i18, i19, z15, i17, interfaceC42755d, bVar2, list2, null);
            }
            bVar2 = bVar;
        } else {
            bVar2 = bVar;
            z15 = z14;
        }
        i17 = i14;
        i18 = i15;
        i19 = i16;
        list2 = list;
        return new C2383g0(c81400d, textStyle, i18, i19, z15, i17, interfaceC42755d, bVar2, list2, null);
    }

    /* renamed from: c */
    public static /* synthetic */ C2383g0 m9013c(C2383g0 c2383g0, C81400d c81400d, TextStyle textStyle, InterfaceC42755d interfaceC42755d, AbstractC7402n.b bVar, boolean z14, int i14, int i15, int i16, List list, int i17, Object obj) {
        if ((i17 & 32) != 0) {
            z14 = true;
        }
        if ((i17 & 64) != 0) {
            i14 = C33529t.INSTANCE.m99603a();
        }
        if ((i17 & 128) != 0) {
            i15 = Integer.MAX_VALUE;
        }
        if ((i17 & 256) != 0) {
            i16 = 1;
        }
        return m9012b(c2383g0, c81400d, textStyle, interfaceC42755d, bVar, z14, i14, i15, i16, list);
    }
}

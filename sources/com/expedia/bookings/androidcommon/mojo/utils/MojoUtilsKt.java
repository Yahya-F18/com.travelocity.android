package com.expedia.bookings.androidcommon.mojo.utils;

import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.mojo.utils.MojoUtilsKt;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.SpacingElement;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.C41405k;
import kotlin.text.C41407m;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import na3.AbstractC53901a;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p396l2.InterfaceC42755d;
import p607t1.C71323b;
import p607t1.C71327f;

/* compiled from: MojoUtils.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0007¢\u0006\u0004\b\t\u0010\n\u001a\u0019\u0010\r\u001a\u00020\f2\b\b\u0001\u0010\u000b\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a\u0019\u0010\u000f\u001a\u00020\f2\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0007¢\u0006\u0004\b\u000f\u0010\u0004\u001a\u001b\u0010\u0014\u001a\u00020\f*\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a5\u0010\u001b\u001a\u00020\b2\u0014\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u00152\u0006\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\bH\u0007¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0015\u0010 \u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\b¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u0015\u0010#\u001a\u00020\"2\u0006\u0010!\u001a\u00020\u0000¢\u0006\u0004\b#\u0010$¨\u0006%"}, m122960d2 = {"", "token", "Landroidx/compose/ui/graphics/Color;", "resolveColorToken", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)J", "", "resolveIconToken", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)Ljava/lang/Integer;", "Ll2/h;", "resolveSizeToken", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)F", "id", "Ll2/v;", "getResolvedFontSize", "(ILandroidx/compose/runtime/a;I)J", "getFontSizeFromToken", "Ll2/d;", "density", "toSp-D5KLDUw", "(FLl2/d;)J", "toSp", "", "modelObject", "size", "defaultSize", "getInnerPadding-TDGSqEk", "(Ljava/util/Map;Ljava/lang/String;FLandroidx/compose/runtime/a;I)F", "getInnerPadding", SpacingElement.JSON_PROPERTY_PADDING, "Lna3/a$a;", "createUniformInnerPaddingStyle-0680j_4", "(F)Lna3/a$a;", "createUniformInnerPaddingStyle", "placementId", "", "isRecentSearchesPlacement", "(Ljava/lang/String;)Z", "AndroidCommon_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class MojoUtilsKt {
    @NotNull
    /* renamed from: createUniformInnerPaddingStyle-0680j_4, reason: not valid java name */
    public static final AbstractC53901a.a m279864createUniformInnerPaddingStyle0680j_4(float f14) {
        return new AbstractC53901a.a(f14, f14, f14, null);
    }

    public static final long getFontSizeFromToken(String str, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1268905470);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1268905470, i14, -1, "com.expedia.bookings.androidcommon.mojo.utils.getFontSizeFromToken (MojoUtils.kt:71)");
        }
        Integer numValueOf = null;
        if (str != null) {
            try {
                numValueOf = Integer.valueOf(C18515R.dimen.class.getDeclaredField(str).getInt(null));
            } catch (NoSuchFieldException unused) {
            }
        }
        long jM279866toSpD5KLDUw = m279866toSpD5KLDUw(C71327f.m223050a(numValueOf != null ? numValueOf.intValue() : C18515R.dimen.font__size__300, interfaceC3048a, 0), (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g()));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM279866toSpD5KLDUw;
    }

    /* renamed from: getInnerPadding-TDGSqEk, reason: not valid java name */
    public static final float m279865getInnerPaddingTDGSqEk(Map<String, String> map, @NotNull String size, float f14, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(size, "size");
        interfaceC3048a.mo12271u(2130715661);
        if (C3049b.m12463J()) {
            C3049b.m12472S(2130715661, i14, -1, "com.expedia.bookings.androidcommon.mojo.utils.getInnerPadding (MojoUtils.kt:89)");
        }
        String str = map != null ? map.get(size) : null;
        C42759h c42759hM134760k = str != null ? C42759h.m134760k(resolveSizeToken(str, interfaceC3048a, 0)) : null;
        if (c42759hM134760k != null) {
            f14 = c42759hM134760k.m134769v();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return f14;
    }

    public static final long getResolvedFontSize(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        interfaceC3048a.mo12271u(-1705516915);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1705516915, i15, -1, "com.expedia.bookings.androidcommon.mojo.utils.getResolvedFontSize (MojoUtils.kt:66)");
        }
        long jM279866toSpD5KLDUw = m279866toSpD5KLDUw(C71327f.m223050a(i14, interfaceC3048a, i15 & 14), (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g()));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM279866toSpD5KLDUw;
    }

    public static final boolean isRecentSearchesPlacement(@NotNull String placementId) {
        Intrinsics.checkNotNullParameter(placementId, "placementId");
        return C41405k.m130413P(placementId, "recent-searches", false, 2, null);
    }

    public static final long resolveColorToken(String str, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-2046560983);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-2046560983, i14, -1, "com.expedia.bookings.androidcommon.mojo.utils.resolveColorToken (MojoUtils.kt:14)");
        }
        if (str == null) {
            str = "";
        }
        Regex regex = new Regex("_[a-z].*");
        interfaceC3048a.mo12271u(-833389144);
        Integer numValueOf = null;
        while (StringsKt.m130299T(str, '_', false, 2, null) && numValueOf == null) {
            try {
                numValueOf = Integer.valueOf(C18515R.color.class.getDeclaredField(str).getInt(null));
            } catch (NoSuchFieldException unused) {
                numValueOf = null;
            }
            Sequence sequenceM130248f = Regex.m130248f(regex, str, 0, 2, null);
            interfaceC3048a.mo12271u(-833379532);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: i63.a
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MojoUtilsKt.resolveColorToken$lambda$1$lambda$0((MatchResult) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            str = C41407m.m130422A1(SequencesKt___SequencesKt.m130145y(SequencesKt___SequencesKt.m130121A(sequenceM130248f, (Function1) objMo12199O), null, null, null, 0, null, null, 63, null), 1);
        }
        interfaceC3048a.mo12262r();
        Color colorM13116j = numValueOf != null ? Color.m13116j(C71323b.m223039a(numValueOf.intValue(), interfaceC3048a, 0)) : null;
        long value = colorM13116j != null ? colorM13116j.getValue() : Color.INSTANCE.m13138h();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String resolveColorToken$lambda$1$lambda$0(MatchResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.mo130233c().get(0);
    }

    public static final Integer resolveIconToken(@NotNull String token, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(token, "token");
        interfaceC3048a.mo12271u(-2115364729);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-2115364729, i14, -1, "com.expedia.bookings.androidcommon.mojo.utils.resolveIconToken (MojoUtils.kt:34)");
        }
        Regex regex = new Regex("_[a-z].*");
        Integer numValueOf = null;
        while (StringsKt.m130299T(token, '_', false, 2, null) && numValueOf == null) {
            try {
                numValueOf = Integer.valueOf(C18515R.drawable.class.getDeclaredField(token).getInt(null));
            } catch (NoSuchFieldException unused) {
                numValueOf = null;
            }
            Sequence sequenceM130248f = Regex.m130248f(regex, token, 0, 2, null);
            interfaceC3048a.mo12271u(-2124099764);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: i63.b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MojoUtilsKt.resolveIconToken$lambda$4$lambda$3((MatchResult) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            token = C41407m.m130422A1(SequencesKt___SequencesKt.m130145y(SequencesKt___SequencesKt.m130121A(sequenceM130248f, (Function1) objMo12199O), null, null, null, 0, null, null, 63, null), 1);
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return numValueOf;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String resolveIconToken$lambda$4$lambda$3(MatchResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.mo130233c().get(0);
    }

    public static final float resolveSizeToken(String str, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1079505664);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1079505664, i14, -1, "com.expedia.bookings.androidcommon.mojo.utils.resolveSizeToken (MojoUtils.kt:54)");
        }
        Integer numValueOf = null;
        if (str != null) {
            try {
                numValueOf = Integer.valueOf(C18515R.dimen.class.getDeclaredField(str).getInt(null));
            } catch (NoSuchFieldException unused) {
            }
        }
        float fM223050a = C71327f.m223050a(numValueOf != null ? numValueOf.intValue() : C18515R.dimen.sizing__0x, interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM223050a;
    }

    /* renamed from: toSp-D5KLDUw, reason: not valid java name */
    public static final long m279866toSpD5KLDUw(float f14, @NotNull InterfaceC42755d density) {
        Intrinsics.checkNotNullParameter(density, "density");
        return density.mo6754B(f14);
    }
}

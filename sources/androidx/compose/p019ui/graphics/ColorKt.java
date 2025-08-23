package androidx.compose.p019ui.graphics;

import com.expedia.bookings.data.SuggestionResultType;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.ULong;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p196e1.AbstractC23811c;
import p196e1.C23810b;
import p196e1.C23815g;
import p196e1.C23832x;
import p196e1.InterfaceC23818j;
import p437n2.C53612b;

/* compiled from: Color.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0013\n\u0002\u0010\u0014\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\t\u001a;\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\b\u0010\t\u001a;\u0010\n\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0001¢\u0006\u0004\b\n\u0010\t\u001a\u0019\u0010\b\u001a\u00020\u00072\b\b\u0001\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\b\u0010\r\u001a\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\b\u0010\u000f\u001a7\u0010\b\u001a\u00020\u00072\b\b\u0001\u0010\u0001\u001a\u00020\u000b2\b\b\u0001\u0010\u0002\u001a\u00020\u000b2\b\b\u0001\u0010\u0003\u001a\u00020\u000b2\b\b\u0003\u0010\u0004\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\b\u0010\u0010\u001a,\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00072\b\b\u0001\u0010\u0013\u001a\u00020\u0000H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u001e\u0010\u001a\u001a\u00020\u0007*\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0007H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a8\u0010 \u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020\u0000H\u0082\b¢\u0006\u0004\b \u0010!\u001a\u0016\u0010%\u001a\u00020\"*\u00020\u0007H\u0003ø\u0001\u0000¢\u0006\u0004\b#\u0010$\u001a\u0016\u0010(\u001a\u00020\u0000*\u00020\u0007H\u0007ø\u0001\u0000¢\u0006\u0004\b&\u0010'\u001a\u0016\u0010+\u001a\u00020\u000b*\u00020\u0007H\u0007ø\u0001\u0000¢\u0006\u0004\b)\u0010*\u001a%\u00100\u001a\u00020\u0007*\u00020\u00072\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00070,H\u0086\bø\u0001\u0000¢\u0006\u0004\b.\u0010/\"\u001a\u00102\u001a\u0002018\u0000X\u0081T¢\u0006\f\n\u0004\b2\u00103\u0012\u0004\b4\u00105\"\u001f\u0010;\u001a\u000206*\u00020\u00078Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b9\u0010:\u001a\u0004\b7\u00108\"\u001f\u0010>\u001a\u000206*\u00020\u00078Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b=\u0010:\u001a\u0004\b<\u00108\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006?"}, m122960d2 = {"", "red", "green", "blue", "alpha", "Le1/c;", "colorSpace", "Landroidx/compose/ui/graphics/Color;", "Color", "(FFFFLe1/c;)J", "UncheckedColor", "", "color", "(I)J", "", "(J)J", "(IIII)J", "start", "stop", "fraction", "lerp-jxsXWHM", "(JJF)J", "lerp", "background", "compositeOver--OWjLjI", "(JJ)J", "compositeOver", "fgC", "bgC", "fgA", "bgA", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "compositeComponent", "(FFFFF)F", "", "getComponents-8_81llA", "(J)[F", "getComponents", "luminance-8_81llA", "(J)F", "luminance", "toArgb-8_81llA", "(J)I", "toArgb", "Lkotlin/Function0;", "block", "takeOrElse-DxMtmZc", "(JLkotlin/jvm/functions/Function0;)J", "takeOrElse", "Lkotlin/ULong;", "UnspecifiedColor", "J", "getUnspecifiedColor$annotations", "()V", "", "isSpecified-8_81llA", "(J)Z", "isSpecified-8_81llA$annotations", "(J)V", "isSpecified", "isUnspecified-8_81llA", "isUnspecified-8_81llA$annotations", "isUnspecified", "ui-graphics_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes.dex */
public final class ColorKt {
    public static final long UnspecifiedColor = 16;

    /* JADX WARN: Removed duplicated region for block: B:110:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0129  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final long Color(float r20, float r21, float r22, float r23, @org.jetbrains.annotations.NotNull p196e1.AbstractC23811c r24) {
        /*
            Method dump skipped, instructions count: 506
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.p019ui.graphics.ColorKt.Color(float, float, float, float, e1.c):long");
    }

    public static /* synthetic */ long Color$default(float f14, float f15, float f16, float f17, AbstractC23811c abstractC23811c, int i14, Object obj) {
        if ((i14 & 8) != 0) {
            f17 = 1.0f;
        }
        if ((i14 & 16) != 0) {
            abstractC23811c = C23815g.f83478a.m70011w();
        }
        return Color(f14, f15, f16, f17, abstractC23811c);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00f0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final long UncheckedColor(float r17, float r18, float r19, float r20, @org.jetbrains.annotations.NotNull p196e1.AbstractC23811c r21) {
        /*
            Method dump skipped, instructions count: 353
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.p019ui.graphics.ColorKt.UncheckedColor(float, float, float, float, e1.c):long");
    }

    public static /* synthetic */ long UncheckedColor$default(float f14, float f15, float f16, float f17, AbstractC23811c abstractC23811c, int i14, Object obj) {
        if ((i14 & 8) != 0) {
            f17 = 1.0f;
        }
        if ((i14 & 16) != 0) {
            abstractC23811c = C23815g.f83478a.m70011w();
        }
        return UncheckedColor(f14, f15, f16, f17, abstractC23811c);
    }

    private static final float compositeComponent(float f14, float f15, float f16, float f17, float f18) {
        if (f18 == 0.0f) {
            return 0.0f;
        }
        return ((f14 * f16) + ((f15 * f17) * (1.0f - f16))) / f18;
    }

    /* renamed from: compositeOver--OWjLjI, reason: not valid java name */
    public static final long m279780compositeOverOWjLjI(long j14, long j15) {
        long jM13118l = Color.m13118l(j14, Color.m13125s(j15));
        float fM13123q = Color.m13123q(j15);
        float fM13123q2 = Color.m13123q(jM13118l);
        float f14 = 1.0f - fM13123q2;
        float f15 = (fM13123q * f14) + fM13123q2;
        return UncheckedColor(f15 == 0.0f ? 0.0f : ((Color.m13127u(jM13118l) * fM13123q2) + ((Color.m13127u(j15) * fM13123q) * f14)) / f15, f15 == 0.0f ? 0.0f : ((Color.m13126t(jM13118l) * fM13123q2) + ((Color.m13126t(j15) * fM13123q) * f14)) / f15, f15 != 0.0f ? ((Color.m13124r(jM13118l) * fM13123q2) + ((Color.m13124r(j15) * fM13123q) * f14)) / f15 : 0.0f, f15, Color.m13125s(j15));
    }

    /* renamed from: getComponents-8_81llA, reason: not valid java name */
    private static final float[] m279781getComponents8_81llA(long j14) {
        return new float[]{Color.m13127u(j14), Color.m13126t(j14), Color.m13124r(j14), Color.m13123q(j14)};
    }

    /* renamed from: isSpecified-8_81llA, reason: not valid java name */
    public static final boolean m279782isSpecified8_81llA(long j14) {
        return j14 != 16;
    }

    /* renamed from: isUnspecified-8_81llA, reason: not valid java name */
    public static final boolean m279784isUnspecified8_81llA(long j14) {
        return j14 == 16;
    }

    /* renamed from: lerp-jxsXWHM, reason: not valid java name */
    public static final long m279786lerpjxsXWHM(long j14, long j15, float f14) {
        AbstractC23811c abstractC23811cM70008t = C23815g.f83478a.m70008t();
        long jM13118l = Color.m13118l(j14, abstractC23811cM70008t);
        long jM13118l2 = Color.m13118l(j15, abstractC23811cM70008t);
        float fM13123q = Color.m13123q(jM13118l);
        float fM13127u = Color.m13127u(jM13118l);
        float fM13126t = Color.m13126t(jM13118l);
        float fM13124r = Color.m13124r(jM13118l);
        float fM13123q2 = Color.m13123q(jM13118l2);
        float fM13127u2 = Color.m13127u(jM13118l2);
        float fM13126t2 = Color.m13126t(jM13118l2);
        float fM13124r2 = Color.m13124r(jM13118l2);
        if (f14 < 0.0f) {
            f14 = 0.0f;
        }
        if (f14 > 1.0f) {
            f14 = 1.0f;
        }
        return Color.m13118l(UncheckedColor(C53612b.m168073b(fM13127u, fM13127u2, f14), C53612b.m168073b(fM13126t, fM13126t2, f14), C53612b.m168073b(fM13124r, fM13124r2, f14), C53612b.m168073b(fM13123q, fM13123q2, f14), abstractC23811cM70008t), Color.m13125s(j15));
    }

    /* renamed from: luminance-8_81llA, reason: not valid java name */
    public static final float m279787luminance8_81llA(long j14) {
        AbstractC23811c abstractC23811cM13125s = Color.m13125s(j14);
        if (!C23810b.m69957e(abstractC23811cM13125s.getModel(), C23810b.INSTANCE.m69962b())) {
            C3167e1.m13275a("The specified color must be encoded in an RGB color space. The supplied color space is " + ((Object) C23810b.m69960h(abstractC23811cM13125s.getModel())));
        }
        Intrinsics.m123813h(abstractC23811cM13125s, "null cannot be cast to non-null type androidx.compose.ui.graphics.colorspace.Rgb");
        InterfaceC23818j interfaceC23818jM70054I = ((C23832x) abstractC23811cM13125s).getEotfFunc();
        float fMo13542a = (float) ((interfaceC23818jM70054I.mo13542a(Color.m13127u(j14)) * 0.2126d) + (interfaceC23818jM70054I.mo13542a(Color.m13126t(j14)) * 0.7152d) + (interfaceC23818jM70054I.mo13542a(Color.m13124r(j14)) * 0.0722d));
        if (fMo13542a < 0.0f) {
            fMo13542a = 0.0f;
        }
        if (fMo13542a > 1.0f) {
            return 1.0f;
        }
        return fMo13542a;
    }

    /* renamed from: takeOrElse-DxMtmZc, reason: not valid java name */
    public static final long m279788takeOrElseDxMtmZc(long j14, @NotNull Function0<Color> function0) {
        return j14 != 16 ? j14 : function0.invoke().getValue();
    }

    /* renamed from: toArgb-8_81llA, reason: not valid java name */
    public static final int m279789toArgb8_81llA(long j14) {
        return (int) ULong.m123039b(Color.m13118l(j14, C23815g.f83478a.m70011w()) >>> 32);
    }

    public static /* synthetic */ long Color$default(int i14, int i15, int i16, int i17, int i18, Object obj) {
        if ((i18 & 8) != 0) {
            i17 = SuggestionResultType.REGION;
        }
        return Color(i14, i15, i16, i17);
    }

    public static final long Color(int i14) {
        return Color.m13117k(ULong.m123039b(ULong.m123039b(i14) << 32));
    }

    @PublishedApi
    public static /* synthetic */ void getUnspecifiedColor$annotations() {
    }

    public static final long Color(long j14) {
        return Color.m13117k(ULong.m123039b(j14 << 32));
    }

    public static final long Color(int i14, int i15, int i16, int i17) {
        return Color(((i14 & SuggestionResultType.REGION) << 16) | ((i17 & SuggestionResultType.REGION) << 24) | ((i15 & SuggestionResultType.REGION) << 8) | (i16 & SuggestionResultType.REGION));
    }

    /* renamed from: isSpecified-8_81llA$annotations, reason: not valid java name */
    public static /* synthetic */ void m279783isSpecified8_81llA$annotations(long j14) {
    }

    /* renamed from: isUnspecified-8_81llA$annotations, reason: not valid java name */
    public static /* synthetic */ void m279785isUnspecified8_81llA$annotations(long j14) {
    }
}

package cw3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import kotlin.Metadata;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: SystemProps.common.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0005\u001a\u001f\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a3\u0010\t\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\t\u0010\n\u001a3\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u000b2\b\b\u0002\u0010\u0007\u001a\u00020\u000b2\b\b\u0002\u0010\b\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u001f\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"", "propertyName", "", "defaultValue", "d", "(Ljava/lang/String;Z)Z", "", "minValue", "maxValue", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;III)I", "", "b", "(Ljava/lang/String;JJJ)J", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "kotlinx-coroutines-core"}, m122961k = 5, m122962mv = {2, 0, 0}, m122964xi = 48, m122965xs = "kotlinx/coroutines/internal/SystemPropsKt")
/* renamed from: cw3.f0 */
/* loaded from: classes11.dex */
public final /* synthetic */ class C20881f0 {
    /* renamed from: a */
    public static final int m61059a(@NotNull String str, int i14, int i15, int i16) {
        return (int) C20877d0.m61048c(str, i14, i15, i16);
    }

    /* renamed from: b */
    public static final long m61060b(@NotNull String str, long j14, long j15, long j16) {
        String strM61049d = C20877d0.m61049d(str);
        if (strM61049d == null) {
            return j14;
        }
        Long lQ = StringsKt.m130275q(strM61049d);
        if (lQ == null) {
            throw new IllegalStateException(("System property '" + str + "' has unrecognized value '" + strM61049d + '\'').toString());
        }
        long jLongValue = lQ.longValue();
        if (j15 <= jLongValue && jLongValue <= j16) {
            return jLongValue;
        }
        throw new IllegalStateException(("System property '" + str + "' should be in range " + j15 + TypeaheadConstants.TWO_DOT_VALUE + j16 + ", but is '" + jLongValue + '\'').toString());
    }

    @NotNull
    /* renamed from: c */
    public static final String m61061c(@NotNull String str, @NotNull String str2) {
        String strM61049d = C20877d0.m61049d(str);
        return strM61049d == null ? str2 : strM61049d;
    }

    /* renamed from: d */
    public static final boolean m61062d(@NotNull String str, boolean z14) {
        String strM61049d = C20877d0.m61049d(str);
        return strM61049d != null ? Boolean.parseBoolean(strM61049d) : z14;
    }

    /* renamed from: e */
    public static /* synthetic */ int m61063e(String str, int i14, int i15, int i16, int i17, Object obj) {
        if ((i17 & 4) != 0) {
            i15 = 1;
        }
        if ((i17 & 8) != 0) {
            i16 = Integer.MAX_VALUE;
        }
        return C20877d0.m61047b(str, i14, i15, i16);
    }

    /* renamed from: f */
    public static /* synthetic */ long m61064f(String str, long j14, long j15, long j16, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            j15 = 1;
        }
        long j17 = j15;
        if ((i14 & 8) != 0) {
            j16 = Long.MAX_VALUE;
        }
        return C20877d0.m61048c(str, j14, j17, j16);
    }
}

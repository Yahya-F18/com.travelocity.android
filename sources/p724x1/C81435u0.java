package p724x1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;

/* compiled from: TextRange.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0010\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\b\u0002\u001a\u001c\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001d\u0010\t\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n\u001a\u0015\u0010\f\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\r\u001a$\u0010\u0010\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0006ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\n\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0014"}, m122960d2 = {"", "Lx1/t0;", "range", "", "e", "(Ljava/lang/CharSequence;J)Ljava/lang/String;", "", "start", "end", "b", "(II)J", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)J", "minimumValue", "maximumValue", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(JII)J", "", "d", "ui-text_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: x1.u0 */
/* loaded from: classes.dex */
public final class C81435u0 {
    /* renamed from: a */
    public static final long m257777a(int i14) {
        return m257778b(i14, i14);
    }

    /* renamed from: b */
    public static final long m257778b(int i14, int i15) {
        return C81433t0.m257756c(m257780d(i14, i15));
    }

    /* renamed from: c */
    public static final long m257779c(long j14, int i14, int i15) {
        int iM123979q = C41123b.m123979q(C81433t0.m257767n(j14), i14, i15);
        int iM123979q2 = C41123b.m123979q(C81433t0.m257762i(j14), i14, i15);
        return (iM123979q == C81433t0.m257767n(j14) && iM123979q2 == C81433t0.m257762i(j14)) ? j14 : m257778b(iM123979q, iM123979q2);
    }

    /* renamed from: d */
    public static final long m257780d(int i14, int i15) {
        if (i14 < 0) {
            throw new IllegalArgumentException(("start cannot be negative. [start: " + i14 + ", end: " + i15 + ']').toString());
        }
        if (i15 >= 0) {
            return (i15 & 4294967295L) | (i14 << 32);
        }
        throw new IllegalArgumentException(("end cannot be negative. [start: " + i14 + ", end: " + i15 + ']').toString());
    }

    @NotNull
    /* renamed from: e */
    public static final String m257781e(@NotNull CharSequence charSequence, long j14) {
        return charSequence.subSequence(C81433t0.m257765l(j14), C81433t0.m257764k(j14)).toString();
    }
}

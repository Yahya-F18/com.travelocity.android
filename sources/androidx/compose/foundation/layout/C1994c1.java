package androidx.compose.foundation.layout;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ListElement;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42753b;
import p396l2.C42754c;

/* compiled from: RowColumnImpl.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0081@\u0018\u00002\u00020\u0001B)\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bB\u0019\b\u0016\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\n\u0010\rB\u0011\b\u0002\u0012\u0006\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0011\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0011\u0010\rJ;\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0012\u0010\u0013\u0088\u0001\u000e\u0092\u0001\u00020\t\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006\u0014"}, m122960d2 = {"Landroidx/compose/foundation/layout/c1;", "", "", "mainAxisMin", "mainAxisMax", "crossAxisMin", "crossAxisMax", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(IIII)J", "Ll2/b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Landroidx/compose/foundation/layout/w0;", ListElement.JSON_PROPERTY_ORIENTATION, "(JLandroidx/compose/foundation/layout/w0;)J", "value", "b", "(J)J", PhoneLaunchActivity.TAG, "d", "(JIIII)J", "foundation-layout_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@JvmInline
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.layout.c1 */
/* loaded from: classes.dex */
public final class C1994c1 {
    /* renamed from: a */
    public static long m7297a(int i14, int i15, int i16, int i17) {
        return m7298b(C42754c.m134739a(i14, i15, i16, i17));
    }

    /* renamed from: c */
    public static long m7299c(long j14, @NotNull EnumC2057w0 enumC2057w0) {
        EnumC2057w0 enumC2057w02 = EnumC2057w0.Horizontal;
        return m7297a(enumC2057w0 == enumC2057w02 ? C42753b.m134729n(j14) : C42753b.m134728m(j14), enumC2057w0 == enumC2057w02 ? C42753b.m134727l(j14) : C42753b.m134726k(j14), enumC2057w0 == enumC2057w02 ? C42753b.m134728m(j14) : C42753b.m134729n(j14), enumC2057w0 == enumC2057w02 ? C42753b.m134726k(j14) : C42753b.m134727l(j14));
    }

    /* renamed from: d */
    public static final long m7300d(long j14, int i14, int i15, int i16, int i17) {
        return m7297a(i14, i15, i16, i17);
    }

    /* renamed from: e */
    public static /* synthetic */ long m7301e(long j14, int i14, int i15, int i16, int i17, int i18, Object obj) {
        if ((i18 & 1) != 0) {
            i14 = C42753b.m134729n(j14);
        }
        int i19 = i14;
        if ((i18 & 2) != 0) {
            i15 = C42753b.m134727l(j14);
        }
        int i24 = i15;
        if ((i18 & 4) != 0) {
            i16 = C42753b.m134728m(j14);
        }
        int i25 = i16;
        if ((i18 & 8) != 0) {
            i17 = C42753b.m134726k(j14);
        }
        return m7300d(j14, i19, i24, i25, i17);
    }

    /* renamed from: f */
    public static final long m7302f(long j14, @NotNull EnumC2057w0 enumC2057w0) {
        return enumC2057w0 == EnumC2057w0.Horizontal ? C42754c.m134739a(C42753b.m134729n(j14), C42753b.m134727l(j14), C42753b.m134728m(j14), C42753b.m134726k(j14)) : C42754c.m134739a(C42753b.m134728m(j14), C42753b.m134726k(j14), C42753b.m134729n(j14), C42753b.m134727l(j14));
    }

    /* renamed from: b */
    public static long m7298b(long j14) {
        return j14;
    }
}

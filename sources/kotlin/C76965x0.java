package kotlin;

import androidx.collection.AbstractC1765m;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: IntListExtension.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\u001a/\u0010\u0005\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0001H\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Landroidx/collection/m;", "", ModuleResponse.JSON_PROPERTY_ELEMENT, "fromIndex", "toIndex", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/collection/m;III)I", "animation-core_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: v.x0 */
/* loaded from: classes.dex */
public final class C76965x0 {
    @JvmOverloads
    /* renamed from: a */
    public static final int m241273a(@NotNull AbstractC1765m abstractC1765m, int i14, int i15, int i16) {
        if (!(i15 <= i16)) {
            C76904g1.m240944a("fromIndex(" + i15 + ") > toIndex(" + i16 + ')');
        }
        if (i15 < 0) {
            throw new IndexOutOfBoundsException("Index out of range: " + i15);
        }
        if (i16 > abstractC1765m.get_size()) {
            throw new IndexOutOfBoundsException("Index out of range: " + i16);
        }
        int i17 = i16 - 1;
        while (i15 <= i17) {
            int i18 = (i15 + i17) >>> 1;
            int iM6150a = abstractC1765m.m6150a(i18);
            if (iM6150a < i14) {
                i15 = i18 + 1;
            } else {
                if (iM6150a <= i14) {
                    return i18;
                }
                i17 = i18 - 1;
            }
        }
        return -(i15 + 1);
    }

    /* renamed from: b */
    public static /* synthetic */ int m241274b(AbstractC1765m abstractC1765m, int i14, int i15, int i16, int i17, Object obj) {
        if ((i17 & 2) != 0) {
            i15 = 0;
        }
        if ((i17 & 4) != 0) {
            i16 = abstractC1765m.get_size();
        }
        return m241273a(abstractC1765m, i14, i15, i16);
    }
}

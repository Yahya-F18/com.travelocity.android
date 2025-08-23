package androidx.compose.p019ui.platform;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: NestedScrollInteropConnection.android.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u001a\u0013\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u0002¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(F)F", "offset", "", "b", "(F)I", "ui_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@JvmName
@SourceDebugExtension
/* renamed from: androidx.compose.ui.platform.z1 */
/* loaded from: classes.dex */
public final class C3555z1 {
    /* renamed from: a */
    public static final float m15391a(float f14) {
        return (float) (f14 >= 0.0f ? Math.ceil(f14) : Math.floor(f14));
    }

    /* renamed from: b */
    public static final int m15392b(float f14) {
        return ((int) m15391a(f14)) * (-1);
    }
}

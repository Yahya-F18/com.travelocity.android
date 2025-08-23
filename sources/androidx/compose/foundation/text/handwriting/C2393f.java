package androidx.compose.foundation.text.handwriting;

import android.os.Build;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;

/* compiled from: StylusHandwriting.android.kt */
@Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u000b\n\u0002\b\u0005\"\u001a\u0010\u0004\u001a\u00020\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0001\u0010\u0002\u001a\u0004\b\u0001\u0010\u0003¨\u0006\u0005"}, m122960d2 = {"", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "()Z", "isStylusHandwritingSupported", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.text.handwriting.f */
/* loaded from: classes.dex */
public final class C2393f {

    /* renamed from: a */
    public static final boolean f12428a;

    static {
        f12428a = Build.VERSION.SDK_INT >= 34;
    }

    /* renamed from: a */
    public static final boolean m9032a() {
        return f12428a;
    }
}

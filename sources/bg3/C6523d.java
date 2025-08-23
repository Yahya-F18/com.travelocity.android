package bg3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.vr0;
import org.jetbrains.annotations.NotNull;

/* compiled from: TrackingExtensions.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lmd0/vr0;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lmd0/vr0;)Ljava/lang/String;", "common_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: bg3.d */
/* loaded from: classes6.dex */
public final class C6523d {

    /* compiled from: TrackingExtensions.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bg3.d$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f34376a;

        static {
            int[] iArr = new int[vr0.values().length];
            try {
                iArr[vr0.f205000g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[vr0.f205001h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[vr0.f205002i.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f34376a = iArr;
        }
    }

    @NotNull
    /* renamed from: a */
    public static final String m28374a(vr0 vr0Var) {
        int i14 = vr0Var == null ? -1 : a.f34376a[vr0Var.ordinal()];
        if (i14 == -1) {
            return "unknown";
        }
        if (i14 == 1) {
            return "click";
        }
        if (i14 == 2) {
            return "impression";
        }
        if (i14 == 3) {
            return "unknown";
        }
        throw new NoWhenBranchMatchedException();
    }
}

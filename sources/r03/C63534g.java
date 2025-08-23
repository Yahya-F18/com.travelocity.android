package r03;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import t03.EnumC71315q;
import x03.EnumC81318k3;

/* compiled from: RefreshExtensions.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lx03/k3;", "Lt03/q;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lx03/k3;)Lt03/q;", "networking_release"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: r03.g */
/* loaded from: classes3.dex */
public final class C63534g {

    /* compiled from: RefreshExtensions.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: r03.g$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f253387a;

        static {
            int[] iArr = new int[EnumC81318k3.values().length];
            try {
                iArr[EnumC81318k3.f335870h.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC81318k3.f335869g.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f253387a = iArr;
        }
    }

    @NotNull
    /* renamed from: a */
    public static final EnumC71315q m197859a(@NotNull EnumC81318k3 enumC81318k3) {
        Intrinsics.checkNotNullParameter(enumC81318k3, "<this>");
        int i14 = a.f253387a[enumC81318k3.ordinal()];
        return i14 != 1 ? i14 != 2 ? EnumC71315q.f285721e : EnumC71315q.f285720d : EnumC71315q.f285721e;
    }
}

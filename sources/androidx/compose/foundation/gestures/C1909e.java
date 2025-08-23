package androidx.compose.foundation.gestures;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p396l2.C42759h;
import p396l2.InterfaceC42755d;
import p421m1.C45868m;
import p421m1.PointerInputChange;

/* compiled from: AndroidScrollable.android.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\n\u001a\u00020\t*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000b\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\f"}, m122960d2 = {"Landroidx/compose/foundation/gestures/e;", "Landroidx/compose/foundation/gestures/f0;", "<init>", "()V", "Ll2/d;", "Lm1/m;", "event", "Ll2/r;", "bounds", "Ld1/g;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ll2/d;Lm1/m;J)J", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.gestures.e */
/* loaded from: classes.dex */
public final class C1909e implements InterfaceC1912f0 {

    /* renamed from: a */
    @NotNull
    public static final C1909e f9282a = new C1909e();

    @Override // androidx.compose.foundation.gestures.InterfaceC1912f0
    /* renamed from: a */
    public long mo6865a(@NotNull InterfaceC42755d interfaceC42755d, @NotNull C45868m c45868m, long j14) {
        List<PointerInputChange> listM144477c = c45868m.m144477c();
        C21061g c21061gM61887d = C21061g.m61887d(C21061g.INSTANCE.m61908c());
        int size = listM144477c.size();
        for (int i14 = 0; i14 < size; i14++) {
            c21061gM61887d = C21061g.m61887d(C21061g.m61901r(c21061gM61887d.getPackedValue(), listM144477c.get(i14).getScrollDelta()));
        }
        return C21061g.m61902s(c21061gM61887d.getPackedValue(), -interfaceC42755d.mo6765w1(C42759h.m134762p(64)));
    }
}

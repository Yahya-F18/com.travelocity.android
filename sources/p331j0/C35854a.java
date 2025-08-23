package p331j0;

import androidx.compose.p019ui.graphics.C3217r1;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p402l8.InterfaceC43229c;

/* compiled from: AndroidPosture.android.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"", "Ll8/c;", "foldingFeatures", "Lj0/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;)Lj0/d;", "adaptive_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: j0.a */
/* loaded from: classes.dex */
public final class C35854a {
    @NotNull
    /* renamed from: a */
    public static final Posture m107213a(@NotNull List<? extends InterfaceC43229c> list) {
        ArrayList arrayList = new ArrayList();
        boolean z14 = false;
        for (InterfaceC43229c interfaceC43229c : list) {
            if (Intrinsics.m123810e(interfaceC43229c.mo136415a(), InterfaceC43229c.b.f172819d) && Intrinsics.m123810e(interfaceC43229c.getState(), InterfaceC43229c.c.f172823d)) {
                z14 = true;
            }
            arrayList.add(new HingeInfo(C3217r1.m13555e(interfaceC43229c.getBounds()), Intrinsics.m123810e(interfaceC43229c.getState(), InterfaceC43229c.c.f172822c), Intrinsics.m123810e(interfaceC43229c.mo136415a(), InterfaceC43229c.b.f172818c), interfaceC43229c.mo136416b(), Intrinsics.m123810e(interfaceC43229c.mo136417c(), InterfaceC43229c.a.f172815d)));
        }
        return new Posture(z14, arrayList);
    }
}

package p501p1;

import android.view.View;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p461o1.C56809a;

/* compiled from: DelegatableNode.android.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lp1/g;", "Landroid/view/View;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lp1/g;)Landroid/view/View;", "ui_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: p1.i */
/* loaded from: classes.dex */
public final class C59272i {
    @NotNull
    /* renamed from: a */
    public static final View m185276a(@NotNull InterfaceC59266g interfaceC59266g) {
        if (!interfaceC59266g.getNode().getIsAttached()) {
            C56809a.m177183b("Cannot get View because the Modifier node is not currently attached.");
        }
        Object objM185254b = C59261e0.m185254b(C59269h.m185271m(interfaceC59266g));
        Intrinsics.m123813h(objM185254b, "null cannot be cast to non-null type android.view.View");
        return (View) objM185254b;
    }
}

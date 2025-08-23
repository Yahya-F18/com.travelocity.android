package kotlin;

import android.app.Activity;
import android.content.Context;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.C53512x1;
import kotlin.C88643b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p222ey.UniversalProfileCloseActionFragment;
import p222ey.UniversalProfileNavigationBarFragment;
import tz2.InterfaceC74590v;

/* compiled from: AddOrChangeProfilePicToolbar.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u001aG\u0010\t\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Ley/a4;", "navigationBar", "", "uploadAvatarInitiated", "isUploadSuccess", "Lkotlin/Function0;", "", "onBack", "onCancel", "d", "(Ley/a4;ZZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "customer-profile_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: pw1.d */
/* loaded from: classes18.dex */
public final class C61227d {
    /* JADX WARN: Removed duplicated region for block: B:100:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:126:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x013b  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m191206d(@org.jetbrains.annotations.NotNull final p222ey.UniversalProfileNavigationBarFragment r38, boolean r39, boolean r40, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r41, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r42, androidx.compose.runtime.InterfaceC3048a r43, final int r44, final int r45) {
        /*
            Method dump skipped, instructions count: 537
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C61227d.m191206d(ey.a4, boolean, boolean, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: e */
    public static final Unit m191207e(boolean z14, UniversalProfileNavigationBarFragment universalProfileNavigationBarFragment, Context context, Function0 function0, InterfaceC74590v interfaceC74590v) {
        if (z14) {
            UniversalProfileCloseActionFragment.Analytic analytic = (UniversalProfileCloseActionFragment.Analytic) CollectionsKt.firstOrNull(universalProfileNavigationBarFragment.getDismissAction().getUniversalProfileCloseActionFragment().m76959a());
            if (analytic != null) {
                C88643b.m278529e(analytic.getUniversalProfileInteractionAnalyticEvent(), interfaceC74590v);
            }
            Intrinsics.m123813h(context, "null cannot be cast to non-null type android.app.Activity");
            ((Activity) context).finish();
        } else {
            function0.invoke();
        }
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m191208f(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m191209g(UniversalProfileNavigationBarFragment universalProfileNavigationBarFragment, boolean z14, boolean z15, Function0 function0, Function0 function02, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m191206d(universalProfileNavigationBarFragment, z14, z15, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}

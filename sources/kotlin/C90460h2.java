package kotlin;

import android.content.res.Resources;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import as1.AnalyticsUiState;
import bs1.C6990j;
import bs1.InterfaceC6984d;
import bs1.NoItemsAction;
import bs1.NoItemsContent;
import com.expediagroup.egds.components.core.composables.C18432h;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18522g;
import com.p063eg.shareduicomponents.communicationcenter.C9130R;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p607t1.C71330i;
import ur1.AbstractC76270q;
import ur1.C76259f;
import wb3.AbstractC79138a;
import wb3.AbstractC79142e;
import wb3.EGDSBannerLink;
import wb3.EnumC79139b;
import wb3.EnumC79141d;

/* compiled from: ErrorViews.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001d\u0010\u0003\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a!\u0010\t\u001a\u00020\u00012\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0001¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lkotlin/Function0;", "", "onTryAgainClick", "d", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Landroidx/compose/ui/Modifier;", "modifier", "Lur1/q;", "errorType", "g", "(Landroidx/compose/ui/Modifier;Lur1/q;Landroidx/compose/runtime/a;II)V", "communication-center_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: xr1.h2, reason: from Kotlin metadata and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C90460h2 {
    /* renamed from: d */
    public static final void m263734d(@NotNull final Function0<Unit> onTryAgainClick, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        Intrinsics.checkNotNullParameter(onTryAgainClick, "onTryAgainClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(765805085);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(onTryAgainClick) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(765805085, i15, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.AppShellOfflineErrorView (ErrorViews.kt:29)");
            }
            NoItemsContent noItemsContent = new NoItemsContent(C71330i.m223057b(C9130R.string.offline_error_title, interfaceC3048aMo12172C, 0), C71330i.m223057b(C9130R.string.offline_error_message, interfaceC3048aMo12172C, 0));
            NoItemsAction noItemsAction = new NoItemsAction(C71330i.m223057b(C9130R.string.reload_this_page, interfaceC3048aMo12172C, 0), InterfaceC6984d.c.f36505a, null, null);
            interfaceC3048aMo12172C.mo12271u(1239782424);
            boolean z14 = (i15 & 14) == 4;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function2() { // from class: xr1.e2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return C90460h2.m263735e(onTryAgainClick, (InterfaceC6984d) obj, (AnalyticsUiState) obj2);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C6990j.m29814e(null, noItemsContent, noItemsAction, (Function2) objMo12199O, C18522g.f60324a.m48552U(interfaceC3048aMo12172C, C18522g.f60325b), interfaceC3048aMo12172C, 6, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xr1.f2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C90460h2.m263736f(onTryAgainClick, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final Unit m263735e(Function0 function0, InterfaceC6984d interfaceC6984d, AnalyticsUiState analyticsUiState) {
        Intrinsics.checkNotNullParameter(interfaceC6984d, "<unused var>");
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m263736f(Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m263734d(function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final void m263737g(Modifier modifier, @NotNull final AbstractC76270q errorType, InterfaceC3048a interfaceC3048a, final int i14, final int i15) throws Resources.NotFoundException {
        Modifier modifier2;
        int i16;
        final Modifier modifier3;
        String errorMessage;
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(143120437);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(errorType) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(143120437, i16, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.ServiceErrorView (ErrorViews.kt:52)");
            }
            interfaceC3048aMo12172C.mo12271u(2040523287);
            if (errorType instanceof AbstractC76270q.a) {
                errorMessage = C71330i.m223057b(((AbstractC76270q.a) errorType).getMessage(), interfaceC3048aMo12172C, 0);
            } else {
                if (!(errorType instanceof AbstractC76270q.b)) {
                    throw new NoWhenBranchMatchedException();
                }
                errorMessage = ((AbstractC76270q.b) errorType).getErrorMessage();
            }
            String str = errorMessage;
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7561E(C2043r1.m7573h(modifier3, 0.0f, 1, null), null, false, 3, null), "ServiceError");
            C76259f c76259f = C76259f.f309382a;
            Modifier modifierM7350m = C1998d1.m7350m(C1998d1.m7352o(modifierM15206a, 0.0f, c76259f.m238915i(interfaceC3048aMo12172C, 6), 0.0f, 0.0f, 13, null), c76259f.m238914h(interfaceC3048aMo12172C, 6), 0.0f, 2, null);
            AbstractC79142e.b bVar = new AbstractC79142e.b(EnumC79139b.f325966e);
            int i18 = C18515R.drawable.icon__info;
            C18432h.m45947j(modifierM7350m, bVar, null, str, Integer.valueOf(i18), new AbstractC79138a.Link(new EGDSBannerLink(C71330i.m223057b(C9130R.string.try_again, interfaceC3048aMo12172C, 0), errorType.m238949a())), EnumC79141d.f325973f, interfaceC3048aMo12172C, (AbstractC79142e.b.f325980c << 3) | 1572864, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xr1.g2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C90460h2.m263738h(modifier3, errorType, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m263738h(Modifier modifier, AbstractC76270q abstractC76270q, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m263737g(modifier, abstractC76270q, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}

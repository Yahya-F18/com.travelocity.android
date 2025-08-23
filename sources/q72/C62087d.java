package q72;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18515R;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import p358jt.HelpCenterVirtualAgentQuery;
import qr1.C62963h;
import xb3.AbstractC82436f;
import xb3.AbstractC82441k;

/* compiled from: VACEntryButton.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a+\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Ljt/m$g;", "data", "Lkotlin/Function1;", "", "", "onClick", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljt/m$g;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "help-center_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: q72.d */
/* loaded from: classes19.dex */
public final class C62087d {
    /* renamed from: c */
    public static final void m193482c(@NotNull final HelpCenterVirtualAgentQuery.VirtualAgent data, @NotNull final Function1<? super String, Unit> onClick, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        HelpCenterVirtualAgentQuery.Icon icon;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1413643151);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onClick) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1413643151, i15, -1, "com.eg.shareduicomponents.helpcenter.virtualagent.views.VACEntryButton (VACEntryButton.kt:17)");
            }
            HelpCenterVirtualAgentQuery.NativeWebVirtualAgent nativeWebVirtualAgent = data.getNativeWebVirtualAgent();
            final String vaWebUrl = nativeWebVirtualAgent.getVaWebUrl();
            interfaceC3048aMo12172C.mo12271u(-396166829);
            if (vaWebUrl != null) {
                interfaceC3048aMo12172C.mo12271u(-517447089);
                if (!StringsKt.m130339n0(vaWebUrl)) {
                    int i16 = i15;
                    AbstractC82441k.c cVar = AbstractC82441k.c.f340277b;
                    HelpCenterVirtualAgentQuery.EntryPointButton entryPointButton = nativeWebVirtualAgent.getEntryPointButton();
                    String token = (entryPointButton == null || (icon = entryPointButton.getIcon()) == null) ? null : icon.getToken();
                    interfaceC3048aMo12172C.mo12271u(545381428);
                    Integer numM195972m = token == null ? null : C62963h.m195972m(token, null, interfaceC3048aMo12172C, 0, 1);
                    interfaceC3048aMo12172C.mo12262r();
                    AbstractC82436f.IconOnly iconOnly = numM195972m != null ? new AbstractC82436f.IconOnly(numM195972m.intValue(), null, 2, null) : new AbstractC82436f.IconOnly(C18515R.drawable.icon__chat, null, 2, null);
                    Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "Help Center Virtual Agent Trigger Point");
                    interfaceC3048aMo12172C.mo12271u(545378870);
                    boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(vaWebUrl) | ((i16 & 112) == 32);
                    Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function0() { // from class: q72.b
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C62087d.m193483d(onClick, vaWebUrl);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    EGDSButtonKt.m45618g(cVar, (Function0) objMo12199O, modifierM15206a, iconOnly, null, null, false, false, false, null, interfaceC3048aMo12172C, 390, 1008);
                }
                interfaceC3048aMo12172C.mo12262r();
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: q72.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C62087d.m193484e(data, onClick, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m193483d(Function1 function1, String str) {
        function1.invoke(str);
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m193484e(HelpCenterVirtualAgentQuery.VirtualAgent virtualAgent, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m193482c(virtualAgent, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}

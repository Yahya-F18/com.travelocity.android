package su1;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.profilecompleteness.ProfileCompletenessDataTransformerKt;
import ge.EgdsButton;
import ke.UiLinkAction;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p659v1.C77024i;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import re.ApplyButton;
import xb3.AbstractC82441k;
import xb3.EnumC82438h;

/* compiled from: ApplyButton.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a?\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0001¢\u0006\u0004\b\n\u0010\u000b\u001a\u001d\u0010\u000f\u001a\u00020\u000e*\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lre/l;", "data", "Lxb3/h;", "size", "Lkotlin/Function1;", "Lke/s3;", "", "onClick", "d", "(Landroidx/compose/ui/Modifier;Lre/l;Lxb3/h;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "", "buttonSize", "Lxb3/k;", "h", "(Ljava/lang/String;Lxb3/h;)Lxb3/k;", "credit-card_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: su1.m */
/* loaded from: classes18.dex */
public final class C69771m {
    /* JADX WARN: Removed duplicated region for block: B:36:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:87:? A[RETURN, SYNTHETIC] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m217847d(androidx.compose.p019ui.Modifier r22, @org.jetbrains.annotations.NotNull final re.ApplyButton r23, xb3.EnumC82438h r24, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super ke.UiLinkAction, kotlin.Unit> r25, androidx.compose.runtime.InterfaceC3048a r26, final int r27, final int r28) {
        /*
            Method dump skipped, instructions count: 371
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: su1.C69771m.m217847d(androidx.compose.ui.Modifier, re.l, xb3.h, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: e */
    public static final Unit m217848e(boolean z14, EgdsButton egdsButton, String str, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        if (!z14) {
            C77035t.m241647l(clearAndSetSemantics);
        }
        C77035t.m241654o0(clearAndSetSemantics, C77024i.INSTANCE.m241445a());
        String accessibility = egdsButton.getAccessibility();
        if (accessibility != null) {
            str = accessibility;
        }
        C77035t.m241632d0(clearAndSetSemantics, str);
        C77035t.m241640h0(clearAndSetSemantics, true);
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m217849f(ApplyButton applyButton, Function1 function1) {
        UiLinkAction uiLinkAction = applyButton.getAction().getUiLinkAction();
        if (uiLinkAction != null) {
            function1.invoke(uiLinkAction);
        }
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m217850g(Modifier modifier, ApplyButton applyButton, EnumC82438h enumC82438h, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m217847d(modifier, applyButton, enumC82438h, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final AbstractC82441k m217851h(String str, EnumC82438h enumC82438h) {
        AbstractC82441k.Primary primary = new AbstractC82441k.Primary(enumC82438h);
        int iHashCode = str.hashCode();
        if (iHashCode != -1163863592) {
            if (iHashCode != 830868896) {
                if (iHashCode == 999772306 && str.equals("UISecondaryButton")) {
                    return AbstractC82441k.Companion.m260426b(AbstractC82441k.INSTANCE, 1, enumC82438h, null, 4, null);
                }
            } else if (str.equals(ProfileCompletenessDataTransformerKt.PRIMARY_BUTTON_TYPE)) {
                return AbstractC82441k.Companion.m260426b(AbstractC82441k.INSTANCE, 0, enumC82438h, null, 4, null);
            }
        } else if (str.equals(ProfileCompletenessDataTransformerKt.SECONDARY_BUTTON_TYPE)) {
            return AbstractC82441k.Companion.m260426b(AbstractC82441k.INSTANCE, 5, enumC82438h, null, 4, null);
        }
        return primary;
    }
}

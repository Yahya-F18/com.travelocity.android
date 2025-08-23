package defpackage;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.profilecompleteness.ProfileCompletenessDataTransformerKt;
import com.expediagroup.egds.tokens.C18515R;
import ge.EgdsButton;
import java.lang.reflect.Field;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ok1.C57833a;
import p378kc.AffiliateButton;
import p659v1.C77024i;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import uk1.InterfaceC75880c;
import xb3.AbstractC82441k;
import xb3.EnumC82433c;
import xb3.EnumC82438h;

/* compiled from: AffiliatesButtonView.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u001aS\u0010\u000e\u001a\u00020\f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nH\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a!\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\b2\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u001b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lkc/f;", "affiliatesButton", "Lxb3/h;", "buttonSize", "", "isEnabled", "", "pageName", "Lkotlin/Function1;", "Lkc/d3;", "", "onClick", "e", "(Landroidx/compose/ui/Modifier;Lkc/f;Lxb3/h;ZLjava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "typename", "Lxb3/k;", "j", "(Ljava/lang/String;Lxb3/h;)Lxb3/k;", "iconToken", "", "k", "(Ljava/lang/String;)Ljava/lang/Integer;", "affiliate_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: j */
/* loaded from: classes14.dex */
public final class C35843j {
    /* JADX WARN: Removed duplicated region for block: B:110:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:133:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0137  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m107161e(androidx.compose.p019ui.Modifier r19, @org.jetbrains.annotations.NotNull final p378kc.AffiliateButton r20, xb3.EnumC82438h r21, boolean r22, java.lang.String r23, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super p378kc.AffiliatesButtonAction, kotlin.Unit> r24, androidx.compose.runtime.InterfaceC3048a r25, final int r26, final int r27) throws java.lang.NoSuchFieldException {
        /*
            Method dump skipped, instructions count: 532
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C35843j.m107161e(androidx.compose.ui.Modifier, kc.f, xb3.h, boolean, java.lang.String, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: f */
    public static final Unit m107162f(Modifier modifier, AffiliateButton affiliateButton, EnumC82438h enumC82438h, boolean z14, String str, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws NoSuchFieldException {
        m107161e(modifier, affiliateButton, enumC82438h, z14, str, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m107163g(EgdsButton egdsButton, String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String accessibility = egdsButton.getAccessibility();
        if (accessibility != null) {
            str = accessibility;
        } else if (str == null) {
            str = "";
        }
        C77035t.m241632d0(semantics, str);
        C77035t.m241654o0(semantics, C77024i.INSTANCE.m241445a());
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m107164h(InterfaceC75880c interfaceC75880c, AffiliateButton.Action action, Function1 function1) {
        interfaceC75880c.mo237696a(C57833a.m180929f(action));
        function1.invoke(action.getAffiliatesButtonAction());
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m107165i(Modifier modifier, AffiliateButton affiliateButton, EnumC82438h enumC82438h, boolean z14, String str, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws NoSuchFieldException {
        m107161e(modifier, affiliateButton, enumC82438h, z14, str, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final AbstractC82441k m107166j(String str, EnumC82438h enumC82438h) {
        return Intrinsics.m123810e(str, ProfileCompletenessDataTransformerKt.SECONDARY_BUTTON_TYPE) ? new AbstractC82441k.Tertiary(enumC82438h, EnumC82433c.f340224f) : Intrinsics.m123810e(str, "UISecondaryButton") ? new AbstractC82441k.Secondary(enumC82438h) : new AbstractC82441k.Primary(enumC82438h);
    }

    /* renamed from: k */
    public static final Integer m107167k(String str) throws NoSuchFieldException {
        try {
            Field field = C18515R.drawable.class.getField("icon__" + str);
            return Integer.valueOf(field.getInt(field));
        } catch (Exception unused) {
            return null;
        }
    }
}

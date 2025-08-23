package qr1;

import android.content.Context;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.cars.utils.CarConstants;
import com.expediagroup.egds.tokens.C18515R;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import md0.uh1;
import md0.vh1;
import md0.wh1;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;

/* compiled from: IconData.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a)\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001aU\u0010\u0012\u001a\u00020\u00102\b\b\u0002\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00052\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001a!\u0010\u0015\u001a\u0004\u0018\u00010\u000b*\u00020\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003H\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001a+\u0010\u0018\u001a\u00020\u000b*\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\b\b\u0001\u0010\u0017\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u0018\u0010\u0019\u001a'\u0010\u001c\u001a\u0004\u0018\u00010\u000b*\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u001a2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0011\u0010\u001e\u001a\u00020\u000b*\u00020\u0001¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006 "}, m122960d2 = {"Lcom/bex/graphqlmodels/egds/fragment/Icon;", "Lmd0/uh1;", "sizeOverride", "", "descriptionOverride", "Lqr1/d;", "i", "(Lcom/bex/graphqlmodels/egds/fragment/Icon;Lmd0/uh1;Ljava/lang/String;)Lqr1/d;", "Landroidx/compose/ui/Modifier;", "modifier", "iconData", "", "tint", "background", "testTag", "Lkotlin/Function0;", "", "onResourceIdResolved", "d", "(Landroidx/compose/ui/Modifier;Lqr1/d;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "missingPrefix", "m", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/a;II)Ljava/lang/Integer;", "fallbackResourceId", "k", "(Ljava/lang/String;Ljava/lang/String;ILandroidx/compose/runtime/a;II)I", "Landroid/content/Context;", "context", "l", "(Ljava/lang/String;Landroid/content/Context;Ljava/lang/String;)Ljava/lang/Integer;", "h", "(Lmd0/uh1;)I", "common_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: qr1.h */
/* loaded from: classes18.dex */
public final class C62963h {

    /* compiled from: IconData.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qr1.h$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f251161a;

        static {
            int[] iArr = new int[uh1.values().length];
            try {
                iArr[uh1.EXTRA_SMALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[uh1.SMALL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[uh1.MEDIUM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[uh1.LARGE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[uh1.MEDIUM_LARGE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[uh1.XLARGE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f251161a = iArr;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:135:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0114  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m195963d(androidx.compose.p019ui.Modifier r25, @org.jetbrains.annotations.NotNull final qr1.C62959d r26, java.lang.Integer r27, java.lang.Integer r28, java.lang.String r29, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r30, androidx.compose.runtime.InterfaceC3048a r31, final int r32, final int r33) {
        /*
            Method dump skipped, instructions count: 608
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: qr1.C62963h.m195963d(androidx.compose.ui.Modifier, qr1.d, java.lang.Integer, java.lang.Integer, java.lang.String, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: e */
    public static final Unit m195964e(Modifier modifier, C62959d c62959d, Integer num, Integer num2, String str, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m195963d(modifier, c62959d, num, num2, str, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m195965f(Modifier modifier, C62959d c62959d, Integer num, Integer num2, String str, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m195963d(modifier, c62959d, num, num2, str, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m195966g(Modifier modifier, C62959d c62959d, Integer num, Integer num2, String str, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m195963d(modifier, c62959d, num, num2, str, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final int m195967h(@NotNull uh1 uh1Var) {
        Intrinsics.checkNotNullParameter(uh1Var, "<this>");
        switch (a.f251161a[uh1Var.ordinal()]) {
            case 1:
                return C18515R.dimen.icon__xs__sizing;
            case 2:
                return C18515R.dimen.icon__s__sizing;
            case 3:
                return C18515R.dimen.icon__m__sizing;
            case 4:
            case 5:
                return C18515R.dimen.icon__l__sizing;
            case 6:
                return C18515R.dimen.icon__xl__sizing;
            default:
                return C18515R.dimen.icon__m__sizing;
        }
    }

    @NotNull
    /* renamed from: i */
    public static final C62959d m195968i(@NotNull Icon icon, uh1 uh1Var, String str) {
        Intrinsics.checkNotNullParameter(icon, "<this>");
        String token = icon.getToken();
        if (token.length() <= 0) {
            token = null;
        }
        if (token == null) {
            token = "icon__" + icon.getId();
        }
        String str2 = token;
        String str3 = !(str == null || StringsKt.m130339n0(str)) ? str : null;
        if (uh1Var == null && (uh1Var = icon.getSize()) == null) {
            uh1Var = uh1.MEDIUM;
        }
        uh1 uh1Var2 = uh1Var;
        wh1 theme = icon.getTheme();
        if (theme == null) {
            theme = wh1.UNKNOWN__;
        }
        wh1 wh1Var = theme;
        vh1 spotLight = icon.getSpotLight();
        String title = icon.getTitle();
        if (title == null) {
            title = "";
        }
        return new C62959d(str2, str3, uh1Var2, wh1Var, spotLight, title);
    }

    /* renamed from: j */
    public static /* synthetic */ C62959d m195969j(Icon icon, uh1 uh1Var, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            uh1Var = null;
        }
        if ((i14 & 2) != 0) {
            str = icon.getDescription();
        }
        return m195968i(icon, uh1Var, str);
    }

    /* renamed from: k */
    public static final int m195970k(String str, String str2, int i14, InterfaceC3048a interfaceC3048a, int i15, int i16) {
        interfaceC3048a.mo12271u(1950696958);
        if ((i16 & 1) != 0) {
            str2 = null;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(1950696958, i15, -1, "com.eg.shareduicomponents.common.vo.toLocalResId (IconData.kt:161)");
        }
        if (str == null) {
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return i14;
        }
        Integer numM195972m = m195972m(str, str2, interfaceC3048a, i15 & WebSocketProtocol.PAYLOAD_SHORT, 0);
        if (numM195972m != null) {
            i14 = numM195972m.intValue();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return i14;
    }

    /* renamed from: l */
    public static final Integer m195971l(@NotNull String str, @NotNull Context context, String str2) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Integer numValueOf = Integer.valueOf(context.getResources().getIdentifier(str, CarConstants.KEY_DRAWABLE, context.getPackageName()));
        if (numValueOf.intValue() == 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf;
        }
        if (str2 == null) {
            return null;
        }
        return m195973n(str2 + str, context, null, 2, null);
    }

    /* renamed from: m */
    public static final Integer m195972m(@NotNull String str, String str2, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        interfaceC3048a.mo12271u(1512659905);
        Integer numM195973n = null;
        if ((i15 & 1) != 0) {
            str2 = null;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(1512659905, i14, -1, "com.eg.shareduicomponents.common.vo.toLocalResId (IconData.kt:143)");
        }
        Integer numM195973n2 = m195973n(str, (Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g()), null, 2, null);
        if (numM195973n2 != null) {
            numM195973n = numM195973n2;
        } else if (str2 != null) {
            numM195973n = m195973n(str2 + str, (Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g()), null, 2, null);
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return numM195973n;
    }

    /* renamed from: n */
    public static /* synthetic */ Integer m195973n(String str, Context context, String str2, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            str2 = null;
        }
        return m195971l(str, context, str2);
    }
}

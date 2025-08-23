package sg1;

import android.content.Context;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.cars.utils.CarConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;

/* compiled from: IconHelper.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\u001a+\u0010\u0004\u001a\u00020\u0002*\u0004\u0018\u00010\u00002\n\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\b\u0001\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a!\u0010\u0006\u001a\u0004\u0018\u00010\u0002*\u00020\u00002\n\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a'\u0010\n\u001a\u0004\u0018\u00010\u0002*\u00020\u00002\u0006\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u000f\u0010\r\u001a\u00020\fH\u0001¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"", "missingPrefix", "", "fallbackResourceId", "b", "(Ljava/lang/String;Ljava/lang/String;ILandroidx/compose/runtime/a;II)I", "d", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/a;II)Ljava/lang/Integer;", "Landroid/content/Context;", "context", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;Landroid/content/Context;Ljava/lang/String;)Ljava/lang/Integer;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/runtime/a;I)F", "secure-payment-fields_productionRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: sg1.e */
/* loaded from: classes17.dex */
public final class C68673e {
    /* renamed from: a */
    public static final float m214677a(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(-363425184);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-363425184, i14, -1, "com.eg.securePaymentFields.components.util.getSystemFontScale (IconHelper.kt:38)");
        }
        float fM123968f = 1.0f;
        try {
            fM123968f = C41123b.m123968f(((Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).getResources().getConfiguration().fontScale, 1.0f);
        } catch (Exception unused) {
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return fM123968f;
    }

    /* renamed from: b */
    public static final int m214678b(String str, String str2, int i14, InterfaceC3048a interfaceC3048a, int i15, int i16) {
        interfaceC3048a.mo12197N(-2071461167);
        if ((i16 & 1) != 0) {
            str2 = null;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(-2071461167, i15, -1, "com.eg.securePaymentFields.components.util.toLocalResId (IconHelper.kt:12)");
        }
        if (str == null) {
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12221Z();
            return i14;
        }
        Integer numM214680d = m214680d(str, str2, interfaceC3048a, i15 & WebSocketProtocol.PAYLOAD_SHORT, 0);
        if (numM214680d != null) {
            i14 = numM214680d.intValue();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return i14;
    }

    /* renamed from: c */
    public static final Integer m214679c(@NotNull String str, @NotNull Context context, String str2) {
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
        return m214681e(str2 + str, context, null, 2, null);
    }

    /* renamed from: d */
    public static final Integer m214680d(@NotNull String str, String str2, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        interfaceC3048a.mo12197N(425506926);
        Integer numM214681e = null;
        if ((i15 & 1) != 0) {
            str2 = null;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(425506926, i14, -1, "com.eg.securePaymentFields.components.util.toLocalResId (IconHelper.kt:21)");
        }
        Integer numM214681e2 = m214681e(str, (Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g()), null, 2, null);
        if (numM214681e2 != null) {
            numM214681e = numM214681e2;
        } else if (str2 != null) {
            numM214681e = m214681e(str2 + str, (Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g()), null, 2, null);
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return numM214681e;
    }

    /* renamed from: e */
    public static /* synthetic */ Integer m214681e(String str, Context context, String str2, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            str2 = null;
        }
        return m214679c(str, context, str2);
    }
}

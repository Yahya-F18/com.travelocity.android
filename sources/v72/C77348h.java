package v72;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import b82.AbstractC6229y0;
import b82.InterfaceC6183b0;
import b82.InterfaceC6213q0;
import b82.SocialButtonState;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.identity.common.C9318y0;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ml1;
import org.jetbrains.annotations.NotNull;
import p191dw.IdentitySocialAuthButtonAction;
import p251fw.LoginAnalyticsInteractionEvent;
import p662v4.C77246a;
import rz2.C66903q;
import tz2.InterfaceC74591w;
import u72.AbstractC74923j;
import u72.AbstractC74924k;
import u72.AbstractC74925l;
import u72.C74922i;
import u72.ThirdPartySignInButtonAttributes;

/* compiled from: SocialButton.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a/\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n\u001a\u0011\u0010\r\u001a\u00020\f*\u00020\u000b¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lb82/q0;", "socialButtonProvider", "Landroidx/compose/ui/Modifier;", "modifier", "Lb82/b0;", "intentProcessor", "Landroid/content/Context;", "context", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lb82/q0;Landroidx/compose/ui/Modifier;Lb82/b0;Landroid/content/Context;Landroidx/compose/runtime/a;I)V", "Lmd0/ml1;", "Lu72/l;", PhoneLaunchActivity.TAG, "(Lmd0/ml1;)Lu72/l;", "identity_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: v72.h */
/* loaded from: classes19.dex */
public final class C77348h {

    /* compiled from: SocialButton.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: v72.h$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f314287a;

        static {
            int[] iArr = new int[ml1.values().length];
            try {
                iArr[ml1.f195796g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ml1.f195797h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ml1.f195798i.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f314287a = iArr;
        }
    }

    /* renamed from: c */
    public static final void m242675c(@NotNull final InterfaceC6213q0 socialButtonProvider, @NotNull final Modifier modifier, @NotNull final InterfaceC6183b0 intentProcessor, @NotNull final Context context, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        Intrinsics.checkNotNullParameter(socialButtonProvider, "socialButtonProvider");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(intentProcessor, "intentProcessor");
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(230015657);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(socialButtonProvider) : interfaceC3048aMo12172C.mo12203Q(socialButtonProvider) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(intentProcessor) : interfaceC3048aMo12172C.mo12203Q(intentProcessor) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(context) ? 2048 : 1024;
        }
        int i16 = i15;
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(230015657, i16, -1, "com.eg.shareduicomponents.identity.customcomponents.initialauth.SocialButton (SocialButton.kt:25)");
            }
            AbstractC74925l abstractC74925lM242678f = m242678f(socialButtonProvider.getButtonType());
            String strMo27422d = socialButtonProvider.mo27422d();
            final SocialButtonState socialButtonState = (SocialButtonState) C77246a.m242495c(socialButtonProvider.mo27424f(), null, null, null, interfaceC3048aMo12172C, 0, 7).getValue();
            final InterfaceC74591w interfaceC74591w = (InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U());
            ThirdPartySignInButtonAttributes thirdPartySignInButtonAttributes = new ThirdPartySignInButtonAttributes(abstractC74925lM242678f, AbstractC74924k.a.f302935a, socialButtonState.getShouldShowLoading() ? AbstractC74923j.b.f302934a : new AbstractC74923j.LOADED(String.valueOf(strMo27422d), socialButtonProvider.mo27419a()), false, false, 24, null);
            interfaceC3048aMo12172C.mo12271u(6410156);
            boolean z14 = false;
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(socialButtonState) | ((i16 & 14) == 4 || ((i16 & 8) != 0 && interfaceC3048aMo12172C.mo12203Q(socialButtonProvider))) | interfaceC3048aMo12172C.mo12203Q(interfaceC74591w);
            if ((i16 & 896) == 256 || ((i16 & 512) != 0 && interfaceC3048aMo12172C.mo12203Q(intentProcessor))) {
                z14 = true;
            }
            boolean zMo12203Q = zMo12268t | z14 | interfaceC3048aMo12172C.mo12203Q(context);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                Function0 function0 = new Function0() { // from class: v72.f
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C77348h.m242676d(socialButtonState, socialButtonProvider, interfaceC74591w, intentProcessor, context);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(function0);
                objMo12199O = function0;
            }
            interfaceC3048aMo12172C.mo12262r();
            C74922i.m235271n(thirdPartySignInButtonAttributes, (Function0) objMo12199O, C2043r1.m7573h(modifier, 0.0f, 1, null), socialButtonProvider, null, interfaceC3048aMo12172C, (i16 << 9) & 7168, 16);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: v72.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C77348h.m242677e(socialButtonProvider, modifier, intentProcessor, context, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m242676d(SocialButtonState socialButtonState, InterfaceC6213q0 interfaceC6213q0, InterfaceC74591w interfaceC74591w, InterfaceC6183b0 interfaceC6183b0, Context context) {
        LoginAnalyticsInteractionEvent loginAnalyticsInteractionEvent;
        if (!socialButtonState.getShouldShowLoading()) {
            interfaceC6213q0.mo27425g(socialButtonState.m27431a(socialButtonState.getIdentifier(), true));
            IdentitySocialAuthButtonAction.InteractionAnalytic interactionAnalytic = (IdentitySocialAuthButtonAction.InteractionAnalytic) CollectionsKt.m123365x0(interfaceC6213q0.mo27423e(), 0);
            if (interactionAnalytic != null && (loginAnalyticsInteractionEvent = interactionAnalytic.getLoginAnalyticsInteractionEvent()) != null) {
                C9318y0.m36584d(loginAnalyticsInteractionEvent, interfaceC74591w.getTracking());
            }
            if (interfaceC6213q0.mo27421c()) {
                interfaceC6183b0.mo27344r1(context, new AbstractC6229y0.LegalPopupIntent(interfaceC6213q0.getIdentifier(), null, 2, null));
            } else {
                interfaceC6183b0.mo27344r1(context, new AbstractC6229y0.ActionIntent(interfaceC6213q0.getIdentifier()));
            }
        }
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m242677e(InterfaceC6213q0 interfaceC6213q0, Modifier modifier, InterfaceC6183b0 interfaceC6183b0, Context context, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m242675c(interfaceC6213q0, modifier, interfaceC6183b0, context, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: f */
    public static final AbstractC74925l m242678f(@NotNull ml1 ml1Var) {
        Intrinsics.checkNotNullParameter(ml1Var, "<this>");
        int i14 = a.f314287a[ml1Var.ordinal()];
        if (i14 == 1) {
            return AbstractC74925l.a.f302936a;
        }
        if (i14 == 2) {
            return AbstractC74925l.b.f302937a;
        }
        if (i14 == 3) {
            return AbstractC74925l.b.f302937a;
        }
        throw new NoWhenBranchMatchedException();
    }
}

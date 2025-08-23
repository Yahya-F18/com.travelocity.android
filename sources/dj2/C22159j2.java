package dj2;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cj2.C8290c;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import jj2.C37004c;
import kj2.C40594b;
import kotlin.C53423d0;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ContentShareInteractionRequestInput;
import md0.ContextInput;
import md0.ek3;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p447nh.ShareSocialInteractionElement;
import p447nh.SocialInteractionElementAnalyticEvent;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import pc3.EnumC59867a;
import rz2.C66892f0;
import rz2.C66903q;
import s72.C68036l;
import tz2.C74592x;
import tz2.InterfaceC74591w;

/* compiled from: ShareSocialInteraction.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a/\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n\u001a'\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0011²\u0006\u000e\u0010\u0010\u001a\u00020\u000f8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lnh/x;", "shareSocialInteractionElement", "Lkj2/b;", "contentShareInteractionViewModel", "", "postId", "Lcj2/c;", "intentLauncher", "", "i", "(Lnh/x;Lkj2/b;Ljava/lang/String;Lcj2/c;Landroidx/compose/runtime/a;I)V", "Lmd0/u40;", "contextInput", "s", "(Lmd0/u40;Lkj2/b;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "", "isShareClicked", "one-graph-experience_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: dj2.j2 */
/* loaded from: classes2.dex */
public final class C22159j2 {

    /* compiled from: Effects.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"dj2/j2$a", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: dj2.j2$a */
    public static final class a implements InterfaceC53418c0 {

        /* renamed from: a */
        public final /* synthetic */ ClipboardManager f76561a;

        /* renamed from: b */
        public final /* synthetic */ ClipboardManager.OnPrimaryClipChangedListener f76562b;

        public a(ClipboardManager clipboardManager, ClipboardManager.OnPrimaryClipChangedListener onPrimaryClipChangedListener) {
            this.f76561a = clipboardManager;
            this.f76562b = onPrimaryClipChangedListener;
        }

        @Override // kotlin.InterfaceC53418c0
        public void dispose() {
            this.f76561a.removePrimaryClipChangedListener(this.f76562b);
        }
    }

    /* renamed from: i */
    public static final void m64876i(@NotNull final ShareSocialInteractionElement shareSocialInteractionElement, @NotNull C40594b contentShareInteractionViewModel, @NotNull final String postId, @NotNull final C8290c intentLauncher, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Object obj;
        ClipboardManager clipboardManager;
        final String str;
        C40594b c40594b;
        Intrinsics.checkNotNullParameter(shareSocialInteractionElement, "shareSocialInteractionElement");
        Intrinsics.checkNotNullParameter(contentShareInteractionViewModel, "contentShareInteractionViewModel");
        Intrinsics.checkNotNullParameter(postId, "postId");
        Intrinsics.checkNotNullParameter(intentLauncher, "intentLauncher");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2090269422);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(shareSocialInteractionElement) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(contentShareInteractionViewModel) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(postId) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(intentLauncher) ? 2048 : 1024;
        }
        int i16 = i15;
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            c40594b = contentShareInteractionViewModel;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2090269422, i16, -1, "com.eg.shareduicomponents.oneGraphExperience.locationScout.ShareSocialInteraction (ShareSocialInteraction.kt:52)");
            }
            final Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            ContextInput contextInputM209675E = C66892f0.m209675E(interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12271u(-1747830807);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            String value = shareSocialInteractionElement.getShareLink().getValue();
            if (value == null) {
                value = "";
            }
            final String str2 = value;
            Object systemService = context.getSystemService("clipboard");
            Intrinsics.m123813h(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
            ClipboardManager clipboardManager2 = (ClipboardManager) systemService;
            final C37004c c37004c = new C37004c(C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())));
            ShareSocialInteractionElement.Analytics analytics = shareSocialInteractionElement.getAnalytics();
            final SocialInteractionElementAnalyticEvent socialInteractionElementAnalyticEvent = analytics != null ? analytics.getSocialInteractionElementAnalyticEvent() : null;
            Modifier.Companion companion2 = Modifier.INSTANCE;
            interfaceC3048aMo12172C.mo12271u(-1747814313);
            boolean zMo12203Q = ((i16 & 7168) == 2048) | interfaceC3048aMo12172C.mo12203Q(context) | interfaceC3048aMo12172C.mo12268t(str2) | interfaceC3048aMo12172C.mo12268t(socialInteractionElementAnalyticEvent) | interfaceC3048aMo12172C.mo12203Q(c37004c);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                clipboardManager = clipboardManager2;
                obj = new Function0() { // from class: dj2.b2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C22159j2.m64884q(intentLauncher, context, str2, socialInteractionElementAnalyticEvent, c37004c);
                    }
                };
                str = str2;
                interfaceC3048aMo12172C.mo12187I(obj);
            } else {
                obj = objMo12199O2;
                clipboardManager = clipboardManager2;
                str = str2;
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM8471d = C2258n.m8471d(companion2, false, null, null, (Function0) obj, 7, null);
            interfaceC3048aMo12172C.mo12271u(-1747800214);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(shareSocialInteractionElement);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function1() { // from class: dj2.c2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return C22159j2.m64885r(shareSocialInteractionElement, (InterfaceC77038w) obj2);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241497e = C77028m.m241497e(modifierM8471d, true, (Function1) objMo12199O3);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12804g(), interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM241497e);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            Modifier modifierM15206a = C3519q2.m15206a(companion2, "shareIcon");
            interfaceC3048aMo12172C.mo12271u(-759150839);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new Function1() { // from class: dj2.d2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return C22159j2.m64881n((InterfaceC77038w) obj2);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241495c = C77028m.m241495c(modifierM15206a, (Function1) objMo12199O4);
            final ClipboardManager clipboardManager3 = clipboardManager;
            C18470y.m46503d(C68036l.m213517a(context, shareSocialInteractionElement.getPrimaryIcon().getToken()), EnumC59867a.f237977h, modifierM241495c, null, C18516a.f60310a.m48087zg(interfaceC3048aMo12172C, C18516a.f60311b), interfaceC3048aMo12172C, 48, 8);
            C2049t1.m7612a(C2043r1.m7574i(companion2, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            Modifier modifierM15206a2 = C3519q2.m15206a(companion2, "shareLabel");
            interfaceC3048aMo12172C.mo12271u(-759135607);
            Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O5 == companion.m12453a()) {
                objMo12199O5 = new Function1() { // from class: dj2.e2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return C22159j2.m64878k((InterfaceC77038w) obj2);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O5);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18465v0.m46468a(shareSocialInteractionElement.getPrimaryText(), new AbstractC52073a.b(EnumC52076d.f208148e, EnumC52075c.f208141l, 0, null, 12, null), C77028m.m241495c(modifierM15206a2, (Function1) objMo12199O5), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.b.f208126f << 3, 56);
            Unit unit = Unit.f159932a;
            interfaceC3048aMo12172C.mo12271u(-759126243);
            boolean zMo12203Q3 = interfaceC3048aMo12172C.mo12203Q(clipboardManager3) | interfaceC3048aMo12172C.mo12268t(str);
            Object objMo12199O6 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q3 || objMo12199O6 == companion.m12453a()) {
                objMo12199O6 = new Function1() { // from class: dj2.f2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return C22159j2.m64879l(clipboardManager3, str, interfaceC53449i1, (C53423d0) obj2);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O6);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167423c(unit, (Function1) objMo12199O6, interfaceC3048aMo12172C, 6);
            interfaceC3048aMo12172C.mo12271u(-759106181);
            if (m64877j(interfaceC53449i1)) {
                c40594b = contentShareInteractionViewModel;
                m64886s(contextInputM209675E, c40594b, postId, interfaceC3048aMo12172C, i16 & 1008);
                m64883p(interfaceC53449i1, false);
            } else {
                c40594b = contentShareInteractionViewModel;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final C40594b c40594b2 = c40594b;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: dj2.g2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C22159j2.m64882o(shareSocialInteractionElement, c40594b2, postId, intentLauncher, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: j */
    public static final boolean m64877j(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: k */
    public static final Unit m64878k(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final InterfaceC53418c0 m64879l(final ClipboardManager clipboardManager, final String str, final InterfaceC53449i1 interfaceC53449i1, C53423d0 DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        ClipboardManager.OnPrimaryClipChangedListener onPrimaryClipChangedListener = new ClipboardManager.OnPrimaryClipChangedListener() { // from class: dj2.i2
            @Override // android.content.ClipboardManager.OnPrimaryClipChangedListener
            public final void onPrimaryClipChanged() {
                C22159j2.m64880m(clipboardManager, str, interfaceC53449i1);
            }
        };
        clipboardManager.addPrimaryClipChangedListener(onPrimaryClipChangedListener);
        return new a(clipboardManager, onPrimaryClipChangedListener);
    }

    /* renamed from: m */
    public static final void m64880m(ClipboardManager clipboardManager, String str, InterfaceC53449i1 interfaceC53449i1) {
        String string;
        ClipData primaryClip = clipboardManager.getPrimaryClip();
        if (primaryClip == null || primaryClip.getItemCount() <= 0) {
            return;
        }
        CharSequence text = primaryClip.getItemAt(0).getText();
        if (text == null || (string = text.toString()) == null) {
            string = "";
        }
        if (!Intrinsics.m123810e(string, str) || m64877j(interfaceC53449i1)) {
            return;
        }
        m64883p(interfaceC53449i1, true);
    }

    /* renamed from: n */
    public static final Unit m64881n(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m64882o(ShareSocialInteractionElement shareSocialInteractionElement, C40594b c40594b, String str, C8290c c8290c, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m64876i(shareSocialInteractionElement, c40594b, str, c8290c, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final void m64883p(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: q */
    public static final Unit m64884q(C8290c c8290c, Context context, String str, SocialInteractionElementAnalyticEvent socialInteractionElementAnalyticEvent, C37004c c37004c) {
        c8290c.m33989c(context, str);
        if (socialInteractionElementAnalyticEvent != null) {
            c37004c.m110567s("Travel Video", socialInteractionElementAnalyticEvent.getPayload());
        }
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m64885r(ShareSocialInteractionElement shareSocialInteractionElement, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241654o0(semantics, C77024i.INSTANCE.m241445a());
        C77035t.m241632d0(semantics, shareSocialInteractionElement.getAccessibility());
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final void m64886s(@NotNull final ContextInput contextInput, @NotNull final C40594b contentShareInteractionViewModel, @NotNull final String postId, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        Intrinsics.checkNotNullParameter(contentShareInteractionViewModel, "contentShareInteractionViewModel");
        Intrinsics.checkNotNullParameter(postId, "postId");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1574885334);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(contextInput) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(contentShareInteractionViewModel) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(postId) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1574885334, i15, -1, "com.eg.shareduicomponents.oneGraphExperience.locationScout.UpdateShareCount (ShareSocialInteraction.kt:137)");
            }
            InterfaceC53449i1<Boolean> interfaceC53449i1M121920s3 = contentShareInteractionViewModel.m121920s3();
            InterfaceC53449i1<Throwable> interfaceC53449i1M121919r3 = contentShareInteractionViewModel.m121919r3();
            contentShareInteractionViewModel.m121918p3(contextInput, new ContentShareInteractionRequestInput(postId, ek3.f190473g, "TRAVELSHOP"));
            if (!interfaceC53449i1M121920s3.getValue().booleanValue() && interfaceC53449i1M121920s3.getValue().booleanValue()) {
                interfaceC53449i1M121919r3.getValue();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: dj2.h2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C22159j2.m64887t(contextInput, contentShareInteractionViewModel, postId, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: t */
    public static final Unit m64887t(ContextInput contextInput, C40594b c40594b, String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m64886s(contextInput, c40594b, str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}

package c82;

import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.material.C2711a4;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import db3.C21574e;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p307i2.C33519j;
import p396l2.C42759h;
import p607t1.C71323b;
import p607t1.C71326e;
import p607t1.C71327f;
import xb3.AbstractC82441k;
import xb3.EnumC82438h;

/* compiled from: SignInPromptCard.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001aa\u0010\u000e\u001a\u00020\f2\b\b\u0001\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"", IconElement.JSON_PROPERTY_ICON, "", "title", "body", MJExtensionShareKt.SHARE_TRIP_BUTTON_TEXT, "Landroidx/compose/ui/Modifier;", "modifier", "disclaimer", "", "isNewExperienceEnabled", "Lkotlin/Function0;", "", "onClick", "b", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/Boolean;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "identity_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: c82.b */
/* loaded from: classes19.dex */
public final class C7632b {

    /* compiled from: SignInPromptCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: c82.b$a */
    public static final class a implements Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function0<Unit> f39271d;

        /* renamed from: e */
        public final /* synthetic */ String f39272e;

        public a(Function0<Unit> function0, String str) {
            this.f39271d = function0;
            this.f39272e = str;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: a */
        public final void m31721a(InterfaceC2035o1 EGDSCard, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(EGDSCard, "$this$EGDSCard");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1504334211, i14, -1, "com.eg.shareduicomponents.identity.signin.SignInPromptCard.<anonymous> (SignInPromptCard.kt:88)");
            }
            EGDSButtonKt.m45618g(new AbstractC82441k.Tertiary(EnumC82438h.f340254h, null, 2, 0 == true ? 1 : 0), this.f39271d, C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), null, this.f39272e, null, false, false, false, null, interfaceC3048a, 390, 1000);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2035o1 interfaceC2035o1, InterfaceC3048a interfaceC3048a, Integer num) {
            m31721a(interfaceC2035o1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: SignInPromptCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: c82.b$b */
    public static final class b implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f39273d;

        /* renamed from: e */
        public final /* synthetic */ String f39274e;

        /* renamed from: f */
        public final /* synthetic */ String f39275f;

        /* renamed from: g */
        public final /* synthetic */ String f39276g;

        public b(int i14, String str, String str2, String str3) {
            this.f39273d = i14;
            this.f39274e = str;
            this.f39275f = str2;
            this.f39276g = str3;
        }

        /* renamed from: a */
        public final void m31722a(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 6) == 0) {
                i15 = i14 | (interfaceC3048a.mo12268t(it) ? 4 : 2);
            } else {
                i15 = i14;
            }
            if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-728566266, i15, -1, "com.eg.shareduicomponents.identity.signin.SignInPromptCard.<anonymous> (SignInPromptCard.kt:55)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(C1998d1.m7347j(companion, it), 0.0f, 1, null);
            InterfaceC3070c.b bVarM12804g = InterfaceC3070c.INSTANCE.m12804g();
            int i16 = this.f39273d;
            String str = this.f39274e;
            String str2 = this.f39275f;
            String str3 = this.f39276g;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), bVarM12804g, interfaceC3048a, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7573h);
            InterfaceC3377c.Companion aVar = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = aVar.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, aVar.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, aVar.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = aVar.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, aVar.m14362f());
            C2044s c2044s = C2044s.f10280a;
            float f14 = 30;
            ImageKt.m6659a(C71326e.m223049c(i16, interfaceC3048a, 0), null, C2043r1.m7589x(companion, C42759h.m134762p(f14), C42759h.m134762p(f14)), null, null, 0.0f, null, interfaceC3048a, 432, Constants.SWIPE_MIN_DISTANCE);
            Modifier modifierM7352o = C1998d1.m7352o(companion, 0.0f, C71327f.m223050a(C18515R.dimen.spacing__2x, interfaceC3048a, 0), 0.0f, 0.0f, 13, null);
            long jM223039a = C71323b.m223039a(C18515R.color.text__primary__text_color, interfaceC3048a, 0);
            C33519j.Companion companion2 = C33519j.INSTANCE;
            C33519j c33519jM99518h = C33519j.m99518h(companion2.m99525a());
            C21574e c21574e = C21574e.f74567a;
            int i17 = C21574e.f74568b;
            C2711a4.m10603b(str, modifierM7352o, jM223039a, 0L, null, null, null, 0L, null, c33519jM99518h, 0L, 0, false, 0, 0, null, c21574e.m63401c(interfaceC3048a, i17).getH6(), interfaceC3048a, 0, 0, 65016);
            C2711a4.m10603b(str2, C1998d1.m7352o(companion, 0.0f, C71327f.m223050a(C18515R.dimen.spacing__1x, interfaceC3048a, 0), 0.0f, 0.0f, 13, null), C71323b.m223039a(C18515R.color.text__secondary__text_color, interfaceC3048a, 0), 0L, null, null, null, 0L, null, C33519j.m99518h(companion2.m99525a()), 0L, 0, false, 0, 0, null, c21574e.m63401c(interfaceC3048a, i17).getSubtitle1(), interfaceC3048a, 0, 0, 65016);
            interfaceC3048a.mo12271u(-682498152);
            if (str3 != null) {
                C2711a4.m10603b(str3, C1998d1.m7352o(companion, 0.0f, C71327f.m223050a(C18515R.dimen.spacing__1x, interfaceC3048a, 0), 0.0f, 0.0f, 13, null), C71323b.m223039a(C18515R.color.text__secondary__text_color, interfaceC3048a, 0), 0L, null, null, null, 0L, null, C33519j.m99518h(companion2.m99525a()), 0L, 0, false, 0, 0, null, c21574e.m63401c(interfaceC3048a, i17).getSubtitle1(), interfaceC3048a, 0, 0, 65016);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m31722a(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:116:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x011d  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m31719b(final int r26, @org.jetbrains.annotations.NotNull final java.lang.String r27, @org.jetbrains.annotations.NotNull final java.lang.String r28, @org.jetbrains.annotations.NotNull final java.lang.String r29, androidx.compose.p019ui.Modifier r30, java.lang.String r31, java.lang.Boolean r32, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r33, androidx.compose.runtime.InterfaceC3048a r34, final int r35, final int r36) {
        /*
            Method dump skipped, instructions count: 407
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: c82.C7632b.m31719b(int, java.lang.String, java.lang.String, java.lang.String, androidx.compose.ui.Modifier, java.lang.String, java.lang.Boolean, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: c */
    public static final Unit m31720c(int i14, String str, String str2, String str3, Modifier modifier, String str4, Boolean bool, Function0 function0, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m31719b(i14, str, str2, str3, modifier, str4, bool, function0, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }
}

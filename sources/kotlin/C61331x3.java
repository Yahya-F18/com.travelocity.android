package kotlin;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.List;
import kotlin.AbstractC61224c1;
import kotlin.C33721b0;
import kotlin.C33744n;
import kotlin.C33747p;
import kotlin.C33756y;
import kotlin.C53512x1;
import kotlin.C88643b;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p222ey.UniversalProfileAvatarChangeComponentFragment;
import p222ey.UniversalProfileButtonFragment;
import p222ey.UniversalProfileChangeAvatarFormFragment;
import p222ey.UniversalProfileCloseActionFragment;
import p222ey.UniversalProfileNavigationBarFragment;
import p338j7.C36207i;
import p658v0.C76975c;
import tm.UniversalProfileInteractionAnalyticEvent;
import tz2.InterfaceC74590v;

/* compiled from: UpdateProfileNavHost.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aM\u0010\t\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00062\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006H\u0001¢\u0006\u0004\b\t\u0010\n\u001a?\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00062\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006H\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a=\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u001d\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u001d\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0019\u0010\u0018\u001a\u001d\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u001a\u0010\u0018\u001a\u001d\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u001b\u0010\u0018¨\u0006!²\u0006\u000e\u0010\u001d\u001a\u00020\u001c8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u001f\u001a\u00020\u001e8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010 \u001a\u00020\u001c8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lpw1/k;", "viewModel", "Lkotlin/Function1;", "Lpw1/i2;", "", "onSaveProfilePicture", "Lkotlin/Function0;", "onCancel", "onBack", "X", "(Lpw1/k;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Li7/b0;", "navController", "J", "(Li7/b0;Lpw1/k;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "", "uri", "x", "(Ljava/lang/String;Li7/b0;Lpw1/k;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Ley/r1;", "profileAvatarFormData", "Ltz2/v;", "localTracker", "f0", "(Ley/r1;Ltz2/v;)V", "g0", "d0", "e0", "", "hasPermission", "Lpw1/x1;", "permissionDeniedTYpe", "hasUpdateDiscard", "customer-profile_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: pw1.x3 */
/* loaded from: classes18.dex */
public final class C61331x3 {

    /* compiled from: UpdateProfileNavHost.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pw1.x3$a */
    public static final class a implements Function3<C33744n, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C33721b0 f243893d;

        /* renamed from: e */
        public final /* synthetic */ C61262k f243894e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f243895f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f243896g;

        public a(C33721b0 c33721b0, C61262k c61262k, Function0<Unit> function0, Function0<Unit> function02) {
            this.f243893d = c33721b0;
            this.f243894e = c61262k;
            this.f243895f = function0;
            this.f243896g = function02;
        }

        /* renamed from: a */
        public final void m191579a(C33744n it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (C3049b.m12463J()) {
                C3049b.m12472S(1930839481, i14, -1, "com.eg.shareduicomponents.customerprofile.profileUpdate.AddOrChangeUserProfilePicNavigation.<anonymous>.<anonymous>.<anonymous> (UpdateProfileNavHost.kt:36)");
            }
            C61331x3.m191529J(this.f243893d, this.f243894e, this.f243895f, this.f243896g, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a, Integer num) {
            m191579a(c33744n, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: UpdateProfileNavHost.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pw1.x3$b */
    public static final class b implements Function3<C33744n, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C33721b0 f243897d;

        /* renamed from: e */
        public final /* synthetic */ C61262k f243898e;

        /* renamed from: f */
        public final /* synthetic */ Function1<ImageConfiguration, Unit> f243899f;

        /* JADX WARN: Multi-variable type inference failed */
        public b(C33721b0 c33721b0, C61262k c61262k, Function1<? super ImageConfiguration, Unit> function1) {
            this.f243897d = c33721b0;
            this.f243898e = c61262k;
            this.f243899f = function1;
        }

        /* renamed from: a */
        public final void m191580a(C33744n backStackEntry, InterfaceC3048a interfaceC3048a, int i14) throws UnsupportedEncodingException {
            Intrinsics.checkNotNullParameter(backStackEntry, "backStackEntry");
            if (C3049b.m12463J()) {
                C3049b.m12472S(1513925872, i14, -1, "com.eg.shareduicomponents.customerprofile.profileUpdate.AddOrChangeUserProfilePicNavigation.<anonymous>.<anonymous>.<anonymous> (UpdateProfileNavHost.kt:40)");
            }
            Bundle arguments = backStackEntry.getArguments();
            String strDecode = URLDecoder.decode(arguments != null ? arguments.getString("uri") : null, StandardCharsets.UTF_8.name());
            Intrinsics.m123812g(strDecode);
            C61331x3.m191576x(strDecode, this.f243897d, this.f243898e, this.f243899f, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a, Integer num) throws UnsupportedEncodingException {
            m191580a(c33744n, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final boolean m191520A(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: B */
    public static final void m191521B(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: C */
    public static final Unit m191522C(UniversalProfileChangeAvatarFormFragment universalProfileChangeAvatarFormFragment, InterfaceC74590v interfaceC74590v, Function1 function1, ImageConfiguration imageConfiguration) {
        Intrinsics.checkNotNullParameter(imageConfiguration, "imageConfiguration");
        m191559g0(universalProfileChangeAvatarFormFragment, interfaceC74590v);
        function1.invoke(imageConfiguration);
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m191523D(UniversalProfileChangeAvatarFormFragment universalProfileChangeAvatarFormFragment, InterfaceC74590v interfaceC74590v, C61262k c61262k, C33721b0 c33721b0) {
        m191557f0(universalProfileChangeAvatarFormFragment, interfaceC74590v);
        c61262k.m191281Z3();
        c33721b0.m100283f0();
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Unit m191524E(UniversalProfileChangeAvatarFormFragment universalProfileChangeAvatarFormFragment, InterfaceC74590v interfaceC74590v, C33721b0 c33721b0, C61262k c61262k) {
        m191553d0(universalProfileChangeAvatarFormFragment, interfaceC74590v);
        c33721b0.m100283f0();
        c61262k.m191285d4(EnumC61335y2.f243909d);
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final Unit m191525F(InterfaceC53449i1 interfaceC53449i1) {
        m191521B(interfaceC53449i1, true);
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final Unit m191526G(InterfaceC53449i1 interfaceC53449i1) {
        m191521B(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final Unit m191527H(UniversalProfileChangeAvatarFormFragment universalProfileChangeAvatarFormFragment, InterfaceC74590v interfaceC74590v, C33721b0 c33721b0, C61262k c61262k, InterfaceC53449i1 interfaceC53449i1) {
        m191555e0(universalProfileChangeAvatarFormFragment, interfaceC74590v);
        c33721b0.m100283f0();
        m191521B(interfaceC53449i1, false);
        c61262k.m191285d4(EnumC61335y2.f243909d);
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final Unit m191528I(String str, C33721b0 c33721b0, C61262k c61262k, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m191576x(str, c33721b0, c61262k, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:147:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x015c A[LOOP:0: B:84:0x0156->B:86:0x015c, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01b8  */
    /* renamed from: J */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m191529J(@org.jetbrains.annotations.NotNull final kotlin.C33721b0 r18, @org.jetbrains.annotations.NotNull final kotlin.C61262k r19, kotlin.jvm.functions.Function0<kotlin.Unit> r20, kotlin.jvm.functions.Function0<kotlin.Unit> r21, androidx.compose.runtime.InterfaceC3048a r22, final int r23, final int r24) {
        /*
            Method dump skipped, instructions count: 747
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C61331x3.m191529J(i7.b0, pw1.k, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: K */
    public static final Unit m191530K() {
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final Unit m191531L() {
        return Unit.f159932a;
    }

    /* renamed from: M */
    public static final boolean m191532M(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: N */
    public static final void m191533N(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: O */
    public static final EnumC61329x1 m191534O(InterfaceC53449i1<EnumC61329x1> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: P */
    public static final void m191535P(InterfaceC53449i1<EnumC61329x1> interfaceC53449i1, EnumC61329x1 enumC61329x1) {
        interfaceC53449i1.setValue(enumC61329x1);
    }

    /* renamed from: Q */
    public static final Unit m191536Q(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: R */
    public static final Unit m191537R(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: S */
    public static final Unit m191538S(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, EnumC61329x1 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        m191533N(interfaceC53449i1, true);
        m191535P(interfaceC53449i12, it);
        return Unit.f159932a;
    }

    /* renamed from: T */
    public static final Unit m191539T(C61262k c61262k, UniversalProfileAvatarChangeComponentFragment universalProfileAvatarChangeComponentFragment, Context context, C33721b0 c33721b0, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        c61262k.m191283b4(new AvatarValidationState(null, false, null, null, 15, null));
        if (universalProfileAvatarChangeComponentFragment != null && !C61310t2.m191426e(uri, context, c61262k, universalProfileAvatarChangeComponentFragment)) {
            return Unit.f159932a;
        }
        C33747p.m100233b0(c33721b0, AbstractC61224c1.b.f243496b.m191202b(uri), null, null, 6, null);
        return Unit.f159932a;
    }

    /* renamed from: U */
    public static final Unit m191540U(InterfaceC53449i1 interfaceC53449i1, boolean z14) {
        m191533N(interfaceC53449i1, z14);
        return Unit.f159932a;
    }

    /* renamed from: V */
    public static final Unit m191541V(InterfaceC53449i1 interfaceC53449i1, boolean z14) {
        m191533N(interfaceC53449i1, z14);
        return Unit.f159932a;
    }

    /* renamed from: W */
    public static final Unit m191542W(C33721b0 c33721b0, C61262k c61262k, Function0 function0, Function0 function02, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m191529J(c33721b0, c61262k, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:97:? A[RETURN, SYNTHETIC] */
    /* renamed from: X */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m191543X(@org.jetbrains.annotations.NotNull final kotlin.C61262k r16, kotlin.jvm.functions.Function1<? super kotlin.ImageConfiguration, kotlin.Unit> r17, kotlin.jvm.functions.Function0<kotlin.Unit> r18, kotlin.jvm.functions.Function0<kotlin.Unit> r19, androidx.compose.runtime.InterfaceC3048a r20, final int r21, final int r22) {
        /*
            Method dump skipped, instructions count: 389
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C61331x3.m191543X(pw1.k, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: Y */
    public static final Unit m191544Y(ImageConfiguration it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: Z */
    public static final Unit m191545Z() {
        return Unit.f159932a;
    }

    /* renamed from: a0 */
    public static final Unit m191547a0() {
        return Unit.f159932a;
    }

    /* renamed from: b0 */
    public static final Unit m191549b0(C33721b0 c33721b0, C61262k c61262k, Function0 function0, Function0 function02, Function1 function1, C33756y NavHost) {
        Intrinsics.checkNotNullParameter(NavHost, "$this$NavHost");
        C36207i.m108290b(NavHost, AbstractC61224c1.a.f243495b.getRoute(), null, null, C76975c.m241306c(1930839481, true, new a(c33721b0, c61262k, function0, function02)), 6, null);
        C36207i.m108290b(NavHost, AbstractC61224c1.b.f243496b.getRoute(), null, null, C76975c.m241306c(1513925872, true, new b(c33721b0, c61262k, function1)), 6, null);
        return Unit.f159932a;
    }

    /* renamed from: c0 */
    public static final Unit m191551c0(C61262k c61262k, Function1 function1, Function0 function0, Function0 function02, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m191543X(c61262k, function1, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: d0 */
    public static final void m191553d0(@NotNull UniversalProfileChangeAvatarFormFragment profileAvatarFormData, @NotNull InterfaceC74590v localTracker) {
        Object next;
        Intrinsics.checkNotNullParameter(profileAvatarFormData, "profileAvatarFormData");
        Intrinsics.checkNotNullParameter(localTracker, "localTracker");
        Iterator<T> it = profileAvatarFormData.getNavigationBar().getUniversalProfileNavigationBarFragment().getDismissAction().getUniversalProfileCloseActionFragment().m76959a().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            UniversalProfileInteractionAnalyticEvent universalProfileInteractionAnalyticEvent = ((UniversalProfileCloseActionFragment.Analytic) next).getUniversalProfileInteractionAnalyticEvent();
            if (Intrinsics.m123810e(universalProfileInteractionAnalyticEvent != null ? universalProfileInteractionAnalyticEvent.getEventName() : null, "profile_image_adjust_back.selected")) {
                break;
            }
        }
        UniversalProfileCloseActionFragment.Analytic analytic = (UniversalProfileCloseActionFragment.Analytic) next;
        C88643b.m278529e(analytic != null ? analytic.getUniversalProfileInteractionAnalyticEvent() : null, localTracker);
    }

    /* renamed from: e0 */
    public static final void m191555e0(@NotNull UniversalProfileChangeAvatarFormFragment profileAvatarFormData, @NotNull InterfaceC74590v localTracker) {
        UniversalProfileButtonFragment.Analytic analytic;
        UniversalProfileButtonFragment universalProfileButtonFragment;
        UniversalProfileButtonFragment.Action action;
        List<UniversalProfileButtonFragment.Analytic> listM77168a;
        Object next;
        Intrinsics.checkNotNullParameter(profileAvatarFormData, "profileAvatarFormData");
        Intrinsics.checkNotNullParameter(localTracker, "localTracker");
        UniversalProfileNavigationBarFragment.CancelButton cancelButton = profileAvatarFormData.getNavigationBar().getUniversalProfileNavigationBarFragment().getCancelButton();
        if (cancelButton == null || (universalProfileButtonFragment = cancelButton.getUniversalProfileButtonFragment()) == null || (action = universalProfileButtonFragment.getAction()) == null || (listM77168a = action.m77168a()) == null) {
            analytic = null;
        } else {
            Iterator<T> it = listM77168a.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                UniversalProfileInteractionAnalyticEvent universalProfileInteractionAnalyticEvent = ((UniversalProfileButtonFragment.Analytic) next).getUniversalProfileInteractionAnalyticEvent();
                if (Intrinsics.m123810e(universalProfileInteractionAnalyticEvent != null ? universalProfileInteractionAnalyticEvent.getEventName() : null, "profile_image_adjust_cancel.selected")) {
                    break;
                }
            }
            analytic = (UniversalProfileButtonFragment.Analytic) next;
        }
        Iterator<T> it4 = profileAvatarFormData.getNavigationBar().getUniversalProfileNavigationBarFragment().getDismissAction().getUniversalProfileCloseActionFragment().m76959a().iterator();
        while (it4.hasNext()) {
            C88643b.m278529e(((UniversalProfileCloseActionFragment.Analytic) it4.next()).getUniversalProfileInteractionAnalyticEvent(), localTracker);
        }
        C88643b.m278529e(analytic != null ? analytic.getUniversalProfileInteractionAnalyticEvent() : null, localTracker);
    }

    /* renamed from: f0 */
    public static final void m191557f0(@NotNull UniversalProfileChangeAvatarFormFragment profileAvatarFormData, @NotNull InterfaceC74590v localTracker) {
        Intrinsics.checkNotNullParameter(profileAvatarFormData, "profileAvatarFormData");
        Intrinsics.checkNotNullParameter(localTracker, "localTracker");
        UniversalProfileButtonFragment.Analytic analytic = (UniversalProfileButtonFragment.Analytic) CollectionsKt.firstOrNull(profileAvatarFormData.getCropSection().getUniversalProfileAvatarCropComponentFragment().getChoosePhotoButton().getUniversalProfileButtonFragment().getAction().m77168a());
        if (analytic != null) {
            C88643b.m278529e(analytic.getUniversalProfileInteractionAnalyticEvent(), localTracker);
        }
    }

    /* renamed from: g0 */
    public static final void m191559g0(@NotNull UniversalProfileChangeAvatarFormFragment profileAvatarFormData, @NotNull InterfaceC74590v localTracker) {
        Intrinsics.checkNotNullParameter(profileAvatarFormData, "profileAvatarFormData");
        Intrinsics.checkNotNullParameter(localTracker, "localTracker");
        UniversalProfileButtonFragment.Analytic analytic = (UniversalProfileButtonFragment.Analytic) CollectionsKt.firstOrNull(profileAvatarFormData.getCropSection().getUniversalProfileAvatarCropComponentFragment().getSaveButton().getUniversalProfileButtonFragment().getAction().m77168a());
        if (analytic != null) {
            C88643b.m278529e(analytic.getUniversalProfileInteractionAnalyticEvent(), localTracker);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:116:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:117:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00c1  */
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m191576x(@org.jetbrains.annotations.NotNull final java.lang.String r18, @org.jetbrains.annotations.NotNull final kotlin.C33721b0 r19, @org.jetbrains.annotations.NotNull final kotlin.C61262k r20, kotlin.jvm.functions.Function1<? super kotlin.ImageConfiguration, kotlin.Unit> r21, androidx.compose.runtime.InterfaceC3048a r22, final int r23, final int r24) {
        /*
            Method dump skipped, instructions count: 675
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C61331x3.m191576x(java.lang.String, i7.b0, pw1.k, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: y */
    public static final Unit m191577y(ImageConfiguration it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m191578z(String str, C33721b0 c33721b0, C61262k c61262k, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m191576x(str, c33721b0, c61262k, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}

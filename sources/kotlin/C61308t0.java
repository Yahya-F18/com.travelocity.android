package kotlin;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.material.C2821u2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.shareduicomponents.customerprofile.C9139R;
import du3.C23268a;
import io.ably.lib.transport.Defaults;
import java.net.MalformedURLException;
import java.net.URL;
import java.security.NoSuchAlgorithmException;
import java.util.Iterator;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C61308t0;
import kotlin.C73860g1;
import kotlin.C88643b;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p222ey.UIBannerFragment;
import p222ey.UniversalProfileAvatarCropComponentFragment;
import p222ey.UniversalProfileAvatarUploadConfirmationComponentFragment;
import p222ey.UniversalProfileButtonFragment;
import p222ey.UniversalProfileChangeAvatarFormFragment;
import p222ey.UniversalProfileErrorSummaryFragment;
import p222ey.UniversalProfileImageUploadConfigurationFragment;
import p222ey.UniversalProfileNavigationBarFragment;
import p396l2.C42759h;
import p658v0.C76975c;
import p662v4.C77246a;
import rz2.C66903q;
import tm.UniversalProfileAvatarUploadErrorSummaryFragment;
import tm.UniversalProfileGenerateAvatarUploadUrlResponseFragment;
import tz2.AbstractC74583o;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uz2.AbstractC76863d;
import xv3.InterfaceC84103o0;

/* compiled from: AddOrChangeUserProfilePicCropper.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\u001ae\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\n2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\nH\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001a9\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u001f\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u001bH\u0000¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u0017\u0010\"\u001a\u00020\u00102\u0006\u0010!\u001a\u00020 H\u0000¢\u0006\u0004\b\"\u0010#¨\u0006(²\u0006\u000e\u0010$\u001a\u00020\u00008\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010%\u001a\u00020\u00108\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010&\u001a\u00020\u00108\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010'\u001a\u00020\u00108\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroid/net/Uri;", "uri", "Ley/r1;", "profileAvatarFormData", "Lpw1/k;", "viewModel", "Lkotlin/Function1;", "Lpw1/i2;", "", "onSave", "Lkotlin/Function0;", "onChooseNewPhoto", "onBack", "onCancel", "b", "(Landroid/net/Uri;Ley/r1;Lpw1/k;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "", "isAvatarS3UploadExperimentEnabled", "Lpw1/y2;", "profileUploadStatus", "Ltm/f8$b;", "generateUploadUrlErrorResponse", "Ley/k0;", "cropSection", "t", "(ZLpw1/y2;Ltm/f8$b;Ley/k0;Lpw1/k;)V", "config", "Landroid/content/Context;", "context", "Lpw1/e1;", Defaults.ABLY_VERSION_PARAM, "(Lpw1/i2;Landroid/content/Context;)Lpw1/e1;", "", "url", "u", "(Ljava/lang/String;)Z", "croppedUri", "uploadAvatarInitiated", "isUploadSuccess", "buttonState", "customer-profile_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: pw1.t0 */
/* loaded from: classes18.dex */
public final class C61308t0 {

    /* compiled from: AddOrChangeUserProfilePicCropper.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pw1.t0$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<AvatarUploadData>> f243801d;

        /* renamed from: e */
        public final /* synthetic */ Ref.ObjectRef<UniversalProfileNavigationBarFragment> f243802e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f243803f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f243804g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f243805h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f243806i;

        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC53426d3<? extends AbstractC76863d<AvatarUploadData>> interfaceC53426d3, Ref.ObjectRef<UniversalProfileNavigationBarFragment> objectRef, Function0<Unit> function0, Function0<Unit> function02, InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC53449i1<Boolean> interfaceC53449i12) {
            this.f243801d = interfaceC53426d3;
            this.f243802e = objectRef;
            this.f243803f = function0;
            this.f243804g = function02;
            this.f243805h = interfaceC53449i1;
            this.f243806i = interfaceC53449i12;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:20:0x004e  */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void m191407a(androidx.compose.runtime.InterfaceC3048a r9, int r10) {
            /*
                r8 = this;
                r0 = r10 & 3
                r1 = 2
                if (r0 != r1) goto L10
                boolean r0 = r9.mo12229d()
                if (r0 != 0) goto Lc
                goto L10
            Lc:
                r9.mo12256p()
                return
            L10:
                boolean r0 = androidx.compose.runtime.C3049b.m12463J()
                if (r0 == 0) goto L1f
                r0 = -1
                java.lang.String r1 = "com.eg.shareduicomponents.customerprofile.profileUpdate.AddOrChangeUserProfilePicCropper.<anonymous> (AddOrChangeUserProfilePicCropper.kt:76)"
                r2 = -1427819557(0xffffffffaae533db, float:-4.0714554E-13)
                androidx.compose.runtime.C3049b.m12472S(r2, r10, r0, r1)
            L1f:
                n0.d3<uz2.d<pw1.d1>> r10 = r8.f243801d
                java.lang.Object r10 = r10.getValue()
                uz2.d r10 = (uz2.AbstractC76863d) r10
                java.lang.Object r10 = r10.mo240752a()
                pw1.d1 r10 = (kotlin.AvatarUploadData) r10
                if (r10 == 0) goto L56
                boolean r10 = r10.getIsConfirmAvatarUploadSuccessful()
                r0 = 1
                if (r10 != r0) goto L56
                kotlin.jvm.internal.Ref$ObjectRef<ey.a4> r10 = r8.f243802e
                n0.d3<uz2.d<pw1.d1>> r0 = r8.f243801d
                java.lang.Object r0 = r0.getValue()
                uz2.d r0 = (uz2.AbstractC76863d) r0
                java.lang.Object r0 = r0.mo240752a()
                pw1.d1 r0 = (kotlin.AvatarUploadData) r0
                if (r0 == 0) goto L4e
                ey.a4 r0 = r0.getNavigationBar()
                if (r0 != 0) goto L54
            L4e:
                kotlin.jvm.internal.Ref$ObjectRef<ey.a4> r0 = r8.f243802e
                T r0 = r0.f160328d
                ey.a4 r0 = (p222ey.UniversalProfileNavigationBarFragment) r0
            L54:
                r10.f160328d = r0
            L56:
                kotlin.jvm.internal.Ref$ObjectRef<ey.a4> r10 = r8.f243802e
                T r10 = r10.f160328d
                r0 = r10
                ey.a4 r0 = (p222ey.UniversalProfileNavigationBarFragment) r0
                n0.i1<java.lang.Boolean> r10 = r8.f243805h
                boolean r1 = kotlin.C61308t0.m191400p(r10)
                n0.i1<java.lang.Boolean> r10 = r8.f243806i
                boolean r2 = kotlin.C61308t0.m191402r(r10)
                kotlin.jvm.functions.Function0<kotlin.Unit> r3 = r8.f243803f
                kotlin.jvm.functions.Function0<kotlin.Unit> r4 = r8.f243804g
                r6 = 0
                r7 = 0
                r5 = r9
                kotlin.C61227d.m191206d(r0, r1, r2, r3, r4, r5, r6, r7)
                boolean r8 = androidx.compose.runtime.C3049b.m12463J()
                if (r8 == 0) goto L7c
                androidx.compose.runtime.C3049b.m12471R()
            L7c:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.C61308t0.a.m191407a(androidx.compose.runtime.a, int):void");
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m191407a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: AddOrChangeUserProfilePicCropper.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: pw1.t0$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<AvatarUploadData>> f243807d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f243808e;

        /* renamed from: f */
        public final /* synthetic */ Context f243809f;

        /* renamed from: g */
        public final /* synthetic */ C61262k f243810g;

        /* renamed from: h */
        public final /* synthetic */ UniversalProfileImageUploadConfigurationFragment f243811h;

        /* renamed from: i */
        public final /* synthetic */ UniversalProfileAvatarCropComponentFragment f243812i;

        /* renamed from: j */
        public final /* synthetic */ Function1<ImageConfiguration, Unit> f243813j;

        /* renamed from: k */
        public final /* synthetic */ boolean f243814k;

        /* renamed from: l */
        public final /* synthetic */ UniversalProfileChangeAvatarFormFragment f243815l;

        /* renamed from: m */
        public final /* synthetic */ UniversalProfileButtonFragment f243816m;

        /* renamed from: n */
        public final /* synthetic */ Function0<Unit> f243817n;

        /* renamed from: o */
        public final /* synthetic */ UniversalProfileButtonFragment f243818o;

        /* renamed from: p */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f243819p;

        /* renamed from: q */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f243820q;

        /* renamed from: r */
        public final /* synthetic */ InterfaceC53449i1<Uri> f243821r;

        /* JADX WARN: Multi-variable type inference failed */
        public b(InterfaceC53426d3<? extends AbstractC76863d<AvatarUploadData>> interfaceC53426d3, InterfaceC74590v interfaceC74590v, Context context, C61262k c61262k, UniversalProfileImageUploadConfigurationFragment universalProfileImageUploadConfigurationFragment, UniversalProfileAvatarCropComponentFragment universalProfileAvatarCropComponentFragment, Function1<? super ImageConfiguration, Unit> function1, boolean z14, UniversalProfileChangeAvatarFormFragment universalProfileChangeAvatarFormFragment, UniversalProfileButtonFragment universalProfileButtonFragment, Function0<Unit> function0, UniversalProfileButtonFragment universalProfileButtonFragment2, InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC53449i1<Boolean> interfaceC53449i12, InterfaceC53449i1<Uri> interfaceC53449i13) {
            this.f243807d = interfaceC53426d3;
            this.f243808e = interfaceC74590v;
            this.f243809f = context;
            this.f243810g = c61262k;
            this.f243811h = universalProfileImageUploadConfigurationFragment;
            this.f243812i = universalProfileAvatarCropComponentFragment;
            this.f243813j = function1;
            this.f243814k = z14;
            this.f243815l = universalProfileChangeAvatarFormFragment;
            this.f243816m = universalProfileButtonFragment;
            this.f243817n = function0;
            this.f243818o = universalProfileButtonFragment2;
            this.f243819p = interfaceC53449i1;
            this.f243820q = interfaceC53449i12;
            this.f243821r = interfaceC53449i13;
        }

        /* renamed from: C */
        public static final Unit m191408C(C61262k c61262k, Function0 function0, InterfaceC53449i1 interfaceC53449i1) {
            c61262k.m191285d4(EnumC61335y2.f243909d);
            C61308t0.m191393i(interfaceC53449i1, false);
            function0.invoke();
            return Unit.f159932a;
        }

        /* renamed from: r */
        public static final Unit m191415r(InterfaceC53426d3 interfaceC53426d3, Context context, InterfaceC74590v interfaceC74590v) {
            UniversalProfileButtonFragment confirmButton;
            UniversalProfileButtonFragment.Action action;
            List<UniversalProfileButtonFragment.Analytic> listM77168a;
            AvatarUploadData avatarUploadData = (AvatarUploadData) ((AbstractC76863d) interfaceC53426d3.getValue()).mo240752a();
            if (avatarUploadData != null && (confirmButton = avatarUploadData.getConfirmButton()) != null && (action = confirmButton.getAction()) != null && (listM77168a = action.m77168a()) != null) {
                Iterator<T> it = listM77168a.iterator();
                while (it.hasNext()) {
                    C88643b.m278529e(((UniversalProfileButtonFragment.Analytic) it.next()).getUniversalProfileInteractionAnalyticEvent(), interfaceC74590v);
                }
            }
            Intrinsics.m123813h(context, "null cannot be cast to non-null type android.app.Activity");
            ((Activity) context).finish();
            return Unit.f159932a;
        }

        /* renamed from: v */
        public static final Unit m191416v(final C61262k c61262k, Context context, UniversalProfileImageUploadConfigurationFragment universalProfileImageUploadConfigurationFragment, UniversalProfileAvatarCropComponentFragment universalProfileAvatarCropComponentFragment, Function1 function1, boolean z14, UniversalProfileChangeAvatarFormFragment universalProfileChangeAvatarFormFragment, InterfaceC74590v interfaceC74590v, final InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, final InterfaceC53449i1 interfaceC53449i13) throws NoSuchAlgorithmException {
            C61308t0.m191389e(interfaceC53449i1, false);
            C61308t0.m191391g(interfaceC53449i12, c61262k.m191261E3(context));
            c61262k.m191277V3(new AvatarValidationState(null, false, null, null, 15, null));
            c61262k.m191271O3(universalProfileImageUploadConfigurationFragment, context, c61262k, universalProfileAvatarCropComponentFragment, function1, C61308t0.m191387c(interfaceC53449i12), new Function1() { // from class: pw1.x0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C61308t0.b.m191417w(c61262k, (AvatarValidationState) obj);
                }
            }, new Function1() { // from class: pw1.y0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C61308t0.b.m191418x(interfaceC53449i13, ((Boolean) obj).booleanValue());
                }
            }, new Function1() { // from class: pw1.z0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C61308t0.b.m191419y(interfaceC53449i1, ((Boolean) obj).booleanValue());
                }
            }, Boolean.valueOf(z14));
            c61262k.m191282a4(universalProfileChangeAvatarFormFragment, interfaceC74590v);
            return Unit.f159932a;
        }

        /* renamed from: w */
        public static final Unit m191417w(C61262k c61262k, AvatarValidationState error) {
            Intrinsics.checkNotNullParameter(error, "error");
            c61262k.m191277V3(error);
            return Unit.f159932a;
        }

        /* renamed from: x */
        public static final Unit m191418x(InterfaceC53449i1 interfaceC53449i1, boolean z14) {
            C61308t0.m191393i(interfaceC53449i1, z14);
            return Unit.f159932a;
        }

        /* renamed from: y */
        public static final Unit m191419y(InterfaceC53449i1 interfaceC53449i1, boolean z14) {
            C61308t0.m191389e(interfaceC53449i1, z14);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m191420n(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        /* JADX WARN: Removed duplicated region for block: B:33:0x0144  */
        /* renamed from: n */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void m191420n(androidx.compose.runtime.InterfaceC3048a r20, int r21) {
            /*
                Method dump skipped, instructions count: 359
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.C61308t0.b.m191420n(androidx.compose.runtime.a, int):void");
        }
    }

    /* compiled from: AddOrChangeUserProfilePicCropper.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: pw1.t0$c */
    public static final class c implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ UniversalProfileChangeAvatarFormFragment f243822d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f243823e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<AvatarUploadData>> f243824f;

        /* renamed from: g */
        public final /* synthetic */ AvatarValidationState f243825g;

        /* renamed from: h */
        public final /* synthetic */ Uri f243826h;

        /* renamed from: i */
        public final /* synthetic */ UniversalProfileAvatarCropComponentFragment f243827i;

        /* renamed from: j */
        public final /* synthetic */ C61262k f243828j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f243829k;

        /* renamed from: l */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f243830l;

        /* renamed from: m */
        public final /* synthetic */ InterfaceC53449i1<Uri> f243831m;

        /* renamed from: n */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f243832n;

        /* compiled from: AddOrChangeUserProfilePicCropper.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.customerprofile.profileUpdate.AddOrChangeUserProfilePicCropperKt$AddOrChangeUserProfilePicCropper$3$1$1", m123675f = "AddOrChangeUserProfilePicCropper.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: pw1.t0$c$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f243833d;

            /* renamed from: e */
            public final /* synthetic */ UniversalProfileChangeAvatarFormFragment f243834e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC74590v f243835f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(UniversalProfileChangeAvatarFormFragment universalProfileChangeAvatarFormFragment, InterfaceC74590v interfaceC74590v, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f243834e = universalProfileChangeAvatarFormFragment;
                this.f243835f = interfaceC74590v;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f243834e, this.f243835f, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.f243833d != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                UniversalProfileAvatarCropComponentFragment.Analytic analytic = (UniversalProfileAvatarCropComponentFragment.Analytic) CollectionsKt.firstOrNull(this.f243834e.getCropSection().getUniversalProfileAvatarCropComponentFragment().m77104a());
                if (analytic != null) {
                    C88643b.m278528d(analytic.getUniversalProfileImpressionAnalyticEvent(), this.f243835f);
                }
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public c(UniversalProfileChangeAvatarFormFragment universalProfileChangeAvatarFormFragment, InterfaceC74590v interfaceC74590v, InterfaceC53426d3<? extends AbstractC76863d<AvatarUploadData>> interfaceC53426d3, AvatarValidationState avatarValidationState, Uri uri, UniversalProfileAvatarCropComponentFragment universalProfileAvatarCropComponentFragment, C61262k c61262k, InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC53449i1<Boolean> interfaceC53449i12, InterfaceC53449i1<Uri> interfaceC53449i13, InterfaceC53449i1<Boolean> interfaceC53449i14) {
            this.f243822d = universalProfileChangeAvatarFormFragment;
            this.f243823e = interfaceC74590v;
            this.f243824f = interfaceC53426d3;
            this.f243825g = avatarValidationState;
            this.f243826h = uri;
            this.f243827i = universalProfileAvatarCropComponentFragment;
            this.f243828j = c61262k;
            this.f243829k = interfaceC53449i1;
            this.f243830l = interfaceC53449i12;
            this.f243831m = interfaceC53449i13;
            this.f243832n = interfaceC53449i14;
        }

        /* renamed from: a */
        public final void m191421a(InterfaceC2006f1 innerPadding, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            Uri uri;
            UniversalProfileAvatarCropComponentFragment universalProfileAvatarCropComponentFragment;
            C61262k c61262k;
            float fM134762p;
            List<UniversalProfileAvatarUploadConfirmationComponentFragment.Analytic> listM191210a;
            Intrinsics.checkNotNullParameter(innerPadding, "innerPadding");
            if ((i14 & 6) == 0) {
                i15 = i14 | (interfaceC3048a.mo12268t(innerPadding) ? 4 : 2);
            } else {
                i15 = i14;
            }
            if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-719482622, i15, -1, "com.eg.shareduicomponents.customerprofile.profileUpdate.AddOrChangeUserProfilePicCropper.<anonymous> (AddOrChangeUserProfilePicCropper.kt:137)");
            }
            UniversalProfileChangeAvatarFormFragment universalProfileChangeAvatarFormFragment = this.f243822d;
            interfaceC3048a.mo12271u(-1081656067);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f243822d) | interfaceC3048a.mo12203Q(this.f243823e);
            UniversalProfileChangeAvatarFormFragment universalProfileChangeAvatarFormFragment2 = this.f243822d;
            InterfaceC74590v interfaceC74590v = this.f243823e;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new a(universalProfileChangeAvatarFormFragment2, interfaceC74590v, null);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C90423g0.m167427g(universalProfileChangeAvatarFormFragment, (Function2) objMo12199O, interfaceC3048a, 0);
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7347j(C2043r1.m7571f(companion, 0.0f, 1, null), innerPadding), "add_or_change_user_profile_column_test_tag");
            InterfaceC3070c.b bVarM12804g = InterfaceC3070c.INSTANCE.m12804g();
            C2008g.f fVarM7425f = C2008g.f10113a.m7425f();
            InterfaceC53426d3<AbstractC76863d<AvatarUploadData>> interfaceC53426d3 = this.f243824f;
            AvatarValidationState avatarValidationState = this.f243825g;
            UniversalProfileChangeAvatarFormFragment universalProfileChangeAvatarFormFragment3 = this.f243822d;
            Uri uri2 = this.f243826h;
            UniversalProfileAvatarCropComponentFragment universalProfileAvatarCropComponentFragment2 = this.f243827i;
            C61262k c61262k2 = this.f243828j;
            InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f243829k;
            InterfaceC53449i1<Boolean> interfaceC53449i12 = this.f243830l;
            InterfaceC53449i1<Uri> interfaceC53449i13 = this.f243831m;
            InterfaceC74590v interfaceC74590v2 = this.f243823e;
            InterfaceC53449i1<Boolean> interfaceC53449i14 = this.f243832n;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7425f, bVarM12804g, interfaceC3048a, 54);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM15206a);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            AvatarUploadData avatarUploadDataMo240752a = interfaceC53426d3.getValue().mo240752a();
            if (avatarUploadDataMo240752a == null || !avatarUploadDataMo240752a.getIsConfirmAvatarUploadSuccessful()) {
                interfaceC3048a.mo12271u(-1496414263);
                interfaceC3048a.mo12271u(921559811);
                if (avatarValidationState.getIsShowErrorBanner()) {
                    UniversalProfileAvatarCropComponentFragment.Analytic1 analytic1 = (UniversalProfileAvatarCropComponentFragment.Analytic1) CollectionsKt.firstOrNull(universalProfileChangeAvatarFormFragment3.getCropSection().getUniversalProfileAvatarCropComponentFragment().getUploadFailureError().m77141a());
                    if (analytic1 != null) {
                        C88643b.m278528d(analytic1.getUniversalProfileImpressionAnalyticEvent(), interfaceC74590v2);
                    }
                    C61250h2.m191235o(avatarValidationState.getErrorMessage(), avatarValidationState.getErrorIconToken(), interfaceC3048a, 0);
                    C61308t0.m191393i(interfaceC53449i14, false);
                    C61308t0.m191389e(interfaceC53449i1, true);
                    universalProfileAvatarCropComponentFragment = universalProfileAvatarCropComponentFragment2;
                    c61262k = c61262k2;
                    uri = uri2;
                    C2049t1.m7612a(C1998d1.m7352o(companion, 0.0f, C18518c.f60317a.m48112A5(interfaceC3048a, C18518c.f60318b), 0.0f, 0.0f, 13, null), interfaceC3048a, 0);
                } else {
                    uri = uri2;
                    universalProfileAvatarCropComponentFragment = universalProfileAvatarCropComponentFragment2;
                    c61262k = c61262k2;
                }
                interfaceC3048a.mo12262r();
                if (avatarValidationState.getIsShowErrorBanner()) {
                    interfaceC3048a.mo12271u(921590963);
                    fM134762p = C18518c.f60317a.m48144E5(interfaceC3048a, C18518c.f60318b);
                } else {
                    interfaceC3048a.mo12271u(921591478);
                    C18518c c18518c = C18518c.f60317a;
                    int i16 = C18518c.f60318b;
                    fM134762p = C42759h.m134762p(c18518c.m48509y5(interfaceC3048a, i16) + c18518c.m48144E5(interfaceC3048a, i16));
                }
                interfaceC3048a.mo12262r();
                float f14 = fM134762p;
                C18518c c18518c2 = C18518c.f60317a;
                int i17 = C18518c.f60318b;
                C61300r2.m191370o(C3519q2.m15206a(C1998d1.m7352o(companion, 0.0f, f14, 0.0f, C42759h.m134762p(c18518c2.m48509y5(interfaceC3048a, i17) + c18518c2.m48517z5(interfaceC3048a, i17)), 5, null), "add_or_change_user_profile_imagecropperview_test_tag"), uri, universalProfileAvatarCropComponentFragment, c61262k, interfaceC3048a, 0, 0);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(-1496947711);
                C61308t0.m191389e(interfaceC53449i1, true);
                C61308t0.m191395k(interfaceC53449i12, true);
                AvatarUploadData avatarUploadDataMo240752a2 = interfaceC53426d3.getValue().mo240752a();
                if (avatarUploadDataMo240752a2 != null) {
                    C61330x2.m191515b(C61308t0.m191387c(interfaceC53449i13), avatarUploadDataMo240752a2, interfaceC3048a, 0);
                }
                AvatarUploadData avatarUploadDataMo240752a3 = interfaceC53426d3.getValue().mo240752a();
                if (avatarUploadDataMo240752a3 != null && (listM191210a = avatarUploadDataMo240752a3.m191210a()) != null) {
                    Iterator<T> it = listM191210a.iterator();
                    while (it.hasNext()) {
                        C88643b.m278525a(((UniversalProfileAvatarUploadConfirmationComponentFragment.Analytic) it.next()).getUniversalProfileAnalyticEvent(), interfaceC74590v2);
                    }
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048a.mo12262r();
            }
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m191421a(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Type inference failed for: r8v1, types: [T, ey.a4] */
    /* renamed from: b */
    public static final void m191386b(@NotNull final Uri uri, @NotNull final UniversalProfileChangeAvatarFormFragment profileAvatarFormData, @NotNull final C61262k viewModel, @NotNull final Function1<? super ImageConfiguration, Unit> onSave, @NotNull final Function0<Unit> onChooseNewPhoto, @NotNull final Function0<Unit> onBack, @NotNull final Function0<Unit> onCancel, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC53449i1 interfaceC53449i1;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(profileAvatarFormData, "profileAvatarFormData");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(onSave, "onSave");
        Intrinsics.checkNotNullParameter(onChooseNewPhoto, "onChooseNewPhoto");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Intrinsics.checkNotNullParameter(onCancel, "onCancel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1607684608);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(uri) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(profileAvatarFormData) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(viewModel) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onSave) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onChooseNewPhoto) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onBack) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onCancel) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((599187 & i15) == 599186 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1607684608, i15, -1, "com.eg.shareduicomponents.customerprofile.profileUpdate.AddOrChangeUserProfilePicCropper (AddOrChangeUserProfilePicCropper.kt:43)");
            }
            AbstractC74583o abstractC74583o = (AbstractC74583o) interfaceC3048aMo12172C.mo12231e(C66903q.m209714M());
            interfaceC3048aMo12172C.mo12271u(277072407);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Uri.EMPTY, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            InterfaceC53426d3 interfaceC53426d3M242495c = C77246a.m242495c(viewModel.m191265I3(), null, null, null, interfaceC3048aMo12172C, 0, 7);
            UniversalProfileAvatarCropComponentFragment universalProfileAvatarCropComponentFragment = profileAvatarFormData.getCropSection().getUniversalProfileAvatarCropComponentFragment();
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.f160328d = profileAvatarFormData.getNavigationBar().getUniversalProfileNavigationBarFragment();
            UniversalProfileButtonFragment universalProfileButtonFragment = universalProfileAvatarCropComponentFragment.getChoosePhotoButton().getUniversalProfileButtonFragment();
            UniversalProfileButtonFragment universalProfileButtonFragment2 = universalProfileAvatarCropComponentFragment.getSaveButton().getUniversalProfileButtonFragment();
            UniversalProfileImageUploadConfigurationFragment universalProfileImageUploadConfigurationFragment = universalProfileAvatarCropComponentFragment.getImageUploadConfiguration().getUniversalProfileImageUploadConfigurationFragment();
            AvatarValidationState avatarValidationState = (AvatarValidationState) C77246a.m242495c(viewModel.m191260D3(), null, null, null, interfaceC3048aMo12172C, 0, 7).getValue();
            interfaceC3048aMo12172C.mo12271u(277099726);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                InterfaceC53449i1 interfaceC53449i1M167685f = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(interfaceC53449i1M167685f);
                objMo12199O2 = interfaceC53449i1M167685f;
            }
            InterfaceC53449i1 interfaceC53449i13 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(277101710);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                interfaceC53449i1 = interfaceC53449i13;
                objMo12199O3 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            } else {
                interfaceC53449i1 = interfaceC53449i13;
            }
            InterfaceC53449i1 interfaceC53449i14 = (InterfaceC53449i1) objMo12199O3;
            interfaceC3048aMo12172C.mo12262r();
            Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            InterfaceC53426d3 interfaceC53426d3M242495c2 = C77246a.m242495c(viewModel.m191262F3(), null, null, null, interfaceC3048aMo12172C, 0, 7);
            InterfaceC53426d3 interfaceC53426d3M242495c3 = C77246a.m242495c(viewModel.m191263G3(), null, null, null, interfaceC3048aMo12172C, 0, 7);
            interfaceC3048aMo12172C.mo12271u(277113325);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = C53513x2.m167685f(Boolean.TRUE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            InterfaceC53449i1 interfaceC53449i15 = (InterfaceC53449i1) objMo12199O4;
            interfaceC3048aMo12172C.mo12262r();
            boolean zM232961e = C73860g1.m232961e(abstractC74583o);
            m191404t(zM232961e, (EnumC61335y2) interfaceC53426d3M242495c.getValue(), (UniversalProfileGenerateAvatarUploadUrlResponseFragment.UploadFailureError) interfaceC53426d3M242495c3.getValue(), universalProfileAvatarCropComponentFragment, viewModel);
            C2821u2.m11207a(C3519q2.m15206a(Modifier.INSTANCE, "add_or_change_user_profile_scaffold_test_tag"), null, C76975c.m241308e(-1427819557, true, new a(interfaceC53426d3M242495c2, objectRef, onBack, onCancel, interfaceC53449i1, interfaceC53449i14), interfaceC3048aMo12172C, 54), C76975c.m241308e(-1770703366, true, new b(interfaceC53426d3M242495c2, tracking, context, viewModel, universalProfileImageUploadConfigurationFragment, universalProfileAvatarCropComponentFragment, onSave, zM232961e, profileAvatarFormData, universalProfileButtonFragment2, onChooseNewPhoto, universalProfileButtonFragment, interfaceC53449i1, interfaceC53449i15, interfaceC53449i12), interfaceC3048aMo12172C, 54), null, null, 0, false, null, false, null, 0.0f, 0L, 0L, 0L, 0L, 0L, C76975c.m241308e(-719482622, true, new c(profileAvatarFormData, tracking, interfaceC53426d3M242495c2, avatarValidationState, uri, universalProfileAvatarCropComponentFragment, viewModel, interfaceC53449i15, interfaceC53449i14, interfaceC53449i12, interfaceC53449i1), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 3462, 12582912, 131058);
            interfaceC3048a2 = interfaceC3048aMo12172C;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: pw1.s0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C61308t0.m191390f(uri, profileAvatarFormData, viewModel, onSave, onChooseNewPhoto, onBack, onCancel, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Uri m191387c(InterfaceC53449i1<Uri> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: d */
    public static final boolean m191388d(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: e */
    public static final void m191389e(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: f */
    public static final Unit m191390f(Uri uri, UniversalProfileChangeAvatarFormFragment universalProfileChangeAvatarFormFragment, C61262k c61262k, Function1 function1, Function0 function0, Function0 function02, Function0 function03, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m191386b(uri, universalProfileChangeAvatarFormFragment, c61262k, function1, function0, function02, function03, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final void m191391g(InterfaceC53449i1<Uri> interfaceC53449i1, Uri uri) {
        interfaceC53449i1.setValue(uri);
    }

    /* renamed from: h */
    public static final boolean m191392h(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: i */
    public static final void m191393i(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: j */
    public static final boolean m191394j(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: k */
    public static final void m191395k(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: t */
    public static final void m191404t(boolean z14, EnumC61335y2 enumC61335y2, UniversalProfileGenerateAvatarUploadUrlResponseFragment.UploadFailureError uploadFailureError, UniversalProfileAvatarCropComponentFragment universalProfileAvatarCropComponentFragment, C61262k c61262k) {
        String message;
        String token;
        UIBannerFragment.Icon icon;
        Icon icon2;
        UniversalProfileAvatarUploadErrorSummaryFragment universalProfileAvatarUploadErrorSummaryFragment;
        UniversalProfileAvatarUploadErrorSummaryFragment.ErrorSummary errorSummary;
        UniversalProfileErrorSummaryFragment universalProfileErrorSummaryFragment;
        UniversalProfileErrorSummaryFragment.Summary summary;
        if (enumC61335y2 == EnumC61335y2.f243911f) {
            UIBannerFragment uIBannerFragment = z14 ? (uploadFailureError == null || (universalProfileAvatarUploadErrorSummaryFragment = uploadFailureError.getUniversalProfileAvatarUploadErrorSummaryFragment()) == null || (errorSummary = universalProfileAvatarUploadErrorSummaryFragment.getErrorSummary()) == null || (universalProfileErrorSummaryFragment = errorSummary.getUniversalProfileErrorSummaryFragment()) == null || (summary = universalProfileErrorSummaryFragment.getSummary()) == null) ? null : summary.getUIBannerFragment() : universalProfileAvatarCropComponentFragment.getUploadFailureError().getErrorSummary().getUniversalProfileErrorSummaryFragment().getSummary().getUIBannerFragment();
            if (uIBannerFragment == null || (message = uIBannerFragment.getMessage()) == null) {
                message = "Sorry, something went wrong on our end. Please try again.";
            }
            String str = message;
            if (uIBannerFragment == null || (icon = uIBannerFragment.getIcon()) == null || (icon2 = icon.getIcon()) == null || (token = icon2.getToken()) == null) {
                token = "icon__warning";
            }
            c61262k.m191277V3(new AvatarValidationState(str, true, token, null, 8, null));
        }
    }

    /* renamed from: u */
    public static final boolean m191405u(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        try {
            new URL(url);
            return true;
        } catch (MalformedURLException unused) {
            return false;
        }
    }

    @NotNull
    /* renamed from: v */
    public static final AvatarValidationState m191406v(@NotNull ImageConfiguration config, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(context, "context");
        String uploadUrl = config.getUploadUrl();
        if (uploadUrl.length() == 0) {
            String string = context.getString(C9139R.string.upload_Url_not_found_error_message);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return new AvatarValidationState(string, true, null, null, 12, null);
        }
        if (m191405u(uploadUrl)) {
            return new AvatarValidationState(null, false, null, null, 15, null);
        }
        String string2 = context.getString(C9139R.string.invalid_upload_url_error_message);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        return new AvatarValidationState(string2, true, null, null, 12, null);
    }
}

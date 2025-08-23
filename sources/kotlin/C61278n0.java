package kotlin;

import android.net.Uri;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.material.C2821u2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.tokens.C18518c;
import du3.C23268a;
import java.util.List;
import kotlin.BottomSheetDialogData;
import kotlin.C20475j;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C61278n0;
import kotlin.C88643b;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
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
import kotlin.jvm.internal.SourceDebugExtension;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p222ey.EGDSAvatarFragment;
import p222ey.UniversalProfileAvatarChangeComponentFragment;
import p222ey.UniversalProfileAvatarCropComponentFragment;
import p222ey.UniversalProfileButtonFragment;
import p222ey.UniversalProfileChangeAvatarFormFragment;
import p222ey.UniversalProfileChoosePhotoSheetFragment;
import p222ey.UniversalProfileCloseActionFragment;
import p222ey.UniversalProfileNavigationBarFragment;
import p396l2.C42759h;
import p658v0.C76975c;
import p662v4.C77246a;
import rz2.C66903q;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uz2.AbstractC76863d;
import xv3.InterfaceC84103o0;

/* compiled from: AddOrChangeUserProfile.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001at\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00030\u00062!\u0010\r\u001a\u001d\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\u00030\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001d\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u001d\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0018\u0010\u0017\u001aV\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00030\u00062!\u0010\r\u001a\u001d\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\u00030\u0006H\u0001¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006 ²\u0006\f\u0010\u001f\u001a\u00020\u00008\nX\u008a\u0084\u0002"}, m122960d2 = {"", "isLoading", "Lkotlin/Function0;", "", "onBack", "onCancel", "Lkotlin/Function1;", "Lpw1/x1;", "onPermissionDenied", "Landroid/net/Uri;", "Lkotlin/ParameterName;", "name", "uri", "onUriReceived", "Lpw1/k;", "viewModel", "b", "(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lpw1/k;Landroidx/compose/runtime/a;II)V", "Ley/a4;", "navigationBar", "Ltz2/v;", "localTracker", PhoneLaunchActivity.TAG, "(Ley/a4;Ltz2/v;)V", "e", "Lcq1/j;", "bottomSheetDialogHelper", "Ley/w1;", "choosePhotoSheet", "g", "(Lcq1/j;Ley/w1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "isBottomSheetVisible", "customer-profile_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: pw1.n0 */
/* loaded from: classes18.dex */
public final class C61278n0 {

    /* compiled from: AddOrChangeUserProfile.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.customerprofile.profileUpdate.AddOrChangeUserProfileKt$AddOrChangeUserProfile$1$1", m123675f = "AddOrChangeUserProfile.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: pw1.n0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f243663d;

        /* renamed from: e */
        public final /* synthetic */ UniversalProfileChoosePhotoSheetFragment f243664e;

        /* renamed from: f */
        public final /* synthetic */ C20475j f243665f;

        /* renamed from: g */
        public final /* synthetic */ Function1<EnumC61329x1, Unit> f243666g;

        /* renamed from: h */
        public final /* synthetic */ Function1<Uri, Unit> f243667h;

        /* renamed from: i */
        public final /* synthetic */ C61262k f243668i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(UniversalProfileChoosePhotoSheetFragment universalProfileChoosePhotoSheetFragment, C20475j c20475j, Function1<? super EnumC61329x1, Unit> function1, Function1<? super Uri, Unit> function12, C61262k c61262k, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f243664e = universalProfileChoosePhotoSheetFragment;
            this.f243665f = c20475j;
            this.f243666g = function1;
            this.f243667h = function12;
            this.f243668i = c61262k;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f243664e, this.f243665f, this.f243666g, this.f243667h, this.f243668i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f243663d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            UniversalProfileChoosePhotoSheetFragment universalProfileChoosePhotoSheetFragment = this.f243664e;
            if (universalProfileChoosePhotoSheetFragment != null) {
                C61278n0.m191331g(this.f243665f, universalProfileChoosePhotoSheetFragment, this.f243666g, this.f243667h);
            }
            this.f243668i.m191273R3();
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: AddOrChangeUserProfile.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: pw1.n0$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ UniversalProfileNavigationBarFragment f243669d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f243670e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f243671f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f243672g;

        public b(UniversalProfileNavigationBarFragment universalProfileNavigationBarFragment, InterfaceC74590v interfaceC74590v, Function0<Unit> function0, Function0<Unit> function02) {
            this.f243669d = universalProfileNavigationBarFragment;
            this.f243670e = interfaceC74590v;
            this.f243671f = function0;
            this.f243672g = function02;
        }

        /* renamed from: i */
        public static final Unit m191334i(UniversalProfileNavigationBarFragment universalProfileNavigationBarFragment, InterfaceC74590v interfaceC74590v, Function0 function0) {
            C61278n0.m191329e(universalProfileNavigationBarFragment, interfaceC74590v);
            function0.invoke();
            return Unit.f159932a;
        }

        /* renamed from: k */
        public static final Unit m191335k(UniversalProfileNavigationBarFragment universalProfileNavigationBarFragment, InterfaceC74590v interfaceC74590v, Function0 function0) {
            C61278n0.m191330f(universalProfileNavigationBarFragment, interfaceC74590v);
            function0.invoke();
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m191336h(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1962128181, i14, -1, "com.eg.shareduicomponents.customerprofile.profileUpdate.AddOrChangeUserProfile.<anonymous> (AddOrChangeUserProfile.kt:66)");
            }
            UniversalProfileNavigationBarFragment universalProfileNavigationBarFragment = this.f243669d;
            if (universalProfileNavigationBarFragment != null) {
                interfaceC3048a.mo12271u(-1443847434);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f243669d) | interfaceC3048a.mo12203Q(this.f243670e) | interfaceC3048a.mo12268t(this.f243671f);
                final UniversalProfileNavigationBarFragment universalProfileNavigationBarFragment2 = this.f243669d;
                final InterfaceC74590v interfaceC74590v = this.f243670e;
                final Function0<Unit> function0 = this.f243671f;
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: pw1.o0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C61278n0.b.m191334i(universalProfileNavigationBarFragment2, interfaceC74590v, function0);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                Function0 function02 = (Function0) objMo12199O;
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12271u(-1443841830);
                boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this.f243669d) | interfaceC3048a.mo12203Q(this.f243670e) | interfaceC3048a.mo12268t(this.f243672g);
                final UniversalProfileNavigationBarFragment universalProfileNavigationBarFragment3 = this.f243669d;
                final InterfaceC74590v interfaceC74590v2 = this.f243670e;
                final Function0<Unit> function03 = this.f243672g;
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: pw1.p0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C61278n0.b.m191335k(universalProfileNavigationBarFragment3, interfaceC74590v2, function03);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                interfaceC3048a.mo12262r();
                C61227d.m191206d(universalProfileNavigationBarFragment, false, false, function02, (Function0) objMo12199O2, interfaceC3048a, 0, 6);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m191336h(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: AddOrChangeUserProfile.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: pw1.n0$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f243673d;

        /* renamed from: e */
        public final /* synthetic */ UniversalProfileAvatarChangeComponentFragment f243674e;

        /* renamed from: f */
        public final /* synthetic */ UniversalProfileChoosePhotoSheetFragment f243675f;

        /* renamed from: g */
        public final /* synthetic */ C20475j f243676g;

        /* renamed from: h */
        public final /* synthetic */ Function1<EnumC61329x1, Unit> f243677h;

        /* renamed from: i */
        public final /* synthetic */ Function1<Uri, Unit> f243678i;

        /* JADX WARN: Multi-variable type inference failed */
        public c(boolean z14, UniversalProfileAvatarChangeComponentFragment universalProfileAvatarChangeComponentFragment, UniversalProfileChoosePhotoSheetFragment universalProfileChoosePhotoSheetFragment, C20475j c20475j, Function1<? super EnumC61329x1, Unit> function1, Function1<? super Uri, Unit> function12) {
            this.f243673d = z14;
            this.f243674e = universalProfileAvatarChangeComponentFragment;
            this.f243675f = universalProfileChoosePhotoSheetFragment;
            this.f243676g = c20475j;
            this.f243677h = function1;
            this.f243678i = function12;
        }

        /* renamed from: h */
        public static final Unit m191338h(UniversalProfileChoosePhotoSheetFragment universalProfileChoosePhotoSheetFragment, C20475j c20475j, Function1 function1, Function1 function12) {
            if (universalProfileChoosePhotoSheetFragment != null) {
                C61278n0.m191331g(c20475j, universalProfileChoosePhotoSheetFragment, function1, function12);
            }
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m191339g(InterfaceC3048a interfaceC3048a, int i14) {
            UniversalProfileAvatarChangeComponentFragment universalProfileAvatarChangeComponentFragment;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1066768330, i14, -1, "com.eg.shareduicomponents.customerprofile.profileUpdate.AddOrChangeUserProfile.<anonymous> (AddOrChangeUserProfile.kt:82)");
            }
            if (!this.f243673d && (universalProfileAvatarChangeComponentFragment = this.f243674e) != null) {
                interfaceC3048a.mo12271u(-1443830274);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f243675f) | interfaceC3048a.mo12203Q(this.f243676g) | interfaceC3048a.mo12268t(this.f243677h) | interfaceC3048a.mo12268t(this.f243678i);
                final UniversalProfileChoosePhotoSheetFragment universalProfileChoosePhotoSheetFragment = this.f243675f;
                final C20475j c20475j = this.f243676g;
                final Function1<EnumC61329x1, Unit> function1 = this.f243677h;
                final Function1<Uri, Unit> function12 = this.f243678i;
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: pw1.q0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C61278n0.c.m191338h(universalProfileChoosePhotoSheetFragment, c20475j, function1, function12);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C90433l0.m191295D(universalProfileAvatarChangeComponentFragment, (Function0) objMo12199O, interfaceC3048a, 0, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m191339g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: AddOrChangeUserProfile.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: pw1.n0$d */
    public static final class d implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ UniversalProfileAvatarChangeComponentFragment f243679d;

        /* renamed from: e */
        public final /* synthetic */ AvatarValidationState f243680e;

        /* renamed from: f */
        public final /* synthetic */ UniversalProfileChangeAvatarFormFragment f243681f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC74590v f243682g;

        /* renamed from: h */
        public final /* synthetic */ C61262k f243683h;

        /* compiled from: AddOrChangeUserProfile.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.customerprofile.profileUpdate.AddOrChangeUserProfileKt$AddOrChangeUserProfile$4$1$2$1", m123675f = "AddOrChangeUserProfile.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: pw1.n0$d$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f243684d;

            /* renamed from: e */
            public final /* synthetic */ UniversalProfileAvatarChangeComponentFragment f243685e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC74590v f243686f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(UniversalProfileAvatarChangeComponentFragment universalProfileAvatarChangeComponentFragment, InterfaceC74590v interfaceC74590v, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f243685e = universalProfileAvatarChangeComponentFragment;
                this.f243686f = interfaceC74590v;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f243685e, this.f243686f, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.f243684d != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                UniversalProfileAvatarChangeComponentFragment.Analytic analytic = (UniversalProfileAvatarChangeComponentFragment.Analytic) CollectionsKt.firstOrNull(this.f243685e.m77252b());
                if (analytic != null) {
                    C88643b.m278528d(analytic.getUniversalProfileImpressionAnalyticEvent(), this.f243686f);
                }
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        public d(UniversalProfileAvatarChangeComponentFragment universalProfileAvatarChangeComponentFragment, AvatarValidationState avatarValidationState, UniversalProfileChangeAvatarFormFragment universalProfileChangeAvatarFormFragment, InterfaceC74590v interfaceC74590v, C61262k c61262k) {
            this.f243679d = universalProfileAvatarChangeComponentFragment;
            this.f243680e = avatarValidationState;
            this.f243681f = universalProfileChangeAvatarFormFragment;
            this.f243682g = interfaceC74590v;
            this.f243683h = c61262k;
        }

        /* renamed from: a */
        public final void m191340a(InterfaceC2006f1 innerPadding, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            UniversalProfileChangeAvatarFormFragment.CropSection cropSection;
            UniversalProfileAvatarCropComponentFragment universalProfileAvatarCropComponentFragment;
            UniversalProfileAvatarCropComponentFragment.UploadFailureError uploadFailureError;
            List<UniversalProfileAvatarCropComponentFragment.Analytic1> listM77141a;
            UniversalProfileAvatarCropComponentFragment.Analytic1 analytic1;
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
                C3049b.m12472S(-1508191186, i15, -1, "com.eg.shareduicomponents.customerprofile.profileUpdate.AddOrChangeUserProfile.<anonymous> (AddOrChangeUserProfile.kt:98)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7347j = C1998d1.m7347j(companion, innerPadding);
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3070c.b bVarM12804g = companion2.m12804g();
            UniversalProfileAvatarChangeComponentFragment universalProfileAvatarChangeComponentFragment = this.f243679d;
            AvatarValidationState avatarValidationState = this.f243680e;
            UniversalProfileChangeAvatarFormFragment universalProfileChangeAvatarFormFragment = this.f243681f;
            InterfaceC74590v interfaceC74590v = this.f243682g;
            C61262k c61262k = this.f243683h;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), bVarM12804g, interfaceC3048a, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7347j);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7574i = C2043r1.m7574i(companion, C42759h.m134762p(C42759h.m134762p(c18518c.m48509y5(interfaceC3048a, i16) + c18518c.m48509y5(interfaceC3048a, i16)) + c18518c.m48509y5(interfaceC3048a, i16)));
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, modifierM7574i);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a2);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2024l c2024l = C2024l.f10204a;
            interfaceC3048a.mo12271u(-176622982);
            if (avatarValidationState.getIsShowErrorBanner()) {
                if (universalProfileChangeAvatarFormFragment != null && (cropSection = universalProfileChangeAvatarFormFragment.getCropSection()) != null && (universalProfileAvatarCropComponentFragment = cropSection.getUniversalProfileAvatarCropComponentFragment()) != null && (uploadFailureError = universalProfileAvatarCropComponentFragment.getUploadFailureError()) != null && (listM77141a = uploadFailureError.m77141a()) != null && (analytic1 = (UniversalProfileAvatarCropComponentFragment.Analytic1) CollectionsKt.firstOrNull(listM77141a)) != null) {
                    C88643b.m278528d(analytic1.getUniversalProfileImpressionAnalyticEvent(), interfaceC74590v);
                }
                C61250h2.m191235o(avatarValidationState.getErrorMessage(), avatarValidationState.getErrorIconToken(), interfaceC3048a, 0);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12271u(-1728090580);
            if (universalProfileAvatarChangeComponentFragment != null) {
                InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048a.mo12231e(C66903q.m209722U())).getTracking();
                interfaceC3048a.mo12271u(-1728086518);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(universalProfileAvatarChangeComponentFragment) | interfaceC3048a.mo12203Q(tracking);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new a(universalProfileAvatarChangeComponentFragment, tracking, null);
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C90423g0.m167427g(universalProfileAvatarChangeComponentFragment, (Function2) objMo12199O, interfaceC3048a, 0);
                EGDSAvatarFragment.Image image = universalProfileAvatarChangeComponentFragment.getAvatar().getUniversalProfileAvatarFragment().getEgdsAvatar().getEGDSAvatarFragment().getImage();
                if (image != null) {
                    image.getImage();
                }
                c61262k.m191280Y3(EnumC61336y3.f243915e);
                C61219b1.m191199b(C1998d1.m7352o(companion, c18518c.m48477u5(interfaceC3048a, i16), 0.0f, c18518c.m48477u5(interfaceC3048a, i16), 0.0f, 10, null), universalProfileAvatarChangeComponentFragment, interfaceC3048a, 0, 0);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m191340a(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: AddOrChangeUserProfile.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: pw1.n0$e */
    public static final class e implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ UniversalProfileChoosePhotoSheetFragment f243687d;

        /* renamed from: e */
        public final /* synthetic */ Function1<EnumC61329x1, Unit> f243688e;

        /* renamed from: f */
        public final /* synthetic */ Function1<Uri, Unit> f243689f;

        /* renamed from: g */
        public final /* synthetic */ C20475j f243690g;

        /* JADX WARN: Multi-variable type inference failed */
        public e(UniversalProfileChoosePhotoSheetFragment universalProfileChoosePhotoSheetFragment, Function1<? super EnumC61329x1, Unit> function1, Function1<? super Uri, Unit> function12, C20475j c20475j) {
            this.f243687d = universalProfileChoosePhotoSheetFragment;
            this.f243688e = function1;
            this.f243689f = function12;
            this.f243690g = c20475j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m191342h(C20475j c20475j) {
            c20475j.m59708g();
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m191343g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-246137315, i14, -1, "com.eg.shareduicomponents.customerprofile.profileUpdate.launchBottomSheet.<anonymous> (AddOrChangeUserProfile.kt:176)");
            }
            UniversalProfileChoosePhotoSheetFragment universalProfileChoosePhotoSheetFragment = this.f243687d;
            Function1<EnumC61329x1, Unit> function1 = this.f243688e;
            Function1<Uri, Unit> function12 = this.f243689f;
            C20475j c20475j = this.f243690g;
            interfaceC3048a.mo12271u(1904578151);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f243690g);
            final C20475j c20475j2 = this.f243690g;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: pw1.r0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C61278n0.e.m191342h(c20475j2);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C61314u1.m191469u(universalProfileChoosePhotoSheetFragment, function1, function12, c20475j, (Function0) objMo12199O, interfaceC3048a, C20475j.f70343e << 9);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m191343g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: b */
    public static final void m191326b(boolean z14, @NotNull final Function0<Unit> onBack, @NotNull final Function0<Unit> onCancel, @NotNull final Function1<? super EnumC61329x1, Unit> onPermissionDenied, @NotNull final Function1<? super Uri, Unit> onUriReceived, @NotNull final C61262k viewModel, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        boolean z15;
        int i16;
        InterfaceC74590v interfaceC74590v;
        C20475j c20475j;
        UniversalProfileChoosePhotoSheetFragment universalProfileChoosePhotoSheetFragment;
        boolean z16;
        InterfaceC3048a interfaceC3048a2;
        final boolean z17;
        Unit unit;
        UniversalProfileChangeAvatarFormFragment.ChangeSection changeSection;
        UniversalProfileAvatarChangeComponentFragment universalProfileAvatarChangeComponentFragment;
        UniversalProfileAvatarChangeComponentFragment.ChoosePhotoSheet choosePhotoSheet;
        UniversalProfileChangeAvatarFormFragment.ChangeSection changeSection2;
        UniversalProfileChangeAvatarFormFragment.NavigationBar navigationBar;
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Intrinsics.checkNotNullParameter(onCancel, "onCancel");
        Intrinsics.checkNotNullParameter(onPermissionDenied, "onPermissionDenied");
        Intrinsics.checkNotNullParameter(onUriReceived, "onUriReceived");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-144061072);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            z15 = z14;
        } else if ((i14 & 6) == 0) {
            z15 = z14;
            i16 = (interfaceC3048aMo12172C.mo12274v(z15) ? 4 : 2) | i14;
        } else {
            z15 = z14;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onBack) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onCancel) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onPermissionDenied) ? 2048 : 1024;
        }
        if ((i15 & 16) != 0) {
            i16 |= 24576;
        } else if ((i14 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onUriReceived) ? 16384 : Segment.SIZE;
        }
        if ((i15 & 32) != 0) {
            i16 |= 196608;
        } else if ((i14 & 196608) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(viewModel) ? 131072 : 65536;
        }
        if ((74899 & i16) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            z17 = z15;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            boolean z18 = i17 != 0 ? false : z15;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-144061072, i16, -1, "com.eg.shareduicomponents.customerprofile.profileUpdate.AddOrChangeUserProfile (AddOrChangeUserProfile.kt:33)");
            }
            interfaceC3048aMo12172C.mo12271u(-1151845701);
            C20475j c20475j2 = new C20475j();
            c20475j2.m59707d(interfaceC3048aMo12172C, C20475j.f70343e);
            interfaceC3048aMo12172C.mo12262r();
            UniversalProfileChoosePhotoSheetFragment universalProfileChoosePhotoSheetFragment2 = null;
            AvatarValidationState avatarValidationState = (AvatarValidationState) C77246a.m242495c(viewModel.m191259C3(), null, null, null, interfaceC3048aMo12172C, 0, 7).getValue();
            InterfaceC53426d3 interfaceC53426d3M242495c = C77246a.m242495c(viewModel.m191275T3(), null, null, null, interfaceC3048aMo12172C, 0, 7);
            TravelerProfileAvatarFormData travelerProfileAvatarFormData = (TravelerProfileAvatarFormData) ((AbstractC76863d) C77246a.m242495c(viewModel.m191266J3(), null, null, null, interfaceC3048aMo12172C, 0, 7).getValue()).mo240752a();
            UniversalProfileChangeAvatarFormFragment profileAvatarFormData = travelerProfileAvatarFormData != null ? travelerProfileAvatarFormData.getProfileAvatarFormData() : null;
            UniversalProfileNavigationBarFragment universalProfileNavigationBarFragment = (profileAvatarFormData == null || (navigationBar = profileAvatarFormData.getNavigationBar()) == null) ? null : navigationBar.getUniversalProfileNavigationBarFragment();
            UniversalProfileAvatarChangeComponentFragment universalProfileAvatarChangeComponentFragment2 = (profileAvatarFormData == null || (changeSection2 = profileAvatarFormData.getChangeSection()) == null) ? null : changeSection2.getUniversalProfileAvatarChangeComponentFragment();
            if (profileAvatarFormData != null && (changeSection = profileAvatarFormData.getChangeSection()) != null && (universalProfileAvatarChangeComponentFragment = changeSection.getUniversalProfileAvatarChangeComponentFragment()) != null && (choosePhotoSheet = universalProfileAvatarChangeComponentFragment.getChoosePhotoSheet()) != null) {
                universalProfileChoosePhotoSheetFragment2 = choosePhotoSheet.getUniversalProfileChoosePhotoSheetFragment();
            }
            viewModel.m191277V3(new AvatarValidationState(null, false, null, null, 15, null));
            InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            interfaceC3048aMo12172C.mo12271u(-1151814164);
            if (m191327c(interfaceC53426d3M242495c)) {
                Unit unit2 = Unit.f159932a;
                interfaceC3048aMo12172C.mo12271u(-1151812403);
                boolean zMo12203Q = ((i16 & 7168) == 2048) | interfaceC3048aMo12172C.mo12203Q(universalProfileChoosePhotoSheetFragment2) | interfaceC3048aMo12172C.mo12203Q(c20475j2) | ((57344 & i16) == 16384) | interfaceC3048aMo12172C.mo12203Q(viewModel);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    interfaceC74590v = tracking;
                    unit = unit2;
                    UniversalProfileChoosePhotoSheetFragment universalProfileChoosePhotoSheetFragment3 = universalProfileChoosePhotoSheetFragment2;
                    z16 = true;
                    objMo12199O = new a(universalProfileChoosePhotoSheetFragment3, c20475j2, onPermissionDenied, onUriReceived, viewModel, null);
                    universalProfileChoosePhotoSheetFragment = universalProfileChoosePhotoSheetFragment3;
                    c20475j = c20475j2;
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                } else {
                    interfaceC74590v = tracking;
                    c20475j = c20475j2;
                    unit = unit2;
                    universalProfileChoosePhotoSheetFragment = universalProfileChoosePhotoSheetFragment2;
                    z16 = true;
                }
                interfaceC3048aMo12172C.mo12262r();
                C90423g0.m167427g(unit, (Function2) objMo12199O, interfaceC3048aMo12172C, 6);
            } else {
                interfaceC74590v = tracking;
                c20475j = c20475j2;
                universalProfileChoosePhotoSheetFragment = universalProfileChoosePhotoSheetFragment2;
                z16 = true;
            }
            interfaceC3048aMo12172C.mo12262r();
            UniversalProfileAvatarChangeComponentFragment universalProfileAvatarChangeComponentFragment3 = universalProfileAvatarChangeComponentFragment2;
            boolean z19 = z18;
            C2821u2.m11207a(null, null, C76975c.m241308e(1962128181, z16, new b(universalProfileNavigationBarFragment, interfaceC74590v, onBack, onCancel), interfaceC3048aMo12172C, 54), C76975c.m241308e(-1066768330, z16, new c(z19, universalProfileAvatarChangeComponentFragment3, universalProfileChoosePhotoSheetFragment, c20475j, onPermissionDenied, onUriReceived), interfaceC3048aMo12172C, 54), null, null, 0, false, null, false, null, 0.0f, 0L, 0L, 0L, 0L, 0L, C76975c.m241308e(-1508191186, z16, new d(universalProfileAvatarChangeComponentFragment3, avatarValidationState, profileAvatarFormData, interfaceC74590v, viewModel), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 3456, 12582912, 131059);
            interfaceC3048a2 = interfaceC3048aMo12172C;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            z17 = z19;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: pw1.m0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C61278n0.m191328d(z17, onBack, onCancel, onPermissionDenied, onUriReceived, viewModel, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final boolean m191327c(InterfaceC53426d3<Boolean> interfaceC53426d3) {
        return interfaceC53426d3.getValue().booleanValue();
    }

    /* renamed from: d */
    public static final Unit m191328d(boolean z14, Function0 function0, Function0 function02, Function1 function1, Function1 function12, C61262k c61262k, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m191326b(z14, function0, function02, function1, function12, c61262k, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final void m191329e(@NotNull UniversalProfileNavigationBarFragment navigationBar, @NotNull InterfaceC74590v localTracker) {
        Intrinsics.checkNotNullParameter(navigationBar, "navigationBar");
        Intrinsics.checkNotNullParameter(localTracker, "localTracker");
        UniversalProfileCloseActionFragment.Analytic analytic = (UniversalProfileCloseActionFragment.Analytic) CollectionsKt.firstOrNull(navigationBar.getDismissAction().getUniversalProfileCloseActionFragment().m76959a());
        if (analytic != null) {
            C88643b.m278529e(analytic.getUniversalProfileInteractionAnalyticEvent(), localTracker);
        }
    }

    /* renamed from: f */
    public static final void m191330f(@NotNull UniversalProfileNavigationBarFragment navigationBar, @NotNull InterfaceC74590v localTracker) {
        UniversalProfileButtonFragment universalProfileButtonFragment;
        UniversalProfileButtonFragment.Action action;
        List<UniversalProfileButtonFragment.Analytic> listM77168a;
        UniversalProfileButtonFragment.Analytic analytic;
        Intrinsics.checkNotNullParameter(navigationBar, "navigationBar");
        Intrinsics.checkNotNullParameter(localTracker, "localTracker");
        UniversalProfileNavigationBarFragment.CancelButton cancelButton = navigationBar.getCancelButton();
        if (cancelButton == null || (universalProfileButtonFragment = cancelButton.getUniversalProfileButtonFragment()) == null || (action = universalProfileButtonFragment.getAction()) == null || (listM77168a = action.m77168a()) == null || (analytic = (UniversalProfileButtonFragment.Analytic) CollectionsKt.firstOrNull(listM77168a)) == null) {
            return;
        }
        C88643b.m278529e(analytic.getUniversalProfileInteractionAnalyticEvent(), localTracker);
    }

    /* renamed from: g */
    public static final void m191331g(@NotNull C20475j bottomSheetDialogHelper, @NotNull UniversalProfileChoosePhotoSheetFragment choosePhotoSheet, @NotNull Function1<? super EnumC61329x1, Unit> onPermissionDenied, @NotNull Function1<? super Uri, Unit> onUriReceived) {
        Intrinsics.checkNotNullParameter(bottomSheetDialogHelper, "bottomSheetDialogHelper");
        Intrinsics.checkNotNullParameter(choosePhotoSheet, "choosePhotoSheet");
        Intrinsics.checkNotNullParameter(onPermissionDenied, "onPermissionDenied");
        Intrinsics.checkNotNullParameter(onUriReceived, "onUriReceived");
        C20475j.m59705i(bottomSheetDialogHelper, new BottomSheetDialogData(null, C76975c.m241306c(-246137315, true, new e(choosePhotoSheet, onPermissionDenied, onUriReceived, bottomSheetDialogHelper)), 0, 5, null), false, true, 2, null);
    }
}

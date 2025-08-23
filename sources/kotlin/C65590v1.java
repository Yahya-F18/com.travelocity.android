package kotlin;

import a03.C0083j;
import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.ReqResponseLog;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import com.p063eg.shareduicomponents.affiliate.C9027R;
import du3.C23268a;
import java.util.ArrayList;
import k22.InterfaceC38625d;
import ke.UiBanner;
import kotlin.C36723b4;
import kotlin.C36771f4;
import kotlin.C65590v1;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.AffiliatesGenerateVideoUploadUrlRequestInput;
import md0.AffiliatesSubmitVideoRequestInput;
import md0.ContextInput;
import org.jetbrains.annotations.NotNull;
import p317ic.GenerateAffiliatesVideoUploadUrlMutation;
import p317ic.SubmitAffiliatesVideoMutation;
import p378kc.AffiliatesGenerateVideoUploadUrlFailureResponse;
import p378kc.AffiliatesGenerateVideoUploadUrlSuccessResponse;
import p378kc.AffiliatesSubmitVideoFailureResponse;
import p378kc.AffiliatesSubmitVideoSuccessResponse;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import uz2.AbstractC76863d;
import xv3.C84060e1;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: AffiliateUploadVideoViewModel.kt */
@Metadata(m122959d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J1\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0018\u001a\u00020\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ3\u0010\u001e\u001a\u00020\u000f2\b\u0010\u001b\u001a\u0004\u0018\u00010\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u0006H\u0000¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\u000f¢\u0006\u0004\b#\u0010\u0011J\u001f\u0010%\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010$\u001a\u00020\u0006H\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010(\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020\u0016H\u0002¢\u0006\u0004\b(\u0010)R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u0010\f\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00103R\u001a\u00109\u001a\b\u0012\u0004\u0012\u000206058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u001d\u0010?\u001a\b\u0012\u0004\u0012\u0002060:8\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R*\u0010H\u001a\n\u0012\u0004\u0012\u00020A\u0018\u00010@8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010G¨\u0006I"}, m122960d2 = {"Lrj1/v1;", "Landroidx/lifecycle/d1;", "Landroid/content/Context;", "context", "Lmd0/u40;", "contextInput", "", "pointOfSaleUrl", "Ljj1/b4;", "affiliateViewModel", "La03/j;", "videoUploadUrlMutationViewModel", "submitAffiliatesVideoMutationViewModel", "<init>", "(Landroid/content/Context;Lmd0/u40;Ljava/lang/String;Ljj1/b4;La03/j;La03/j;)V", "", "y3", "()V", "Landroid/net/Uri;", "fileUri", "Landroid/graphics/Bitmap;", "thumbnail", "", "isOfTypeMov", "thumbnailUploadEnabled", "v3", "(Landroid/net/Uri;Landroid/graphics/Bitmap;ZZ)V", "thumbnailUrl", "Lkc/kd;", "successResponse", "E3", "(Ljava/lang/String;Landroid/graphics/Bitmap;Landroid/net/Uri;Lkc/kd;)V", "uploadReference", "C3", "(Ljava/lang/String;)V", "A3", "url", "F3", "(Landroid/net/Uri;Ljava/lang/String;)V", "isShown", "B3", "(Z)V", "d", "Landroid/content/Context;", "e", "Lmd0/u40;", PhoneLaunchActivity.TAG, "Ljava/lang/String;", "g", "Ljj1/b4;", "h", "La03/j;", "i", "Law3/e0;", "Lrj1/a;", "j", "Law3/e0;", "_uiState", "Law3/s0;", "k", "Law3/s0;", "getUiState", "()Law3/s0;", "uiState", "Lretrofit2/Call;", "Ljava/lang/Void;", "l", "Lretrofit2/Call;", "x3", "()Lretrofit2/Call;", "z3", "(Lretrofit2/Call;)V", "call", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: rj1.v1 */
/* loaded from: classes18.dex */
public final class C65590v1 extends AbstractC4086d1 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final ContextInput contextInput;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final String pointOfSaleUrl;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final C36723b4 affiliateViewModel;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final C0083j videoUploadUrlMutationViewModel;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final C0083j submitAffiliatesVideoMutationViewModel;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<AffiliateUploadVideo> _uiState;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<AffiliateUploadVideo> uiState;

    /* renamed from: l, reason: from kotlin metadata */
    public Call<Void> call;

    /* compiled from: AffiliateUploadVideoViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.affiliate.affiliateSubmitVideo.AffiliateUploadVideoViewModel$uploadThumbnailAndVideo$1", m123675f = "AffiliateUploadVideoViewModel.kt", m123676l = {163, 190, 196, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_RE_CONSENT_EXPIRED}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: rj1.v1$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f262775d;

        /* renamed from: e */
        public final /* synthetic */ String f262776e;

        /* renamed from: f */
        public final /* synthetic */ Bitmap f262777f;

        /* renamed from: g */
        public final /* synthetic */ C65590v1 f262778g;

        /* renamed from: h */
        public final /* synthetic */ Uri f262779h;

        /* renamed from: i */
        public final /* synthetic */ AffiliatesGenerateVideoUploadUrlSuccessResponse f262780i;

        /* compiled from: AffiliateUploadVideoViewModel.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.affiliate.affiliateSubmitVideo.AffiliateUploadVideoViewModel$uploadThumbnailAndVideo$1$1", m123675f = "AffiliateUploadVideoViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: rj1.v1$a$a, reason: collision with other inner class name */
        public static final class C90098a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f262781d;

            /* renamed from: e */
            public final /* synthetic */ C65590v1 f262782e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C90098a(C65590v1 c65590v1, Continuation<? super C90098a> continuation) {
                super(2, continuation);
                this.f262782e = c65590v1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C90098a(this.f262782e, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.f262781d != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                this.f262782e.m205158B3(false);
                this.f262782e.m205157A3();
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((C90098a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* compiled from: AffiliateUploadVideoViewModel.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.affiliate.affiliateSubmitVideo.AffiliateUploadVideoViewModel$uploadThumbnailAndVideo$1$2$2", m123675f = "AffiliateUploadVideoViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: rj1.v1$a$b */
        public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f262783d;

            /* renamed from: e */
            public final /* synthetic */ Uri f262784e;

            /* renamed from: f */
            public final /* synthetic */ C65590v1 f262785f;

            /* renamed from: g */
            public final /* synthetic */ AffiliatesGenerateVideoUploadUrlSuccessResponse f262786g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(Uri uri, C65590v1 c65590v1, AffiliatesGenerateVideoUploadUrlSuccessResponse affiliatesGenerateVideoUploadUrlSuccessResponse, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f262784e = uri;
                this.f262785f = c65590v1;
                this.f262786g = affiliatesGenerateVideoUploadUrlSuccessResponse;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.f262784e, this.f262785f, this.f262786g, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.f262783d != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                Uri uri = this.f262784e;
                if (uri == null) {
                    return null;
                }
                this.f262785f.m205161F3(uri, this.f262786g.getUploadUrl());
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* compiled from: AffiliateUploadVideoViewModel.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.affiliate.affiliateSubmitVideo.AffiliateUploadVideoViewModel$uploadThumbnailAndVideo$1$2$3", m123675f = "AffiliateUploadVideoViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: rj1.v1$a$c */
        public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f262787d;

            /* renamed from: e */
            public final /* synthetic */ C65590v1 f262788e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(C65590v1 c65590v1, Continuation<? super c> continuation) {
                super(2, continuation);
                this.f262788e = c65590v1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new c(this.f262788e, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.f262787d != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                this.f262788e.m205158B3(false);
                this.f262788e.m205157A3();
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* compiled from: AffiliateUploadVideoViewModel.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.affiliate.affiliateSubmitVideo.AffiliateUploadVideoViewModel$uploadThumbnailAndVideo$1$3", m123675f = "AffiliateUploadVideoViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: rj1.v1$a$d */
        public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f262789d;

            /* renamed from: e */
            public final /* synthetic */ C65590v1 f262790e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(C65590v1 c65590v1, Continuation<? super d> continuation) {
                super(2, continuation);
                this.f262790e = c65590v1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new d(this.f262790e, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.f262789d != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                this.f262790e.m205158B3(false);
                this.f262790e.m205157A3();
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, Bitmap bitmap, C65590v1 c65590v1, Uri uri, AffiliatesGenerateVideoUploadUrlSuccessResponse affiliatesGenerateVideoUploadUrlSuccessResponse, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f262776e = str;
            this.f262777f = bitmap;
            this.f262778g = c65590v1;
            this.f262779h = uri;
            this.f262780i = affiliatesGenerateVideoUploadUrlSuccessResponse;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f262776e, this.f262777f, this.f262778g, this.f262779h, this.f262780i, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:30:0x00b5, code lost:
        
            if (xv3.C84078i.m264606g(r13, r1, r12) == r0) goto L44;
         */
        /* JADX WARN: Code restructure failed: missing block: B:38:0x00d0, code lost:
        
            if (xv3.C84078i.m264606g(r13, r1, r12) != r0) goto L40;
         */
        /* JADX WARN: Code restructure failed: missing block: B:43:0x00e7, code lost:
        
            if (xv3.C84078i.m264606g(r13, r1, r12) == r0) goto L44;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) throws java.io.IOException {
            /*
                Method dump skipped, instructions count: 237
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.C65590v1.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: AffiliateUploadVideoViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.affiliate.affiliateSubmitVideo.AffiliateUploadVideoViewModel$uploadVideo$1", m123675f = "AffiliateUploadVideoViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: rj1.v1$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f262791d;

        /* renamed from: f */
        public final /* synthetic */ Uri f262793f;

        /* renamed from: g */
        public final /* synthetic */ String f262794g;

        /* compiled from: AffiliateUploadVideoViewModel.kt */
        @Metadata(m122959d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J+\u0010\b\u001a\u00020\u00072\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ%\u0010\f\u001a\u00020\u00072\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u00032\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"rj1/v1$b$a", "Lretrofit2/Callback;", "Ljava/lang/Void;", "Lretrofit2/Call;", "call", "Lretrofit2/Response;", ReqResponseLog.KEY_RESPONSE, "", "onResponse", "(Lretrofit2/Call;Lretrofit2/Response;)V", "", "t", "onFailure", "(Lretrofit2/Call;Ljava/lang/Throwable;)V", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: rj1.v1$b$a */
        public static final class a implements Callback<Void> {

            /* renamed from: d */
            public final /* synthetic */ C65590v1 f262795d;

            public a(C65590v1 c65590v1) {
                this.f262795d = c65590v1;
            }

            /* renamed from: b */
            public static final Unit m205167b(C65590v1 c65590v1) {
                c65590v1.m205158B3(false);
                c65590v1.m205157A3();
                return Unit.f159932a;
            }

            @Override // retrofit2.Callback
            public void onFailure(Call<Void> call, Throwable t14) {
                Intrinsics.checkNotNullParameter(call, "call");
                Intrinsics.checkNotNullParameter(t14, "t");
                this.f262795d.m205158B3(false);
                if (((AffiliateUploadVideo) this.f262795d._uiState.getValue()).getUploadReference() != null) {
                    this.f262795d.m205157A3();
                }
            }

            @Override // retrofit2.Callback
            public void onResponse(Call<Void> call, Response<Void> response) {
                Intrinsics.checkNotNullParameter(call, "call");
                Intrinsics.checkNotNullParameter(response, "response");
                if (!response.isSuccessful()) {
                    this.f262795d.m205158B3(false);
                    this.f262795d.m205157A3();
                    return;
                }
                String uploadReference = ((AffiliateUploadVideo) this.f262795d._uiState.getValue()).getUploadReference();
                if (uploadReference != null) {
                    this.f262795d.m205159C3(uploadReference);
                } else {
                    final C65590v1 c65590v1 = this.f262795d;
                    new Function0() { // from class: rj1.w1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C65590v1.b.a.m205167b(c65590v1);
                        }
                    };
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Uri uri, String str, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f262793f = uri;
            this.f262794g = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C65590v1.this.new b(this.f262793f, this.f262794g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f262791d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            String type = C65590v1.this.context.getContentResolver().getType(this.f262793f);
            if (type != null) {
                C65590v1 c65590v1 = C65590v1.this;
                Uri uri = this.f262793f;
                String str = this.f262794g;
                ContentResolver contentResolver = c65590v1.context.getContentResolver();
                Intrinsics.checkNotNullExpressionValue(contentResolver, "getContentResolver(...)");
                c65590v1.m205165z3(new C65606z1(c65590v1.pointOfSaleUrl).m205182a().m205147a(type, str, C65578s1.m205118c(contentResolver, uri)));
                Call<Void> callM205163x3 = c65590v1.m205163x3();
                if (callM205163x3 != null) {
                    callM205163x3.enqueue(new a(c65590v1));
                }
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C65590v1(@NotNull Context context, @NotNull ContextInput contextInput, @NotNull String pointOfSaleUrl, @NotNull C36723b4 affiliateViewModel, @NotNull C0083j videoUploadUrlMutationViewModel, @NotNull C0083j submitAffiliatesVideoMutationViewModel) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        Intrinsics.checkNotNullParameter(pointOfSaleUrl, "pointOfSaleUrl");
        Intrinsics.checkNotNullParameter(affiliateViewModel, "affiliateViewModel");
        Intrinsics.checkNotNullParameter(videoUploadUrlMutationViewModel, "videoUploadUrlMutationViewModel");
        Intrinsics.checkNotNullParameter(submitAffiliatesVideoMutationViewModel, "submitAffiliatesVideoMutationViewModel");
        this.context = context;
        this.contextInput = contextInput;
        this.pointOfSaleUrl = pointOfSaleUrl;
        this.affiliateViewModel = affiliateViewModel;
        this.videoUploadUrlMutationViewModel = videoUploadUrlMutationViewModel;
        this.submitAffiliatesVideoMutationViewModel = submitAffiliatesVideoMutationViewModel;
        InterfaceC5597e0<AffiliateUploadVideo> interfaceC5597e0M25784a = C5629u0.m25784a(new AffiliateUploadVideo(null, null, false, null, null, null, null, 127, null));
        this._uiState = interfaceC5597e0M25784a;
        this.uiState = C5608k.m25678b(interfaceC5597e0M25784a);
    }

    /* renamed from: D3 */
    public static final Unit m205148D3(C65590v1 c65590v1, AbstractC76863d result) {
        AffiliatesSubmitVideoFailureResponse affiliatesSubmitVideoFailureResponse;
        AffiliatesSubmitVideoFailureResponse.ErrorBanner errorBanner;
        UiBanner uiBanner;
        AffiliateUploadVideo value;
        AffiliateUploadVideo value2;
        Intrinsics.checkNotNullParameter(result, "result");
        if (result instanceof AbstractC76863d.Success) {
            AbstractC76863d.Success success = (AbstractC76863d.Success) result;
            if (((SubmitAffiliatesVideoMutation.Data) success.mo240752a()).getSubmitAffiliatesVideo().getAffiliatesSubmitVideoSuccessResponse() != null) {
                AffiliatesSubmitVideoSuccessResponse affiliatesSubmitVideoSuccessResponse = ((SubmitAffiliatesVideoMutation.Data) success.mo240752a()).getSubmitAffiliatesVideo().getAffiliatesSubmitVideoSuccessResponse();
                if (affiliatesSubmitVideoSuccessResponse != null) {
                    InterfaceC5597e0<AffiliateUploadVideo> interfaceC5597e0 = c65590v1._uiState;
                    do {
                        value2 = interfaceC5597e0.getValue();
                    } while (!interfaceC5597e0.compareAndSet(value2, AffiliateUploadVideo.m204861b(value2, null, affiliatesSubmitVideoSuccessResponse, false, null, null, null, null, 121, null)));
                } else {
                    c65590v1.m205157A3();
                }
            } else if (((SubmitAffiliatesVideoMutation.Data) success.mo240752a()).getSubmitAffiliatesVideo().getAffiliatesSubmitVideoFailureResponse() == null || (affiliatesSubmitVideoFailureResponse = ((SubmitAffiliatesVideoMutation.Data) success.mo240752a()).getSubmitAffiliatesVideo().getAffiliatesSubmitVideoFailureResponse()) == null || (errorBanner = affiliatesSubmitVideoFailureResponse.getErrorBanner()) == null || (uiBanner = errorBanner.getUiBanner()) == null) {
                c65590v1.m205157A3();
            } else {
                InterfaceC5597e0<AffiliateUploadVideo> interfaceC5597e02 = c65590v1._uiState;
                do {
                    value = interfaceC5597e02.getValue();
                } while (!interfaceC5597e02.compareAndSet(value, AffiliateUploadVideo.m204861b(value, null, null, false, uiBanner, ((SubmitAffiliatesVideoMutation.Data) success.mo240752a()).getSubmitAffiliatesVideo().getAffiliatesSubmitVideoFailureResponse(), null, null, 99, null)));
            }
        } else if (result instanceof AbstractC76863d.Error) {
            c65590v1.m205158B3(false);
            c65590v1.m205157A3();
        } else {
            if (!(result instanceof AbstractC76863d.Loading)) {
                throw new NoWhenBranchMatchedException();
            }
            c65590v1.m205158B3(true);
        }
        return Unit.f159932a;
    }

    /* renamed from: w3 */
    public static final Unit m205156w3(C65590v1 c65590v1, boolean z14, boolean z15, Bitmap bitmap, Uri uri, AbstractC76863d result) {
        AffiliatesGenerateVideoUploadUrlFailureResponse affiliatesGenerateVideoUploadUrlFailureResponse;
        AffiliatesGenerateVideoUploadUrlFailureResponse.ErrorBanner errorBanner;
        UiBanner uiBanner;
        AffiliateUploadVideo value;
        AffiliateUploadVideo value2;
        Intrinsics.checkNotNullParameter(result, "result");
        if (result instanceof AbstractC76863d.Success) {
            AbstractC76863d.Success success = (AbstractC76863d.Success) result;
            if (((GenerateAffiliatesVideoUploadUrlMutation.Data) success.mo240752a()).getGenerateAffiliatesVideoUploadUrl().getAffiliatesGenerateVideoUploadUrlSuccessResponse() != null) {
                AffiliatesGenerateVideoUploadUrlSuccessResponse affiliatesGenerateVideoUploadUrlSuccessResponse = ((GenerateAffiliatesVideoUploadUrlMutation.Data) success.mo240752a()).getGenerateAffiliatesVideoUploadUrl().getAffiliatesGenerateVideoUploadUrlSuccessResponse();
                if (affiliatesGenerateVideoUploadUrlSuccessResponse != null) {
                    InterfaceC5597e0<AffiliateUploadVideo> interfaceC5597e0 = c65590v1._uiState;
                    do {
                        value2 = interfaceC5597e0.getValue();
                    } while (!interfaceC5597e0.compareAndSet(value2, AffiliateUploadVideo.m204861b(value2, affiliatesGenerateVideoUploadUrlSuccessResponse.getUploadReference(), null, false, null, null, affiliatesGenerateVideoUploadUrlSuccessResponse, null, 94, null)));
                    if (!z14 || z15) {
                        c65590v1.m205161F3(uri, affiliatesGenerateVideoUploadUrlSuccessResponse.getUploadUrl());
                    } else {
                        c65590v1.m205160E3(affiliatesGenerateVideoUploadUrlSuccessResponse.getThumbnailUploadUrl(), bitmap, uri, affiliatesGenerateVideoUploadUrlSuccessResponse);
                    }
                } else {
                    c65590v1.m205157A3();
                }
            } else if (((GenerateAffiliatesVideoUploadUrlMutation.Data) success.mo240752a()).getGenerateAffiliatesVideoUploadUrl().getAffiliatesGenerateVideoUploadUrlFailureResponse() == null || (affiliatesGenerateVideoUploadUrlFailureResponse = ((GenerateAffiliatesVideoUploadUrlMutation.Data) success.mo240752a()).getGenerateAffiliatesVideoUploadUrl().getAffiliatesGenerateVideoUploadUrlFailureResponse()) == null || (errorBanner = affiliatesGenerateVideoUploadUrlFailureResponse.getErrorBanner()) == null || (uiBanner = errorBanner.getUiBanner()) == null) {
                c65590v1.m205157A3();
            } else {
                InterfaceC5597e0<AffiliateUploadVideo> interfaceC5597e02 = c65590v1._uiState;
                do {
                    value = interfaceC5597e02.getValue();
                } while (!interfaceC5597e02.compareAndSet(value, AffiliateUploadVideo.m204861b(value, null, null, false, uiBanner, null, null, affiliatesGenerateVideoUploadUrlFailureResponse, 55, null)));
            }
        } else if (result instanceof AbstractC76863d.Error) {
            c65590v1.m205158B3(false);
            c65590v1.m205157A3();
        } else {
            if (!(result instanceof AbstractC76863d.Loading)) {
                throw new NoWhenBranchMatchedException();
            }
            c65590v1.m205158B3(true);
        }
        return Unit.f159932a;
    }

    /* renamed from: A3 */
    public final void m205157A3() {
        AffiliateUploadVideo value;
        ArrayList arrayList;
        String string;
        String string2;
        InterfaceC5597e0<AffiliateUploadVideo> interfaceC5597e0 = this._uiState;
        do {
            value = interfaceC5597e0.getValue();
            arrayList = new ArrayList();
            string = this.context.getString(C9027R.string.something_went_wrong);
            string2 = this.context.getString(C9027R.string.come_back_later);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        } while (!interfaceC5597e0.compareAndSet(value, AffiliateUploadVideo.m204861b(value, null, null, false, new UiBanner(arrayList, null, string, null, null, string2, null), null, null, null, 119, null)));
    }

    /* renamed from: B3 */
    public final void m205158B3(boolean isShown) {
        InterfaceC5597e0<AffiliateUploadVideo> interfaceC5597e0 = this._uiState;
        while (true) {
            AffiliateUploadVideo value = interfaceC5597e0.getValue();
            boolean z14 = isShown;
            if (interfaceC5597e0.compareAndSet(value, AffiliateUploadVideo.m204861b(value, null, null, z14, null, null, null, null, 123, null))) {
                return;
            } else {
                isShown = z14;
            }
        }
    }

    /* renamed from: C3 */
    public final void m205159C3(@NotNull String uploadReference) {
        Intrinsics.checkNotNullParameter(uploadReference, "uploadReference");
        C0083j.m233s3(this.submitAffiliatesVideoMutationViewModel, new SubmitAffiliatesVideoMutation(this.contextInput, C36771f4.f141304a.m110173d(), new AffiliatesSubmitVideoRequestInput(null, null, this.affiliateViewModel.m109768K3().getValue(), null, uploadReference, 11, null)), null, new Function1() { // from class: rj1.u1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C65590v1.m205148D3(this.f262746d, (AbstractC76863d) obj);
            }
        }, 2, null);
    }

    /* renamed from: E3 */
    public final void m205160E3(String thumbnailUrl, Bitmap thumbnail, Uri fileUri, @NotNull AffiliatesGenerateVideoUploadUrlSuccessResponse successResponse) {
        Intrinsics.checkNotNullParameter(successResponse, "successResponse");
        C84086k.m264625d(C4089e1.m18680a(this), C84060e1.m264495b(), null, new a(thumbnailUrl, thumbnail, this, fileUri, successResponse, null), 2, null);
    }

    /* renamed from: F3 */
    public final void m205161F3(Uri fileUri, String url) {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new b(fileUri, url, null), 3, null);
    }

    @NotNull
    public final InterfaceC5625s0<AffiliateUploadVideo> getUiState() {
        return this.uiState;
    }

    /* renamed from: v3 */
    public final void m205162v3(@NotNull final Uri fileUri, final Bitmap thumbnail, final boolean isOfTypeMov, final boolean thumbnailUploadEnabled) {
        Intrinsics.checkNotNullParameter(fileUri, "fileUri");
        InterfaceC38625d.Companion companion = InterfaceC38625d.INSTANCE;
        ContentResolver contentResolver = this.context.getContentResolver();
        Intrinsics.checkNotNullExpressionValue(contentResolver, "getContentResolver(...)");
        String strM115501a = companion.m115501a(fileUri, contentResolver);
        String type = this.context.getContentResolver().getType(fileUri);
        if (type == null || strM115501a == null) {
            return;
        }
        C0083j.m233s3(this.videoUploadUrlMutationViewModel, new GenerateAffiliatesVideoUploadUrlMutation(this.contextInput, C36771f4.f141304a.m110173d(), new AffiliatesGenerateVideoUploadUrlRequestInput(type, strM115501a, AbstractC46506w0.INSTANCE.m146519c("png"))), null, new Function1() { // from class: rj1.t1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C65590v1.m205156w3(this.f262736d, thumbnailUploadEnabled, isOfTypeMov, thumbnail, fileUri, (AbstractC76863d) obj);
            }
        }, 2, null);
    }

    /* renamed from: x3 */
    public final Call<Void> m205163x3() {
        return this.call;
    }

    /* renamed from: y3 */
    public final void m205164y3() {
        AffiliateUploadVideo value;
        Call<Void> call = this.call;
        if (call != null) {
            call.cancel();
        }
        InterfaceC5597e0<AffiliateUploadVideo> interfaceC5597e0 = this._uiState;
        do {
            value = interfaceC5597e0.getValue();
        } while (!interfaceC5597e0.compareAndSet(value, value.m204862a(null, null, false, null, null, null, null)));
    }

    /* renamed from: z3 */
    public final void m205165z3(Call<Void> call) {
        this.call = call;
    }
}

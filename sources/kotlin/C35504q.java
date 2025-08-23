package kotlin;

import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.icu.text.ListFormatter;
import android.net.Uri;
import androidx.compose.material.C2749h3;
import androidx.compose.material.EnumC2739f3;
import androidx.compose.material.EnumC2754i3;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.maps.model.PinConfig;
import com.p063eg.shareduicomponents.communicationcenter.C9130R;
import du3.C23268a;
import java.util.ArrayList;
import java.util.List;
import kotlin.C53498u;
import kotlin.C90423g0;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p163d.C21019c;
import p163d.C21024h;
import p224f.C26147e;
import p255g.AbstractC28646a;
import p255g.C28650e;
import p255g.C28651f;
import p255g.C28653h;
import p255g.C28655j;
import p255g.C28657l;
import p255g.C28660o;
import ps1.AttachmentUploadRequest;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: AddAttachmentLaunchers.kt */
@Metadata(m122959d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0007¢\u0006\u0004\b\r\u0010\u000eJE\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\f0\n2\u0018\u0010\u0011\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\u0004\u0012\u00020\b0\u00062\u000e\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u0012H\u0007¢\u0006\u0004\b\u0015\u0010\u0016JQ\u0010\u001a\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u000f0\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00172\u0018\u0010\u0011\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\u0004\u0012\u00020\b0\u0006H\u0007¢\u0006\u0004\b\u001a\u0010\u001bJK\u0010\u001d\u001a\u0014\u0012\u0004\u0012\u00020\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u000f0\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00172\u0018\u0010\u0011\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\u0004\u0012\u00020\b0\u0006H\u0007¢\u0006\u0004\b\u001d\u0010\u001bJc\u0010\"\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u000f0\n\"\u0004\b\u0000\u0010\u001e2\u0018\u0010 \u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u000f0\u001f2\u0006\u0010\u0005\u001a\u00020\u00042\u0018\u0010!\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\u0004\u0012\u00020\b0\u0006H\u0003¢\u0006\u0004\b\"\u0010#J9\u0010$\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u000f0\u001f\"\u0004\b\u0000\u0010\u001e*\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u001fH\u0002¢\u0006\u0004\b$\u0010%J>\u0010*\u001a\u00020\b2\u0006\u0010&\u001a\u00020\u00072\u0006\u0010'\u001a\u00020\f2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010)\u001a\u00020\fH\u0082@¢\u0006\u0004\b*\u0010+J \u0010,\u001a\u00020\b2\u0006\u0010&\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0004H\u0082@¢\u0006\u0004\b,\u0010-¨\u0006."}, m122960d2 = {"Lis1/q;", "", "<init>", "()V", "Landroidx/compose/material/h3;", "snackbarHostState", "Lkotlin/Function1;", "Landroid/content/Context;", "", "onGranted", "Ld/h;", "", "", PhoneLaunchActivity.TAG, "(Landroidx/compose/material/h3;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)Ld/h;", "", "Lps1/d;", "onAttachmentsSelected", "Lkotlin/Function0;", "Landroid/net/Uri;", "getStorageUri", "j", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)Ld/h;", "", "maxItems", "", "h", "(Landroidx/compose/material/h3;ILkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)Ld/h;", "Lf/e;", "i", "I", "Lg/a;", "contract", "onResult", "l", "(Lg/a;Landroidx/compose/material/h3;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)Ld/h;", "p", "(Lg/a;)Lg/a;", "context", "hasValidAttachments", "invalidAttachments", "isImage", "o", "(Landroid/content/Context;ZLjava/util/List;Landroidx/compose/material/h3;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "n", "(Landroid/content/Context;Landroidx/compose/material/h3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: is1.q */
/* loaded from: classes18.dex */
public final class C35504q {

    /* renamed from: a */
    @NotNull
    public static final C35504q f135656a = new C35504q();

    /* compiled from: AddAttachmentLaunchers.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: is1.q$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f135657a;

        static {
            int[] iArr = new int[EnumC2754i3.values().length];
            try {
                iArr[EnumC2754i3.ActionPerformed.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC2754i3.Dismissed.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f135657a = iArr;
        }
    }

    /* compiled from: AddAttachmentLaunchers.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.attachments.AddAttachmentLaunchers$getCameraPermissionLauncher$1$1$1", m123675f = "AddAttachmentLaunchers.kt", m123676l = {PinConfig.BITMAP_LENGTH_DP}, m123677m = "invokeSuspend")
    /* renamed from: is1.q$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f135658d;

        /* renamed from: e */
        public final /* synthetic */ Context f135659e;

        /* renamed from: f */
        public final /* synthetic */ C2749h3 f135660f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context context, C2749h3 c2749h3, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f135659e = context;
            this.f135660f = c2749h3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f135659e, this.f135660f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f135658d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C35504q c35504q = C35504q.f135656a;
                Context context = this.f135659e;
                C2749h3 c2749h3 = this.f135660f;
                this.f135658d = 1;
                if (c35504q.m106052n(context, c2749h3, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: AddAttachmentLaunchers.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.attachments.AddAttachmentLaunchers$rememberAttachmentLauncher$1$1$2", m123675f = "AddAttachmentLaunchers.kt", m123676l = {112}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: is1.q$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f135661d;

        /* renamed from: e */
        public final /* synthetic */ Context f135662e;

        /* renamed from: f */
        public final /* synthetic */ List<AttachmentUploadRequest> f135663f;

        /* renamed from: g */
        public final /* synthetic */ List<AttachmentUploadRequest> f135664g;

        /* renamed from: h */
        public final /* synthetic */ C2749h3 f135665h;

        /* renamed from: i */
        public final /* synthetic */ List<AttachmentUploadRequest> f135666i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Context context, List<AttachmentUploadRequest> list, List<AttachmentUploadRequest> list2, C2749h3 c2749h3, List<AttachmentUploadRequest> list3, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f135662e = context;
            this.f135663f = list;
            this.f135664g = list2;
            this.f135665h = c2749h3;
            this.f135666i = list3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f135662e, this.f135663f, this.f135664g, this.f135665h, this.f135666i, continuation);
        }

        /* JADX WARN: Removed duplicated region for block: B:25:0x008c A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r9.f135661d
                r2 = 1
                if (r1 == 0) goto L18
                if (r1 != r2) goto L10
                kotlin.ResultKt.m122984b(r10)
                goto L8d
            L10:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L18:
                kotlin.ResultKt.m122984b(r10)
                is1.q r1 = kotlin.C35504q.f135656a
                r10 = r2
                android.content.Context r2 = r9.f135662e
                java.util.List<ps1.d> r3 = r9.f135663f
                java.util.Collection r3 = (java.util.Collection) r3
                boolean r3 = r3.isEmpty()
                r3 = r3 ^ r10
                java.util.List<ps1.d> r4 = r9.f135664g
                java.lang.Iterable r4 = (java.lang.Iterable) r4
                r5 = r4
                java.util.ArrayList r4 = new java.util.ArrayList
                r6 = 10
                int r6 = kotlin.collections.C41064g.m123540y(r5, r6)
                r4.<init>(r6)
                java.util.Iterator r5 = r5.iterator()
            L3d:
                boolean r6 = r5.hasNext()
                if (r6 == 0) goto L51
                java.lang.Object r6 = r5.next()
                ps1.d r6 = (ps1.AttachmentUploadRequest) r6
                java.lang.String r6 = r6.getFileName()
                r4.add(r6)
                goto L3d
            L51:
                androidx.compose.material.h3 r5 = r9.f135665h
                java.util.List<ps1.d> r6 = r9.f135666i
                java.lang.Iterable r6 = (java.lang.Iterable) r6
                boolean r7 = r6 instanceof java.util.Collection
                if (r7 == 0) goto L66
                r7 = r6
                java.util.Collection r7 = (java.util.Collection) r7
                boolean r7 = r7.isEmpty()
                if (r7 == 0) goto L66
            L64:
                r6 = r10
                goto L83
            L66:
                java.util.Iterator r6 = r6.iterator()
            L6a:
                boolean r7 = r6.hasNext()
                if (r7 == 0) goto L64
                java.lang.Object r7 = r6.next()
                ps1.d r7 = (ps1.AttachmentUploadRequest) r7
                qs1.r$a r8 = qs1.FileUploadModel.INSTANCE
                java.lang.String r7 = r7.getFileType()
                boolean r7 = r8.m196108f(r7)
                if (r7 != 0) goto L6a
                r6 = 0
            L83:
                r9.f135661d = r10
                r7 = r9
                java.lang.Object r9 = kotlin.C35504q.m106043e(r1, r2, r3, r4, r5, r6, r7)
                if (r9 != r0) goto L8d
                return r0
            L8d:
                kotlin.Unit r9 = kotlin.Unit.f159932a
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.C35504q.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: AddAttachmentLaunchers.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.attachments.AddAttachmentLaunchers", m123675f = "AddAttachmentLaunchers.kt", m123676l = {170}, m123677m = "showCameraPermissionDeniedToast")
    /* renamed from: is1.q$d */
    public static final class d extends ContinuationImpl {

        /* renamed from: d */
        public Object f135667d;

        /* renamed from: e */
        public /* synthetic */ Object f135668e;

        /* renamed from: g */
        public int f135670g;

        public d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f135668e = obj;
            this.f135670g |= Integer.MIN_VALUE;
            return C35504q.this.m106052n(null, null, this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [I] */
    /* compiled from: AddAttachmentLaunchers.kt */
    @Metadata(m122959d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\b\u0010\tJ'\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"is1/q$e", "Lg/a;", "", "Landroid/net/Uri;", "Landroid/content/Context;", "context", "input", "Landroid/content/Intent;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/content/Context;Ljava/lang/Object;)Landroid/content/Intent;", "", "resultCode", CancelUrlParams.intent, "d", "(ILandroid/content/Intent;)Ljava/util/List;", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: is1.q$e */
    public static final class e<I> extends AbstractC28646a<I, List<? extends Uri>> {

        /* renamed from: a */
        public final /* synthetic */ AbstractC28646a<I, Uri> f135671a;

        public e(AbstractC28646a<I, Uri> abstractC28646a) {
            this.f135671a = abstractC28646a;
        }

        @Override // p255g.AbstractC28646a
        /* renamed from: a */
        public Intent mo18220a(Context context, I input) {
            Intrinsics.checkNotNullParameter(context, "context");
            return this.f135671a.mo18220a(context, input);
        }

        @Override // p255g.AbstractC28646a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public List<Uri> mo18221c(int resultCode, Intent intent) {
            return C41063f.m123531r(this.f135671a.mo18221c(resultCode, intent));
        }
    }

    /* renamed from: g */
    public static final Unit m106044g(Function1 function1, Context context, InterfaceC84103o0 interfaceC84103o0, C2749h3 c2749h3, boolean z14) {
        if (z14) {
            function1.invoke(context);
        } else {
            C84086k.m264625d(interfaceC84103o0, null, null, new b(context, c2749h3, null), 3, null);
        }
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m106045k(Function0 function0, Function1 function1, ContentResolver contentResolver, boolean z14) {
        Uri uri = (Uri) function0.invoke();
        if (z14 && uri != null) {
            AttachmentUploadRequest.Companion companion = AttachmentUploadRequest.INSTANCE;
            Intrinsics.m123812g(contentResolver);
            function1.invoke(C41062e.m123518e(companion.m190304a(contentResolver, uri)));
        }
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m106046m(InterfaceC84103o0 interfaceC84103o0, Function1 function1, Context context, C2749h3 c2749h3, List uris) {
        Intrinsics.checkNotNullParameter(uris, "uris");
        List<Uri> list = uris;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        for (Uri uri : list) {
            AttachmentUploadRequest.Companion companion = AttachmentUploadRequest.INSTANCE;
            ContentResolver contentResolver = context.getContentResolver();
            Intrinsics.checkNotNullExpressionValue(contentResolver, "getContentResolver(...)");
            arrayList.add(companion.m190304a(contentResolver, uri));
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : arrayList) {
            if (((AttachmentUploadRequest) obj).m190303g()) {
                arrayList2.add(obj);
            } else {
                arrayList3.add(obj);
            }
        }
        Pair pair = new Pair(arrayList2, arrayList3);
        List list2 = (List) pair.m122967a();
        List list3 = (List) pair.m122968b();
        if (!list3.isEmpty()) {
            C84086k.m264625d(interfaceC84103o0, null, null, new c(context, list2, list3, c2749h3, arrayList, null), 3, null);
        }
        function1.invoke(list2);
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: f */
    public final C21024h<String, Boolean> m106047f(@NotNull final C2749h3 snackbarHostState, @NotNull final Function1<? super Context, Unit> onGranted, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(snackbarHostState, "snackbarHostState");
        Intrinsics.checkNotNullParameter(onGranted, "onGranted");
        interfaceC3048a.mo12271u(-1103723717);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1103723717, i14, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.attachments.AddAttachmentLaunchers.getCameraPermissionLauncher (AddAttachmentLaunchers.kt:28)");
        }
        final Context context = (Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
        Object objMo12199O = interfaceC3048a.mo12199O();
        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
        if (objMo12199O == companion.m12453a()) {
            Object c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048a));
            interfaceC3048a.mo12187I(c53498u);
            objMo12199O = c53498u;
        }
        final InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O).getCoroutineScope();
        C28657l c28657l = new C28657l();
        interfaceC3048a.mo12271u(-896499545);
        boolean z14 = true;
        boolean zMo12203Q = ((((i14 & 112) ^ 48) > 32 && interfaceC3048a.mo12268t(onGranted)) || (i14 & 48) == 32) | interfaceC3048a.mo12203Q(context) | interfaceC3048a.mo12203Q(coroutineScope);
        if ((((i14 & 14) ^ 6) <= 4 || !interfaceC3048a.mo12268t(snackbarHostState)) && (i14 & 6) != 4) {
            z14 = false;
        }
        boolean z15 = zMo12203Q | z14;
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (z15 || objMo12199O2 == companion.m12453a()) {
            objMo12199O2 = new Function1() { // from class: is1.p
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C35504q.m106044g(onGranted, context, coroutineScope, snackbarHostState, ((Boolean) obj).booleanValue());
                }
            };
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        interfaceC3048a.mo12262r();
        C21024h<String, Boolean> c21024hM61603a = C21019c.m61603a(c28657l, (Function1) objMo12199O2, interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return c21024hM61603a;
    }

    @NotNull
    /* renamed from: h */
    public final C21024h<String[], List<Uri>> m106048h(@NotNull C2749h3 snackbarHostState, int i14, @NotNull Function1<? super List<AttachmentUploadRequest>, Unit> onAttachmentsSelected, InterfaceC3048a interfaceC3048a, int i15) {
        Intrinsics.checkNotNullParameter(snackbarHostState, "snackbarHostState");
        Intrinsics.checkNotNullParameter(onAttachmentsSelected, "onAttachmentsSelected");
        interfaceC3048a.mo12271u(-226427183);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-226427183, i15, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.attachments.AddAttachmentLaunchers.getDocumentLauncher (AddAttachmentLaunchers.kt:68)");
        }
        C21024h<String[], List<Uri>> c21024hM106051l = m106051l(i14 == 1 ? m106054p(new C28650e()) : new C28651f(), snackbarHostState, onAttachmentsSelected, interfaceC3048a, ((i15 << 3) & 112) | (i15 & 896) | (i15 & 7168));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return c21024hM106051l;
    }

    @NotNull
    /* renamed from: i */
    public final C21024h<C26147e, List<Uri>> m106049i(@NotNull C2749h3 snackbarHostState, int i14, @NotNull Function1<? super List<AttachmentUploadRequest>, Unit> onAttachmentsSelected, InterfaceC3048a interfaceC3048a, int i15) {
        Intrinsics.checkNotNullParameter(snackbarHostState, "snackbarHostState");
        Intrinsics.checkNotNullParameter(onAttachmentsSelected, "onAttachmentsSelected");
        interfaceC3048a.mo12271u(-1033795976);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1033795976, i15, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.attachments.AddAttachmentLaunchers.getMediaLauncher (AddAttachmentLaunchers.kt:84)");
        }
        C21024h<C26147e, List<Uri>> c21024hM106051l = m106051l(i14 == 1 ? m106054p(new C28655j()) : new C28653h(i14), snackbarHostState, onAttachmentsSelected, interfaceC3048a, (i15 & 7168) | ((i15 << 3) & 112) | (i15 & 896));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return c21024hM106051l;
    }

    @NotNull
    /* renamed from: j */
    public final C21024h<Uri, Boolean> m106050j(@NotNull final Function1<? super List<AttachmentUploadRequest>, Unit> onAttachmentsSelected, @NotNull final Function0<? extends Uri> getStorageUri, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(onAttachmentsSelected, "onAttachmentsSelected");
        Intrinsics.checkNotNullParameter(getStorageUri, "getStorageUri");
        interfaceC3048a.mo12271u(-736004224);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-736004224, i14, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.attachments.AddAttachmentLaunchers.getTakePhotoLauncher (AddAttachmentLaunchers.kt:45)");
        }
        final ContentResolver contentResolver = ((Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).getContentResolver();
        C28660o c28660o = new C28660o();
        interfaceC3048a.mo12271u(-804147351);
        boolean z14 = true;
        boolean z15 = (((i14 & 112) ^ 48) > 32 && interfaceC3048a.mo12268t(getStorageUri)) || (i14 & 48) == 32;
        if ((((i14 & 14) ^ 6) <= 4 || !interfaceC3048a.mo12268t(onAttachmentsSelected)) && (i14 & 6) != 4) {
            z14 = false;
        }
        boolean zMo12203Q = z15 | z14 | interfaceC3048a.mo12203Q(contentResolver);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function1() { // from class: is1.n
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C35504q.m106045k(getStorageUri, onAttachmentsSelected, contentResolver, ((Boolean) obj).booleanValue());
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        C21024h<Uri, Boolean> c21024hM61603a = C21019c.m61603a(c28660o, (Function1) objMo12199O, interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return c21024hM61603a;
    }

    /* renamed from: l */
    public final <I> C21024h<I, List<Uri>> m106051l(AbstractC28646a<I, List<Uri>> abstractC28646a, final C2749h3 c2749h3, final Function1<? super List<AttachmentUploadRequest>, Unit> function1, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1773969389);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1773969389, i14, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.attachments.AddAttachmentLaunchers.rememberAttachmentLauncher (AddAttachmentLaunchers.kt:99)");
        }
        final Context context = (Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
        Object objMo12199O = interfaceC3048a.mo12199O();
        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
        if (objMo12199O == companion.m12453a()) {
            Object c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048a));
            interfaceC3048a.mo12187I(c53498u);
            objMo12199O = c53498u;
        }
        final InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O).getCoroutineScope();
        interfaceC3048a.mo12271u(-1981923376);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(context) | interfaceC3048a.mo12203Q(coroutineScope) | ((((i14 & 112) ^ 48) > 32 && interfaceC3048a.mo12268t(c2749h3)) || (i14 & 48) == 32) | ((((i14 & 896) ^ 384) > 256 && interfaceC3048a.mo12268t(function1)) || (i14 & 384) == 256);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
            objMo12199O2 = new Function1() { // from class: is1.o
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C35504q.m106046m(coroutineScope, function1, context, c2749h3, (List) obj);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        interfaceC3048a.mo12262r();
        C21024h<I, List<Uri>> c21024hM61603a = C21019c.m61603a(abstractC28646a, (Function1) objMo12199O2, interfaceC3048a, i14 & 14);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return c21024hM61603a;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m106052n(android.content.Context r10, androidx.compose.material.C2749h3 r11, kotlin.coroutines.Continuation<? super kotlin.Unit> r12) {
        /*
            r9 = this;
            boolean r0 = r12 instanceof kotlin.C35504q.d
            if (r0 == 0) goto L14
            r0 = r12
            is1.q$d r0 = (kotlin.C35504q.d) r0
            int r1 = r0.f135670g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.f135670g = r1
        L12:
            r5 = r0
            goto L1a
        L14:
            is1.q$d r0 = new is1.q$d
            r0.<init>(r12)
            goto L12
        L1a:
            java.lang.Object r9 = r5.f135668e
            java.lang.Object r12 = du3.C23268a.m68194g()
            int r0 = r5.f135670g
            r8 = 1
            if (r0 == 0) goto L37
            if (r0 != r8) goto L2f
            java.lang.Object r10 = r5.f135667d
            android.content.Context r10 = (android.content.Context) r10
            kotlin.ResultKt.m122984b(r9)
            goto L6a
        L2f:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L37:
            kotlin.ResultKt.m122984b(r9)
            int r9 = com.p063eg.shareduicomponents.communicationcenter.C9130R.string.conversation_attachment_camera_permission_denied_error
            android.content.pm.PackageManager r0 = r10.getPackageManager()
            android.content.pm.ApplicationInfo r1 = r10.getApplicationInfo()
            java.lang.CharSequence r0 = r0.getApplicationLabel(r1)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r2 = r10.getString(r9, r0)
            java.lang.String r9 = "getString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r9)
            int r9 = com.p063eg.shareduicomponents.communicationcenter.C9130R.string.conversation_attachment_camera_permission_denied_action
            java.lang.String r3 = r10.getString(r9)
            r5.f135667d = r10
            r5.f135670g = r8
            r4 = 0
            r6 = 4
            r7 = 0
            r1 = r11
            java.lang.Object r9 = androidx.compose.material.C2749h3.m10859e(r1, r2, r3, r4, r5, r6, r7)
            if (r9 != r12) goto L6a
            return r12
        L6a:
            androidx.compose.material.i3 r9 = (androidx.compose.material.EnumC2754i3) r9
            int[] r11 = kotlin.C35504q.a.f135657a
            int r9 = r9.ordinal()
            r9 = r11[r9]
            if (r9 == r8) goto L80
            r10 = 2
            if (r9 != r10) goto L7a
            goto L95
        L7a:
            kotlin.NoWhenBranchMatchedException r9 = new kotlin.NoWhenBranchMatchedException
            r9.<init>()
            throw r9
        L80:
            android.content.Intent r9 = new android.content.Intent
            java.lang.String r11 = r10.getPackageName()
            r12 = 0
            java.lang.String r0 = "package"
            android.net.Uri r11 = android.net.Uri.fromParts(r0, r11, r12)
            java.lang.String r12 = "android.settings.APPLICATION_DETAILS_SETTINGS"
            r9.<init>(r12, r11)
            r10.startActivity(r9)
        L95:
            kotlin.Unit r9 = kotlin.Unit.f159932a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C35504q.m106052n(android.content.Context, androidx.compose.material.h3, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: o */
    public final Object m106053o(Context context, boolean z14, List<String> list, C2749h3 c2749h3, boolean z15, Continuation<? super Unit> continuation) {
        String string;
        if (list.size() == 1) {
            string = context.getString(z15 ? C9130R.string.conversation_attachment_img_size_error : C9130R.string.conversation_attachment_file_size_error);
        } else if (z14) {
            string = context.getString(C9130R.string.conversation_attachment_size_error_named, ListFormatter.getInstance().format(list));
        } else {
            string = context.getString(z15 ? C9130R.string.conversation_attachment_img_size_error_all : C9130R.string.conversation_attachment_file_size_error_all);
        }
        String str = string;
        Intrinsics.m123812g(str);
        Object objM10859e = C2749h3.m10859e(c2749h3, str, null, (!z14 || list.size() <= 1) ? EnumC2739f3.Short : EnumC2739f3.Long, continuation, 2, null);
        return objM10859e == C23268a.m68194g() ? objM10859e : Unit.f159932a;
    }

    /* renamed from: p */
    public final <I> AbstractC28646a<I, List<Uri>> m106054p(AbstractC28646a<I, Uri> abstractC28646a) {
        return new e(abstractC28646a);
    }
}

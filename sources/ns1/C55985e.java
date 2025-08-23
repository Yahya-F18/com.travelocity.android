package ns1;

import android.content.Context;
import android.net.Uri;
import androidx.compose.material.C2749h3;
import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.reviews.ReviewsScreenConstantsKt;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.communicationcenter.C9130R;
import du3.C23268a;
import gu3.C30750c;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.p385io.CloseableKt;
import kotlin.text.C41405k;
import kotlin.text.StringsKt;
import ns1.C55985e;
import org.jetbrains.annotations.NotNull;
import ps1.AbstractC60918b;
import ps1.PdfPageData;
import qs1.FileUploadModel;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import yr1.InterfaceC85988a;

/* compiled from: AttachmentDetailViewModel.kt */
@Metadata(m122959d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001:\u0001?B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JK\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0018\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\f0\u000e¢\u0006\u0004\b\u0011\u0010\u0012J9\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u000b2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\f0\u000e¢\u0006\u0004\b\u0015\u0010\u0016J9\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\f0\u000e¢\u0006\u0004\b\u0019\u0010\u001aJ \u0010\u001c\u001a\u00020\u001b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\u001c\u0010\u001dJ?\u0010 \u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u00062\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\f0\u000e2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\f0\u000eH\u0002¢\u0006\u0004\b \u0010!R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00170$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u001d\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00170(8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R \u00101\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020/0.0$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010&R#\u00104\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020/0.0(8\u0006¢\u0006\f\n\u0004\b2\u0010*\u001a\u0004\b3\u0010,R\u001a\u00106\u001a\b\u0012\u0004\u0012\u00020\u00170$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u0010&R\u001d\u00109\u001a\b\u0012\u0004\u0012\u00020\u00170(8\u0006¢\u0006\f\n\u0004\b7\u0010*\u001a\u0004\b8\u0010,R \u0010>\u001a\u000e\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020\u001b0:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=¨\u0006@"}, m122960d2 = {"Lns1/e;", "Landroidx/lifecycle/d1;", "Lyr1/a;", "downloadAttachmentService", "<init>", "(Lyr1/a;)V", "Lps1/b;", "attachmentListItem", "Landroid/content/Context;", "context", "Lkotlin/Function2;", "Landroid/net/Uri;", "", "onSuccess", "Lkotlin/Function1;", "Lns1/e$a;", "onError", "F3", "(Lps1/b;Landroid/content/Context;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)V", "destinationUri", "onResult", "C3", "(Lps1/b;Landroid/content/Context;Landroid/net/Uri;Lkotlin/jvm/functions/Function1;)V", "", "isSupported", "I3", "(ZLandroid/content/Context;Lps1/b;Lkotlin/jvm/functions/Function1;)V", "Lns1/o;", "z3", "(Landroid/content/Context;Lps1/b;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "attachment", "Ljava/io/File;", "x3", "(Lps1/b;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "d", "Lyr1/a;", "Law3/e0;", "e", "Law3/e0;", "_isLoadingVisible", "Law3/s0;", PhoneLaunchActivity.TAG, "Law3/s0;", "B3", "()Law3/s0;", "isLoadingVisible", "", "Lps1/f;", "g", "_pdfPages", "h", "y3", "pdfPages", "i", "_showMetadata", "j", "A3", "showMetadata", "", "", "k", "Ljava/util/Map;", "pdfRendererCache", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ns1.e */
/* loaded from: classes18.dex */
public final class C55985e extends AbstractC4086d1 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC85988a downloadAttachmentService;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<Boolean> _isLoadingVisible;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<Boolean> isLoadingVisible;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<List<PdfPageData>> _pdfPages;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<List<PdfPageData>> pdfPages;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<Boolean> _showMetadata;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<Boolean> showMetadata;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final Map<String, C55995o> pdfRendererCache;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: AttachmentDetailViewModel.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0013\b\u0002\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015¨\u0006\u0016"}, m122960d2 = {"Lns1/e$a;", "", "", "messageResId", "<init>", "(Ljava/lang/String;II)V", "Lxv3/o0;", "coroutineScope", "Landroidx/compose/material/h3;", "snackbarHostState", "Landroid/content/Context;", "context", "", "i", "(Lxv3/o0;Landroidx/compose/material/h3;Landroid/content/Context;)V", "d", "I", "b", "()I", "e", PhoneLaunchActivity.TAG, "g", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ns1.e$a */
    public static final class a {

        /* renamed from: e */
        public static final a f222177e = new a("GENERIC", 0, C9130R.string.conversation_attachment_download_generic_error);

        /* renamed from: f */
        public static final a f222178f = new a("NETWORK", 1, C9130R.string.conversation_attachment_download_network_error);

        /* renamed from: g */
        public static final a f222179g = new a(ReviewsScreenConstantsKt.OFFER_MESSAGE_THEME_SUCCESS, 2, C9130R.string.conversation_attachment_download_success);

        /* renamed from: h */
        public static final /* synthetic */ a[] f222180h;

        /* renamed from: i */
        public static final /* synthetic */ EnumEntries f222181i;

        /* renamed from: d, reason: from kotlin metadata */
        public final int messageResId;

        /* compiled from: AttachmentDetailViewModel.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.communicationcenter.legacy.viewmodel.AttachmentDetailViewModel$DownloadState$showSnackbar$1", m123675f = "AttachmentDetailViewModel.kt", m123676l = {170}, m123677m = "invokeSuspend")
        /* renamed from: ns1.e$a$a, reason: collision with other inner class name */
        public static final class C90014a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f222183d;

            /* renamed from: e */
            public final /* synthetic */ C2749h3 f222184e;

            /* renamed from: f */
            public final /* synthetic */ Context f222185f;

            /* renamed from: g */
            public final /* synthetic */ a f222186g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C90014a(C2749h3 c2749h3, Context context, a aVar, Continuation<? super C90014a> continuation) {
                super(2, continuation);
                this.f222184e = c2749h3;
                this.f222185f = context;
                this.f222186g = aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C90014a(this.f222184e, this.f222185f, this.f222186g, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f222183d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    C2749h3 c2749h3 = this.f222184e;
                    String string = this.f222185f.getString(this.f222186g.getMessageResId());
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    this.f222183d = 1;
                    if (C2749h3.m10859e(c2749h3, string, null, null, this, 6, null) == objM68194g) {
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
                return ((C90014a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        static {
            a[] aVarArrM174726a = m174726a();
            f222180h = aVarArrM174726a;
            f222181i = EnumEntriesKt.m123683a(aVarArrM174726a);
        }

        public a(String str, int i14, int i15) {
            this.messageResId = i15;
        }

        /* renamed from: a */
        public static final /* synthetic */ a[] m174726a() {
            return new a[]{f222177e, f222178f, f222179g};
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) f222180h.clone();
        }

        /* renamed from: b, reason: from getter */
        public final int getMessageResId() {
            return this.messageResId;
        }

        /* renamed from: i */
        public final void m174728i(@NotNull InterfaceC84103o0 coroutineScope, @NotNull C2749h3 snackbarHostState, @NotNull Context context) {
            Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
            Intrinsics.checkNotNullParameter(snackbarHostState, "snackbarHostState");
            Intrinsics.checkNotNullParameter(context, "context");
            C84086k.m264625d(coroutineScope, null, null, new C90014a(snackbarHostState, context, this, null), 3, null);
        }
    }

    /* compiled from: AttachmentDetailViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.communicationcenter.legacy.viewmodel.AttachmentDetailViewModel$downloadAttachmentInternal$1", m123675f = "AttachmentDetailViewModel.kt", m123676l = {139}, m123677m = "invokeSuspend")
    /* renamed from: ns1.e$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public Object f222187d;

        /* renamed from: e */
        public int f222188e;

        /* renamed from: f */
        public final /* synthetic */ Function1<File, Unit> f222189f;

        /* renamed from: g */
        public final /* synthetic */ C55985e f222190g;

        /* renamed from: h */
        public final /* synthetic */ AbstractC60918b f222191h;

        /* renamed from: i */
        public final /* synthetic */ Function1<a, Unit> f222192i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(Function1<? super File, Unit> function1, C55985e c55985e, AbstractC60918b abstractC60918b, Function1<? super a, Unit> function12, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f222189f = function1;
            this.f222190g = c55985e;
            this.f222191h = abstractC60918b;
            this.f222192i = function12;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f222189f, this.f222190g, this.f222191h, this.f222192i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Function1 function1;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f222188e;
            try {
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    Function1<File, Unit> function12 = this.f222189f;
                    InterfaceC85988a interfaceC85988a = this.f222190g.downloadAttachmentService;
                    String strM190294e = this.f222191h.getId();
                    String strM190291b = this.f222191h.getFileName();
                    this.f222187d = function12;
                    this.f222188e = 1;
                    Object objDownloadAttachment = interfaceC85988a.downloadAttachment(strM190294e, strM190291b, this);
                    if (objDownloadAttachment == objM68194g) {
                        return objM68194g;
                    }
                    function1 = function12;
                    obj = objDownloadAttachment;
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    function1 = (Function1) this.f222187d;
                    ResultKt.m122984b(obj);
                }
                function1.invoke(obj);
                this.f222190g._isLoadingVisible.setValue(Boxing.m123669a(false));
            } catch (Throwable th4) {
                this.f222190g._isLoadingVisible.setValue(Boxing.m123669a(false));
                Function1<a, Unit> function13 = this.f222192i;
                String message = th4.getMessage();
                if (message == null) {
                    message = "";
                }
                function13.invoke(C41405k.m130413P(message, "HTTP 408", false, 2, null) ? a.f222178f : a.f222177e);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: AttachmentDetailViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.communicationcenter.legacy.viewmodel.AttachmentDetailViewModel", m123675f = "AttachmentDetailViewModel.kt", m123676l = {Constants.SWIPE_MIN_DISTANCE}, m123677m = "getPdfRenderingService")
    /* renamed from: ns1.e$c */
    public static final class c extends ContinuationImpl {

        /* renamed from: d */
        public Object f222193d;

        /* renamed from: e */
        public Object f222194e;

        /* renamed from: f */
        public Object f222195f;

        /* renamed from: g */
        public /* synthetic */ Object f222196g;

        /* renamed from: i */
        public int f222198i;

        public c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f222196g = obj;
            this.f222198i |= Integer.MIN_VALUE;
            return C55985e.this.m174725z3(null, null, this);
        }
    }

    /* compiled from: AttachmentDetailViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.communicationcenter.legacy.viewmodel.AttachmentDetailViewModel$renderEntirePdf$1", m123675f = "AttachmentDetailViewModel.kt", m123676l = {84, 86}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: ns1.e$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f222199d;

        /* renamed from: f */
        public final /* synthetic */ Context f222201f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC60918b f222202g;

        /* renamed from: h */
        public final /* synthetic */ Function1<a, Unit> f222203h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(Context context, AbstractC60918b abstractC60918b, Function1<? super a, Unit> function1, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f222201f = context;
            this.f222202g = abstractC60918b;
            this.f222203h = function1;
        }

        /* renamed from: w */
        public static final Unit m174731w(C55985e c55985e, PdfPageData pdfPageData) {
            Object value;
            InterfaceC5597e0 interfaceC5597e0 = c55985e._pdfPages;
            do {
                value = interfaceC5597e0.getValue();
            } while (!interfaceC5597e0.compareAndSet(value, CollectionsKt.m123320W0((List) value, pdfPageData)));
            return Unit.f159932a;
        }

        /* renamed from: x */
        public static final Unit m174732x(C55985e c55985e, Throwable th4) {
            c55985e._pdfPages.setValue(C41063f.m123527n());
            c55985e._showMetadata.setValue(Boolean.TRUE);
            return Unit.f159932a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C55985e.this.new d(this.f222201f, this.f222202g, this.f222203h, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x006d, code lost:
        
            if (((ns1.C55995o) r8).m174776e(r5, r6, r7) == r0) goto L20;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r7.f222199d
                r2 = 2
                r3 = 0
                r4 = 1
                if (r1 == 0) goto L22
                if (r1 == r4) goto L1e
                if (r1 != r2) goto L16
                kotlin.ResultKt.m122984b(r8)     // Catch: java.lang.Throwable -> L14
                goto Lb2
            L14:
                r8 = move-exception
                goto L70
            L16:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L1e:
                kotlin.ResultKt.m122984b(r8)     // Catch: java.lang.Throwable -> L14
                goto L4e
            L22:
                kotlin.ResultKt.m122984b(r8)
                ns1.e r8 = ns1.C55985e.this
                aw3.e0 r8 = ns1.C55985e.m174715u3(r8)
                java.lang.Boolean r1 = kotlin.coroutines.jvm.internal.Boxing.m123669a(r4)
                r8.setValue(r1)
                ns1.e r8 = ns1.C55985e.this
                aw3.e0 r8 = ns1.C55985e.m174717w3(r8)
                java.lang.Boolean r1 = kotlin.coroutines.jvm.internal.Boxing.m123669a(r3)
                r8.setValue(r1)
                ns1.e r8 = ns1.C55985e.this     // Catch: java.lang.Throwable -> L14
                android.content.Context r1 = r7.f222201f     // Catch: java.lang.Throwable -> L14
                ps1.b r5 = r7.f222202g     // Catch: java.lang.Throwable -> L14
                r7.f222199d = r4     // Catch: java.lang.Throwable -> L14
                java.lang.Object r8 = ns1.C55985e.m174714t3(r8, r1, r5, r7)     // Catch: java.lang.Throwable -> L14
                if (r8 != r0) goto L4e
                goto L6f
            L4e:
                ns1.e r1 = ns1.C55985e.this     // Catch: java.lang.Throwable -> L14
                ns1.o r8 = (ns1.C55995o) r8     // Catch: java.lang.Throwable -> L14
                aw3.e0 r5 = ns1.C55985e.m174715u3(r1)     // Catch: java.lang.Throwable -> L14
                java.lang.Boolean r6 = kotlin.coroutines.jvm.internal.Boxing.m123669a(r3)     // Catch: java.lang.Throwable -> L14
                r5.setValue(r6)     // Catch: java.lang.Throwable -> L14
                ns1.f r5 = new ns1.f     // Catch: java.lang.Throwable -> L14
                r5.<init>()     // Catch: java.lang.Throwable -> L14
                ns1.g r6 = new ns1.g     // Catch: java.lang.Throwable -> L14
                r6.<init>()     // Catch: java.lang.Throwable -> L14
                r7.f222199d = r2     // Catch: java.lang.Throwable -> L14
                java.lang.Object r7 = r8.m174776e(r5, r6, r7)     // Catch: java.lang.Throwable -> L14
                if (r7 != r0) goto Lb2
            L6f:
                return r0
            L70:
                ns1.e r0 = ns1.C55985e.this
                aw3.e0 r0 = ns1.C55985e.m174715u3(r0)
                java.lang.Boolean r1 = kotlin.coroutines.jvm.internal.Boxing.m123669a(r3)
                r0.setValue(r1)
                ns1.e r0 = ns1.C55985e.this
                aw3.e0 r0 = ns1.C55985e.m174717w3(r0)
                java.lang.Boolean r1 = kotlin.coroutines.jvm.internal.Boxing.m123669a(r4)
                r0.setValue(r1)
                ns1.e r0 = ns1.C55985e.this
                aw3.e0 r0 = ns1.C55985e.m174716v3(r0)
                java.util.List r1 = kotlin.collections.C41063f.m123527n()
                r0.setValue(r1)
                kotlin.jvm.functions.Function1<ns1.e$a, kotlin.Unit> r7 = r7.f222203h
                java.lang.String r8 = r8.getMessage()
                if (r8 != 0) goto La1
                java.lang.String r8 = ""
            La1:
                java.lang.String r0 = "HTTP 408"
                r1 = 0
                boolean r8 = kotlin.text.C41405k.m130413P(r8, r0, r3, r2, r1)
                if (r8 == 0) goto Lad
                ns1.e$a r8 = ns1.C55985e.a.f222178f
                goto Laf
            Lad:
                ns1.e$a r8 = ns1.C55985e.a.f222177e
            Laf:
                r7.invoke(r8)
            Lb2:
                kotlin.Unit r7 = kotlin.Unit.f159932a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: ns1.C55985e.d.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C55985e(@NotNull InterfaceC85988a downloadAttachmentService) {
        Intrinsics.checkNotNullParameter(downloadAttachmentService, "downloadAttachmentService");
        this.downloadAttachmentService = downloadAttachmentService;
        Boolean bool = Boolean.FALSE;
        InterfaceC5597e0<Boolean> interfaceC5597e0M25784a = C5629u0.m25784a(bool);
        this._isLoadingVisible = interfaceC5597e0M25784a;
        this.isLoadingVisible = C5608k.m25678b(interfaceC5597e0M25784a);
        InterfaceC5597e0<List<PdfPageData>> interfaceC5597e0M25784a2 = C5629u0.m25784a(new ArrayList());
        this._pdfPages = interfaceC5597e0M25784a2;
        this.pdfPages = C5608k.m25678b(interfaceC5597e0M25784a2);
        InterfaceC5597e0<Boolean> interfaceC5597e0M25784a3 = C5629u0.m25784a(bool);
        this._showMetadata = interfaceC5597e0M25784a3;
        this.showMetadata = C5608k.m25678b(interfaceC5597e0M25784a3);
        this.pdfRendererCache = new LinkedHashMap();
    }

    /* renamed from: D3 */
    public static final Unit m174705D3(Context context, Uri uri, Function1 function1, File file) throws FileNotFoundException {
        Intrinsics.checkNotNullParameter(file, "file");
        OutputStream outputStreamOpenOutputStream = context.getContentResolver().openOutputStream(uri, "w");
        if (outputStreamOpenOutputStream != null) {
            try {
                outputStreamOpenOutputStream.write(C30750c.m91794f(file));
                Unit unit = Unit.f159932a;
                CloseableKt.m123703a(outputStreamOpenOutputStream, null);
            } finally {
            }
        }
        function1.invoke(a.f222179g);
        return Unit.f159932a;
    }

    /* renamed from: E3 */
    public static final Unit m174706E3(Function1 function1, a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(it);
        return Unit.f159932a;
    }

    /* renamed from: G3 */
    public static final Unit m174707G3(Function2 function2, Context context, AbstractC60918b abstractC60918b, File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        function2.invoke(context, FileUploadModel.INSTANCE.m196110h(context, file, abstractC60918b.getFileName()));
        return Unit.f159932a;
    }

    /* renamed from: H3 */
    public static final Unit m174708H3(Function1 function1, a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(it);
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: A3 */
    public final InterfaceC5625s0<Boolean> m174718A3() {
        return this.showMetadata;
    }

    @NotNull
    /* renamed from: B3 */
    public final InterfaceC5625s0<Boolean> m174719B3() {
        return this.isLoadingVisible;
    }

    /* renamed from: C3 */
    public final void m174720C3(@NotNull AbstractC60918b attachmentListItem, @NotNull final Context context, @NotNull final Uri destinationUri, @NotNull final Function1<? super a, Unit> onResult) {
        Intrinsics.checkNotNullParameter(attachmentListItem, "attachmentListItem");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(destinationUri, "destinationUri");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        m174723x3(attachmentListItem, new Function1() { // from class: ns1.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C55985e.m174705D3(context, destinationUri, onResult, (File) obj);
            }
        }, new Function1() { // from class: ns1.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C55985e.m174706E3(onResult, (C55985e.a) obj);
            }
        });
    }

    /* renamed from: F3 */
    public final void m174721F3(@NotNull final AbstractC60918b attachmentListItem, @NotNull final Context context, @NotNull final Function2<? super Context, ? super Uri, Unit> onSuccess, @NotNull final Function1<? super a, Unit> onError) {
        Intrinsics.checkNotNullParameter(attachmentListItem, "attachmentListItem");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onError, "onError");
        m174723x3(attachmentListItem, new Function1() { // from class: ns1.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C55985e.m174707G3(onSuccess, context, attachmentListItem, (File) obj);
            }
        }, new Function1() { // from class: ns1.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C55985e.m174708H3(onError, (C55985e.a) obj);
            }
        });
    }

    /* renamed from: I3 */
    public final void m174722I3(boolean isSupported, @NotNull Context context, @NotNull AbstractC60918b attachmentListItem, @NotNull Function1<? super a, Unit> onError) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attachmentListItem, "attachmentListItem");
        Intrinsics.checkNotNullParameter(onError, "onError");
        this._pdfPages.setValue(C41063f.m123527n());
        if (!isSupported) {
            this._showMetadata.setValue(Boolean.TRUE);
        } else if (!StringsKt.m130339n0(attachmentListItem.getId())) {
            C84086k.m264625d(C4089e1.m18680a(this), null, null, new d(context, attachmentListItem, onError, null), 3, null);
        } else {
            this._showMetadata.setValue(Boolean.TRUE);
            onError.invoke(a.f222177e);
        }
    }

    /* renamed from: x3 */
    public final void m174723x3(AbstractC60918b attachment, Function1<? super File, Unit> onSuccess, Function1<? super a, Unit> onError) {
        if (StringsKt.m130339n0(attachment.getId())) {
            onError.invoke(a.f222177e);
        } else {
            this._isLoadingVisible.setValue(Boolean.TRUE);
            C84086k.m264625d(C4089e1.m18680a(this), null, null, new b(onSuccess, this, attachment, onError, null), 3, null);
        }
    }

    @NotNull
    /* renamed from: y3 */
    public final InterfaceC5625s0<List<PdfPageData>> m174724y3() {
        return this.pdfPages;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: z3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m174725z3(android.content.Context r7, ps1.AbstractC60918b r8, kotlin.coroutines.Continuation<? super ns1.C55995o> r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof ns1.C55985e.c
            if (r0 == 0) goto L13
            r0 = r9
            ns1.e$c r0 = (ns1.C55985e.c) r0
            int r1 = r0.f222198i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f222198i = r1
            goto L18
        L13:
            ns1.e$c r0 = new ns1.e$c
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.f222196g
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f222198i
            r3 = 1
            if (r2 == 0) goto L41
            if (r2 != r3) goto L39
            java.lang.Object r6 = r0.f222195f
            java.lang.String r6 = (java.lang.String) r6
            java.lang.Object r7 = r0.f222194e
            java.util.Map r7 = (java.util.Map) r7
            java.lang.Object r8 = r0.f222193d
            android.content.Context r8 = (android.content.Context) r8
            kotlin.ResultKt.m122984b(r9)
            r5 = r9
            r9 = r7
            r7 = r8
            r8 = r5
            goto L6b
        L39:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L41:
            kotlin.ResultKt.m122984b(r9)
            java.util.Map<java.lang.String, ns1.o> r9 = r6.pdfRendererCache
            java.lang.String r2 = r8.getId()
            java.lang.Object r4 = r9.get(r2)
            if (r4 != 0) goto L76
            yr1.a r6 = r6.downloadAttachmentService
            java.lang.String r4 = r8.getId()
            java.lang.String r8 = r8.getFileName()
            r0.f222193d = r7
            r0.f222194e = r9
            r0.f222195f = r2
            r0.f222198i = r3
            java.lang.Object r6 = r6.downloadAttachment(r4, r8, r0)
            if (r6 != r1) goto L69
            return r1
        L69:
            r8 = r6
            r6 = r2
        L6b:
            java.io.File r8 = (java.io.File) r8
            ns1.o r0 = new ns1.o
            r0.<init>(r8, r7)
            r9.put(r6, r0)
            return r0
        L76:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: ns1.C55985e.m174725z3(android.content.Context, ps1.b, kotlin.coroutines.Continuation):java.lang.Object");
    }
}

package ns1;

import androidx.compose.material.C2749h3;
import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import org.jetbrains.annotations.NotNull;
import ps1.AbstractC60917a;
import ps1.AttachmentUploadRequest;
import ps1.AttachmentUploadResponse;
import qs1.FileUploadModel;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import yr1.InterfaceC85990c;

/* compiled from: AttachmentUploadViewModel.kt */
@Metadata(m122959d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0001\u0018\u0000 92\u00020\u0001:\u0002:;B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\r\u001a\u00020\u000b2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0015J/\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u00072\u0016\u0010\u0018\u001a\u0012\u0012\b\u0012\u00060\u0016j\u0002`\u0017\u0012\u0004\u0012\u00020\u000b0\tH\u0002¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR \u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00060\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR#\u0010&\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00060!8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R \u0010)\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020'0\u00060\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010\u001fR#\u0010,\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020'0\u00060!8\u0006¢\u0006\f\n\u0004\b*\u0010#\u001a\u0004\b+\u0010%R \u00102\u001a\b\u0012\u0004\u0012\u00020\u00130-8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R \u00105\u001a\b\u0012\u0004\u0012\u00020\u00130-8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b3\u0010/\u001a\u0004\b4\u00101R \u00108\u001a\b\u0012\u0004\u0012\u00020\u00130-8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b6\u0010/\u001a\u0004\b7\u00101¨\u0006<"}, m122960d2 = {"Lns1/i;", "Landroidx/lifecycle/d1;", "Lyr1/c;", "uploadAttachmentService", "<init>", "(Lyr1/c;)V", "", "Lps1/d;", "attachments", "Lkotlin/Function1;", "Lns1/i$b;", "", "onUploadError", "A3", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;)V", "s3", "()V", "Lps1/a;", "attachment", "", "y3", "(Lps1/a;)Z", "Ljava/lang/Exception;", "Lkotlin/Exception;", "onError", "z3", "(Lps1/d;Lkotlin/jvm/functions/Function1;)V", "d", "Lyr1/c;", "Law3/e0;", "e", "Law3/e0;", "_attachmentUploadState", "Law3/s0;", PhoneLaunchActivity.TAG, "Law3/s0;", "t3", "()Law3/s0;", "attachmentUploadState", "Lps1/e;", "g", "_validAttachments", "h", "w3", "validAttachments", "Law3/i;", "i", "Law3/i;", "x3", "()Law3/i;", "isAttachmentsLoading", "j", "u3", "canAddAttachments", "k", "v3", "canSendAttachments", "l", "b", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ns1.i */
/* loaded from: classes18.dex */
public final class C55989i extends AbstractC4086d1 {

    /* renamed from: m */
    public static final int f222208m = 8;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC85990c uploadAttachmentService;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<List<AbstractC60917a>> _attachmentUploadState;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<List<AbstractC60917a>> attachmentUploadState;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<List<AttachmentUploadResponse>> _validAttachments;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<List<AttachmentUploadResponse>> validAttachments;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5604i<Boolean> isAttachmentsLoading;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5604i<Boolean> canAddAttachments;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5604i<Boolean> canSendAttachments;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: AttachmentUploadViewModel.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, m122960d2 = {"Lns1/i$b;", "", "<init>", "(Ljava/lang/String;I)V", "Lxv3/o0;", "coroutineScope", "Landroidx/compose/material/h3;", "snackbarHostState", "Lqs1/r;", "fileUploadModel", "", "b", "(Lxv3/o0;Landroidx/compose/material/h3;Lqs1/r;)V", "d", "e", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ns1.i$b */
    public static final class b {

        /* renamed from: d */
        public static final b f222217d = new b("NETWORK", 0);

        /* renamed from: e */
        public static final b f222218e = new b("GENERIC", 1);

        /* renamed from: f */
        public static final /* synthetic */ b[] f222219f;

        /* renamed from: g */
        public static final /* synthetic */ EnumEntries f222220g;

        /* compiled from: AttachmentUploadViewModel.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.communicationcenter.legacy.viewmodel.AttachmentUploadViewModel$ErrorType$showSnackbar$1", m123675f = "AttachmentUploadViewModel.kt", m123676l = {105}, m123677m = "invokeSuspend")
        /* renamed from: ns1.i$b$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f222221d;

            /* renamed from: e */
            public final /* synthetic */ C2749h3 f222222e;

            /* renamed from: f */
            public final /* synthetic */ b f222223f;

            /* renamed from: g */
            public final /* synthetic */ FileUploadModel f222224g;

            /* compiled from: AttachmentUploadViewModel.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            /* renamed from: ns1.i$b$a$a, reason: collision with other inner class name */
            public /* synthetic */ class C90015a {

                /* renamed from: a */
                public static final /* synthetic */ int[] f222225a;

                static {
                    int[] iArr = new int[b.values().length];
                    try {
                        iArr[b.f222217d.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[b.f222218e.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    f222225a = iArr;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C2749h3 c2749h3, b bVar, FileUploadModel fileUploadModel, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f222222e = c2749h3;
                this.f222223f = bVar;
                this.f222224g = fileUploadModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f222222e, this.f222223f, this.f222224g, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                String networkErrorMessage;
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f222221d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    C2749h3 c2749h3 = this.f222222e;
                    int i15 = C90015a.f222225a[this.f222223f.ordinal()];
                    if (i15 == 1) {
                        networkErrorMessage = this.f222224g.getNetworkErrorMessage();
                    } else {
                        if (i15 != 2) {
                            throw new NoWhenBranchMatchedException();
                        }
                        networkErrorMessage = this.f222224g.getGenericErrorMessage();
                    }
                    this.f222221d = 1;
                    if (C2749h3.m10859e(c2749h3, networkErrorMessage, null, null, this, 6, null) == objM68194g) {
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
                return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        static {
            b[] bVarArrM174747a = m174747a();
            f222219f = bVarArrM174747a;
            f222220g = EnumEntriesKt.m123683a(bVarArrM174747a);
        }

        public b(String str, int i14) {
        }

        /* renamed from: a */
        public static final /* synthetic */ b[] m174747a() {
            return new b[]{f222217d, f222218e};
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) f222219f.clone();
        }

        /* renamed from: b */
        public final void m174748b(@NotNull InterfaceC84103o0 coroutineScope, @NotNull C2749h3 snackbarHostState, @NotNull FileUploadModel fileUploadModel) {
            Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
            Intrinsics.checkNotNullParameter(snackbarHostState, "snackbarHostState");
            Intrinsics.checkNotNullParameter(fileUploadModel, "fileUploadModel");
            C84086k.m264625d(coroutineScope, null, null, new a(snackbarHostState, this, fileUploadModel, null), 3, null);
        }
    }

    /* compiled from: AttachmentUploadViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u00052\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"", "Lps1/a;", "uploadedAttachments", "Lps1/e;", "availableAttachments", "", "<anonymous>", "(Ljava/util/List;Ljava/util/List;)Z"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.communicationcenter.legacy.viewmodel.AttachmentUploadViewModel$canAddAttachments$1", m123675f = "AttachmentUploadViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: ns1.i$c */
    public static final class c extends SuspendLambda implements Function3<List<? extends AbstractC60917a>, List<? extends AttachmentUploadResponse>, Continuation<? super Boolean>, Object> {

        /* renamed from: d */
        public int f222226d;

        /* renamed from: e */
        public /* synthetic */ Object f222227e;

        /* renamed from: f */
        public /* synthetic */ Object f222228f;

        public c(Continuation<? super c> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f222226d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            List list = (List) this.f222227e;
            return Boxing.m123669a(list.size() < 10 && list.size() == ((List) this.f222228f).size());
        }

        @Override // kotlin.jvm.functions.Function3
        /* renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(List<? extends AbstractC60917a> list, List<AttachmentUploadResponse> list2, Continuation<? super Boolean> continuation) {
            c cVar = new c(continuation);
            cVar.f222227e = list;
            cVar.f222228f = list2;
            return cVar.invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: AttachmentUploadViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u00052\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"", "Lps1/a;", "uploadedAttachments", "Lps1/e;", "availableAttachments", "", "<anonymous>", "(Ljava/util/List;Ljava/util/List;)Z"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.communicationcenter.legacy.viewmodel.AttachmentUploadViewModel$canSendAttachments$1", m123675f = "AttachmentUploadViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: ns1.i$d */
    public static final class d extends SuspendLambda implements Function3<List<? extends AbstractC60917a>, List<? extends AttachmentUploadResponse>, Continuation<? super Boolean>, Object> {

        /* renamed from: d */
        public int f222229d;

        /* renamed from: e */
        public /* synthetic */ Object f222230e;

        /* renamed from: f */
        public /* synthetic */ Object f222231f;

        public d(Continuation<? super d> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f222229d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            List list = (List) this.f222230e;
            return Boxing.m123669a(!list.isEmpty() && list.size() == ((List) this.f222231f).size());
        }

        @Override // kotlin.jvm.functions.Function3
        /* renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(List<? extends AbstractC60917a> list, List<AttachmentUploadResponse> list2, Continuation<? super Boolean> continuation) {
            d dVar = new d(continuation);
            dVar.f222230e = list;
            dVar.f222231f = list2;
            return dVar.invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: AttachmentUploadViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.communicationcenter.legacy.viewmodel.AttachmentUploadViewModel$clearAttachments$1", m123675f = "AttachmentUploadViewModel.kt", m123676l = {47, 48}, m123677m = "invokeSuspend")
    /* renamed from: ns1.i$e */
    public static final class e extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f222232d;

        public e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C55989i.this.new e(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0044, code lost:
        
            if (r5.emit(r1, r4) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r4.f222232d
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.m122984b(r5)
                goto L47
            L12:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L1a:
                kotlin.ResultKt.m122984b(r5)
                goto L34
            L1e:
                kotlin.ResultKt.m122984b(r5)
                ns1.i r5 = ns1.C55989i.this
                aw3.e0 r5 = ns1.C55989i.m174736q3(r5)
                java.util.List r1 = kotlin.collections.C41063f.m123527n()
                r4.f222232d = r3
                java.lang.Object r5 = r5.emit(r1, r4)
                if (r5 != r0) goto L34
                goto L46
            L34:
                ns1.i r5 = ns1.C55989i.this
                aw3.e0 r5 = ns1.C55989i.m174737r3(r5)
                java.util.List r1 = kotlin.collections.C41063f.m123527n()
                r4.f222232d = r2
                java.lang.Object r4 = r5.emit(r1, r4)
                if (r4 != r0) goto L47
            L46:
                return r0
            L47:
                kotlin.Unit r4 = kotlin.Unit.f159932a
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: ns1.C55989i.e.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((e) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: AttachmentUploadViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u00052\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"", "Lps1/a;", "uploadedAttachments", "Lps1/e;", "availableAttachments", "", "<anonymous>", "(Ljava/util/List;Ljava/util/List;)Z"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.communicationcenter.legacy.viewmodel.AttachmentUploadViewModel$isAttachmentsLoading$1", m123675f = "AttachmentUploadViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: ns1.i$f */
    public static final class f extends SuspendLambda implements Function3<List<? extends AbstractC60917a>, List<? extends AttachmentUploadResponse>, Continuation<? super Boolean>, Object> {

        /* renamed from: d */
        public int f222234d;

        /* renamed from: e */
        public /* synthetic */ Object f222235e;

        /* renamed from: f */
        public /* synthetic */ Object f222236f;

        public f(Continuation<? super f> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f222234d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            return Boxing.m123669a(((List) this.f222236f).size() != ((List) this.f222235e).size());
        }

        @Override // kotlin.jvm.functions.Function3
        /* renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(List<? extends AbstractC60917a> list, List<AttachmentUploadResponse> list2, Continuation<? super Boolean> continuation) {
            f fVar = new f(continuation);
            fVar.f222235e = list;
            fVar.f222236f = list2;
            return fVar.invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: AttachmentUploadViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.communicationcenter.legacy.viewmodel.AttachmentUploadViewModel$uploadAttachment$1", m123675f = "AttachmentUploadViewModel.kt", m123676l = {59}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: ns1.i$g */
    public static final class g extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f222237d;

        /* renamed from: f */
        public final /* synthetic */ AttachmentUploadRequest f222239f;

        /* renamed from: g */
        public final /* synthetic */ Function1<Exception, Unit> f222240g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public g(AttachmentUploadRequest attachmentUploadRequest, Function1<? super Exception, Unit> function1, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f222239f = attachmentUploadRequest;
            this.f222240g = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C55989i.this.new g(this.f222239f, this.f222240g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object value;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f222237d;
            try {
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    InterfaceC85990c interfaceC85990c = C55989i.this.uploadAttachmentService;
                    AttachmentUploadRequest attachmentUploadRequest = this.f222239f;
                    this.f222237d = 1;
                    obj = interfaceC85990c.uploadAttachment(attachmentUploadRequest, this);
                    if (obj == objM68194g) {
                        return objM68194g;
                    }
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                }
                AttachmentUploadResponse attachmentUploadResponse = (AttachmentUploadResponse) obj;
                InterfaceC5597e0 interfaceC5597e0 = C55989i.this._attachmentUploadState;
                AttachmentUploadRequest attachmentUploadRequest2 = this.f222239f;
                do {
                    value = interfaceC5597e0.getValue();
                } while (!interfaceC5597e0.compareAndSet(value, CollectionsKt.m123320W0(CollectionsKt.m123316S0((List) value, attachmentUploadRequest2), attachmentUploadResponse)));
                InterfaceC5597e0 interfaceC5597e02 = C55989i.this._validAttachments;
                interfaceC5597e02.setValue(CollectionsKt.m123320W0((Collection) interfaceC5597e02.getValue(), attachmentUploadResponse));
            } catch (Exception e14) {
                this.f222240g.invoke(e14);
                C55989i.this.m174745y3(this.f222239f);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((g) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C55989i(@NotNull InterfaceC85990c uploadAttachmentService) {
        Intrinsics.checkNotNullParameter(uploadAttachmentService, "uploadAttachmentService");
        this.uploadAttachmentService = uploadAttachmentService;
        InterfaceC5597e0<List<AbstractC60917a>> interfaceC5597e0M25784a = C5629u0.m25784a(C41063f.m123527n());
        this._attachmentUploadState = interfaceC5597e0M25784a;
        this.attachmentUploadState = C5608k.m25678b(interfaceC5597e0M25784a);
        InterfaceC5597e0<List<AttachmentUploadResponse>> interfaceC5597e0M25784a2 = C5629u0.m25784a(C41063f.m123527n());
        this._validAttachments = interfaceC5597e0M25784a2;
        this.validAttachments = C5608k.m25678b(interfaceC5597e0M25784a2);
        this.isAttachmentsLoading = C5608k.m25702o(interfaceC5597e0M25784a, interfaceC5597e0M25784a2, new f(null));
        this.canAddAttachments = C5608k.m25702o(interfaceC5597e0M25784a, interfaceC5597e0M25784a2, new c(null));
        this.canSendAttachments = C5608k.m25702o(interfaceC5597e0M25784a, interfaceC5597e0M25784a2, new d(null));
    }

    /* renamed from: B3 */
    public static final Unit m174733B3(Function1 function1, Exception exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        String message = exception.getMessage();
        if (message == null) {
            message = "";
        }
        function1.invoke(C41405k.m130413P(message, "HTTP 408", false, 2, null) ? b.f222217d : b.f222218e);
        return Unit.f159932a;
    }

    /* renamed from: A3 */
    public final void m174738A3(@NotNull List<AttachmentUploadRequest> attachments, @NotNull final Function1<? super b, Unit> onUploadError) {
        Intrinsics.checkNotNullParameter(attachments, "attachments");
        Intrinsics.checkNotNullParameter(onUploadError, "onUploadError");
        Iterator<T> it = attachments.iterator();
        while (it.hasNext()) {
            m174746z3((AttachmentUploadRequest) it.next(), new Function1() { // from class: ns1.h
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C55989i.m174733B3(onUploadError, (Exception) obj);
                }
            });
        }
    }

    /* renamed from: s3 */
    public final void m174739s3() {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new e(null), 3, null);
    }

    @NotNull
    /* renamed from: t3 */
    public final InterfaceC5625s0<List<AbstractC60917a>> m174740t3() {
        return this.attachmentUploadState;
    }

    @NotNull
    /* renamed from: u3 */
    public final InterfaceC5604i<Boolean> m174741u3() {
        return this.canAddAttachments;
    }

    @NotNull
    /* renamed from: v3 */
    public final InterfaceC5604i<Boolean> m174742v3() {
        return this.canSendAttachments;
    }

    @NotNull
    /* renamed from: w3 */
    public final InterfaceC5625s0<List<AttachmentUploadResponse>> m174743w3() {
        return this.validAttachments;
    }

    @NotNull
    /* renamed from: x3 */
    public final InterfaceC5604i<Boolean> m174744x3() {
        return this.isAttachmentsLoading;
    }

    /* renamed from: y3 */
    public final boolean m174745y3(@NotNull AbstractC60917a attachment) {
        List<AttachmentUploadResponse> value;
        ArrayList arrayList;
        List<AbstractC60917a> value2;
        ArrayList arrayList2;
        Intrinsics.checkNotNullParameter(attachment, "attachment");
        if (!this.attachmentUploadState.getValue().contains(attachment)) {
            return false;
        }
        InterfaceC5597e0<List<AttachmentUploadResponse>> interfaceC5597e0 = this._validAttachments;
        do {
            value = interfaceC5597e0.getValue();
            arrayList = new ArrayList();
            for (Object obj : value) {
                if (!Intrinsics.m123810e(((AttachmentUploadResponse) obj).getAttachmentId(), attachment.getAttachmentId())) {
                    arrayList.add(obj);
                }
            }
        } while (!interfaceC5597e0.compareAndSet(value, arrayList));
        InterfaceC5597e0<List<AbstractC60917a>> interfaceC5597e02 = this._attachmentUploadState;
        do {
            value2 = interfaceC5597e02.getValue();
            arrayList2 = new ArrayList();
            for (Object obj2 : value2) {
                if (!Intrinsics.m123810e(((AbstractC60917a) obj2).getAttachmentId(), attachment.getAttachmentId())) {
                    arrayList2.add(obj2);
                }
            }
        } while (!interfaceC5597e02.compareAndSet(value2, arrayList2));
        return true;
    }

    /* renamed from: z3 */
    public final void m174746z3(AttachmentUploadRequest attachment, Function1<? super Exception, Unit> onError) {
        InterfaceC5597e0<List<AbstractC60917a>> interfaceC5597e0 = this._attachmentUploadState;
        interfaceC5597e0.setValue(CollectionsKt.m123320W0(interfaceC5597e0.getValue(), attachment));
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new g(attachment, onError, null), 3, null);
    }
}

package ns1;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.pdf.PdfRenderer;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import du3.C23268a;
import gu3.C30752e;
import iw3.C35705g;
import iw3.InterfaceC35699a;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import ps1.PdfPageData;
import xv3.C84060e1;
import xv3.C84078i;
import xv3.InterfaceC84103o0;

/* compiled from: PdfRenderingService.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0003\b\u0001\u0018\u0000 \u000e2\u00020\u0001:\u0001\u0016B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J8\u0010\u000e\u001a\u00020\n2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\n0\bH\u0086@¢\u0006\u0004\b\u000e\u0010\u000fJ \u0010\u0014\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0082@¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\t0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001f¨\u0006!"}, m122960d2 = {"Lns1/o;", "", "Ljava/io/File;", "sourceFile", "Landroid/content/Context;", "context", "<init>", "(Ljava/io/File;Landroid/content/Context;)V", "Lkotlin/Function1;", "Lps1/f;", "", "onPageSuccess", "", "onError", "e", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/graphics/pdf/PdfRenderer;", "renderer", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "d", "(Landroid/graphics/pdf/PdfRenderer;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/io/File;", "b", "Landroid/content/Context;", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "filePrefix", "", "Ljava/util/List;", "pdfPagesCache", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ns1.o */
/* loaded from: classes18.dex */
public final class C55995o {

    /* renamed from: f */
    public static final int f222273f = 8;

    /* renamed from: g */
    @NotNull
    public static final InterfaceC35699a f222274g = C35705g.m106817b(false, 1, null);

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final File sourceFile;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final String filePrefix;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final List<PdfPageData> pdfPagesCache;

    /* compiled from: PdfRenderingService.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "Lps1/f;", "<anonymous>", "(Lxv3/o0;)Lps1/f;"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.communicationcenter.legacy.viewmodel.PdfRenderingService$renderPage$2", m123675f = "PdfRenderingService.kt", m123676l = {77}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: ns1.o$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super PdfPageData>, Object> {

        /* renamed from: d */
        public Object f222279d;

        /* renamed from: e */
        public Object f222280e;

        /* renamed from: f */
        public Object f222281f;

        /* renamed from: g */
        public int f222282g;

        /* renamed from: h */
        public int f222283h;

        /* renamed from: i */
        public final /* synthetic */ PdfRenderer f222284i;

        /* renamed from: j */
        public final /* synthetic */ int f222285j;

        /* renamed from: k */
        public final /* synthetic */ C55995o f222286k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(PdfRenderer pdfRenderer, int i14, C55995o c55995o, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f222284i = pdfRenderer;
            this.f222285j = i14;
            this.f222286k = c55995o;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f222284i, this.f222285j, this.f222286k, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            PdfRenderer pdfRenderer;
            InterfaceC35699a interfaceC35699a;
            int i14;
            C55995o c55995o;
            Object objM68194g = C23268a.m68194g();
            int i15 = this.f222283h;
            if (i15 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC35699a interfaceC35699a2 = C55995o.f222274g;
                pdfRenderer = this.f222284i;
                int i16 = this.f222285j;
                C55995o c55995o2 = this.f222286k;
                this.f222279d = interfaceC35699a2;
                this.f222280e = pdfRenderer;
                this.f222281f = c55995o2;
                this.f222282g = i16;
                this.f222283h = 1;
                if (interfaceC35699a2.mo106785d(null, this) == objM68194g) {
                    return objM68194g;
                }
                interfaceC35699a = interfaceC35699a2;
                i14 = i16;
                c55995o = c55995o2;
            } else {
                if (i15 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i14 = this.f222282g;
                c55995o = (C55995o) this.f222281f;
                pdfRenderer = (PdfRenderer) this.f222280e;
                interfaceC35699a = (InterfaceC35699a) this.f222279d;
                ResultKt.m122984b(obj);
            }
            try {
                PdfRenderer.Page pageOpenPage = pdfRenderer.openPage(i14);
                try {
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(pageOpenPage.getWidth(), pageOpenPage.getHeight(), Bitmap.Config.ARGB_8888);
                    pageOpenPage.render(bitmapCreateBitmap, null, null, 1);
                    Unit unit = Unit.f159932a;
                    PdfPageData pdfPageData = new PdfPageData(i14, bitmapCreateBitmap, c55995o.filePrefix + "-page-" + i14, c55995o.context);
                    AutoCloseableKt.m123760a(pageOpenPage, null);
                    return pdfPageData;
                } finally {
                }
            } finally {
                interfaceC35699a.mo106786e(null);
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super PdfPageData> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PdfRenderingService.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.communicationcenter.legacy.viewmodel.PdfRenderingService", m123675f = "PdfRenderingService.kt", m123676l = {31}, m123677m = "renderPdf")
    /* renamed from: ns1.o$c */
    public static final class c extends ContinuationImpl {

        /* renamed from: d */
        public Object f222287d;

        /* renamed from: e */
        public Object f222288e;

        /* renamed from: f */
        public Object f222289f;

        /* renamed from: g */
        public Object f222290g;

        /* renamed from: h */
        public Object f222291h;

        /* renamed from: i */
        public Object f222292i;

        /* renamed from: j */
        public Object f222293j;

        /* renamed from: k */
        public int f222294k;

        /* renamed from: l */
        public int f222295l;

        /* renamed from: m */
        public /* synthetic */ Object f222296m;

        /* renamed from: o */
        public int f222298o;

        public c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f222296m = obj;
            this.f222298o |= Integer.MIN_VALUE;
            return C55995o.this.m174776e(null, null, this);
        }
    }

    public C55995o(@NotNull File sourceFile, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(sourceFile, "sourceFile");
        Intrinsics.checkNotNullParameter(context, "context");
        this.sourceFile = sourceFile;
        this.context = context;
        this.filePrefix = C30752e.m91805q(sourceFile);
        this.pdfPagesCache = new ArrayList();
    }

    /* renamed from: d */
    public final Object m174775d(PdfRenderer pdfRenderer, int i14, Continuation<? super PdfPageData> continuation) {
        return this.pdfPagesCache.get(i14).getFileUri() != null ? this.pdfPagesCache.get(i14) : C84078i.m264606g(C84060e1.m264495b(), new b(pdfRenderer, i14, this, null), continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00aa A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v13, types: [java.lang.AutoCloseable] */
    /* JADX WARN: Type inference failed for: r4v2, types: [android.graphics.pdf.PdfRenderer] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v15, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [android.os.ParcelFileDescriptor] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x00c5 -> B:76:0x00ca). Please report as a decompilation issue!!! */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m174776e(@org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super ps1.PdfPageData, kotlin.Unit> r13, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super java.lang.Throwable, kotlin.Unit> r14, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r15) throws java.io.FileNotFoundException {
        /*
            Method dump skipped, instructions count: 262
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ns1.C55995o.m174776e(kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }
}

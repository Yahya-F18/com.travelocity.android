package fz2;

import android.net.Uri;
import aw3.InterfaceC5606j;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.virtualAgent.chatbot.uploadmanager.FileData;
import com.p063eg.shareduicomponents.virtualAgent.chatbot.uploadmanager.FileMetadata;
import com.p063eg.shareduicomponents.virtualAgent.chatbot.uploadmanager.UploadImpl;
import com.p063eg.shareduicomponents.virtualAgent.chatbot.uploadmanager.UploadResponse;
import com.p063eg.shareduicomponents.virtualAgent.chatbot.uploadmanager.UploadStatus;
import com.p063eg.shareduicomponents.virtualAgent.chatbot.uploadmanager.UploadStatusObserver;
import du3.C23268a;
import io.ably.lib.transport.Defaults;
import ix2.AbstractC35723f;
import ix2.AbstractC35730m;
import ix2.ClientSideAttributes;
import ix2.Errors;
import ix2.InterfaceC35731n;
import java.util.Iterator;
import java.util.List;
import k22.AbstractC38623b;
import k22.AttachmentData;
import k22.DownloadStatusObserver;
import k22.InterfaceC38625d;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import ma.AbstractC46506w0;
import md0.VirtualAgentControlAttachmentDataInput;
import md0.VirtualAgentControlMessageInput;
import md0.a35;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import vx2.C78532p0;
import wx2.C81041b;
import wx2.EnumC81040a;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: AttachmentHandler.kt */
@Metadata(m122959d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001c\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J=\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0000¢\u0006\u0004\b\u0016\u0010\u0017JÆ\u0001\u0010*\u001a\u00020\u000e2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182#\b\u0002\u0010 \u001a\u001d\u0012\u0013\u0012\u00110\u001c¢\u0006\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b(\u001f\u0012\u0004\u0012\u00020\u000e0\u001b28\u0010$\u001a4\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b(\"\u0012\u0015\u0012\u0013\u0018\u00010\u0004¢\u0006\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b(#\u0012\u0004\u0012\u00020\u000e0!26\u0010'\u001a2\u0012\u0013\u0012\u00110%¢\u0006\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b(&\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b(\"\u0012\u0004\u0012\u00020\u000e0!2\b\u0010(\u001a\u0004\u0018\u00010\u00042\u0006\u0010)\u001a\u00020\u0014H\u0000¢\u0006\u0004\b*\u0010+J\u0017\u0010-\u001a\u00020,2\u0006\u0010\u0011\u001a\u00020\u0004H\u0000¢\u0006\u0004\b-\u0010.J\u0017\u00100\u001a\u00020/2\u0006\u0010\u0011\u001a\u00020\u0004H\u0000¢\u0006\u0004\b0\u00101J\u001f\u00104\u001a\u00020\u001c2\u0006\u00103\u001a\u0002022\u0006\u0010\"\u001a\u00020\u0004H\u0002¢\u0006\u0004\b4\u00105J\u001f\u00106\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b6\u00107J'\u0010:\u001a\u00020\u000e2\u0006\u0010#\u001a\u0002082\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u00109\u001a\u00020\u0004H\u0002¢\u0006\u0004\b:\u0010;J\u001f\u0010=\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010<\u001a\u00020\u0004H\u0002¢\u0006\u0004\b=\u0010>J-\u0010A\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u00109\u001a\u00020\u00042\f\u0010@\u001a\b\u0012\u0004\u0012\u00020?0\u0018H\u0002¢\u0006\u0004\bA\u0010BJ'\u0010E\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010D\u001a\u00020C2\u0006\u00109\u001a\u00020\u0004H\u0002¢\u0006\u0004\bE\u0010FJ-\u0010H\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u00109\u001a\u00020\u00042\f\u0010G\u001a\b\u0012\u0004\u0012\u00020?0\u0018H\u0002¢\u0006\u0004\bH\u0010BJ\u001f\u0010I\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u00109\u001a\u00020\u0004H\u0002¢\u0006\u0004\bI\u0010>J\u001f\u0010J\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u00109\u001a\u00020\u0004H\u0002¢\u0006\u0004\bJ\u0010>R\u0014\u0010N\u001a\u00020K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u0016\u0010R\u001a\u00020O8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\"\u0010\t\u001a\u00020\b8\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\bS\u0010T\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR\"\u0010\u000b\u001a\u00020\n8\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^R\"\u0010\u0005\u001a\u00020\u00048\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b4\u0010_\u001a\u0004\b`\u0010a\"\u0004\bb\u0010cR\"\u0010\u0006\u001a\u00020\u00048\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b\u0016\u0010_\u001a\u0004\bd\u0010a\"\u0004\be\u0010cR\"\u0010\r\u001a\u00020\f8\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b`\u0010f\u001a\u0004\bg\u0010h\"\u0004\bi\u0010j¨\u0006k"}, m122960d2 = {"Lfz2/a;", "", "<init>", "()V", "", "authToken", "pointOfSale", "baseUrl", "Lk22/d;", "fileManager", "Lfz2/r;", "uriToFileConvertor", "Lxv3/o0;", "scope", "", Defaults.ABLY_VERSION_PARAM, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lk22/d;Lfz2/r;Lxv3/o0;)V", "id", "Lk22/a;", "attachmentData", "Lix2/n;", "tracker", PhoneLaunchActivity.TAG, "(Ljava/lang/String;Lk22/a;Lix2/n;)V", "", "Landroid/net/Uri;", "fileList", "Lkotlin/Function1;", "Lfz2/u;", "Lkotlin/ParameterName;", "name", "outboundMessageElementData", "updateList", "Lkotlin/Function2;", "umid", "status", "updateMessageStatus", "Lmd0/u25;", GrowthMobileProviderImpl.MESSAGE, "sendMessageMutation", "messageId", "tracking", "w", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Ljava/lang/String;Lix2/n;)V", "Lk22/c;", "h", "(Ljava/lang/String;)Lk22/c;", "Lcom/eg/shareduicomponents/virtualAgent/chatbot/uploadmanager/UploadStatusObserver;", "l", "(Ljava/lang/String;)Lcom/eg/shareduicomponents/virtualAgent/chatbot/uploadmanager/UploadStatusObserver;", "Lfz2/q;", "uriData", "e", "(Lfz2/q;Ljava/lang/String;)Lfz2/u;", "r", "(Lk22/a;Lix2/n;)V", "Lcom/eg/shareduicomponents/virtualAgent/chatbot/uploadmanager/UploadStatus;", "fileType", "s", "(Lcom/eg/shareduicomponents/virtualAgent/chatbot/uploadmanager/UploadStatus;Lix2/n;Ljava/lang/String;)V", "attachmentName", "u", "(Lix2/n;Ljava/lang/String;)V", "Lix2/c;", "error", "t", "(Lix2/n;Ljava/lang/String;Ljava/util/List;)V", "Lk22/b;", "downloadObserverState", "n", "(Lix2/n;Lk22/b;Ljava/lang/String;)V", "downloadError", "o", "q", "p", "Lcom/eg/shareduicomponents/virtualAgent/chatbot/uploadmanager/UploadImpl;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lcom/eg/shareduicomponents/virtualAgent/chatbot/uploadmanager/UploadImpl;", "uploadManager", "", "b", "Z", "attachmentHandlerInitialized", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lk22/d;", "i", "()Lk22/d;", "y", "(Lk22/d;)V", "d", "Lfz2/r;", "m", "()Lfz2/r;", "B", "(Lfz2/r;)V", "Ljava/lang/String;", "g", "()Ljava/lang/String;", "x", "(Ljava/lang/String;)V", "j", "z", "Lxv3/o0;", "k", "()Lxv3/o0;", "A", "(Lxv3/o0;)V", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fz2.a */
/* loaded from: classes2.dex */
public final class C28621a {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final UploadImpl uploadManager = new UploadImpl();

    /* renamed from: b, reason: from kotlin metadata */
    public boolean attachmentHandlerInitialized;

    /* renamed from: c, reason: from kotlin metadata */
    public InterfaceC38625d fileManager;

    /* renamed from: d, reason: from kotlin metadata */
    public C28638r uriToFileConvertor;

    /* renamed from: e, reason: from kotlin metadata */
    public String authToken;

    /* renamed from: f, reason: from kotlin metadata */
    public String pointOfSale;

    /* renamed from: g, reason: from kotlin metadata */
    public InterfaceC84103o0 scope;

    /* compiled from: AttachmentHandler.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.virtualAgent.chatbot.util.AttachmentHandler$downloadAttachmentClicked$2", m123675f = "AttachmentHandler.kt", m123676l = {84, 86}, m123677m = "invokeSuspend")
    /* renamed from: fz2.a$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f106228d;

        /* renamed from: f */
        public final /* synthetic */ String f106230f;

        /* renamed from: g */
        public final /* synthetic */ AttachmentData f106231g;

        /* renamed from: h */
        public final /* synthetic */ Ref.ObjectRef<String> f106232h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC35731n f106233i;

        /* renamed from: j */
        public final /* synthetic */ AttachmentData f106234j;

        /* compiled from: AttachmentHandler.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: fz2.a$a$a, reason: collision with other inner class name */
        public static final class C89710a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C28621a f106235d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC35731n f106236e;

            /* renamed from: f */
            public final /* synthetic */ AttachmentData f106237f;

            /* renamed from: g */
            public final /* synthetic */ AttachmentData f106238g;

            public C89710a(C28621a c28621a, InterfaceC35731n interfaceC35731n, AttachmentData attachmentData, AttachmentData attachmentData2) {
                this.f106235d = c28621a;
                this.f106236e = interfaceC35731n;
                this.f106237f = attachmentData;
                this.f106238g = attachmentData2;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC38623b abstractC38623b, Continuation<? super Unit> continuation) {
                this.f106235d.m85222n(this.f106236e, abstractC38623b, this.f106237f.getMediaType());
                if (!Intrinsics.m123810e(abstractC38623b, AbstractC38623b.c.f149381a)) {
                    C81041b.f334779a.m256331f(EnumC81040a.f334775g, "DownloadAttachment", C41077t.m123594n(TuplesKt.m122991a("requestData", String.valueOf(this.f106238g)), TuplesKt.m122991a("responseStatus", String.valueOf(abstractC38623b))));
                }
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, AttachmentData attachmentData, Ref.ObjectRef<String> objectRef, InterfaceC35731n interfaceC35731n, AttachmentData attachmentData2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f106230f = str;
            this.f106231g = attachmentData;
            this.f106232h = objectRef;
            this.f106233i = interfaceC35731n;
            this.f106234j = attachmentData2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C28621a.this.new a(this.f106230f, this.f106231g, this.f106232h, this.f106233i, this.f106234j, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0068, code lost:
        
            if (r8.collect(r1, r7) == r0) goto L15;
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
                int r1 = r7.f106228d
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 == r2) goto L16
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L16:
                kotlin.ResultKt.m122984b(r8)
                goto L6b
            L1a:
                kotlin.ResultKt.m122984b(r8)
                goto L3a
            L1e:
                kotlin.ResultKt.m122984b(r8)
                fz2.a r8 = fz2.C28621a.this
                k22.d r8 = r8.m85217i()
                java.lang.String r1 = r7.f106230f
                k22.a r4 = r7.f106231g
                kotlin.jvm.internal.Ref$ObjectRef<java.lang.String> r5 = r7.f106232h
                T r5 = r5.f160328d
                java.lang.String r5 = (java.lang.String) r5
                r7.f106228d = r3
                java.lang.Object r8 = r8.mo115499f(r1, r4, r5, r7)
                if (r8 != r0) goto L3a
                goto L6a
            L3a:
                fz2.a r8 = fz2.C28621a.this
                ix2.n r1 = r7.f106233i
                k22.b$c r3 = k22.AbstractC38623b.c.f149381a
                k22.a r4 = r7.f106234j
                java.lang.String r4 = r4.getMediaType()
                fz2.C28621a.m85209c(r8, r1, r3, r4)
                fz2.a r8 = fz2.C28621a.this
                java.lang.String r1 = r7.f106230f
                k22.c r8 = r8.m85216h(r1)
                aw3.e0 r8 = r8.m115496a()
                fz2.a$a$a r1 = new fz2.a$a$a
                fz2.a r3 = fz2.C28621a.this
                ix2.n r4 = r7.f106233i
                k22.a r5 = r7.f106234j
                k22.a r6 = r7.f106231g
                r1.<init>(r3, r4, r5, r6)
                r7.f106228d = r2
                java.lang.Object r7 = r8.collect(r1, r7)
                if (r7 != r0) goto L6b
            L6a:
                return r0
            L6b:
                kotlin.KotlinNothingValueException r7 = new kotlin.KotlinNothingValueException
                r7.<init>()
                throw r7
            */
            throw new UnsupportedOperationException("Method not decompiled: fz2.C28621a.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: AttachmentHandler.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.virtualAgent.chatbot.util.AttachmentHandler$initiateFileUpload$2", m123675f = "AttachmentHandler.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: fz2.a$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f106239d;

        /* renamed from: e */
        public /* synthetic */ Object f106240e;

        /* renamed from: f */
        public final /* synthetic */ List<Uri> f106241f;

        /* renamed from: g */
        public final /* synthetic */ String f106242g;

        /* renamed from: h */
        public final /* synthetic */ C28621a f106243h;

        /* renamed from: i */
        public final /* synthetic */ Function1<VacOutboundMessageElementFileData, Unit> f106244i;

        /* renamed from: j */
        public final /* synthetic */ Function2<String, String, Unit> f106245j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC35731n f106246k;

        /* renamed from: l */
        public final /* synthetic */ Function2<VirtualAgentControlMessageInput, String, Unit> f106247l;

        /* compiled from: AttachmentHandler.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.virtualAgent.chatbot.util.AttachmentHandler$initiateFileUpload$2$1$1", m123675f = "AttachmentHandler.kt", m123676l = {WebSocketProtocol.PAYLOAD_SHORT, 131, 132}, m123677m = "invokeSuspend")
        @SourceDebugExtension
        /* renamed from: fz2.a$b$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public Object f106248d;

            /* renamed from: e */
            public Object f106249e;

            /* renamed from: f */
            public int f106250f;

            /* renamed from: g */
            public final /* synthetic */ String f106251g;

            /* renamed from: h */
            public final /* synthetic */ C28621a f106252h;

            /* renamed from: i */
            public final /* synthetic */ Uri f106253i;

            /* renamed from: j */
            public final /* synthetic */ Function1<VacOutboundMessageElementFileData, Unit> f106254j;

            /* renamed from: k */
            public final /* synthetic */ Function2<String, String, Unit> f106255k;

            /* renamed from: l */
            public final /* synthetic */ InterfaceC35731n f106256l;

            /* renamed from: m */
            public final /* synthetic */ Function2<VirtualAgentControlMessageInput, String, Unit> f106257m;

            /* compiled from: AttachmentHandler.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            /* renamed from: fz2.a$b$a$a, reason: collision with other inner class name */
            public static final class C89711a<T> implements InterfaceC5606j {

                /* renamed from: d */
                public final /* synthetic */ String f106258d;

                /* renamed from: e */
                public final /* synthetic */ UriData f106259e;

                /* renamed from: f */
                public final /* synthetic */ C28621a f106260f;

                /* renamed from: g */
                public final /* synthetic */ InterfaceC35731n f106261g;

                /* renamed from: h */
                public final /* synthetic */ Function2<VirtualAgentControlMessageInput, String, Unit> f106262h;

                /* renamed from: i */
                public final /* synthetic */ Function2<String, String, Unit> f106263i;

                /* JADX WARN: Multi-variable type inference failed */
                public C89711a(String str, UriData uriData, C28621a c28621a, InterfaceC35731n interfaceC35731n, Function2<? super VirtualAgentControlMessageInput, ? super String, Unit> function2, Function2<? super String, ? super String, Unit> function22) {
                    this.f106258d = str;
                    this.f106259e = uriData;
                    this.f106260f = c28621a;
                    this.f106261g = interfaceC35731n;
                    this.f106262h = function2;
                    this.f106263i = function22;
                }

                @Override // aw3.InterfaceC5606j
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object emit(UploadStatus uploadStatus, Continuation<? super Unit> continuation) {
                    FileData file_data;
                    if (uploadStatus instanceof UploadStatus.Completed) {
                        UploadStatus.Completed completed = (UploadStatus.Completed) uploadStatus;
                        UploadResponse response = completed.getResponse();
                        FileMetadata file_metadata = (response == null || (file_data = response.getFile_data()) == null) ? null : file_data.getFile_metadata();
                        if (file_metadata != null) {
                            List listM123518e = C41062e.m123518e(new VirtualAgentControlAttachmentDataInput(file_metadata.getContent_type(), file_metadata.getMedia_url(), file_metadata.getName(), file_metadata.getSize(), file_metadata.getId()));
                            AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
                            VirtualAgentControlMessageInput virtualAgentControlMessageInput = new VirtualAgentControlMessageInput(companion.m146519c(listM123518e), null, null, null, null, companion.m146519c(a35.f187617g), null, null, this.f106258d, 222, null);
                            String mimeType = this.f106259e.getMimeType();
                            this.f106260f.m85227s(completed, this.f106261g, mimeType != null ? mimeType : "");
                            this.f106262h.invoke(virtualAgentControlMessageInput, this.f106258d);
                        }
                    } else {
                        String mimeType2 = this.f106259e.getMimeType();
                        this.f106260f.m85227s(uploadStatus, this.f106261g, mimeType2 != null ? mimeType2 : "");
                        this.f106263i.invoke(this.f106258d, C78532p0.f321752a.m246595t());
                    }
                    return Unit.f159932a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(String str, C28621a c28621a, Uri uri, Function1<? super VacOutboundMessageElementFileData, Unit> function1, Function2<? super String, ? super String, Unit> function2, InterfaceC35731n interfaceC35731n, Function2<? super VirtualAgentControlMessageInput, ? super String, Unit> function22, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f106251g = str;
                this.f106252h = c28621a;
                this.f106253i = uri;
                this.f106254j = function1;
                this.f106255k = function2;
                this.f106256l = interfaceC35731n;
                this.f106257m = function22;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f106251g, this.f106252h, this.f106253i, this.f106254j, this.f106255k, this.f106256l, this.f106257m, continuation);
            }

            /* JADX WARN: Code restructure failed: missing block: B:35:0x00ff, code lost:
            
                if (r0.collect(r10, r17) != r6) goto L37;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r18) {
                /*
                    Method dump skipped, instructions count: 299
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: fz2.C28621a.b.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(List<? extends Uri> list, String str, C28621a c28621a, Function1<? super VacOutboundMessageElementFileData, Unit> function1, Function2<? super String, ? super String, Unit> function2, InterfaceC35731n interfaceC35731n, Function2<? super VirtualAgentControlMessageInput, ? super String, Unit> function22, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f106241f = list;
            this.f106242g = str;
            this.f106243h = c28621a;
            this.f106244i = function1;
            this.f106245j = function2;
            this.f106246k = interfaceC35731n;
            this.f106247l = function22;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f106241f, this.f106242g, this.f106243h, this.f106244i, this.f106245j, this.f106246k, this.f106247l, continuation);
            bVar.f106240e = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f106239d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f106240e;
            List<Uri> list = this.f106241f;
            String str = this.f106242g;
            C28621a c28621a = this.f106243h;
            Function1<VacOutboundMessageElementFileData, Unit> function1 = this.f106244i;
            Function2<String, String, Unit> function2 = this.f106245j;
            InterfaceC35731n interfaceC35731n = this.f106246k;
            Function2<VirtualAgentControlMessageInput, String, Unit> function22 = this.f106247l;
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                a aVar = new a(str, c28621a, (Uri) it.next(), function1, function2, interfaceC35731n, function22, null);
                Function2<VirtualAgentControlMessageInput, String, Unit> function23 = function22;
                C84086k.m264625d(interfaceC84103o0, null, null, aVar, 3, null);
                str = str;
                c28621a = c28621a;
                function1 = function1;
                function2 = function2;
                interfaceC35731n = interfaceC35731n;
                function22 = function23;
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: A */
    public final void m85211A(@NotNull InterfaceC84103o0 interfaceC84103o0) {
        Intrinsics.checkNotNullParameter(interfaceC84103o0, "<set-?>");
        this.scope = interfaceC84103o0;
    }

    /* renamed from: B */
    public final void m85212B(@NotNull C28638r c28638r) {
        Intrinsics.checkNotNullParameter(c28638r, "<set-?>");
        this.uriToFileConvertor = c28638r;
    }

    /* renamed from: e */
    public final VacOutboundMessageElementFileData m85213e(UriData uriData, String umid) {
        String str;
        if (uriData.getFileSize() == null) {
            str = "";
        } else if (uriData.getFileSize().doubleValue() > 1024.0d) {
            str = "(" + (uriData.getFileSize().doubleValue() / 1024) + "MB) ";
        } else {
            str = "(" + uriData.getFileSize() + "KB) ";
        }
        String str2 = str + uriData.getFileName();
        String mediaUrl = uriData.getMediaUrl();
        String str3 = mediaUrl == null ? "" : mediaUrl;
        String mimeType = uriData.getMimeType();
        String str4 = mimeType == null ? "" : mimeType;
        C78532p0 c78532p0 = C78532p0.f321752a;
        return new VacOutboundMessageElementFileData(str2, str3, str4, umid, null, c78532p0.m246597v(), c78532p0.m246587l(), c78532p0.m246586k(), null, 256, null);
    }

    /* JADX WARN: Type inference failed for: r3v3, types: [T, java.lang.String] */
    /* renamed from: f */
    public final void m85214f(@NotNull String id4, @NotNull AttachmentData attachmentData, @NotNull InterfaceC35731n tracker) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(attachmentData, "attachmentData");
        Intrinsics.checkNotNullParameter(tracker, "tracker");
        if (attachmentData.getUri() != null) {
            Uri uri = attachmentData.getUri();
            if (uri != null) {
                m85226r(attachmentData, tracker);
                m85217i().mo115500g(uri);
                return;
            }
            return;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        String strD0 = StringsKt.m130280D0(attachmentData.getMediaUrl(), "#");
        if (attachmentData.getRelativePath()) {
            objectRef.f160328d = m85215g();
            strD0 = m85218j() + strD0 + "&file=true";
        }
        C84086k.m264625d(m85219k(), null, null, new a(id4, new AttachmentData(attachmentData.getName(), attachmentData.getMediaType(), strD0, attachmentData.getRelativePath(), null, false, attachmentData.getAccessibilityLabel(), 48, null), objectRef, tracker, attachmentData, null), 3, null);
    }

    @NotNull
    /* renamed from: g */
    public final String m85215g() {
        String str = this.authToken;
        if (str != null) {
            return str;
        }
        Intrinsics.m123828w("authToken");
        return null;
    }

    @NotNull
    /* renamed from: h */
    public final DownloadStatusObserver m85216h(@NotNull String id4) {
        Intrinsics.checkNotNullParameter(id4, "id");
        return m85217i().mo115497d(id4);
    }

    @NotNull
    /* renamed from: i */
    public final InterfaceC38625d m85217i() {
        InterfaceC38625d interfaceC38625d = this.fileManager;
        if (interfaceC38625d != null) {
            return interfaceC38625d;
        }
        Intrinsics.m123828w("fileManager");
        return null;
    }

    @NotNull
    /* renamed from: j */
    public final String m85218j() {
        String str = this.pointOfSale;
        if (str != null) {
            return str;
        }
        Intrinsics.m123828w("pointOfSale");
        return null;
    }

    @NotNull
    /* renamed from: k */
    public final InterfaceC84103o0 m85219k() {
        InterfaceC84103o0 interfaceC84103o0 = this.scope;
        if (interfaceC84103o0 != null) {
            return interfaceC84103o0;
        }
        Intrinsics.m123828w("scope");
        return null;
    }

    @NotNull
    /* renamed from: l */
    public final UploadStatusObserver m85220l(@NotNull String id4) {
        Intrinsics.checkNotNullParameter(id4, "id");
        return this.uploadManager.getUploadObserver$virtual_agent_productionRelease(id4);
    }

    @NotNull
    /* renamed from: m */
    public final C28638r m85221m() {
        C28638r c28638r = this.uriToFileConvertor;
        if (c28638r != null) {
            return c28638r;
        }
        Intrinsics.m123828w("uriToFileConvertor");
        return null;
    }

    /* renamed from: n */
    public final void m85222n(InterfaceC35731n tracker, AbstractC38623b downloadObserverState, String fileType) {
        if (downloadObserverState instanceof AbstractC38623b.Completed) {
            m85225q(tracker, fileType);
            return;
        }
        if (downloadObserverState instanceof AbstractC38623b.d) {
            m85223o(tracker, fileType, C41062e.m123518e(new Errors(C78532p0.f321752a.m246577b(), null, null, 6, null)));
            return;
        }
        if (downloadObserverState instanceof AbstractC38623b.e) {
            m85223o(tracker, fileType, C41062e.m123518e(new Errors(C78532p0.f321752a.m246577b(), null, null, 6, null)));
        } else if (downloadObserverState instanceof AbstractC38623b.c) {
            m85224p(tracker, fileType);
        } else if (!(downloadObserverState instanceof AbstractC38623b.DownloadState) && !(downloadObserverState instanceof AbstractC38623b.f)) {
            throw new NoWhenBranchMatchedException();
        }
    }

    /* renamed from: o */
    public final void m85223o(InterfaceC35731n tracker, String fileType, List<Errors> downloadError) {
        AbstractC35723f.ErrorList errorList = new AbstractC35723f.ErrorList(downloadError);
        AbstractC35723f.AttachmentFile attachmentFile = new AbstractC35723f.AttachmentFile(fileType);
        InterfaceC35731n.a.m106908c(tracker, null, new ClientSideAttributes(null, AbstractC35730m.c.f136799b.getEventName(), C41077t.m123594n(TuplesKt.m122991a(errorList.getRawValue(), errorList), TuplesKt.m122991a(attachmentFile.getRawValue(), attachmentFile)), null, 9, null), null, null, null, 28, null);
    }

    /* renamed from: p */
    public final void m85224p(InterfaceC35731n tracker, String fileType) {
        AbstractC35723f.AttachmentFile attachmentFile = new AbstractC35723f.AttachmentFile(fileType);
        InterfaceC35731n.a.m106908c(tracker, null, new ClientSideAttributes(null, AbstractC35730m.d.f136800b.getEventName(), C41076s.m123584f(TuplesKt.m122991a(attachmentFile.getRawValue(), attachmentFile)), null, 9, null), null, null, null, 28, null);
    }

    /* renamed from: q */
    public final void m85225q(InterfaceC35731n tracker, String fileType) {
        AbstractC35723f.AttachmentFile attachmentFile = new AbstractC35723f.AttachmentFile(fileType);
        InterfaceC35731n.a.m106908c(tracker, null, new ClientSideAttributes(null, AbstractC35730m.e.f136801b.getEventName(), C41076s.m123584f(TuplesKt.m122991a(attachmentFile.getRawValue(), attachmentFile)), null, 9, null), null, null, null, 28, null);
    }

    /* renamed from: r */
    public final void m85226r(AttachmentData attachmentData, InterfaceC35731n tracker) {
        if (attachmentData.getUri() != null) {
            AbstractC35723f.AttachmentFile attachmentFile = new AbstractC35723f.AttachmentFile(attachmentData.getMediaType());
            InterfaceC35731n.a.m106908c(tracker, null, new ClientSideAttributes(null, AbstractC35730m.b.f136798b.getEventName(), C41076s.m123584f(TuplesKt.m122991a(attachmentFile.getRawValue(), attachmentFile)), null, 9, null), null, null, null, 28, null);
        }
    }

    /* renamed from: s */
    public final void m85227s(UploadStatus status, InterfaceC35731n tracker, String fileType) {
        if (status instanceof UploadStatus.Completed) {
            m85229u(tracker, fileType);
            return;
        }
        if ((status instanceof UploadStatus.Failed) || (status instanceof UploadStatus.FileSizeExceeded) || (status instanceof UploadStatus.NoInternet)) {
            m85228t(tracker, fileType, C41062e.m123518e(new Errors(C78532p0.f321752a.m246570B(), null, null, 6, null)));
        } else if (!(status instanceof UploadStatus.Uploading)) {
            throw new NoWhenBranchMatchedException();
        }
    }

    /* renamed from: t */
    public final void m85228t(InterfaceC35731n tracker, String fileType, List<Errors> error) {
        AbstractC35723f.ErrorList errorList = new AbstractC35723f.ErrorList(error);
        AbstractC35723f.AttachmentFile attachmentFile = new AbstractC35723f.AttachmentFile(fileType);
        InterfaceC35731n.a.m106908c(tracker, null, new ClientSideAttributes(null, AbstractC35730m.f.f136802b.getEventName(), C41077t.m123594n(TuplesKt.m122991a(errorList.getRawValue(), errorList), TuplesKt.m122991a(attachmentFile.getRawValue(), attachmentFile)), null, 9, null), null, null, null, 28, null);
    }

    /* renamed from: u */
    public final void m85229u(InterfaceC35731n tracker, String attachmentName) {
        AbstractC35723f.AttachmentFile attachmentFile = new AbstractC35723f.AttachmentFile(attachmentName);
        InterfaceC35731n.a.m106908c(tracker, null, new ClientSideAttributes(null, AbstractC35730m.g.f136803b.getEventName(), C41076s.m123584f(TuplesKt.m122991a(attachmentFile.getRawValue(), attachmentFile)), null, 9, null), null, null, null, 28, null);
    }

    /* renamed from: v */
    public final void m85230v(@NotNull String authToken, @NotNull String pointOfSale, @NotNull String baseUrl, @NotNull InterfaceC38625d fileManager, @NotNull C28638r uriToFileConvertor, @NotNull InterfaceC84103o0 scope) {
        Intrinsics.checkNotNullParameter(authToken, "authToken");
        Intrinsics.checkNotNullParameter(pointOfSale, "pointOfSale");
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        Intrinsics.checkNotNullParameter(fileManager, "fileManager");
        Intrinsics.checkNotNullParameter(uriToFileConvertor, "uriToFileConvertor");
        Intrinsics.checkNotNullParameter(scope, "scope");
        if (this.attachmentHandlerInitialized) {
            return;
        }
        this.attachmentHandlerInitialized = true;
        m85232x(authToken);
        m85234z(pointOfSale);
        m85211A(scope);
        m85233y(fileManager);
        m85212B(uriToFileConvertor);
        this.uploadManager.initialize(baseUrl);
    }

    /* renamed from: w */
    public final void m85231w(@NotNull List<? extends Uri> fileList, @NotNull Function1<? super VacOutboundMessageElementFileData, Unit> updateList, @NotNull Function2<? super String, ? super String, Unit> updateMessageStatus, @NotNull Function2<? super VirtualAgentControlMessageInput, ? super String, Unit> sendMessageMutation, String messageId, @NotNull InterfaceC35731n tracking) {
        Intrinsics.checkNotNullParameter(fileList, "fileList");
        Intrinsics.checkNotNullParameter(updateList, "updateList");
        Intrinsics.checkNotNullParameter(updateMessageStatus, "updateMessageStatus");
        Intrinsics.checkNotNullParameter(sendMessageMutation, "sendMessageMutation");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        C84086k.m264625d(m85219k(), null, null, new b(fileList, messageId, this, updateList, updateMessageStatus, tracking, sendMessageMutation, null), 3, null);
    }

    /* renamed from: x */
    public final void m85232x(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.authToken = str;
    }

    /* renamed from: y */
    public final void m85233y(@NotNull InterfaceC38625d interfaceC38625d) {
        Intrinsics.checkNotNullParameter(interfaceC38625d, "<set-?>");
        this.fileManager = interfaceC38625d;
    }

    /* renamed from: z */
    public final void m85234z(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.pointOfSale = str;
    }
}

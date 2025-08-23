package p401l7;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import iw3.C35705g;
import iw3.InterfaceC35699a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import xv3.C84146z;
import xv3.InterfaceC84138x;

/* compiled from: FlowExt.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0007\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003Bg\u0012[\u0010\r\u001aW\b\u0001\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\b\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0004ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014Rl\u0010\r\u001aW\b\u0001\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\b\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00048\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0013\u0010\u0015R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\f0\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR \u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00160\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001c\u0010$\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006%"}, m122960d2 = {"Ll7/z0;", "T1", "T2", "", "Lkotlin/Function4;", "Lkotlin/ParameterName;", "name", "t1", "t2", "Ll7/f;", "updateFrom", "Lkotlin/coroutines/Continuation;", "", "send", "<init>", "(Lkotlin/jvm/functions/Function4;)V", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "value", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ILjava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/jvm/functions/Function4;", "Lxv3/x;", "b", "Lxv3/x;", "initialDispatched", "Liw3/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Liw3/a;", "lock", "", "d", "[Lxv3/x;", "valueReceived", "e", "[Ljava/lang/Object;", "values", "paging-common"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: l7.z0 */
/* loaded from: classes12.dex */
public final class C43203z0<T1, T2> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Function4<T1, T2, EnumC43162f, Continuation<? super Unit>, Object> send;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC84138x<Unit> initialDispatched;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC35699a lock;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC84138x<Unit>[] valueReceived;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Object[] values;

    /* compiled from: FlowExt.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.paging.UnbatchedFlowCombiner", m123675f = "FlowExt.kt", m123676l = {191, 230, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_BACKWARD_COMPATIBILITY}, m123677m = "onNext")
    /* renamed from: l7.z0$a */
    public static final class a extends ContinuationImpl {

        /* renamed from: d */
        public Object f172718d;

        /* renamed from: e */
        public Object f172719e;

        /* renamed from: f */
        public Object f172720f;

        /* renamed from: g */
        public int f172721g;

        /* renamed from: h */
        public /* synthetic */ Object f172722h;

        /* renamed from: i */
        public final /* synthetic */ C43203z0<T1, T2> f172723i;

        /* renamed from: j */
        public int f172724j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C43203z0<T1, T2> c43203z0, Continuation<? super a> continuation) {
            super(continuation);
            this.f172723i = c43203z0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f172722h = obj;
            this.f172724j |= Integer.MIN_VALUE;
            return this.f172723i.m136373a(0, null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C43203z0(@NotNull Function4<? super T1, ? super T2, ? super EnumC43162f, ? super Continuation<? super Unit>, ? extends Object> send) {
        Intrinsics.checkNotNullParameter(send, "send");
        this.send = send;
        this.initialDispatched = C84146z.m264773b(null, 1, null);
        this.lock = C35705g.m106817b(false, 1, null);
        InterfaceC84138x<Unit>[] interfaceC84138xArr = new InterfaceC84138x[2];
        for (int i14 = 0; i14 < 2; i14++) {
            interfaceC84138xArr[i14] = C84146z.m264773b(null, 1, null);
        }
        this.valueReceived = interfaceC84138xArr;
        Object[] objArr = new Object[2];
        for (int i15 = 0; i15 < 2; i15++) {
            objArr[i15] = C43176m.f172495a;
        }
        this.values = objArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00a6 A[Catch: all -> 0x00b3, TryCatch #0 {all -> 0x00b3, blocks: (B:32:0x009f, B:34:0x00a6, B:41:0x00b9, B:43:0x00c1, B:46:0x00cb, B:48:0x00d0, B:52:0x00da, B:50:0x00d5, B:51:0x00d8, B:37:0x00b0), top: B:62:0x009f }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c1 A[Catch: all -> 0x00b3, TryCatch #0 {all -> 0x00b3, blocks: (B:32:0x009f, B:34:0x00a6, B:41:0x00b9, B:43:0x00c1, B:46:0x00cb, B:48:0x00d0, B:52:0x00da, B:50:0x00d5, B:51:0x00d8, B:37:0x00b0), top: B:62:0x009f }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00d0 A[Catch: all -> 0x00b3, TryCatch #0 {all -> 0x00b3, blocks: (B:32:0x009f, B:34:0x00a6, B:41:0x00b9, B:43:0x00c1, B:46:0x00cb, B:48:0x00d0, B:52:0x00da, B:50:0x00d5, B:51:0x00d8, B:37:0x00b0), top: B:62:0x009f }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b8 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m136373a(int r13, java.lang.Object r14, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 262
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p401l7.C43203z0.m136373a(int, java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}

package kotlin.p385io.path;

import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequenceScope;
import kotlin.sequences.SequencesKt__SequenceBuilderKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: PathTreeWalk.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\b\u0007\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0003H\u0096\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0003H\u0002¢\u0006\u0004\b\u0006\u0010\u0005J\u0015\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0003H\u0002¢\u0006\u0004\b\u0007\u0010\u0005R\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u001c\u0010\u000f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\f0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0013\u001a\u00020\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00140\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0012R\u0014\u0010\u001b\u001a\u00020\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0012¨\u0006\u001c"}, m122960d2 = {"Lkotlin/io/path/PathTreeWalk;", "Lkotlin/sequences/Sequence;", "Ljava/nio/file/Path;", "", "iterator", "()Ljava/util/Iterator;", "h", "g", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/nio/file/Path;", "start", "", "Lkotlin/io/path/PathWalkOption;", "b", "[Lkotlin/io/path/PathWalkOption;", UrlParamsAndKeys.optionsParam, "", "i", "()Z", "followLinks", "Ljava/nio/file/LinkOption;", "k", "()[Ljava/nio/file/LinkOption;", "linkOptions", "j", "includeDirectories", "l", "isBFS", "kotlin-stdlib-jdk7"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@ExperimentalPathApi
/* loaded from: classes11.dex */
public final class PathTreeWalk implements Sequence<Path> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Path start;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final PathWalkOption[] options;

    /* compiled from: PathTreeWalk.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u008a@"}, m122960d2 = {"<anonymous>", "", "Lkotlin/sequences/SequenceScope;", "Ljava/nio/file/Path;"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "kotlin.io.path.PathTreeWalk$bfsIterator$1", m123675f = "PathTreeWalk.kt", m123676l = {192, 198}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: kotlin.io.path.PathTreeWalk$a */
    public static final class C41107a extends RestrictedSuspendLambda implements Function2<SequenceScope<? super Path>, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public Object f160276d;

        /* renamed from: e */
        public Object f160277e;

        /* renamed from: f */
        public Object f160278f;

        /* renamed from: g */
        public Object f160279g;

        /* renamed from: h */
        public Object f160280h;

        /* renamed from: i */
        public int f160281i;

        /* renamed from: j */
        public /* synthetic */ Object f160282j;

        public C41107a(Continuation<? super C41107a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C41107a c41107a = PathTreeWalk.this.new C41107a(continuation);
            c41107a.f160282j = obj;
            return c41107a;
        }

        /* JADX WARN: Removed duplicated region for block: B:13:0x0083  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x00f8  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00f6 -> B:11:0x007d). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x00f8 -> B:11:0x007d). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) throws kotlin.p385io.path.IllegalFileNameException, java.nio.file.FileSystemLoopException {
            /*
                Method dump skipped, instructions count: 311
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.p385io.path.PathTreeWalk.C41107a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(SequenceScope<? super Path> sequenceScope, Continuation<? super Unit> continuation) {
            return ((C41107a) create(sequenceScope, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PathTreeWalk.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u008a@"}, m122960d2 = {"<anonymous>", "", "Lkotlin/sequences/SequenceScope;", "Ljava/nio/file/Path;"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "kotlin.io.path.PathTreeWalk$dfsIterator$1", m123675f = "PathTreeWalk.kt", m123676l = {192, 198, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_NEW_GROUP_ADDED, 217}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: kotlin.io.path.PathTreeWalk$b */
    public static final class C41108b extends RestrictedSuspendLambda implements Function2<SequenceScope<? super Path>, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public Object f160284d;

        /* renamed from: e */
        public Object f160285e;

        /* renamed from: f */
        public Object f160286f;

        /* renamed from: g */
        public Object f160287g;

        /* renamed from: h */
        public Object f160288h;

        /* renamed from: i */
        public int f160289i;

        /* renamed from: j */
        public /* synthetic */ Object f160290j;

        public C41108b(Continuation<? super C41108b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C41108b c41108b = PathTreeWalk.this.new C41108b(continuation);
            c41108b.f160290j = obj;
            return c41108b;
        }

        /* JADX WARN: Code restructure failed: missing block: B:37:0x0143, code lost:
        
            if (r7.mo130104d(r10, r13) == r0) goto L66;
         */
        /* JADX WARN: Removed duplicated region for block: B:30:0x010b  */
        /* JADX WARN: Removed duplicated region for block: B:41:0x014d  */
        /* JADX WARN: Removed duplicated region for block: B:59:0x01d5  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:58:0x01d3 -> B:39:0x0147). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:59:0x01d5 -> B:39:0x0147). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r14) throws kotlin.p385io.path.IllegalFileNameException, java.nio.file.FileSystemLoopException {
            /*
                Method dump skipped, instructions count: 542
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.p385io.path.PathTreeWalk.C41108b.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(SequenceScope<? super Path> sequenceScope, Continuation<? super Unit> continuation) {
            return ((C41108b) create(sequenceScope, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: g */
    public final Iterator<Path> m123748g() {
        return SequencesKt__SequenceBuilderKt.m130107a(new C41107a(null));
    }

    /* renamed from: h */
    public final Iterator<Path> m123749h() {
        return SequencesKt__SequenceBuilderKt.m130107a(new C41108b(null));
    }

    /* renamed from: i */
    public final boolean m123750i() {
        return ArraysKt___ArraysKt.m123221O(this.options, PathWalkOption.f160294f);
    }

    @Override // kotlin.sequences.Sequence
    @NotNull
    public Iterator<Path> iterator() {
        return m123753l() ? m123748g() : m123749h();
    }

    /* renamed from: j */
    public final boolean m123751j() {
        return ArraysKt___ArraysKt.m123221O(this.options, PathWalkOption.f160292d);
    }

    /* renamed from: k */
    public final LinkOption[] m123752k() {
        return LinkFollowing.f160265a.m123741a(m123750i());
    }

    /* renamed from: l */
    public final boolean m123753l() {
        return ArraysKt___ArraysKt.m123221O(this.options, PathWalkOption.f160293e);
    }
}

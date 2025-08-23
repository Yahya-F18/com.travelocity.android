package p635u8;

import androidx.work.AbstractC4957v;
import androidx.work.impl.constraints.trackers.C4934m;
import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C7166j;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p635u8.AbstractC75055b;
import p666v8.AbstractC77352c;
import p666v8.C77350a;
import p666v8.C77351b;
import p666v8.C77353d;
import p666v8.C77354e;
import p666v8.C77355f;
import p666v8.C77356g;
import p666v8.C77357h;
import p731x8.C81815u;

/* compiled from: WorkConstraintsTracker.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0019\u0012\u0010\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006B\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0005\u0010\tJ\u001b\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\n¢\u0006\u0004\b\u0012\u0010\u0013R\u001e\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lu8/e;", "", "", "Lv8/c;", "controllers", "<init>", "(Ljava/util/List;)V", "Landroidx/work/impl/constraints/trackers/m;", "trackers", "(Landroidx/work/impl/constraints/trackers/m;)V", "Lx8/u;", "spec", "Law3/i;", "Lu8/b;", "b", "(Lx8/u;)Law3/i;", "workSpec", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lx8/u;)Z", "Ljava/util/List;", "work-runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: u8.e */
/* loaded from: classes12.dex */
public final class C75058e {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final List<AbstractC77352c<?>> controllers;

    /* compiled from: WorkConstraintsTracker.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\n\u0010\u0001\u001a\u0006\u0012\u0002\b\u00030\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lv8/c;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lv8/c;)Ljava/lang/CharSequence;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: u8.e$a */
    public static final class a extends Lambda implements Function1<AbstractC77352c<?>, CharSequence> {

        /* renamed from: d */
        public static final a f303062d = new a();

        public a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CharSequence invoke(@NotNull AbstractC77352c<?> it) {
            Intrinsics.checkNotNullParameter(it, "it");
            String simpleName = it.getClass().getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "it.javaClass.simpleName");
            return simpleName;
        }
    }

    /* compiled from: SafeCollector.common.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J!\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007"}, m122960d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Law3/i;", "Law3/j;", "collector", "", "collect", "(Law3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: u8.e$b */
    public static final class b implements InterfaceC5604i<AbstractC75055b> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC5604i[] f303063d;

        /* compiled from: Zip.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\u0010\u0003\u001a\f\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u0002\"\u0006\b\u0000\u0010\u0000\u0018\u0001\"\u0004\b\u0001\u0010\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"T", "R", "", "g", "()[Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 8, 0})
        @SourceDebugExtension
        /* renamed from: u8.e$b$a */
        public static final class a extends Lambda implements Function0<AbstractC75055b[]> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC5604i[] f303064d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC5604i[] interfaceC5604iArr) {
                super(0);
                this.f303064d = interfaceC5604iArr;
            }

            @Override // kotlin.jvm.functions.Function0
            /* renamed from: g, reason: merged with bridge method [inline-methods] */
            public final AbstractC75055b[] invoke() {
                return new AbstractC75055b[this.f303064d.length];
            }
        }

        /* compiled from: Zip.kt */
        @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\u0006\b\u0000\u0010\u0000\u0018\u0001\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00010\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u008a@¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"T", "R", "Law3/j;", "", "it", "", "<anonymous>", "(Law3/j;Lkotlin/Array;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        @DebugMetadata(m123674c = "androidx.work.impl.constraints.WorkConstraintsTracker$track$$inlined$combine$1$3", m123675f = "WorkConstraintsTracker.kt", m123676l = {292}, m123677m = "invokeSuspend")
        @SourceDebugExtension
        /* renamed from: u8.e$b$b, reason: collision with other inner class name */
        public static final class C90172b extends SuspendLambda implements Function3<InterfaceC5606j<? super AbstractC75055b>, AbstractC75055b[], Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f303065d;

            /* renamed from: e */
            public /* synthetic */ Object f303066e;

            /* renamed from: f */
            public /* synthetic */ Object f303067f;

            public C90172b(Continuation continuation) {
                super(3, continuation);
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(@NotNull InterfaceC5606j<? super AbstractC75055b> interfaceC5606j, @NotNull AbstractC75055b[] abstractC75055bArr, Continuation<? super Unit> continuation) {
                C90172b c90172b = new C90172b(continuation);
                c90172b.f303066e = interfaceC5606j;
                c90172b.f303067f = abstractC75055bArr;
                return c90172b.invokeSuspend(Unit.f159932a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                AbstractC75055b abstractC75055b;
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f303065d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    InterfaceC5606j interfaceC5606j = (InterfaceC5606j) this.f303066e;
                    AbstractC75055b[] abstractC75055bArr = (AbstractC75055b[]) ((Object[]) this.f303067f);
                    int length = abstractC75055bArr.length;
                    int i15 = 0;
                    while (true) {
                        if (i15 >= length) {
                            abstractC75055b = null;
                            break;
                        }
                        abstractC75055b = abstractC75055bArr[i15];
                        if (!Intrinsics.m123810e(abstractC75055b, AbstractC75055b.a.f303055a)) {
                            break;
                        }
                        i15++;
                    }
                    if (abstractC75055b == null) {
                        abstractC75055b = AbstractC75055b.a.f303055a;
                    }
                    this.f303065d = 1;
                    if (interfaceC5606j.emit(abstractC75055b, this) == objM68194g) {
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
        }

        public b(InterfaceC5604i[] interfaceC5604iArr) {
            this.f303063d = interfaceC5604iArr;
        }

        @Override // aw3.InterfaceC5604i
        public Object collect(@NotNull InterfaceC5606j<? super AbstractC75055b> interfaceC5606j, @NotNull Continuation continuation) {
            InterfaceC5604i[] interfaceC5604iArr = this.f303063d;
            Object objM30397a = C7166j.m30397a(interfaceC5606j, interfaceC5604iArr, new a(interfaceC5604iArr), new C90172b(null), continuation);
            return objM30397a == C23268a.m68194g() ? objM30397a : Unit.f159932a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C75058e(@NotNull List<? extends AbstractC77352c<?>> controllers) {
        Intrinsics.checkNotNullParameter(controllers, "controllers");
        this.controllers = controllers;
    }

    /* renamed from: a */
    public final boolean m235297a(@NotNull C81815u workSpec) {
        Intrinsics.checkNotNullParameter(workSpec, "workSpec");
        List<AbstractC77352c<?>> list = this.controllers;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((AbstractC77352c) obj).m242685e(workSpec)) {
                arrayList.add(obj);
            }
        }
        if (!arrayList.isEmpty()) {
            AbstractC4957v.m23598e().mo23601a(C75059f.f303068a, "Work " + workSpec.id + " constrained by " + CollectionsKt.m123302E0(arrayList, null, null, null, 0, null, a.f303062d, 31, null));
        }
        return arrayList.isEmpty();
    }

    @NotNull
    /* renamed from: b */
    public final InterfaceC5604i<AbstractC75055b> m235298b(@NotNull C81815u spec) {
        Intrinsics.checkNotNullParameter(spec, "spec");
        List<AbstractC77352c<?>> list = this.controllers;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((AbstractC77352c) obj).mo242680c(spec)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((AbstractC77352c) it.next()).m242686f());
        }
        return C5608k.m25707t(new b((InterfaceC5604i[]) CollectionsKt.m123352q1(arrayList2).toArray(new InterfaceC5604i[0])));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C75058e(@NotNull C4934m trackers) {
        this((List<? extends AbstractC77352c<?>>) C41063f.m123530q(new C77350a(trackers.m23541a()), new C77351b(trackers.getBatteryNotLowTracker()), new C77357h(trackers.m23544d()), new C77353d(trackers.m23543c()), new C77356g(trackers.m23543c()), new C77355f(trackers.m23543c()), new C77354e(trackers.m23543c())));
        Intrinsics.checkNotNullParameter(trackers, "trackers");
    }
}

package hw3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import org.jetbrains.annotations.NotNull;
import xv3.C84143y0;

/* compiled from: OnTimeout.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\n\u001a\u00020\t2\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0017\u0010\u0013\u001a\u00020\u000e8F¢\u0006\f\u0012\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, m122960d2 = {"Lhw3/a;", "", "", "timeMillis", "<init>", "(J)V", "Lhw3/j;", "select", "ignoredParam", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lhw3/j;Ljava/lang/Object;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "J", "Lhw3/d;", "b", "()Lhw3/d;", "getSelectClause$annotations", "()V", "selectClause", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: hw3.a */
/* loaded from: classes11.dex */
public final class C33240a {

    /* renamed from: a, reason: from kotlin metadata */
    public final long timeMillis;

    /* compiled from: Runnable.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: hw3.a$a */
    public static final class a implements Runnable {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC33249j f125238d;

        /* renamed from: e */
        public final /* synthetic */ C33240a f125239e;

        public a(InterfaceC33249j interfaceC33249j, C33240a c33240a) {
            this.f125238d = interfaceC33249j;
            this.f125239e = c33240a;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f125238d.mo98480f(this.f125239e, Unit.f159932a);
        }
    }

    /* compiled from: OnTimeout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hw3.a$b */
    public /* synthetic */ class b extends FunctionReferenceImpl implements Function3<C33240a, InterfaceC33249j<?>, Object, Unit> {

        /* renamed from: d */
        public static final b f125240d = new b();

        public b() {
            super(3, C33240a.class, "register", "register(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(C33240a c33240a, InterfaceC33249j<?> interfaceC33249j, Object obj) {
            m98460r(c33240a, interfaceC33249j, obj);
            return Unit.f159932a;
        }

        /* renamed from: r */
        public final void m98460r(C33240a c33240a, InterfaceC33249j<?> interfaceC33249j, Object obj) {
            c33240a.m98459c(interfaceC33249j, obj);
        }
    }

    public C33240a(long j14) {
        this.timeMillis = j14;
    }

    @NotNull
    /* renamed from: b */
    public final InterfaceC33243d m98458b() {
        b bVar = b.f125240d;
        Intrinsics.m123813h(bVar, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"select\")] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = \"param\")] kotlin.Any?, kotlin.Unit>");
        return new C33244e(this, (Function3) TypeIntrinsics.m123877f(bVar, 3), null, 4, null);
    }

    /* renamed from: c */
    public final void m98459c(InterfaceC33249j<?> select, Object ignoredParam) {
        if (this.timeMillis <= 0) {
            select.mo98479e(Unit.f159932a);
            return;
        }
        a aVar = new a(select, this);
        Intrinsics.m123813h(select, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectImplementation<*>");
        C33248i c33248i = (C33248i) select;
        CoroutineContext context = c33248i.getContext();
        c33248i.m98484n(C84143y0.m264762d(context).mo61088i0(this.timeMillis, aVar, context));
    }
}

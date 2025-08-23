package p666v8;

import androidx.work.impl.constraints.trackers.AbstractC4928g;
import aw3.C5608k;
import aw3.InterfaceC5604i;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import p635u8.AbstractC75055b;
import p635u8.InterfaceC75054a;
import p731x8.C81815u;
import zv3.C88759r;
import zv3.InterfaceC88761t;

/* compiled from: ContraintControllers.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\t2\u0006\u0010\f\u001a\u00028\u0000H&¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0013\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0013\u0010\u000bR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001a\u0010\u001b\u001a\u00020\u00168&X¦\u0004¢\u0006\f\u0012\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001c"}, m122960d2 = {"Lv8/c;", "T", "", "Landroidx/work/impl/constraints/trackers/g;", "tracker", "<init>", "(Landroidx/work/impl/constraints/trackers/g;)V", "Lx8/u;", "workSpec", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lx8/u;)Z", "value", "d", "(Ljava/lang/Object;)Z", "Law3/i;", "Lu8/b;", PhoneLaunchActivity.TAG, "()Law3/i;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/work/impl/constraints/trackers/g;", "", "b", "()I", "getReason$annotations", "()V", "reason", "work-runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: v8.c */
/* loaded from: classes12.dex */
public abstract class AbstractC77352c<T> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final AbstractC4928g<T> tracker;

    /* compiled from: ContraintControllers.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00020\u00020\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "Lzv3/t;", "Lu8/b;", "", "<anonymous>", "(Lzv3/t;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.work.impl.constraints.controllers.ConstraintController$track$1", m123675f = "ContraintControllers.kt", m123676l = {55}, m123677m = "invokeSuspend")
    /* renamed from: v8.c$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC88761t<? super AbstractC75055b>, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f314292d;

        /* renamed from: e */
        public /* synthetic */ Object f314293e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC77352c<T> f314294f;

        /* compiled from: ContraintControllers.kt */
        @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002H\n¢\u0006\u0002\b\u0003"}, m122960d2 = {"<anonymous>", "", "T", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: v8.c$a$a, reason: collision with other inner class name */
        public static final class C90220a extends Lambda implements Function0<Unit> {

            /* renamed from: d */
            public final /* synthetic */ AbstractC77352c<T> f314295d;

            /* renamed from: e */
            public final /* synthetic */ b f314296e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C90220a(AbstractC77352c abstractC77352c, b bVar) {
                super(0);
                this.f314295d = abstractC77352c;
                this.f314296e = bVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f314295d.tracker.m23530f(this.f314296e);
            }
        }

        /* compiled from: ContraintControllers.kt */
        @Metadata(m122959d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0017\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"v8/c$a$b", "Lu8/a;", "newValue", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Object;)V", "work-runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: v8.c$a$b */
        public static final class b implements InterfaceC75054a<T> {

            /* renamed from: a */
            public final /* synthetic */ AbstractC77352c<T> f314297a;

            /* renamed from: b */
            public final /* synthetic */ InterfaceC88761t<AbstractC75055b> f314298b;

            /* JADX WARN: Multi-variable type inference failed */
            public b(AbstractC77352c<T> abstractC77352c, InterfaceC88761t<? super AbstractC75055b> interfaceC88761t) {
                this.f314297a = abstractC77352c;
                this.f314298b = interfaceC88761t;
            }

            @Override // p635u8.InterfaceC75054a
            /* renamed from: a */
            public void mo235291a(T newValue) {
                this.f314298b.mo278968s().mo136338j(this.f314297a.mo242681d(newValue) ? new AbstractC75055b.ConstraintsNotMet(this.f314297a.mo242679b()) : AbstractC75055b.a.f303055a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC77352c<T> abstractC77352c, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f314294f = abstractC77352c;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            a aVar = new a(this.f314294f, continuation);
            aVar.f314293e = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f314292d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC88761t interfaceC88761t = (InterfaceC88761t) this.f314293e;
                b bVar = new b(this.f314294f, interfaceC88761t);
                this.f314294f.tracker.m23528c(bVar);
                C90220a c90220a = new C90220a(this.f314294f, bVar);
                this.f314292d = 1;
                if (C88759r.m278961a(interfaceC88761t, c90220a, this) == objM68194g) {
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
        public final Object invoke(@NotNull InterfaceC88761t<? super AbstractC75055b> interfaceC88761t, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC88761t, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public AbstractC77352c(@NotNull AbstractC4928g<T> tracker) {
        Intrinsics.checkNotNullParameter(tracker, "tracker");
        this.tracker = tracker;
    }

    /* renamed from: b */
    public abstract int getReason();

    /* renamed from: c */
    public abstract boolean mo242680c(@NotNull C81815u workSpec);

    /* renamed from: d */
    public abstract boolean mo242681d(T value);

    /* renamed from: e */
    public final boolean m242685e(@NotNull C81815u workSpec) {
        Intrinsics.checkNotNullParameter(workSpec, "workSpec");
        return mo242680c(workSpec) && mo242681d(this.tracker.mo23519e());
    }

    @NotNull
    /* renamed from: f */
    public final InterfaceC5604i<AbstractC75055b> m242686f() {
        return C5608k.m25684e(new a(this, null));
    }
}

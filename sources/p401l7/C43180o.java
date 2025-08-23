package p401l7;

import aw3.C5609k0;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5604i;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import p401l7.AbstractC43153a1;
import zv3.EnumC88742a;

/* compiled from: HintHandler.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001:\u0002\f\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0012\u001a\u00060\u0010R\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0011R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u00138F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ll7/o;", "", "<init>", "()V", "Ll7/w;", "loadType", "Law3/i;", "Ll7/a1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ll7/w;)Law3/i;", "viewportHint", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ll7/w;Ll7/a1;)V", "d", "(Ll7/a1;)V", "Ll7/o$b;", "Ll7/o$b;", "state", "Ll7/a1$a;", "b", "()Ll7/a1$a;", "lastAccessHint", "paging-common"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: l7.o */
/* loaded from: classes12.dex */
public final class C43180o {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final b state = new b();

    /* compiled from: HintHandler.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R.\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\rR\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u000f8F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0010¨\u0006\u0012"}, m122960d2 = {"Ll7/o$a;", "", "<init>", "(Ll7/o;)V", "Ll7/a1;", "value", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ll7/a1;", "b", "()Ll7/a1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ll7/a1;)V", "Law3/d0;", "Law3/d0;", "_flow", "Law3/i;", "()Law3/i;", CancelUrlParams.flow, "paging-common"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: l7.o$a */
    public final class a {

        /* renamed from: a, reason: from kotlin metadata */
        public AbstractC43153a1 value;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final InterfaceC5595d0<AbstractC43153a1> _flow = C5609k0.m25715b(1, 0, EnumC88742a.f367005e, 2, null);

        public a() {
        }

        @NotNull
        /* renamed from: a */
        public final InterfaceC5604i<AbstractC43153a1> m136302a() {
            return this._flow;
        }

        /* renamed from: b, reason: from getter */
        public final AbstractC43153a1 getValue() {
            return this.value;
        }

        /* renamed from: c */
        public final void m136304c(AbstractC43153a1 abstractC43153a1) {
            this.value = abstractC43153a1;
            if (abstractC43153a1 != null) {
                this._flow.mo25601h(abstractC43153a1);
            }
        }
    }

    /* compiled from: HintHandler.kt */
    @Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JW\u0010\u000f\u001a\u00020\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042>\u0010\u000e\u001a:\u0012\u0017\u0012\u00150\u0007R\u00020\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0017\u0012\u00150\u0007R\u00020\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\u0006¢\u0006\u0004\b\u000f\u0010\u0010R\u0018\u0010\u000b\u001a\u00060\u0007R\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0018\u0010\f\u001a\u00060\u0007R\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012R(\u0010\u0018\u001a\u0004\u0018\u00010\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001aR\u0017\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c8F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u001eR\u0017\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c8F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u001e¨\u0006!"}, m122960d2 = {"Ll7/o$b;", "", "<init>", "(Ll7/o;)V", "Ll7/a1$a;", "accessHint", "Lkotlin/Function2;", "Ll7/o$a;", "Ll7/o;", "Lkotlin/ParameterName;", "name", "prepend", "append", "", "block", "d", "(Ll7/a1$a;Lkotlin/jvm/functions/Function2;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ll7/o$a;", "b", "<set-?>", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ll7/a1$a;", "()Ll7/a1$a;", "lastAccessHint", "Ljava/util/concurrent/locks/ReentrantLock;", "Ljava/util/concurrent/locks/ReentrantLock;", "lock", "Law3/i;", "Ll7/a1;", "()Law3/i;", "prependFlow", "appendFlow", "paging-common"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: l7.o$b */
    public final class b {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final a prepend;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final a append;

        /* renamed from: c, reason: from kotlin metadata */
        public AbstractC43153a1.a lastAccessHint;

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final ReentrantLock lock = new ReentrantLock();

        public b() {
            this.prepend = C43180o.this.new a();
            this.append = C43180o.this.new a();
        }

        @NotNull
        /* renamed from: a */
        public final InterfaceC5604i<AbstractC43153a1> m136305a() {
            return this.append.m136302a();
        }

        /* renamed from: b, reason: from getter */
        public final AbstractC43153a1.a getLastAccessHint() {
            return this.lastAccessHint;
        }

        @NotNull
        /* renamed from: c */
        public final InterfaceC5604i<AbstractC43153a1> m136307c() {
            return this.prepend.m136302a();
        }

        /* renamed from: d */
        public final void m136308d(AbstractC43153a1.a accessHint, @NotNull Function2<? super a, ? super a, Unit> block) {
            Intrinsics.checkNotNullParameter(block, "block");
            ReentrantLock reentrantLock = this.lock;
            reentrantLock.lock();
            if (accessHint != null) {
                try {
                    this.lastAccessHint = accessHint;
                } catch (Throwable th4) {
                    reentrantLock.unlock();
                    throw th4;
                }
            }
            block.invoke(this.prepend, this.append);
            Unit unit = Unit.f159932a;
            reentrantLock.unlock();
        }
    }

    /* compiled from: HintHandler.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: l7.o$c */
    public /* synthetic */ class c {

        /* renamed from: a */
        public static final /* synthetic */ int[] f172599a;

        static {
            int[] iArr = new int[EnumC43196w.values().length];
            try {
                iArr[EnumC43196w.PREPEND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC43196w.APPEND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f172599a = iArr;
        }
    }

    /* compiled from: HintHandler.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\n\u0010\u0002\u001a\u00060\u0000R\u00020\u00012\n\u0010\u0003\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Ll7/o$a;", "Ll7/o;", "prependHint", "appendHint", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ll7/o$a;Ll7/o$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: l7.o$d */
    public static final class d extends Lambda implements Function2<a, a, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EnumC43196w f172600d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC43153a1 f172601e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(EnumC43196w enumC43196w, AbstractC43153a1 abstractC43153a1) {
            super(2);
            this.f172600d = enumC43196w;
            this.f172601e = abstractC43153a1;
        }

        /* renamed from: a */
        public final void m136309a(@NotNull a prependHint, @NotNull a appendHint) {
            Intrinsics.checkNotNullParameter(prependHint, "prependHint");
            Intrinsics.checkNotNullParameter(appendHint, "appendHint");
            if (this.f172600d == EnumC43196w.PREPEND) {
                prependHint.m136304c(this.f172601e);
            } else {
                appendHint.m136304c(this.f172601e);
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(a aVar, a aVar2) {
            m136309a(aVar, aVar2);
            return Unit.f159932a;
        }
    }

    /* compiled from: HintHandler.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\n\u0010\u0002\u001a\u00060\u0000R\u00020\u00012\n\u0010\u0003\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Ll7/o$a;", "Ll7/o;", "prependHint", "appendHint", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ll7/o$a;Ll7/o$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: l7.o$e */
    public static final class e extends Lambda implements Function2<a, a, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC43153a1 f172602d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(AbstractC43153a1 abstractC43153a1) {
            super(2);
            this.f172602d = abstractC43153a1;
        }

        /* renamed from: a */
        public final void m136310a(@NotNull a prependHint, @NotNull a appendHint) {
            Intrinsics.checkNotNullParameter(prependHint, "prependHint");
            Intrinsics.checkNotNullParameter(appendHint, "appendHint");
            if (C43182p.m136316a(this.f172602d, prependHint.getValue(), EnumC43196w.PREPEND)) {
                prependHint.m136304c(this.f172602d);
            }
            if (C43182p.m136316a(this.f172602d, appendHint.getValue(), EnumC43196w.APPEND)) {
                appendHint.m136304c(this.f172602d);
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(a aVar, a aVar2) {
            m136310a(aVar, aVar2);
            return Unit.f159932a;
        }
    }

    /* renamed from: a */
    public final void m136298a(@NotNull EnumC43196w loadType, @NotNull AbstractC43153a1 viewportHint) {
        Intrinsics.checkNotNullParameter(loadType, "loadType");
        Intrinsics.checkNotNullParameter(viewportHint, "viewportHint");
        if (loadType == EnumC43196w.PREPEND || loadType == EnumC43196w.APPEND) {
            this.state.m136308d(null, new d(loadType, viewportHint));
            return;
        }
        throw new IllegalArgumentException(("invalid load type for reset: " + loadType).toString());
    }

    /* renamed from: b */
    public final AbstractC43153a1.a m136299b() {
        return this.state.getLastAccessHint();
    }

    @NotNull
    /* renamed from: c */
    public final InterfaceC5604i<AbstractC43153a1> m136300c(@NotNull EnumC43196w loadType) {
        Intrinsics.checkNotNullParameter(loadType, "loadType");
        int i14 = c.f172599a[loadType.ordinal()];
        if (i14 == 1) {
            return this.state.m136307c();
        }
        if (i14 == 2) {
            return this.state.m136305a();
        }
        throw new IllegalArgumentException("invalid load type for hints");
    }

    /* renamed from: d */
    public final void m136301d(@NotNull AbstractC43153a1 viewportHint) {
        Intrinsics.checkNotNullParameter(viewportHint, "viewportHint");
        this.state.m136308d(viewportHint instanceof AbstractC43153a1.a ? (AbstractC43153a1.a) viewportHint : null, new e(viewportHint));
    }
}

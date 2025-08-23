package p401l7;

import aw3.C5608k;
import aw3.InterfaceC5604i;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import p401l7.AbstractC43159d0;

/* compiled from: PagingData.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u0000 \u001a*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001:\u0001\u0013BE\b\u0000\u0012\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0016\b\u0002\u0010\f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000b0\n¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000bH\u0000¢\u0006\u0004\b\u000f\u0010\u0010R&\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u00038\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0007\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\t\u001a\u00020\b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\"\u0010\f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000b0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Ll7/l0;", "", "T", "Law3/i;", "Ll7/d0;", CancelUrlParams.flow, "Ll7/y0;", "uiReceiver", "Ll7/q;", "hintReceiver", "Lkotlin/Function0;", "Ll7/d0$b;", "cachedPageEvent", "<init>", "(Law3/i;Ll7/y0;Ll7/q;Lkotlin/jvm/functions/Function0;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ll7/d0$b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Law3/i;", "d", "()Law3/i;", "b", "Ll7/y0;", PhoneLaunchActivity.TAG, "()Ll7/y0;", "Ll7/q;", "e", "()Ll7/q;", "Lkotlin/jvm/functions/Function0;", "paging-common"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: l7.l0 */
/* loaded from: classes12.dex */
public final class C43175l0<T> {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: f */
    @NotNull
    public static final InterfaceC43201y0 f172488f = new c();

    /* renamed from: g */
    @NotNull
    public static final InterfaceC43184q f172489g = new b();

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5604i<AbstractC43159d0<T>> flow;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC43201y0 uiReceiver;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC43184q hintReceiver;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Function0<AbstractC43159d0.b<T>> cachedPageEvent;

    /* compiled from: PagingData.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "T", "", "g", "()Ljava/lang/Void;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: l7.l0$a */
    public static final class a extends Lambda implements Function0 {

        /* renamed from: d */
        public static final a f172494d = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Void invoke() {
            return null;
        }
    }

    /* compiled from: PagingData.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"l7/l0$b", "Ll7/q;", "Ll7/a1;", "viewportHint", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ll7/a1;)V", "paging-common"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: l7.l0$b */
    public static final class b implements InterfaceC43184q {
        @Override // p401l7.InterfaceC43184q
        /* renamed from: a */
        public void mo136125a(@NotNull AbstractC43153a1 viewportHint) {
            Intrinsics.checkNotNullParameter(viewportHint, "viewportHint");
        }
    }

    /* compiled from: PagingData.kt */
    @Metadata(m122959d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m122960d2 = {"l7/l0$c", "Ll7/y0;", "paging-common"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: l7.l0$c */
    public static final class c implements InterfaceC43201y0 {
    }

    /* compiled from: PagingData.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005\"\b\b\u0001\u0010\u0004*\u00020\u0001H\u0007¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\t\u001a\u00020\b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u000e\u001a\u00020\r8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Ll7/l0$d;", "", "<init>", "()V", "T", "Ll7/l0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ll7/l0;", "Ll7/y0;", "NOOP_UI_RECEIVER", "Ll7/y0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ll7/y0;", "Ll7/q;", "NOOP_HINT_RECEIVER", "Ll7/q;", "b", "()Ll7/q;", "paging-common"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: l7.l0$d, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        /* renamed from: a */
        public final <T> C43175l0<T> m136251a() {
            return new C43175l0<>(C5608k.m25661L(new AbstractC43159d0.d(C41063f.m123527n(), null, null)), m136253c(), m136252b(), null, 8, null);
        }

        @NotNull
        /* renamed from: b */
        public final InterfaceC43184q m136252b() {
            return C43175l0.f172489g;
        }

        @NotNull
        /* renamed from: c */
        public final InterfaceC43201y0 m136253c() {
            return C43175l0.f172488f;
        }

        public Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C43175l0(@NotNull InterfaceC5604i<? extends AbstractC43159d0<T>> flow, @NotNull InterfaceC43201y0 uiReceiver, @NotNull InterfaceC43184q hintReceiver, @NotNull Function0<AbstractC43159d0.b<T>> cachedPageEvent) {
        Intrinsics.checkNotNullParameter(flow, "flow");
        Intrinsics.checkNotNullParameter(uiReceiver, "uiReceiver");
        Intrinsics.checkNotNullParameter(hintReceiver, "hintReceiver");
        Intrinsics.checkNotNullParameter(cachedPageEvent, "cachedPageEvent");
        this.flow = flow;
        this.uiReceiver = uiReceiver;
        this.hintReceiver = hintReceiver;
        this.cachedPageEvent = cachedPageEvent;
    }

    /* renamed from: c */
    public final AbstractC43159d0.b<T> m136246c() {
        return this.cachedPageEvent.invoke();
    }

    @NotNull
    /* renamed from: d */
    public final InterfaceC5604i<AbstractC43159d0<T>> m136247d() {
        return this.flow;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final InterfaceC43184q getHintReceiver() {
        return this.hintReceiver;
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final InterfaceC43201y0 getUiReceiver() {
        return this.uiReceiver;
    }

    public /* synthetic */ C43175l0(InterfaceC5604i interfaceC5604i, InterfaceC43201y0 interfaceC43201y0, InterfaceC43184q interfaceC43184q, Function0 function0, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC5604i, interfaceC43201y0, interfaceC43184q, (i14 & 8) != 0 ? a.f172494d : function0);
    }
}

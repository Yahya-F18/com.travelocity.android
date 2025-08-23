package su1;

import androidx.compose.material.C2738f2;
import androidx.compose.material.EnumC2743g2;
import com.appsflyer.attribution.RequestError;
import com.expedia.bookings.fragment.PendingPointsDialogFragment;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import java.util.ArrayList;
import java.util.List;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p723x0.C81234l;
import p723x0.InterfaceC81233k;
import p723x0.InterfaceC81235m;
import re.CreditCardSheetContent;
import su1.BottomSheetState;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: BottomSheetState.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0081\b\u0018\u0000 '2\u00020\u0001:\u0001\u001aB#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010 R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010!R/\u0010\n\u001a\u0004\u0018\u00010\u00062\b\u0010\"\u001a\u0004\u0018\u00010\u00068F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b\u001a\u0010%\"\u0004\b&\u0010\rR\u0011\u0010)\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\b'\u0010(R\u0011\u0010*\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\b#\u0010(¨\u0006+"}, m122960d2 = {"Lsu1/t;", "", "Lxv3/o0;", "scope", "Landroidx/compose/material/f2;", "state", "Lre/iq;", "initialContent", "<init>", "(Lxv3/o0;Landroidx/compose/material/f2;Lre/iq;)V", "content", "", "g", "(Lre/iq;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lxv3/o0;", "getScope", "()Lxv3/o0;", "b", "Landroidx/compose/material/f2;", "()Landroidx/compose/material/f2;", "Lre/iq;", "<set-?>", "d", "Ln0/i1;", "()Lre/iq;", PhoneLaunchActivity.TAG, "e", "()Z", "isVisible", "isExpanded", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: su1.t, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class BottomSheetState {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: f */
    public static final int f279577f = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final InterfaceC84103o0 scope;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final C2738f2 state;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final CreditCardSheetContent initialContent;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 content;

    /* compiled from: BottomSheetState.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\f\u0012\u0004\u0012\u00020\t\u0012\u0002\b\u00030\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lsu1/t$a;", "", "<init>", "()V", "Lxv3/o0;", "scope", "Landroidx/compose/material/f2;", "state", "Lx0/k;", "Lsu1/t;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lxv3/o0;Landroidx/compose/material/f2;)Lx0/k;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: su1.t$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: d */
        public static final Pair m217883d(InterfaceC81235m Saver, BottomSheetState original) {
            List<CreditCardSheetContent.Content> listM200950a;
            Intrinsics.checkNotNullParameter(Saver, "$this$Saver");
            Intrinsics.checkNotNullParameter(original, "original");
            CreditCardSheetContent creditCardSheetContentM217874a = original.m217874a();
            ArrayList arrayList = null;
            String title = creditCardSheetContentM217874a != null ? creditCardSheetContentM217874a.getTitle() : null;
            CreditCardSheetContent creditCardSheetContentM217874a2 = original.m217874a();
            if (creditCardSheetContentM217874a2 != null && (listM200950a = creditCardSheetContentM217874a2.m200950a()) != null) {
                List<CreditCardSheetContent.Content> list = listM200950a;
                arrayList = new ArrayList(C41064g.m123540y(list, 10));
                for (CreditCardSheetContent.Content content : list) {
                    arrayList.add(C41063f.m123530q(content.getParagraph(), content.getTitle()));
                }
            }
            return TuplesKt.m122991a(title, arrayList);
        }

        /* renamed from: e */
        public static final BottomSheetState m217884e(InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2, Pair saveable) {
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(saveable, "saveable");
            String str = (String) saveable.m122970e();
            List list = (List) saveable.m122971f();
            if (list != null) {
                List<List> list2 = list;
                arrayList = new ArrayList(C41064g.m123540y(list2, 10));
                for (List list3 : list2) {
                    arrayList.add(new CreditCardSheetContent.Content((String) list3.get(0), (String) list3.get(1)));
                }
            } else {
                arrayList = null;
            }
            return new BottomSheetState(interfaceC84103o0, c2738f2, new CreditCardSheetContent(str, arrayList));
        }

        @NotNull
        /* renamed from: c */
        public final InterfaceC81233k<BottomSheetState, ?> m217885c(@NotNull final InterfaceC84103o0 scope, @NotNull final C2738f2 state) {
            Intrinsics.checkNotNullParameter(scope, "scope");
            Intrinsics.checkNotNullParameter(state, "state");
            return C81234l.m256829a(new Function2() { // from class: su1.r
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return BottomSheetState.Companion.m217883d((InterfaceC81235m) obj, (BottomSheetState) obj2);
                }
            }, new Function1() { // from class: su1.s
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return BottomSheetState.Companion.m217884e(scope, state, (Pair) obj);
                }
            });
        }

        public Companion() {
        }
    }

    /* compiled from: BottomSheetState.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.creditcard.presentation.composables.common.BottomSheetState$hide$1", m123675f = "BottomSheetState.kt", m123676l = {RequestError.NO_DEV_KEY}, m123677m = "invokeSuspend")
    /* renamed from: su1.t$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f279582d;

        public b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BottomSheetState.this.new b(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f279582d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C2738f2 state = BottomSheetState.this.getState();
                this.f279582d = 1;
                if (state.m10810j(this) == objM68194g) {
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
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: BottomSheetState.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.creditcard.presentation.composables.common.BottomSheetState$show$1", m123675f = "BottomSheetState.kt", m123676l = {PendingPointsDialogFragment.HOTEL_DAYS}, m123677m = "invokeSuspend")
    /* renamed from: su1.t$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f279584d;

        public c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BottomSheetState.this.new c(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f279584d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C2738f2 state = BottomSheetState.this.getState();
                this.f279584d = 1;
                if (state.m10814n(this) == objM68194g) {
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
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public BottomSheetState(@NotNull InterfaceC84103o0 scope, @NotNull C2738f2 state, CreditCardSheetContent creditCardSheetContent) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(state, "state");
        this.scope = scope;
        this.state = state;
        this.initialContent = creditCardSheetContent;
        this.content = C53513x2.m167685f(creditCardSheetContent, null, 2, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public final CreditCardSheetContent m217874a() {
        return (CreditCardSheetContent) this.content.getValue();
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final C2738f2 getState() {
        return this.state;
    }

    /* renamed from: c */
    public final void m217876c() {
        C84086k.m264625d(this.scope, null, null, new b(null), 3, null);
        m217879f(null);
    }

    /* renamed from: d */
    public final boolean m217877d() {
        return this.state.m10805e() == EnumC2743g2.Expanded;
    }

    /* renamed from: e */
    public final boolean m217878e() {
        return this.state.m10812l();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BottomSheetState)) {
            return false;
        }
        BottomSheetState bottomSheetState = (BottomSheetState) other;
        return Intrinsics.m123810e(this.scope, bottomSheetState.scope) && Intrinsics.m123810e(this.state, bottomSheetState.state) && Intrinsics.m123810e(this.initialContent, bottomSheetState.initialContent);
    }

    /* renamed from: f */
    public final void m217879f(CreditCardSheetContent creditCardSheetContent) {
        this.content.setValue(creditCardSheetContent);
    }

    /* renamed from: g */
    public final void m217880g(@NotNull CreditCardSheetContent content) {
        Intrinsics.checkNotNullParameter(content, "content");
        m217879f(content);
        C84086k.m264625d(this.scope, null, null, new c(null), 3, null);
    }

    public int hashCode() {
        int iHashCode = ((this.scope.hashCode() * 31) + this.state.hashCode()) * 31;
        CreditCardSheetContent creditCardSheetContent = this.initialContent;
        return iHashCode + (creditCardSheetContent == null ? 0 : creditCardSheetContent.hashCode());
    }

    @NotNull
    public String toString() {
        return "BottomSheetState(scope=" + this.scope + ", state=" + this.state + ", initialContent=" + this.initialContent + ")";
    }

    public /* synthetic */ BottomSheetState(InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2, CreditCardSheetContent creditCardSheetContent, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC84103o0, c2738f2, (i14 & 4) != 0 ? null : creditCardSheetContent);
    }
}

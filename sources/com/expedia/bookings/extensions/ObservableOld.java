package com.expedia.bookings.extensions;

import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.functions.Function7;
import kotlin.jvm.functions.Function8;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ws3.AbstractC80849q;
import zs3.InterfaceC88513c;
import zs3.InterfaceC88518h;
import zs3.InterfaceC88519i;
import zs3.InterfaceC88520j;
import zs3.InterfaceC88521k;
import zs3.InterfaceC88522l;
import zs3.InterfaceC88523m;

/* compiled from: ObservableExtensions.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jg\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00020\u0007\"\b\b\u0000\u0010\u0004*\u00020\u0001\"\b\b\u0001\u0010\u0005*\u00020\u0001\"\b\b\u0002\u0010\u0006*\u00020\u00012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00010\u00072\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0085\u0001\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00030\u0007\"\b\b\u0000\u0010\u0004*\u00020\u0001\"\b\b\u0001\u0010\u0005*\u00020\u0001\"\b\b\u0002\u0010\u000e*\u00020\u0001\"\b\b\u0003\u0010\u0006*\u00020\u00012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00010\u00072\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00020\u00072\u001e\u0010\u000b\u001a\u001a\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0010¢\u0006\u0004\b\f\u0010\u0011J£\u0001\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00040\u0007\"\b\b\u0000\u0010\u0004*\u00020\u0001\"\b\b\u0001\u0010\u0005*\u00020\u0001\"\b\b\u0002\u0010\u000e*\u00020\u0001\"\b\b\u0003\u0010\u0012*\u00020\u0001\"\b\b\u0004\u0010\u0006*\u00020\u00012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00010\u00072\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00020\u00072\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00030\u00072$\u0010\u000b\u001a \u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u00040\u0014¢\u0006\u0004\b\f\u0010\u0015Jß\u0001\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00060\u0007\"\b\b\u0000\u0010\u0004*\u00020\u0001\"\b\b\u0001\u0010\u0005*\u00020\u0001\"\b\b\u0002\u0010\u000e*\u00020\u0001\"\b\b\u0003\u0010\u0012*\u00020\u0001\"\b\b\u0004\u0010\u0016*\u00020\u0001\"\b\b\u0005\u0010\u0017*\u00020\u0001\"\b\b\u0006\u0010\u0006*\u00020\u00012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00010\u00072\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00020\u00072\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00030\u00072\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00040\u00072\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00050\u000720\u0010\u000b\u001a,\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u0004\u0012\u0004\u0012\u00028\u0005\u0012\u0004\u0012\u00028\u00060\u001a¢\u0006\u0004\b\f\u0010\u001bJý\u0001\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00070\u0007\"\b\b\u0000\u0010\u0004*\u00020\u0001\"\b\b\u0001\u0010\u0005*\u00020\u0001\"\b\b\u0002\u0010\u000e*\u00020\u0001\"\b\b\u0003\u0010\u0012*\u00020\u0001\"\b\b\u0004\u0010\u0016*\u00020\u0001\"\b\b\u0005\u0010\u0017*\u00020\u0001\"\b\b\u0006\u0010\u001c*\u00020\u0001\"\b\b\u0007\u0010\u0006*\u00020\u00012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00010\u00072\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00020\u00072\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00030\u00072\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00040\u00072\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00050\u00072\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00060\u000726\u0010\u000b\u001a2\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u0004\u0012\u0004\u0012\u00028\u0005\u0012\u0004\u0012\u00028\u0006\u0012\u0004\u0012\u00028\u00070\u001e¢\u0006\u0004\b\f\u0010\u001fJÁ\u0001\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00050\u0007\"\b\b\u0000\u0010\u0004*\u00020\u0001\"\b\b\u0001\u0010\u0005*\u00020\u0001\"\b\b\u0002\u0010\u000e*\u00020\u0001\"\b\b\u0003\u0010\u0012*\u00020\u0001\"\b\b\u0004\u0010\u0016*\u00020\u0001\"\b\b\u0005\u0010\u0006*\u00020\u00012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00010\u00072\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00020\u00072\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00030\u00072\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00040\u00072*\u0010\u000b\u001a&\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u0004\u0012\u0004\u0012\u00028\u00050 ¢\u0006\u0004\b\f\u0010!J\u009b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00028\b0\u0007\"\b\b\u0000\u0010\u0004*\u00020\u0001\"\b\b\u0001\u0010\u0005*\u00020\u0001\"\b\b\u0002\u0010\u000e*\u00020\u0001\"\b\b\u0003\u0010\u0012*\u00020\u0001\"\b\b\u0004\u0010\u0016*\u00020\u0001\"\b\b\u0005\u0010\u0017*\u00020\u0001\"\b\b\u0006\u0010\u001c*\u00020\u0001\"\b\b\u0007\u0010\"*\u00020\u0001\"\b\b\b\u0010\u0006*\u00020\u00012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00010\u00072\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00020\u00072\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00030\u00072\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00040\u00072\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00050\u00072\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00060\u00072\f\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00070\u00072<\u0010\u000b\u001a8\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u0004\u0012\u0004\u0012\u00028\u0005\u0012\u0004\u0012\u00028\u0006\u0012\u0004\u0012\u00028\u0007\u0012\u0004\u0012\u00028\b0$¢\u0006\u0004\b\f\u0010%Jg\u0010&\u001a\b\u0012\u0004\u0012\u00028\u00020\u0007\"\b\b\u0000\u0010\u0004*\u00020\u0001\"\b\b\u0001\u0010\u0005*\u00020\u0001\"\b\b\u0002\u0010\u0006*\u00020\u00012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00010\u00072\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\n¢\u0006\u0004\b&\u0010\rJ\u0085\u0001\u0010&\u001a\b\u0012\u0004\u0012\u00028\u00030\u0007\"\b\b\u0000\u0010\u0004*\u00020\u0001\"\b\b\u0001\u0010\u0005*\u00020\u0001\"\b\b\u0002\u0010\u000e*\u00020\u0001\"\b\b\u0003\u0010\u0006*\u00020\u00012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00010\u00072\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00020\u00072\u001e\u0010\u000b\u001a\u001a\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0010¢\u0006\u0004\b&\u0010\u0011J£\u0001\u0010&\u001a\b\u0012\u0004\u0012\u00028\u00040\u0007\"\b\b\u0000\u0010\u0004*\u00020\u0001\"\b\b\u0001\u0010\u0005*\u00020\u0001\"\b\b\u0002\u0010\u000e*\u00020\u0001\"\b\b\u0003\u0010\u0012*\u00020\u0001\"\b\b\u0004\u0010\u0006*\u00020\u00012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00010\u00072\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00020\u00072\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00030\u00072$\u0010\u000b\u001a \u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u00040\u0014¢\u0006\u0004\b&\u0010\u0015¨\u0006'"}, m122960d2 = {"Lcom/expedia/bookings/extensions/ObservableOld;", "", "<init>", "()V", "T1", "T2", "R", "Lws3/q;", "o1", "o2", "Lkotlin/Function2;", "block", "combineLatest", "(Lws3/q;Lws3/q;Lkotlin/jvm/functions/Function2;)Lws3/q;", "T3", "o3", "Lkotlin/Function3;", "(Lws3/q;Lws3/q;Lws3/q;Lkotlin/jvm/functions/Function3;)Lws3/q;", "T4", "o4", "Lkotlin/Function4;", "(Lws3/q;Lws3/q;Lws3/q;Lws3/q;Lkotlin/jvm/functions/Function4;)Lws3/q;", "T5", "T6", "o5", "o6", "Lkotlin/Function6;", "(Lws3/q;Lws3/q;Lws3/q;Lws3/q;Lws3/q;Lws3/q;Lkotlin/jvm/functions/Function6;)Lws3/q;", "T7", "o7", "Lkotlin/Function7;", "(Lws3/q;Lws3/q;Lws3/q;Lws3/q;Lws3/q;Lws3/q;Lws3/q;Lkotlin/jvm/functions/Function7;)Lws3/q;", "Lkotlin/Function5;", "(Lws3/q;Lws3/q;Lws3/q;Lws3/q;Lws3/q;Lkotlin/jvm/functions/Function5;)Lws3/q;", "T8", "o8", "Lkotlin/Function8;", "(Lws3/q;Lws3/q;Lws3/q;Lws3/q;Lws3/q;Lws3/q;Lws3/q;Lws3/q;Lkotlin/jvm/functions/Function8;)Lws3/q;", "zip", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ObservableOld {

    @NotNull
    public static final ObservableOld INSTANCE = new ObservableOld();

    private ObservableOld() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object combineLatest$lambda$0(Function2 function2, Object t14, Object t24) {
        Intrinsics.checkNotNullParameter(t14, "t1");
        Intrinsics.checkNotNullParameter(t24, "t2");
        return function2.invoke(t14, t24);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object combineLatest$lambda$1(Function3 function3, Object t14, Object t24, Object t34) {
        Intrinsics.checkNotNullParameter(t14, "t1");
        Intrinsics.checkNotNullParameter(t24, "t2");
        Intrinsics.checkNotNullParameter(t34, "t3");
        return function3.invoke(t14, t24, t34);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object combineLatest$lambda$2(Function4 function4, Object t14, Object t24, Object t34, Object t44) {
        Intrinsics.checkNotNullParameter(t14, "t1");
        Intrinsics.checkNotNullParameter(t24, "t2");
        Intrinsics.checkNotNullParameter(t34, "t3");
        Intrinsics.checkNotNullParameter(t44, "t4");
        return function4.invoke(t14, t24, t34, t44);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object combineLatest$lambda$3(Function6 function6, Object t14, Object t24, Object t34, Object t44, Object t54, Object t64) {
        Intrinsics.checkNotNullParameter(t14, "t1");
        Intrinsics.checkNotNullParameter(t24, "t2");
        Intrinsics.checkNotNullParameter(t34, "t3");
        Intrinsics.checkNotNullParameter(t44, "t4");
        Intrinsics.checkNotNullParameter(t54, "t5");
        Intrinsics.checkNotNullParameter(t64, "t6");
        return function6.mo10115p(t14, t24, t34, t44, t54, t64);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object combineLatest$lambda$4(Function7 function7, Object t14, Object t24, Object t34, Object t44, Object t54, Object t64, Object t74) {
        Intrinsics.checkNotNullParameter(t14, "t1");
        Intrinsics.checkNotNullParameter(t24, "t2");
        Intrinsics.checkNotNullParameter(t34, "t3");
        Intrinsics.checkNotNullParameter(t44, "t4");
        Intrinsics.checkNotNullParameter(t54, "t5");
        Intrinsics.checkNotNullParameter(t64, "t6");
        Intrinsics.checkNotNullParameter(t74, "t7");
        return function7.invoke(t14, t24, t34, t44, t54, t64, t74);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object combineLatest$lambda$5(Function5 function5, Object t14, Object t24, Object t34, Object t44, Object t54) {
        Intrinsics.checkNotNullParameter(t14, "t1");
        Intrinsics.checkNotNullParameter(t24, "t2");
        Intrinsics.checkNotNullParameter(t34, "t3");
        Intrinsics.checkNotNullParameter(t44, "t4");
        Intrinsics.checkNotNullParameter(t54, "t5");
        return function5.invoke(t14, t24, t34, t44, t54);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object combineLatest$lambda$6(Function8 function8, Object t14, Object t24, Object t34, Object t44, Object t54, Object t64, Object t74, Object t84) {
        Intrinsics.checkNotNullParameter(t14, "t1");
        Intrinsics.checkNotNullParameter(t24, "t2");
        Intrinsics.checkNotNullParameter(t34, "t3");
        Intrinsics.checkNotNullParameter(t44, "t4");
        Intrinsics.checkNotNullParameter(t54, "t5");
        Intrinsics.checkNotNullParameter(t64, "t6");
        Intrinsics.checkNotNullParameter(t74, "t7");
        Intrinsics.checkNotNullParameter(t84, "t8");
        return function8.mo123773o(t14, t24, t34, t44, t54, t64, t74, t84);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object zip$lambda$7(Function2 function2, Object t14, Object t24) {
        Intrinsics.checkNotNullParameter(t14, "t1");
        Intrinsics.checkNotNullParameter(t24, "t2");
        return function2.invoke(t14, t24);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object zip$lambda$8(Function3 function3, Object t14, Object t24, Object t34) {
        Intrinsics.checkNotNullParameter(t14, "t1");
        Intrinsics.checkNotNullParameter(t24, "t2");
        Intrinsics.checkNotNullParameter(t34, "t3");
        return function3.invoke(t14, t24, t34);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object zip$lambda$9(Function4 function4, Object t14, Object t24, Object t34, Object t44) {
        Intrinsics.checkNotNullParameter(t14, "t1");
        Intrinsics.checkNotNullParameter(t24, "t2");
        Intrinsics.checkNotNullParameter(t34, "t3");
        Intrinsics.checkNotNullParameter(t44, "t4");
        return function4.invoke(t14, t24, t34, t44);
    }

    @NotNull
    public final <T1, T2, R> AbstractC80849q<R> combineLatest(@NotNull AbstractC80849q<T1> o14, @NotNull AbstractC80849q<T2> o24, @NotNull final Function2<? super T1, ? super T2, ? extends R> block) {
        Intrinsics.checkNotNullParameter(o14, "o1");
        Intrinsics.checkNotNullParameter(o24, "o2");
        Intrinsics.checkNotNullParameter(block, "block");
        AbstractC80849q<R> abstractC80849qCombineLatest = AbstractC80849q.combineLatest(o14, o24, new InterfaceC88513c() { // from class: com.expedia.bookings.extensions.r
            @Override // zs3.InterfaceC88513c
            public final Object apply(Object obj, Object obj2) {
                return ObservableOld.combineLatest$lambda$0(block, obj, obj2);
            }
        });
        Intrinsics.checkNotNullExpressionValue(abstractC80849qCombineLatest, "combineLatest(...)");
        return abstractC80849qCombineLatest;
    }

    @NotNull
    public final <T1, T2, R> AbstractC80849q<R> zip(@NotNull AbstractC80849q<T1> o14, @NotNull AbstractC80849q<T2> o24, @NotNull final Function2<? super T1, ? super T2, ? extends R> block) {
        Intrinsics.checkNotNullParameter(o14, "o1");
        Intrinsics.checkNotNullParameter(o24, "o2");
        Intrinsics.checkNotNullParameter(block, "block");
        AbstractC80849q<R> abstractC80849qZip = AbstractC80849q.zip(o14, o24, new InterfaceC88513c() { // from class: com.expedia.bookings.extensions.y
            @Override // zs3.InterfaceC88513c
            public final Object apply(Object obj, Object obj2) {
                return ObservableOld.zip$lambda$7(block, obj, obj2);
            }
        });
        Intrinsics.checkNotNullExpressionValue(abstractC80849qZip, "zip(...)");
        return abstractC80849qZip;
    }

    @NotNull
    public final <T1, T2, T3, R> AbstractC80849q<R> combineLatest(@NotNull AbstractC80849q<T1> o14, @NotNull AbstractC80849q<T2> o24, @NotNull AbstractC80849q<T3> o34, @NotNull final Function3<? super T1, ? super T2, ? super T3, ? extends R> block) {
        Intrinsics.checkNotNullParameter(o14, "o1");
        Intrinsics.checkNotNullParameter(o24, "o2");
        Intrinsics.checkNotNullParameter(o34, "o3");
        Intrinsics.checkNotNullParameter(block, "block");
        AbstractC80849q<R> abstractC80849qCombineLatest = AbstractC80849q.combineLatest(o14, o24, o34, new InterfaceC88518h() { // from class: com.expedia.bookings.extensions.q
            @Override // zs3.InterfaceC88518h
            public final Object apply(Object obj, Object obj2, Object obj3) {
                return ObservableOld.combineLatest$lambda$1(block, obj, obj2, obj3);
            }
        });
        Intrinsics.checkNotNullExpressionValue(abstractC80849qCombineLatest, "combineLatest(...)");
        return abstractC80849qCombineLatest;
    }

    @NotNull
    public final <T1, T2, T3, R> AbstractC80849q<R> zip(@NotNull AbstractC80849q<T1> o14, @NotNull AbstractC80849q<T2> o24, @NotNull AbstractC80849q<T3> o34, @NotNull final Function3<? super T1, ? super T2, ? super T3, ? extends R> block) {
        Intrinsics.checkNotNullParameter(o14, "o1");
        Intrinsics.checkNotNullParameter(o24, "o2");
        Intrinsics.checkNotNullParameter(o34, "o3");
        Intrinsics.checkNotNullParameter(block, "block");
        AbstractC80849q<R> abstractC80849qZip = AbstractC80849q.zip(o14, o24, o34, new InterfaceC88518h() { // from class: com.expedia.bookings.extensions.t
            @Override // zs3.InterfaceC88518h
            public final Object apply(Object obj, Object obj2, Object obj3) {
                return ObservableOld.zip$lambda$8(block, obj, obj2, obj3);
            }
        });
        Intrinsics.checkNotNullExpressionValue(abstractC80849qZip, "zip(...)");
        return abstractC80849qZip;
    }

    @NotNull
    public final <T1, T2, T3, T4, R> AbstractC80849q<R> combineLatest(@NotNull AbstractC80849q<T1> o14, @NotNull AbstractC80849q<T2> o24, @NotNull AbstractC80849q<T3> o34, @NotNull AbstractC80849q<T4> o44, @NotNull final Function4<? super T1, ? super T2, ? super T3, ? super T4, ? extends R> block) {
        Intrinsics.checkNotNullParameter(o14, "o1");
        Intrinsics.checkNotNullParameter(o24, "o2");
        Intrinsics.checkNotNullParameter(o34, "o3");
        Intrinsics.checkNotNullParameter(o44, "o4");
        Intrinsics.checkNotNullParameter(block, "block");
        AbstractC80849q<R> abstractC80849qCombineLatest = AbstractC80849q.combineLatest(o14, o24, o34, o44, new InterfaceC88519i() { // from class: com.expedia.bookings.extensions.p
            @Override // zs3.InterfaceC88519i
            public final Object apply(Object obj, Object obj2, Object obj3, Object obj4) {
                return ObservableOld.combineLatest$lambda$2(block, obj, obj2, obj3, obj4);
            }
        });
        Intrinsics.checkNotNullExpressionValue(abstractC80849qCombineLatest, "combineLatest(...)");
        return abstractC80849qCombineLatest;
    }

    @NotNull
    public final <T1, T2, T3, T4, R> AbstractC80849q<R> zip(@NotNull AbstractC80849q<T1> o14, @NotNull AbstractC80849q<T2> o24, @NotNull AbstractC80849q<T3> o34, @NotNull AbstractC80849q<T4> o44, @NotNull final Function4<? super T1, ? super T2, ? super T3, ? super T4, ? extends R> block) {
        Intrinsics.checkNotNullParameter(o14, "o1");
        Intrinsics.checkNotNullParameter(o24, "o2");
        Intrinsics.checkNotNullParameter(o34, "o3");
        Intrinsics.checkNotNullParameter(o44, "o4");
        Intrinsics.checkNotNullParameter(block, "block");
        AbstractC80849q<R> abstractC80849qZip = AbstractC80849q.zip(o14, o24, o34, o44, new InterfaceC88519i() { // from class: com.expedia.bookings.extensions.x
            @Override // zs3.InterfaceC88519i
            public final Object apply(Object obj, Object obj2, Object obj3, Object obj4) {
                return ObservableOld.zip$lambda$9(block, obj, obj2, obj3, obj4);
            }
        });
        Intrinsics.checkNotNullExpressionValue(abstractC80849qZip, "zip(...)");
        return abstractC80849qZip;
    }

    @NotNull
    public final <T1, T2, T3, T4, T5, T6, R> AbstractC80849q<R> combineLatest(@NotNull AbstractC80849q<T1> o14, @NotNull AbstractC80849q<T2> o24, @NotNull AbstractC80849q<T3> o34, @NotNull AbstractC80849q<T4> o44, @NotNull AbstractC80849q<T5> o54, @NotNull AbstractC80849q<T6> o64, @NotNull final Function6<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? extends R> block) {
        Intrinsics.checkNotNullParameter(o14, "o1");
        Intrinsics.checkNotNullParameter(o24, "o2");
        Intrinsics.checkNotNullParameter(o34, "o3");
        Intrinsics.checkNotNullParameter(o44, "o4");
        Intrinsics.checkNotNullParameter(o54, "o5");
        Intrinsics.checkNotNullParameter(o64, "o6");
        Intrinsics.checkNotNullParameter(block, "block");
        AbstractC80849q<R> abstractC80849qCombineLatest = AbstractC80849q.combineLatest(o14, o24, o34, o44, o54, o64, new InterfaceC88521k() { // from class: com.expedia.bookings.extensions.v
            @Override // zs3.InterfaceC88521k
            /* renamed from: a */
            public final Object mo40996a(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
                return ObservableOld.combineLatest$lambda$3(block, obj, obj2, obj3, obj4, obj5, obj6);
            }
        });
        Intrinsics.checkNotNullExpressionValue(abstractC80849qCombineLatest, "combineLatest(...)");
        return abstractC80849qCombineLatest;
    }

    @NotNull
    public final <T1, T2, T3, T4, T5, T6, T7, R> AbstractC80849q<R> combineLatest(@NotNull AbstractC80849q<T1> o14, @NotNull AbstractC80849q<T2> o24, @NotNull AbstractC80849q<T3> o34, @NotNull AbstractC80849q<T4> o44, @NotNull AbstractC80849q<T5> o54, @NotNull AbstractC80849q<T6> o64, @NotNull AbstractC80849q<T7> o74, @NotNull final Function7<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? extends R> block) {
        Intrinsics.checkNotNullParameter(o14, "o1");
        Intrinsics.checkNotNullParameter(o24, "o2");
        Intrinsics.checkNotNullParameter(o34, "o3");
        Intrinsics.checkNotNullParameter(o44, "o4");
        Intrinsics.checkNotNullParameter(o54, "o5");
        Intrinsics.checkNotNullParameter(o64, "o6");
        Intrinsics.checkNotNullParameter(o74, "o7");
        Intrinsics.checkNotNullParameter(block, "block");
        AbstractC80849q<R> abstractC80849qCombineLatest = AbstractC80849q.combineLatest(o14, o24, o34, o44, o54, o64, o74, new InterfaceC88522l() { // from class: com.expedia.bookings.extensions.w
            @Override // zs3.InterfaceC88522l
            public final Object apply(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7) {
                return ObservableOld.combineLatest$lambda$4(block, obj, obj2, obj3, obj4, obj5, obj6, obj7);
            }
        });
        Intrinsics.checkNotNullExpressionValue(abstractC80849qCombineLatest, "combineLatest(...)");
        return abstractC80849qCombineLatest;
    }

    @NotNull
    public final <T1, T2, T3, T4, T5, R> AbstractC80849q<R> combineLatest(@NotNull AbstractC80849q<T1> o14, @NotNull AbstractC80849q<T2> o24, @NotNull AbstractC80849q<T3> o34, @NotNull AbstractC80849q<T4> o44, @NotNull AbstractC80849q<T5> o54, @NotNull final Function5<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? extends R> block) {
        Intrinsics.checkNotNullParameter(o14, "o1");
        Intrinsics.checkNotNullParameter(o24, "o2");
        Intrinsics.checkNotNullParameter(o34, "o3");
        Intrinsics.checkNotNullParameter(o44, "o4");
        Intrinsics.checkNotNullParameter(o54, "o5");
        Intrinsics.checkNotNullParameter(block, "block");
        AbstractC80849q<R> abstractC80849qCombineLatest = AbstractC80849q.combineLatest(o14, o24, o34, o44, o54, new InterfaceC88520j() { // from class: com.expedia.bookings.extensions.u
            @Override // zs3.InterfaceC88520j
            public final Object apply(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
                return ObservableOld.combineLatest$lambda$5(block, obj, obj2, obj3, obj4, obj5);
            }
        });
        Intrinsics.checkNotNullExpressionValue(abstractC80849qCombineLatest, "combineLatest(...)");
        return abstractC80849qCombineLatest;
    }

    @NotNull
    public final <T1, T2, T3, T4, T5, T6, T7, T8, R> AbstractC80849q<R> combineLatest(@NotNull AbstractC80849q<T1> o14, @NotNull AbstractC80849q<T2> o24, @NotNull AbstractC80849q<T3> o34, @NotNull AbstractC80849q<T4> o44, @NotNull AbstractC80849q<T5> o54, @NotNull AbstractC80849q<T6> o64, @NotNull AbstractC80849q<T7> o74, @NotNull AbstractC80849q<T8> o84, @NotNull final Function8<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? extends R> block) {
        Intrinsics.checkNotNullParameter(o14, "o1");
        Intrinsics.checkNotNullParameter(o24, "o2");
        Intrinsics.checkNotNullParameter(o34, "o3");
        Intrinsics.checkNotNullParameter(o44, "o4");
        Intrinsics.checkNotNullParameter(o54, "o5");
        Intrinsics.checkNotNullParameter(o64, "o6");
        Intrinsics.checkNotNullParameter(o74, "o7");
        Intrinsics.checkNotNullParameter(o84, "o8");
        Intrinsics.checkNotNullParameter(block, "block");
        AbstractC80849q<R> abstractC80849qCombineLatest = AbstractC80849q.combineLatest(o14, o24, o34, o44, o54, o64, o74, o84, new InterfaceC88523m() { // from class: com.expedia.bookings.extensions.s
            @Override // zs3.InterfaceC88523m
            /* renamed from: a */
            public final Object mo40995a(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8) {
                return ObservableOld.combineLatest$lambda$6(block, obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8);
            }
        });
        Intrinsics.checkNotNullExpressionValue(abstractC80849qCombineLatest, "combineLatest(...)");
        return abstractC80849qCombineLatest;
    }
}

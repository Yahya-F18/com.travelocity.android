package com.expedia.bookings.storefront;

import androidx.compose.foundation.lazy.InterfaceC2135l;
import androidx.compose.foundation.lazy.LazyListState;
import aw3.C5608k;
import aw3.InterfaceC5604i;
import com.expedia.bookings.androidcommon.uilistitem.StorefrontItem;
import du3.C23268a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C53493s2;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import xv3.InterfaceC84103o0;

/* compiled from: StorefrontScreen.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.bookings.storefront.StorefrontScreenKt$StorefrontScreen$3$1$7$1", m123675f = "StorefrontScreen.kt", m123676l = {400}, m123677m = "invokeSuspend")
/* loaded from: classes5.dex */
public final class StorefrontScreenKt$StorefrontScreen$3$1$7$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ LazyListState $lazyListState;
    final /* synthetic */ Function1<Object, Unit> $onImpression;
    final /* synthetic */ StorefrontState $state;
    int label;

    /* compiled from: StorefrontScreen.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"", "Landroidx/compose/foundation/lazy/l;", "lazyListItemInfo", "", "<anonymous>", "(Ljava/util/List;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.storefront.StorefrontScreenKt$StorefrontScreen$3$1$7$1$2", m123675f = "StorefrontScreen.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: com.expedia.bookings.storefront.StorefrontScreenKt$StorefrontScreen$3$1$7$1$2 */
    public static final class C126542 extends SuspendLambda implements Function2<List<? extends InterfaceC2135l>, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<Object, Unit> $onImpression;
        final /* synthetic */ StorefrontState $state;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C126542(Function1<Object, Unit> function1, StorefrontState storefrontState, Continuation<? super C126542> continuation) {
            super(2, continuation);
            this.$onImpression = function1;
            this.$state = storefrontState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C126542 c126542 = new C126542(this.$onImpression, this.$state, continuation);
            c126542.L$0 = obj;
            return c126542;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            List list = (List) this.L$0;
            StorefrontState storefrontState = this.$state;
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                StorefrontItem storefrontItem = (StorefrontItem) CollectionsKt.m123365x0(storefrontState.getListItems(), ((InterfaceC2135l) it.next()).getIndex());
                if (storefrontItem != null) {
                    arrayList.add(storefrontItem);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : arrayList) {
                if (obj2 instanceof Impressionable) {
                    arrayList2.add(obj2);
                }
            }
            ArrayList arrayList3 = new ArrayList(C41064g.m123540y(arrayList2, 10));
            Iterator it4 = arrayList2.iterator();
            while (it4.hasNext()) {
                arrayList3.add(((Impressionable) it4.next()).impression());
            }
            this.$onImpression.invoke(arrayList3);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(List<? extends InterfaceC2135l> list, Continuation<? super Unit> continuation) {
            return ((C126542) create(list, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StorefrontScreenKt$StorefrontScreen$3$1$7$1(LazyListState lazyListState, Function1<Object, Unit> function1, StorefrontState storefrontState, Continuation<? super StorefrontScreenKt$StorefrontScreen$3$1$7$1> continuation) {
        super(2, continuation);
        this.$lazyListState = lazyListState;
        this.$onImpression = function1;
        this.$state = storefrontState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StorefrontScreenKt$StorefrontScreen$3$1$7$1(this.$lazyListState, this.$onImpression, this.$state, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM68194g = C23268a.m68194g();
        int i14 = this.label;
        if (i14 == 0) {
            ResultKt.m122984b(obj);
            final LazyListState lazyListState = this.$lazyListState;
            InterfaceC5604i interfaceC5604iM25707t = C5608k.m25707t(C53493s2.m167632s(new Function0<List<? extends InterfaceC2135l>>() { // from class: com.expedia.bookings.storefront.StorefrontScreenKt$StorefrontScreen$3$1$7$1.1
                @Override // kotlin.jvm.functions.Function0
                public final List<? extends InterfaceC2135l> invoke() {
                    return lazyListState.m7718t().mo7673h();
                }
            }));
            C126542 c126542 = new C126542(this.$onImpression, this.$state, null);
            this.label = 1;
            if (C5608k.m25696k(interfaceC5604iM25707t, c126542, this) == objM68194g) {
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
        return ((StorefrontScreenKt$StorefrontScreen$3$1$7$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}

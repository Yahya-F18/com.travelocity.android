package com.expedia.bookings.androidcommon.extensions;

import androidx.view.AbstractC4088e0;
import androidx.view.C4097h0;
import androidx.view.InterfaceC4106k0;
import androidx.view.InterfaceC4149x;
import com.expedia.bookings.androidcommon.utils.Event;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LiveDataExtensions.kt */
@Metadata(m122959d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u001aS\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\b\"\u0004\b\u0000\u0010\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0014\b\u0004\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060\u0005H\u0087\bø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u001ae\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00020\u0001\"\u0006\b\u0000\u0010\u000b\u0018\u0001\"\u0006\b\u0001\u0010\f\u0018\u0001\"\u0006\b\u0002\u0010\r\u0018\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00010\u00012\u001a\b\u0004\u0010\u0010\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u000fH\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a_\u0010\u0016\u001a\u00020\u0006\"\u0004\b\u0000\u0010\u000b\"\u0004\b\u0001\u0010\f*\u0006\u0012\u0002\b\u00030\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00010\u00012\u001a\b\u0004\u0010\u0010\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\u00060\u000fH\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u001aQ\u0010\u0019\u001a\u00020\u0006\"\u0006\b\u0000\u0010\u000b\u0018\u0001\"\u0006\b\u0001\u0010\f\u0018\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00132\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00010\u00012\u0014\b\u0004\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\u00060\u0005H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001a\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u001b"}, m122960d2 = {"T", "Landroidx/lifecycle/e0;", "Lcom/expedia/bookings/androidcommon/utils/Event;", "Landroidx/lifecycle/x;", "owner", "Lkotlin/Function1;", "", "onChanged", "Landroidx/lifecycle/k0;", "observeEvent", "(Landroidx/lifecycle/e0;Landroidx/lifecycle/x;Lkotlin/jvm/functions/Function1;)Landroidx/lifecycle/k0;", "P1", "P2", "R", "other", "Lkotlin/Function2;", "combiner", "combine", "(Landroidx/lifecycle/e0;Landroidx/lifecycle/e0;Lkotlin/jvm/functions/Function2;)Landroidx/lifecycle/e0;", "Landroidx/lifecycle/h0;", "source1", "source2", "addSources", "(Landroidx/lifecycle/h0;Landroidx/lifecycle/e0;Landroidx/lifecycle/e0;Lkotlin/jvm/functions/Function2;)V", "source", "safeAddSource", "(Landroidx/lifecycle/h0;Landroidx/lifecycle/e0;Lkotlin/jvm/functions/Function1;)V", "AndroidCommon_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class LiveDataExtensionsKt {
    /* JADX WARN: Multi-variable type inference failed */
    public static final <P1, P2> void addSources(@NotNull C4097h0<?> c4097h0, @NotNull final AbstractC4088e0<P1> source1, @NotNull final AbstractC4088e0<P2> source2, @NotNull final Function2<? super P1, ? super P2, Unit> combiner) {
        Intrinsics.checkNotNullParameter(c4097h0, "<this>");
        Intrinsics.checkNotNullParameter(source1, "source1");
        Intrinsics.checkNotNullParameter(source2, "source2");
        Intrinsics.checkNotNullParameter(combiner, "combiner");
        c4097h0.m18699q(source1, new LiveDataExtensionsKt$sam$i$androidx_lifecycle_Observer$0(new Function1<P1, Unit>() { // from class: com.expedia.bookings.androidcommon.extensions.LiveDataExtensionsKt.addSources.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
                invoke2((C101991<P1>) obj);
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(P1 p14) {
                Object objM18665f = source2.m18665f();
                if (objM18665f != null) {
                    combiner.invoke(p14, objM18665f);
                }
            }
        }));
        c4097h0.m18699q(source2, new LiveDataExtensionsKt$sam$i$androidx_lifecycle_Observer$0(new Function1<P2, Unit>() { // from class: com.expedia.bookings.androidcommon.extensions.LiveDataExtensionsKt.addSources.2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
                invoke2((C102002<P2>) obj);
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(P2 p24) {
                Object objM18665f = source1.m18665f();
                if (objM18665f != null) {
                    combiner.invoke(objM18665f, p24);
                }
            }
        }));
    }

    public static final /* synthetic */ <P1, P2, R> AbstractC4088e0<R> combine(final AbstractC4088e0<P1> abstractC4088e0, final AbstractC4088e0<P2> other, final Function2<? super P1, ? super P2, ? extends R> combiner) {
        Intrinsics.checkNotNullParameter(abstractC4088e0, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        Intrinsics.checkNotNullParameter(combiner, "combiner");
        final C4097h0 c4097h0 = new C4097h0();
        Intrinsics.m123817l();
        c4097h0.m18699q(abstractC4088e0, new LiveDataExtensionsKt$sam$i$androidx_lifecycle_Observer$0(new Function1<P1, Unit>() { // from class: com.expedia.bookings.androidcommon.extensions.LiveDataExtensionsKt.combine.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
                invoke2((C102011<P1>) obj);
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(P1 p14) {
                Object objM18665f = other.m18665f();
                if (objM18665f != null) {
                    c4097h0.mo18675p(combiner.invoke(p14, objM18665f));
                }
            }
        }));
        Intrinsics.m123817l();
        c4097h0.m18699q(other, new LiveDataExtensionsKt$sam$i$androidx_lifecycle_Observer$0(new Function1<P2, Unit>() { // from class: com.expedia.bookings.androidcommon.extensions.LiveDataExtensionsKt.combine.2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
                invoke2((C102022<P2>) obj);
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(P2 p24) {
                Object objM18665f = abstractC4088e0.m18665f();
                if (objM18665f != null) {
                    c4097h0.mo18675p(combiner.invoke(objM18665f, p24));
                }
            }
        }));
        return c4097h0;
    }

    @NotNull
    public static final <T> InterfaceC4106k0<Event<T>> observeEvent(@NotNull AbstractC4088e0<Event<T>> abstractC4088e0, @NotNull InterfaceC4149x owner, @NotNull final Function1<? super T, Unit> onChanged) {
        Intrinsics.checkNotNullParameter(abstractC4088e0, "<this>");
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(onChanged, "onChanged");
        InterfaceC4106k0<Event<T>> interfaceC4106k0 = new InterfaceC4106k0() { // from class: com.expedia.bookings.androidcommon.extensions.LiveDataExtensionsKt$observeEvent$wrappedObserver$1
            @Override // androidx.view.InterfaceC4106k0
            public final void onChanged(Event<? extends T> event) {
                Intrinsics.checkNotNullParameter(event, "event");
                T contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    onChanged.invoke(contentIfNotHandled);
                }
            }
        };
        abstractC4088e0.m18669j(owner, interfaceC4106k0);
        return interfaceC4106k0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ <P1, P2> void safeAddSource(C4097h0<P1> c4097h0, AbstractC4088e0<P2> source, final Function1<? super P2, Unit> onChanged) {
        Intrinsics.checkNotNullParameter(c4097h0, "<this>");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(onChanged, "onChanged");
        c4097h0.m18700r(source);
        Intrinsics.m123817l();
        c4097h0.m18699q(source, new LiveDataExtensionsKt$sam$i$androidx_lifecycle_Observer$0(new Function1<P2, Unit>() { // from class: com.expedia.bookings.androidcommon.extensions.LiveDataExtensionsKt.safeAddSource.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
                invoke2((C102031<P2>) obj);
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(P2 p24) {
                if (p24 != null) {
                    onChanged.invoke(p24);
                }
            }
        }));
    }
}

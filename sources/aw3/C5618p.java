package aw3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C7163g;
import kotlin.InterfaceC7171o;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xv3.InterfaceC84046b2;
import zv3.EnumC88742a;

/* compiled from: Context.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a7\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007\u001a#\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\b\u0010\t\u001a+\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\r\u001a#\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u000e\u0010\t\u001a\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"T", "Law3/i;", "", "capacity", "Lzv3/a;", "onBufferOverflow", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Law3/i;ILzv3/a;)Law3/i;", "e", "(Law3/i;)Law3/i;", "Lkotlin/coroutines/CoroutineContext;", "context", PhoneLaunchActivity.TAG, "(Law3/i;Lkotlin/coroutines/CoroutineContext;)Law3/i;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "", "d", "(Lkotlin/coroutines/CoroutineContext;)V", "kotlinx-coroutines-core"}, m122961k = 5, m122962mv = {2, 0, 0}, m122964xi = 48, m122965xs = "kotlinx/coroutines/flow/FlowKt")
/* renamed from: aw3.p */
/* loaded from: classes11.dex */
public final /* synthetic */ class C5618p {
    @NotNull
    /* renamed from: a */
    public static final <T> InterfaceC5604i<T> m25750a(@NotNull InterfaceC5604i<? extends T> interfaceC5604i, int i14, @NotNull EnumC88742a enumC88742a) {
        if (i14 < 0 && i14 != -2 && i14 != -1) {
            throw new IllegalArgumentException(("Buffer size should be non-negative, BUFFERED, or CONFLATED, but was " + i14).toString());
        }
        if (i14 == -1 && enumC88742a != EnumC88742a.f367004d) {
            throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow");
        }
        if (i14 == -1) {
            enumC88742a = EnumC88742a.f367005e;
            i14 = 0;
        }
        int i15 = i14;
        EnumC88742a enumC88742a2 = enumC88742a;
        if (interfaceC5604i instanceof InterfaceC7171o) {
            return InterfaceC7171o.a.m30402a((InterfaceC7171o) interfaceC5604i, null, i15, enumC88742a2, 1, null);
        }
        return new C7163g(interfaceC5604i, null, i15, enumC88742a2, 2, null);
    }

    /* renamed from: b */
    public static /* synthetic */ InterfaceC5604i m25751b(InterfaceC5604i interfaceC5604i, int i14, EnumC88742a enumC88742a, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            i14 = -2;
        }
        if ((i15 & 2) != 0) {
            enumC88742a = EnumC88742a.f367004d;
        }
        return C5608k.m25680c(interfaceC5604i, i14, enumC88742a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* renamed from: c */
    public static final <T> InterfaceC5604i<T> m25752c(@NotNull InterfaceC5604i<? extends T> interfaceC5604i) {
        return interfaceC5604i instanceof InterfaceC5592c ? interfaceC5604i : new C5594d(interfaceC5604i);
    }

    /* renamed from: d */
    public static final void m25753d(CoroutineContext coroutineContext) {
        if (coroutineContext.get(InterfaceC84046b2.INSTANCE) == null) {
            return;
        }
        throw new IllegalArgumentException(("Flow context cannot contain job in it. Had " + coroutineContext).toString());
    }

    @NotNull
    /* renamed from: e */
    public static final <T> InterfaceC5604i<T> m25754e(@NotNull InterfaceC5604i<? extends T> interfaceC5604i) {
        return m25751b(interfaceC5604i, -1, null, 2, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* renamed from: f */
    public static final <T> InterfaceC5604i<T> m25755f(@NotNull InterfaceC5604i<? extends T> interfaceC5604i, @NotNull CoroutineContext coroutineContext) {
        m25753d(coroutineContext);
        if (Intrinsics.m123810e(coroutineContext, EmptyCoroutineContext.f160155d)) {
            return interfaceC5604i;
        }
        if (interfaceC5604i instanceof InterfaceC7171o) {
            return InterfaceC7171o.a.m30402a((InterfaceC7171o) interfaceC5604i, coroutineContext, 0, null, 6, null);
        }
        return new C7163g(interfaceC5604i, coroutineContext, 0, null, 12, null);
    }
}

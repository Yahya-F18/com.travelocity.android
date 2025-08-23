package hw3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import xv3.C84143y0;

/* compiled from: OnTimeout.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aE\u0010\t\u001a\u00020\b\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u001c\u0010\u0007\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0004H\u0007¢\u0006\u0004\b\t\u0010\n\u001aE\u0010\r\u001a\u00020\b\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\f\u001a\u00020\u000b2\u001c\u0010\u0007\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0004H\u0007¢\u0006\u0004\b\r\u0010\n¨\u0006\u000e"}, m122960d2 = {"R", "Lhw3/c;", "", "timeMillis", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "block", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lhw3/c;JLkotlin/jvm/functions/Function1;)V", "Lkotlin/time/Duration;", "timeout", "b", "kotlinx-coroutines-core"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hw3.b */
/* loaded from: classes11.dex */
public final class C33241b {
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static final <R> void m98461a(@NotNull InterfaceC33242c<? super R> interfaceC33242c, long j14, @NotNull Function1<? super Continuation<? super R>, ? extends Object> function1) {
        interfaceC33242c.mo98463b(new C33240a(j14).m98458b(), function1);
    }

    /* renamed from: b */
    public static final <R> void m98462b(@NotNull InterfaceC33242c<? super R> interfaceC33242c, long j14, @NotNull Function1<? super Continuation<? super R>, ? extends Object> function1) {
        m98461a(interfaceC33242c, C84143y0.m264763e(j14), function1);
    }
}

package zv3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* compiled from: Channel.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aE\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\u0004\b\u0000\u0010\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"E", "", "capacity", "Lzv3/a;", "onBufferOverflow", "Lkotlin/Function1;", "", "onUndeliveredElement", "Lzv3/g;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ILzv3/a;Lkotlin/jvm/functions/Function1;)Lzv3/g;", "kotlinx-coroutines-core"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zv3.j */
/* loaded from: classes11.dex */
public final class C88751j {
    @NotNull
    /* renamed from: a */
    public static final <E> InterfaceC88748g<E> m278925a(int i14, @NotNull EnumC88742a enumC88742a, Function1<? super E, Unit> function1) {
        if (i14 == -2) {
            return enumC88742a == EnumC88742a.f367004d ? new C88746e(InterfaceC88748g.INSTANCE.m278922a(), function1) : new C88758q(1, enumC88742a, function1);
        }
        if (i14 != -1) {
            return i14 != 0 ? i14 != Integer.MAX_VALUE ? enumC88742a == EnumC88742a.f367004d ? new C88746e(i14, function1) : new C88758q(i14, enumC88742a, function1) : new C88746e(Integer.MAX_VALUE, function1) : enumC88742a == EnumC88742a.f367004d ? new C88746e(0, function1) : new C88758q(1, enumC88742a, function1);
        }
        if (enumC88742a == EnumC88742a.f367004d) {
            return new C88758q(1, EnumC88742a.f367005e, function1);
        }
        throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow");
    }

    /* renamed from: b */
    public static /* synthetic */ InterfaceC88748g m278926b(int i14, EnumC88742a enumC88742a, Function1 function1, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            i14 = 0;
        }
        if ((i15 & 2) != 0) {
            enumC88742a = EnumC88742a.f367004d;
        }
        if ((i15 & 4) != 0) {
            function1 = null;
        }
        return m278925a(i14, enumC88742a, function1);
    }
}

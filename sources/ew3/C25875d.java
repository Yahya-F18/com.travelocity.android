package ew3;

import aw3.InterfaceC5604i;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ServiceLoader;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt;
import org.jetbrains.annotations.NotNull;
import rx3.InterfaceC66730a;
import xv3.C84060e1;

/* compiled from: ReactiveFlow.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a3\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\"\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\n¨\u0006\f"}, m122960d2 = {"", "T", "Law3/i;", "Lkotlin/coroutines/CoroutineContext;", "context", "Lrx3/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Law3/i;Lkotlin/coroutines/CoroutineContext;)Lrx3/a;", "", "Lew3/a;", "[Lew3/a;", "contextInjectors", "kotlinx-coroutines-reactive"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ew3.d */
/* loaded from: classes11.dex */
public final class C25875d {

    /* renamed from: a */
    @NotNull
    public static final InterfaceC25872a[] f93715a = (InterfaceC25872a[]) SequencesKt___SequencesKt.m130130J(SequencesKt__SequencesKt.m130109c(ServiceLoader.load(InterfaceC25872a.class, InterfaceC25872a.class.getClassLoader()).iterator())).toArray(new InterfaceC25872a[0]);

    @JvmOverloads
    @NotNull
    /* renamed from: a */
    public static final <T> InterfaceC66730a<T> m76695a(@NotNull InterfaceC5604i<? extends T> interfaceC5604i, @NotNull CoroutineContext coroutineContext) {
        return new C25873b(interfaceC5604i, C84060e1.m264497d().plus(coroutineContext));
    }
}

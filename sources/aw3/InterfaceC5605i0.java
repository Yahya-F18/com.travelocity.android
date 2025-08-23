package aw3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.SubclassOptInRequired;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;

/* compiled from: SharedFlow.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\bg\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\b\u0012\u0004\u0012\u00028\u00000\u0002J\u001e\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H¦@¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\f"}, m122960d2 = {"Law3/i0;", "T", "Law3/i;", "Law3/j;", "collector", "", "collect", "(Law3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "replayCache", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SubclassOptInRequired
/* renamed from: aw3.i0 */
/* loaded from: classes11.dex */
public interface InterfaceC5605i0<T> extends InterfaceC5604i<T> {
    @NotNull
    /* renamed from: a */
    List<T> mo25609a();

    @Override // aw3.InterfaceC5604i
    Object collect(@NotNull InterfaceC5606j<? super T> interfaceC5606j, @NotNull Continuation<?> continuation);
}

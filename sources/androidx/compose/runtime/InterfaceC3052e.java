package androidx.compose.runtime;

import androidx.collection.AbstractC1774q0;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53489r2;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p760y0.InterfaceC84447g0;

/* compiled from: DerivedState.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b`\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0001\u000bR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u001c\u0010\n\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, m122960d2 = {"Landroidx/compose/runtime/e;", "T", "Ln0/d3;", "Landroidx/compose/runtime/e$a;", "z", "()Landroidx/compose/runtime/e$a;", "currentRecord", "Ln0/r2;", "getPolicy", "()Ln0/r2;", "policy", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.runtime.e */
/* loaded from: classes.dex */
public interface InterfaceC3052e<T> extends InterfaceC53426d3<T> {

    /* compiled from: DerivedState.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u0002R\u0014\u0010\u0005\u001a\u00028\u00018&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0001"}, m122960d2 = {"Landroidx/compose/runtime/e$a;", "T", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/Object;", "currentValue", "Landroidx/collection/q0;", "Ly0/g0;", "b", "()Landroidx/collection/q0;", "dependencies", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.runtime.e$a */
    public interface a<T> {
        /* renamed from: a */
        T mo12504a();

        @NotNull
        /* renamed from: b */
        AbstractC1774q0<InterfaceC84447g0> mo12505b();
    }

    InterfaceC53489r2<T> getPolicy();

    @NotNull
    /* renamed from: z */
    a<T> mo12502z();
}

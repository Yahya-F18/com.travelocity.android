package p523q0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.markers.KMutableCollection;
import kotlin.jvm.internal.markers.KMutableList;
import org.jetbrains.annotations.NotNull;

/* compiled from: ImmutableList.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b`\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003:\u0001\u001bJ\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0004\u001a\u00028\u0000H&¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H&¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0004\u001a\u00028\u0000H&¢\u0006\u0004\b\u000b\u0010\u0006J#\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H&¢\u0006\u0004\b\f\u0010\nJ)\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u000e0\rH&¢\u0006\u0004\b\u0010\u0010\u0011J%\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0004\u001a\u00028\u0000H&¢\u0006\u0004\b\u0014\u0010\u0015J%\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0004\u001a\u00028\u0000H&¢\u0006\u0004\b\u0005\u0010\u0015J\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0013\u001a\u00020\u0012H&¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u0018H&¢\u0006\u0004\b\u0019\u0010\u001aø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u001cÀ\u0006\u0001"}, m122960d2 = {"Lq0/e;", "E", "Lq0/c;", "", ModuleResponse.JSON_PROPERTY_ELEMENT, "add", "(Ljava/lang/Object;)Lq0/e;", "", "elements", "addAll", "(Ljava/util/Collection;)Lq0/e;", "remove", "removeAll", "Lkotlin/Function1;", "", "predicate", "z", "(Lkotlin/jvm/functions/Function1;)Lq0/e;", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "set", "(ILjava/lang/Object;)Lq0/e;", "c0", "(I)Lq0/e;", "Lq0/e$a;", "builder", "()Lq0/e$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: q0.e */
/* loaded from: classes.dex */
public interface InterfaceC61733e<E> extends InterfaceC61731c<E>, InterfaceC61730b {

    /* compiled from: ImmutableList.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u00028\u00010\u00022\b\u0012\u0004\u0012\u00028\u00010\u0003J\u0015\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004H&¢\u0006\u0004\b\u0005\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, m122960d2 = {"Lq0/e$a;", "E", "", "", "Lq0/e;", "build", "()Lq0/e;", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: q0.e$a */
    public interface a<E> extends List<E>, Collection, KMutableCollection, KMutableList {
        @NotNull
        InterfaceC61733e<E> build();
    }

    @Override // java.util.List
    @NotNull
    InterfaceC61733e<E> add(int index, E element);

    @Override // java.util.List, java.util.Collection
    @NotNull
    InterfaceC61733e<E> add(E element);

    @Override // java.util.List, java.util.Collection
    @NotNull
    InterfaceC61733e<E> addAll(@NotNull Collection<? extends E> elements);

    @NotNull
    a<E> builder();

    @NotNull
    /* renamed from: c0 */
    InterfaceC61733e<E> mo192530c0(int index);

    @Override // java.util.List, java.util.Collection
    @NotNull
    InterfaceC61733e<E> remove(E element);

    @Override // java.util.List, java.util.Collection
    @NotNull
    InterfaceC61733e<E> removeAll(@NotNull Collection<? extends E> elements);

    @Override // java.util.List
    @NotNull
    InterfaceC61733e<E> set(int index, E element);

    @NotNull
    /* renamed from: z */
    InterfaceC61733e<E> mo192531z(@NotNull Function1<? super E, Boolean> predicate);
}

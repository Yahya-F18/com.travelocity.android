package p523q0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.AbstractList;
import kotlin.jvm.internal.markers.KMappedMarker;
import org.jetbrains.annotations.NotNull;
import p627u0.C74601d;

/* compiled from: ImmutableList.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b`\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003:\u0001\tJ%\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\nÀ\u0006\u0001"}, m122960d2 = {"Lq0/c;", "E", "", "Lq0/b;", "", "fromIndex", "toIndex", "subList", "(II)Lq0/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: q0.c */
/* loaded from: classes.dex */
public interface InterfaceC61731c<E> extends List<E>, InterfaceC61730b<E>, KMappedMarker {

    /* compiled from: ImmutableList.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0014\b\u0002\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u00028\u00010\u00022\b\u0012\u0004\u0012\u00028\u00010\u0003B%\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u000b\u001a\u00028\u00012\u0006\u0010\n\u001a\u00020\u0005H\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0007\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012R\u0016\u0010\u0015\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0012R\u0014\u0010\u0018\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m122960d2 = {"Lq0/c$a;", "E", "Lq0/c;", "Lkotlin/collections/AbstractList;", "source", "", "fromIndex", "toIndex", "<init>", "(Lq0/c;II)V", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "get", "(I)Ljava/lang/Object;", "subList", "(II)Lq0/c;", "d", "Lq0/c;", "e", "I", PhoneLaunchActivity.TAG, "g", "_size", "getSize", "()I", "size", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: q0.c$a */
    public static final class a<E> extends AbstractList<E> implements InterfaceC61731c<E> {

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final InterfaceC61731c<E> source;

        /* renamed from: e, reason: from kotlin metadata */
        public final int fromIndex;

        /* renamed from: f, reason: from kotlin metadata */
        public final int toIndex;

        /* renamed from: g, reason: from kotlin metadata */
        public int _size;

        /* JADX WARN: Multi-variable type inference failed */
        public a(@NotNull InterfaceC61731c<? extends E> interfaceC61731c, int i14, int i15) {
            this.source = interfaceC61731c;
            this.fromIndex = i14;
            this.toIndex = i15;
            C74601d.m234693c(i14, i15, interfaceC61731c.size());
            this._size = i15 - i14;
        }

        @Override // kotlin.collections.AbstractList, java.util.List
        public E get(int index) {
            C74601d.m234691a(index, this._size);
            return this.source.get(this.fromIndex + index);
        }

        @Override // kotlin.collections.AbstractList, kotlin.collections.AbstractCollection
        /* renamed from: getSize, reason: from getter */
        public int get_size() {
            return this._size;
        }

        @Override // kotlin.collections.AbstractList, java.util.List
        @NotNull
        public InterfaceC61731c<E> subList(int fromIndex, int toIndex) {
            C74601d.m234693c(fromIndex, toIndex, this._size);
            InterfaceC61731c<E> interfaceC61731c = this.source;
            int i14 = this.fromIndex;
            return new a(interfaceC61731c, fromIndex + i14, i14 + toIndex);
        }
    }

    @Override // java.util.List
    @NotNull
    default InterfaceC61731c<E> subList(int fromIndex, int toIndex) {
        return new a(this, fromIndex, toIndex);
    }
}

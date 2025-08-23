package p591s0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import org.jetbrains.annotations.NotNull;
import p627u0.C74598a;

/* compiled from: PersistentHashMapContentIterators.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010(\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\b \u0018\u0000*\u0006\b\u0000\u0010\u0001 \u0001*\u0006\b\u0001\u0010\u0002 \u0001*\u0006\b\u0002\u0010\u0003 \u00012\b\u0012\u0004\u0012\u00028\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J-\u0010\u000e\u001a\u00020\r2\u000e\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u0010\u001a\u00020\r2\u000e\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00072\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00028\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\r¢\u0006\u0004\b\u0017\u0010\u0006J\r\u0010\u0018\u001a\u00020\u0012¢\u0006\u0004\b\u0018\u0010\u0014J\u001d\u0010\u001a\u001a\u0012\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0006\b\u0001\u0012\u00028\u00010\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\r¢\u0006\u0004\b\u001c\u0010\u0006J\u0010\u0010\u001d\u001a\u00020\u0012H\u0096\u0002¢\u0006\u0004\b\u001d\u0010\u0014R4\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00072\u000e\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00078\u0004@BX\u0084\u000e¢\u0006\f\n\u0004\b\u001a\u0010\u001f\u001a\u0004\b \u0010!R\u0016\u0010\u000b\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010\"R\"\u0010\f\u001a\u00020\n8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b#\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&¨\u0006'"}, m122960d2 = {"Ls0/u;", "K", "V", "T", "", "<init>", "()V", "", "", "buffer", "", "dataSize", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "o", "([Ljava/lang/Object;II)V", "n", "([Ljava/lang/Object;I)V", "", "g", "()Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/Object;", "j", "h", "Ls0/t;", "d", "()Ls0/t;", "k", "hasNext", "<set-?>", "[Ljava/lang/Object;", "e", "()[Ljava/lang/Object;", "I", PhoneLaunchActivity.TAG, "()I", "p", "(I)V", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: s0.u */
/* loaded from: classes.dex */
public abstract class AbstractC66945u<K, V, T> implements Iterator<T>, KMappedMarker {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public Object[] buffer = C66944t.INSTANCE.m209851a().getBuffer();

    /* renamed from: e, reason: from kotlin metadata */
    public int dataSize;

    /* renamed from: f, reason: from kotlin metadata */
    public int index;

    /* renamed from: a */
    public final K m209855a() {
        C74598a.m234687a(m209859g());
        return (K) this.buffer[this.index];
    }

    @NotNull
    /* renamed from: d */
    public final C66944t<? extends K, ? extends V> m209856d() {
        C74598a.m234687a(m209860h());
        Object obj = this.buffer[this.index];
        Intrinsics.m123813h(obj, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeBaseIterator, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeBaseIterator>");
        return (C66944t) obj;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final Object[] getBuffer() {
        return this.buffer;
    }

    /* renamed from: f, reason: from getter */
    public final int getIndex() {
        return this.index;
    }

    /* renamed from: g */
    public final boolean m209859g() {
        return this.index < this.dataSize;
    }

    /* renamed from: h */
    public final boolean m209860h() {
        C74598a.m234687a(this.index >= this.dataSize);
        return this.index < this.buffer.length;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return m209859g();
    }

    /* renamed from: j */
    public final void m209861j() {
        C74598a.m234687a(m209859g());
        this.index += 2;
    }

    /* renamed from: k */
    public final void m209862k() {
        C74598a.m234687a(m209860h());
        this.index++;
    }

    /* renamed from: n */
    public final void m209863n(@NotNull Object[] buffer, int dataSize) {
        m209864o(buffer, dataSize, 0);
    }

    /* renamed from: o */
    public final void m209864o(@NotNull Object[] buffer, int dataSize, int index) {
        this.buffer = buffer;
        this.dataSize = dataSize;
        this.index = index;
    }

    /* renamed from: p */
    public final void m209865p(int i14) {
        this.index = i14;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}

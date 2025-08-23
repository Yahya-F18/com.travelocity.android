package ma;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import qa.C62140b;
import qa.C62146h;
import qa.C62147i;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: Adapters.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\r\u0012\t\u0012\u00078\u0000¢\u0006\u0002\b\u00030\u0002B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00028\u00002\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lma/s0;", "T", "Lma/a;", "Lkotlin/jvm/JvmSuppressWildcards;", "wrappedAdapter", "", "buffered", "<init>", "(Lma/a;Z)V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Ljava/lang/Object;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Ljava/lang/Object;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/a;", "b", "Z", "apollo-api"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ma.s0 */
/* loaded from: classes12.dex */
public final class C46498s0<T> implements InterfaceC46460a<T> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC46460a<T> wrappedAdapter;

    /* renamed from: b, reason: from kotlin metadata */
    public final boolean buffered;

    public C46498s0(@NotNull InterfaceC46460a<T> wrappedAdapter, boolean z14) {
        Intrinsics.checkNotNullParameter(wrappedAdapter, "wrappedAdapter");
        this.wrappedAdapter = wrappedAdapter;
        this.buffered = z14;
    }

    @Override // ma.InterfaceC46460a
    public T fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        if (this.buffered) {
            reader = C62146h.INSTANCE.m193623a(reader);
        }
        reader.beginObject();
        T tFromJson = this.wrappedAdapter.fromJson(reader, customScalarAdapters);
        reader.endObject();
        return tFromJson;
    }

    @Override // ma.InterfaceC46460a
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, T value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        if (!this.buffered || (writer instanceof C62147i)) {
            writer.beginObject();
            this.wrappedAdapter.toJson(writer, customScalarAdapters, value);
            writer.endObject();
            return;
        }
        C62147i c62147i = new C62147i();
        c62147i.beginObject();
        this.wrappedAdapter.toJson(c62147i, customScalarAdapters, value);
        c62147i.endObject();
        Object objM193626c = c62147i.m193626c();
        Intrinsics.m123812g(objM193626c);
        C62140b.m193573a(writer, objM193626c);
    }
}

package kotlin.p385io;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.collections.ByteIterator;

/* compiled from: IOStreams.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0012\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nR\"\u0010\u0012\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\"\u0010\u0018\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0004\"\u0004\b\u0016\u0010\u0017R\"\u0010\u001c\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u001a\u0010\u0004\"\u0004\b\u001b\u0010\u0017¨\u0006\u001d"}, m122960d2 = {"kotlin/io/ByteStreamsKt$iterator$1", "Lkotlin/collections/ByteIterator;", "", "hasNext", "()Z", "", "b", "()B", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()V", "", "d", "I", "getNextByte", "()I", "setNextByte", "(I)V", "nextByte", "e", "Z", "getNextPrepared", "setNextPrepared", "(Z)V", "nextPrepared", PhoneLaunchActivity.TAG, "getFinished", "setFinished", "finished", "kotlin-stdlib"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes11.dex */
public final class ByteStreamsKt$iterator$1 extends ByteIterator {

    /* renamed from: d, reason: from kotlin metadata */
    public int nextByte;

    /* renamed from: e, reason: from kotlin metadata */
    public boolean nextPrepared;

    /* renamed from: f, reason: from kotlin metadata */
    public boolean finished;

    /* renamed from: g */
    public final /* synthetic */ BufferedInputStream f160197g;

    /* renamed from: a */
    public final void m123702a() throws IOException {
        if (this.nextPrepared || this.finished) {
            return;
        }
        int i14 = this.f160197g.read();
        this.nextByte = i14;
        this.nextPrepared = true;
        this.finished = i14 == -1;
    }

    @Override // kotlin.collections.ByteIterator
    /* renamed from: b */
    public byte mo123293b() throws IOException {
        m123702a();
        if (this.finished) {
            throw new NoSuchElementException("Input stream is over.");
        }
        byte b14 = (byte) this.nextByte;
        this.nextPrepared = false;
        return b14;
    }

    @Override // java.util.Iterator
    public boolean hasNext() throws IOException {
        m123702a();
        return !this.finished;
    }
}

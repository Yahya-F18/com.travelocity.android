package lu3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.UInt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.markers.KMappedMarker;

/* compiled from: UIntRange.kt */
@SinceKotlin
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tH\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\f\u001a\u00020\u0002H\u0096\u0002ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0010\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0016\u0010\n\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0006\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0013\u0010\u000fR\u0019\u0010\u0015\u001a\u00020\u00028\u0002@\u0002X\u0082\u000eø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0014\u0010\u000f\u0082\u0002\u0004\n\u0002\b!¨\u0006\u0016"}, m122960d2 = {"Llu3/d;", "", "Lkotlin/UInt;", "first", "last", "", "step", "<init>", "(IIILkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "hasNext", "()Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()I", "d", "I", "finalElement", "e", "Z", PhoneLaunchActivity.TAG, "g", "next", "kotlin-stdlib"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: lu3.d */
/* loaded from: classes11.dex */
public final class C45421d implements Iterator<UInt>, KMappedMarker {

    /* renamed from: d, reason: from kotlin metadata */
    public final int finalElement;

    /* renamed from: e, reason: from kotlin metadata */
    public boolean hasNext;

    /* renamed from: f, reason: from kotlin metadata */
    public final int step;

    /* renamed from: g, reason: from kotlin metadata */
    public int next;

    public /* synthetic */ C45421d(int i14, int i15, int i16, DefaultConstructorMarker defaultConstructorMarker) {
        this(i14, i15, i16);
    }

    /* renamed from: a */
    public int m143232a() {
        int i14 = this.next;
        if (i14 != this.finalElement) {
            this.next = UInt.m123016b(this.step + i14);
            return i14;
        }
        if (!this.hasNext) {
            throw new NoSuchElementException();
        }
        this.hasNext = false;
        return i14;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.hasNext;
    }

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ UInt next() {
        return UInt.m123015a(m143232a());
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public C45421d(int i14, int i15, int i16) {
        this.finalElement = i15;
        boolean z14 = false;
        int iCompareUnsigned = Integer.compareUnsigned(i14, i15);
        if (i16 <= 0 ? iCompareUnsigned >= 0 : iCompareUnsigned <= 0) {
            z14 = true;
        }
        this.hasNext = z14;
        this.step = UInt.m123016b(i16);
        this.next = this.hasNext ? i14 : i15;
    }
}

package kotlin;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;

/* compiled from: ActualJvm.jvm.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Ln0/f;", "Ljava/util/concurrent/atomic/AtomicInteger;", "", "value", "<init>", "(I)V", "amount", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)I", "", "b", "()B", "", "g", "()S", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: n0.f */
/* loaded from: classes.dex */
public final class C53432f extends AtomicInteger {
    public C53432f(int i14) {
        super(i14);
    }

    /* renamed from: a */
    public final int m167400a(int amount) {
        return addAndGet(amount);
    }

    /* renamed from: b */
    public byte m167401b() {
        return (byte) intValue();
    }

    @Override // java.lang.Number
    public final /* bridge */ byte byteValue() {
        return m167401b();
    }

    /* renamed from: c */
    public /* bridge */ double m167402c() {
        return super.doubleValue();
    }

    /* renamed from: d */
    public /* bridge */ float m167403d() {
        return super.floatValue();
    }

    @Override // java.util.concurrent.atomic.AtomicInteger, java.lang.Number
    public final /* bridge */ double doubleValue() {
        return m167402c();
    }

    /* renamed from: e */
    public /* bridge */ int m167404e() {
        return super.intValue();
    }

    /* renamed from: f */
    public /* bridge */ long m167405f() {
        return super.longValue();
    }

    @Override // java.util.concurrent.atomic.AtomicInteger, java.lang.Number
    public final /* bridge */ float floatValue() {
        return m167403d();
    }

    /* renamed from: g */
    public short m167406g() {
        return (short) intValue();
    }

    @Override // java.util.concurrent.atomic.AtomicInteger, java.lang.Number
    public final /* bridge */ int intValue() {
        return m167404e();
    }

    @Override // java.util.concurrent.atomic.AtomicInteger, java.lang.Number
    public final /* bridge */ long longValue() {
        return m167405f();
    }

    @Override // java.lang.Number
    public final /* bridge */ short shortValue() {
        return m167406g();
    }
}
